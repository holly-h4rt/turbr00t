package i;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class us0 {
    private static volatile Choreographer choreographer;

    static {
        Object a62Var;
        try {
            a62Var = new ts0(m9545(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            a62Var = new a62(th);
        }
        if (a62Var instanceof a62) {
            a62Var = null;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Handler m9545(Looper looper) {
        Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        invoke.getClass();
        return (Handler) invoke;
    }
}
