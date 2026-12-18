package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import i.b21;
import i.c81;
import i.g81;
import i.h81;
import i.iy1;
import i.jk;
import i.jy1;
import i.t80;
import i.xf0;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Li/b21;", "Li/k81;", "<init>", "()V", "lifecycle-process"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ProcessLifecycleInitializer implements b21 {
    @Override // i.b21
    public final List dependencies() {
        return xf0.f16260;
    }

    @Override // i.b21
    /* renamed from: ۦۖ۫ */
    public final Object mo2277(Context context) {
        context.getClass();
        t80 m9253 = t80.m9253(context);
        m9253.getClass();
        if (!((HashSet) m9253.f13865).contains(ProcessLifecycleInitializer.class)) {
            jk.m6318("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!h81.f6513.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new g81());
        }
        jy1 jy1Var = jy1.f8041;
        jy1Var.getClass();
        jy1Var.f8042 = new Handler();
        jy1Var.f8043.m7516(c81.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new iy1(jy1Var));
        return jy1Var;
    }
}
