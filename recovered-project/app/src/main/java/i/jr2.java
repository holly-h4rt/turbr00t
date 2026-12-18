package i;

import android.os.SystemClock;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.PosixCalls;
import com.dropbox.core.http.HttpRequestor;
import com.frostwire.jlibtorrent.TorrentHandle;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jr2 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public long f7959;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f7960;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f7961;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f7962;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TorrentHandle f7963;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public DownloadInfo f7964;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final long f7965 = SystemClock.elapsedRealtime();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ kr2 f7966;

    public jr2(kr2 kr2Var, String str, TorrentHandle torrentHandle, DownloadInfo downloadInfo, long j) {
        this.f7966 = kr2Var;
        this.f7962 = str;
        this.f7963 = torrentHandle;
        this.f7964 = downloadInfo;
        this.f7959 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7966.f8545.m6134(this.f7962) == this) {
            TorrentHandle torrentHandle = this.f7963;
            if (torrentHandle != null && torrentHandle.isValid()) {
                if (!this.f7961 && SystemClock.elapsedRealtime() - this.f7965 >= HttpRequestor.DEFAULT_READ_TIMEOUT_MILLIS) {
                    this.f7961 = true;
                }
                this.f7966.m6616().postDelayed(this, 500L);
                return;
            }
            PosixCalls.m2665("");
            synchronized (this) {
                if (this.f7960) {
                    this.f7966.f8545.m6132(this, this.f7962);
                } else {
                    kr2.m6592(new ym0(this, 29));
                }
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final synchronized boolean m6349() {
        if (this.f7966.f8545.m6134(this.f7962) != this || this.f7960) {
            return false;
        }
        this.f7960 = true;
        return true;
    }
}
