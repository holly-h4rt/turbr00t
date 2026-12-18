package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements Callable {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Runnable f2179;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2180;

    public /* synthetic */ g(Runnable runnable, int i2) {
        this.f2180 = i2;
        this.f2179 = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f2180;
        Runnable runnable = this.f2179;
        return i2 != 0 ? PausableExecutorServiceImpl.m3154(runnable) : LimitedConcurrencyExecutorService.m3151(runnable);
    }
}
