package i;

import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tl {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f14143;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f14144;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f14145;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f14146;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f14147;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final InputStream f14148;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final g01 f14149;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final byte[] f14150;

    public tl(g01 g01Var, InputStream inputStream) {
        this.f14146 = true;
        this.f14149 = g01Var;
        this.f14148 = inputStream;
        g01.m5463(g01Var.f5852);
        bl blVar = g01Var.f5847;
        int i2 = bl.f3314[0];
        i2 = i2 <= 0 ? 0 : i2;
        byte[] bArr = (byte[]) blVar.f3316.getAndSet(0, null);
        bArr = (bArr == null || bArr.length < i2) ? new byte[i2] : bArr;
        g01Var.f5852 = bArr;
        this.f14150 = bArr;
        this.f14145 = 0;
        this.f14143 = 0;
        this.f14144 = true;
    }

    public tl(g01 g01Var, byte[] bArr, int i2) {
        this.f14146 = true;
        this.f14149 = g01Var;
        this.f14148 = null;
        this.f14150 = bArr;
        this.f14145 = 0;
        this.f14143 = i2;
        this.f14144 = false;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m9344(String str) {
        throw new CharConversionException(f30.m5288("Unsupported UCS-4 endianness (", str, ") detected"));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m9345(int i2) {
        int read;
        int i3 = this.f14143 - this.f14145;
        while (i3 < i2) {
            InputStream inputStream = this.f14148;
            if (inputStream == null) {
                read = -1;
            } else {
                int i4 = this.f14143;
                byte[] bArr = this.f14150;
                read = inputStream.read(bArr, i4, bArr.length - i4);
            }
            if (read < 1) {
                return false;
            }
            this.f14143 += read;
            i3 += read;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x00ab, code lost:
    
        if ((r14 & 255) == 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x00f4, code lost:
    
        r21.f14146 = false;
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x00f2, code lost:
    
        if ((r5 & 255) == 0) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e1  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cu1 m9346(int i2, sl slVar, xp xpVar, int i3) {
        char c;
        char c2;
        int i4;
        char c3;
        char c4;
        InputStream ml1Var;
        int i5;
        String str;
        Reader inputStreamReader;
        boolean z;
        boolean z2;
        char c5;
        int i6 = this.f14145;
        boolean m5286 = f30.m5286(5, i3);
        g01 g01Var = this.f14149;
        byte[] bArr = this.f14150;
        if (m5286) {
            if (m9345(4)) {
                int i7 = this.f14145;
                c2 = 16;
                int i8 = i7 + 2;
                c = '\b';
                int i9 = i7 + 3;
                int i10 = (bArr[i9] & 255) | ((bArr[i8] & 255) << 8) | (bArr[i7] << 24) | ((bArr[i7 + 1] & 255) << 16);
                if (i10 != -16842752) {
                    if (i10 != -131072) {
                        if (i10 != 65279) {
                            if (i10 != 65534) {
                                int i11 = i10 >>> 16;
                                if (i11 == 65279) {
                                    this.f14145 = i8;
                                    this.f14147 = 2;
                                    this.f14146 = true;
                                    z2 = true;
                                } else if (i11 == 65534) {
                                    this.f14145 = i8;
                                    this.f14147 = 2;
                                    this.f14146 = false;
                                    z2 = false;
                                } else if ((i10 >>> 8) == 15711167) {
                                    this.f14145 = i9;
                                    this.f14147 = 1;
                                    this.f14146 = true;
                                    z2 = true;
                                    c5 = 1;
                                } else {
                                    if ((i10 >> 8) == 0) {
                                        this.f14146 = true;
                                        z2 = true;
                                    } else if ((16777215 & i10) == 0) {
                                        this.f14146 = false;
                                        z2 = false;
                                    } else if (((-16711681) & i10) != 0) {
                                        if ((i10 & (-65281)) != 0) {
                                            if ((i11 & 65280) != 0) {
                                            }
                                            this.f14146 = true;
                                            z2 = true;
                                            this.f14147 = 2;
                                        }
                                    }
                                    this.f14147 = 4;
                                }
                                c5 = 2;
                            }
                            m9344("2143");
                            throw null;
                        }
                        this.f14146 = true;
                        this.f14145 = i7 + 4;
                        this.f14147 = 4;
                        c5 = 4;
                        z2 = true;
                        if (c5 != 1) {
                            if (c5 == 2) {
                                i4 = z2 ? 2 : 3;
                            } else if (c5 == 4) {
                                i4 = z2 ? 4 : 5;
                            }
                            g01Var.f5856 = i4;
                        }
                        i4 = 1;
                        g01Var.f5856 = i4;
                    } else {
                        this.f14145 = i7 + 4;
                        this.f14147 = 4;
                        this.f14146 = false;
                        z2 = false;
                    }
                    c5 = 4;
                    if (c5 != 1) {
                    }
                    i4 = 1;
                    g01Var.f5856 = i4;
                }
                m9344("3412");
                throw null;
            }
            c = '\b';
            c2 = 16;
            if (m9345(2)) {
                int i12 = this.f14145;
                int i13 = (bArr[i12 + 1] & 255) | ((bArr[i12] & 255) << 8);
                if ((i13 & 65280) != 0) {
                }
                this.f14146 = true;
                z2 = true;
                this.f14147 = 2;
                c5 = 2;
                if (c5 != 1) {
                }
            }
            i4 = 1;
            g01Var.f5856 = i4;
            jw0.m6363("Internal error");
            return null;
        }
        c = '\b';
        c2 = 16;
        i4 = 1;
        int i14 = this.f14145 - i6;
        if (i4 == 1 && f30.m5286(2, i3)) {
            return new ow2(g01Var, i2, this.f14148, new sl(slVar, slVar.f13528, (rl) slVar.f13526.get(), f30.m5286(1, i3), f30.m5286(3, i3)), this.f14150, this.f14145, this.f14143, i14, this.f14144);
        }
        int i15 = g01Var.f5856;
        if (i15 != 1) {
            if (i15 == 2 || i15 == 3) {
                c3 = c2;
            } else {
                if (i15 != 4 && i15 != 5) {
                    throw null;
                }
                c3 = ' ';
            }
            c4 = c;
        } else {
            c3 = c;
            c4 = c3;
        }
        if (c3 != c4 && c3 != c2) {
            if (c3 == ' ') {
                int i16 = this.f14145;
                int i17 = this.f14143;
                int i18 = g01Var.f5856;
                if (i18 != 1) {
                    if (i18 != 2) {
                        if (i18 != 3) {
                            if (i18 != 4) {
                                if (i18 != 5) {
                                    throw null;
                                }
                            }
                        }
                    }
                    z = true;
                    inputStreamReader = new mw2(g01Var, this.f14148, this.f14150, i16, i17, z);
                }
                z = false;
                inputStreamReader = new mw2(g01Var, this.f14148, this.f14150, i16, i17, z);
            }
            jw0.m6363("Internal error");
            return null;
        }
        InputStream inputStream = this.f14148;
        if (inputStream == null) {
            inputStream = new ByteArrayInputStream(bArr, this.f14145, this.f14143);
        } else if (this.f14145 < this.f14143) {
            i5 = 1;
            ml1Var = new ml1(g01Var, inputStream, this.f14150, this.f14145, this.f14143);
            if (i15 != i5) {
                str = "UTF-8";
            } else if (i15 == 2) {
                str = "UTF-16BE";
            } else if (i15 == 3) {
                str = "UTF-16LE";
            } else if (i15 == 4) {
                str = "UTF-32BE";
            } else {
                if (i15 != 5) {
                    throw null;
                }
                str = "UTF-32LE";
            }
            inputStreamReader = new InputStreamReader(ml1Var, str);
        }
        i5 = 1;
        ml1Var = inputStream;
        if (i15 != i5) {
        }
        inputStreamReader = new InputStreamReader(ml1Var, str);
        return new u12(g01Var, i2, inputStreamReader, new xp(xpVar, i3, xpVar.f16360, (wp) xpVar.f16358.get()));
    }
}
