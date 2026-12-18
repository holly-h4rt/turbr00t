package com.google.firebase.messaging;

import android.content.Intent;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ FcmLifecycleCallbacks f2192;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Intent f2193;

    public /* synthetic */ a(FcmLifecycleCallbacks fcmLifecycleCallbacks, Intent intent) {
        this.f2192 = fcmLifecycleCallbacks;
        this.f2193 = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2192.lambda$onActivityCreated$0(this.f2193);
    }
}
