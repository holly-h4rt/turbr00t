package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.WithinAppServiceConnection;
import java.util.concurrent.ScheduledFuture;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements OnSuccessListener, Continuation, OnCompleteListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2199;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f2200;

    public /* synthetic */ d(Object obj, int i2) {
        this.f2199 = i2;
        this.f2200 = obj;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i2 = this.f2199;
        Object obj = this.f2200;
        if (i2 == 2) {
            WakeLockHolder.completeWakefulIntent((Intent) obj);
        } else if (i2 != 3) {
            ((ScheduledFuture) obj).cancel(false);
        } else {
            WithinAppServiceBinder.m3222((WithinAppServiceConnection.BindRequest) obj, task);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((FirebaseMessaging) this.f2200).lambda$new$4((TopicsSubscriber) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return GmsRpc.m3212((GmsRpc) this.f2200, task);
    }
}
