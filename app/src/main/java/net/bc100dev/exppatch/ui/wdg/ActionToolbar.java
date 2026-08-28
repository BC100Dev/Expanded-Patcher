package net.bc100dev.exppatch.ui.wdg;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import net.bc100dev.exppatch.R;

import com.google.android.material.appbar.AppBarLayout;

public class ActionToolbar extends AppBarLayout {

    private Toolbar toolbar;
    private int actionBarSize;

    public ActionToolbar(@NonNull Context context) {
        super(context);
        init(context);
    }

    public ActionToolbar(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ActionToolbar(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        toolbar = new Toolbar(context);

        int actionBarSize;
        TypedValue tv = new TypedValue();
        actionBarSize = context.getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarSize, tv, true)
                ? TypedValue.complexToDimensionPixelSize(tv.data, context.getResources().getDisplayMetrics())
                : LayoutParams.WRAP_CONTENT;

        toolbar.setLayoutParams(new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, actionBarSize));
        addView(toolbar);

        setBackgroundColor(context.getResources().getColor(R.color.colorPrimary, context.getTheme()));
    }

    public Toolbar getToolbar() {
        return toolbar;
    }

    private Drawable buildSplitDrawable(Context context, int statusBarHeight) {
        int totalHeight = statusBarHeight + actionBarSize;

        ColorDrawable darkLayer = new ColorDrawable(
                ContextCompat.getColor(context, R.color.colorPrimaryDark)
        );
        ColorDrawable primaryLayer = new ColorDrawable(
                ContextCompat.getColor(context, R.color.colorPrimary)
        );

        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{darkLayer, primaryLayer});

        layerDrawable.setLayerInset(0, 0, 0, 0, totalHeight - statusBarHeight);
        layerDrawable.setLayerInset(1, 0, statusBarHeight, 0, 0);

        return layerDrawable;
    }

    public void attachToActivity(AppCompatActivity activity) {
        Window window = activity.getWindow();

        if (android.os.Build.VERSION.SDK_INT >= 35) {
            WindowCompat.setDecorFitsSystemWindows(window, false);

            WindowInsetsControllerCompat insetsController =
                    WindowCompat.getInsetsController(window, window.getDecorView());
            insetsController.setAppearanceLightStatusBars(false);

            ViewCompat.setOnApplyWindowInsetsListener(this, (v, insets) -> {
                int statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top;

                ViewGroup.MarginLayoutParams toolbarParams =
                        (ViewGroup.MarginLayoutParams) toolbar.getLayoutParams();
                toolbarParams.topMargin = statusBarHeight;
                toolbar.setLayoutParams(toolbarParams);

                setBackground(buildSplitDrawable(activity, statusBarHeight));

                return insets;
            });

        } else {
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            window.setStatusBarColor(
                    ContextCompat.getColor(activity, R.color.colorPrimaryDark)
            );

            ViewCompat.setOnApplyWindowInsetsListener(this, (v, insets) -> {
                int statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top;

                ViewGroup.MarginLayoutParams toolbarParams =
                        (ViewGroup.MarginLayoutParams) toolbar.getLayoutParams();
                toolbarParams.topMargin = statusBarHeight;
                toolbar.setLayoutParams(toolbarParams);

                setBackground(buildSplitDrawable(activity, statusBarHeight));

                return insets;
            });
        }

        activity.setSupportActionBar(toolbar);
    }

}
