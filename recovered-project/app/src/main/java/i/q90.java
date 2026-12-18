package i;

import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import java.util.Iterator;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q90 extends TimerTask {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f12127;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AtomicBoolean f12128 = new AtomicBoolean(false);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f12129;

    public q90(DownloadService downloadService) {
        this.f12129 = downloadService;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            DownloadService.m10536(this.f12129);
            this.f12129.m10692(true, false);
            this.f12129.m10605(false);
            if ((this.f12129.f17671 != null || this.f12129.f17672 != null || this.f12129.f17670 != null) && System.currentTimeMillis() - this.f12129.f17659.get() >= 1000 && (this.f12129.f17641.size() > 0 || this.f12129.f17666.get())) {
                int m10607 = this.f12129.m10607();
                if (m10607 == 0) {
                    try {
                        if (this.f12129.f17671 != null) {
                            this.f12129.f17671.process(false);
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (m10607 == 1) {
                    try {
                        if (this.f12129.f17672 != null) {
                            this.f12129.f17672.process(false);
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (m10607 == 0 || m10607 == 1) {
                    try {
                        if (this.f12129.f17670 != null) {
                            this.f12129.f17670.process(false);
                        }
                    } catch (Throwable unused3) {
                    }
                }
                try {
                    if (this.f12129.m10634(m10607)) {
                        t80.m9252().m9266();
                        kr2 kr2Var = this.f12129.f17650;
                        if (kr2Var != null) {
                            kr2Var.m6610(162);
                        }
                        DownloadService downloadService = this.f12129;
                        DownloadService.m10537(162, downloadService, downloadService.getString(R.string.data_usage_exceeded_current_session_disable_limit_reset_session_or_increase_limit));
                    }
                } catch (Throwable unused4) {
                }
                this.f12129.f17659.set(System.currentTimeMillis());
            }
            if (this.f12129.f17641.size() > 0) {
                if (this.f12129.f17655.get() == 0) {
                    this.f12129.f17655.set(System.currentTimeMillis());
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis() - this.f12129.f17655.get();
                if (currentTimeMillis >= 500) {
                    Iterator it = this.f12129.f17641.values().iterator();
                    while (it.hasNext()) {
                        DownloadInfo mo5748 = ((ym) it.next()).mo5748();
                        if (!mo5748.isSystemDownload()) {
                            this.f12129.m10685(mo5748, currentTimeMillis);
                        }
                    }
                    this.f12129.f17655.set(System.currentTimeMillis());
                    boolean z = this.f12127;
                    this.f12127 = !z;
                    if (z || this.f12129.f17644.isEmpty() || !this.f12128.compareAndSet(false, true)) {
                        return;
                    }
                    try {
                        p7.m8078().m8121(new n1(this, 16));
                    } catch (Exception unused5) {
                        this.f12128.set(false);
                    }
                }
            }
        } catch (Throwable unused6) {
        }
    }
}
