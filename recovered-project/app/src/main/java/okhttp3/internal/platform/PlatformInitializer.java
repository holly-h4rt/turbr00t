package okhttp3.internal.platform;

import android.content.Context;
import i.b21;
import i.lv1;
import i.xf0;
import i.yw;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/platform/PlatformInitializer;", "Li/b21;", "Li/lv1;", "<init>", "()V", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PlatformInitializer implements b21 {
    @Override // i.b21
    public final List dependencies() {
        return xf0.f16260;
    }

    @Override // i.b21
    /* renamed from: ۦۖ۫ */
    public final Object mo2277(Context context) {
        context.getClass();
        Logger logger = lv1.f9168;
        Object obj = lv1.f9169;
        yw ywVar = obj != null ? (yw) obj : null;
        if (ywVar != null) {
            ywVar.setApplicationContext(context);
        }
        return lv1.f9169;
    }
}
