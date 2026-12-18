package i;

import acr.browser.lightning.utils.CapturedUrl;
import acr.browser.lightning.view.LightningView;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class xn implements Predicate {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ String f16340;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16341;

    public /* synthetic */ xn(String str, int i2) {
        this.f16341 = i2;
        this.f16340 = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean lambda$unregisterUserscriptMenuItemsForFrame$7;
        int i2 = this.f16341;
        String str = this.f16340;
        if (i2 == 0) {
            return CapturedUrl.m1718(str, (Map.Entry) obj);
        }
        lambda$unregisterUserscriptMenuItemsForFrame$7 = LightningView.lambda$unregisterUserscriptMenuItemsForFrame$7(str, (f23) obj);
        return lambda$unregisterUserscriptMenuItemsForFrame$7;
    }
}
