package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hp extends gp {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ul0 f6804;

    public hp(ul0 ul0Var, kx kxVar, int i2, al alVar) {
        super(kxVar, i2, alVar);
        this.f6804 = ul0Var;
    }

    @Override // i.gp
    public final String toString() {
        return this.f6804 + " -> " + super.toString();
    }

    @Override // i.gp
    /* renamed from: ۦۖۢ */
    public final gp mo5180(kx kxVar, int i2, al alVar) {
        return new hp(this.f6804, kxVar, i2, alVar);
    }

    @Override // i.gp, i.ul0
    /* renamed from: ۦۖۨ */
    public final Object mo3458(wl0 wl0Var, bx bxVar) {
        Object mo3458;
        int i2 = this.f6268;
        ux uxVar = ux.f14912;
        zw2 zw2Var = zw2.f17509;
        if (i2 == -3) {
            kx context = bxVar.getContext();
            Boolean bool = Boolean.FALSE;
            us usVar = new us(2);
            kx kxVar = this.f6267;
            kx mo5989 = !((Boolean) kxVar.mo6005(bool, usVar)).booleanValue() ? context.mo5989(kxVar) : lt2.m6887(context, kxVar, false);
            if (y21.m9980(mo5989, context)) {
                mo3458 = this.f6804.mo3458(wl0Var, bxVar);
                if (mo3458 != uxVar) {
                    mo3458 = zw2Var;
                }
                if (mo3458 != uxVar) {
                    return zw2Var;
                }
            } else {
                p12 p12Var = p12.f11452;
                if (y21.m9980(mo5989.mo5993(p12Var), context.mo5993(p12Var))) {
                    kx context2 = bxVar.getContext();
                    if (!(wl0Var instanceof ad2) && !(wl0Var instanceof bq1)) {
                        wl0Var = new jm0(wl0Var, context2);
                    }
                    mo3458 = ji.m6299(mo5989, wl0Var, qe3.m8539(mo5989), new xb(this, null, 3), bxVar);
                    if (mo3458 != uxVar) {
                        return zw2Var;
                    }
                }
            }
            return mo3458;
        }
        mo3458 = super.mo3458(wl0Var, bxVar);
        if (mo3458 != uxVar) {
            return zw2Var;
        }
        return mo3458;
    }

    @Override // i.gp
    /* renamed from: ۦۖ۬ */
    public final Object mo5181(qy1 qy1Var, bx bxVar) {
        Object mo3458 = this.f6804.mo3458(new ad2(qy1Var), bxVar);
        zw2 zw2Var = zw2.f17509;
        ux uxVar = ux.f14912;
        if (mo3458 != uxVar) {
            mo3458 = zw2Var;
        }
        return mo3458 == uxVar ? mo3458 : zw2Var;
    }
}
