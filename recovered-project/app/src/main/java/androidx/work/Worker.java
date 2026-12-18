package androidx.work;

import android.content.Context;
import i.ga;
import i.in;
import i.lt2;
import i.qb;
import i.ra1;
import i.sa1;
import i.x12;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/Worker;", "Li/sa1;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class Worker extends sa1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public abstract ra1 mo2600();

    @Override // i.sa1
    /* renamed from: ۦۖ۫ */
    public final in mo2598() {
        Executor executor = this.f13413.f1717;
        executor.getClass();
        return lt2.O(new x12(13, executor, new qb(this, 11)));
    }

    @Override // i.sa1
    /* renamed from: ۦۖ۬ */
    public final in mo2599() {
        Executor executor = this.f13413.f1717;
        executor.getClass();
        return lt2.O(new x12(13, executor, new ga(this, 14)));
    }
}
