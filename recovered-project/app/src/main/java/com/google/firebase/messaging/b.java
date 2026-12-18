package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements SuccessContinuation, Continuation {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2194;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f2195;

    public /* synthetic */ b(String str, int i2) {
        this.f2194 = i2;
        this.f2195 = str;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Task lambda$subscribeToTopic$13;
        Task lambda$unsubscribeFromTopic$14;
        int i2 = this.f2194;
        String str = this.f2195;
        TopicsSubscriber topicsSubscriber = (TopicsSubscriber) obj;
        if (i2 != 0) {
            lambda$unsubscribeFromTopic$14 = FirebaseMessaging.lambda$unsubscribeFromTopic$14(str, topicsSubscriber);
            return lambda$unsubscribeFromTopic$14;
        }
        lambda$subscribeToTopic$13 = FirebaseMessaging.lambda$subscribeToTopic$13(str, topicsSubscriber);
        return lambda$subscribeToTopic$13;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        String lambda$registerInternal$3;
        lambda$registerInternal$3 = GmsRegistrationClient.lambda$registerInternal$3(this.f2195, task);
        return lambda$registerInternal$3;
    }
}
