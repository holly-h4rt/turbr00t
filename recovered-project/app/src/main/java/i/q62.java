package i;

import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q62 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f12058;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f12059;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f12060;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final boolean[] f12056 = new boolean[127];

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final boolean[] f12054 = new boolean[127];

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final Pattern f12055 = Pattern.compile("[\"\\\\]");

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final Pattern f12057 = Pattern.compile("\\\\(.)");

    static {
        char c = 0;
        while (true) {
            boolean[] zArr = f12056;
            boolean z = true;
            if (c >= zArr.length) {
                break;
            }
            if (c < ' ' || c >= 127 || "()<>@,;:\\\"/[]?={} \t".indexOf(c) != -1) {
                z = false;
            }
            zArr[c] = z;
            c = (char) (c + 1);
        }
        char c2 = 0;
        while (true) {
            boolean[] zArr2 = f12054;
            if (c2 >= zArr2.length) {
                return;
            }
            zArr2[c2] = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-._~+/".indexOf(c2) != -1;
            c2 = (char) (c2 + 1);
        }
    }

    public q62(String str) {
        this.f12059 = str;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static String m8357(String str) {
        return "\"" + f12055.matcher(str).replaceAll("\\\\$0") + "\"";
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static String m8358(String str) {
        if (str.length() < 2) {
            return str;
        }
        return f12057.matcher(str.substring(1, str.length() - 1)).replaceAll("$1");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rfc2616AbnfParser{input='");
        String str = this.f12059;
        sb.append(str);
        sb.append("', pos=");
        sb.append(this.f12060);
        sb.append(", lastConsumed=");
        sb.append(m8360());
        sb.append(", remainingInput='");
        sb.append(str.substring(this.f12060));
        sb.append("'}");
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8359() {
        char charAt;
        int i2 = this.f12060;
        while (true) {
            String str = this.f12059;
            if (i2 >= str.length() || (charAt = str.charAt(i2)) >= 127 || !f12056[charAt]) {
                break;
            } else {
                i2++;
            }
        }
        int i3 = this.f12060;
        if (i3 == i2) {
            throw new p62("Expected token", this);
        }
        this.f12058 = i3;
        this.f12060 = i2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String m8360() {
        return this.f12059.substring(this.f12058, this.f12060);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8361() {
        int i2 = this.f12060;
        String str = this.f12059;
        if (i2 >= str.length()) {
            throw new p62("Expected token or quoted string", this);
        }
        if (str.charAt(this.f12060) == '\"') {
            m8366();
        } else {
            m8359();
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m8362() {
        return this.f12060 < this.f12059.length();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean m8363(String str) {
        String str2 = this.f12059;
        if (str2.length() < str.length() + this.f12060) {
            return false;
        }
        int i2 = this.f12060;
        return str2.substring(i2, str.length() + i2).equalsIgnoreCase(str);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8364() {
        this.f12058 = this.f12060;
        while (m8362()) {
            int i2 = this.f12060;
            String str = this.f12059;
            if (str.charAt(i2) != ' ' && str.charAt(this.f12060) != '\t' && str.charAt(this.f12060) != '\r' && str.charAt(this.f12060) != '\n') {
                return;
            } else {
                this.f12060++;
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8365(String str) {
        if (!m8363(str)) {
            throw new p62(f30.m5288("Expected literal '", str, "'"), this);
        }
        int i2 = this.f12060;
        this.f12058 = i2;
        this.f12060 = str.length() + i2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m8366() {
        int i2 = this.f12060;
        String str = this.f12059;
        if (i2 >= str.length() || str.charAt(i2) != '\"') {
            throw new p62("Expected quoted string", this);
        }
        int i3 = i2 + 1;
        boolean z = false;
        while (!z) {
            int indexOf = str.indexOf("\"", i3);
            if (indexOf == -1) {
                throw new p62("Expected quoted string", this);
            }
            int i4 = 0;
            while (str.charAt((indexOf - i4) - 1) == '\\') {
                i4++;
            }
            if (i4 % 2 == 0) {
                z = true;
            }
            i3 = indexOf + 1;
        }
        this.f12058 = this.f12060;
        this.f12060 = i3;
    }
}
