package i;

import java.io.RandomAccessFile;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h12 extends RandomAccessFile {
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m5712(byte[] bArr) {
        int read;
        int read2 = read(bArr);
        if (read2 != -1) {
            int length = bArr.length;
            while (true) {
                int i2 = length - read2;
                if (i2 <= 0 || (read = read(bArr, read2, i2)) == -1) {
                    break;
                }
                read2 += read;
            }
        }
        return read2;
    }
}
