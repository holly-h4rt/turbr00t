package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zabm implements Runnable {
    final /* synthetic */ ConnectionResult zaa;
    final /* synthetic */ zabn zab;

    public zabm(zabn zabnVar, ConnectionResult connectionResult) {
        this.zaa = connectionResult;
        Objects.requireNonNull(zabnVar);
        this.zab = zabnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConnectionResult connectionResult;
        zabn zabnVar = this.zab;
        zabk zabkVar = (zabk) zabnVar.zaa.zaC().get(zabnVar.zaf());
        if (zabkVar != null) {
            if (this.zaa.isSuccess()) {
                zabnVar.zag(true);
                if (zabnVar.zae().requiresSignIn()) {
                    zabnVar.zad();
                    return;
                }
                try {
                    zabnVar.zae().getRemoteService(null, zabnVar.zae().getScopesForConnectionlessNonSignIn());
                    return;
                } catch (SecurityException unused) {
                    this.zab.zae().disconnect("Failed to get service from broker.");
                    connectionResult = new ConnectionResult(10);
                }
            } else {
                connectionResult = this.zaa;
            }
            zabkVar.zac(connectionResult, null);
        }
    }
}
