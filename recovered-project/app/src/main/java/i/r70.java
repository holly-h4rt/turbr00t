package i;

import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class r70 extends bm2 {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f12778;

    public r70(int i2) {
        super(0L, false);
        this.f12778 = i2;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object a62Var;
        int i2;
        try {
            bx mo8129 = mo8129();
            mo8129.getClass();
            p70 p70Var = (p70) mo8129;
            cx cxVar = p70Var.f11552;
            Object obj = p70Var.f11554;
            kx context = cxVar.getContext();
            Object m8543 = qe3.m8543(context, obj);
            a51 a51Var = null;
            tw2 m6897 = m8543 != qe3.f12270 ? lt2.m6897(cxVar, context, m8543) : null;
            try {
                kx context2 = cxVar.getContext();
                Object mo8130 = mo8130();
                Throwable mo8671 = mo8671(mo8130);
                if (mo8671 == null && ((i2 = this.f12778) == 1 || i2 == 2)) {
                    a51Var = (a51) context2.mo5993(p12.f11460);
                }
                if (a51Var == null || a51Var.isActive()) {
                    a62Var = mo8671 != null ? new a62(mo8671) : mo8672(mo8130);
                } else {
                    CancellationException mo3329 = a51Var.mo3329();
                    mo8673(mo3329);
                    a62Var = qk0.m8561(mo3329);
                }
                cxVar.resumeWith(a62Var);
                if (m6897 == null || m6897.m9404()) {
                    qe3.m8522(context, m8543);
                }
            } catch (Throwable th) {
                if (m6897 == null || m6897.m9404()) {
                    qe3.m8522(context, m8543);
                }
                throw th;
            }
        } catch (o70 e) {
            bd3.m3758(mo8129().getContext(), e.f10596);
        } catch (Throwable th2) {
            m8768(th2);
        }
    }

    /* renamed from: ۦۖ۠ */
    public Throwable mo8671(Object obj) {
        at atVar = obj instanceof at ? (at) obj : null;
        if (atVar != null) {
            return atVar.f2842;
        }
        return null;
    }

    /* renamed from: ۦۖۡ */
    public Object mo8672(Object obj) {
        return obj;
    }

    /* renamed from: ۦۖۢ */
    public abstract bx mo8129();

    /* renamed from: ۦۖۥ */
    public abstract Object mo8130();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m8768(Throwable th) {
        bd3.m3758(mo8129().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* renamed from: ۦۖ۬ */
    public void mo8673(CancellationException cancellationException) {
    }
}
