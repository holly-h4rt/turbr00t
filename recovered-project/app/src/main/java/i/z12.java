package i;

import java.io.FileOutputStream;
import java.io.OutputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z12 extends OutputStream {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17088 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f17089;

    public z12(a22 a22Var) {
        this.f17089 = a22Var;
    }

    public z12(FileOutputStream fileOutputStream) {
        this.f17089 = fileOutputStream;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m10285() {
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f17088 == 0) {
            ((a22) this.f17089).close();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        int i2 = this.f17088;
        Object obj = this.f17089;
        if (i2 != 0) {
            ((FileOutputStream) obj).flush();
            return;
        }
        a22 a22Var = (a22) obj;
        if (a22Var.f2494) {
            return;
        }
        a22Var.flush();
    }

    public String toString() {
        if (this.f17088 != 0) {
            return super.toString();
        }
        return ((a22) this.f17089) + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i2) {
        int i3 = this.f17088;
        Object obj = this.f17089;
        if (i3 != 0) {
            ((FileOutputStream) obj).write(i2);
            return;
        }
        a22 a22Var = (a22) obj;
        if (a22Var.f2494) {
            vk0.m9708("closed");
        } else {
            a22Var.f2493.m10413((byte) i2);
            a22Var.m3318();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        if (this.f17088 != 1) {
            super.write(bArr);
        } else {
            bArr.getClass();
            ((FileOutputStream) this.f17089).write(bArr);
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) {
        int i4 = this.f17088;
        Object obj = this.f17089;
        bArr.getClass();
        if (i4 != 0) {
            ((FileOutputStream) obj).write(bArr, i2, i3);
            return;
        }
        a22 a22Var = (a22) obj;
        if (a22Var.f2494) {
            vk0.m9708("closed");
        } else {
            a22Var.f2493.write(bArr, i2, i3);
            a22Var.m3318();
        }
    }
}
