package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ww2 extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public /* synthetic */ boolean f15923;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Context f15924;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww2(Context context, bx bxVar) {
        super(2, bxVar);
        this.f15924 = context;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        ww2 ww2Var = new ww2(this.f15924, bxVar);
        ww2Var.f15923 = ((Boolean) obj).booleanValue();
        return ww2Var;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        ww2 ww2Var = (ww2) create(bool, (bx) obj2);
        zw2 zw2Var = zw2.f17509;
        ww2Var.invokeSuspend(zw2Var);
        return zw2Var;
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        qk0.m8597(obj);
        boolean z = this.f15923;
        HashMap hashMap = ft1.f5771;
        Context context = this.f15924;
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        ft1.m5444(packageManager, new ComponentName(context, (Class<?>) RescheduleReceiver.class), z, dt1.f4606);
        return zw2.f17509;
    }
}
