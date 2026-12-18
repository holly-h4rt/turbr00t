package i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.work.impl.WorkDatabase;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zc3 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Object f17241;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static zc3 f17242;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static zc3 f17243;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final List f17244;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final my1 f17245;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final rr f17246;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public BroadcastReceiver.PendingResult f17247;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final rr f17248;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final v01 f17249;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f17250 = false;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final gu f17251;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f17252;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final WorkDatabase f17253;

    static {
        qb1.m8389("WorkManagerImpl");
        f17242 = null;
        f17243 = null;
        f17241 = new Object();
    }

    public zc3(Context context, final gu guVar, rr rrVar, final WorkDatabase workDatabase, final List list, my1 my1Var, rr rrVar2) {
        ut1 ut1Var;
        int i2 = 0;
        Context applicationContext = context.getApplicationContext();
        bx bxVar = null;
        if (applicationContext.isDeviceProtectedStorage()) {
            jk.m6318("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        qb1 qb1Var = new qb1(guVar.f6316, 0);
        synchronized (qb1.f12166) {
            if (qb1.f12165 == null) {
                qb1.f12165 = qb1Var;
            }
        }
        this.f17252 = applicationContext;
        this.f17246 = rrVar;
        this.f17253 = workDatabase;
        this.f17245 = my1Var;
        this.f17248 = rrVar2;
        this.f17251 = guVar;
        this.f17244 = list;
        zw zwVar = (zw) rrVar.f13007;
        int i3 = 1;
        this.f17249 = new v01(workDatabase, 1);
        final id2 id2Var = (id2) rrVar.f13004;
        int i4 = wb2.f15696;
        my1Var.m7339(new rh0() { // from class: i.ub2
            @Override // i.rh0
            /* renamed from: ۦۖۢ */
            public final void mo2615(xc3 xc3Var, boolean z) {
                id2Var.execute(new xd(workDatabase, xc3Var, list, guVar, 27));
            }
        });
        ((id2) rrVar.f13004).execute(new yn0(applicationContext, this));
        String str = xw2.f16431;
        zwVar.getClass();
        if (ly1.m7048(applicationContext, guVar)) {
            a72 a72Var = workDatabase.mo2603().f10214;
            lx lxVar = new lx(17);
            e31 m3365 = a72Var.m3365();
            String[] strArr = (String[]) Arrays.copyOf(new String[]{"workspec"}, 1);
            bu2 bu2Var = m3365.f4827;
            bu2Var.getClass();
            td2 td2Var = new td2();
            for (String str2 : strArr) {
                LinkedHashMap linkedHashMap = bu2Var.f3436;
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Set set = (Set) linkedHashMap.get(lowerCase);
                if (set != null) {
                    td2Var.addAll(set);
                } else {
                    td2Var.add(str2);
                }
            }
            String[] strArr2 = (String[]) bd3.m3744(td2Var).toArray(new String[0]);
            int length = strArr2.length;
            int[] iArr = new int[length];
            while (true) {
                if (i2 >= length) {
                    ut1Var = new ut1(strArr2, iArr);
                    break;
                }
                String str3 = strArr2[i2];
                LinkedHashMap linkedHashMap2 = bu2Var.f3428;
                String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                Integer num = (Integer) linkedHashMap2.get(lowerCase2);
                if (num == null) {
                    jk.m6316("There is no table with name ".concat(str3));
                    ut1Var = null;
                    break;
                } else {
                    iArr[i2] = num.intValue();
                    i2++;
                }
            }
            String[] strArr3 = (String[]) ut1Var.f14851;
            int[] iArr2 = (int[]) ut1Var.f14852;
            strArr3.getClass();
            iArr2.getClass();
            qe3.m8504(zwVar, null, null, new rv(new em0(y21.m10003(y21.m10002(new em0(i3, new tm0(y21.m10002(new yv(new tv(bu2Var, iArr2, strArr3, null), 4)), a72Var, lxVar), new uk2(4, null)))), new ww2(applicationContext, null)), bxVar, i3), 3);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static zc3 m10348(Context context) {
        zc3 zc3Var;
        Object obj = f17241;
        synchronized (obj) {
            synchronized (obj) {
                try {
                    zc3Var = f17242;
                    if (zc3Var == null) {
                        zc3Var = f17243;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zc3Var;
        }
        if (zc3Var != null) {
            return zc3Var;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10349() {
        hq hqVar = this.f17251.f6306;
        ga gaVar = new ga(this, 13);
        hqVar.getClass();
        boolean m6290 = ji.m6290();
        if (m6290) {
            try {
                Trace.beginSection(ji.m6280("ReschedulingWork"));
            } finally {
                if (m6290) {
                    Trace.endSection();
                }
            }
        }
        gaVar.invoke();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final us1 m10350(String str) {
        hq hqVar = this.f17251.f6306;
        String concat = "CancelWorkByName_".concat(str);
        id2 id2Var = (id2) this.f17246.f13004;
        id2Var.getClass();
        return bd3.m3753(hqVar, concat, id2Var, new jg(1, str, this));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m10351() {
        synchronized (f17241) {
            this.f17250 = true;
            BroadcastReceiver.PendingResult pendingResult = this.f17247;
            if (pendingResult != null) {
                pendingResult.finish();
                this.f17247 = null;
            }
        }
    }
}
