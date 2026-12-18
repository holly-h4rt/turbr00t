package i;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ta implements Executor {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13892;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f13893;

    public /* synthetic */ ta(Object obj, int i2) {
        this.f13892 = i2;
        this.f13893 = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i2 = this.f13892;
        Object obj = this.f13893;
        if (i2 != 0) {
            ((Handler) obj).post(runnable);
        } else {
            ((p7) obj).m8122(runnable);
        }
    }
}
