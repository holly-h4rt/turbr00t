package i;

import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import idm.internet.download.manager.DownloadService;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ma0 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public volatile boolean f9501;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f9503;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f9504;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f9507;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final Pattern f9499 = Pattern.compile("ds:\\d{1,19};a=\\d{1,9};q=\\d{1,9};fg=(true|false)");

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final Object f9498 = new Object();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long f9506 = System.currentTimeMillis();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Semaphore f9508 = new Semaphore(128);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final AtomicInteger f9502 = new AtomicInteger();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ka0 f9500 = new ka0(this, new LinkedBlockingQueue(), new ia0(0));

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ArrayList f9505 = new ArrayList();

    public ma0(DownloadService downloadService) {
        this.f9507 = downloadService.getApplicationContext();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static File m7201(File file, int i2) {
        return new File(file, f30.m5269(i2, "events-", ".txt"));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m7202(Context context, FileOutputStream fileOutputStream) {
        fileOutputStream.write("\nDownload service diagnostics (private bounded release log):\n".getBytes(StandardCharsets.UTF_8));
        boolean z = false;
        for (int i2 = 3; i2 >= 0; i2--) {
            try {
                FileInputStream fileInputStream = new FileInputStream(m7201(new File(context.getNoBackupFilesDir(), "download-service-diagnostics"), i2));
                try {
                    byte[] bArr = new byte[8192];
                    int i3 = 524288;
                    while (i3 > 0) {
                        int read = fileInputStream.read(bArr, 0, Math.min(8192, i3));
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                        i3 -= read;
                        z = true;
                    }
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                    break;
                }
            } catch (FileNotFoundException unused) {
            }
        }
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Iterator it = b1.m3582(context).iterator();
                while (it.hasNext()) {
                    fileOutputStream.write(("Service exit: " + ((String) it.next()) + "\n").getBytes(StandardCharsets.UTF_8));
                    z = true;
                }
            } catch (RuntimeException e) {
                fileOutputStream.write(("Exit history unavailable: " + e.getClass().getSimpleName() + "\n").getBytes(StandardCharsets.UTF_8));
            }
        }
        return z;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m7203(int i2, int i3, int i4, boolean z, boolean z2, boolean z3, long j, int i5, boolean z4, boolean z5, boolean z6) {
        ox0 ox0Var = d43.f4089;
        if (ox0Var == null || !ox0Var.f11181) {
            return;
        }
        m7205("heartbeat", "active=" + i2 + " queued=" + i3 + " commands=" + i4 + " foreground=" + z + " wake=" + z2 + " wifiLock=" + z3 + " bytes=" + j + " network=" + i5 + " batteryExempt=" + z4 + " powerSave=" + z5 + " deviceIdle=" + z6 + " javaUsed=" + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " javaMax=" + Runtime.getRuntime().maxMemory() + " nativeUsed=" + Debug.getNativeHeapAllocatedSize() + " pssKb=" + Debug.getPss() + " threads=" + Thread.activeCount());
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                b1.m3578(this.f9507, "ds:" + this.f9506 + ";a=" + i2 + ";q=" + i3 + ";fg=" + z);
            } catch (RuntimeException e) {
                m7205("state_summary_failed", "exception=".concat(e.getClass().getName()));
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7204(String str) {
        try {
            File file = new File(this.f9507.getNoBackupFilesDir(), "download-service-diagnostics");
            if (!file.isDirectory() && !file.mkdirs()) {
                throw new IOException("Diagnostic directory unavailable");
            }
            File m7201 = m7201(file, 0);
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            if (m7201.length() + bytes.length > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                File m72012 = m7201(file, 3);
                if (m72012.exists() && !m72012.delete()) {
                    throw new IOException("Diagnostic rotation failed");
                }
                for (int i2 = 2; i2 >= 0; i2--) {
                    File m72013 = m7201(file, i2);
                    if (m72013.exists() && !m72013.renameTo(m7201(file, i2 + 1))) {
                        throw new IOException("Diagnostic rotation failed");
                    }
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(m7201, true);
            try {
                fileOutputStream.write(bytes, 0, Math.min(bytes.length, 524288));
                fileOutputStream.close();
                this.f9503 = false;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | SecurityException e) {
            if (this.f9503) {
                return;
            }
            "Diagnostic write failed: ".concat(e.getClass().getSimpleName());
            this.f9503 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
    
        if (r3.f9500.remove(r5) != false) goto L19;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7205(String str, String str2) {
        ox0 ox0Var;
        ja0 ja0Var;
        if (this.f9501 || (ox0Var = d43.f4089) == null || !ox0Var.f11181) {
            return;
        }
        if (!this.f9508.tryAcquire()) {
            this.f9502.incrementAndGet();
            return;
        }
        try {
            try {
                ja0Var = new ja0(0, this, System.currentTimeMillis() + " elapsed=" + SystemClock.elapsedRealtime() + " session=" + this.f9506 + " pid=" + Process.myPid() + " event=" + str + " " + str2.replace('\n', ' ').replace('\r', ' ') + "\n");
            } catch (Throwable unused) {
                ja0Var = null;
            }
            try {
                this.f9500.execute(ja0Var);
            } catch (Throwable unused2) {
                if (ja0Var != null) {
                    try {
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                this.f9502.incrementAndGet();
                this.f9508.release();
                if (this.f9501 && this.f9500.getPoolSize() == 0) {
                    this.f9500.shutdownNow();
                }
            }
        } catch (RejectedExecutionException unused4) {
            this.f9508.release();
        }
    }
}
