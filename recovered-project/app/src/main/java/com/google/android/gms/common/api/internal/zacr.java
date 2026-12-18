package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zacr extends com.google.android.gms.internal.base.zao {
    final /* synthetic */ zacs zaa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zacr(zacs zacsVar, Looper looper) {
        super(looper);
        Objects.requireNonNull(zacsVar);
        this.zaa = zacsVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Status zaa;
        int i2 = message.what;
        if (i2 != 0) {
            if (i2 != 1) {
                new StringBuilder(String.valueOf(i2).length() + 59);
                return;
            } else {
                RuntimeException runtimeException = (RuntimeException) message.obj;
                "Runtime exception on the transformation worker thread: ".concat(String.valueOf(runtimeException.getMessage()));
                throw runtimeException;
            }
        }
        PendingResult pendingResult = (PendingResult) message.obj;
        zacs zacsVar = this.zaa;
        synchronized (zacsVar.zaf()) {
            zacs zacsVar2 = (zacs) Preconditions.checkNotNull(zacsVar.zae());
            if (pendingResult == null) {
                zaa = new Status(13, "Transform returned null");
            } else if (pendingResult instanceof zaci) {
                zaa = ((zaci) pendingResult).zaa();
            } else {
                zacsVar2.zaa(pendingResult);
            }
            zacsVar2.zac(zaa);
        }
    }
}
