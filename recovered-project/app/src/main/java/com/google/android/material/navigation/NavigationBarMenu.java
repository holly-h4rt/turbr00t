package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import i.jw0;
import i.tk1;
import i.vs1;
import i.zk1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class NavigationBarMenu extends tk1 {
    public static final int NO_MAX_ITEM_LIMIT = Integer.MAX_VALUE;
    private final int maxItemCount;
    private final boolean subMenuSupported;
    private final Class<?> viewClass;

    public NavigationBarMenu(Context context, Class<?> cls, int i2, boolean z) {
        super(context);
        this.viewClass = cls;
        this.maxItemCount = i2;
        this.subMenuSupported = z;
    }

    @Override // i.tk1
    public MenuItem addInternal(int i2, int i3, int i4, CharSequence charSequence) {
        if (size() + 1 <= this.maxItemCount) {
            stopDispatchingItemsChanged();
            MenuItem addInternal = super.addInternal(i2, i3, i4, charSequence);
            startDispatchingItemsChanged();
            return addInternal;
        }
        String simpleName = this.viewClass.getSimpleName();
        StringBuilder m9758 = vs1.m9758("Maximum number of items supported by ", simpleName, " is ");
        m9758.append(this.maxItemCount);
        m9758.append(". Limit can be checked with ");
        m9758.append(simpleName);
        m9758.append("#getMaxItemCount()");
        throw new IllegalArgumentException(m9758.toString());
    }

    @Override // i.tk1, android.view.Menu
    public SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        if (!this.subMenuSupported) {
            jw0.m6358(this.viewClass.getSimpleName().concat(" does not support submenus"));
            return null;
        }
        zk1 zk1Var = (zk1) addInternal(i2, i3, i4, charSequence);
        NavigationBarSubMenu navigationBarSubMenu = new NavigationBarSubMenu(getContext(), this, zk1Var);
        zk1Var.f17367 = navigationBarSubMenu;
        navigationBarSubMenu.setHeaderTitle(zk1Var.f17368);
        return navigationBarSubMenu;
    }

    public int getMaxItemCount() {
        return this.maxItemCount;
    }
}
