package i;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hg implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final char f6624;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final int f6625;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean f6626;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final transient int[] f6627;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final transient char[] f6628;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final String f6629;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final transient byte[] f6630;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final int f6631;

    public hg(hg hgVar, String str, boolean z, char c, int i2, int i3) {
        int[] iArr = new int[128];
        this.f6627 = iArr;
        char[] cArr = new char[64];
        this.f6628 = cArr;
        byte[] bArr = new byte[64];
        this.f6630 = bArr;
        this.f6629 = str;
        byte[] bArr2 = hgVar.f6630;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = hgVar.f6628;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = hgVar.f6627;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f6626 = z;
        this.f6624 = c;
        this.f6625 = i3;
        this.f6631 = i2;
    }

    public hg(String str, String str2, boolean z, char c, int i2) {
        int[] iArr = new int[128];
        this.f6627 = iArr;
        char[] cArr = new char[64];
        this.f6628 = cArr;
        this.f6630 = new byte[64];
        this.f6629 = str;
        this.f6626 = z;
        this.f6624 = c;
        this.f6625 = i2;
        int length = str2.length();
        if (length != 64) {
            jk.m6316(f30.m5269(length, "Base64Alphabet length must be exactly 64 (was ", ")"));
            throw null;
        }
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr, -1);
        for (int i3 = 0; i3 < length; i3++) {
            char c2 = this.f6628[i3];
            this.f6630[i3] = (byte) c2;
            this.f6627[c2] = i3;
        }
        if (z) {
            this.f6627[c] = -2;
        }
        this.f6631 = 1 << (z ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == hg.class) {
                hg hgVar = (hg) obj;
                if (hgVar.f6624 != this.f6624 || hgVar.f6625 != this.f6625 || hgVar.f6626 != this.f6626 || hgVar.f6631 != this.f6631 || !this.f6629.equals(hgVar.f6629)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6629.hashCode();
    }

    public Object readResolve() {
        hg hgVar = ig.f7249;
        String str = hgVar.f6629;
        String str2 = this.f6629;
        if (!str.equals(str2)) {
            hgVar = ig.f7248;
            if (!hgVar.f6629.equals(str2)) {
                hgVar = ig.f7250;
                if (!hgVar.f6629.equals(str2)) {
                    hgVar = ig.f7247;
                    if (!hgVar.f6629.equals(str2)) {
                        jk.m6316("No Base64Variant with name ".concat(str2 == null ? "<null>" : f30.m5288("'", str2, "'")));
                        return null;
                    }
                }
            }
        }
        hg hgVar2 = hgVar;
        boolean z = hgVar2.f6626;
        boolean z2 = this.f6626;
        if (z2 == z && this.f6624 == hgVar2.f6624 && this.f6631 == hgVar2.f6631 && this.f6625 == hgVar2.f6625 && z2 == z) {
            return hgVar2;
        }
        return new hg(hgVar2, this.f6629, z2, this.f6624, this.f6631, this.f6625);
    }

    public final String toString() {
        return this.f6629;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String m5821() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end. This Base64Variant might have been incorrectly configured", this.f6629, Character.valueOf(this.f6624));
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m5822() {
        return this.f6631 == 2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m5823(int i2) {
        if (i2 <= 127) {
            return this.f6627[i2];
        }
        return -1;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5824(String str, pl plVar) {
        String m5821;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char charAt = str.charAt(i2);
            if (charAt > ' ') {
                int m5826 = m5826(charAt);
                if (m5826 < 0) {
                    m5825(charAt, 0, null);
                    throw null;
                }
                if (i3 < length) {
                    int i4 = i2 + 2;
                    char charAt2 = str.charAt(i3);
                    int m58262 = m5826(charAt2);
                    if (m58262 < 0) {
                        m5825(charAt2, 1, null);
                        throw null;
                    }
                    int i5 = (m5826 << 6) | m58262;
                    if (i4 < length) {
                        int i6 = i2 + 3;
                        char charAt3 = str.charAt(i4);
                        int m58263 = m5826(charAt3);
                        String str2 = this.f6629;
                        int i7 = this.f6631;
                        if (m58263 >= 0) {
                            int i8 = (i5 << 6) | m58263;
                            if (i6 < length) {
                                i2 += 4;
                                char charAt4 = str.charAt(i6);
                                int m58264 = m5826(charAt4);
                                if (m58264 >= 0) {
                                    plVar.m8218((i8 << 6) | m58264);
                                } else {
                                    if (m58264 != -2) {
                                        m5825(charAt4, 3, null);
                                        throw null;
                                    }
                                    if (i7 != 1) {
                                        plVar.m8219(i8 >> 2);
                                    } else {
                                        m5821 = f30.m5288("Unexpected end of base64-encoded String: base64 variant '", str2, "' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured");
                                    }
                                }
                            } else if (!m5822()) {
                                plVar.m8219(i8 >> 2);
                                return;
                            }
                        } else {
                            if (m58263 != -2) {
                                m5825(charAt3, 2, null);
                                throw null;
                            }
                            if (i7 == 1) {
                                m5821 = f30.m5288("Unexpected end of base64-encoded String: base64 variant '", str2, "' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured");
                            } else if (i6 < length) {
                                i2 += 4;
                                char charAt5 = str.charAt(i6);
                                char c = this.f6624;
                                if (charAt5 != c) {
                                    m5825(charAt5, 3, "expected padding character '" + c + "'");
                                    throw null;
                                }
                                plVar.m8220(i5 >> 4);
                            }
                        }
                        jk.m6316(m5821);
                        return;
                    }
                    if (!m5822()) {
                        plVar.m8220(i5 >> 4);
                        return;
                    }
                }
                m5821 = m5821();
                jk.m6316(m5821);
                return;
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0076  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5825(char c, int i2, String str) {
        StringBuilder sb;
        String str2;
        String str3;
        if (c <= ' ') {
            sb = new StringBuilder("Illegal white space character (code 0x");
            sb.append(Integer.toHexString(c));
            sb.append(") as character #");
            sb.append(i2 + 1);
            str2 = " of 4-char base64 unit: can only used between units";
        } else {
            char c2 = this.f6624;
            if (c == c2) {
                str3 = "Unexpected padding character ('" + c2 + "') as character #" + (i2 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
                if (str != null) {
                    str3 = f30.m5296(str3, ": ", str);
                }
                throw new IllegalArgumentException(str3);
            }
            if (!Character.isDefined(c) || Character.isISOControl(c)) {
                sb = new StringBuilder("Illegal character (code 0x");
            } else {
                sb = new StringBuilder("Illegal character '");
                sb.append(c);
                sb.append("' (code 0x");
            }
            sb.append(Integer.toHexString(c));
            str2 = ") in base64 content";
        }
        sb.append(str2);
        str3 = sb.toString();
        if (str != null) {
        }
        throw new IllegalArgumentException(str3);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m5826(char c) {
        if (c <= 127) {
            return this.f6627[c];
        }
        return -1;
    }
}
