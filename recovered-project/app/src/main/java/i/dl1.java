package i;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class dl1 implements ze2, hl1, AdapterView.OnItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Rect f4517;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m4852(ListAdapter listAdapter, Context context, int i2) {
        int count = listAdapter.getCount();
        int i3 = 0;
        int i4 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i5 = 0; i5 < count; i5++) {
            int itemViewType = listAdapter.getItemViewType(i5);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i5, view, frameLayout);
            view.measure(0, 0);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i2) {
                return i2;
            }
            if (measuredWidth > i3) {
                i3 = measuredWidth;
            }
        }
        return i3;
    }

    @Override // i.hl1
    public final boolean collapseItemActionView(tk1 tk1Var, zk1 zk1Var) {
        return false;
    }

    @Override // i.hl1
    public final boolean expandItemActionView(tk1 tk1Var, zk1 zk1Var) {
        return false;
    }

    @Override // i.hl1
    public final int getId() {
        return 0;
    }

    @Override // i.hl1
    public final void initForMenu(Context context, tk1 tk1Var) {
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (qk1) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (qk1) listAdapter).f12360.performItemAction((MenuItem) listAdapter.getItem(i2), this, !(this instanceof ho) ? 0 : 4);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public abstract void mo4853(int i2);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public abstract void mo4854(int i2);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public abstract void mo4855(boolean z);

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public abstract void mo4856(int i2);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public abstract void mo4857(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public abstract void mo4858(boolean z);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public abstract void mo4859(tk1 tk1Var);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public abstract void mo4860(View view);
}
