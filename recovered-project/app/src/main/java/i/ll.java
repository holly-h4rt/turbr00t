package i;

import android.os.Build;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class ll {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int f9025 = 0;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b1.m3591(30);
            b1.m3591(31);
            b1.m3591(33);
            b1.m3591(1000000);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final boolean m6772(String str) {
        String str2 = Build.VERSION.CODENAME;
        str2.getClass();
        if ("REL".equals(str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        upperCase.getClass();
        Integer num = upperCase.equals("BAKLAVA") ? r2 : null;
        String upperCase2 = str.toUpperCase(locale);
        upperCase2.getClass();
        r2 = upperCase2.equals("BAKLAVA") ? 0 : null;
        if (num != null) {
            if (r2 != null && num.intValue() < r2.intValue()) {
                return false;
            }
        } else {
            if (r2 != null) {
                return false;
            }
            String upperCase3 = str2.toUpperCase(locale);
            upperCase3.getClass();
            String upperCase4 = str.toUpperCase(locale);
            upperCase4.getClass();
            if (upperCase3.compareTo(upperCase4) < 0) {
                return false;
            }
        }
        return true;
    }
}
