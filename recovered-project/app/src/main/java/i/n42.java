package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n42 implements Serializable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Pattern f9992;

    public n42(String str) {
        Pattern compile = Pattern.compile(str);
        compile.getClass();
        this.f9992 = compile;
    }

    public n42(Pattern pattern) {
        this.f9992 = pattern;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        Pattern pattern = this.f9992;
        String pattern2 = pattern.pattern();
        pattern2.getClass();
        return new m42(pattern2, pattern.flags());
    }

    public final String toString() {
        String pattern = this.f9992.toString();
        pattern.getClass();
        return pattern;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m7460(String str) {
        str.getClass();
        return this.f9992.matcher(str).matches();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final t80 m7461(int i2, String str) {
        str.getClass();
        Matcher region = this.f9992.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i2, str.length());
        if (region.lookingAt()) {
            return new t80(region, str);
        }
        return null;
    }
}
