package i;

import idm.internet.download.manager.DownloadService;
import java.util.function.BiFunction;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class a90 implements BiFunction {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2603;

    public /* synthetic */ a90(int i2) {
        this.f2603 = i2;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i2 = this.f2603;
        if (i2 == 0) {
            return Long.valueOf(Long.max(((Long) obj).longValue(), ((Long) obj2).longValue()));
        }
        if (i2 != 1) {
            return Integer.valueOf(Integer.sum(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
        }
        ba0 ba0Var = (ba0) obj;
        ba0 ba0Var2 = (ba0) obj2;
        kr2 kr2Var = DownloadService.f17625;
        return (!DownloadService.m10580(ba0Var.f3098, ba0Var2.f3098) || ba0Var.f3097.f15079 <= ba0Var2.f3097.f15079) ? ba0Var2 : ba0Var;
    }
}
