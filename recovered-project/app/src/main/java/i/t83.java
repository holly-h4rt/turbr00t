package i;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t83 extends u83 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f13874;

    @Override // i.u83
    /* renamed from: ۦۖۢ */
    public final boolean mo8373(float f, long j, View view, zf zfVar) {
        Method method;
        if (view instanceof MotionLayout) {
            ((MotionLayout) view).setProgress(m9452(f, j, view, zfVar));
        } else {
            if (this.f13874) {
                return false;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f13874 = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m9452(f, j, view, zfVar)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
        return this.f14496;
    }
}
