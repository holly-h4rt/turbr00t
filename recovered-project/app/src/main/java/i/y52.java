package i;

import java.io.Closeable;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class y52 implements Closeable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final x52 f16565;

    /* JADX WARN: Type inference failed for: r1v0, types: [i.zk, java.lang.Object] */
    static {
        xl xlVar = xl.f16322;
        xlVar.getClass();
        ?? obj = new Object();
        obj.m10410(xlVar);
        f16565 = new x52(obj, xlVar.f16323.length);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        te3.m9321(mo5454());
    }

    /* renamed from: ۦۖۛ */
    public abstract kl mo5454();

    /* renamed from: ۦۖ۠ */
    public abstract ak1 mo5455();

    /* renamed from: ۦۖۢ */
    public abstract long mo5456();

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public final byte[] m10047() {
        byte[] bArr;
        long mo5456 = mo5456();
        Throwable th = null;
        if (mo5456 > 2147483647L) {
            vk0.m9708(f30.m5270(mo5456, "Cannot buffer entire body for content length: "));
            return null;
        }
        kl mo5454 = mo5454();
        try {
            bArr = mo5454.mo3611();
            try {
                mo5454.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (mo5454 != null) {
                try {
                    mo5454.close();
                } catch (Throwable th4) {
                    uv2.m9561(th3, th4);
                }
            }
            th = th3;
            bArr = null;
        }
        if (th != null) {
            throw th;
        }
        int length = bArr.length;
        if (mo5456 == -1 || mo5456 == length) {
            return bArr;
        }
        throw new IOException("Content-Length (" + mo5456 + ") and stream length (" + length + ") disagree");
    }
}
