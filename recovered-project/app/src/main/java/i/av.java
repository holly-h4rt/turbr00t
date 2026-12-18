package i;

import org.conscrypt.Conscrypt;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class av {
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m3548() {
        Conscrypt.Version version = Conscrypt.version();
        if (version != null) {
            if (version.major() != 2) {
                if (version.major() > 2) {
                    return true;
                }
            } else if (version.minor() != 1) {
                if (version.minor() > 1) {
                    return true;
                }
            } else if (version.patch() >= 0) {
                return true;
            }
        }
        return false;
    }
}
