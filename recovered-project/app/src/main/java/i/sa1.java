package i;

import android.content.Context;
import androidx.work.WorkerParameters;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class sa1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f13412;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final WorkerParameters f13413;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f13414;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final AtomicInteger f13415 = new AtomicInteger(-256);

    public sa1(Context context, WorkerParameters workerParameters) {
        this.f13414 = context;
        this.f13413 = workerParameters;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m9119() {
        return this.f13415.get() != -256;
    }

    /* renamed from: ۦۖ۫ */
    public abstract in mo2598();

    /* renamed from: ۦۖ۬ */
    public abstract in mo2599();
}
