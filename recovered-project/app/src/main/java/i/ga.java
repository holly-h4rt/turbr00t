package i;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.biometric.internal.ui.FingerprintDialogActivity;
import androidx.work.Worker;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ga implements lq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6028;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f6029;

    public /* synthetic */ ga(Object obj, int i2) {
        this.f6028 = i2;
        this.f6029 = obj;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:71|72|73|(8:75|76|77|(2:79|(2:117|118)(4:82|83|84|(2:86|(2:101|102)(6:90|91|92|93|94|(2:96|97)))(3:105|106|107)))|120|121|122|(2:124|125))|136|(2:137|138)|(12:141|142|143|144|(3:146|(4:148|149|150|151)(2:175|176)|152)(4:177|178|179|181)|153|154|155|156|157|(4:159|160|161|162)(2:170|171)|139)|185|186|187|188|189|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02d8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02e8 A[Catch: all -> 0x0339, TRY_LEAVE, TryCatch #10 {all -> 0x0339, blocks: (B:51:0x0142, B:53:0x0150, B:54:0x0159, B:73:0x01b9, B:75:0x01c3, B:125:0x0282, B:135:0x027c, B:136:0x0283, B:159:0x02e8, B:171:0x02fc, B:174:0x02e2, B:59:0x0305, B:63:0x0316, B:64:0x031d, B:202:0x031f, B:203:0x0322, B:205:0x0323, B:206:0x0338, B:156:0x02dd, B:77:0x01cc, B:79:0x01d5, B:82:0x01e5, B:97:0x0267, B:115:0x0261, B:117:0x0268, B:118:0x026d, B:111:0x025c, B:84:0x01ee, B:86:0x01f7, B:90:0x0214, B:101:0x022d, B:102:0x0232, B:106:0x0233, B:107:0x0259, B:131:0x0277, B:56:0x0162, B:66:0x016d, B:72:0x0197, B:196:0x02fd, B:197:0x0302), top: B:50:0x0142, inners: #2, #8, #14, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // i.lq0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        fq0 fq0Var;
        ArrayList arrayList;
        ut1 ut1Var;
        int m3983;
        long size;
        long j;
        long j2;
        ArrayList arrayList2;
        Throwable th;
        long j3;
        long j4;
        Throwable th2;
        Throwable th3;
        int m3604;
        ut1 ut1Var2;
        int i2 = this.f6028;
        zw2 zw2Var = zw2.f17509;
        Object obj = this.f6029;
        int i3 = 1;
        ?? r4 = 0;
        Object[] objArr = 0;
        switch (i2) {
            case 0:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                return new a0(objArr2);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return ((yy) obj).mo5108(":memory:");
            case 3:
                int i4 = FingerprintDialogActivity.f623;
                return ((FingerprintDialogActivity) obj).getDefaultViewModelProviderFactory();
            case 4:
                gq0 gq0Var = (gq0) obj;
                String str = gq0Var.f6281;
                if (str == null || !gq0Var.f6282) {
                    fq0Var = new fq0(gq0Var.f6280, gq0Var.f6281, new mz(22, (byte) 0), gq0Var.f6283, gq0Var.f6277);
                } else {
                    Context context = gq0Var.f6280;
                    context.getClass();
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    noBackupFilesDir.getClass();
                    fq0Var = new fq0(gq0Var.f6280, new File(noBackupFilesDir, str).getAbsolutePath(), new mz(22, (byte) 0), gq0Var.f6283, gq0Var.f6277);
                }
                fq0Var.setWriteAheadLoggingEnabled(gq0Var.f6279);
                return fq0Var;
            case 5:
                return (List) obj;
            case 6:
                hw0 hw0Var = (hw0) obj;
                hw0Var.getClass();
                try {
                    hw0Var.f6885.m8712(2, 0, false);
                    return zw2Var;
                } catch (IOException e) {
                    vg0 vg0Var = vg0.PROTOCOL_ERROR;
                    hw0Var.m5950(vg0Var, vg0Var, e);
                    return zw2Var;
                }
            case 7:
                WorkDatabase_Impl workDatabase_Impl = ((e31) obj).f4828;
                return Boolean.valueOf(!workDatabase_Impl.m3366() || workDatabase_Impl.m3359());
            case 8:
                p52 p52Var = (p52) obj;
                ClassLoader classLoader = p52Var.f11501;
                wj0 wj0Var = p52Var.f11503;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList<URL> list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (URL url : list) {
                    url.getClass();
                    if (y21.m9980(url.getProtocol(), "file")) {
                        String str2 = zu1.f17489;
                        ut1Var2 = new ut1(wj0Var, bu0.m3835(new File(url.toURI())));
                    } else {
                        ut1Var2 = null;
                    }
                    if (ut1Var2 != null) {
                        arrayList3.add(ut1Var2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList<URL> list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList4 = new ArrayList();
                for (URL url2 : list2) {
                    url2.getClass();
                    String url3 = url2.toString();
                    url3.getClass();
                    if (!jj2.m6307(url3, "jar:file:", r4) || (m3983 = cj2.m3983(r4, 6, url3, "!")) == -1) {
                        arrayList = arrayList3;
                        ut1Var = null;
                    } else {
                        String str3 = zu1.f17489;
                        zu1 m3835 = bu0.m3835(new File(URI.create(url3.substring(4, m3983))));
                        r61 mo7186 = wj0Var.mo7186(m3835);
                        try {
                            size = mo7186.size();
                            j = size - 22;
                            j2 = 0;
                        } finally {
                        }
                        if (j < 0) {
                            throw new IOException("not a zip: size=" + mo7186.size());
                        }
                        long max = Math.max(size - 65558, 0L);
                        while (true) {
                            b22 b22Var = new b22(mo7186.m8763(j));
                            try {
                                long j5 = j2;
                                if (b22Var.m3604() == 101010256) {
                                    boolean m3601 = b22Var.m3601() & 65535;
                                    boolean m36012 = b22Var.m3601() & 65535;
                                    long m36013 = b22Var.m3601() & 65535;
                                    arrayList = arrayList3;
                                    if (m36013 != (b22Var.m3601() & 65535) || m3601 != 0 || m36012 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    b22Var.skip(4L);
                                    int m36014 = b22Var.m3601() & 65535;
                                    ug0 ug0Var = new ug0(m36014, m36013, b22Var.m3604() & 4294967295L);
                                    b22Var.m3608(m36014);
                                    b22Var.close();
                                    long j6 = j - 20;
                                    if (j6 > j5) {
                                        b22 b22Var2 = new b22(mo7186.m8763(j6));
                                        try {
                                            if (b22Var2.m3604() == 117853008) {
                                                int m36042 = b22Var2.m3604();
                                                long m3605 = b22Var2.m3605();
                                                if (b22Var2.m3604() != i3 || m36042 != 0) {
                                                    throw new IOException("unsupported zip: spanned");
                                                }
                                                b22 b22Var3 = new b22(mo7186.m8763(m3605));
                                                try {
                                                    m3604 = b22Var3.m3604();
                                                } catch (Throwable th4) {
                                                    try {
                                                    } catch (Throwable th5) {
                                                        uv2.m9561(th4, th5);
                                                    }
                                                    th3 = th4;
                                                }
                                                if (m3604 != 101075792) {
                                                    throw new IOException("bad zip: expected " + qe3.m8516(101075792) + " but was " + qe3.m8516(m3604));
                                                }
                                                b22Var3.skip(12L);
                                                int m36043 = b22Var3.m3604();
                                                int m36044 = b22Var3.m3604();
                                                long m36052 = b22Var3.m3605();
                                                if (m36052 != b22Var3.m3605() || m36043 != 0 || m36044 != 0) {
                                                    throw new IOException("unsupported zip: spanned");
                                                }
                                                b22Var3.skip(8L);
                                                try {
                                                    th3 = null;
                                                } catch (Throwable th6) {
                                                    th3 = th6;
                                                }
                                                ug0Var = new ug0(m36014, m36052, b22Var3.m3605());
                                                if (th3 != null) {
                                                    throw th3;
                                                }
                                            }
                                            try {
                                                th2 = null;
                                            } catch (Throwable th7) {
                                                th2 = th7;
                                            }
                                        } catch (Throwable th8) {
                                            try {
                                            } catch (Throwable th9) {
                                                uv2.m9561(th8, th9);
                                            }
                                            th2 = th8;
                                        }
                                        if (th2 != null) {
                                            throw th2;
                                        }
                                    }
                                    ug0 ug0Var2 = ug0Var;
                                    ArrayList arrayList5 = new ArrayList();
                                    b22 b22Var4 = new b22(mo7186.m8763(ug0Var2.f14676));
                                    try {
                                        j3 = ug0Var2.f14677;
                                        j4 = j5;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        arrayList2 = arrayList5;
                                    }
                                    while (j4 < j3) {
                                        me3 m8524 = qe3.m8524(b22Var4);
                                        ArrayList arrayList6 = arrayList5;
                                        try {
                                            if (m8524.f9591 >= ug0Var2.f14676) {
                                                arrayList2 = arrayList6;
                                                throw new IOException("bad zip: local file header offset >= central directory offset");
                                                break;
                                            } else {
                                                zu1 zu1Var = p52.f11500;
                                                if (bu0.m3841(m8524.f9593)) {
                                                    arrayList2 = arrayList6;
                                                    try {
                                                        arrayList2.add(m8524);
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                    }
                                                } else {
                                                    arrayList2 = arrayList6;
                                                }
                                                j4++;
                                                arrayList5 = arrayList2;
                                            }
                                            th = th11;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            arrayList2 = arrayList6;
                                        }
                                        Throwable th13 = th;
                                        try {
                                        } catch (Throwable th14) {
                                            uv2.m9561(th13, th14);
                                        }
                                        th = th13;
                                        if (th == null) {
                                            throw th;
                                        }
                                        ne3 ne3Var = new ne3(m3835, wj0Var, qe3.m8498(arrayList2));
                                        try {
                                            mo7186.close();
                                        } catch (Throwable unused) {
                                        }
                                        ut1Var = new ut1(ne3Var, p52.f11500);
                                    }
                                    arrayList2 = arrayList5;
                                    th = null;
                                    if (th == null) {
                                    }
                                } else {
                                    ArrayList arrayList7 = arrayList3;
                                    b22Var.close();
                                    j--;
                                    if (j < max) {
                                        throw new IOException("not a zip: end of central directory signature not found");
                                    }
                                    j2 = j5;
                                    arrayList3 = arrayList7;
                                    i3 = 1;
                                }
                            } finally {
                                b22Var.close();
                            }
                        }
                    }
                    if (ut1Var != null) {
                        arrayList4.add(ut1Var);
                    }
                    arrayList3 = arrayList;
                    i3 = 1;
                    r4 = 0;
                }
                return lr.m6848(arrayList4, arrayList3);
            case 9:
                return qk0.O((z63) obj);
            case 10:
                ob2 ob2Var = (ob2) obj;
                ob2Var.getLifecycle().mo5099(new v22(ob2Var, objArr == true ? 1 : 0));
                return zw2Var;
            case 11:
                return obj;
            case 12:
                ng0.m7543((pc3) obj);
                return zw2Var;
            case 13:
                zc3 zc3Var = (zc3) obj;
                WorkDatabase workDatabase = zc3Var.f17253;
                Context context2 = zc3Var.f17252;
                String str4 = jl2.f7872;
                if (Build.VERSION.SDK_INT >= 34) {
                    e51.m5078(context2).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context2.getSystemService("jobscheduler");
                ArrayList m6328 = jl2.m6328(context2, jobScheduler);
                if (m6328 != null && !m6328.isEmpty()) {
                    Iterator it = m6328.iterator();
                    while (it.hasNext()) {
                        jl2.m6329(jobScheduler, ((JobInfo) it.next()).getId());
                    }
                }
                ((Number) lt2.m6906(workDatabase.mo2603().f10214, false, true, new lx(19))).intValue();
                wb2.m9790(zc3Var.f17251, workDatabase, zc3Var.f17244);
                return zw2Var;
            default:
                return ((Worker) obj).mo2600();
        }
    }
}
