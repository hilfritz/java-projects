package com.app.psone.pages;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;

import com.app.psone.R;

public class MhTextViewWithBlackBorder extends androidx.appcompat.widget.AppCompatTextView {
    private float strokeWidth = 0f;
    private int strokeColor = 0;
    private float letterSpacing = 0f;

    private final Paint textPaint = new Paint();
    private final Paint strokePaint = new Paint();

    public MhTextViewWithBlackBorder(Context context) {
        super(context);
        init();
    }

    public MhTextViewWithBlackBorder(Context context, AttributeSet attrs) {
        super(context, attrs);
        initAttributes(attrs);
        init();
    }

    public MhTextViewWithBlackBorder(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initAttributes(attrs);
        init();
    }

    private void initAttributes(AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArray = getContext().obtainStyledAttributes(attrs, R.styleable.MhTextViewWithBlackBorder);

            strokeWidth = typedArray.getDimension(R.styleable.MhTextViewWithBlackBorder_strokeWidth, 0f);
            strokeColor = typedArray.getColor(R.styleable.MhTextViewWithBlackBorder_strokeColor, getCurrentTextColor());
            letterSpacing = typedArray.getFloat(R.styleable.MhTextViewWithBlackBorder_letterSpacing, 0f);

            typedArray.recycle();
        }
    }

    private void init() {
        textPaint.setColor(getCurrentTextColor());
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTextSize(getTextSize());
        textPaint.setLetterSpacing(letterSpacing);

        strokePaint.setColor(strokeColor);
        strokePaint.setStyle(Paint.Style.STROKE);
        strokePaint.setTextSize(getTextSize());
        strokePaint.setStrokeWidth(strokeWidth);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        String text = getText().toString();
        float x = getPaddingLeft();
        float y = getBaseline();

        for (int i = 0; i < text.length(); i++) {
            float charWidth = textPaint.measureText(String.valueOf(text.charAt(i)));

            // Draw the character with stroke
            canvas.drawText(String.valueOf(text.charAt(i)), x, y, strokePaint);
            canvas.drawText(String.valueOf(text.charAt(i)), x, y, textPaint);

            // Move the starting point for the next character
            x += charWidth;
        }
    }

    public void setStrokeWidth(float width) {
        strokeWidth = width;
        strokePaint.setStrokeWidth(strokeWidth);
        invalidate();
    }

    public void setStrokeColor(int color) {
        strokeColor = color;
        strokePaint.setColor(strokeColor);
        invalidate();
    }

    public void setLetterSpacing(float spacing) {
        letterSpacing = spacing;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            textPaint.setLetterSpacing(letterSpacing);
        }
        invalidate();
    }
}
