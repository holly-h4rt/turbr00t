package androidx.work;

import android.content.Context;
import i.b21;
import i.bd3;
import i.gu;
import i.hq;
import i.qb1;
import i.zc3;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class WorkManagerInitializer implements b21 {
    static {
        qb1.m8389("WrkMgrInitializer");
    }

    @Override // i.b21
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }

    @Override // i.b21
    /* renamed from: ۦۖ۫ */
    public final Object mo2277(Context context) {
        qb1.m8390().getClass();
        gu guVar = new gu(new hq(1));
        context.getClass();
        synchronized (zc3.f17241) {
            if (zc3.f17242 == null) {
                Context applicationContext = context.getApplicationContext();
                zc3 zc3Var = zc3.f17243;
                if (zc3Var == null) {
                    zc3Var = bd3.m3768(applicationContext, guVar);
                    zc3.f17243 = zc3Var;
                }
                zc3.f17242 = zc3Var;
            } else if (zc3.f17243 != null) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
        }
        return zc3.m10348(context);
    }
}
