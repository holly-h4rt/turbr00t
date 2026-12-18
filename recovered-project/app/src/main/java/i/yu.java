package i;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yu implements n72, zn1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final n72 f16986;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final zn1 f16987;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Throwable f16988;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public kx f16989;

    public yu(n72 n72Var) {
        co1 co1Var = new co1();
        n72Var.getClass();
        this.f16986 = n72Var;
        this.f16987 = co1Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f16986.close();
    }

    public final String toString() {
        return this.f16986.toString();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m10221(StringBuilder sb) {
        if (this.f16989 == null && this.f16988 == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
            return;
        }
        sb.append("\t\tStatus: Acquired connection");
        sb.append('\n');
        kx kxVar = this.f16989;
        if (kxVar != null) {
            sb.append("\t\tCoroutine: " + kxVar);
            sb.append('\n');
        }
        Throwable th = this.f16988;
        if (th != null) {
            sb.append("\t\tAcquired:");
            sb.append('\n');
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            printWriter.flush();
            String stringWriter2 = stringWriter.toString();
            stringWriter2.getClass();
            Iterator it = lr.m6830(1, cj2.m3981(stringWriter2)).iterator();
            while (it.hasNext()) {
                sb.append("\t\t" + ((String) it.next()));
                sb.append('\n');
            }
        }
    }

    @Override // i.zn1
    /* renamed from: ۦۖ۠ */
    public final Object mo4019(cx cxVar) {
        return this.f16987.mo4019(cxVar);
    }

    @Override // i.zn1
    /* renamed from: ۦۖۢ */
    public final void mo4021(Object obj) {
        this.f16987.mo4021(null);
    }

    @Override // i.n72
    /* renamed from: ۦۘۗ */
    public final p72 mo6558(String str) {
        str.getClass();
        return this.f16986.mo6558(str);
    }
}
