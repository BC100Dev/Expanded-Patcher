package net.bc100dev.exppatch.ui.wdg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import net.bc100dev.exppatch.R;

public class IconLabelView extends LinearLayout {

    private ImageView iconView;
    private TextView labelView;

    private int hoverColor = Color.TRANSPARENT;
    private int clickColor = Color.TRANSPARENT;
    private boolean isHovered = false;

    public IconLabelView(Context context) {
        super(context);
        init(context, null);
    }

    public IconLabelView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs);
    }

    public IconLabelView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        setOrientation(VERTICAL);
        setGravity(Gravity.CENTER_HORIZONTAL);

        iconView = new ImageView(context);
        labelView = new TextView(context);

        int iconSize = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, 24,
                context.getResources().getDisplayMetrics()
        );
        int iconPadding = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, 4,
                context.getResources().getDisplayMetrics()
        );

        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.IconLabelView);

            try {
                Drawable icon = a.getDrawable(R.styleable.IconLabelView_ilv_icon);
                String text = a.getString(R.styleable.IconLabelView_ilv_text);
                int textColor = a.getColor(R.styleable.IconLabelView_ilv_textColor, 0xFF000000);
                iconSize = (int) a.getDimension(R.styleable.IconLabelView_ilv_iconSize, iconSize);
                iconPadding = (int) a.getDimension(R.styleable.IconLabelView_ilv_iconPadding, iconPadding);
                hoverColor = a.getColor(R.styleable.IconLabelView_ilv_hoverColor, Color.TRANSPARENT);
                clickColor = a.getColor(R.styleable.IconLabelView_ilv_clickColor, Color.TRANSPARENT);

                if (icon != null)
                    iconView.setImageDrawable(icon);

                if (text != null)
                    labelView.setText(text);

                labelView.setTextColor(textColor);
            } finally {
                a.recycle();
            }
        }

        LayoutParams iconParams = new LayoutParams(iconSize, iconSize);
        iconView.setLayoutParams(iconParams);

        LayoutParams labelParams = new LayoutParams(
                LayoutParams.WRAP_CONTENT,
                LayoutParams.WRAP_CONTENT
        );
        labelView.setLayoutParams(labelParams);
        labelView.setPadding(0, iconPadding, 0, 0);
        labelView.setGravity(Gravity.CENTER);

        addView(iconView);
        addView(labelView);

        applyClickColor();
        applyHoverListener();
    }

    @SuppressLint("ClickableViewAccessibility")
    private void applyClickColor() {
        if (clickColor == Color.TRANSPARENT)
            return;

        setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN ->
                        setBackgroundColor(clickColor != Color.TRANSPARENT ? clickColor : Color.TRANSPARENT);
                case MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL ->
                        setBackgroundColor(isHovered ? hoverColor : Color.TRANSPARENT);
                case MotionEvent.ACTION_MOVE -> {
                    float x = event.getX();
                    float y = event.getY();

                    if (x < 0 || x > v.getWidth() || y < 0 || y > v.getHeight())
                        setBackgroundColor(isHovered ? hoverColor : Color.TRANSPARENT);
                }
            }
            return false;
        });
    }

    private void applyHoverListener() {
        if (hoverColor == Color.TRANSPARENT)
            return;

        setOnHoverListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_HOVER_ENTER -> {
                    isHovered = true;
                    setBackgroundColor(hoverColor);
                }
                case MotionEvent.ACTION_HOVER_EXIT -> {
                    isHovered = false;
                    setBackgroundColor(Color.TRANSPARENT);
                }
            }
            return false;
        });
    }

    public void setIcon(Drawable drawable) {
        iconView.setImageDrawable(drawable);
    }

    public void setIcon(int resId) {
        iconView.setImageResource(resId);
    }

    public void setLabel(String text) {
        labelView.setText(text);
    }

    public void setLabel(int resId) {
        labelView.setText(resId);
    }

    public void setIconSize(int sizeDp) {
        int px = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, sizeDp,
                getContext().getResources().getDisplayMetrics()
        );
        LayoutParams params = (LayoutParams) iconView.getLayoutParams();
        params.width = px;
        params.height = px;
        iconView.setLayoutParams(params);
    }

    public void setLabelTextColor(int color) {
        labelView.setTextColor(color);
    }

}
