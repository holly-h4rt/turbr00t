package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2166;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DelegatingScheduledExecutorService f2167;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f2168;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Runnable f2169;

    public /* synthetic */ d(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer, int i2) {
        this.f2166 = i2;
        this.f2167 = delegatingScheduledExecutorService;
        this.f2169 = runnable;
        this.f2168 = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2166;
        DelegatingScheduledFuture.Completer completer = this.f2168;
        Runnable runnable = this.f2169;
        DelegatingScheduledExecutorService delegatingScheduledExecutorService = this.f2167;
        if (i2 == 0) {
            delegatingScheduledExecutorService.lambda$scheduleWithFixedDelay$10(runnable, completer);
        } else if (i2 != 1) {
            delegatingScheduledExecutorService.lambda$schedule$1(runnable, completer);
        } else {
            delegatingScheduledExecutorService.lambda$scheduleAtFixedRate$7(runnable, completer);
        }
    }
}
