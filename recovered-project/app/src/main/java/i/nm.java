package i;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.util.Collection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nm implements Closeable, Flushable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final n70 f10300;

    public nm(File file) {
        s61 s61Var = wj0.f15796;
        String str = zu1.f17489;
        zu1 m3835 = bu0.m3835(file);
        s61Var.getClass();
        em2 em2Var = em2.f5136;
        em2Var.getClass();
        this.f10300 = new n70(s61Var, m3835, em2Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10300.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.f10300.flush();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m7551(ma maVar) {
        maVar.getClass();
        n70 n70Var = this.f10300;
        String m6293 = ji.m6293((tw0) maVar.f9495);
        synchronized (n70Var) {
            m6293.getClass();
            n70Var.m7481();
            n70Var.m7485();
            n70.m7480(m6293);
            j70 j70Var = (j70) n70Var.f10044.get(m6293);
            if (j70Var != null) {
                n70Var.m7493(j70Var);
                if (n70Var.f10029 <= n70Var.f10033) {
                    n70Var.f10039 = false;
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7552() {
        n70 n70Var = this.f10300;
        synchronized (n70Var) {
            n70Var.m7481();
            Collection values = n70Var.f10044.values();
            values.getClass();
            for (j70 j70Var : (j70[]) values.toArray(new j70[0])) {
                j70Var.getClass();
                n70Var.m7493(j70Var);
            }
            n70Var.f10039 = false;
        }
    }
}
