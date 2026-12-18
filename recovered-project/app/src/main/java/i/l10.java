package i;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l10 extends hq {
    @Override // i.hq
    /* renamed from: ۦۖ۟ */
    public final Signature[] mo5881(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
