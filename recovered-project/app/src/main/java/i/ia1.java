package i;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ia1 extends BaseAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f7120 = -1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ja1 f7121;

    public ia1(ja1 ja1Var) {
        this.f7121 = ja1Var;
        m6083();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int size = this.f7121.f7659.getNonActionItems().size();
        return this.f7120 >= 0 ? size - 1 : size;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f7121.f7657.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((jl1) view).initialize(getItem(i2), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m6083();
        super.notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: ۦۖۨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zk1 getItem(int i2) {
        ArrayList<zk1> nonActionItems = this.f7121.f7659.getNonActionItems();
        int i3 = this.f7120;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return nonActionItems.get(i2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6083() {
        ja1 ja1Var = this.f7121;
        zk1 expandedItem = ja1Var.f7659.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<zk1> nonActionItems = ja1Var.f7659.getNonActionItems();
            int size = nonActionItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (nonActionItems.get(i2) == expandedItem) {
                    this.f7120 = i2;
                    return;
                }
            }
        }
        this.f7120 = -1;
    }
}
