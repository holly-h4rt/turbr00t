package com.google.android.material.internal;

import android.content.Context;
import i.rj2;
import i.tk1;
import i.zk1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class NavigationSubMenu extends rj2 {
    public NavigationSubMenu(Context context, NavigationMenu navigationMenu, zk1 zk1Var) {
        super(context, navigationMenu, zk1Var);
    }

    @Override // i.tk1
    public void onItemsChanged(boolean z) {
        super.onItemsChanged(z);
        ((tk1) getParentMenu()).onItemsChanged(z);
    }
}
