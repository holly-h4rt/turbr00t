package i;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yr1 implements OnBackAnimationCallback {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ lq0 f16946;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ mq0 f16947;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ mq0 f16948;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ lq0 f16949;

    public yr1(mq0 mq0Var, mq0 mq0Var2, lq0 lq0Var, lq0 lq0Var2) {
        this.f16948 = mq0Var;
        this.f16947 = mq0Var2;
        this.f16949 = lq0Var;
        this.f16946 = lq0Var2;
    }

    public final void onBackCancelled() {
        this.f16946.invoke();
    }

    public final void onBackInvoked() {
        this.f16949.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.f16947.invoke(new fc(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.f16948.invoke(new fc(backEvent));
    }
}
