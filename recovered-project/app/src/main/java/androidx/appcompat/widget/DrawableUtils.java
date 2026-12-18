package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import i.c53;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DrawableUtils {
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private static final int[] EMPTY_STATE_SET = new int[0];
    public static final Rect INSETS_NONE = new Rect();

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Api18Impl {
        private static final Field sBottom;
        private static final Method sGetOpticalInsets;
        private static final Field sLeft;
        private static final boolean sReflectionSuccessful;
        private static final Field sRight;
        private static final Field sTop;

        /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z;
            Class<?> cls;
            try {
                cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", null);
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                method = null;
            }
            try {
                field = cls.getField("left");
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                field = null;
                field2 = null;
                field3 = null;
                field4 = null;
                z = false;
                if (z) {
                }
            }
            try {
                field2 = cls.getField("top");
                try {
                    field3 = cls.getField("right");
                    try {
                        field4 = cls.getField("bottom");
                        z = true;
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused3) {
                        field4 = null;
                        z = false;
                        if (z) {
                        }
                    }
                } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused4) {
                    field3 = null;
                }
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused5) {
                field2 = null;
                field3 = null;
                field4 = null;
                z = false;
                if (z) {
                }
            }
            if (z) {
                sGetOpticalInsets = null;
                sLeft = null;
                sTop = null;
                sRight = null;
                sBottom = null;
                sReflectionSuccessful = false;
                return;
            }
            sGetOpticalInsets = method;
            sLeft = field;
            sTop = field2;
            sRight = field3;
            sBottom = field4;
            sReflectionSuccessful = true;
        }

        private Api18Impl() {
        }

        public static Rect getOpticalInsets(Drawable drawable) {
            return DrawableUtils.INSETS_NONE;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Api29Impl {
        private Api29Impl() {
        }

        public static Insets getOpticalInsets(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    private DrawableUtils() {
    }

    public static boolean canSafelyMutateDrawable(Drawable drawable) {
        return true;
    }

    public static void fixDrawable(Drawable drawable) {
        String name = drawable.getClass().getName();
        if (Build.VERSION.SDK_INT >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        forceDrawableStateChange(drawable);
    }

    private static void forceDrawableStateChange(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(CHECKED_STATE_SET);
        } else {
            drawable.setState(EMPTY_STATE_SET);
        }
        drawable.setState(state);
    }

    public static Rect getOpticalBounds(Drawable drawable) {
        int i2;
        int i3;
        Insets opticalInsets = Api29Impl.getOpticalInsets(drawable);
        i2 = opticalInsets.left;
        int m3928 = c53.m3928(opticalInsets);
        int m3925 = c53.m3925(opticalInsets);
        i3 = opticalInsets.bottom;
        return new Rect(i2, m3928, m3925, i3);
    }

    public static PorterDuff.Mode parseTintMode(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
