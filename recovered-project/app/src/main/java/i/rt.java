package i;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rt extends p71 implements lq0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f13057;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ tt f13058;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rt(tt ttVar, int i2) {
        super(0);
        this.f13057 = i2;
        this.f13058 = ttVar;
    }

    @Override // i.lq0
    public final Object invoke() {
        ot otVar;
        int i2 = this.f13057;
        tt ttVar = this.f13058;
        if (i2 == 0) {
            return new pb2(ttVar.getApplication(), ttVar, ttVar.getIntent() != null ? ttVar.getIntent().getExtras() : null);
        }
        int i3 = 1;
        if (i2 == 1) {
            ttVar.reportFullyDrawn();
            return zw2.f17509;
        }
        if (i2 == 2) {
            otVar = ttVar.reportFullyDrawnExecutor;
            return new kq0(otVar, new rt(ttVar, i3));
        }
        ds1 ds1Var = new ds1(new et(ttVar, i3));
        if (Build.VERSION.SDK_INT < 33) {
            return ds1Var;
        }
        if (y21.m9980(Looper.myLooper(), Looper.getMainLooper())) {
            ttVar.getLifecycle().mo5099(new jt(0, ds1Var, ttVar));
            return ds1Var;
        }
        new Handler(Looper.getMainLooper()).post(new z4(16, ttVar, ds1Var));
        return ds1Var;
    }
}
