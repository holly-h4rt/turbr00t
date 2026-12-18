package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w02 implements j43 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ View f15513;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15514;

    public /* synthetic */ w02(int i2, View view) {
        this.f15514 = i2;
        this.f15513 = view;
    }

    @Override // i.j43
    /* renamed from: ۦۖۢ */
    public final void mo3378(k43 k43Var) {
        int i2 = this.f15514;
        View view = this.f15513;
        (i2 != 0 ? (y02) view : (x02) view).invalidate();
    }
}
