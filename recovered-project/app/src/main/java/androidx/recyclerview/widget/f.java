package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public List f1491;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f1492;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f1493;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f1494;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f1495;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f1496;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f1497;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f1498;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f1499;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f1500;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f1501;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f1502;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final View m2501(s sVar) {
        List list = this.f1491;
        if (list == null) {
            View m2535 = sVar.m2535(this.f1495);
            this.f1495 += this.f1493;
            return m2535;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = ((y) this.f1491.get(i2)).itemView;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (!layoutParams.isItemRemoved() && this.f1495 == layoutParams.getViewLayoutPosition()) {
                m2502(view);
                return view;
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2502(View view) {
        int viewLayoutPosition;
        int size = this.f1491.size();
        View view2 = null;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            View view3 = ((y) this.f1491.get(i3)).itemView;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
            if (view3 != view && !layoutParams.isItemRemoved() && (viewLayoutPosition = (layoutParams.getViewLayoutPosition() - this.f1495) * this.f1493) >= 0 && viewLayoutPosition < i2) {
                view2 = view3;
                if (viewLayoutPosition == 0) {
                    break;
                } else {
                    i2 = viewLayoutPosition;
                }
            }
        }
        this.f1495 = view2 == null ? -1 : ((RecyclerView.LayoutParams) view2.getLayoutParams()).getViewLayoutPosition();
    }
}
