package com.google.android.material.navigation;

import android.content.Context;
import i.rj2;
import i.tk1;
import i.zk1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class NavigationBarSubMenu extends rj2 {
    public NavigationBarSubMenu(Context context, NavigationBarMenu navigationBarMenu, zk1 zk1Var) {
        super(context, navigationBarMenu, zk1Var);
    }

    @Override // i.tk1
    public void onItemsChanged(boolean z) {
        super.onItemsChanged(z);
        ((tk1) getParentMenu()).onItemsChanged(z);
    }
}
