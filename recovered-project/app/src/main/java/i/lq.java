package i;

import java.io.IOException;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lq {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Object f9089;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f9090;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f9091;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f9092;

    public lq(fr frVar) {
        this.f9092 = 0;
        byte[] bArr = w21.f15530;
        this.f9089 = frVar;
        frVar.f5718 = this;
    }

    public lq(byte[] bArr, int i2, int i3) {
        this.f9089 = bArr;
        int max = Math.max(0, i2);
        this.f9091 = max;
        int i4 = max << 3;
        this.f9092 = i4;
        this.f9090 = Math.max(i4, Math.min(bArr.length, i3) << 3);
    }

    public void O(int i2) {
        if (((fr) this.f9089).mo4889() != i2) {
            throw c31.m3903();
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public void m6785(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 1) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4897 = frVar.mo4897();
            if ((mo4897 & 7) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int mo4889 = frVar.mo4889() + mo4897;
            do {
                ((pz1) v21Var).add(Long.valueOf(frVar.mo4878()));
            } while (frVar.mo4889() < mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Long.valueOf(frVar.mo4878()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public void m6786(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 == 2) {
            int mo4897 = frVar.mo4897();
            if ((mo4897 & 3) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int mo4889 = frVar.mo4889() + mo4897;
            do {
                ((pz1) v21Var).add(Float.valueOf(frVar.mo4879()));
            } while (frVar.mo4889() < mo4889);
            return;
        }
        if (i2 != 5) {
            throw c31.m3905();
        }
        do {
            ((pz1) v21Var).add(Float.valueOf(frVar.mo4879()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public void m6787(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 0) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4889 = frVar.mo4889() + frVar.mo4897();
            do {
                ((pz1) v21Var).add(Integer.valueOf(frVar.mo4876()));
            } while (frVar.mo4889() < mo4889);
            O(mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Integer.valueOf(frVar.mo4876()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m6788(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 1) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4897 = frVar.mo4897();
            if ((mo4897 & 7) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int mo4889 = frVar.mo4889() + mo4897;
            do {
                ((pz1) v21Var).add(Double.valueOf(frVar.mo4888()));
            } while (frVar.mo4889() < mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Double.valueOf(frVar.mo4888()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public void m6789(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 0) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4889 = frVar.mo4889() + frVar.mo4897();
            do {
                ((pz1) v21Var).add(Integer.valueOf(frVar.mo4885()));
            } while (frVar.mo4889() < mo4889);
            O(mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Integer.valueOf(frVar.mo4885()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public yl m6790() {
        m6810(2);
        return ((fr) this.f9089).mo4887();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public void m6791(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        if ((this.f9091 & 7) != 2) {
            throw c31.m3905();
        }
        do {
            ((pz1) v21Var).add(m6790());
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public void m6792(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 == 2) {
            int mo4897 = frVar.mo4897();
            if ((mo4897 & 3) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int mo4889 = frVar.mo4889() + mo4897;
            do {
                ((pz1) v21Var).add(Integer.valueOf(frVar.mo4886()));
            } while (frVar.mo4889() < mo4889);
            return;
        }
        if (i2 != 5) {
            throw c31.m3905();
        }
        do {
            ((pz1) v21Var).add(Integer.valueOf(frVar.mo4886()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object m6793(kc3 kc3Var, Class cls, zh0 zh0Var) {
        long mo4877;
        int mo4876;
        fr frVar = (fr) this.f9089;
        switch (kc3Var.ordinal()) {
            case 0:
                m6810(1);
                return Double.valueOf(frVar.mo4888());
            case 1:
                m6810(5);
                return Float.valueOf(frVar.mo4879());
            case 2:
                m6810(0);
                mo4877 = frVar.mo4877();
                return Long.valueOf(mo4877);
            case 3:
                m6810(0);
                mo4877 = frVar.mo4895();
                return Long.valueOf(mo4877);
            case 4:
                m6810(0);
                mo4876 = frVar.mo4876();
                return Integer.valueOf(mo4876);
            case 5:
                m6810(1);
                mo4877 = frVar.mo4878();
                return Long.valueOf(mo4877);
            case 6:
                m6810(5);
                mo4876 = frVar.mo4886();
                return Integer.valueOf(mo4876);
            case 7:
                m6810(0);
                return Boolean.valueOf(frVar.mo4883());
            case 8:
                m6810(2);
                return frVar.mo4901();
            case 9:
            default:
                jk.m6316("unsupported field type.");
                return null;
            case 10:
                m6810(2);
                xb2 m8018 = oz1.f11418.m8018(cls);
                fr0 mo8627 = m8018.mo8627();
                m6799(mo8627, m8018, zh0Var);
                m8018.mo8630(mo8627);
                return mo8627;
            case 11:
                return m6790();
            case 12:
                m6810(0);
                mo4876 = frVar.mo4897();
                return Integer.valueOf(mo4876);
            case 13:
                m6810(0);
                mo4876 = frVar.mo4885();
                return Integer.valueOf(mo4876);
            case 14:
                m6810(5);
                mo4876 = frVar.mo4881();
                return Integer.valueOf(mo4876);
            case 15:
                m6810(1);
                mo4877 = frVar.mo4880();
                return Long.valueOf(mo4877);
            case 16:
                m6810(0);
                mo4876 = frVar.mo4873();
                return Integer.valueOf(mo4876);
            case 17:
                m6810(0);
                mo4877 = frVar.mo4874();
                return Long.valueOf(mo4877);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean m6794(int i2) {
        return i2 >= 0 && this.f9092 + i2 <= this.f9090;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m6795(Object obj, xb2 xb2Var, zh0 zh0Var) {
        int i2 = this.f9090;
        this.f9090 = ((this.f9091 >>> 3) << 3) | 4;
        try {
            xb2Var.mo8626(obj, this, zh0Var);
            if (this.f9091 == this.f9090) {
            } else {
                throw new IOException("Failed to parse the message.");
            }
        } finally {
            this.f9090 = i2;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int m6796() {
        int i2 = this.f9092;
        if (i2 != 0) {
            this.f9091 = i2;
            this.f9092 = 0;
        } else {
            i2 = ((fr) this.f9089).mo4902();
            this.f9091 = i2;
        }
        if (i2 == 0 || i2 == this.f9090) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int m6797(int i2) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = this.f9092;
            if (i5 >= this.f9090) {
                break;
            }
            i4 = (i4 << 1) | ((((byte[]) this.f9089)[i5 / 8] >> (7 - (i5 & 7))) & 1);
            i3++;
            this.f9092 = i5 + 1;
        }
        return i4;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void m6798(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 0) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4889 = frVar.mo4889() + frVar.mo4897();
            do {
                ((pz1) v21Var).add(Boolean.valueOf(frVar.mo4883()));
            } while (frVar.mo4889() < mo4889);
            O(mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Boolean.valueOf(frVar.mo4883()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m6799(Object obj, xb2 xb2Var, zh0 zh0Var) {
        fr frVar = (fr) this.f9089;
        int mo4897 = frVar.mo4897();
        if (frVar.f5719 >= 100) {
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int mo4882 = frVar.mo4882(mo4897);
        frVar.f5719++;
        xb2Var.mo8626(obj, this, zh0Var);
        frVar.mo4890(0);
        frVar.f5719--;
        frVar.mo4884(mo4882);
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0164, code lost:
    
        if (r1 >= r4.intValue()) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01a9, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0197, code lost:
    
        if ("first-letter".equals(r7) == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x01a7, code lost:
    
        if (r1 < r4.intValue()) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x01b7, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01b6 A[EDGE_INSN: B:177:0x01b6->B:175:0x01b6 BREAK  A[LOOP:0: B:8:0x002a->B:19:0x01b3], SYNTHETIC] */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m6800() {
        boolean z;
        int i2;
        char c;
        int i3;
        int i4;
        int i5;
        String str = (String) this.f9089;
        int i6 = this.f9092;
        int i7 = this.f9091;
        if (i6 >= i7) {
            return false;
        }
        char charAt = str.charAt(i6);
        int i8 = this.f9092;
        if (charAt == '*') {
            this.f9092 = i8 + 1;
        } else if (!oy.m8008(i8, i7, str)) {
            z = false;
            boolean z2 = false;
            while (true) {
                i2 = this.f9092;
                if (i2 >= i7) {
                    break;
                }
                char charAt2 = str.charAt(i2);
                if (charAt2 != '#') {
                    if (charAt2 != '.') {
                        if (charAt2 != '[') {
                            if (charAt2 != ':') {
                                break;
                            }
                            if (z2) {
                                return false;
                            }
                            int i9 = this.f9090;
                            int i10 = this.f9092 + 1;
                            this.f9092 = i10;
                            boolean z3 = i10 < i7 && str.charAt(i10) == ':';
                            if (z3) {
                                this.f9092++;
                            }
                            int i11 = this.f9092;
                            if (m6803() && ((i3 = this.f9092) >= i7 || str.charAt(i3) != '(')) {
                                String lowerCase = str.substring(i11, i3).toLowerCase(Locale.ROOT);
                                if (z3) {
                                    Integer num = (Integer) oy.f11398.get(lowerCase);
                                    if (num != null) {
                                    }
                                } else {
                                    Integer num2 = (Integer) oy.f11399.get(lowerCase);
                                    if (num2 == null || i9 < num2.intValue()) {
                                        if (!"before".equals(lowerCase)) {
                                            if (!"after".equals(lowerCase)) {
                                                if (!"first-line".equals(lowerCase)) {
                                                }
                                            }
                                        }
                                        Integer num3 = (Integer) oy.f11398.get(lowerCase);
                                        if (num3 != null) {
                                        }
                                    } else {
                                        c = 1;
                                    }
                                }
                                if (c != 0) {
                                    return false;
                                }
                                z2 = c == 2;
                            }
                            c = 0;
                            if (c != 0) {
                            }
                        } else {
                            if (z2) {
                                return false;
                            }
                            this.f9092++;
                            m6805();
                            if (!m6803()) {
                                return false;
                            }
                            m6805();
                            int i12 = this.f9092;
                            if (i12 >= i7) {
                                return false;
                            }
                            char charAt3 = str.charAt(i12);
                            int i13 = this.f9092;
                            if (charAt3 == ']') {
                                this.f9092 = i13 + 1;
                            } else {
                                char charAt4 = str.charAt(i13);
                                if (charAt4 == '=') {
                                    i5 = this.f9092 + 1;
                                } else {
                                    if ((charAt4 != '~' && charAt4 != '|' && charAt4 != '^' && charAt4 != '$' && charAt4 != '*') || (i4 = this.f9092 + 1) >= i7 || str.charAt(i4) != '=') {
                                        return false;
                                    }
                                    i5 = this.f9092 + 2;
                                }
                                this.f9092 = i5;
                                m6805();
                                int i14 = this.f9092;
                                if (i14 >= i7) {
                                    return false;
                                }
                                char charAt5 = str.charAt(i14);
                                if (charAt5 == '\'' || charAt5 == '\"') {
                                    int m7996 = oy.m7996(this.f9092, i7, str);
                                    if (m7996 == -1) {
                                        return false;
                                    }
                                    this.f9092 = m7996;
                                } else if (!m6803()) {
                                    return false;
                                }
                                m6805();
                                int i15 = this.f9092;
                                if (i15 < i7 && str.charAt(i15) != ']') {
                                    int i16 = this.f9092;
                                    if (!m6803() || this.f9092 - i16 != 1) {
                                        return false;
                                    }
                                    char charAt6 = str.charAt(i16);
                                    if (charAt6 != 'i' && charAt6 != 'I' && charAt6 != 's' && charAt6 != 'S') {
                                        return false;
                                    }
                                    m6805();
                                }
                                int i17 = this.f9092;
                                if (i17 >= i7 || str.charAt(i17) != ']') {
                                    return false;
                                }
                                this.f9092++;
                            }
                        }
                    } else {
                        if (z2) {
                            return false;
                        }
                        this.f9092++;
                        if (!m6803()) {
                            return false;
                        }
                    }
                } else {
                    if (z2) {
                        return false;
                    }
                    this.f9092++;
                    if (!m6803()) {
                        return false;
                    }
                }
                z = true;
            }
        } else if (!m6803()) {
            return false;
        }
        z = true;
        boolean z22 = false;
        while (true) {
            i2 = this.f9092;
            if (i2 >= i7) {
            }
            z = true;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int m6801() {
        int i2 = this.f9091;
        return (((this.f9092 - (i2 << 3)) + 7) / 8) + i2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m6802(yu yuVar) {
        Object[] objArr = (Object[]) this.f9089;
        int i2 = this.f9090;
        objArr[i2] = yuVar;
        int i3 = this.f9092 & (i2 + 1);
        this.f9090 = i3;
        int i4 = this.f9091;
        if (i3 == i4) {
            int length = objArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                jw0.m6363("Max array capacity exceeded");
                return;
            }
            Object[] objArr2 = new Object[i6];
            ja.m6208(objArr, objArr2, 0, i4, length);
            ja.m6208((Object[]) this.f9089, objArr2, i5, 0, this.f9091);
            this.f9089 = objArr2;
            this.f9091 = 0;
            this.f9090 = length;
            this.f9092 = i6 - 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
    
        return true;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m6803() {
        int i2;
        int i3 = this.f9091;
        String str = (String) this.f9089;
        if (!oy.m8008(this.f9092, i3, str)) {
            return false;
        }
        if (str.charAt(this.f9092) == '-') {
            int i4 = this.f9092 + 1;
            this.f9092 = i4;
            if (i4 < i3 && str.charAt(i4) == '-') {
                this.f9092++;
            }
        }
        while (true) {
            int i5 = this.f9092;
            if (i5 >= i3) {
                break;
            }
            char charAt = str.charAt(i5);
            if (!oy.m7985(charAt) && !oy.m7992(charAt) && charAt != '-' && charAt != '_' && charAt < 128) {
                if (charAt != '\\') {
                    break;
                }
                i2 = oy.m8003(this.f9092, str, false, i3);
                if (i2 == -1) {
                    return false;
                }
            } else {
                i2 = this.f9092 + 1;
            }
            this.f9092 = i2;
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean m6804() {
        int i2;
        fr frVar = (fr) this.f9089;
        if (frVar.mo4891() || (i2 = this.f9091) == this.f9090) {
            return false;
        }
        return frVar.mo4896(i2);
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean m6805() {
        int i2 = this.f9092;
        while (true) {
            int i3 = this.f9092;
            if (i3 >= this.f9091 || !oy.m7986(((String) this.f9089).charAt(i3))) {
                break;
            }
            this.f9092++;
        }
        return this.f9092 != i2;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public void m6806(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 0) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4889 = frVar.mo4889() + frVar.mo4897();
            do {
                ((pz1) v21Var).add(Integer.valueOf(frVar.mo4873()));
            } while (frVar.mo4889() < mo4889);
            O(mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Integer.valueOf(frVar.mo4873()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public void m6807(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 0) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4889 = frVar.mo4889() + frVar.mo4897();
            do {
                ((pz1) v21Var).add(Long.valueOf(frVar.mo4874()));
            } while (frVar.mo4889() < mo4889);
            O(mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Long.valueOf(frVar.mo4874()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public void m6808(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 1) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4897 = frVar.mo4897();
            if ((mo4897 & 7) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int mo4889 = frVar.mo4889() + mo4897;
            do {
                ((pz1) v21Var).add(Long.valueOf(frVar.mo4880()));
            } while (frVar.mo4889() < mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Long.valueOf(frVar.mo4880()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public void m6809(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 0) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4889 = frVar.mo4889() + frVar.mo4897();
            do {
                ((pz1) v21Var).add(Long.valueOf(frVar.mo4895()));
            } while (frVar.mo4889() < mo4889);
            O(mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Long.valueOf(frVar.mo4895()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public void m6810(int i2) {
        if ((this.f9091 & 7) != i2) {
            throw c31.m3905();
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public void m6811(v21 v21Var, boolean z) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        if ((this.f9091 & 7) != 2) {
            throw c31.m3905();
        }
        do {
            m6810(2);
            ((pz1) v21Var).add(z ? frVar.mo4901() : frVar.mo4875());
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public void m6812(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 0) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4889 = frVar.mo4889() + frVar.mo4897();
            do {
                ((pz1) v21Var).add(Integer.valueOf(frVar.mo4897()));
            } while (frVar.mo4889() < mo4889);
            O(mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Integer.valueOf(frVar.mo4897()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public void m6813(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 != 0) {
            if (i2 != 2) {
                throw c31.m3905();
            }
            int mo4889 = frVar.mo4889() + frVar.mo4897();
            do {
                ((pz1) v21Var).add(Long.valueOf(frVar.mo4877()));
            } while (frVar.mo4889() < mo4889);
            O(mo4889);
            return;
        }
        do {
            ((pz1) v21Var).add(Long.valueOf(frVar.mo4877()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public void m6814(v21 v21Var) {
        int mo4902;
        fr frVar = (fr) this.f9089;
        int i2 = this.f9091 & 7;
        if (i2 == 2) {
            int mo4897 = frVar.mo4897();
            if ((mo4897 & 3) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int mo4889 = frVar.mo4889() + mo4897;
            do {
                ((pz1) v21Var).add(Integer.valueOf(frVar.mo4881()));
            } while (frVar.mo4889() < mo4889);
            return;
        }
        if (i2 != 5) {
            throw c31.m3905();
        }
        do {
            ((pz1) v21Var).add(Integer.valueOf(frVar.mo4881()));
            if (frVar.mo4891()) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == this.f9091);
        this.f9092 = mo4902;
    }
}
