package i;

import android.content.Context;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class al1 extends m2 implements ActionProvider.VisibilityListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ActionProvider f2775;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public l2 f2776;

    public al1(cl1 cl1Var, Context context, ActionProvider actionProvider) {
        super(context);
        this.f2775 = actionProvider;
    }

    @Override // i.m2
    public final boolean hasSubMenu() {
        return this.f2775.hasSubMenu();
    }

    @Override // i.m2
    public final boolean isVisible() {
        return this.f2775.isVisible();
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        l2 l2Var = this.f2776;
        if (l2Var != null) {
            zk1 zk1Var = (zk1) ((ed1) l2Var).f4996;
            zk1Var.f17363.onItemVisibleChanged(zk1Var);
        }
    }

    @Override // i.m2
    public final View onCreateActionView() {
        return this.f2775.onCreateActionView();
    }

    @Override // i.m2
    public final View onCreateActionView(MenuItem menuItem) {
        return this.f2775.onCreateActionView(menuItem);
    }

    @Override // i.m2
    public final boolean onPerformDefaultAction() {
        return this.f2775.onPerformDefaultAction();
    }

    @Override // i.m2
    public final void onPrepareSubMenu(SubMenu subMenu) {
        this.f2775.onPrepareSubMenu(subMenu);
    }

    @Override // i.m2
    public final boolean overridesItemVisibility() {
        return this.f2775.overridesItemVisibility();
    }

    @Override // i.m2
    public final void refreshVisibility() {
        this.f2775.refreshVisibility();
    }

    @Override // i.m2
    public final void setVisibilityListener(l2 l2Var) {
        this.f2776 = l2Var;
        this.f2775.setVisibilityListener(l2Var != null ? this : null);
    }
}
