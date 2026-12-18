package com.aspsine.multithreaddownload.core;

import i.d43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ToolbarMenuInfo extends MenuStripInfo {
    @Override // com.aspsine.multithreaddownload.core.MenuStripInfo, i.k01
    public String getIconKey() {
        return "tb_" + this.actionId + "_" + d43.m4429(this.data).hashCode();
    }

    @Override // com.aspsine.multithreaddownload.core.MenuStripInfo
    public String getLegacyIconKey() {
        return getIconKey();
    }
}
