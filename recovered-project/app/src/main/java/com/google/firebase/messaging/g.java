package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements Continuation {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2206;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ GmsRegistrationClient f2207;

    public /* synthetic */ g(GmsRegistrationClient gmsRegistrationClient, int i2) {
        this.f2206 = i2;
        this.f2207 = gmsRegistrationClient;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i2 = this.f2206;
        GmsRegistrationClient gmsRegistrationClient = this.f2207;
        return i2 != 0 ? GmsRegistrationClient.m3210(gmsRegistrationClient, task) : GmsRegistrationClient.m3206(gmsRegistrationClient, task);
    }
}
