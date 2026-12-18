package i;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class my1 {

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final String f9919 = qb1.m8389("Processor");

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final WorkDatabase f9921;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final rr f9923;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Context f9928;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final gu f9930;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final HashMap f9926 = new HashMap();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final HashMap f9922 = new HashMap();

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final HashSet f9924 = new HashSet();

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final ArrayList f9925 = new ArrayList();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public PowerManager.WakeLock f9929 = null;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final Object f9920 = new Object();

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final HashMap f9927 = new HashMap();

    public my1(Context context, gu guVar, rr rrVar, WorkDatabase workDatabase) {
        this.f9928 = context;
        this.f9930 = guVar;
        this.f9923 = rrVar;
        this.f9921 = workDatabase;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m7337(de3 de3Var, int i2) {
        if (de3Var == null) {
            qb1.m8390().getClass();
            return false;
        }
        de3Var.f4399.m5990(new rd3(i2));
        qb1.m8390().getClass();
        return true;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final de3 m7338(String str) {
        de3 de3Var = (de3) this.f9922.remove(str);
        boolean z = de3Var != null;
        if (!z) {
            de3Var = (de3) this.f9926.remove(str);
        }
        this.f9927.remove(str);
        if (z) {
            synchronized (this.f9920) {
                if (this.f9922.isEmpty()) {
                    Context context = this.f9928;
                    String str2 = el2.f5081;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    try {
                        this.f9928.startService(intent);
                    } catch (Throwable th) {
                        qb1.m8390().m8393(f9919, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f9929;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f9929 = null;
                    }
                }
            }
        }
        return de3Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7339(rh0 rh0Var) {
        synchronized (this.f9920) {
            this.f9925.add(rh0Var);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final de3 m7340(String str) {
        de3 de3Var = (de3) this.f9922.get(str);
        return de3Var == null ? (de3) this.f9926.get(str) : de3Var;
    }
}
