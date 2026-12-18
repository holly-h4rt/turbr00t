package acr.browser.lightning.constant;

import android.content.Context;
import android.graphics.Color;
import i.d43;
import i.m31;
import i.vs1;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class StartPageTheme {
    private static final StartPageTheme INSTANCE = new StartPageTheme();
    private static final Palette PAGE = new Palette(rgb(255, 255, 255), rgb(255, 255, 255), rgb(251, m31.DEFAULT_SWIPE_ANIMATION_DURATION, 248), rgb(28, 27, 27), rgb(R.styleable.AppCompatTheme_viewInflaterClass, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 95), rgb(R.styleable.AppCompatTheme_windowActionModeOverlay, 90, 25), rgb(255, 255, 255), rgb(R.styleable.AppCompatTheme_windowFixedWidthMajor, R.styleable.AppCompatTheme_toolbarStyle, 99), rgb(235, 230, 222), rgb(248, 246, 243), rgb(238, 238, 238), rgb(0, 0, 0), rgb(246, 243, 239), 0);

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Palette {
        private final int accent;
        private final int background;
        private final int border;
        private final int chipBackground;
        private final int hoverBackground;
        private final int icon;
        private final int muted;
        private final int onAccent;
        private final int surface;
        private final int surfaceHigh;
        private final int text;
        private final int tileIconBackground;
        private final int tileIconForeground;

        private Palette(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            this.background = i2;
            this.surface = i3;
            this.surfaceHigh = i4;
            this.text = i5;
            this.muted = i6;
            this.accent = i7;
            this.onAccent = i8;
            this.icon = i9;
            this.border = i10;
            this.chipBackground = i11;
            this.tileIconBackground = i12;
            this.tileIconForeground = i13;
            this.hoverBackground = i14;
        }

        public /* synthetic */ Palette(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            this(i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String cssVariables() {
            return "--page-bg:" + StartPageTheme.toCssColor(this.background) + ";--surface:" + StartPageTheme.toCssColor(this.surface) + ";--surface-high:" + StartPageTheme.toCssColor(this.surfaceHigh) + ";--text:" + StartPageTheme.toCssColor(this.text) + ";--muted:" + StartPageTheme.toCssColor(this.muted) + ";--accent:" + StartPageTheme.toCssColor(this.accent) + ";--accent-rgb:" + Color.red(this.accent) + "," + Color.green(this.accent) + "," + Color.blue(this.accent) + ";--on-accent:" + StartPageTheme.toCssColor(this.onAccent) + ";--icon:" + StartPageTheme.toCssColor(this.icon) + ";--border:" + StartPageTheme.toCssColor(this.border) + ";--chip-bg:" + StartPageTheme.toCssColor(this.chipBackground) + ";--tile-icon-bg:" + StartPageTheme.toCssColor(this.tileIconBackground) + ";--tile-icon-fg:" + StartPageTheme.toCssColor(this.tileIconForeground) + ";--hover-bg:" + StartPageTheme.toCssColor(this.hoverBackground);
        }
    }

    private StartPageTheme() {
    }

    public static StartPageTheme from(Context context) {
        return INSTANCE;
    }

    private static int opaque(int i2) {
        return Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    private static int rgb(int i2, int i3, int i4) {
        return Color.rgb(i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String toCssColor(int i2) {
        return d43.m4568(opaque(i2));
    }

    public String cssVariables() {
        return vs1.m9757(new StringBuilder(":root{"), PAGE.cssVariables(), "}");
    }
}
