package i;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bo0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f3338;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f3339;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f3340;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final bo0 f3337 = new bo0("", "", false);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final bo0 f3336 = new bo0("\n", "  ", true);

    public bo0(String str, String str2, boolean z) {
        Objects.requireNonNull(str, "newline == null");
        if (!str.matches("[\r\n]*")) {
            jk.m6316("Only combinations of \\n and \\r are allowed in newline.");
            throw null;
        }
        if (!str2.matches("[ \t]*")) {
            jk.m6316("Only combinations of spaces and tabs are allowed in indent.");
            throw null;
        }
        this.f3339 = str;
        this.f3338 = str2;
        this.f3340 = z;
    }
}
