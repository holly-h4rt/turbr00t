package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Callable {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Runnable f2181;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2182;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f2183;

    public /* synthetic */ h(Runnable runnable, Object obj, int i2) {
        this.f2182 = i2;
        this.f2181 = runnable;
        this.f2183 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$submit$0;
        int i2 = this.f2182;
        Runnable runnable = this.f2181;
        Object obj = this.f2183;
        if (i2 != 0) {
            return PausableExecutorServiceImpl.m3153(runnable, obj);
        }
        lambda$submit$0 = LimitedConcurrencyExecutorService.lambda$submit$0(runnable, obj);
        return lambda$submit$0;
    }
}
