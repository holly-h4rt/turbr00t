package i;

import android.os.CancellationSignal;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sn {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f13543;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public rn f13544;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f13545;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public CancellationSignal f13546;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9180(rn rnVar) {
        synchronized (this) {
            while (this.f13543) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f13544 != rnVar) {
                this.f13544 = rnVar;
                if (this.f13545) {
                    rnVar.onCancel();
                }
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9181() {
        synchronized (this) {
            if (this.f13545) {
                return;
            }
            this.f13545 = true;
            this.f13543 = true;
            rn rnVar = this.f13544;
            CancellationSignal cancellationSignal = this.f13546;
            if (rnVar != null) {
                try {
                    rnVar.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f13543 = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
            synchronized (this) {
                this.f13543 = false;
                notifyAll();
            }
        }
    }
}
