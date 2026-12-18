package i;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d73 extends e73 {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f4267;

    @Override // i.e73
    /* renamed from: ۦۖ۠ */
    public final void mo3370(float f, View view) {
        Method method;
        if (view instanceof MotionLayout) {
            ((MotionLayout) view).setProgress(m5089(f));
            return;
        }
        if (this.f4267) {
            return;
        }
        try {
            method = view.getClass().getMethod("setProgress", Float.TYPE);
        } catch (NoSuchMethodException unused) {
            this.f4267 = true;
            method = null;
        }
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(m5089(f)));
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
    }
}
