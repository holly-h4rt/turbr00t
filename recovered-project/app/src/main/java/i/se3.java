package i;

import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class se3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Logger f13463 = Logger.getLogger("i.lt2");

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final boolean m9155(AssertionError assertionError) {
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? cj2.m3985("getsockname failed", message) : false;
    }
}
