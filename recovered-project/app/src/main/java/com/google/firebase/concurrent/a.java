package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2155;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f2156;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f2157;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f2155 = i2;
        this.f2156 = obj;
        this.f2157 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2155;
        Object obj = this.f2157;
        Object obj2 = this.f2156;
        if (i2 == 0) {
            ((CustomThreadFactory) obj2).lambda$newThread$0((Runnable) obj);
        } else if (i2 != 1) {
            LimitedConcurrencyExecutor.m3150((LimitedConcurrencyExecutor) obj2, (Runnable) obj);
        } else {
            DelegatingScheduledExecutorService.m3132((Callable) obj2, (DelegatingScheduledFuture.Completer) obj);
        }
    }
}
