package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qs0 extends xa3 {
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m8695(d30 d30Var) {
        d30 d30Var2 = this.f16168;
        d30Var2.f4028.add(d30Var);
        d30Var.f4029.add(d30Var2);
    }

    @Override // i.xa3
    /* renamed from: ۦۖۚ */
    public final boolean mo3662() {
        return false;
    }

    @Override // i.xa3
    /* renamed from: ۦۖ۠ */
    public final void mo3663() {
        dw dwVar = this.f16169;
        int i2 = ((ps0) dwVar).f11808;
        int i3 = this.f16168.f4035;
        if (i2 == 1) {
            dwVar.f4670 = i3;
        } else {
            dwVar.f4671 = i3;
        }
    }

    @Override // i.xa3
    /* renamed from: ۦۖۡ */
    public final void mo3664() {
        this.f16168.m4198();
    }

    @Override // i.xa3
    /* renamed from: ۦۖۢ */
    public final void mo3665() {
        xa3 xa3Var;
        dw dwVar = this.f16169;
        ps0 ps0Var = (ps0) dwVar;
        int i2 = ps0Var.f11805;
        int i3 = ps0Var.f11809;
        int i4 = ps0Var.f11808;
        d30 d30Var = this.f16168;
        if (i4 == 1) {
            if (i2 != -1) {
                d30Var.f4029.add(dwVar.f4672.f4642.f16168);
                this.f16169.f4672.f4642.f16168.f4028.add(d30Var);
                d30Var.f4031 = i2;
            } else if (i3 != -1) {
                d30Var.f4029.add(dwVar.f4672.f4642.f16165);
                this.f16169.f4672.f4642.f16165.f4028.add(d30Var);
                d30Var.f4031 = -i3;
            } else {
                d30Var.f4037 = true;
                d30Var.f4029.add(dwVar.f4672.f4642.f16165);
                this.f16169.f4672.f4642.f16165.f4028.add(d30Var);
            }
            m8695(this.f16169.f4642.f16168);
            xa3Var = this.f16169.f4642;
        } else {
            if (i2 != -1) {
                d30Var.f4029.add(dwVar.f4672.f4640.f16168);
                this.f16169.f4672.f4640.f16168.f4028.add(d30Var);
                d30Var.f4031 = i2;
            } else if (i3 != -1) {
                d30Var.f4029.add(dwVar.f4672.f4640.f16165);
                this.f16169.f4672.f4640.f16165.f4028.add(d30Var);
                d30Var.f4031 = -i3;
            } else {
                d30Var.f4037 = true;
                d30Var.f4029.add(dwVar.f4672.f4640.f16165);
                this.f16169.f4672.f4640.f16165.f4028.add(d30Var);
            }
            m8695(this.f16169.f4640.f16168);
            xa3Var = this.f16169.f4640;
        }
        m8695(xa3Var.f16165);
    }

    @Override // i.x20
    /* renamed from: ۦۖ۫ */
    public final void mo3666(x20 x20Var) {
        d30 d30Var = this.f16168;
        if (!d30Var.f4039 || d30Var.f4034) {
            return;
        }
        d30Var.mo4196((int) ((((d30) d30Var.f4029.get(0)).f4035 * ((ps0) this.f16169).f11804) + 0.5f));
    }
}
