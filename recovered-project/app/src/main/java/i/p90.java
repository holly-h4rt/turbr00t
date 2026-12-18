package i;

import idm.internet.download.manager.DownloadService;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p90 extends TimerTask {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ AtomicInteger f11578;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ v90 f11579;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f11580;

    public p90(DownloadService downloadService, AtomicInteger atomicInteger, v90 v90Var) {
        this.f11580 = downloadService;
        this.f11578 = atomicInteger;
        this.f11579 = v90Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        DownloadService downloadService = this.f11580;
        yy yyVar = downloadService.f17643;
        ConcurrentHashMap concurrentHashMap = downloadService.f17641;
        AtomicBoolean atomicBoolean = downloadService.f17647;
        try {
            if (this.f11578.decrementAndGet() < 0) {
                atomicBoolean.set(false);
                try {
                    downloadService.f17674.cancel();
                } catch (Exception unused) {
                }
                if (concurrentHashMap.size() != 0 || yyVar.m10272() != 0) {
                    return;
                }
            } else {
                if (!d43.m4660(downloadService.getApplicationContext())) {
                    return;
                }
                v90 v90Var = this.f11579;
                AtomicInteger atomicInteger = downloadService.f17658;
                atomicInteger.incrementAndGet();
                try {
                    atomicBoolean.set(false);
                    try {
                        downloadService.f17674.cancel();
                    } catch (Exception unused2) {
                    }
                    downloadService.m10655(v90Var, new w80(downloadService, 10));
                    atomicInteger.decrementAndGet();
                    if (concurrentHashMap.size() != 0 || yyVar.m10272() != 0) {
                        return;
                    }
                } catch (Throwable th) {
                    atomicInteger.decrementAndGet();
                    throw th;
                }
            }
            downloadService.m10693();
        } catch (Exception unused3) {
        }
    }
}
