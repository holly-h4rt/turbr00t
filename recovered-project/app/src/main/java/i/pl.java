package i;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pl extends OutputStream {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final byte[] f11732 = new byte[0];

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final LinkedList f11733;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f11734;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f11735;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public byte[] f11736;

    public pl() {
        this.f11733 = new LinkedList();
        this.f11736 = new byte[500];
    }

    public pl(byte[] bArr, int i2) {
        this.f11733 = new LinkedList();
        this.f11736 = bArr;
        this.f11735 = i2;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
    }

    @Override // java.io.OutputStream
    public final void write(int i2) {
        m8220(i2);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) {
        while (true) {
            int min = Math.min(this.f11736.length - this.f11735, i3);
            if (min > 0) {
                System.arraycopy(bArr, i2, this.f11736, this.f11735, min);
                i2 += min;
                this.f11735 += min;
                i3 -= min;
            }
            if (i3 <= 0) {
                return;
            } else {
                m8221();
            }
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final byte[] m8217() {
        int i2 = this.f11734 + this.f11735;
        if (i2 == 0) {
            return f11732;
        }
        byte[] bArr = new byte[i2];
        LinkedList linkedList = this.f11733;
        Iterator it = linkedList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i3, length);
            i3 += length;
        }
        System.arraycopy(this.f11736, 0, bArr, i3, this.f11735);
        int i4 = i3 + this.f11735;
        if (i4 == i2) {
            if (!linkedList.isEmpty()) {
                this.f11734 = 0;
                this.f11735 = 0;
                if (!linkedList.isEmpty()) {
                    linkedList.clear();
                }
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i2 + ", copied " + i4 + " bytes");
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m8218(int i2) {
        int i3 = this.f11735;
        int i4 = i3 + 2;
        byte[] bArr = this.f11736;
        if (i4 >= bArr.length) {
            m8220(i2 >> 16);
            m8220(i2 >> 8);
            m8220(i2);
            return;
        }
        int i5 = i3 + 1;
        this.f11735 = i5;
        bArr[i3] = (byte) (i2 >> 16);
        this.f11735 = i4;
        bArr[i5] = (byte) (i2 >> 8);
        this.f11735 = i3 + 3;
        bArr[i4] = (byte) i2;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m8219(int i2) {
        int i3 = this.f11735;
        int i4 = i3 + 1;
        byte[] bArr = this.f11736;
        if (i4 >= bArr.length) {
            m8220(i2 >> 8);
            m8220(i2);
        } else {
            this.f11735 = i4;
            bArr[i3] = (byte) (i2 >> 8);
            this.f11735 = i3 + 2;
            bArr[i4] = (byte) i2;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8220(int i2) {
        if (this.f11735 >= this.f11736.length) {
            m8221();
        }
        byte[] bArr = this.f11736;
        int i3 = this.f11735;
        this.f11735 = i3 + 1;
        bArr[i3] = (byte) i2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8221() {
        int length = this.f11734 + this.f11736.length;
        if (length < 0) {
            jk.m6318("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
            return;
        }
        this.f11734 = length;
        int max = Math.max(length >> 1, 1000);
        if (max > 131072) {
            max = 131072;
        }
        this.f11733.add(this.f11736);
        this.f11736 = new byte[max];
        this.f11735 = 0;
    }
}
