package com.google.android.gms.tasks;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface SuccessContinuation<TResult, TContinuationResult> {
    Task<TContinuationResult> then(TResult tresult);
}
