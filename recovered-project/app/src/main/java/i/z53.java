package i;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class z53 {
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m10315(View view, tr1 tr1Var) {
        y53 y53Var = tr1Var != null ? new y53(view, tr1Var) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, y53Var);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null) {
            if (y53Var != null) {
                view.setOnApplyWindowInsetsListener(y53Var);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            }
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m10316(View view, String str) {
        view.setTransitionName(str);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m10317(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m10318(View view, float f) {
        view.setElevation(f);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m10319(View view) {
        view.stopNestedScroll();
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m10320(View view, float f) {
        view.setTranslationZ(f);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static float m10321(View view) {
        return view.getElevation();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static String m10322(View view) {
        return view.getTransitionName();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static PorterDuff.Mode m10323(View view) {
        return view.getBackgroundTintMode();
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static boolean m10324(View view) {
        return view.isNestedScrollingEnabled();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m10325(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static float m10326(View view) {
        return view.getTranslationZ();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static float m10327(View view) {
        return view.getZ();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static ac3 m10328(View view, ac3 ac3Var, Rect rect) {
        WindowInsets m3445 = ac3Var.m3445();
        if (m3445 != null) {
            return ac3.m3442(view, view.computeSystemWindowInsets(m3445, rect));
        }
        rect.setEmpty();
        return ac3Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m10329(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static ColorStateList m10330(View view) {
        return view.getBackgroundTintList();
    }
}
