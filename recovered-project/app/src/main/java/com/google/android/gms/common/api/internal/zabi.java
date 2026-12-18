package com.google.android.gms.common.api.internal;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zabi implements Runnable {
    final /* synthetic */ zabj zaa;

    public zabi(zabj zabjVar) {
        Objects.requireNonNull(zabjVar);
        this.zaa = zabjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zabk zabkVar = this.zaa.zaa;
        zabkVar.zaz().disconnect(zabkVar.zaz().getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
