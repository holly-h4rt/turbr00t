package i;

import java.io.FilterInputStream;
import java.io.InputStream;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class gz2 extends FilterInputStream {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final w52 f6398;

    public gz2(InputStream inputStream, w52 w52Var) {
        super(inputStream);
        this.f6398 = w52Var;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        w52 w52Var = this.f6398;
        try {
            super.close();
        } finally {
            w52Var.close();
        }
    }
}
