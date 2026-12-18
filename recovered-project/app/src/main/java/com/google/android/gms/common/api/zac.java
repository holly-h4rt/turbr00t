package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BasePendingResult;
import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zac<R extends Result> extends BasePendingResult<R> {
    private final Result zae;

    public zac(Result result) {
        super(Looper.getMainLooper());
        this.zae = result;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final R createFailedResult(Status status) {
        R r = (R) this.zae;
        if (status.getStatusCode() == r.getStatus().getStatusCode()) {
            return r;
        }
        jw0.m6358("Creating failed results is not supported");
        return null;
    }
}
