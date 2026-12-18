package i;

import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wi0 extends yi0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f15788;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long f15789;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final long f15790;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi0(List list, long j, long j2, boolean z) {
        super(list);
        list.getClass();
        this.f15789 = j;
        this.f15790 = j2;
        this.f15788 = z;
    }

    public final String toString() {
        return "Corner: vertex=" + ((Object) gl0.m5678(this.f15789)) + ", center=" + ((Object) gl0.m5678(this.f15790)) + ", convex=" + this.f15788;
    }

    @Override // i.yi0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final yi0 mo9805(fd1 fd1Var) {
        da1 m8490 = qe3.m8490();
        List list = this.f16769;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            m8490.add(((py) list.get(i2)).m8282(fd1Var));
        }
        return new wi0(qe3.m8497(m8490), e10.m5051(this.f15789, fd1Var), e10.m5051(this.f15790, fd1Var), this.f15788);
    }
}
