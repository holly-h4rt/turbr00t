package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ExecutorService;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Continuation {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2211;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ GmsRegistrationClient f2212;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService f2213;

    public /* synthetic */ i(GmsRegistrationClient gmsRegistrationClient, ExecutorService executorService, int i2) {
        this.f2211 = i2;
        this.f2212 = gmsRegistrationClient;
        this.f2213 = executorService;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task lambda$fetchFidCredentials$1;
        Task lambda$registerInternal$4;
        int i2 = this.f2211;
        ExecutorService executorService = this.f2213;
        GmsRegistrationClient gmsRegistrationClient = this.f2212;
        if (i2 != 0) {
            lambda$registerInternal$4 = gmsRegistrationClient.lambda$registerInternal$4(executorService, task);
            return lambda$registerInternal$4;
        }
        lambda$fetchFidCredentials$1 = gmsRegistrationClient.lambda$fetchFidCredentials$1(executorService, task);
        return lambda$fetchFidCredentials$1;
    }
}
