package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zae extends zaa {
    private final BaseImplementation.ResultHolder zaa;

    public zae(BaseImplementation.ResultHolder resultHolder) {
        this.zaa = resultHolder;
    }

    @Override // com.google.android.gms.common.internal.service.zaa, com.google.android.gms.common.internal.service.zam
    public final void zab(int i2) {
        this.zaa.setResult(new Status(i2));
    }
}
