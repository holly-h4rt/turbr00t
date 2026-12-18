package i;

import java.util.WeakHashMap;
import java.util.function.Supplier;
import org.jsoup.nodes.Entities;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class og0 extends ThreadLocal {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Supplier f10705;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f10706;

    public /* synthetic */ og0(Supplier supplier, int i2) {
        this.f10706 = i2;
        this.f10705 = supplier;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        int i2 = this.f10706;
        up upVar = (up) this.f10705;
        if (i2 == 0) {
            upVar.getClass();
            ThreadLocal threadLocal = Entities.f18523;
            return new char[2];
        }
        if (i2 == 1) {
            return upVar.get();
        }
        upVar.getClass();
        return new WeakHashMap();
    }
}
