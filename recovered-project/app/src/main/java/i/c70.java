package i;

import java.util.EnumSet;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c70 {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final Pattern f3583 = Pattern.compile("digest\\s", 2);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Set f3584;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f3585;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f3586;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f3587;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f3588;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f3589;

    public c70(String str, String str2, String str3, String str4, EnumSet enumSet, boolean z) {
        this.f3588 = str;
        this.f3587 = str2;
        this.f3589 = str3;
        this.f3586 = str4;
        this.f3584 = enumSet;
        this.f3585 = z;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static EnumSet m3931(String str) {
        b70 b70Var;
        if (str == null) {
            return EnumSet.of(b70.UNSPECIFIED_RFC2069_COMPATIBLE);
        }
        EnumSet noneOf = EnumSet.noneOf(b70.class);
        for (String str2 : str.split(",")) {
            if (str2.trim().equals("auth")) {
                b70Var = b70.AUTH;
            } else if (str2.trim().equals("auth-int")) {
                b70Var = b70.AUTH_INT;
            }
            noneOf.add(b70Var);
        }
        return noneOf;
    }

    public final String toString() {
        return "DigestChallenge{realm=" + this.f3588 + ", nonce=" + this.f3587 + ", opaque=" + this.f3589 + ", algorithm=" + this.f3586 + ", qop=" + this.f3584 + ", stale=" + this.f3585 + '}';
    }
}
