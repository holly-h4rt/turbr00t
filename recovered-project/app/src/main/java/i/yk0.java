package i;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16817;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ FirebaseMessaging f16818;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f16819;

    public /* synthetic */ yk0(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource, int i2) {
        this.f16817 = i2;
        this.f16818 = firebaseMessaging;
        this.f16819 = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f16817;
        TaskCompletionSource taskCompletionSource = this.f16819;
        FirebaseMessaging firebaseMessaging = this.f16818;
        if (i2 == 0) {
            firebaseMessaging.lambda$deleteToken$10(taskCompletionSource);
            return;
        }
        if (i2 == 1) {
            firebaseMessaging.lambda$deleteToken$11(taskCompletionSource);
        } else if (i2 != 2) {
            firebaseMessaging.lambda$getToken$8(taskCompletionSource);
        } else {
            firebaseMessaging.lambda$register$9(taskCompletionSource);
        }
    }
}
