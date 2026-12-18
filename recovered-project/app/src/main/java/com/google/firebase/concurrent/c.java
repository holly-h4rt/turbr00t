package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2163;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Runnable f2164;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f2165;

    public /* synthetic */ c(Runnable runnable, DelegatingScheduledFuture.Completer completer, int i2) {
        this.f2163 = i2;
        this.f2164 = runnable;
        this.f2165 = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2163;
        Runnable runnable = this.f2164;
        DelegatingScheduledFuture.Completer completer = this.f2165;
        if (i2 == 0) {
            DelegatingScheduledExecutorService.lambda$scheduleWithFixedDelay$9(runnable, completer);
        } else if (i2 != 1) {
            DelegatingScheduledExecutorService.lambda$scheduleAtFixedRate$6(runnable, completer);
        } else {
            DelegatingScheduledExecutorService.lambda$schedule$0(runnable, completer);
        }
    }
}
