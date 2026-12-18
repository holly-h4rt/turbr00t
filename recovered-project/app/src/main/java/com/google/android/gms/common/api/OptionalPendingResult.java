package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class OptionalPendingResult<R extends Result> extends PendingResult<R> {
    public abstract R get();

    public abstract boolean isDone();
}
