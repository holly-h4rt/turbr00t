package i;

import android.content.pm.PackageInfo;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fa3 extends l7 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ int f5462;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fa3(String str, String str2, int i2) {
        super(str, str2, 2);
        this.f5462 = i2;
    }

    @Override // i.m7
    /* renamed from: ۦۖۨ */
    public final boolean mo5105() {
        PackageInfo m4806;
        int i2 = this.f5462;
        if (i2 != 0) {
            if (i2 != 1) {
                if (bd3.m3759("MULTI_PROFILE")) {
                    return super.mo5105();
                }
            } else if (super.mo5105() && bd3.m3759("MULTI_PROCESS")) {
                WeakHashMap weakHashMap = da3.f4309;
                if (ga3.f6052.mo5105()) {
                    return ia3.f7127.getStatics().isMultiProcessEnabled();
                }
                throw ga3.m5497();
            }
        } else if (super.mo5105() && (m4806 = da3.m4806()) != null && i7.m6046(m4806) >= 636700000) {
            return true;
        }
        return false;
    }
}
