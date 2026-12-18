package acr.browser.lightning.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.ContextThemeWrapper;
import com.turbr00t.idm.R;
import i.ei1;
import i.nm2;
import i.os;
import i.qk0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class BrowserPanelColors {
    public final int background;
    public final ColorStateList button;
    public final int content;
    public final int divider;
    public final int item;
    public final int ripple;
    public final int title;
    public final int widget;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Defaults extends ei1 {
        public Defaults(Context context) {
            super(context);
        }

        public BrowserPanelColors resolve() {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.context, this.theme == nm2.f10308 ? R.style.MD_Dark : R.style.MD_Light);
            int i2 = this.backgroundColor;
            if (i2 == 0) {
                i2 = qk0.m8594(this.context, R.attr.md_background_color, qk0.m8594(contextThemeWrapper, R.attr.colorBackgroundFloating, 0));
            }
            int i3 = i2;
            ColorStateList m8598 = this.positiveColorSet ? this.positiveColor : qk0.m8598(this.context, R.attr.md_positive_color, this.positiveColor);
            int m8594 = this.widgetColorSet ? this.widgetColor : qk0.m8594(this.context, R.attr.md_widget_color, this.widgetColor);
            int m85942 = this.titleColorSet ? this.titleColor : qk0.m8594(this.context, R.attr.md_title_color, qk0.m8594(contextThemeWrapper, android.R.attr.textColorPrimary, 0));
            int m85943 = this.contentColorSet ? this.contentColor : qk0.m8594(this.context, R.attr.md_content_color, qk0.m8594(contextThemeWrapper, android.R.attr.textColorSecondary, 0));
            return new BrowserPanelColors(i3, m85942, m85943, this.itemColorSet ? this.itemColor : qk0.m8594(this.context, R.attr.md_item_color, m85943), m8594, m8598, this.buttonRippleColor, this.dividerColorSet ? this.dividerColor : qk0.m8594(this.context, R.attr.md_divider_color, qk0.m8594(contextThemeWrapper, R.attr.md_divider, 0)), 0);
        }
    }

    private BrowserPanelColors(int i2, int i3, int i4, int i5, int i6, ColorStateList colorStateList, int i7, int i8) {
        this.background = i2;
        this.title = i3;
        this.content = i4;
        this.item = i5;
        this.widget = i6;
        this.button = colorStateList;
        this.ripple = i7;
        this.divider = i8;
    }

    public /* synthetic */ BrowserPanelColors(int i2, int i3, int i4, int i5, int i6, ColorStateList colorStateList, int i7, int i8, int i9) {
        this(i2, i3, i4, i5, i6, colorStateList, i7, i8);
    }

    public static BrowserPanelColors of(Activity activity) {
        return new Defaults(activity).resolve();
    }

    public int shade(float f) {
        int i2 = this.background;
        return os.m7754(i2, os.m7750(this.title, i2), f);
    }
}
