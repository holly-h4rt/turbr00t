package i;

import android.net.ConnectivityManager;
import androidx.work.impl.WorkDatabase;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class jg implements lq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7792;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f7793;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f7794;

    public /* synthetic */ jg(int i2, Object obj, Object obj2) {
        this.f7792 = i2;
        this.f7793 = obj;
        this.f7794 = obj2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, i.z32] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final Object m6251() {
        int i2;
        long m9479;
        pw0[] pw0VarArr;
        gw0 gw0Var = (gw0) this.f7793;
        ud2 ud2Var = (ud2) this.f7794;
        ?? obj = new Object();
        hw0 hw0Var = gw0Var.f6362;
        synchronized (hw0Var.f6885) {
            synchronized (hw0Var) {
                ud2 ud2Var2 = hw0Var.f6882;
                ud2 ud2Var3 = new ud2();
                ud2Var2.getClass();
                for (int i3 = 0; i3 < 10; i3++) {
                    if (((1 << i3) & ud2Var2.f14619) != 0) {
                        ud2Var3.m9478(i3, ud2Var2.f14618[i3]);
                    }
                }
                for (int i4 = 0; i4 < 10; i4++) {
                    if (((1 << i4) & ud2Var.f14619) != 0) {
                        ud2Var3.m9478(i4, ud2Var.f14618[i4]);
                    }
                }
                obj.f17119 = ud2Var3;
                m9479 = ud2Var3.m9479() - ud2Var2.m9479();
                pw0VarArr = (m9479 == 0 || hw0Var.f6875.isEmpty()) ? null : (pw0[]) hw0Var.f6875.values().toArray(new pw0[0]);
                ud2 ud2Var4 = (ud2) obj.f17119;
                ud2Var4.getClass();
                hw0Var.f6882 = ud2Var4;
                dm2.m4862(hw0Var.f6888, hw0Var.f6877 + " onSettings", new jg(5, hw0Var, obj));
            }
            try {
                hw0Var.f6885.m8711((ud2) obj.f17119);
            } catch (IOException e) {
                vg0 vg0Var = vg0.PROTOCOL_ERROR;
                hw0Var.m5950(vg0Var, vg0Var, e);
            }
        }
        if (pw0VarArr != null) {
            for (pw0 pw0Var : pw0VarArr) {
                synchronized (pw0Var) {
                    pw0Var.f11866 += m9479;
                    if (m9479 > 0) {
                        pw0Var.notifyAll();
                    }
                }
            }
        }
        return zw2.f17509;
    }

    @Override // i.lq0
    public final Object invoke() {
        String str;
        final boolean z;
        pc3 pc3Var;
        switch (this.f7792) {
            case 0:
                lg lgVar = (lg) this.f7793;
                kg kgVar = (kg) this.f7794;
                ov ovVar = lgVar.f8966;
                ovVar.getClass();
                synchronized (ovVar.f10897) {
                    if (ovVar.f10894.remove(kgVar) && ovVar.f10894.isEmpty()) {
                        ovVar.mo7563();
                    }
                    break;
                }
            case 1:
                String str2 = (String) this.f7793;
                zc3 zc3Var = (zc3) this.f7794;
                WorkDatabase workDatabase = zc3Var.f17253;
                workDatabase.getClass();
                workDatabase.m3364(new o7(workDatabase, str2, zc3Var, 17));
                wb2.m9790(zc3Var.f17251, workDatabase, zc3Var.f17244);
                break;
            case 2:
                zc3 zc3Var2 = (zc3) this.f7793;
                UUID uuid = (UUID) this.f7794;
                WorkDatabase workDatabase2 = zc3Var2.f17253;
                workDatabase2.getClass();
                workDatabase2.m3364(new z4(15, zc3Var2, uuid));
                wb2.m9790(zc3Var2.f17251, zc3Var2.f17253, zc3Var2.f17244);
                break;
            case 3:
                hw0 hw0Var = (hw0) this.f7793;
                pw0 pw0Var = (pw0) this.f7794;
                try {
                    hw0Var.f6874.mo4979(pw0Var);
                    break;
                } catch (IOException e) {
                    Logger logger = lv1.f9168;
                    lv1.f9169.mo3671(4, "Http2Connection.Listener failure for " + hw0Var.f6877);
                    try {
                        pw0Var.m8271(vg0.PROTOCOL_ERROR, e);
                        break;
                    } catch (IOException unused) {
                        break;
                    }
                }
            case 4:
                return m6251();
            case 5:
                hw0 hw0Var2 = (hw0) this.f7793;
                hw0Var2.f6874.mo5218(hw0Var2, (ud2) ((z32) this.f7794).f17119);
                break;
            case 6:
                z20 z20Var = (z20) this.f7793;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f7794;
                synchronized (ce2.f3690) {
                    LinkedHashMap linkedHashMap = ce2.f3692;
                    linkedHashMap.remove(z20Var);
                    if (linkedHashMap.isEmpty()) {
                        qb1 m8390 = qb1.m8390();
                        String str3 = oc3.f10659;
                        m8390.getClass();
                        connectivityManager.unregisterNetworkCallback(ce2.f3691);
                        ce2.f3688 = null;
                        ce2.f3689 = null;
                        ce2.f3687 = false;
                    }
                    break;
                }
            default:
                final zc3 zc3Var3 = (zc3) this.f7793;
                bv1 bv1Var = (bv1) this.f7794;
                nd3 mo2603 = zc3Var3.f17253.mo2603();
                List m7532 = mo2603.m7532("idm_scheduled_backup");
                if (m7532.size() <= 1) {
                    id3 id3Var = (id3) lr.m6815(m7532);
                    if (id3Var == null) {
                        pc3Var = new pc3(zc3Var3, "idm_scheduled_backup", uh0.f14694, qe3.m8502(bv1Var), 0);
                    } else {
                        String str4 = id3Var.f7226;
                        jd3 m7538 = mo2603.m7538(str4);
                        if (m7538 == null) {
                            jk.m6318(f30.m5288("WorkSpec with ", str4, ", that matches a name \"idm_scheduled_backup\", wasn't found"));
                            return null;
                        }
                        if (!m7538.m6243()) {
                            str = "Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.";
                        } else if (id3Var.f7225 == yc3.f16700) {
                            mo2603.m7537(str4);
                            pc3Var = new pc3(zc3Var3, "idm_scheduled_backup", uh0.f14694, qe3.m8502(bv1Var), 0);
                        } else {
                            final jd3 m6241 = jd3.m6241(bv1Var.f6592, id3Var.f7226, null, null, null, 0, 0L, 0, 0, 0L, 0, 33554430);
                            my1 my1Var = zc3Var3.f17245;
                            my1Var.getClass();
                            final WorkDatabase workDatabase3 = zc3Var3.f17253;
                            workDatabase3.getClass();
                            gu guVar = zc3Var3.f17251;
                            guVar.getClass();
                            final List list = zc3Var3.f17244;
                            list.getClass();
                            final Set set = bv1Var.f6594;
                            final String str5 = m6241.f7716;
                            final jd3 m75382 = workDatabase3.mo2603().m7538(str5);
                            if (m75382 == null) {
                                jk.m6316(f30.m5288("Worker with ", str5, " doesn't exist"));
                                return null;
                            }
                            if (!m75382.f7715.m10139()) {
                                if (!(m75382.m6243() ^ m6241.m6243())) {
                                    synchronized (my1Var.f9920) {
                                        z = my1Var.m7340(str5) != null;
                                    }
                                    if (!z) {
                                        Iterator it = list.iterator();
                                        while (it.hasNext()) {
                                            ((tb2) it.next()).mo6332(str5);
                                        }
                                    }
                                    workDatabase3.m3364(new Runnable(str5, m75382, m6241, list, set, z, zc3Var3) { // from class: i.sd3

                                        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
                                        public final /* synthetic */ List f13448;

                                        /* renamed from: ۦۖۖ, reason: contains not printable characters */
                                        public final /* synthetic */ Set f13449;

                                        /* renamed from: ۦۖۗ, reason: contains not printable characters */
                                        public final /* synthetic */ boolean f13450;

                                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                                        public final /* synthetic */ String f13452;

                                        /* renamed from: ۦۖۜ, reason: contains not printable characters */
                                        public final /* synthetic */ jd3 f13453;

                                        /* renamed from: ۦۖ۟, reason: contains not printable characters */
                                        public final /* synthetic */ jd3 f13454;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            WorkDatabase workDatabase4 = WorkDatabase.this;
                                            nd3 mo26032 = workDatabase4.mo2603();
                                            pd3 mo2604 = workDatabase4.mo2604();
                                            jd3 jd3Var = this.f13454;
                                            yc3 yc3Var = jd3Var.f7715;
                                            int i2 = jd3Var.f7704;
                                            long j = jd3Var.f7703;
                                            int i3 = jd3Var.f7722 + 1;
                                            int i4 = jd3Var.f7701;
                                            long j2 = jd3Var.f7723;
                                            int i5 = jd3Var.f7720;
                                            jd3 jd3Var2 = this.f13453;
                                            jd3 m62412 = jd3.m6241(jd3Var2, null, yc3Var, null, null, i2, j, i4, i3, j2, i5, 29613053);
                                            if (jd3Var2.f7720 == 1) {
                                                m62412.f7723 = jd3Var2.f7723;
                                                m62412.f7720++;
                                            }
                                            jd3 m5050 = e10.m5050(this.f13448, m62412);
                                            mo26032.getClass();
                                            lt2.m6906(mo26032.f10214, false, true, new s(mo26032, m5050));
                                            mo2604.getClass();
                                            String str6 = this.f13452;
                                            str6.getClass();
                                            lt2.m6906(mo2604.f11655, false, true, new y20(str6, 20));
                                            mo2604.m8178(str6, this.f13449);
                                            if (this.f13450) {
                                                return;
                                            }
                                            mo26032.m7530(-1L, str6);
                                            ed3 mo2605 = workDatabase4.mo2605();
                                            mo2605.getClass();
                                            lt2.m6906(mo2605.f4997, false, true, new y20(str6, 7));
                                        }
                                    });
                                    if (!z) {
                                        wb2.m9790(guVar, workDatabase3, list);
                                        break;
                                    }
                                } else {
                                    throw new UnsupportedOperationException("Can't update " + (m75382.m6243() ? "Periodic" : "OneTime") + " Worker to " + ((Object) (m6241.m6243() ? "Periodic" : "OneTime")) + " Worker. Update operation must preserve worker's type.");
                                }
                            }
                        }
                    }
                    ng0.m7543(pc3Var);
                    break;
                } else {
                    str = "Can't apply UPDATE policy to the chains of work.";
                }
                jw0.m6358(str);
                return null;
        }
        return zw2.f17509;
    }
}
