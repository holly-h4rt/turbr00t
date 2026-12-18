package i;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class vb2 implements sb2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ExecutorService f15151;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15152;

    public vb2(int i2) {
        this.f15152 = i2;
        this.f15151 = i2 != 1 ? Executors.newSingleThreadExecutor() : Executors.newFixedThreadPool(4);
    }

    @Override // i.sb2
    public final void execute(Runnable runnable) {
        this.f15151.execute(runnable);
    }
}
