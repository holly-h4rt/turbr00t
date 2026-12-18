package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class mc0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9551;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ qc0 f9552;

    public /* synthetic */ mc0(qc0 qc0Var, int i2) {
        this.f9551 = i2;
        this.f9552 = qc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f9551;
        qc0 qc0Var = this.f9552;
        if (i2 == 0) {
            try {
                qc0Var.m8417(qc0Var.f12194.getAdditionalFieldsMap());
                qc0Var.m8441();
                qc0Var.m8464();
                return;
            } catch (q80 e) {
                if (qc0Var.m8419()) {
                    return;
                }
                qc0Var.f12184 = false;
                qc0Var.f12225 = false;
                qc0Var.f12190 = e.f12082;
                qc0Var.f12194.setState(qc0Var.f12190);
                qc0Var.m8446(true);
                qc0Var.f12179.m10266(e, qc0Var.f12190, 0);
                return;
            }
        }
        try {
            if (i2 == 1) {
                synchronized (qc0Var) {
                    Iterator it = qc0Var.f12192.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((pa0) it.next()).f11606.get() != 105) {
                            qc0Var.m8410();
                            break;
                        }
                    }
                }
                return;
            }
            if (i2 == 2) {
                qc0Var.getClass();
                qc0Var.f12197.m7428(qc0Var.f12194, qc0Var.f12201 ? null : d43.m4300(qc0Var.f12187.values()));
                return;
            }
            qc0Var.f12184 = false;
            qc0Var.f12212.set(true);
            try {
                synchronized (qc0Var.f12205) {
                    qc0Var.f12205.notifyAll();
                }
            } catch (Exception unused) {
            }
            qc0Var.m8443(0, false, false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
