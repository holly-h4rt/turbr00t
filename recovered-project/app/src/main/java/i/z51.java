package i;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z51 implements Serializable {
    private static final long serialVersionUID = 2;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ww f17154;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public transient String f17155;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final long f17156;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long f17157;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f17158;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f17159;

    public z51(ww wwVar, long j, long j2, int i2, int i3) {
        this.f17154 = wwVar == null ? ww.f15919 : wwVar;
        this.f17156 = j;
        this.f17157 = j2;
        this.f17159 = i2;
        this.f17158 = i3;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && (obj instanceof z51)) {
                z51 z51Var = (z51) obj;
                if (!this.f17154.equals(z51Var.f17154) || this.f17159 != z51Var.f17159 || this.f17158 != z51Var.f17158 || this.f17157 != z51Var.f17157 || this.f17156 != z51Var.f17156) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f17159 ^ 2) + this.f17158) ^ ((int) this.f17157)) + ((int) this.f17156);
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r3 >= 0) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        ww wwVar = this.f17154;
        boolean z = wwVar.f15921;
        String str2 = this.f17155;
        if (str2 == null) {
            StringBuilder sb = new StringBuilder(m31.DEFAULT_DRAG_ANIMATION_DURATION);
            Object obj = wwVar.f15920;
            if (obj == null) {
                sb.append("UNKNOWN");
            } else {
                Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
                String name = cls.getName();
                if (name.startsWith("java.")) {
                    name = cls.getSimpleName();
                } else if (obj instanceof byte[]) {
                    name = "byte[]";
                } else if (obj instanceof char[]) {
                    name = "char[]";
                }
                sb.append('(');
                sb.append(name);
                sb.append(')');
                if (z) {
                    int[] iArr = {-1, -1};
                    String str3 = " chars";
                    if (obj instanceof CharSequence) {
                        CharSequence charSequence = (CharSequence) obj;
                        ww.m9842(charSequence.length(), iArr);
                        int i2 = iArr[0];
                        str = charSequence.subSequence(i2, Math.min(iArr[1], 500) + i2).toString();
                    } else if (obj instanceof char[]) {
                        char[] cArr = (char[]) obj;
                        ww.m9842(cArr.length, iArr);
                        str = new String(cArr, iArr[0], Math.min(iArr[1], 500));
                    } else if (obj instanceof byte[]) {
                        byte[] bArr = (byte[]) obj;
                        ww.m9842(bArr.length, iArr);
                        str3 = " bytes";
                        str = new String(bArr, iArr[0], Math.min(iArr[1], 500), StandardCharsets.UTF_8);
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        sb.append('\"');
                        int length = str.length();
                        for (int i3 = 0; i3 < length; i3++) {
                            char charAt = str.charAt(i3);
                            if (Character.isISOControl(charAt) && charAt != '\r' && charAt != '\n') {
                                sb.append("\\u");
                                char[] cArr2 = tp.f14220;
                                sb.append(cArr2[(charAt >> '\f') & 15]);
                                sb.append(cArr2[(charAt >> '\b') & 15]);
                                sb.append(cArr2[(charAt >> 4) & 15]);
                                charAt = cArr2[charAt & 15];
                            }
                            sb.append(charAt);
                        }
                        sb.append('\"');
                        if (iArr[1] > 500) {
                            sb.append("[truncated ");
                            sb.append(iArr[1] - 500);
                            sb.append(str3);
                            sb.append(']');
                        }
                    }
                } else if (obj instanceof byte[]) {
                    int length2 = ((byte[]) obj).length;
                    sb.append('[');
                    sb.append(length2);
                    sb.append(" bytes]");
                }
            }
            str2 = sb.toString();
            this.f17155 = str2;
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + 40);
        vs1.m9756(sb2, "[Source: ", str2, "; ");
        int i4 = this.f17158;
        int i5 = this.f17159;
        if (z) {
            sb2.append("line: ");
            if (i5 >= 0) {
                sb2.append(i5);
            } else {
                sb2.append("UNKNOWN");
            }
            sb2.append(", column: ");
        } else if (i5 > 0) {
            sb2.append("line: ");
            sb2.append(i5);
            if (i4 > 0) {
                sb2.append(", column: ");
                sb2.append(i4);
            }
        } else {
            sb2.append("byte offset: #");
            long j = this.f17156;
            if (j >= 0) {
                sb2.append(j);
            }
            sb2.append("UNKNOWN");
        }
        sb2.append(']');
        return sb2.toString();
    }
}
