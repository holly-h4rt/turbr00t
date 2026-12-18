package i;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.jsoup.helper.Validate;
import org.jsoup.internal.SoftPool;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ef2 extends FilterInputStream {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final SoftPool f5012 = new SoftPool(new up(5));

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f5013;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f5014;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f5015;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public byte[] f5016;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f5017;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f5018;

    public ef2(InputStream inputStream) {
        super(inputStream);
        this.f5015 = Integer.MAX_VALUE;
        this.f5013 = -1;
        this.f5014 = false;
        if (inputStream == null) {
            this.f5014 = true;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        int i2 = this.f5016 != null ? this.f5017 - this.f5018 : 0;
        if (i2 > 0) {
            return i2;
        }
        if (this.f5014) {
            return 0;
        }
        return ((FilterInputStream) this).in.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (((FilterInputStream) this).in != null) {
            super.close();
        }
        byte[] bArr = this.f5016;
        if (bArr != null) {
            f5012.release(bArr);
            this.f5016 = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (this.f5018 >= this.f5017) {
            m5124();
            if (this.f5018 >= this.f5017) {
                return -1;
            }
        }
        Validate.notNull(this.f5016);
        byte[] bArr = this.f5016;
        int i2 = this.f5018;
        this.f5018 = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        Validate.notNull(bArr);
        if (i2 < 0 || i3 < 0 || i3 > bArr.length - i2) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.f5017 - this.f5018;
        if (i4 <= 0) {
            m5124();
            i4 = this.f5017 - this.f5018;
        }
        int min = Math.min(i4, i3);
        if (min <= 0) {
            return -1;
        }
        Validate.notNull(this.f5016);
        System.arraycopy(this.f5016, this.f5018, bArr, i2, min);
        this.f5018 += min;
        return min;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m5123() {
        if (((FilterInputStream) this).in != null) {
            this.f5014 = false;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5124() {
        int min;
        int i2;
        if (this.f5014) {
            return;
        }
        byte[] bArr = this.f5016;
        if (bArr == null) {
            bArr = (byte[]) f5012.borrow();
            this.f5016 = bArr;
        }
        if (bArr != null && (i2 = this.f5018) != 0) {
            int i3 = this.f5013;
            if (i3 >= 0) {
                i2 = i3;
            }
            if (i2 > 0) {
                int i4 = this.f5017 - i2;
                if (i4 > 0) {
                    System.arraycopy(bArr, i2, bArr, 0, i4);
                }
                this.f5017 = i4;
                this.f5018 -= i2;
                int i5 = this.f5013;
                if (i5 >= 0) {
                    this.f5013 = i5 - i2;
                }
            }
        }
        int i6 = this.f5018;
        this.f5017 = i6;
        int min2 = Math.min(this.f5016.length - i6, this.f5015);
        if (min2 > 0) {
            int read = ((FilterInputStream) this).in.read(this.f5016, this.f5018, min2);
            if (read > 0) {
                this.f5017 = this.f5018 + read;
                this.f5015 -= read;
                while (this.f5016.length - this.f5017 > 0 && this.f5015 > 0) {
                    try {
                        if (((FilterInputStream) this).in.available() < 1 || (min = Math.min(this.f5016.length - this.f5017, this.f5015)) <= 0 || (read = ((FilterInputStream) this).in.read(this.f5016, this.f5017, min)) <= 0) {
                            break;
                        }
                        this.f5017 += read;
                        this.f5015 -= read;
                    } catch (IOException unused) {
                    }
                }
            }
            if (read == -1) {
                this.f5014 = true;
            }
        }
    }
}
