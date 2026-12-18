package i;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fb1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final fb1 f5482 = new fb1(new gb1(new LocaleList(new Locale[0])));

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final gb1 f5483;

    public fb1(gb1 gb1Var) {
        this.f5483 = gb1Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static fb1 m5332(String str) {
        if (str == null || str.isEmpty()) {
            return f5482;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = split[i2];
            int i3 = eb1.f4975;
            localeArr[i2] = Locale.forLanguageTag(str2);
        }
        return new fb1(new gb1(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fb1) {
            if (this.f5483.equals(((fb1) obj).f5483)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5483.f6089.hashCode();
    }

    public final String toString() {
        return this.f5483.f6089.toString();
    }
}
