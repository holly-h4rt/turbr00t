package i;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class w21 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final byte[] f15530;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Charset f15531;

    static {
        Charset.forName("US-ASCII");
        f15531 = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f15530 = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new dr(bArr, 0, 0, false).mo4882(0);
        } catch (c31 e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m9767(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9768(Object obj, String str) {
        if (obj == null) {
            jk.m6313(str);
        }
    }
}
