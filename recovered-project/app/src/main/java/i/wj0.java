package i;

import java.io.Closeable;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class wj0 implements Closeable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final s61 f15796;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [i.s61] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    static {
        ?? r0;
        try {
            Class.forName("java.nio.file.Files");
            r0 = new Object();
        } catch (ClassNotFoundException unused) {
            r0 = new Object();
        }
        f15796 = r0;
        String str = zu1.f17489;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        bu0.m3837(property);
        ClassLoader classLoader = p52.class.getClassLoader();
        classLoader.getClass();
        new p52(classLoader);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m9806(zu1 zu1Var) {
        zu1Var.getClass();
        return mo7188(zu1Var) != null;
    }

    /* renamed from: ۦۖۛ */
    public abstract void mo7182(zu1 zu1Var);

    /* renamed from: ۦۖ۟ */
    public abstract void mo7183(zu1 zu1Var);

    /* renamed from: ۦۖ۠ */
    public abstract void mo7184(zu1 zu1Var, zu1 zu1Var2);

    /* renamed from: ۦۖۢ */
    public abstract nf2 mo7185(zu1 zu1Var);

    /* renamed from: ۦۗۖ */
    public abstract r61 mo7186(zu1 zu1Var);

    /* renamed from: ۦۗۢ */
    public abstract List mo7187(zu1 zu1Var);

    /* renamed from: ۦۗۦ */
    public abstract c30 mo7188(zu1 zu1Var);

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final c30 m9807(zu1 zu1Var) {
        zu1Var.getClass();
        c30 mo7188 = mo7188(zu1Var);
        if (mo7188 != null) {
            return mo7188;
        }
        l50.m6674(zu1Var, "no such file: ");
        return null;
    }

    /* renamed from: ۦۘۧ */
    public abstract fg2 mo7189(zu1 zu1Var);

    /* renamed from: ۦۘ۬ */
    public abstract nf2 mo7190(zu1 zu1Var);
}
