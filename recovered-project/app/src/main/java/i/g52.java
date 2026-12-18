package i;

import java.nio.charset.Charset;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g52 {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۖۨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f52 m5480(String str, ak1 ak1Var) {
        String str2;
        str.getClass();
        Charset charset = yp.f16917;
        if (ak1Var != null) {
            n42 n42Var = ak1.f2766;
            String[] strArr = ak1Var.f2768;
            int m8507 = qe3.m8507(0, strArr.length - 1, 2);
            if (m8507 >= 0) {
                int i2 = 0;
                while (!jj2.m6304(strArr[i2], "charset")) {
                    if (i2 != m8507) {
                        i2 += 2;
                    }
                }
                str2 = strArr[i2 + 1];
                if (str2 != null) {
                    try {
                        charset = Charset.forName(str2);
                    } catch (IllegalArgumentException unused) {
                    }
                    if (charset == null) {
                        charset = yp.f16917;
                        n42 n42Var2 = ak1.f2766;
                        try {
                            ak1Var = qe3.m8513(ak1Var + "; charset=utf-8");
                        } catch (IllegalArgumentException unused2) {
                            ak1Var = null;
                        }
                    }
                }
                charset = null;
                if (charset == null) {
                }
            }
            str2 = null;
            if (str2 != null) {
            }
            charset = null;
            if (charset == null) {
            }
        }
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        return m5481(ak1Var, bytes, 0, bytes.length);
    }

    /* renamed from: ۦۖ۫ */
    public static f52 m5481(ak1 ak1Var, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        te3.m9322(bArr.length, i2, i3);
        return new f52(ak1Var, bArr, i3, i2);
    }

    /* renamed from: ۦۖ۬ */
    public static /* synthetic */ f52 m5482(ak1 ak1Var, byte[] bArr, int i2, int i3) {
        if ((i3 & 1) != 0) {
            ak1Var = null;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return m5481(ak1Var, bArr, i2, bArr.length);
    }
}
