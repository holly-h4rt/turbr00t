package i;

import android.os.ParcelFileDescriptor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hx0 extends ParcelFileDescriptor.AutoCloseInputStream {
    @Override // android.os.ParcelFileDescriptor.AutoCloseInputStream, java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            getFD().sync();
        } catch (Throwable unused) {
        }
        super.close();
    }
}
