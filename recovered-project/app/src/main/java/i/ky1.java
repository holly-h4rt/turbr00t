package i;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ky1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final HashMap f8706 = new HashMap();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public FileChannel f8707;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final File f8708;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean f8709;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Lock f8710;

    public ky1(String str, File file, boolean z) {
        Lock lock;
        this.f8709 = z;
        this.f8708 = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap hashMap = f8706;
        synchronized (hashMap) {
            Object obj = hashMap.get(str);
            if (obj == null) {
                obj = new ReentrantLock();
                hashMap.put(str, obj);
            }
            lock = (Lock) obj;
        }
        this.f8710 = lock;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6640() {
        try {
            FileChannel fileChannel = this.f8707;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f8710.unlock();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6641(boolean z) {
        this.f8710.lock();
        if (z) {
            File file = this.f8708;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f8707 = channel;
            } catch (IOException unused) {
                this.f8707 = null;
            }
        }
    }
}
