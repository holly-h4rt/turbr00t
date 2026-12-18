package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements DelegatingScheduledFuture.Resolver {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ long f2170;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ TimeUnit f2171;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ long f2172;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DelegatingScheduledExecutorService f2173;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2174;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Runnable f2175;

    public /* synthetic */ e(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i2) {
        this.f2174 = i2;
        this.f2173 = delegatingScheduledExecutorService;
        this.f2175 = runnable;
        this.f2172 = j;
        this.f2170 = j2;
        this.f2171 = timeUnit;
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledFuture.Resolver
    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        ScheduledFuture lambda$scheduleAtFixedRate$8;
        ScheduledFuture lambda$scheduleWithFixedDelay$11;
        int i2 = this.f2174;
        long j = this.f2170;
        TimeUnit timeUnit = this.f2171;
        DelegatingScheduledExecutorService delegatingScheduledExecutorService = this.f2173;
        if (i2 != 0) {
            lambda$scheduleWithFixedDelay$11 = delegatingScheduledExecutorService.lambda$scheduleWithFixedDelay$11(this.f2175, this.f2172, j, timeUnit, completer);
            return lambda$scheduleWithFixedDelay$11;
        }
        lambda$scheduleAtFixedRate$8 = delegatingScheduledExecutorService.lambda$scheduleAtFixedRate$8(this.f2175, this.f2172, j, timeUnit, completer);
        return lambda$scheduleAtFixedRate$8;
    }
}
