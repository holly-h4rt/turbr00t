package i;

import com.aspsine.multithreaddownload.core.BannerInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import java.util.function.ToLongFunction;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ud implements ToLongFunction {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14583;

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        int i2 = this.f14583;
        if (i2 == 0) {
            return ((mc) obj).f9547;
        }
        if (i2 == 1) {
            return ((mc) obj).f9550;
        }
        if (i2 == 2) {
            return ((HomeTabInfo) obj).getOrderId();
        }
        BannerInfo bannerInfo = (BannerInfo) obj;
        return i2 != 3 ? bannerInfo.getId() : bannerInfo.getShownCounter();
    }
}
