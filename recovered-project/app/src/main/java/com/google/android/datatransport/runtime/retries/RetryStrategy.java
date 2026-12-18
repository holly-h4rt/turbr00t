package com.google.android.datatransport.runtime.retries;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface RetryStrategy<TInput, TResult> {
    TInput shouldRetry(TInput tinput, TResult tresult);
}
