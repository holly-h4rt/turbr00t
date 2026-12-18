package i;

import android.content.Context;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class x6 implements Choreographer.FrameCallback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f16098;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16099 = 1;

    public /* synthetic */ x6(Runnable runnable) {
        this.f16098 = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        int i2 = this.f16099;
        Object obj = this.f16098;
        if (i2 == 0) {
            ((Runnable) obj).run();
            return;
        }
        i7.m6051(Looper.getMainLooper()).postDelayed(new y7((Context) obj, 16), new Random().nextInt(1000) + 5000);
    }
}
