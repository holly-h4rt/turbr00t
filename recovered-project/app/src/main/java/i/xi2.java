package i;

import java.io.Closeable;
import java.io.Flushable;
import java.io.Writer;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xi2 extends Writer {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final StringBuilder f16287;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final wi2 f16288 = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [i.wi2, java.lang.Object] */
    public xi2(StringBuilder sb) {
        this.f16287 = sb;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence) {
        this.f16287.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence, int i2, int i3) {
        this.f16287.append(charSequence, i2, i3);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        this.f16287.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) {
        this.f16287.append(charSequence, i2, i3);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        CharSequence charSequence = this.f16287;
        if (charSequence instanceof Closeable) {
            ((Closeable) charSequence).close();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        CharSequence charSequence = this.f16287;
        if (charSequence instanceof Flushable) {
            ((Flushable) charSequence).flush();
        }
    }

    @Override // java.io.Writer
    public final void write(int i2) {
        this.f16287.append((char) i2);
    }

    @Override // java.io.Writer
    public final void write(String str, int i2, int i3) {
        Objects.requireNonNull(str);
        this.f16287.append((CharSequence) str, i2, i3 + i2);
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i2, int i3) {
        wi2 wi2Var = this.f16288;
        wi2Var.f15793 = cArr;
        wi2Var.f15794 = null;
        this.f16287.append((CharSequence) wi2Var, i2, i3 + i2);
    }
}
