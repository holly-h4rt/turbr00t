package i;

import android.content.Context;
import android.net.Uri;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.Credential;
import com.dropbox.core.util.IOUtil;
import com.frostwire.jlibtorrent.TorrentFlags;
import com.frostwire.jlibtorrent.TorrentHandle;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.torrent_flags_t;
import com.frostwire.jlibtorrent.swig.torrent_handle;
import idm.internet.download.manager.DownloadService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dr2 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final long f4575;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f4577;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final yq2 f4581;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ kr2 f4582;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f4578 = false;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f4579 = false;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f4580 = 138;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final CountDownLatch f4576 = new CountDownLatch(1);

    public dr2(kr2 kr2Var, yq2 yq2Var, long j) {
        this.f4582 = kr2Var;
        this.f4581 = yq2Var;
        this.f4575 = j;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        Semaphore semaphore = this.f4582.f8562;
        try {
            m4906();
            m4908();
        } finally {
            if (this.f4577) {
                semaphore.release();
            }
        }
    }

    @Override // i.xg0
    public final void onCleanup() {
        this.f4582.f8547.m6132(this, this.f4581.f16933.getUUID());
    }

    @Override // i.xg0
    public final void onError(Throwable th) {
    }

    @Override // i.xg0
    public final boolean preExecuteOnMain() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x0434, code lost:
    
        if (i.d43.m4288(r6) == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014f, code lost:
    
        if (i.d43.m4288(r0) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0436, code lost:
    
        r4.m10190().setState(128);
        r3.m6600(r4.m10190(), r4.f16928);
     */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4906() {
        String str;
        String str2;
        Credential credential;
        Context context;
        Context context2;
        Context context3;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Context context4;
        Context context5;
        ConcurrentHashMap.KeySetView keySetView;
        TorrentHandle torrentHandle;
        Context context6;
        boolean z;
        lc1 lc1Var;
        byte[] m6758;
        Context context7;
        Context context8;
        String str3 = "";
        CountDownLatch countDownLatch = this.f4576;
        kr2 kr2Var = this.f4582;
        yq2 yq2Var = this.f4581;
        try {
            try {
                if (!m4909()) {
                    d43.m4406(yq2Var.m10190().getTorrent().getResumeFile());
                    lx0 lx0Var = new lx0(yq2Var.m10190().getUri());
                    w52 w52Var = null;
                    r12 = null;
                    r12 = null;
                    TorrentInfo torrentInfo = null;
                    InputStream inputStream = null;
                    if (lx0Var.m7014() && lx0Var.m7024()) {
                        try {
                            torrentInfo = new TorrentInfo(lx0Var.m7038());
                        } catch (Throwable unused) {
                            this.f4580 = 142;
                            if (!m4909() && d43.m4749(yq2Var.m10190().getName())) {
                                yq2Var.m10190().setName(lx0Var.m7008());
                            }
                        }
                        if (torrentInfo == null || !torrentInfo.isValid()) {
                            if (m4909()) {
                                return;
                            }
                        } else if (!m4909()) {
                            yq2Var.f16933.getTorrent().setHash(z41.m10297(torrentInfo));
                            DownloadInfo m7722 = ((om2) t80.m9252().m9257().f9939).m7722(z41.m10297(torrentInfo), yq2Var.f16933.getUUID());
                            if (m7722 == null || !(m7722.getState() == 140 || m7722.getState() == 141)) {
                                if (!m4909()) {
                                    File file = new File(yq2Var.m10190().getTorrent().getTorrentFile());
                                    if (lx0Var.m7040(file)) {
                                        TorrentInfo torrentInfo2 = new TorrentInfo(file);
                                        if (m4907()) {
                                            if (yq2Var.m10190().isWifiOnlySchedulerOrNotForced()) {
                                                context8 = kr2Var.f8555;
                                            }
                                            torrentHandle = z41.m10293(kr2Var, z41.m10297(torrentInfo2));
                                            if (torrentHandle == null) {
                                                yq2Var.f16929 = false;
                                                this.f4582.m6599(torrentInfo2, new File(yq2Var.m10190().getDir()), new lx0(yq2Var.m10190().getTorrent().getResumeFile()), yq2Var.m10190().getTorrent(), null);
                                                this.f4579 = true;
                                            }
                                            yq2Var.f16940 = torrentHandle;
                                        } else if (m4909()) {
                                            return;
                                        }
                                    } else if (m4909()) {
                                        return;
                                    }
                                } else if (m4909()) {
                                    return;
                                }
                            } else if (!m4909()) {
                                this.f4580 = m7722.getState();
                                String uri = yq2Var.m10190().getUri();
                                long addedOn = yq2Var.m10190().getAddedOn();
                                yq2Var.m10190().copy(m7722, false);
                                yq2Var.m10190().setUri(uri);
                                yq2Var.m10190().setAddedOn(addedOn);
                                this.f4578 = true;
                                if (m4909()) {
                                    return;
                                }
                            } else if (m4909()) {
                                return;
                            }
                        } else if (m4909()) {
                            return;
                        }
                    } else {
                        try {
                            Uri parse = Uri.parse(yq2Var.m10190().getUri());
                            if (parse != null && parse.getScheme() != null) {
                                if (parse.getScheme().equalsIgnoreCase("magnet")) {
                                    if (!yq2Var.m10190().isPausedOrPausingOrDeletingOrDeleted() && !m4909()) {
                                        hr2 m6586 = this.f4577 ? kr2.m6586(kr2Var, countDownLatch) : null;
                                        if (m6586 != null) {
                                            try {
                                                z = m6586.f6826;
                                                if (z && !m4909()) {
                                                    lc1Var = m6586.f6829;
                                                    m6758 = lc1Var.m6758(yq2Var.m10190().getUri(), 45, countDownLatch);
                                                    if (yq2Var.m10190().isPausedOrPausingOrDeletingOrDeleted() && !m4909()) {
                                                        if (m6758 != null) {
                                                            TorrentInfo torrentInfo3 = new TorrentInfo(m6758);
                                                            if (torrentInfo3.isValid()) {
                                                                lx0.m6981(new File(yq2Var.m10190().getTorrent().getTorrentFile()), m6758);
                                                                if (!m4909()) {
                                                                    yq2Var.f16933.getTorrent().setHash(z41.m10297(torrentInfo3));
                                                                    if (kr2Var.f8556 != null) {
                                                                        DownloadService downloadService = kr2Var.f8556;
                                                                        yq2Var.f16933.getHash();
                                                                        downloadService.getClass();
                                                                    }
                                                                    DownloadInfo m77222 = ((om2) t80.m9252().m9257().f9939).m7722(z41.m10297(torrentInfo3), yq2Var.f16933.getUUID());
                                                                    if (m77222 == null || !(m77222.getState() == 140 || m77222.getState() == 141)) {
                                                                        if (m4907()) {
                                                                            if (yq2Var.m10190().isWifiOnlySchedulerOrNotForced()) {
                                                                                context7 = kr2Var.f8555;
                                                                                if (!d43.m4288(context7)) {
                                                                                    yq2Var.m10190().setState(128);
                                                                                    kr2Var.m6600(yq2Var.m10190(), yq2Var.f16928);
                                                                                    if (m4909()) {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            }
                                                                            TorrentHandle m10293 = z41.m10293(kr2Var, z41.m10297(torrentInfo3));
                                                                            if (m10293 != null) {
                                                                                yq2Var.f16940 = m10293;
                                                                            } else {
                                                                                yq2Var.f16929 = false;
                                                                                this.f4582.m6599(torrentInfo3, new File(yq2Var.m10190().getDir()), new lx0(yq2Var.m10190().getTorrent().getResumeFile()), yq2Var.m10190().getTorrent(), null);
                                                                                this.f4579 = true;
                                                                            }
                                                                            if (m4909()) {
                                                                            }
                                                                        } else if (m4909()) {
                                                                            return;
                                                                        }
                                                                    } else if (!m4909()) {
                                                                        this.f4580 = m77222.getState();
                                                                        String uri2 = yq2Var.m10190().getUri();
                                                                        long addedOn2 = yq2Var.m10190().getAddedOn();
                                                                        yq2Var.m10190().copy(m77222, false);
                                                                        yq2Var.m10190().setUri(uri2);
                                                                        yq2Var.m10190().setAddedOn(addedOn2);
                                                                        this.f4578 = true;
                                                                        if (m4909()) {
                                                                            return;
                                                                        }
                                                                    } else if (m4909()) {
                                                                        return;
                                                                    }
                                                                } else if (m4909()) {
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                        kr2.m6587(kr2Var, m6586);
                                                        if (!yq2Var.m10190().isPausedOrPausingOrDeletingOrDeleted() && !m4909()) {
                                                            error_code error_codeVar = new error_code();
                                                            add_torrent_params parse_magnet_uri = add_torrent_params.parse_magnet_uri(yq2Var.m10190().getUri(), error_codeVar);
                                                            if (error_codeVar.value() == 0) {
                                                                String m10296 = z41.m10296(parse_magnet_uri);
                                                                if (!d43.m4749(m10296)) {
                                                                    yq2Var.f16933.getTorrent().setHash(m10296);
                                                                    DownloadInfo m77223 = ((om2) t80.m9252().m9257().f9939).m7722(m10296, yq2Var.f16933.getUUID());
                                                                    if (m77223 == null || !(m77223.getState() == 140 || m77223.getState() == 141)) {
                                                                        if (m4907()) {
                                                                            if (yq2Var.m10190().isWifiOnlySchedulerOrNotForced()) {
                                                                                context6 = kr2Var.f8555;
                                                                            }
                                                                            torrent_handle m10291 = z41.m10291(kr2Var.swig(), yq2Var.f16933.getHash());
                                                                            if (m10291 == null || !m10291.is_valid()) {
                                                                                parse_magnet_uri.setName(yq2Var.m10190().getUri());
                                                                                parse_magnet_uri.setSave_path(yq2Var.m10190().getDir());
                                                                                torrent_flags_t and_ = parse_magnet_uri.getFlags().and_(TorrentFlags.AUTO_MANAGED.inv());
                                                                                context5 = kr2Var.f8555;
                                                                                torrent_flags_t and_2 = d43.m4567(context5).m7924() ? and_.and_(TorrentFlags.DISABLE_PEX.inv()) : and_.or_(TorrentFlags.DISABLE_PEX);
                                                                                parse_magnet_uri.setFlags(and_2 != null ? and_2.or_(TorrentFlags.UPDATE_SUBSCRIBE) : null);
                                                                                error_codeVar.clear();
                                                                                keySetView = kr2Var.f8540;
                                                                                keySetView.remove(yq2Var.f16933.getHash().toUpperCase(Locale.ROOT));
                                                                                kr2Var.swig().add_torrent(parse_magnet_uri, error_codeVar);
                                                                                this.f4579 = true;
                                                                            } else {
                                                                                torrentHandle = new TorrentHandle(m10291);
                                                                                yq2Var.f16940 = torrentHandle;
                                                                            }
                                                                        } else if (m4909()) {
                                                                            return;
                                                                        }
                                                                    } else if (!m4909()) {
                                                                        this.f4580 = m77223.getState();
                                                                        String uri3 = yq2Var.m10190().getUri();
                                                                        long addedOn3 = yq2Var.m10190().getAddedOn();
                                                                        yq2Var.m10190().copy(m77223, false);
                                                                        yq2Var.m10190().setUri(uri3);
                                                                        yq2Var.m10190().setAddedOn(addedOn3);
                                                                        this.f4578 = true;
                                                                        if (m4909()) {
                                                                            return;
                                                                        }
                                                                    } else if (m4909()) {
                                                                        return;
                                                                    }
                                                                } else if (m4909()) {
                                                                    return;
                                                                }
                                                            } else if (m4909()) {
                                                                return;
                                                            }
                                                        } else if (m4909()) {
                                                            return;
                                                        }
                                                    } else if (m4909()) {
                                                        return;
                                                    }
                                                }
                                            } finally {
                                                kr2.m6587(kr2Var, m6586);
                                            }
                                        }
                                        m6758 = null;
                                        if (yq2Var.m10190().isPausedOrPausingOrDeletingOrDeleted()) {
                                        }
                                        if (m4909()) {
                                        }
                                    } else if (m4909()) {
                                        return;
                                    }
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            str = d43.m4480(yq2Var.m10190().getUri());
                        } catch (Throwable unused3) {
                            str = "";
                        }
                        try {
                            try {
                                credential = d43.m4478(yq2Var.m10190().getUri());
                                if (credential != null) {
                                    try {
                                        str3 = credential.getBasicAuthorization();
                                    } catch (Exception unused4) {
                                    }
                                }
                                str2 = str3;
                            } catch (Throwable unused5) {
                                d43.m4387(w52Var);
                                if (m4909()) {
                                }
                            }
                        } catch (Exception unused6) {
                            str2 = "";
                            credential = null;
                        }
                        context = kr2Var.f8555;
                        String m4525 = d43.m4525(context);
                        context2 = kr2Var.f8555;
                        int m7904 = d43.m4567(context2).m7904();
                        String uri4 = yq2Var.m10190().getUri();
                        StringBuilder sb = new StringBuilder();
                        w52 m4590 = d43.m4590(sb, yq2Var.m10190().getUri(), yq2Var.m10190().isProxy(), str, str2, credential != null ? credential.getUsername() : null, credential != null ? credential.getPassword() : null, m4525, null, uri4, m7904, "bytes=0-", d43.f4076, false, new AtomicBoolean(false), null, null, null);
                        try {
                            if (m4909()) {
                                d43.m4387(m4590);
                                if (m4909()) {
                                    return;
                                }
                            } else {
                                if (sb.length() > 0) {
                                    yq2Var.m10190().setUri(sb.toString());
                                }
                                kr2 kr2Var2 = kr2Var;
                                String m4471 = d43.m4471(d43.m4429(sb, m4590.mo8325(), m4590.mo8315()), m4590, d43.m4484(m4590, m4590.mo8313() == 206), yq2Var.m10190().getType());
                                String m4536 = d43.m4536(d43.m4429(sb, m4590.mo8325(), m4590.mo8315()), m4590.header("Content-Disposition"), m4471, null);
                                if ((m4590.mo8313() == 200 || m4590.mo8313() == 206) && ((!d43.m4749(m4536) && m4536.toLowerCase(Locale.ROOT).endsWith(".torrent")) || (!d43.m4749(m4471) && m4471.equalsIgnoreCase("application/x-bittorrent")))) {
                                    context3 = kr2Var2.f8555;
                                    lx0 lx0Var2 = new lx0(File.createTempFile("torrent", null, context3.getCacheDir()));
                                    try {
                                        InputStream mo8306 = m4590.body().mo8306();
                                        try {
                                            fileOutputStream2 = lx0Var2.m7025(null);
                                            byte[] bArr = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
                                            while (true) {
                                                int read = mo8306.read(bArr);
                                                if (read == -1) {
                                                    break;
                                                }
                                                kr2 kr2Var3 = kr2Var2;
                                                fileOutputStream2.write(bArr, 0, read);
                                                kr2Var2 = kr2Var3;
                                            }
                                            d43.m4387(mo8306);
                                            d43.m4387(fileOutputStream2);
                                            TorrentInfo torrentInfo4 = new TorrentInfo(lx0Var2.m7011());
                                            if (torrentInfo4.isValid()) {
                                                if (m4909()) {
                                                    try {
                                                        lx0Var2.m7000();
                                                    } catch (Exception unused7) {
                                                    }
                                                    d43.m4387(mo8306);
                                                    d43.m4387(fileOutputStream2);
                                                    d43.m4387(m4590);
                                                    if (m4909()) {
                                                        return;
                                                    }
                                                } else {
                                                    yq2Var.f16933.getTorrent().setHash(z41.m10297(torrentInfo4));
                                                    DownloadInfo m77224 = ((om2) t80.m9252().m9257().f9939).m7722(z41.m10297(torrentInfo4), yq2Var.f16933.getUUID());
                                                    if (m77224 == null || !(m77224.getState() == 140 || m77224.getState() == 141)) {
                                                        if (m4909()) {
                                                            try {
                                                                lx0Var2.m7000();
                                                            } catch (Exception unused8) {
                                                            }
                                                            d43.m4387(mo8306);
                                                            d43.m4387(fileOutputStream2);
                                                            d43.m4387(m4590);
                                                            if (m4909()) {
                                                                return;
                                                            }
                                                        } else {
                                                            File file2 = new File(yq2Var.m10190().getTorrent().getTorrentFile());
                                                            if (lx0Var2.m7040(file2)) {
                                                                TorrentInfo torrentInfo5 = new TorrentInfo(file2);
                                                                if (m4907()) {
                                                                    if (yq2Var.m10190().isWifiOnlySchedulerOrNotForced()) {
                                                                        context4 = kr2Var2.f8555;
                                                                        if (!d43.m4288(context4)) {
                                                                            yq2Var.m10190().setState(128);
                                                                            kr2Var2.m6600(yq2Var.m10190(), yq2Var.f16928);
                                                                        }
                                                                    }
                                                                    TorrentHandle m102932 = z41.m10293(kr2Var2, z41.m10297(torrentInfo5));
                                                                    if (m102932 != null) {
                                                                        yq2Var.f16940 = m102932;
                                                                    } else {
                                                                        yq2Var.f16929 = false;
                                                                        this.f4582.m6599(torrentInfo5, new File(yq2Var.m10190().getDir()), new lx0(yq2Var.m10190().getTorrent().getResumeFile()), yq2Var.m10190().getTorrent(), null);
                                                                        this.f4579 = true;
                                                                    }
                                                                } else {
                                                                    try {
                                                                        lx0Var2.m7000();
                                                                    } catch (Exception unused9) {
                                                                    }
                                                                    d43.m4387(mo8306);
                                                                    d43.m4387(fileOutputStream2);
                                                                    d43.m4387(m4590);
                                                                    if (m4909()) {
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else if (m4909()) {
                                                        try {
                                                            lx0Var2.m7000();
                                                        } catch (Exception unused10) {
                                                        }
                                                        d43.m4387(mo8306);
                                                        d43.m4387(fileOutputStream2);
                                                        d43.m4387(m4590);
                                                        if (m4909()) {
                                                            return;
                                                        }
                                                    } else {
                                                        this.f4580 = m77224.getState();
                                                        String uri5 = yq2Var.m10190().getUri();
                                                        long addedOn4 = yq2Var.m10190().getAddedOn();
                                                        yq2Var.m10190().copy(m77224, false);
                                                        yq2Var.m10190().setUri(uri5);
                                                        yq2Var.m10190().setAddedOn(addedOn4);
                                                        this.f4578 = true;
                                                        try {
                                                            lx0Var2.m7000();
                                                        } catch (Exception unused11) {
                                                        }
                                                        d43.m4387(mo8306);
                                                        d43.m4387(fileOutputStream2);
                                                        d43.m4387(m4590);
                                                        if (m4909()) {
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                            try {
                                                lx0Var2.m7000();
                                            } catch (Exception unused12) {
                                            }
                                            d43.m4387(mo8306);
                                        } catch (Throwable unused13) {
                                            inputStream = mo8306;
                                            fileOutputStream = null;
                                            try {
                                                lx0Var2.m7000();
                                            } catch (Exception unused14) {
                                            }
                                            d43.m4387(inputStream);
                                            fileOutputStream2 = fileOutputStream;
                                            d43.m4387(fileOutputStream2);
                                            d43.m4387(m4590);
                                            if (m4909()) {
                                            }
                                        }
                                    } catch (Throwable unused15) {
                                        fileOutputStream = null;
                                    }
                                    d43.m4387(fileOutputStream2);
                                }
                                d43.m4387(m4590);
                            }
                        } catch (Throwable unused16) {
                            w52Var = m4590;
                            d43.m4387(w52Var);
                            if (m4909()) {
                            }
                        }
                    }
                    if (m4909()) {
                    }
                } else if (m4909()) {
                }
            } catch (Exception unused17) {
            }
        } finally {
            if (!m4909()) {
                yq2Var.m10179(false);
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m4907() {
        io ioVar = this.f4582.f8549;
        if (m4909()) {
            return false;
        }
        yq2 yq2Var = this.f4581;
        ioVar.m6132(yq2Var, yq2Var.f16933.getUUID());
        ioVar.put(yq2Var, yq2Var.f16933.getHash());
        return true;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m4908() {
        TorrentHandle torrentHandle;
        if (m4909()) {
            return;
        }
        this.f4581.m10179(false);
        this.f4582.f8549.m6132(this.f4581, this.f4581.f16933.getUUID());
        if (this.f4581.f16933.isPausedOrPausingOrDeletingOrDeleted() || this.f4579) {
            return;
        }
        if (this.f4581.f16933.getState() == 128) {
            if (this.f4582.f8556 != null) {
                this.f4582.f8556.m10626(this.f4581, this.f4575, true);
                return;
            }
            return;
        }
        if (!this.f4578 && (torrentHandle = this.f4581.f16940) != null && torrentHandle.isValid()) {
            this.f4581.f16929 = false;
            this.f4581.m10182(true);
            return;
        }
        this.f4581.f16933.setState(this.f4580);
        int i2 = this.f4580;
        DownloadService downloadService = this.f4582.f8556;
        if (i2 != 138) {
            if (downloadService != null) {
                this.f4582.f8556.m10626(this.f4581, this.f4575, false);
            }
            if (m4909()) {
                return;
            }
            this.f4582.f8549.m6132(this.f4581, this.f4581.f16933.getHash());
            return;
        }
        if (downloadService != null) {
            this.f4582.f8556.m10626(this.f4581, this.f4575, true);
        }
        if (m4909()) {
            return;
        }
        kr2 kr2Var = this.f4582;
        yq2 yq2Var = this.f4581;
        kr2Var.m6600(yq2Var.f16933, yq2Var.f16928);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m4909() {
        return (this.f4582.f8547.m6134(this.f4581.f16933.getUUID()) == this && this.f4581.f16928 == this.f4575) ? false : true;
    }
}
