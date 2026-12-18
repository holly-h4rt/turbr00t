package i;

import java.io.Writer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pb1 extends Writer {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final StringBuilder f11624 = new StringBuilder(128);

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m8163();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m8163();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            char c = cArr[i2 + i4];
            if (c == '\n') {
                m8163();
            } else {
                this.f11624.append(c);
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8163() {
        StringBuilder sb = this.f11624;
        if (sb.length() > 0) {
            sb.delete(0, sb.length());
        }
    }
}
