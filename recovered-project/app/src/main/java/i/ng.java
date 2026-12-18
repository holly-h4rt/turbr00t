package i;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class ng implements hl1 {
    private gl1 mCallback;
    protected Context mContext;
    private int mId;
    protected LayoutInflater mInflater;
    protected tk1 mMenu;
    protected kl1 mMenuView;
    protected Context mSystemContext;
    protected LayoutInflater mSystemInflater;
    private int mMenuLayoutRes = R.layout.abc_action_menu_layout;
    private int mItemLayoutRes = R.layout.abc_action_menu_item_layout;

    public ng(Context context) {
        this.mSystemContext = context;
        this.mSystemInflater = LayoutInflater.from(context);
    }

    public void addItemView(View view, int i2) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.mMenuView).addView(view, i2);
    }

    @Override // i.hl1
    public boolean collapseItemActionView(tk1 tk1Var, zk1 zk1Var) {
        return false;
    }

    public jl1 createItemView(ViewGroup viewGroup) {
        return (jl1) this.mSystemInflater.inflate(this.mItemLayoutRes, viewGroup, false);
    }

    @Override // i.hl1
    public boolean expandItemActionView(tk1 tk1Var, zk1 zk1Var) {
        return false;
    }

    public abstract boolean filterLeftoverView(ViewGroup viewGroup, int i2);

    public gl1 getCallback() {
        return this.mCallback;
    }

    @Override // i.hl1
    public int getId() {
        return this.mId;
    }

    public abstract View getItemView(zk1 zk1Var, View view, ViewGroup viewGroup);

    public kl1 getMenuView(ViewGroup viewGroup) {
        if (this.mMenuView == null) {
            kl1 kl1Var = (kl1) this.mSystemInflater.inflate(this.mMenuLayoutRes, viewGroup, false);
            this.mMenuView = kl1Var;
            kl1Var.initialize(this.mMenu);
            updateMenuView(true);
        }
        return this.mMenuView;
    }

    @Override // i.hl1
    public void initForMenu(Context context, tk1 tk1Var) {
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
        this.mMenu = tk1Var;
    }

    @Override // i.hl1
    public void onCloseMenu(tk1 tk1Var, boolean z) {
        gl1 gl1Var = this.mCallback;
        if (gl1Var != null) {
            gl1Var.onCloseMenu(tk1Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [i.tk1] */
    @Override // i.hl1
    public boolean onSubMenuSelected(rj2 rj2Var) {
        gl1 gl1Var = this.mCallback;
        rj2 rj2Var2 = rj2Var;
        if (gl1Var == null) {
            return false;
        }
        if (rj2Var == null) {
            rj2Var2 = this.mMenu;
        }
        return gl1Var.onOpenSubMenu(rj2Var2);
    }

    @Override // i.hl1
    public void setCallback(gl1 gl1Var) {
        this.mCallback = gl1Var;
    }

    public void setId(int i2) {
        this.mId = i2;
    }

    public abstract boolean shouldIncludeItem(int i2, zk1 zk1Var);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.hl1
    public void updateMenuView(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.mMenuView;
        if (viewGroup != null) {
            tk1 tk1Var = this.mMenu;
            int i2 = 0;
            if (tk1Var != null) {
                tk1Var.flagActionItems();
                ArrayList<zk1> visibleItems = this.mMenu.getVisibleItems();
                int size = visibleItems.size();
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    zk1 zk1Var = visibleItems.get(i4);
                    if (shouldIncludeItem(i3, zk1Var)) {
                        View childAt = viewGroup.getChildAt(i3);
                        zk1 itemData = childAt instanceof jl1 ? ((jl1) childAt).getItemData() : null;
                        View itemView = getItemView(zk1Var, childAt, viewGroup);
                        if (zk1Var != itemData) {
                            itemView.setPressed(false);
                            itemView.jumpDrawablesToCurrentState();
                        }
                        if (itemView != childAt) {
                            addItemView(itemView, i3);
                        }
                        i3++;
                    }
                }
                i2 = i3;
            }
            while (i2 < viewGroup.getChildCount()) {
                if (!filterLeftoverView(viewGroup, i2)) {
                    i2++;
                }
            }
        }
    }
}
