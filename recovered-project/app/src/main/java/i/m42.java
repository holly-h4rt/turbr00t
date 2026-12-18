package i;

import java.io.Serializable;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m42 implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f9354;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f9355;

    public m42(String str, int i2) {
        this.f9354 = str;
        this.f9355 = i2;
    }

    private final Object readResolve() {
        Pattern compile = Pattern.compile(this.f9354, this.f9355);
        compile.getClass();
        return new n42(compile);
    }
}
