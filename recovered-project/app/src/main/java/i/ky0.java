package i;

import android.content.Intent;
import android.os.Process;
import idm.internet.download.manager.LogcatCaptureService;
import java.lang.Thread;
import java.util.concurrent.TimeoutException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ky0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f8704;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Thread.UncaughtExceptionHandler f8705;

    public ky0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, boolean z) {
        this.f8705 = uncaughtExceptionHandler;
        this.f8704 = z;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if ((d43.m4273(thread.getName(), "FinalizerWatchdogDaemon") && (th instanceof TimeoutException)) || (d43.m4273(thread.getName(), "SessionManager-alertsLoop") && (th instanceof NullPointerException))) {
            th.printStackTrace();
            return;
        }
        th.printStackTrace();
        if (d43.f4089 == null || d43.f4089.f11078.get() || d43.m4567(d43.f4112).f11183) {
            rz0.m9082(d43.f4112, new Intent(d43.f4112, (Class<?>) LogcatCaptureService.class).setAction("android.1dm.action.CAPTURE_LOGCAT"));
        }
        if (this.f8704) {
            Process.killProcess(Process.myPid());
        } else {
            this.f8705.uncaughtException(thread, th);
        }
    }
}
