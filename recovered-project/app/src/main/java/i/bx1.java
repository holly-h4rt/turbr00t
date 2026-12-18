package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bx1 extends zy1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f3487;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bx1(String str, int i2) {
        super(str);
        this.f3487 = i2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m3869(Integer num) {
        num.getClass();
        m3869(num);
    }

    @Override // i.zy1
    /* renamed from: ۦۖۨ */
    public final /* bridge */ /* synthetic */ void mo3559(Object obj, Object obj2) {
        m3869((Integer) obj2);
    }

    @Override // i.zy1
    /* renamed from: ۦۖ۫ */
    public final Object mo3560(Object obj) {
        int scrollX;
        View view = (View) obj;
        if (this.f3487 != 0) {
            View view2 = (View) b7.m3677(view).f3015.get();
            if (view2 != null) {
                scrollX = view2.getScrollY();
            }
            scrollX = 0;
        } else {
            View view3 = (View) b7.m3677(view).f3015.get();
            if (view3 != null) {
                scrollX = view3.getScrollX();
            }
            scrollX = 0;
        }
        return Integer.valueOf(scrollX);
    }
}
