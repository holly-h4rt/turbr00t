package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class e70 extends d30 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f4898;

    public e70(xa3 xa3Var) {
        super(xa3Var);
        this.f4030 = xa3Var instanceof ot0 ? 2 : 3;
    }

    @Override // i.d30
    /* renamed from: ۦۖۢ */
    public final void mo4196(int i2) {
        if (this.f4034) {
            return;
        }
        this.f4034 = true;
        this.f4035 = i2;
        Iterator it = this.f4028.iterator();
        while (it.hasNext()) {
            x20 x20Var = (x20) it.next();
            x20Var.mo3666(x20Var);
        }
    }
}
