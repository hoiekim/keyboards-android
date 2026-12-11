package kim.hoie.keyboards.keyboard

import android.annotation.SuppressLint
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.drawable.Drawable
import android.os.Build
import android.view.HapticFeedbackConstants
import android.view.MotionEvent
import android.view.View
import android.view.WindowInsets
import kim.hoie.keyboards.R
import kim.hoie.keyboards.keyboard.keys.Key
import kim.hoie.keyboards.keyboard.keys.KeyIcon
import kim.hoie.keyboards.keyboard.keys.KeySetName
import kim.hoie.keyboards.keyboard.keys.UtilKey
import kim.hoie.keyboards.keyboard.keysets.backSpace
import kim.hoie.keyboards.keyboard.keysets.blank
import kim.hoie.keyboards.keyboard.keysets.changeToEnglish
import kim.hoie.keyboards.keyboard.keysets.changeToKorean
import kim.hoie.keyboards.keyboard.keysets.changeToLastLetters
import kim.hoie.keyboards.keyboard.keysets.changeToNumbers
import kim.hoie.keyboards.keyboard.keysets.changeToSymbols
import kim.hoie.keyboards.keyboard.keysets.changeToSymbolsFromNumbers
import kim.hoie.keyboards.keyboard.keysets.enter
import kim.hoie.keyboards.keyboard.keysets.hangulBackSpace
import kim.hoie.keyboards.keyboard.keysets.longEnglishSpace
import kim.hoie.keyboards.keyboard.keysets.longSpace
import kim.hoie.keyboards.keyboard.keysets.shift
import kim.hoie.keyboards.keyboard.keysets.shortEnglishSpace
import kim.hoie.keyboards.keyboard.keysets.shortSpace
import kim.hoie.keyboards.keyboard.keysets.tinySpace
import kim.hoie.keyboards.keyboard.utils.CUSTOM_GRAY_1
import kim.hoie.keyboards.keyboard.utils.DARK_BACKGROUND
import kim.hoie.keyboards.keyboard.utils.INDIGO_DARK
import kim.hoie.keyboards.keyboard.utils.INDIGO_LIGHT
import kim.hoie.keyboards.keyboard.utils.LIGHT_BACKGROUND
import kim.hoie.keyboards.keyboard.utils.lastCharacter
import kim.hoie.keyboards.keyboard.utils.lengthOfFirstCharacters
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min

/**
 * Draws the keys and turns touches into key taps and gestures.
 */
@SuppressLint("ViewConstructor")
class KeyboardView(private val service: KeyboardService) : View(service) {
    private val keyInputContext get() = service.keyInputContext
    private val document get() = service.document
    private val density = resources.displayMetrics.density

    private fun dp(value: Float) = value * density

    private val viewPadding = dp(3f)
    private val rowHeight = dp(45f)

    /**
     * Keyboards at least this wide are split in half and pushed to the
     * sides, leaving the hard-to-reach center empty (tablets, landscape phones).
     */
    private val splitWidthThreshold = dp(600f)

    /** Width of a one-span key in the split layout. */
    private val splitKeyWidth = dp(50f)

    /** Minimum empty space between the two halves of the split layout. */
    private val minSplitGap = dp(50f)

    /** Minimum downward travel to hide the keyboard with a swipe. */
    private val dismissSwipeDistance = dp(40f)

    /** Minimum upward travel on the symbols key to open the number pad. */
    private val numbersSwipeDistance = dp(20f)

    /** Travel after which a touch is a swipe rather than a tap or hold. */
    private val touchSlop = dp(10f)

    /** A tap on a utility key may move this far and still count. */
    private val utilKeyTapSlop = dp(20f)

    private val longPressDelay = 300L
    private val repeatInterval = 100L
    private val highlightDuration = 150L

    // Visible key
    private val keyPadding = dp(3f)
    private val cornerRadius = dp(8f)
    private val shadowOffset = dp(2f)

    /** Rows of keys currently shown. */
    private var buttons: List<List<KeyButton>> = emptyList()

    /** Number of span columns rendered on each side of the split layout. */
    private var splitColumns = 0

    /** Width of the view when the keys were last laid out. */
    private var layoutWidth = 0

    /** Space taken by the navigation bar and display cutouts. */
    private var insetLeft = 0
    private var insetRight = 0
    private var insetBottom = 0

    private val isDarkMode = service.isDarkMode
    private val backgroundColor = if (isDarkMode) DARK_BACKGROUND else LIGHT_BACKGROUND
    private val highlightColor = if (isDarkMode) INDIGO_DARK else INDIGO_LIGHT

    private val keyPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val shadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            setShadowLayer(dp(2f), 0f, shadowOffset, Color.argb(128, 0, 0, 0))
        } else {
            alpha = 64
        }
    }
    private val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
        textSize = dp(18f)
    }
    private val superscriptPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textAlign = Paint.Align.RIGHT
        textSize = dp(10f)
    }
    private val iconSize = dp(24f)
    private val icons: Map<KeyIcon, Drawable> = KeyIcon.entries.associateWith { icon ->
        val id = when (icon) {
            KeyIcon.BACKSPACE -> R.drawable.ic_key_backspace
            KeyIcon.SHIFT -> R.drawable.ic_key_shift
            KeyIcon.SHIFT_FILL -> R.drawable.ic_key_shift_fill
            KeyIcon.CAPS_LOCK_FILL -> R.drawable.ic_key_caps_lock_fill
            KeyIcon.RETURN -> R.drawable.ic_key_return
        }
        service.getDrawable(id)!!.mutate()
    }
    private val box = RectF()

    init {
        isHapticFeedbackEnabled = true
        setOnApplyWindowInsetsListener { _, insets ->
            updateInsets(insets)
            insets
        }
    }

    // region Layout

    private fun updateInsets(insets: WindowInsets) {
        // Before Android 11 the keyboard window always stays clear of the
        // navigation bar.
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) return
        val types = WindowInsets.Type.navigationBars() or WindowInsets.Type.displayCutout()
        val systemInsets = insets.getInsets(types)
        if (systemInsets.left == insetLeft &&
            systemInsets.right == insetRight &&
            systemInsets.bottom == insetBottom
        ) {
            return
        }
        insetLeft = systemInsets.left
        insetRight = systemInsets.right
        insetBottom = systemInsets.bottom
        layoutWidth = 0
        requestLayout()
        invalidate()
    }

    private fun safeAreaWidth(width: Int = this.width): Float =
        (width - insetLeft - insetRight).toFloat()

    private fun isPortrait(): Boolean {
        val configuration = resources.configuration
        return configuration.screenWidthDp < configuration.screenHeightDp
    }

    private fun shouldSplit(width: Int): Boolean = width >= splitWidthThreshold

    private fun getMaxNumberOfSpans(): Int = maxNumberOfSpans(keyInputContext.getKeySet())

    /**
     * How many span columns fit on each side of the split layout. Each side
     * shows the full key set when the screen is wide enough; otherwise each
     * side is truncated on its center-facing edge (never below half).
     */
    private fun getSplitColumns(width: Int): Int {
        val maxNumberOfSpans = getMaxNumberOfSpans()
        val half = (maxNumberOfSpans + 1) / 2
        val availableWidth = safeAreaWidth(width) - (2 * viewPadding) - minSplitGap
        val fitting = max(0, floor(availableWidth / 2 / splitKeyWidth).toInt())
        return min(maxNumberOfSpans, max(half, fitting))
    }

    /** Creates the keys of the current key set. */
    private fun mountButtons(width: Int) {
        val keySet = keyInputContext.getKeySet()
        val maxNumberOfSpans = getMaxNumberOfSpans()
        splitColumns = getSplitColumns(width)
        buttons = keySet.map { row ->
            val keys = if (keyInputContext.isSplit) {
                sliceRow(row, 0, splitColumns) +
                    sliceRow(row, maxNumberOfSpans - splitColumns, maxNumberOfSpans)
            } else {
                row
            }
            keys.map { KeyButton(it, keyInputContext) }
        }
        layoutButtons(width)
    }

    /** Positions the keys for a view of the given width. */
    private fun layoutButtons(width: Int) {
        layoutWidth = width
        val keySet = keyInputContext.getKeySet()
        val maxNumberOfSpans = max(1, getMaxNumberOfSpans())
        val contentLeft = insetLeft + viewPadding
        val contentRight = width - insetRight - viewPadding
        // Clamped so a layout before the view has a width doesn't produce
        // negative widths.
        val availableWidth = max(0f, contentRight - contentLeft)
        val oneSpanSize = availableWidth / maxNumberOfSpans

        buttons.forEachIndexed { rowIndex, row ->
            val top = viewPadding + rowIndex * rowHeight
            val bottom = top + rowHeight
            if (keyInputContext.isSplit) {
                // The left half starts at the left edge and the right half
                // ends at the right edge, leaving the center empty.
                val sourceRow = keySet.getOrNull(rowIndex) ?: emptyList()
                val leftCount = sliceRow(sourceRow, 0, splitColumns).size
                var x = contentLeft
                row.take(leftCount).forEach { button ->
                    val keyWidth = splitKeyWidth * button.key.span
                    button.frame.set(x, top, x + keyWidth, bottom)
                    x += keyWidth
                }
                val rightButtons = row.drop(leftCount)
                x = contentRight - splitKeyWidth * rightButtons.sumOf { it.key.span }
                rightButtons.forEach { button ->
                    val keyWidth = splitKeyWidth * button.key.span
                    button.frame.set(x, top, x + keyWidth, bottom)
                    x += keyWidth
                }
            } else {
                var x = contentLeft
                row.forEachIndexed { i, button ->
                    // The last key fills the rest of the row
                    val keyWidth = if (i == row.lastIndex) {
                        contentRight - x
                    } else {
                        oneSpanSize * button.key.span
                    }
                    button.frame.set(x, top, x + keyWidth, bottom)
                    x += keyWidth
                }
            }
        }
    }

    private fun keyboardHeight(): Int {
        val rows = keyInputContext.getKeySet().size
        return (rows * rowHeight + 2 * viewPadding).toInt() + insetBottom
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val portrait = isPortrait()
        val split = shouldSplit(width)
        if (keyInputContext.isPortrait != portrait ||
            keyInputContext.isSplit != split ||
            buttons.isEmpty()
        ) {
            keyInputContext.isPortrait = portrait
            keyInputContext.isSplit = split
            mountButtons(width)
        } else if (layoutWidth != width) {
            if (split && getSplitColumns(width) != splitColumns) {
                mountButtons(width)
            } else {
                layoutButtons(width)
            }
        }
        setMeasuredDimension(width, keyboardHeight())
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        if (w != layoutWidth) layoutButtons(w)
    }

    /** Rebuilds the keys, e.g. after switching key sets. */
    private fun remount() {
        mountButtons(if (width > 0) width else layoutWidth)
        requestLayout()
        invalidate()
    }

    /** Called when the keyboard is shown for a text field. */
    fun onStartInput() {
        remount()
        handleAutoCapitalization()
        invalidate()
    }

    // endregion

    // region Drawing

    override fun onDraw(canvas: Canvas) {
        canvas.drawColor(backgroundColor)
        for (row in buttons) {
            for (button in row) drawButton(canvas, button)
        }
    }

    private fun drawButton(canvas: Canvas, button: KeyButton) {
        val key = button.key
        val color = if (button.isHighlighted) {
            highlightColor
        } else {
            key.getBackgroundColor(keyInputContext) ?: CUSTOM_GRAY_1
        }
        if (Color.alpha(color) == 0) return

        box.set(button.frame)
        box.inset(keyPadding, keyPadding)

        if (!button.isHighlighted) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                canvas.drawRoundRect(box, cornerRadius, cornerRadius, shadowPaint)
            } else {
                box.offset(0f, shadowOffset)
                canvas.drawRoundRect(box, cornerRadius, cornerRadius, shadowPaint)
                box.offset(0f, -shadowOffset)
            }
        }
        keyPaint.color = color
        canvas.drawRoundRect(box, cornerRadius, cornerRadius, keyPaint)

        val title = key.getTitle(keyInputContext)
        if (title != null) {
            val baseline = box.centerY() - (titlePaint.descent() + titlePaint.ascent()) / 2
            canvas.drawText(title, box.centerX(), baseline, titlePaint)
        }

        val icon = key.getImage(keyInputContext)?.let { icons[it] }
        if (icon != null) {
            val left = (box.centerX() - iconSize / 2).toInt()
            val top = (box.centerY() - iconSize / 2).toInt()
            icon.setBounds(left, top, left + iconSize.toInt(), top + iconSize.toInt())
            icon.draw(canvas)
        }

        val superscript = key.getTitleSuperscript(keyInputContext)
        if (superscript != null) {
            val right = box.right - if (superscript.length == 1) dp(8f) else dp(3f)
            val baseline = box.top + dp(1f) - superscriptPaint.ascent()
            canvas.drawText(superscript, right, baseline, superscriptPaint)
        }
    }

    // endregion

    // region Touch handling

    private enum class TouchState { PENDING, PANNING, LONG_PRESSED }

    private enum class Phase { BEGAN, CHANGED, ENDED }

    /** A finger on the keyboard. Each finger is tracked on its own. */
    private inner class Touch(val button: KeyButton?, val downX: Float, val downY: Float) {
        var state = TouchState.PENDING
        var x = downX
        var y = downY
        val translationX get() = x - downX
        val translationY get() = y - downY

        val longPress = Runnable { onLongPressTimeout(this) }
        var repeat: Runnable? = null

        // Swiping on a key
        var lastPanTimestamp: Double? = null
        var lastUpdatedPanTranslationX = 0f
        val backSpaceCache = StringBuilder()
        var panAmount = 0

        // Swiping down to hide the keyboard
        var isDismissCandidate = false
        var didDismiss = false
    }

    private val touches = HashMap<Int, Touch>()

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_POINTER_DOWN -> {
                val index = event.actionIndex
                onTouchStart(event.getPointerId(index), event.getX(index), event.getY(index))
            }
            MotionEvent.ACTION_MOVE -> {
                for (index in 0 until event.pointerCount) {
                    val touch = touches[event.getPointerId(index)] ?: continue
                    onTouchMove(touch, event.getX(index), event.getY(index))
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP -> {
                val index = event.actionIndex
                val touch = touches.remove(event.getPointerId(index))
                if (touch != null) onTouchEnd(touch, event.getX(index), event.getY(index))
            }
            MotionEvent.ACTION_CANCEL -> cancelTouches()
        }
        return true
    }

    private fun onTouchStart(pointerId: Int, x: Float, y: Float) {
        touches.remove(pointerId)?.let { cancelTouch(it) }
        val button = findButton(x, y)
        val touch = Touch(button, x, y)
        touches[pointerId] = touch
        if (button == null) {
            // Touches off the keys may only swipe down to hide the keyboard
            touch.isDismissCandidate = isInDismissZone(x, y)
            return
        }
        highlight(button)
        onTouchDown(button)
        postDelayed(touch.longPress, longPressDelay)
    }

    private fun onTouchMove(touch: Touch, x: Float, y: Float) {
        touch.x = x
        touch.y = y
        if (touch.button == null) {
            handleDismissPan(touch)
            return
        }
        when (touch.state) {
            TouchState.PENDING -> {
                if (hypot(touch.translationX, touch.translationY) >= touchSlop) {
                    removeCallbacks(touch.longPress)
                    touch.state = TouchState.PANNING
                    handlePanGesture(touch, Phase.BEGAN)
                }
            }
            TouchState.PANNING -> handlePanGesture(touch, Phase.CHANGED)
            TouchState.LONG_PRESSED -> Unit
        }
    }

    private fun onTouchEnd(touch: Touch, x: Float, y: Float) {
        onTouchMove(touch, x, y)
        removeCallbacks(touch.longPress)
        val button = touch.button ?: return
        when (touch.state) {
            TouchState.PENDING -> onTouchUpInside(button)
            TouchState.PANNING -> handlePanGesture(touch, Phase.ENDED)
            TouchState.LONG_PRESSED -> handleLongPress(touch, Phase.ENDED)
        }
    }

    private fun cancelTouch(touch: Touch) {
        removeCallbacks(touch.longPress)
        touch.repeat?.let { removeCallbacks(it) }
        touch.repeat = null
        if (touch.state == TouchState.LONG_PRESSED) keyInputContext.isLongHold = false
    }

    /** Forgets all fingers, e.g. when the keyboard is hidden. */
    fun cancelTouches() {
        touches.values.forEach { cancelTouch(it) }
        touches.clear()
    }

    override fun onDetachedFromWindow() {
        cancelTouches()
        super.onDetachedFromWindow()
    }

    /**
     * Finds the key at a point. Touches on the side and bottom padding go to
     * the nearest key; the top padding and the center of the split layout
     * have no keys.
     */
    private fun findButton(x: Float, y: Float): KeyButton? {
        if (buttons.isEmpty()) return null
        if (y < viewPadding) return null
        val keysBottom = viewPadding + buttons.size * rowHeight
        if (y >= keysBottom + viewPadding) return null
        val rowIndex = ((y - viewPadding) / rowHeight).toInt().coerceIn(0, buttons.lastIndex)
        val row = buttons[rowIndex]
        if (row.isEmpty()) return null
        row.firstOrNull { x >= it.frame.left && x < it.frame.right }?.let { return it }
        if (x < row.first().frame.left) return row.first()
        if (x >= row.last().frame.right) return row.last()
        return null
    }

    private fun provideFeedback() {
        performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
    }

    /** Briefly colors a touched key. */
    private fun highlight(button: KeyButton) {
        if (button.key.id == blank.id) return
        provideFeedback()
        button.isHighlighted = true
        button.unhighlight?.let { removeCallbacks(it) }
        val unhighlight = Runnable {
            button.isHighlighted = false
            invalidate()
        }
        button.unhighlight = unhighlight
        postDelayed(unhighlight, highlightDuration)
        invalidate()
    }

    private fun now(): Double = System.nanoTime() / 1_000_000_000.0

    private fun onTouchDown(button: KeyButton) {
        button.setLocalContext(keyInputContext.touchDown(button.key, now()))
    }

    /** Applies a key to the text field as one edit. */
    private fun tap(button: KeyButton) {
        document.beginBatchEdit()
        try {
            button.onTap(document)
        } finally {
            document.endBatchEdit()
        }
    }

    private fun onTouchUpInside(button: KeyButton) {
        tap(button)
        if (!keyInputContext.isLongHold) afterTap(button)
    }

    private val spaceKeyIds = setOf(
        longSpace.id,
        shortSpace.id,
        tinySpace.id,
        longEnglishSpace.id,
        shortEnglishSpace.id,
    )

    private fun afterTap(button: KeyButton) {
        val key = button.key
        val isSpaceKey = key.id in spaceKeyIds
        val isEnterKey = key.id == enter.id

        if (isSpaceKey || isEnterKey) handleAutoCapitalization()

        if (key.remountOnTap) remount() else invalidate()
    }

    private val layoutSwitcherIds = setOf(
        changeToSymbols.id,
        changeToEnglish.id,
        changeToKorean.id,
        changeToNumbers.id,
        changeToSymbolsFromNumbers.id,
        changeToLastLetters.id,
    )

    private fun isLayoutSwitcher(key: Key): Boolean = key.id in layoutSwitcherIds

    private fun handlePanGesture(touch: Touch, phase: Phase) {
        val button = touch.button ?: return
        val key = button.key
        val translationX = touch.translationX
        val translationY = touch.translationY

        // Swiping down from the center top edge hides the keyboard
        if (phase == Phase.BEGAN) {
            touch.isDismissCandidate = isInDismissZone(touch.downX, touch.downY)
            touch.didDismiss = false
        }
        if (touch.isDismissCandidate) {
            if (touch.didDismiss) return
            if (isDismissSwipe(translationX, translationY)) {
                touch.didDismiss = true
                provideFeedback()
                service.hideKeyboard()
                return
            }
        }

        val isInside = button.frame.contains(touch.x, touch.y)

        // Tapping the symbols key opens the symbols layout. Swiping up from
        // it opens the number pad instead.
        if (key.id == changeToSymbols.id) {
            if (phase == Phase.ENDED) {
                val isSwipeUp = -translationY > numbersSwipeDistance &&
                    abs(translationY) > abs(translationX)
                if (isSwipeUp) {
                    provideFeedback()
                    keyInputContext.setKeySet(KeySetName.NUMBERS)
                    remount()
                } else if (isInside) {
                    onTouchUpInside(button)
                }
            }
            return
        }

        val isUtilKey = key is UtilKey
        val isBackSpace = key.id == backSpace.id || key.id == hangulBackSpace.id
        if (isUtilKey && !isBackSpace) {
            // A slightly moved tap on a utility key still counts as a tap
            val isSmallMove = hypot(translationX, translationY) < utilKeyTapSlop
            if (phase == Phase.ENDED && isInside && isSmallMove) {
                onTouchUpInside(button)
            }
            return
        }

        if (phase == Phase.BEGAN) {
            touch.lastPanTimestamp = null
            touch.lastUpdatedPanTranslationX = 0f
            touch.backSpaceCache.clear()
            touch.panAmount = 0
        } else if (phase == Phase.ENDED) {
            if (touch.panAmount == 0) onTouchUpInside(button)
        }

        // Swiping sideways moves the cursor, faster for faster swipes.
        // Swiping on backspace deletes text, and swiping back restores it.
        val currentTime = now()
        var offsetMultiplier = 30f
        val distance = translationX - touch.lastUpdatedPanTranslationX

        touch.lastPanTimestamp?.let { lastTimestamp ->
            val timeElapsed = (currentTime - lastTimestamp).toFloat()
            val speed = abs(distance / density / timeElapsed)
            offsetMultiplier *= max(min(speed / 300, 2f), 1f)
        }

        val viewWidth = if (width > 0) width else 1
        val offset = (distance / viewWidth * offsetMultiplier).toInt()
        if (offset == 0) return

        provideFeedback()
        document.beginBatchEdit()
        try {
            if (isBackSpace) {
                if (offset < 0) {
                    repeat(abs(offset)) {
                        val before = document.documentContextBeforeInput
                        val last = lastCharacter(before)
                        if (last != null) {
                            touch.backSpaceCache.insert(0, last)
                            document.deleteBackward()
                        }
                    }
                } else {
                    repeat(offset) {
                        val first = firstCharacter(touch.backSpaceCache)
                        if (first != null) {
                            touch.backSpaceCache.delete(0, first.length)
                            document.insertText(first)
                        }
                    }
                }
            } else {
                document.adjustTextPosition(offset)
            }
        } finally {
            document.endBatchEdit()
        }

        touch.lastUpdatedPanTranslationX = translationX
        touch.lastPanTimestamp = currentTime
        touch.panAmount += abs(offset)
    }

    private fun firstCharacter(text: CharSequence): String? {
        if (text.isEmpty()) return null
        val length = lengthOfFirstCharacters(text, 1)
        return text.substring(0, length)
    }

    /**
     * The area where a swipe down to hide the keyboard may start:
     * the upper half of the top row, around the horizontal center.
     */
    private fun isInDismissZone(x: Float, y: Float): Boolean {
        val isNearTop = y <= viewPadding + rowHeight * 0.5f
        val isCentered = abs(x - width / 2f) <= width * 0.2f
        return isNearTop && isCentered
    }

    private fun isDismissSwipe(translationX: Float, translationY: Float): Boolean =
        translationY > dismissSwipeDistance && translationY > abs(translationX) * 2

    /**
     * Swipes that don't start on a key, e.g. the top padding or the empty
     * center of the split layout. Only a downward swipe is recognized.
     */
    private fun handleDismissPan(touch: Touch) {
        if (!touch.isDismissCandidate || touch.didDismiss) return
        val translationX = touch.translationX
        val translationY = touch.translationY
        if (touch.state == TouchState.PENDING) {
            if (hypot(translationX, translationY) < touchSlop) return
            if (translationY > 0 && abs(translationY) > abs(translationX)) {
                touch.state = TouchState.PANNING
            } else {
                touch.isDismissCandidate = false
                return
            }
        }
        if (isDismissSwipe(translationX, translationY)) {
            touch.didDismiss = true
            provideFeedback()
            service.hideKeyboard()
        }
    }

    private fun onLongPressTimeout(touch: Touch) {
        if (touch.state != TouchState.PENDING) return
        if (touches.values.none { it === touch }) return
        touch.state = TouchState.LONG_PRESSED
        handleLongPress(touch, Phase.BEGAN)
    }

    private fun handleLongPress(touch: Touch, phase: Phase) {
        val button = touch.button ?: return
        val key = button.key

        // Long-pressing a layout switcher opens the system keyboard list
        if (isLayoutSwitcher(key)) {
            if (phase == Phase.BEGAN) {
                provideFeedback()
                service.showKeyboardList()
            }
            return
        }

        if (phase == Phase.ENDED) {
            touch.repeat?.let { removeCallbacks(it) }
            touch.repeat = null
            if (key.id != shift.id) {
                keyInputContext.isLongHold = false
                keyInputContext.isShifted = false
            }
            afterTap(button)
        }

        if (key.id == shift.id) return
        if (key.id == enter.id) return

        if (phase == Phase.BEGAN) {
            keyInputContext.isLongHold = true
            if (keyInputContext.tapHistory.peek(-1)?.context?.isShifted == true) {
                keyInputContext.isShifted = true
            }

            provideFeedback()
            tap(button)

            // Keeps typing the key while it is held
            val repeat = object : Runnable {
                override fun run() {
                    provideFeedback()
                    tap(button)
                    postDelayed(this, repeatInterval)
                }
            }
            touch.repeat = repeat
            postDelayed(repeat, repeatInterval)
        }
    }

    fun handleAutoCapitalization() {
        if (keyInputContext.keySetName != KeySetName.ENGLISH) return
        if (!service.allowsAutoCapitalization) return
        val before = document.documentContextBeforeInput
        val isEmpty = before.isNullOrEmpty()
        val last = before?.lastOrNull()
        val lastTwo = before?.takeLast(2)
        val isBeginningOfAll = isEmpty || last == null
        val isBeginningOfSentence = lastTwo == ". " || lastTwo == "? " || lastTwo == "! "
        val isBeginningOfParagraph = last == '\n'
        if (isBeginningOfAll || isBeginningOfSentence || isBeginningOfParagraph) {
            keyInputContext.isShifted = true
            invalidate()
        }
    }

    // endregion
}
