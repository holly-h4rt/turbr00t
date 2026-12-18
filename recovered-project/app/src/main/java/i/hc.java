package i;

import acr.browser.lightning.database.passwords.PasswordCredentialLimits;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hc extends InputStream {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f6568;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f6569;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f6570;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final InputStream f6571;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Cipher f6572;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public byte[] f6573;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final byte[] f6574 = new byte[8192];

    public hc(InputStream inputStream, Cipher cipher) {
        this.f6571 = inputStream;
        this.f6572 = cipher;
    }

    @Override // java.io.InputStream
    public final int available() {
        int i2;
        int length;
        if (this.f6570) {
            vk0.m9708("Encrypted input stream is closed");
            return 0;
        }
        byte[] bArr = this.f6573;
        if (bArr == null || (i2 = this.f6568) >= (length = bArr.length)) {
            return 0;
        }
        return length - i2;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        IOException e;
        int read;
        InputStream inputStream = this.f6571;
        byte[] bArr = this.f6574;
        if (this.f6570) {
            return;
        }
        byte[] bArr2 = new byte[8192];
        long j = 0;
        do {
            try {
            } catch (IOException e2) {
                IOException iOException = new IOException("GCM authentication failed, stream malformed, or maliciously truncated during close()", e2);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    iOException.addSuppressed(e3);
                }
                e = iOException;
            } finally {
                Arrays.fill(bArr2, (byte) 0);
                Arrays.fill(bArr, (byte) 0);
                m5794();
                this.f6570 = true;
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            if (this.f6569 || (read = read(bArr2)) == -1) {
                try {
                    inputStream.close();
                    e = null;
                } catch (IOException e4) {
                    e = e4;
                }
                if (e != null) {
                    throw e;
                }
                return;
            }
            j += read;
        } while (j <= PasswordCredentialLimits.MAX_TRANSFER_BYTES);
        throw new IOException("Exceeded maximum drain limit (20971520 bytes) while closing encrypted input stream");
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        try {
            return read(bArr, 0, 1) != -1 ? bArr[0] & 255 : -1;
        } finally {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        int i4;
        int length;
        if ((i2 | i3) < 0 || i3 > bArr.length - i2) {
            throw new IndexOutOfBoundsException();
        }
        if (this.f6570) {
            vk0.m9708("Encrypted input stream is closed");
            return 0;
        }
        if (i3 == 0) {
            return 0;
        }
        while (true) {
            byte[] bArr2 = this.f6573;
            if (bArr2 != null && (i4 = this.f6568) < (length = bArr2.length)) {
                int min = Math.min(i3, length - i4);
                System.arraycopy(this.f6573, this.f6568, bArr, i2, min);
                int i5 = this.f6568 + min;
                this.f6568 = i5;
                byte[] bArr3 = this.f6573;
                if (bArr3 != null && i5 < bArr3.length) {
                    return min;
                }
                m5794();
                return min;
            }
            m5794();
            if (this.f6569) {
                return -1;
            }
            InputStream inputStream = this.f6571;
            byte[] bArr4 = this.f6574;
            int read = inputStream.read(bArr4);
            if (read == 0) {
                int read2 = inputStream.read();
                if (read2 == -1) {
                    read = -1;
                } else {
                    bArr4[0] = (byte) read2;
                    read = 1;
                }
            }
            Cipher cipher = this.f6572;
            if (read == -1) {
                this.f6569 = true;
                try {
                    this.f6573 = cipher.doFinal();
                    this.f6568 = 0;
                } catch (GeneralSecurityException e) {
                    throw new IOException("GCM authentication failed or encrypted stream is malformed", e);
                }
            } else {
                try {
                    this.f6573 = cipher.update(bArr4, 0, read);
                    this.f6568 = 0;
                } finally {
                    Arrays.fill(bArr4, (byte) 0);
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5794() {
        byte[] bArr = this.f6573;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
        this.f6573 = null;
        this.f6568 = 0;
    }
}
