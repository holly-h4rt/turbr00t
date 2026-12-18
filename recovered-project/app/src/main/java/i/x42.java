package i;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Bundle;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Li/x42;", "Landroid/app/Fragment;", "<init>", "()V", "i/ed1", "a", "i/v42", "lifecycle-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public class x42 extends Fragment {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ int f16085 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ed1 f16086;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final w42 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            w42.m9770(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            int i2 = x42.f16085;
            v42.m9608(activity, c81.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i2 = x42.f16085;
            v42.m9608(activity, c81.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i2 = x42.f16085;
            v42.m9608(activity, c81.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i2 = x42.f16085;
            v42.m9608(activity, c81.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i2 = x42.f16085;
            v42.m9608(activity, c81.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i2 = x42.f16085;
            v42.m9608(activity, c81.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            activity.getClass();
            bundle.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            activity.getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m9875(c81.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m9875(c81.ON_DESTROY);
        this.f16086 = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m9875(c81.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        ed1 ed1Var = this.f16086;
        if (ed1Var != null) {
            ((jy1) ed1Var.f4996).m6377();
        }
        m9875(c81.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        ed1 ed1Var = this.f16086;
        if (ed1Var != null) {
            jy1 jy1Var = (jy1) ed1Var.f4996;
            int i2 = jy1Var.f8045 + 1;
            jy1Var.f8045 = i2;
            if (i2 == 1 && jy1Var.f8047) {
                jy1Var.f8043.m7516(c81.ON_START);
                jy1Var.f8047 = false;
            }
        }
        m9875(c81.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m9875(c81.ON_STOP);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9875(c81 c81Var) {
    }
}
