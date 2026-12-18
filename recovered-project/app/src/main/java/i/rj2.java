package i;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class rj2 extends tk1 implements SubMenu {
    private zk1 mItem;
    private tk1 mParentMenu;

    public rj2(Context context, tk1 tk1Var, zk1 zk1Var) {
        super(context);
        this.mParentMenu = tk1Var;
        this.mItem = zk1Var;
    }

    @Override // i.tk1
    public boolean collapseItemActionView(zk1 zk1Var) {
        return this.mParentMenu.collapseItemActionView(zk1Var);
    }

    @Override // i.tk1
    public boolean dispatchMenuItemSelected(tk1 tk1Var, MenuItem menuItem) {
        return super.dispatchMenuItemSelected(tk1Var, menuItem) || this.mParentMenu.dispatchMenuItemSelected(tk1Var, menuItem);
    }

    @Override // i.tk1
    public boolean expandItemActionView(zk1 zk1Var) {
        return this.mParentMenu.expandItemActionView(zk1Var);
    }

    @Override // i.tk1
    public String getActionViewStatesKey() {
        zk1 zk1Var = this.mItem;
        int i2 = zk1Var != null ? zk1Var.f17376 : 0;
        if (i2 == 0) {
            return null;
        }
        return super.getActionViewStatesKey() + ":" + i2;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.mItem;
    }

    public Menu getParentMenu() {
        return this.mParentMenu;
    }

    @Override // i.tk1
    public tk1 getRootMenu() {
        return this.mParentMenu.getRootMenu();
    }

    @Override // i.tk1
    public boolean isGroupDividerEnabled() {
        return this.mParentMenu.isGroupDividerEnabled();
    }

    @Override // i.tk1
    public boolean isQwertyMode() {
        return this.mParentMenu.isQwertyMode();
    }

    @Override // i.tk1
    public boolean isShortcutsVisible() {
        return this.mParentMenu.isShortcutsVisible();
    }

    @Override // i.tk1
    public void setCallback(rk1 rk1Var) {
        this.mParentMenu.setCallback(rk1Var);
    }

    @Override // i.tk1, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.mParentMenu.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i2) {
        return (SubMenu) super.setHeaderIconInt(i2);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.setHeaderIconInt(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i2) {
        return (SubMenu) super.setHeaderTitleInt(i2);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.setHeaderTitleInt(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.setHeaderViewInt(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i2) {
        this.mItem.setIcon(i2);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.mItem.setIcon(drawable);
        return this;
    }

    @Override // i.tk1, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.mParentMenu.setQwertyMode(z);
    }

    @Override // i.tk1
    public void setShortcutsVisible(boolean z) {
        this.mParentMenu.setShortcutsVisible(z);
    }
}
