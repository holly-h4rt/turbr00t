package i;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ja1 implements hl1, AdapterView.OnItemClickListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public gl1 f7654;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public ia1 f7655;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Context f7656;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public LayoutInflater f7657;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ExpandedMenuView f7658;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public tk1 f7659;

    public ja1(Context context) {
        this.f7656 = context;
        this.f7657 = LayoutInflater.from(context);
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
    public final boolean flagActionItems() {
        return false;
    }

    @Override // i.hl1
    public final int getId() {
        return 0;
    }

    @Override // i.hl1
    public final void initForMenu(Context context, tk1 tk1Var) {
        if (this.f7656 != null) {
            this.f7656 = context;
            if (this.f7657 == null) {
                this.f7657 = LayoutInflater.from(context);
            }
        }
        this.f7659 = tk1Var;
        ia1 ia1Var = this.f7655;
        if (ia1Var != null) {
            ia1Var.notifyDataSetChanged();
        }
    }

    @Override // i.hl1
    public final void onCloseMenu(tk1 tk1Var, boolean z) {
        gl1 gl1Var = this.f7654;
        if (gl1Var != null) {
            gl1Var.onCloseMenu(tk1Var, z);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        this.f7659.performItemAction(this.f7655.getItem(i2), this, 0);
    }

    @Override // i.hl1
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f7658.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // i.hl1
    public final Parcelable onSaveInstanceState() {
        if (this.f7658 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f7658;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnKeyListener, i.uk1, i.gl1, java.lang.Object, android.content.DialogInterface$OnDismissListener] */
    @Override // i.hl1
    public final boolean onSubMenuSelected(rj2 rj2Var) {
        if (!rj2Var.hasVisibleItems()) {
            return false;
        }
        ?? obj = new Object();
        obj.f14739 = rj2Var;
        n5 n5Var = new n5(rj2Var.getContext());
        ja1 ja1Var = new ja1(n5Var.getContext());
        obj.f14741 = ja1Var;
        ja1Var.f7654 = obj;
        rj2Var.addMenuPresenter(ja1Var);
        ja1 ja1Var2 = obj.f14741;
        ia1 ia1Var = ja1Var2.f7655;
        if (ia1Var == null) {
            ia1Var = new ia1(ja1Var2);
            ja1Var2.f7655 = ia1Var;
        }
        n5Var.setAdapter(ia1Var, obj);
        View headerView = rj2Var.getHeaderView();
        if (headerView != null) {
            n5Var.setCustomTitle(headerView);
        } else {
            n5Var.setIcon(rj2Var.getHeaderIcon());
            n5Var.setTitle(rj2Var.getHeaderTitle());
        }
        n5Var.setOnKeyListener(obj);
        o5 create = n5Var.create();
        obj.f14740 = create;
        create.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.f14740.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.f14740.show();
        gl1 gl1Var = this.f7654;
        if (gl1Var != null) {
            gl1Var.onOpenSubMenu(rj2Var);
        }
        return true;
    }

    @Override // i.hl1
    public final void setCallback(gl1 gl1Var) {
        throw null;
    }

    @Override // i.hl1
    public final void updateMenuView(boolean z) {
        ia1 ia1Var = this.f7655;
        if (ia1Var != null) {
            ia1Var.notifyDataSetChanged();
        }
    }
}
