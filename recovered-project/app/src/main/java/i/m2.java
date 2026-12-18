package i;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class m2 {
    private static final String TAG = "ActionProvider(support)";
    private final Context mContext;
    private k2 mSubUiVisibilityListener;
    private l2 mVisibilityListener;

    public m2(Context context) {
        this.mContext = context;
    }

    public Context getContext() {
        return this.mContext;
    }

    public abstract boolean hasSubMenu();

    public boolean isVisible() {
        return true;
    }

    public abstract View onCreateActionView();

    public View onCreateActionView(MenuItem menuItem) {
        return onCreateActionView();
    }

    public boolean onPerformDefaultAction() {
        return false;
    }

    public abstract void onPrepareSubMenu(SubMenu subMenu);

    public boolean overridesItemVisibility() {
        return false;
    }

    public void refreshVisibility() {
        if (this.mVisibilityListener == null || !overridesItemVisibility()) {
            return;
        }
        l2 l2Var = this.mVisibilityListener;
        isVisible();
        zk1 zk1Var = (zk1) ((ed1) l2Var).f4996;
        zk1Var.f17363.onItemVisibleChanged(zk1Var);
    }

    public void reset() {
        this.mVisibilityListener = null;
        this.mSubUiVisibilityListener = null;
    }

    public void setSubUiVisibilityListener(k2 k2Var) {
        this.mSubUiVisibilityListener = k2Var;
    }

    public void setVisibilityListener(l2 l2Var) {
        this.mVisibilityListener = l2Var;
    }

    public void subUiVisibilityChanged(boolean z) {
        k2 k2Var = this.mSubUiVisibilityListener;
        if (k2Var != null) {
            k2Var.onSubUiVisibilityChanged(z);
        }
    }
}
