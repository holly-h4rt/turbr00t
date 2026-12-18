package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vd extends aj0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ aj0 f15170;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ cr f15171;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f15172;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(yy yyVar, aj0 aj0Var, int i2, cr crVar) {
        super(1);
        this.f15170 = aj0Var;
        this.f15172 = i2;
        this.f15171 = crVar;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        return this.f15170.isCancelled();
    }

    @Override // i.aj0
    /* renamed from: ۦۖۢ */
    public final void mo3505(Object obj) {
        mj0 mj0Var = (mj0) obj;
        aj0 aj0Var = this.f15170;
        if (mj0Var != null) {
            ArrayList arrayList = mj0Var.f9666;
            int size = arrayList.size();
            int i2 = this.f15172;
            if (size > i2) {
                ArrayList arrayList2 = new ArrayList(arrayList);
                Collections.sort(arrayList2, Comparator.comparingLong(new ud(0)));
                int size2 = arrayList2.size() - i2;
                ArrayList arrayList3 = new ArrayList();
                for (int i3 = 0; i3 < size2; i3++) {
                    arrayList3.add(((mc) arrayList2.get(i3)).f9548);
                }
                if (!arrayList3.isEmpty()) {
                    this.f15171.mo4052(arrayList3, aj0Var);
                    return;
                }
            }
        }
        aj0Var.m3506(null);
    }

    @Override // i.aj0
    /* renamed from: ۦۖۨ */
    public final void mo3508(String str) {
        this.f15170.m3504(str);
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۫ */
    public final void mo3509() {
        this.f15170.mo3509();
    }
}
