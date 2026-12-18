package i;

import androidx.viewpager2.widget.ViewPager2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l73 extends z22 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f8854;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f8855;

    public /* synthetic */ l73(Object obj, int i2) {
        this.f8855 = i2;
        this.f8854 = obj;
    }

    @Override // i.z22
    public final void onChanged() {
        int i2 = this.f8855;
        Object obj = this.f8854;
        if (i2 != 0) {
            ((p7) obj).m8108();
            return;
        }
        ViewPager2 viewPager2 = (ViewPager2) obj;
        viewPager2.f1688 = true;
        viewPager2.f1699.f4349 = true;
    }

    @Override // i.z22
    public final void onItemRangeChanged(int i2, int i3, Object obj) {
        onChanged();
    }

    @Override // i.z22
    public final void onItemRangeInserted(int i2, int i3) {
        onChanged();
    }

    @Override // i.z22
    public final void onItemRangeMoved(int i2, int i3, int i4) {
        onChanged();
    }

    @Override // i.z22
    public final void onItemRangeRemoved(int i2, int i3) {
        onChanged();
    }
}
