package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gw0 implements lq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final lw0 f6361;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ hw0 f6362;

    public gw0(hw0 hw0Var, lw0 lw0Var) {
        this.f6362 = hw0Var;
        this.f6361 = lw0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object, i.zw2] */
    @Override // i.lq0
    public final Object invoke() {
        Throwable th;
        hw0 hw0Var = this.f6362;
        lw0 lw0Var = this.f6361;
        vg0 vg0Var = vg0.INTERNAL_ERROR;
        IOException iOException = null;
        try {
            try {
                if (!lw0Var.m6924(true, this)) {
                    throw new IOException("Required SETTINGS preface not received");
                }
                do {
                } while (lw0Var.m6924(false, this));
                vg0 vg0Var2 = vg0.NO_ERROR;
                try {
                    vg0Var = vg0.CANCEL;
                    hw0Var.m5950(vg0Var2, vg0Var, null);
                } catch (IOException e) {
                    iOException = e;
                    vg0 vg0Var3 = vg0.PROTOCOL_ERROR;
                    hw0Var.m5950(vg0Var3, vg0Var3, iOException);
                    te3.m9321(lw0Var);
                    this = zw2.f17509;
                    return this;
                }
            } catch (Throwable th2) {
                th = th2;
                hw0Var.m5950(this, vg0Var, iOException);
                te3.m9321(lw0Var);
                throw th;
            }
        } catch (IOException e2) {
            iOException = e2;
        } catch (Throwable th3) {
            th = th3;
            this = vg0Var;
            hw0Var.m5950(this, vg0Var, iOException);
            te3.m9321(lw0Var);
            throw th;
        }
        te3.m9321(lw0Var);
        this = zw2.f17509;
        return this;
    }
}
