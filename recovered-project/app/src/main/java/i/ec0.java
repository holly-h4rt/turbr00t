package i;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ec0 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f4979;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f4980;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4981;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f4982;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f4983;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f4984;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ec0(Object obj, Activity activity, DownloadInfo downloadInfo, Object obj2, Object obj3, Object obj4, int i2) {
        super(activity, false, -1);
        this.f4981 = i2;
        this.f4980 = obj;
        this.f4982 = downloadInfo;
        this.f4984 = obj2;
        this.f4983 = obj3;
        this.f4979 = obj4;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        AtomicBoolean atomicBoolean;
        Context context;
        Torrent torrent;
        Torrent torrent2;
        int i2 = this.f4981;
        Object obj = this.f4983;
        DownloadInfo downloadInfo = this.f4982;
        Object obj2 = this.f4980;
        Object obj3 = this.f4984;
        if (i2 == 0) {
            atomicBoolean = (AtomicBoolean) obj3;
            context = (Downloader) obj2;
            if (!d43.m4749(downloadInfo.getUri()) && !downloadInfo.isTorrent() && d43.f4106.get()) {
                lx0 lx0Var = new lx0(downloadInfo.getUri());
                if (!lx0Var.m7014() || !lx0Var.m7024()) {
                    Uri parse = Uri.parse(downloadInfo.getUri());
                    if (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                        ((AtomicBoolean) obj).set(true);
                        torrent = new Torrent();
                        downloadInfo.setTorrent(torrent);
                        d43.m4224(downloadInfo);
                        torrent.setSequential(d43.m4567(context.getApplicationContext()).f11080);
                        downloadInfo.setDir(d43.m4505(context.getApplicationContext(), d43.m4567(context.getApplicationContext()).m7897(), 8, false));
                    }
                } else if (lx0Var.f9191.getName().toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                    torrent2 = new Torrent();
                    torrent2.setSequential(d43.m4567(context.getApplicationContext()).f11080);
                    downloadInfo.setDir(d43.m4505(context.getApplicationContext(), d43.m4567(context.getApplicationContext()).m7897(), 8, false));
                    downloadInfo.setTorrent(torrent2);
                }
            }
            return null;
        }
        if (i2 == 1) {
            t80.m9252().m9257().m7447(((fe1) obj2).f5540.f17336, downloadInfo, (List) obj3);
            return null;
        }
        atomicBoolean = (AtomicBoolean) obj3;
        context = (MainActivity) obj2;
        if (!d43.m4749(downloadInfo.getUri()) && !downloadInfo.isTorrent() && d43.f4106.get()) {
            lx0 lx0Var2 = new lx0(downloadInfo.getUri());
            if (!lx0Var2.m7014() || !lx0Var2.m7024()) {
                Uri parse2 = Uri.parse(downloadInfo.getUri());
                if (parse2 != null && parse2.getScheme() != null && parse2.getScheme().equalsIgnoreCase("magnet")) {
                    ((AtomicBoolean) obj).set(true);
                    torrent = new Torrent();
                    downloadInfo.setTorrent(torrent);
                    d43.m4224(downloadInfo);
                    torrent.setSequential(d43.m4567(context.getApplicationContext()).f11080);
                    downloadInfo.setDir(d43.m4505(context.getApplicationContext(), d43.m4567(context.getApplicationContext()).m7897(), 8, false));
                }
            } else if (lx0Var2.f9191.getName().toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                torrent2 = new Torrent();
                torrent2.setSequential(d43.m4567(context.getApplicationContext()).f11080);
                downloadInfo.setDir(d43.m4505(context.getApplicationContext(), d43.m4567(context.getApplicationContext()).m7897(), 8, false));
                downloadInfo.setTorrent(torrent2);
            }
        }
        return null;
        atomicBoolean.set(true);
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r3) {
        int i2 = this.f4981;
        Object obj = this.f4979;
        super.onPostExecute(r3);
        if (i2 == 0) {
            ((ya0) obj).run();
        } else if (i2 != 1) {
            ((xc1) obj).run();
        } else {
            ((mi1) this.f4983).dismiss();
            ((mi1) obj).dismiss();
        }
    }
}
