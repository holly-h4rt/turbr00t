package androidx.work;

import android.content.Context;
import i.b23;
import i.bd3;
import i.c51;
import i.in;
import i.kx;
import i.sa1;
import i.xx;
import i.y21;
import i.yx;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/work/CoroutineWorker;", "Li/sa1;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "i/xx", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class CoroutineWorker extends sa1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final WorkerParameters f1710;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final xx f1711;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f1710 = workerParameters;
        this.f1711 = xx.f16433;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public abstract Object mo2597(yx yxVar);

    @Override // i.sa1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final in mo2598() {
        c51 m3750 = bd3.m3750();
        xx xxVar = this.f1711;
        xxVar.getClass();
        return b23.m3644(y21.m10019(xxVar, m3750), new yx(this, null, 0));
    }

    @Override // i.sa1
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final in mo2599() {
        xx xxVar = xx.f16433;
        kx kxVar = this.f1711;
        if (y21.m9980(kxVar, xxVar)) {
            kxVar = this.f1710.f1714;
        }
        kxVar.getClass();
        return b23.m3644(kxVar.mo5989(bd3.m3750()), new yx(this, null, 1));
    }
}
