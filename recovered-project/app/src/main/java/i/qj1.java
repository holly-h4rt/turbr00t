package i;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qj1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final lj1 f12336;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final oj1 f12337;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final sj1 f12338;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final nj1 f12339;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f12340;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final mj1 f12341;

    static {
        bu0 bu0Var = new bu0(14, (byte) 0);
        g11 g11Var = j11.f7510;
        o42 o42Var = o42.f10534;
        List list = Collections.EMPTY_LIST;
        oj1 oj1Var = oj1.f10754;
        new kj1(bu0Var);
        sj1 sj1Var = sj1.f13502;
        vs1.m9751(0, 1, 2, 3, 4);
        q23.m8333(5);
    }

    public qj1(String str, lj1 lj1Var, nj1 nj1Var, mj1 mj1Var, sj1 sj1Var, oj1 oj1Var) {
        this.f12340 = str;
        this.f12339 = nj1Var;
        this.f12341 = mj1Var;
        this.f12338 = sj1Var;
        this.f12336 = lj1Var;
        this.f12337 = oj1Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qj1) {
                qj1 qj1Var = (qj1) obj;
                if (!Objects.equals(this.f12340, qj1Var.f12340) || !this.f12336.equals(qj1Var.f12336) || !Objects.equals(this.f12339, qj1Var.f12339) || !this.f12341.equals(qj1Var.f12341) || !Objects.equals(this.f12338, qj1Var.f12338) || !Objects.equals(this.f12337, qj1Var.f12337)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f12340.hashCode() * 31;
        nj1 nj1Var = this.f12339;
        int hashCode2 = (this.f12338.hashCode() + ((this.f12336.hashCode() + ((this.f12341.hashCode() + ((hashCode + (nj1Var != null ? nj1Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        this.f12337.getClass();
        return hashCode2;
    }
}
