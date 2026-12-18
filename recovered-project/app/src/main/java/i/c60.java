package i;

import android.app.Activity;
import idm.internet.download.manager.userscript.UserScript;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c60 extends jr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Activity f3575;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ String f3576;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ n9 f3577;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Runnable f3578;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c60(Activity activity, Activity activity2, String str, n9 n9Var, Runnable runnable) {
        super(activity);
        this.f3575 = activity2;
        this.f3576 = str;
        this.f3577 = n9Var;
        this.f3578 = runnable;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        du2 m6425 = k13.m6389(this.f3575).m6425();
        AtomicReference atomicReference = this.f7957;
        return p13.m8034(this.f3575, p13.m8044(atomicReference, this.f3576), this.f3576, this, atomicReference, null, m6425);
    }

    @Override // i.jr0
    public final void onCancelled2() {
        Runnable runnable = this.f3578;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // i.jr0
    public final void onError2(Throwable th) {
        super.onError2(th);
        Runnable runnable = this.f3578;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // i.jr0
    public final void onSuccess2(Object obj) {
        n9 n9Var = this.f3577;
        Runnable runnable = this.f3578;
        idm.internet.download.manager.a.m10883(this.f3575, (UserScript) obj, n9Var, runnable);
    }
}
