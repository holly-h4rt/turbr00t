package i;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.turbr00t.idm.R;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fb3 extends jb3 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final PathInterpolator f5487 = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final ni0 f5488 = new ni0();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final DecelerateInterpolator f5489 = new DecelerateInterpolator(1.5f);

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final AccelerateInterpolator f5490 = new AccelerateInterpolator(1.5f);

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static cb3 m5334(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof eb3) {
            return ((eb3) tag).f4978;
        }
        return null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m5335(View view, kb3 kb3Var) {
        cb3 m5334 = m5334(view);
        if (m5334 != null) {
            m5334.onEnd(kb3Var);
            if (m5334.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m5335(viewGroup.getChildAt(i2), kb3Var);
            }
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m5336(View view, kb3 kb3Var, bb3 bb3Var) {
        cb3 m5334 = m5334(view);
        if (m5334 != null) {
            m5334.onStart(kb3Var, bb3Var);
            if (m5334.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m5336(viewGroup.getChildAt(i2), kb3Var, bb3Var);
            }
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static WindowInsets m5337(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) == null ? view.onApplyWindowInsets(windowInsets) : windowInsets;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m5338(View view, kb3 kb3Var, ac3 ac3Var, boolean z) {
        cb3 m5334 = m5334(view);
        if (m5334 != null) {
            m5334.mDispachedInsets = ac3Var;
            if (!z) {
                m5334.onPrepare(kb3Var);
                z = m5334.getDispatchMode() == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m5338(viewGroup.getChildAt(i2), kb3Var, ac3Var, z);
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m5339(View view, ac3 ac3Var, List list) {
        cb3 m5334 = m5334(view);
        if (m5334 != null) {
            ac3Var = m5334.onProgress(ac3Var, list);
            if (m5334.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m5339(viewGroup.getChildAt(i2), ac3Var, list);
            }
        }
    }
}
