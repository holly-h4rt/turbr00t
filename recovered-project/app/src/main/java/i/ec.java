package i;

import android.os.ParcelFileDescriptor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ec extends ParcelFileDescriptor.AutoCloseOutputStream {
    @Override // android.os.ParcelFileDescriptor.AutoCloseOutputStream, java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            getFD().sync();
        } catch (Throwable unused) {
        }
        super.close();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5107() {
        super.close();
    }
}
