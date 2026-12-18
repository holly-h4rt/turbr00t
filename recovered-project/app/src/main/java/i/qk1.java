package i;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qk1 extends BaseAdapter {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final LayoutInflater f12358;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final int f12359;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final tk1 f12360;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f12361 = -1;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean f12362;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f12363;

    public qk1(tk1 tk1Var, LayoutInflater layoutInflater, boolean z, int i2) {
        this.f12362 = z;
        this.f12358 = layoutInflater;
        this.f12360 = tk1Var;
        this.f12359 = i2;
        m8602();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        boolean z = this.f12362;
        tk1 tk1Var = this.f12360;
        return this.f12361 < 0 ? (z ? tk1Var.getNonActionItems() : tk1Var.getVisibleItems()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f12358.inflate(this.f12359, viewGroup, false);
        }
        int i3 = getItem(i2).f17375;
        int i4 = i2 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f12360.isGroupDividerEnabled() && i3 != (i4 >= 0 ? getItem(i4).f17375 : i3));
        jl1 jl1Var = (jl1) view;
        if (this.f12363) {
            listMenuItemView.setForceShowIcon(true);
        }
        jl1Var.initialize(getItem(i2), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m8602();
        super.notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: ۦۖۨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zk1 getItem(int i2) {
        boolean z = this.f12362;
        tk1 tk1Var = this.f12360;
        ArrayList<zk1> nonActionItems = z ? tk1Var.getNonActionItems() : tk1Var.getVisibleItems();
        int i3 = this.f12361;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return nonActionItems.get(i2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8602() {
        tk1 tk1Var = this.f12360;
        zk1 expandedItem = tk1Var.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<zk1> nonActionItems = tk1Var.getNonActionItems();
            int size = nonActionItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (nonActionItems.get(i2) == expandedItem) {
                    this.f12361 = i2;
                    return;
                }
            }
        }
        this.f12361 = -1;
    }
}
