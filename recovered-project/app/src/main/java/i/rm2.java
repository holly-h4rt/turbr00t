package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class rm2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ThreadLocal f12969 = new ThreadLocal();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ah0 m8840() {
        ThreadLocal threadLocal = f12969;
        ah0 ah0Var = (ah0) threadLocal.get();
        if (ah0Var != null) {
            return ah0Var;
        }
        zh zhVar = new zh(Thread.currentThread());
        threadLocal.set(zhVar);
        return zhVar;
    }
}
