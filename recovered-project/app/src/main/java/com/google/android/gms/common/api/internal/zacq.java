package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zacq implements Runnable {
    final /* synthetic */ Result zaa;
    final /* synthetic */ zacs zab;

    public zacq(zacs zacsVar, Result result) {
        this.zaa = result;
        Objects.requireNonNull(zacsVar);
        this.zab = zacsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zacs zacsVar;
        GoogleApiClient googleApiClient;
        try {
            try {
                ThreadLocal threadLocal = BasePendingResult.zaa;
                threadLocal.set(Boolean.TRUE);
                zacs zacsVar2 = this.zab;
                zacsVar2.zah().sendMessage(zacsVar2.zah().obtainMessage(0, ((ResultTransform) Preconditions.checkNotNull(zacsVar2.zad())).onSuccess(this.zaa)));
                threadLocal.set(Boolean.FALSE);
                zacsVar = this.zab;
                zacs.zan(this.zaa);
                googleApiClient = (GoogleApiClient) zacsVar.zag().get();
                if (googleApiClient == null) {
                    return;
                }
            } catch (RuntimeException e) {
                zacs zacsVar3 = this.zab;
                zacsVar3.zah().sendMessage(zacsVar3.zah().obtainMessage(1, e));
                BasePendingResult.zaa.set(Boolean.FALSE);
                zacsVar = this.zab;
                zacs.zan(this.zaa);
                googleApiClient = (GoogleApiClient) zacsVar.zag().get();
                if (googleApiClient == null) {
                    return;
                }
            }
            googleApiClient.zap(zacsVar);
        } catch (Throwable th) {
            BasePendingResult.zaa.set(Boolean.FALSE);
            zacs zacsVar4 = this.zab;
            zacs.zan(this.zaa);
            GoogleApiClient googleApiClient2 = (GoogleApiClient) zacsVar4.zag().get();
            if (googleApiClient2 != null) {
                googleApiClient2.zap(zacsVar4);
            }
            throw th;
        }
    }
}
