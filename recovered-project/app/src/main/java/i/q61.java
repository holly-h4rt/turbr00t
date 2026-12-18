package i;

import com.google.gson.stream.JsonWriter;
import java.io.Closeable;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q61 implements Closeable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12051 = 2;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Closeable f12052;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Closeable f12053;

    public /* synthetic */ q61() {
    }

    public q61(ec ecVar) {
        this.f12053 = ecVar;
        this.f12052 = ecVar.getChannel();
    }

    public q61(lx0 lx0Var) {
        ZipOutputStream zipOutputStream = new ZipOutputStream(lx0Var.m7025(null));
        this.f12052 = zipOutputStream;
        this.f12053 = new OutputStreamWriter(zipOutputStream);
    }

    public q61(OutputStream outputStream) {
        ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream);
        this.f12052 = zipOutputStream;
        this.f12053 = new OutputStreamWriter(zipOutputStream);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i2 = this.f12051;
        Closeable closeable = this.f12052;
        if (i2 == 0) {
            ((ZipOutputStream) closeable).close();
        } else if (i2 == 1) {
            ((FileChannel) closeable).close();
        } else {
            d43.m4387((RandomAccessFile) closeable);
            d43.m4387((q61) this.f12053);
        }
    }

    public int write(ByteBuffer byteBuffer) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean hasRemaining = byteBuffer.hasRemaining();
            FileChannel fileChannel = (FileChannel) this.f12052;
            if (!hasRemaining) {
                fileChannel.position();
                return i2;
            }
            int write = fileChannel.write(byteBuffer);
            if (write > 0) {
                i2 += write;
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 3) {
                    vk0.m9708("Write made no progress");
                    return 0;
                }
            }
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public q61 m8348() {
        return (q61) this.f12053;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public void m8349() {
        ((ZipOutputStream) this.f12052).closeEntry();
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public void m8350() {
        try {
            ((ec) this.f12053).m5107();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m8351(Object obj, String str) {
        m8352(d43.f4186, str, obj);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void m8352(y92 y92Var, String str, Object obj) {
        ZipEntry zipEntry = new ZipEntry(str);
        ZipOutputStream zipOutputStream = (ZipOutputStream) this.f12052;
        zipOutputStream.putNextEntry(zipEntry);
        Class<?> cls = obj.getClass();
        OutputStreamWriter outputStreamWriter = (OutputStreamWriter) this.f12053;
        y92Var.m10094(obj, cls, new JsonWriter(outputStreamWriter));
        outputStreamWriter.flush();
        zipOutputStream.closeEntry();
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public void m8353(int i2, byte[] bArr) {
        if (i2 > 0) {
            RandomAccessFile randomAccessFile = (RandomAccessFile) this.f12052;
            if (randomAccessFile != null) {
                randomAccessFile.write(bArr, 0, i2);
                return;
            }
            q61 q61Var = (q61) this.f12053;
            q61Var.getClass();
            q61Var.write(ByteBuffer.wrap(bArr, 0, i2));
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public long m8354() {
        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f12052;
        return randomAccessFile != null ? randomAccessFile.length() : ((FileChannel) ((q61) this.f12053).f12052).size();
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public void m8355(long j) {
        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f12052;
        if (randomAccessFile != null) {
            randomAccessFile.seek(j);
        } else {
            ((FileChannel) ((q61) this.f12053).f12052).position(j);
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public void m8356(ZipEntry zipEntry) {
        ((ZipOutputStream) this.f12052).putNextEntry(zipEntry);
    }
}
