package i;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n83 extends o83 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f10113;

    @Override // i.o83
    /* renamed from: ۦۖ۬ */
    public final void mo6485(float f, View view) {
        Method method;
        if (view instanceof MotionLayout) {
            ((MotionLayout) view).setProgress(m7635(f));
            return;
        }
        if (this.f10113) {
            return;
        }
        try {
            method = view.getClass().getMethod("setProgress", Float.TYPE);
        } catch (NoSuchMethodException unused) {
            this.f10113 = true;
            method = null;
        }
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(m7635(f)));
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
    }
}
