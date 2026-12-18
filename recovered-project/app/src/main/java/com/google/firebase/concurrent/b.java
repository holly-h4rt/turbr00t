package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements DelegatingScheduledFuture.Resolver {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Object f2158;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ TimeUnit f2159;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DelegatingScheduledExecutorService f2160;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2161;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ long f2162;

    public /* synthetic */ b(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Object obj, long j, TimeUnit timeUnit, int i2) {
        this.f2161 = i2;
        this.f2160 = delegatingScheduledExecutorService;
        this.f2158 = obj;
        this.f2162 = j;
        this.f2159 = timeUnit;
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledFuture.Resolver
    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        int i2 = this.f2161;
        Object obj = this.f2158;
        if (i2 != 0) {
            long j = this.f2162;
            TimeUnit timeUnit = this.f2159;
            return DelegatingScheduledExecutorService.m3134(this.f2160, (Callable) obj, j, timeUnit, completer);
        }
        long j2 = this.f2162;
        TimeUnit timeUnit2 = this.f2159;
        return DelegatingScheduledExecutorService.m3141(this.f2160, (Runnable) obj, j2, timeUnit2, completer);
    }
}
