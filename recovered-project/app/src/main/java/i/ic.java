package i;

import java.io.IOException;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ic extends OutputStream {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final OutputStream f7201;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Cipher f7202;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f7203;

    public ic(OutputStream outputStream, Cipher cipher) {
        this.f7201 = outputStream;
        this.f7202 = cipher;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x005d  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v0, types: [i.ic] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8, types: [byte[]] */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        GeneralSecurityException e;
        ?? r0 = this.f7201;
        if (this.f7203) {
            return;
        }
        this.f7203 = true;
        byte[] bArr = null;
        IOException e2 = null;
        byte[] bArr2 = null;
        try {
            try {
                this = this.f7202.doFinal();
                try {
                    r0.write(this);
                    r0.flush();
                    if (this != 0) {
                        Arrays.fill((byte[]) this, (byte) 0);
                    }
                    try {
                        r0.close();
                    } catch (IOException e3) {
                        e2 = e3;
                    }
                } catch (IOException e4) {
                    bArr2 = this;
                    e = e4;
                    if (bArr2 != null) {
                        Arrays.fill(bArr2, (byte) 0);
                    }
                    try {
                        r0.close();
                    } catch (IOException e5) {
                        e.addSuppressed(e5);
                    }
                    e2 = e;
                    if (e2 != null) {
                    }
                } catch (GeneralSecurityException e6) {
                    e = e6;
                    IOException iOException = new IOException("Unable to finalize authenticated encrypted output", e);
                    if (this != 0) {
                        Arrays.fill((byte[]) this, (byte) 0);
                    }
                    try {
                        r0.close();
                        this = this;
                    } catch (IOException e7) {
                        iOException.addSuppressed(e7);
                        this = e7;
                    }
                    e2 = iOException;
                    if (e2 != null) {
                    }
                }
            } catch (Throwable th) {
                bArr = this;
                th = th;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                try {
                    r0.close();
                } catch (IOException unused) {
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
        } catch (GeneralSecurityException e9) {
            e = e9;
            this = 0;
        } catch (Throwable th2) {
            th = th2;
            if (bArr != null) {
            }
            r0.close();
            throw th;
        }
        if (e2 != null) {
            throw e2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        if (this.f7203) {
            vk0.m9708("Encrypted output stream is closed");
        } else {
            this.f7201.flush();
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i2) {
        byte[] bArr = {(byte) i2};
        try {
            write(bArr, 0, 1);
        } finally {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) {
        if (this.f7203) {
            vk0.m9708("Encrypted output stream is closed");
            return;
        }
        if ((i2 | i3) < 0 || i3 > bArr.length - i2) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 != 0) {
            byte[] update = this.f7202.update(bArr, i2, i3);
            if (update != null) {
                try {
                    if (update.length > 0) {
                        this.f7201.write(update);
                    }
                } finally {
                    Arrays.fill(update, (byte) 0);
                }
            }
            if (update != null) {
            }
        }
    }
}
