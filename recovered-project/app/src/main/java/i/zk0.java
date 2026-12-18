package i;

import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk0 implements FirebaseInstanceIdInternal.NewTokenListener, OnSuccessListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17357;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ FirebaseMessaging f17358;

    public /* synthetic */ zk0(FirebaseMessaging firebaseMessaging, int i2) {
        this.f17357 = i2;
        this.f17358 = firebaseMessaging;
    }

    @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal.NewTokenListener
    public void onNewToken(String str) {
        this.f17358.lambda$new$1(str);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i2 = this.f17357;
        FirebaseMessaging firebaseMessaging = this.f17358;
        if (i2 != 1) {
            firebaseMessaging.lambda$handleProxiedNotificationData$6((CloudMessage) obj);
        } else {
            firebaseMessaging.lambda$setNotificationDelegationEnabled$7((Void) obj);
        }
    }
}
