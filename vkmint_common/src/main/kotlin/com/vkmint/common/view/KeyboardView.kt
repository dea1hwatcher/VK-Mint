package com.vkmint.common.view

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import androidx.annotation.LayoutRes
import com.vkmint.common.R

class KeyboardView : FrameLayout {
    private var mOnKeyboardClickListener: OnKeyboardClickListener? = null

    constructor(context: Context) : super(context) {
        init(context, null)
    }

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs) {
        init(context, attrs)
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(
        context,
        attrs,
        defStyleAttr
    ) {
        init(context, attrs)
    }

    private fun init(context: Context, attrs: AttributeSet?) {
        @LayoutRes val layoutRes: Int
        val a = context.theme.obtainStyledAttributes(attrs, R.styleable.KeyboardView, 0, 0)
        try {
            layoutRes = a.getResourceId(R.styleable.KeyboardView_keyboard_layout, 0)
        } finally {
            a.recycle()
        }
        check(layoutRes != 0) { "KeyboardView requires app:keyboard_layout attribute" }
        LayoutInflater.from(context).inflate(layoutRes, this, true)
        val digitsButtons = arrayOfNulls<View>(10)
        digitsButtons[0] = findViewById(context.resources.getIdentifier("button0", "id", context.packageName))
        digitsButtons[1] = findViewById(context.resources.getIdentifier("button1", "id", context.packageName))
        digitsButtons[2] = findViewById(context.resources.getIdentifier("button2", "id", context.packageName))
        digitsButtons[3] = findViewById(context.resources.getIdentifier("button3", "id", context.packageName))
        digitsButtons[4] = findViewById(context.resources.getIdentifier("button4", "id", context.packageName))
        digitsButtons[5] = findViewById(context.resources.getIdentifier("button5", "id", context.packageName))
        digitsButtons[6] = findViewById(context.resources.getIdentifier("button6", "id", context.packageName))
        digitsButtons[7] = findViewById(context.resources.getIdentifier("button7", "id", context.packageName))
        digitsButtons[8] = findViewById(context.resources.getIdentifier("button8", "id", context.packageName))
        digitsButtons[9] = findViewById(context.resources.getIdentifier("button9", "id", context.packageName))
        for (i in digitsButtons.indices) {
            digitsButtons[i]?.setOnClickListener {
                onDigitButtonClick(i)
            }
        }
        val backspaceId = context.resources.getIdentifier("buttonBackspace", "id", context.packageName)
        if (backspaceId != 0) {
            findViewById<View>(backspaceId)?.setOnClickListener {
                mOnKeyboardClickListener?.onBackspaceClick()
            }
        }
        val fingerprintId = context.resources.getIdentifier("buttonFingerprint", "id", context.packageName)
        if (fingerprintId != 0) {
            findViewById<View>(fingerprintId)?.setOnClickListener {
                mOnKeyboardClickListener?.onFingerPrintClick()
            }
        }
    }

    private fun onDigitButtonClick(num: Int) {
        mOnKeyboardClickListener?.onButtonClick(num)
    }

    fun setOnKeyboardClickListener(onKeyboardClickListener: OnKeyboardClickListener?) {
        mOnKeyboardClickListener = onKeyboardClickListener
    }

    interface OnKeyboardClickListener {
        fun onButtonClick(number: Int)
        fun onBackspaceClick()
        fun onFingerPrintClick()
    }
}
