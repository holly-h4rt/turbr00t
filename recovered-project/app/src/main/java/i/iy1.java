package i;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class iy1 extends uf0 {
    final /* synthetic */ jy1 this$0;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class a extends uf0 {
        final /* synthetic */ jy1 this$0;

        public a(jy1 jy1Var) {
            this.this$0 = jy1Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.m6377();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            jy1 jy1Var = this.this$0;
            int i2 = jy1Var.f8045 + 1;
            jy1Var.f8045 = i2;
            if (i2 == 1 && jy1Var.f8047) {
                jy1Var.f8043.m7516(c81.ON_START);
                jy1Var.f8047 = false;
            }
        }
    }

    public iy1(jy1 jy1Var) {
        this.this$0 = jy1Var;
    }

    @Override // i.uf0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // i.uf0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        jy1 jy1Var = this.this$0;
        int i2 = jy1Var.f8046 - 1;
        jy1Var.f8046 = i2;
        if (i2 == 0) {
            Handler handler = jy1Var.f8042;
            handler.getClass();
            handler.postDelayed(jy1Var.f8044, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        n7.m7476(activity, new a(this.this$0));
    }

    @Override // i.uf0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        jy1 jy1Var = this.this$0;
        int i2 = jy1Var.f8045 - 1;
        jy1Var.f8045 = i2;
        if (i2 == 0 && jy1Var.f8048) {
            jy1Var.f8043.m7516(c81.ON_STOP);
            jy1Var.f8047 = true;
        }
    }
}
