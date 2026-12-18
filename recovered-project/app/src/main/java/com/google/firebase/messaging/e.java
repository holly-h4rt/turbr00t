package com.google.firebase.messaging;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.RequestDeduplicator;
import com.google.firebase.messaging.Store;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements SuccessContinuation, RequestDeduplicator.GetTokenRequest {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ FirebaseMessaging f2201;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f2202;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Store.Token f2203;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f2204;

    public /* synthetic */ e(FirebaseMessaging firebaseMessaging, String str, boolean z, Store.Token token) {
        this.f2201 = firebaseMessaging;
        this.f2202 = str;
        this.f2204 = z;
        this.f2203 = token;
    }

    @Override // com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest
    public Task start() {
        Task lambda$blockingRegister$17;
        lambda$blockingRegister$17 = this.f2201.lambda$blockingRegister$17(this.f2202, this.f2204, this.f2203);
        return lambda$blockingRegister$17;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Task lambda$blockingRegister$16;
        lambda$blockingRegister$16 = this.f2201.lambda$blockingRegister$16(this.f2202, this.f2204, this.f2203, (String) obj);
        return lambda$blockingRegister$16;
    }
}
