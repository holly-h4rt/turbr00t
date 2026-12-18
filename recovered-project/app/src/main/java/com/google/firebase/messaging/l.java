package com.google.firebase.messaging;

import com.google.firebase.messaging.WithinAppServiceConnection;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2219;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f2220;

    public /* synthetic */ l(Object obj, int i2) {
        this.f2219 = i2;
        this.f2220 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2219;
        Object obj = this.f2220;
        if (i2 != 0) {
            WithinAppServiceConnection.BindRequest.m3223((WithinAppServiceConnection.BindRequest) obj);
        } else {
            ((SharedPreferencesQueue) obj).syncState();
        }
    }
}
