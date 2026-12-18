package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import i.ac2;
import i.bd3;
import i.bw;
import i.cx;
import i.em;
import i.fv;
import i.gi;
import i.jd3;
import i.jk;
import i.kz;
import i.lr;
import i.lx;
import i.mh;
import i.nd3;
import i.nx;
import i.oa1;
import i.oc3;
import i.p12;
import i.qb1;
import i.qe3;
import i.qk0;
import i.qv;
import i.ra1;
import i.rr;
import i.rv;
import i.sa1;
import i.sv;
import i.tv;
import i.uv;
import i.ux;
import i.vv;
import i.yx;
import i.zc3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "i/qv", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ConstraintTrackingWorker extends CoroutineWorker {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final WorkerParameters f1737;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f1737 = workerParameters;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m2619(ConstraintTrackingWorker constraintTrackingWorker, sa1 sa1Var, em emVar, jd3 jd3Var, cx cxVar) {
        sv svVar;
        int i2;
        constraintTrackingWorker.getClass();
        if (cxVar instanceof sv) {
            svVar = (sv) cxVar;
            int i3 = svVar.f13628;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                svVar.f13628 = i3 - Integer.MIN_VALUE;
                Object obj = svVar.f13626;
                i2 = svVar.f13628;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    uv uvVar = new uv(sa1Var, emVar, jd3Var, null);
                    svVar.f13628 = 1;
                    ac2 ac2Var = new ac2(svVar, svVar.getContext());
                    obj = gi.m5611(ac2Var, true, ac2Var, uvVar);
                    ux uxVar = ux.f14912;
                    if (obj == uxVar) {
                        return uxVar;
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qk0.m8597(obj);
                }
                obj.getClass();
                return obj;
            }
        }
        svVar = new sv(constraintTrackingWorker, cxVar);
        Object obj2 = svVar.f13626;
        i2 = svVar.f13628;
        if (i2 != 0) {
        }
        obj2.getClass();
        return obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|7|(1:(2:10|11)(4:18|19|14|15))(3:20|(1:22)(1:86)|(2:84|85)(2:26|(2:28|29)(7:30|(4:33|(3:35|36|37)(1:39)|38|31)|40|41|(1:43)|44|(2:46|47)(10:48|49|50|51|52|53|54|55|56|(2:58|59)))))|12|13|14|15))|88|6|7|(0)(0)|12|13|14|15) */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0111, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r2v10, types: [i.sa1] */
    /* JADX WARN: Type inference failed for: r2v12, types: [i.sa1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [i.sa1] */
    /* JADX WARN: Type inference failed for: r3v3, types: [i.sa1] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m2620(ConstraintTrackingWorker constraintTrackingWorker, cx cxVar) {
        vv vvVar;
        int i2;
        String str;
        int i3;
        Object obj;
        ?? m8031;
        mh mhVar;
        WorkerParameters workerParameters = constraintTrackingWorker.f1737;
        Context context = constraintTrackingWorker.f13414;
        WorkerParameters workerParameters2 = constraintTrackingWorker.f13413;
        if (cxVar instanceof vv) {
            vvVar = (vv) cxVar;
            int i4 = vvVar.f15446;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                vvVar.f15446 = i4 - Integer.MIN_VALUE;
                vv vvVar2 = vvVar;
                Object obj2 = vvVar2.f15445;
                i2 = vvVar2.f15446;
                Object obj3 = null;
                if (i2 != 0) {
                    qk0.m8597(obj2);
                    kz kzVar = workerParameters2.f1715;
                    kzVar.getClass();
                    Object obj4 = kzVar.f8714.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                    String str2 = obj4 instanceof String ? (String) obj4 : null;
                    if (str2 == null || str2.length() == 0) {
                        qb1.m8390().m8394(bw.f3439, "No worker to delegate to.");
                        return new oa1();
                    }
                    zc3 m10348 = zc3.m10348(context);
                    nd3 mo2603 = m10348.f17253.mo2603();
                    String uuid = workerParameters2.f1716.toString();
                    uuid.getClass();
                    jd3 m7538 = mo2603.m7538(uuid);
                    if (m7538 == null) {
                        return new oa1();
                    }
                    rr rrVar = m10348.f17248;
                    rrVar.getClass();
                    em emVar = new em(rrVar);
                    ArrayList arrayList = emVar.f5091;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((fv) next).mo5449(m7538)) {
                            arrayList2.add(next);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        qb1 m8390 = qb1.m8390();
                        String str3 = oc3.f10659;
                        lr.m6817(arrayList2, null, null, null, new lx(12), 31);
                        m8390.getClass();
                    }
                    if (!arrayList2.isEmpty()) {
                        String str4 = bw.f3439;
                        qb1.m8390().getClass();
                        return new Object();
                    }
                    String str5 = bw.f3439;
                    qb1.m8390().getClass();
                    try {
                        p12 p12Var = workerParameters2.f1713;
                        context.getClass();
                        m8031 = p12Var.m8031(context, str2, workerParameters);
                        mhVar = (mh) workerParameters.f1712.f13003;
                        mhVar.getClass();
                    } catch (Throwable unused) {
                        String str6 = bw.f3439;
                        qb1.m8390().getClass();
                        m10348.f17251.getClass();
                        obj = new oa1();
                    }
                    try {
                        nx m3764 = bd3.m3764(mhVar);
                        ?? r2 = m8031;
                        tv tvVar = new tv(constraintTrackingWorker, r2, emVar, m7538, null);
                        vvVar2.f15444 = r2;
                        vvVar2.f15446 = 1;
                        obj2 = qe3.m8536(m3764, tvVar, vvVar2);
                        ux uxVar = ux.f14912;
                        workerParameters = r2;
                        if (obj2 == uxVar) {
                            return uxVar;
                        }
                    } catch (CancellationException e) {
                        e = e;
                        workerParameters = m8031;
                        ?? r3 = workerParameters;
                        if (constraintTrackingWorker.m9119() || (e instanceof qv)) {
                            if (Build.VERSION.SDK_INT < 31) {
                                i3 = -512;
                            } else if (constraintTrackingWorker.m9119()) {
                                i3 = constraintTrackingWorker.f13415.get();
                            } else {
                                if (!(e instanceof qv)) {
                                    str = "Unreachable";
                                    jk.m6318(str);
                                    return obj3;
                                }
                                i3 = ((qv) e).f12524;
                            }
                            r3.f13415.compareAndSet(-256, i3);
                        }
                        if (!(e instanceof qv)) {
                            throw e;
                        }
                        obj = new Object();
                        obj3 = obj;
                        return obj3;
                    }
                } else {
                    if (i2 != 1) {
                        str = "call to 'resume' before 'invoke' with coroutine";
                        jk.m6318(str);
                        return obj3;
                    }
                    ?? r22 = vvVar2.f15444;
                    qk0.m8597(obj2);
                    workerParameters = r22;
                }
                obj = (ra1) obj2;
                obj3 = obj;
                return obj3;
            }
        }
        vvVar = new vv(constraintTrackingWorker, cxVar);
        vv vvVar22 = vvVar;
        Object obj22 = vvVar22.f15445;
        i2 = vvVar22.f15446;
        Object obj32 = null;
        if (i2 != 0) {
        }
        obj = (ra1) obj22;
        obj32 = obj;
        return obj32;
    }

    @Override // androidx.work.CoroutineWorker
    /* renamed from: ۦۖۢ */
    public final Object mo2597(yx yxVar) {
        Executor executor = this.f13413.f1717;
        executor.getClass();
        return qe3.m8536(bd3.m3764(executor), new rv(this, null, 0), yxVar);
    }
}
