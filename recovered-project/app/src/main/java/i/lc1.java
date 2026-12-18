package i;

import android.content.Context;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.frostwire.jlibtorrent.AnnounceEntry;
import com.frostwire.jlibtorrent.SessionManager;
import com.frostwire.jlibtorrent.SessionParams;
import com.frostwire.jlibtorrent.SettingsPack;
import com.frostwire.jlibtorrent.TorrentFlags;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.alerts.AlertType;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.announce_entry_vector;
import com.frostwire.jlibtorrent.swig.create_torrent;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.settings_pack;
import com.frostwire.jlibtorrent.swig.string_vector;
import com.frostwire.jlibtorrent.swig.torrent_flags_t;
import com.frostwire.jlibtorrent.swig.torrent_handle;
import com.frostwire.jlibtorrent.swig.torrent_info;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lc1 extends SessionManager {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int[] f8933 = {AlertType.METADATA_RECEIVED.swig(), AlertType.METADATA_FAILED.swig()};

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f8935;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashMap f8936 = new HashMap();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ReentrantLock f8934 = new ReentrantLock();

    public lc1(Context context) {
        this.f8935 = context;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static byte[] m6757(torrent_info torrent_infoVar, torrent_handle torrent_handleVar) {
        create_torrent create_torrentVar = new create_torrent(torrent_infoVar);
        byte[] byte_vector2bytes = Vectors.byte_vector2bytes(create_torrentVar.generate().bencode());
        int length = (!torrent_infoVar.is_valid() || byte_vector2bytes == null) ? 0 : byte_vector2bytes.length;
        if (length <= 0 || length > 10485760) {
            return null;
        }
        string_vector string_vectorVar = torrent_handleVar.get_url_seeds();
        int size = string_vectorVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            create_torrentVar.add_url_seed(string_vectorVar.get(i2));
        }
        string_vector string_vectorVar2 = torrent_handleVar.get_http_seeds();
        int size2 = string_vectorVar2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            create_torrentVar.add_http_seed(string_vectorVar2.get(i3));
        }
        announce_entry_vector trackers = torrent_handleVar.trackers();
        int size3 = trackers.size();
        for (int i4 = 0; i4 < size3; i4++) {
            create_torrentVar.add_tracker(Vectors.byte_vector2ascii(trackers.get(i4).get_url()), trackers.get(i4).getTier());
        }
        return Vectors.byte_vector2bytes(create_torrentVar.generate().bencode());
    }

    @Override // com.frostwire.jlibtorrent.SessionManager
    public final void onBeforeStop() {
        kr2.m6593(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x022e  */
    @Override // com.frostwire.jlibtorrent.SessionManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        boolean z;
        int swigValue;
        settings_pack.enc_policy enc_policyVar;
        int swigValue2;
        settings_pack.enc_policy enc_policyVar2;
        int swigValue3;
        settings_pack.enc_level enc_levelVar;
        Context context = this.f8935;
        SessionParams sessionParams = new SessionParams();
        boolean z2 = false;
        try {
            j01 m4596 = d43.m4567(context).m7973() ? d43.m4596() : null;
            SettingsPack settings = sessionParams.getSettings();
            String m7603 = d43.m4566(context).m7603("idm_pref_torrent_user_agent", "");
            if (!TextUtils.isEmpty(m7603)) {
                try {
                    settings.setString(settings_pack.string_types.user_agent.swigValue(), m7603);
                } catch (Throwable unused) {
                }
            }
            try {
                settings.setString(settings_pack.string_types.dht_bootstrap_nodes.swigValue(), "dht.libtorrent.org:25401,router.bittorrent.com:6881,dht.transmissionbt.com:6881,outer.silotis.us:6881");
            } catch (Throwable unused2) {
            }
            if (m4596 == null || !m4596.m6181()) {
                try {
                    settings.setInteger(settings_pack.int_types.proxy_type.swigValue(), settings_pack.proxy_type_t.none.swigValue());
                } catch (Throwable unused3) {
                }
                z = false;
            } else {
                try {
                    settings_pack.proxy_type_t proxy_type_tVar = settings_pack.proxy_type_t.none;
                    int m9748 = vs1.m9748(m4596.f7482);
                    if (m9748 == 1) {
                        proxy_type_tVar = settings_pack.proxy_type_t.socks4;
                    } else if (m9748 == 2) {
                        proxy_type_tVar = TextUtils.isEmpty(m4596.f7480) ? settings_pack.proxy_type_t.socks5 : settings_pack.proxy_type_t.socks5_pw;
                    } else if (m9748 == 3) {
                        proxy_type_tVar = TextUtils.isEmpty(m4596.f7480) ? settings_pack.proxy_type_t.http : settings_pack.proxy_type_t.http_pw;
                    }
                    try {
                        settings.setInteger(settings_pack.int_types.proxy_type.swigValue(), proxy_type_tVar.swigValue());
                    } catch (Throwable unused4) {
                    }
                    try {
                        settings.setInteger(settings_pack.int_types.proxy_port.swigValue(), m4596.f7485);
                    } catch (Throwable unused5) {
                    }
                    try {
                        settings.setString(settings_pack.string_types.proxy_hostname.swigValue(), m4596.f7483);
                    } catch (Throwable unused6) {
                    }
                    try {
                        settings.setString(settings_pack.string_types.proxy_username.swigValue(), m4596.f7480);
                    } catch (Throwable unused7) {
                    }
                    try {
                        settings.setString(settings_pack.string_types.proxy_password.swigValue(), m4596.f7481);
                    } catch (Throwable unused8) {
                    }
                    try {
                        settings.setBoolean(settings_pack.bool_types.proxy_peer_connections.swigValue(), true);
                    } catch (Throwable unused9) {
                    }
                    z = true;
                } catch (Throwable unused10) {
                    z2 = true;
                    z = z2;
                    if (!z) {
                    }
                    sessionParams.getSettings().setBoolean(settings_pack.bool_types.validate_https_trackers.swigValue(), d43.m4567(context).f11115);
                    super.start(sessionParams);
                }
            }
            try {
                int i2 = d43.m4567(context).f11118;
                if (d43.m4567(context).f11077 || i2 <= 0 || i2 > 99999) {
                    i2 = d43.m4595(20000, 37000);
                }
                try {
                    settings.setString(settings_pack.string_types.listen_interfaces.swigValue(), "0.0.0.0:" + i2 + ",[::]:" + i2);
                } catch (Throwable unused11) {
                }
                try {
                    settings.setBoolean(settings_pack.bool_types.enable_dht.swigValue(), d43.m4567(context).f11114);
                } catch (Throwable unused12) {
                }
                try {
                    settings.setBoolean(settings_pack.bool_types.enable_lsd.swigValue(), d43.m4567(context).f11112);
                } catch (Throwable unused13) {
                }
                try {
                    settings.setBoolean(settings_pack.bool_types.enable_incoming_utp.swigValue(), d43.m4567(context).f11117);
                } catch (Throwable unused14) {
                }
                try {
                    settings.setBoolean(settings_pack.bool_types.enable_outgoing_utp.swigValue(), d43.m4567(context).f11117);
                } catch (Throwable unused15) {
                }
                try {
                    settings.setBoolean(settings_pack.bool_types.enable_upnp.swigValue(), d43.m4567(context).f11116);
                } catch (Throwable unused16) {
                }
                try {
                    settings.setBoolean(settings_pack.bool_types.enable_natpmp.swigValue(), d43.m4567(context).f11108);
                } catch (Throwable unused17) {
                }
                int i3 = d43.m4567(context).f11110;
                if (i3 == 1) {
                    swigValue = settings_pack.int_types.in_enc_policy.swigValue();
                    enc_policyVar = settings_pack.enc_policy.pe_forced;
                } else if (i3 == 2) {
                    swigValue = settings_pack.int_types.in_enc_policy.swigValue();
                    enc_policyVar = settings_pack.enc_policy.pe_disabled;
                } else {
                    swigValue = settings_pack.int_types.in_enc_policy.swigValue();
                    enc_policyVar = settings_pack.enc_policy.pe_enabled;
                }
                try {
                    settings.setInteger(swigValue, enc_policyVar.swigValue());
                } catch (Throwable unused18) {
                }
                int i4 = d43.m4567(context).f11098;
                if (i4 == 1) {
                    swigValue2 = settings_pack.int_types.out_enc_policy.swigValue();
                    enc_policyVar2 = settings_pack.enc_policy.pe_forced;
                } else if (i4 == 2) {
                    swigValue2 = settings_pack.int_types.out_enc_policy.swigValue();
                    enc_policyVar2 = settings_pack.enc_policy.pe_disabled;
                } else {
                    swigValue2 = settings_pack.int_types.out_enc_policy.swigValue();
                    enc_policyVar2 = settings_pack.enc_policy.pe_enabled;
                }
                try {
                    settings.setInteger(swigValue2, enc_policyVar2.swigValue());
                } catch (Throwable unused19) {
                }
                int i5 = d43.m4567(context).f11100;
                try {
                    settings.setBoolean(settings_pack.bool_types.prefer_rc4.swigValue(), false);
                } catch (Throwable unused20) {
                }
                try {
                    if (i5 == 1) {
                        try {
                            settings.setInteger(settings_pack.int_types.allowed_enc_level.swigValue(), settings_pack.enc_level.pe_both.swigValue());
                        } catch (Throwable unused21) {
                        }
                        settings.setBoolean(settings_pack.bool_types.prefer_rc4.swigValue(), true);
                    } else {
                        if (i5 == 2) {
                            swigValue3 = settings_pack.int_types.allowed_enc_level.swigValue();
                            enc_levelVar = settings_pack.enc_level.pe_plaintext;
                        } else if (i5 == 3) {
                            swigValue3 = settings_pack.int_types.allowed_enc_level.swigValue();
                            enc_levelVar = settings_pack.enc_level.pe_rc4;
                        } else {
                            swigValue3 = settings_pack.int_types.allowed_enc_level.swigValue();
                            enc_levelVar = settings_pack.enc_level.pe_both;
                        }
                        settings.setInteger(swigValue3, enc_levelVar.swigValue());
                    }
                } catch (Throwable unused22) {
                }
                try {
                    settings.setInteger(settings_pack.int_types.stop_tracker_timeout.swigValue(), 0);
                } catch (Throwable unused23) {
                }
                try {
                    settings.setInteger(settings_pack.int_types.alert_queue_size.swigValue(), 5000);
                } catch (Throwable unused24) {
                }
                try {
                    settings.setBoolean(settings_pack.bool_types.upnp_ignore_nonrouters.swigValue(), true);
                } catch (Throwable unused25) {
                }
            } catch (Throwable unused26) {
                z2 = z;
                z = z2;
                if (!z) {
                }
                sessionParams.getSettings().setBoolean(settings_pack.bool_types.validate_https_trackers.swigValue(), d43.m4567(context).f11115);
                super.start(sessionParams);
            }
        } catch (Throwable unused27) {
        }
        if (!z) {
            sessionParams = new SessionParams();
        }
        sessionParams.getSettings().setBoolean(settings_pack.bool_types.validate_https_trackers.swigValue(), d43.m4567(context).f11115);
        super.start(sessionParams);
    }

    @Override // com.frostwire.jlibtorrent.SessionManager
    public final void stop() {
        try {
            super.stop();
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:9|(8:10|11|12|13|(1:15)(1:90)|16|17|18)|(3:78|79|(15:81|(1:85)|86|(6:22|(1:24)(1:59)|25|26|27|28)|60|61|(1:63)|64|65|66|(5:70|(1:75)|47|54|55)|46|47|54|55))|20|(0)|60|61|(0)|64|65|66|(1:68)|70|(2:73|75)|47|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0143, code lost:
    
        r2 = true;
        r7 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096 A[Catch: all -> 0x00ff, TryCatch #6 {all -> 0x00ff, blocks: (B:79:0x007e, B:81:0x0084, B:83:0x008a, B:22:0x0096, B:24:0x00d8, B:25:0x00e9, B:59:0x00e3), top: B:78:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0108 A[Catch: all -> 0x0143, TryCatch #1 {all -> 0x0143, blocks: (B:61:0x0103, B:63:0x0108, B:64:0x0111), top: B:60:0x0103 }] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap] */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] m6758(String str, int i2, CountDownLatch countDownLatch) {
        ?? r2;
        Integer num;
        torrent_handle m10291;
        ?? r15;
        ?? r3 = this.f8936;
        ReentrantLock reentrantLock = this.f8934;
        torrent_handle torrent_handleVar = null;
        r7 = null;
        r7 = null;
        torrent_info torrent_infoVar = null;
        torrent_handleVar = null;
        torrent_handleVar = null;
        if (swig() != null) {
            error_code error_codeVar = new error_code();
            add_torrent_params parse_magnet_uri = add_torrent_params.parse_magnet_uri(str, error_codeVar);
            if (error_codeVar.value() == 0) {
                if (parse_magnet_uri != null) {
                    parse_magnet_uri.setFlags(parse_magnet_uri.getFlags().and_(TorrentFlags.AUTO_MANAGED.inv()).or_(TorrentFlags.UPLOAD_MODE).or_(TorrentFlags.STOP_WHEN_READY));
                }
                String m10296 = z41.m10296(parse_magnet_uri);
                if (!d43.m4749(m10296)) {
                    byte[][] bArr = {null};
                    t80 t80Var = new t80(m10296, bArr, countDownLatch, 17);
                    addListener(t80Var);
                    try {
                        try {
                            reentrantLock.lock();
                            try {
                                Integer num2 = (Integer) r3.get(m10296);
                                r3.put(m10296, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                                try {
                                    m10291 = z41.m10291(swig(), m10296);
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r2 = false;
                            }
                        } finally {
                            reentrantLock.unlock();
                        }
                    } catch (Throwable unused) {
                        r2 = false;
                    }
                    if (m10291 != null) {
                        try {
                            if (m10291.is_valid()) {
                                torrent_info torrent_infoVar2 = m10291.torrent_file_ptr();
                                if (torrent_infoVar2 != null && torrent_infoVar2.is_valid()) {
                                    torrent_infoVar = torrent_infoVar2;
                                }
                                r15 = false;
                                if (r15 != false) {
                                    parse_magnet_uri.setName("fetch_magnet___" + str);
                                    parse_magnet_uri.setSave_path("fetch_magnet___" + str);
                                    torrent_flags_t or_ = parse_magnet_uri.getFlags().and_(TorrentFlags.AUTO_MANAGED.inv()).or_(TorrentFlags.UPLOAD_MODE).or_(TorrentFlags.STOP_WHEN_READY);
                                    parse_magnet_uri.setFlags(d43.m4567(this.f8935).f11113 ? or_.and_(TorrentFlags.DISABLE_PEX.inv()) : or_.or_(TorrentFlags.DISABLE_PEX));
                                    error_codeVar.clear();
                                    torrent_handle add_torrent = swig().add_torrent(parse_magnet_uri, error_codeVar);
                                    try {
                                        add_torrent.resume();
                                        m10291 = add_torrent;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        torrent_handleVar = add_torrent;
                                        r2 = true;
                                        try {
                                            throw th;
                                        } catch (Throwable unused2) {
                                            removeListener(t80Var);
                                            if (r2 != false) {
                                                reentrantLock.lock();
                                                num = (Integer) r3.remove(m10296);
                                                if (num == null || num.intValue() <= 1) {
                                                    if (swig() != null && torrent_handleVar != null && torrent_handleVar.is_valid()) {
                                                        swig().remove_torrent(torrent_handleVar);
                                                    }
                                                }
                                                r3.put(m10296, Integer.valueOf(num.intValue() - 1));
                                            }
                                            return bArr[0];
                                        }
                                    }
                                }
                                reentrantLock.unlock();
                                if (torrent_infoVar != null) {
                                    bArr[0] = m6757(torrent_infoVar, m10291);
                                    countDownLatch.countDown();
                                }
                                countDownLatch.await(i2, TimeUnit.SECONDS);
                                removeListener(t80Var);
                                reentrantLock.lock();
                                num = (Integer) r3.remove(m10296);
                                if (num != null || num.intValue() <= 1) {
                                    if (swig() != null && m10291 != null && m10291.is_valid()) {
                                        swig().remove_torrent(m10291);
                                    }
                                    return bArr[0];
                                }
                                r3.put(m10296, Integer.valueOf(num.intValue() - 1));
                                return bArr[0];
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r2 = true;
                            torrent_handleVar = m10291;
                            throw th;
                        }
                    }
                    r15 = true;
                    if (r15 != false) {
                    }
                    reentrantLock.unlock();
                    if (torrent_infoVar != null) {
                    }
                    countDownLatch.await(i2, TimeUnit.SECONDS);
                    removeListener(t80Var);
                    reentrantLock.lock();
                    num = (Integer) r3.remove(m10296);
                    if (num != null) {
                    }
                    if (swig() != null) {
                        swig().remove_torrent(m10291);
                    }
                    return bArr[0];
                }
            } else {
                jk.m6316(error_codeVar.message());
            }
        }
        return null;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final TorrentInfo m6759(String str, String str2, DownloadInfo downloadInfo, aj0 aj0Var, ArrayList arrayList) {
        byte[] m6758;
        try {
            String m4643 = d43.m4643(this.f8935, str);
            if (!d43.m4749(m4643) && (m6758 = m6758(str2, m31.DEFAULT_DRAG_ANIMATION_DURATION, new CountDownLatch(1))) != null && (aj0Var == null || !aj0Var.f2750.get())) {
                File file = new lx0(m4643).f9191;
                if (lx0.m6981(file, m6758)) {
                    TorrentInfo torrentInfo = new TorrentInfo(file);
                    if (torrentInfo.isValid()) {
                        downloadInfo.setName(torrentInfo.name());
                        downloadInfo.setLength(torrentInfo.totalSize());
                        Iterator<AnnounceEntry> it = torrentInfo.trackers().iterator();
                        while (it.hasNext()) {
                            AnnounceEntry next = it.next();
                            if (!d43.m4749(next.url())) {
                                arrayList.add(next.url());
                            }
                        }
                        return torrentInfo;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
