package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import i.tk1;
import i.zk1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class NavigationMenu extends tk1 {
    public NavigationMenu(Context context) {
        super(context);
    }

    @Override // i.tk1, android.view.Menu
    public SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        zk1 zk1Var = (zk1) addInternal(i2, i3, i4, charSequence);
        NavigationSubMenu navigationSubMenu = new NavigationSubMenu(getContext(), this, zk1Var);
        zk1Var.f17367 = navigationSubMenu;
        navigationSubMenu.setHeaderTitle(zk1Var.f17368);
        return navigationSubMenu;
    }
}
