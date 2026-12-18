package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.alerts.AddTorrentAlert;
import com.frostwire.jlibtorrent.alerts.Alert;
import com.frostwire.jlibtorrent.alerts.AlertType;
import com.frostwire.jlibtorrent.alerts.Alerts;
import com.frostwire.jlibtorrent.alerts.DhtGetPeersReplyAlert;
import com.frostwire.jlibtorrent.alerts.DhtImmutableItemAlert;
import com.frostwire.jlibtorrent.alerts.DhtMutableItemAlert;
import com.frostwire.jlibtorrent.alerts.ExternalIpAlert;
import com.frostwire.jlibtorrent.alerts.ListenFailedAlert;
import com.frostwire.jlibtorrent.alerts.ListenSucceededAlert;
import com.frostwire.jlibtorrent.alerts.SaveResumeDataAlert;
import com.frostwire.jlibtorrent.alerts.SessionStatsAlert;
import com.frostwire.jlibtorrent.alerts.SocketType;
import com.frostwire.jlibtorrent.alerts.TorrentAlert;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.alert;
import com.frostwire.jlibtorrent.swig.alert_category_t;
import com.frostwire.jlibtorrent.swig.alert_ptr_vector;
import com.frostwire.jlibtorrent.swig.byte_vector;
import com.frostwire.jlibtorrent.swig.entry;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.info_hash_t;
import com.frostwire.jlibtorrent.swig.int_vector;
import com.frostwire.jlibtorrent.swig.libtorrent;
import com.frostwire.jlibtorrent.swig.port_filter;
import com.frostwire.jlibtorrent.swig.remove_flags_t;
import com.frostwire.jlibtorrent.swig.session;
import com.frostwire.jlibtorrent.swig.session_params;
import com.frostwire.jlibtorrent.swig.settings_pack;
import com.frostwire.jlibtorrent.swig.sha1_hash;
import com.frostwire.jlibtorrent.swig.tcp_endpoint_vector;
import com.frostwire.jlibtorrent.swig.torrent_alert;
import com.frostwire.jlibtorrent.swig.torrent_flags_t;
import com.frostwire.jlibtorrent.swig.torrent_handle;
import com.frostwire.jlibtorrent.swig.torrent_handle_vector;
import com.frostwire.jlibtorrent.swig.torrent_info;
import com.frostwire.jlibtorrent.swig.torrent_status;
import i.f30;
import i.jk;
import i.zw1;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SessionManager {
    private static final long ALERTS_LOOP_WAIT_MILLIS = 500;
    private static final String FETCH_MAGNET_DOWNLOAD_KEY = "fetch_magnet___";
    private static final long REQUEST_STATS_RESOLUTION_MILLIS = 1000;
    private Thread alertsLoop;
    private String externalAddress;
    private int externalPort;
    private boolean firewalled;
    private Throwable lastAlertError;
    private long lastStatsRequestTime;
    private final Map<String, String> listenEndpoints;
    private final AlertListener[] listeners;
    private final boolean logging;
    private volatile session session;
    private final SessionStats stats;
    private final ReentrantLock sync;
    private final ReentrantLock syncMagnet;
    private static final Logger LOG = Logger.getLogger(SessionManager.class);
    private static final int[] METADATA_ALERT_TYPES = {AlertType.METADATA_RECEIVED.swig(), AlertType.METADATA_FAILED.swig(), AlertType.SAVE_RESUME_DATA.swig(), AlertType.SAVE_RESUME_DATA_FAILED.swig()};
    private static final int[] DHT_IMMUTABLE_ITEM_TYPES = {AlertType.DHT_IMMUTABLE_ITEM.swig()};
    private static final int[] DHT_MUTABLE_ITEM_TYPES = {AlertType.DHT_MUTABLE_ITEM.swig()};
    private static final int[] DHT_GET_PEERS_REPLY_ALERT_TYPES = {AlertType.DHT_GET_PEERS_REPLY.swig()};

    /* compiled from: RBMods */
    /* renamed from: com.frostwire.jlibtorrent.SessionManager$6, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$frostwire$jlibtorrent$alerts$AlertType;

        static {
            int[] iArr = new int[AlertType.values().length];
            $SwitchMap$com$frostwire$jlibtorrent$alerts$AlertType = iArr;
            try {
                iArr[AlertType.SESSION_STATS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$frostwire$jlibtorrent$alerts$AlertType[AlertType.PORTMAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$frostwire$jlibtorrent$alerts$AlertType[AlertType.PORTMAP_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$frostwire$jlibtorrent$alerts$AlertType[AlertType.LISTEN_SUCCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$frostwire$jlibtorrent$alerts$AlertType[AlertType.LISTEN_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$frostwire$jlibtorrent$alerts$AlertType[AlertType.EXTERNAL_IP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$frostwire$jlibtorrent$alerts$AlertType[AlertType.ADD_TORRENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class MutableItem {
        public final Entry item;
        public final long seq;
        public final byte[] signature;

        private MutableItem(Entry entry, byte[] bArr, long j) {
            this.item = entry;
            this.signature = bArr;
            this.seq = j;
        }

        public /* synthetic */ MutableItem(Entry entry, byte[] bArr, long j, int i2) {
            this(entry, bArr, j);
        }
    }

    public SessionManager() {
        this(false);
    }

    public SessionManager(boolean z) {
        this.logging = z;
        this.listeners = new AlertListener[Alerts.NUM_ALERT_TYPES + 1];
        this.sync = new ReentrantLock();
        this.syncMagnet = new ReentrantLock();
        this.stats = new SessionStats();
        this.listenEndpoints = new HashMap();
        resetState();
    }

    private static alert_category_t alertMask(boolean z) {
        alert_category_t alert_category_tVar = alert.all_categories;
        return !z ? alert_category_tVar.and_(alert.session_log_notification.or_(alert.torrent_log_notification).or_(alert.peer_log_notification).or_(alert.dht_log_notification).or_(alert.port_mapping_log_notification).or_(alert.picker_log_notification).inv()) : alert_category_tVar;
    }

    private void alertsLoop() {
        Thread thread = new Thread(new Runnable() { // from class: com.frostwire.jlibtorrent.SessionManager.5
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to find 'out' block for switch in B:11:0x004c. Please report as an issue. */
            /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00c1  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00d8 A[SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                Alert alert;
                alert_ptr_vector alert_ptr_vectorVar = new alert_ptr_vector();
                while (SessionManager.this.session != null) {
                    alert wait_for_alert_ms = SessionManager.this.session.wait_for_alert_ms(SessionManager.ALERTS_LOOP_WAIT_MILLIS);
                    if (SessionManager.this.session == null) {
                        return;
                    }
                    if (wait_for_alert_ms != null) {
                        SessionManager.this.session.pop_alerts(alert_ptr_vectorVar);
                        long size = alert_ptr_vectorVar.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            alert alertVar = alert_ptr_vectorVar.get(i2);
                            int type = alertVar.type();
                            switch (AnonymousClass6.$SwitchMap$com$frostwire$jlibtorrent$alerts$AlertType[AlertType.fromSwig(type).ordinal()]) {
                                case 1:
                                    alert = Alerts.cast(alertVar);
                                    SessionManager.this.stats.update((SessionStatsAlert) alert);
                                    if (SessionManager.this.listeners[type] != null) {
                                        if (alert == null) {
                                            alert = Alerts.cast(alertVar);
                                        }
                                        SessionManager.this.fireAlert(alert, type);
                                    }
                                    if (SessionManager.isSpecialType(type)) {
                                        AlertListener[] alertListenerArr = SessionManager.this.listeners;
                                        int i3 = Alerts.NUM_ALERT_TYPES;
                                        if (alertListenerArr[i3] == null) {
                                            break;
                                        } else {
                                            if (alert == null) {
                                                alert = Alerts.cast(alertVar);
                                            }
                                            SessionManager.this.fireAlert(alert, i3);
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                case 2:
                                    SessionManager.this.firewalled = false;
                                    alert = null;
                                    if (SessionManager.this.listeners[type] != null) {
                                    }
                                    if (SessionManager.isSpecialType(type)) {
                                    }
                                    break;
                                case 3:
                                    SessionManager.this.firewalled = true;
                                    alert = null;
                                    if (SessionManager.this.listeners[type] != null) {
                                    }
                                    if (SessionManager.isSpecialType(type)) {
                                    }
                                    break;
                                case 4:
                                    alert = Alerts.cast(alertVar);
                                    SessionManager.this.onListenSucceeded((ListenSucceededAlert) alert);
                                    if (SessionManager.this.listeners[type] != null) {
                                    }
                                    if (SessionManager.isSpecialType(type)) {
                                    }
                                    break;
                                case 5:
                                    alert = Alerts.cast(alertVar);
                                    SessionManager.this.onListenFailed((ListenFailedAlert) alert);
                                    if (SessionManager.this.listeners[type] != null) {
                                    }
                                    if (SessionManager.isSpecialType(type)) {
                                    }
                                    break;
                                case 6:
                                    alert = Alerts.cast(alertVar);
                                    SessionManager.this.onExternalIpAlert((ExternalIpAlert) alert);
                                    if (SessionManager.this.listeners[type] != null) {
                                    }
                                    if (SessionManager.isSpecialType(type)) {
                                    }
                                    break;
                                case 7:
                                    alert = Alerts.cast(alertVar);
                                    if (SessionManager.this.isFetchMagnetDownload((AddTorrentAlert) alert)) {
                                        break;
                                    }
                                    if (SessionManager.this.listeners[type] != null) {
                                    }
                                    if (SessionManager.isSpecialType(type)) {
                                    }
                                    break;
                                default:
                                    alert = null;
                                    if (SessionManager.this.listeners[type] != null) {
                                    }
                                    if (SessionManager.isSpecialType(type)) {
                                    }
                                    break;
                            }
                        }
                        alert_ptr_vectorVar.clear();
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - SessionManager.this.lastStatsRequestTime >= SessionManager.REQUEST_STATS_RESOLUTION_MILLIS) {
                        SessionManager.this.lastStatsRequestTime = currentTimeMillis;
                        SessionManager.this.postSessionStats();
                        SessionManager.this.postTorrentUpdates();
                    }
                }
            }
        }, "SessionManager-alertsLoop");
        thread.setDaemon(true);
        thread.start();
        this.alertsLoop = thread;
    }

    private static String defaultDHTBootstrapNodes() {
        return "dht.libtorrent.org:25401,router.bittorrent.com:6881,router.utorrent.com:6881,dht.transmissionbt.com:6881,router.silotis.us:6881";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireAlert(Alert<?> alert, int i2) {
        AlertListener alertListener = this.listeners[i2];
        if (alertListener != null) {
            try {
                alertListener.alert(alert);
            } catch (Throwable th) {
                LOG.warn(f30.m5292("Error calling alert listener: ", th.getMessage()));
                this.lastAlertError = th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFetchMagnetDownload(AddTorrentAlert addTorrentAlert) {
        String str = addTorrentAlert.torrentName();
        return str != null && str.contains(FETCH_MAGNET_DOWNLOAD_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSpecialType(int i2) {
        return i2 == AlertType.SESSION_STATS.swig() || i2 == AlertType.STATE_UPDATE.swig() || i2 == AlertType.SESSION_STATS_HEADER.swig();
    }

    private synchronized void modifyListeners(boolean z, int i2, AlertListener alertListener) {
        AlertListener[] alertListenerArr = this.listeners;
        if (z) {
            alertListenerArr[i2] = AlertMulticaster.add(alertListenerArr[i2], alertListener);
        } else {
            alertListenerArr[i2] = AlertMulticaster.remove(alertListenerArr[i2], alertListener);
        }
    }

    private void modifyListeners(boolean z, AlertListener alertListener) {
        if (alertListener != null) {
            int[] types = alertListener.types();
            if (types == null) {
                modifyListeners(z, Alerts.NUM_ALERT_TYPES, alertListener);
                return;
            }
            for (int i2 : types) {
                modifyListeners(z, i2, alertListener);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onExternalIpAlert(ExternalIpAlert externalIpAlert) {
        try {
            if (externalIpAlert.swig().get_external_address().is_v4()) {
                String address = externalIpAlert.externalAddress().toString();
                if (address.contains("invalid")) {
                    return;
                }
                this.externalAddress = address;
            }
        } catch (Throwable th) {
            LOG.error("Error saving reported external ip", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onListenFailed(ListenFailedAlert listenFailedAlert) {
        Logger logger = LOG;
        String listenInterface = listenFailedAlert.listenInterface();
        String valueOf = String.valueOf(listenFailedAlert.address());
        int port = listenFailedAlert.port();
        String valueOf2 = String.valueOf(listenFailedAlert.socketType());
        String valueOf3 = String.valueOf(listenFailedAlert.error());
        StringBuilder m10437 = zw1.m10437("onListenFailed(): iface= ", listenInterface, ", address= ", valueOf, ", port= ");
        m10437.append(port);
        m10437.append(", socketType= ");
        m10437.append(valueOf2);
        m10437.append(", errorCode= ");
        m10437.append(valueOf3);
        logger.error(m10437.toString());
        logger.error(f30.m5292("onListenFailed(): error_message=", listenFailedAlert.message()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onListenSucceeded(ListenSucceededAlert listenSucceededAlert) {
        String str;
        try {
            if (listenSucceededAlert.socketType() != SocketType.TCP) {
                Address address = listenSucceededAlert.address();
                if (address.isV4()) {
                    this.externalPort = listenSucceededAlert.port();
                }
                if (address.isLoopback() || address.isMulticast() || address.isUnspecified()) {
                    return;
                }
                String address2 = address.toString();
                int port = listenSucceededAlert.port();
                if (address2.contains("invalid") || address2.startsWith("127.") || address2.startsWith("fe80::")) {
                    return;
                }
                if (address.isV6()) {
                    str = "[" + address2 + "]";
                } else {
                    str = address2;
                }
                this.listenEndpoints.put(address2, str + ":" + port);
            }
        } catch (Throwable th) {
            LOG.error("Error adding listen endpoint to internal list", th);
        }
    }

    private void resetState() {
        this.stats.clear();
        this.firewalled = true;
        this.listenEndpoints.clear();
        this.externalAddress = null;
        this.alertsLoop = null;
    }

    private void toggleDht(boolean z) {
        if (this.session == null || isDhtRunning() == z) {
            return;
        }
        SettingsPack settingsPack = new SettingsPack();
        settingsPack.setEnableDht(z);
        applySettings(settingsPack);
    }

    public void addListener(AlertListener alertListener) {
        modifyListeners(true, alertListener);
    }

    public void applySettings(SettingsPack settingsPack) {
        if (this.session != null) {
            if (settingsPack == null) {
                jk.m6316("settings pack can't be null");
            } else {
                this.session.apply_settings(settingsPack.swig());
                onApplySettings(settingsPack);
            }
        }
    }

    public void dhtAnnounce(Sha1Hash sha1Hash) {
        if (this.session != null) {
            this.session.dht_announce_ex(sha1Hash.swig());
        }
    }

    public void dhtAnnounce(Sha1Hash sha1Hash, int i2, int i3) {
        if (this.session != null) {
            this.session.dht_announce_ex(sha1Hash.swig(), i2, (byte) i3);
        }
    }

    public Entry dhtGetItem(Sha1Hash sha1Hash, int i2) {
        if (this.session == null) {
            return null;
        }
        final sha1_hash swig = sha1Hash.swig();
        final Entry[] entryArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        AlertListener alertListener = new AlertListener() { // from class: com.frostwire.jlibtorrent.SessionManager.2
            @Override // com.frostwire.jlibtorrent.AlertListener
            public void alert(Alert<?> alert) {
                DhtImmutableItemAlert dhtImmutableItemAlert = (DhtImmutableItemAlert) alert;
                if (swig.op_eq(dhtImmutableItemAlert.swig().getTarget())) {
                    entryArr[0] = new Entry(new entry(dhtImmutableItemAlert.swig().getItem()));
                    countDownLatch.countDown();
                }
            }

            @Override // com.frostwire.jlibtorrent.AlertListener
            public int[] types() {
                return SessionManager.DHT_IMMUTABLE_ITEM_TYPES;
            }
        };
        addListener(alertListener);
        try {
            this.session.dht_get_item(swig);
            countDownLatch.await(i2, TimeUnit.SECONDS);
        } finally {
            try {
                removeListener(alertListener);
                return entryArr[0];
            } catch (Throwable th) {
            }
        }
        removeListener(alertListener);
        return entryArr[0];
    }

    public MutableItem dhtGetItem(final byte[] bArr, final byte[] bArr2, int i2) {
        if (this.session == null) {
            return null;
        }
        final MutableItem[] mutableItemArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        AlertListener alertListener = new AlertListener() { // from class: com.frostwire.jlibtorrent.SessionManager.3
            @Override // com.frostwire.jlibtorrent.AlertListener
            public void alert(Alert<?> alert) {
                DhtMutableItemAlert dhtMutableItemAlert = (DhtMutableItemAlert) alert;
                boolean equals = Arrays.equals(bArr, dhtMutableItemAlert.key());
                boolean equals2 = Arrays.equals(bArr2, dhtMutableItemAlert.salt());
                if (equals && equals2) {
                    mutableItemArr[0] = new MutableItem(new Entry(new entry(dhtMutableItemAlert.swig().getItem())), dhtMutableItemAlert.signature(), dhtMutableItemAlert.seq(), 0);
                    countDownLatch.countDown();
                }
            }

            @Override // com.frostwire.jlibtorrent.AlertListener
            public int[] types() {
                return SessionManager.DHT_MUTABLE_ITEM_TYPES;
            }
        };
        addListener(alertListener);
        try {
            new SessionHandle(this.session).dhtGetItem(bArr, bArr2);
            countDownLatch.await(i2, TimeUnit.SECONDS);
        } finally {
            try {
                removeListener(alertListener);
                return mutableItemArr[0];
            } catch (Throwable th) {
            }
        }
        removeListener(alertListener);
        return mutableItemArr[0];
    }

    public ArrayList<TcpEndpoint> dhtGetPeers(Sha1Hash sha1Hash, int i2) {
        final ArrayList<TcpEndpoint> arrayList = new ArrayList<>();
        if (this.session != null) {
            final sha1_hash swig = sha1Hash.swig();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            addListener(new AlertListener() { // from class: com.frostwire.jlibtorrent.SessionManager.4
                @Override // com.frostwire.jlibtorrent.AlertListener
                public void alert(Alert<?> alert) {
                    DhtGetPeersReplyAlert dhtGetPeersReplyAlert = (DhtGetPeersReplyAlert) alert;
                    if (swig.op_eq(dhtGetPeersReplyAlert.swig().getInfo_hash())) {
                        arrayList.addAll(dhtGetPeersReplyAlert.peers());
                        countDownLatch.countDown();
                    }
                }

                @Override // com.frostwire.jlibtorrent.AlertListener
                public int[] types() {
                    return SessionManager.DHT_GET_PEERS_REPLY_ALERT_TYPES;
                }
            });
            try {
                this.session.dht_get_peers(swig);
                countDownLatch.await(i2, TimeUnit.SECONDS);
            } finally {
                try {
                } finally {
                }
            }
        }
        return arrayList;
    }

    public long dhtNodes() {
        return this.stats.dhtNodes();
    }

    public Sha1Hash dhtPutItem(Entry entry) {
        if (this.session != null) {
            return new SessionHandle(this.session).dhtPutItem(entry);
        }
        return null;
    }

    public void dhtPutItem(byte[] bArr, byte[] bArr2, Entry entry, byte[] bArr3) {
        if (this.session != null) {
            new SessionHandle(this.session).dhtPutItem(bArr, bArr2, entry, bArr3);
        }
    }

    public void download(TorrentInfo torrentInfo, File file) {
        download(torrentInfo, file, null, null, null, new torrent_flags_t());
    }

    public void download(TorrentInfo torrentInfo, File file, File file2, Priority[] priorityArr, List<TcpEndpoint> list, torrent_flags_t torrent_flags_tVar) {
        String str;
        int_vector array2vector;
        if (this.session != null) {
            if (torrentInfo.isValid()) {
                torrent_handle find_torrent = this.session.find_torrent(torrentInfo.swig().info_hash());
                if (find_torrent != null && find_torrent.is_valid()) {
                    if (priorityArr == null) {
                        array2vector = Priority.array2vector(Priority.array(Priority.NORMAL, torrentInfo.numFiles()));
                    } else if (torrentInfo.numFiles() == priorityArr.length) {
                        array2vector = Priority.array2vector(priorityArr);
                    } else {
                        str = "priorities count should be equals to the number of files";
                    }
                    find_torrent.prioritize_files2(array2vector);
                    return;
                }
                add_torrent_params add_torrent_paramsVar = null;
                if (file2 != null && file2.exists() && file2.isFile() && file2.canRead()) {
                    try {
                        byte_vector bytes2byte_vector = Vectors.bytes2byte_vector(Files.bytes(file2));
                        error_code error_codeVar = new error_code();
                        add_torrent_paramsVar = add_torrent_params.read_resume_data(bytes2byte_vector, error_codeVar);
                        if (error_codeVar.value() != 0) {
                            throw new IllegalArgumentException("SessionManager::download() Unable to read the resume data: " + error_codeVar.message());
                        }
                    } catch (Throwable th) {
                        LOG.warn("SessionManager::download() Unable to set resume data", th);
                    }
                }
                if (add_torrent_paramsVar == null) {
                    add_torrent_paramsVar = add_torrent_params.create_instance();
                }
                add_torrent_paramsVar.set_ti(torrentInfo.swig());
                if (file != null) {
                    add_torrent_paramsVar.setSave_path(file.getAbsolutePath());
                }
                torrent_handle find_torrent2 = this.session.find_torrent(torrentInfo.swig().info_hash());
                if (priorityArr != null && priorityArr.length == torrentInfo.numFiles() && find_torrent2 != null && find_torrent2.is_valid()) {
                    find_torrent2.prioritize_files2(Priority.array2vector(priorityArr));
                }
                if (list != null && !list.isEmpty()) {
                    tcp_endpoint_vector tcp_endpoint_vectorVar = new tcp_endpoint_vector();
                    Iterator<TcpEndpoint> it = list.iterator();
                    while (it.hasNext()) {
                        tcp_endpoint_vectorVar.add(it.next().swig());
                    }
                    add_torrent_paramsVar.set_peers(tcp_endpoint_vectorVar);
                }
                add_torrent_paramsVar.setFlags(add_torrent_paramsVar.getFlags().or_(torrent_flags_tVar));
                this.session.async_add_torrent(add_torrent_paramsVar);
                return;
            }
            str = "torrent info not valid";
            jk.m6316(str);
        }
    }

    public void download(String str, File file, torrent_flags_t torrent_flags_tVar) {
        if (this.session != null) {
            error_code error_codeVar = new error_code();
            add_torrent_params parse_magnet_uri = add_torrent_params.parse_magnet_uri(str, error_codeVar);
            if (error_codeVar.value() != 0) {
                jk.m6316(error_codeVar.message());
                return;
            }
            sha1_hash sha1_hashVar = parse_magnet_uri.getInfo_hashes().get_best();
            torrent_handle find_torrent = this.session.find_torrent(sha1_hashVar);
            if (find_torrent == null || !find_torrent.is_valid()) {
                if (file != null) {
                    parse_magnet_uri.setSave_path(file.getAbsolutePath());
                }
                if ("".equals(parse_magnet_uri.getName())) {
                    parse_magnet_uri.setName(sha1_hashVar.to_hex());
                }
                parse_magnet_uri.setFlags(parse_magnet_uri.getFlags().or_(torrent_flags_tVar));
                this.session.async_add_torrent(parse_magnet_uri);
            }
        }
    }

    public long downloadRate() {
        return this.stats.downloadRate();
    }

    public int downloadRateLimit() {
        if (this.session == null) {
            return 0;
        }
        return settings().downloadRateLimit();
    }

    public void downloadRateLimit(int i2) {
        if (this.session != null) {
            applySettings(new SettingsPack().downloadRateLimit(i2));
        }
    }

    public String externalAddress() {
        return this.externalAddress;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b6, code lost:
    
        if (r2.is_valid() != false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] fetchMagnet(String str, int i2, File file) {
        torrent_handle torrent_handleVar = null;
        if (this.session != null) {
            error_code error_codeVar = new error_code();
            add_torrent_params parse_magnet_uri = add_torrent_params.parse_magnet_uri(str, error_codeVar);
            if (error_codeVar.value() == 0) {
                final info_hash_t info_hashes = parse_magnet_uri.getInfo_hashes();
                final AtomicReference atomicReference = new AtomicReference();
                boolean z = true;
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                AlertListener alertListener = new AlertListener() { // from class: com.frostwire.jlibtorrent.SessionManager.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.frostwire.jlibtorrent.AlertListener
                    public void alert(Alert<?> alert) {
                        torrent_handle handle = ((torrent_alert) ((TorrentAlert) alert).swig()).getHandle();
                        if (handle == null || !handle.is_valid() || handle.info_hash().op_ne(info_hashes.get_best())) {
                            return;
                        }
                        AlertType type = alert.type();
                        if (type.equals(AlertType.METADATA_RECEIVED)) {
                            ((TorrentAlert) alert).handle().saveResumeData(TorrentHandle.SAVE_INFO_DICT);
                        }
                        if (type.equals(AlertType.SAVE_RESUME_DATA)) {
                            try {
                                atomicReference.set(Vectors.byte_vector2bytes(libtorrent.write_torrent_file_buf_ex(((SaveResumeDataAlert) alert).params().swig())));
                                countDownLatch.countDown();
                            } catch (Throwable th) {
                                SessionManager.LOG.error("Error building magnet torrent data", th);
                            }
                        }
                        if (type.equals(AlertType.METADATA_FAILED)) {
                            SessionManager.LOG.error("Error fetching magnet metadata");
                            countDownLatch.countDown();
                        }
                        if (type.equals(AlertType.SAVE_RESUME_DATA_FAILED)) {
                            SessionManager.LOG.error("Error saving resume data");
                            countDownLatch.countDown();
                        }
                    }

                    @Override // com.frostwire.jlibtorrent.AlertListener
                    public int[] types() {
                        return SessionManager.METADATA_ALERT_TYPES;
                    }
                };
                addListener(alertListener);
                boolean z2 = false;
                try {
                    this.syncMagnet.lock();
                } catch (Throwable th) {
                    th = th;
                    z = z2;
                }
                try {
                    torrent_handleVar = this.session.find_torrent(info_hashes.get_best());
                    if (torrent_handleVar != null && torrent_handleVar.is_valid()) {
                        torrent_info torrent_infoVar = torrent_handleVar.torrent_file_ptr();
                        if (torrent_infoVar != null && torrent_infoVar.is_valid()) {
                            torrent_handleVar.save_resume_data(torrent_handle.save_info_dict);
                        }
                        z = false;
                    }
                    if (z) {
                        try {
                            parse_magnet_uri.setName(FETCH_MAGNET_DOWNLOAD_KEY + str);
                            parse_magnet_uri.setSave_path(file.getAbsolutePath());
                            parse_magnet_uri.setFlags(parse_magnet_uri.getFlags().and_(TorrentFlags.AUTO_MANAGED.inv()).or_(TorrentFlags.UPLOAD_MODE).or_(TorrentFlags.STOP_WHEN_READY));
                            error_codeVar.clear();
                            torrent_handleVar = this.session.add_torrent(parse_magnet_uri, error_codeVar);
                            torrent_handleVar.resume();
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = z;
                            this.syncMagnet.unlock();
                            throw th;
                        }
                    }
                    try {
                        this.syncMagnet.unlock();
                        countDownLatch.await(i2, TimeUnit.SECONDS);
                        removeListener(alertListener);
                        if (this.session != null) {
                            if (z) {
                                if (torrent_handleVar != null) {
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            LOG.error("Error fetching magnet", th);
                            return (byte[]) atomicReference.get();
                        } finally {
                            removeListener(alertListener);
                            if (this.session != null && z && torrent_handleVar != null && torrent_handleVar.is_valid()) {
                                this.session.remove_torrent(torrent_handleVar);
                            }
                        }
                    }
                    return (byte[]) atomicReference.get();
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                jk.m6316(error_codeVar.message());
            }
        }
        return null;
    }

    public TorrentHandle find(Sha1Hash sha1Hash) {
        if (sha1Hash == null) {
            LOG.warn("SessionManager.find(Sha1Hash): sha1 parameter is null, returning null");
            return null;
        }
        if (this.session == null) {
            LOG.error("Cannot find Torrent handle for session null");
            return null;
        }
        torrent_handle find_torrent = this.session.find_torrent(sha1Hash.swig());
        if (find_torrent != null && !find_torrent.is_valid()) {
            LOG.warn(f30.m5288("SessionManager.find(Sha1Hash ", sha1Hash.toHex(), ") found, but it is invalid"));
        }
        if (find_torrent == null || !find_torrent.is_valid()) {
            return null;
        }
        return new TorrentHandle(find_torrent);
    }

    public TorrentHandle find(Sha256Hash sha256Hash) {
        if (sha256Hash == null) {
            LOG.warn("SessionManager.find(Sha256Hash): sha256 parameter is null, returning null");
            return null;
        }
        if (this.session == null) {
            LOG.error("Cannot find Torrent handle for session null");
            return null;
        }
        torrent_handle find_torrent = this.session.find_torrent(sha256Hash.swig());
        if (find_torrent != null && !find_torrent.is_valid()) {
            LOG.warn(f30.m5288("SessionManager.find(Sha256Hash ", sha256Hash.toHex(), ") found, but it is invalid"));
        }
        if (find_torrent == null || !find_torrent.is_valid()) {
            return null;
        }
        return new TorrentHandle(find_torrent);
    }

    public TorrentHandle find(TorrentInfo torrentInfo) {
        TorrentHandle find = find(torrentInfo.infoHashV2());
        if (find != null) {
            return find;
        }
        Logger logger = LOG;
        logger.warn("SessionManager::find(TorrentInfo): Cannot find Torrent handle for session from infoHashV2, trying infoHashV1");
        TorrentHandle find2 = find(torrentInfo.infoHashV1());
        if (find2 == null) {
            logger.warn("SessionManager::find(TorrentInfo): Cannot find Torrent handle for session from infoHashV1 either, returning null TorrentHandle");
        }
        return find2;
    }

    public TorrentHandle[] getTorrentHandles() {
        if (this.session == null) {
            return new TorrentHandle[0];
        }
        try {
            torrent_handle_vector torrent_handle_vectorVar = this.session.get_torrents();
            if (torrent_handle_vectorVar == null || torrent_handle_vectorVar.isEmpty()) {
                return new TorrentHandle[0];
            }
            int size = torrent_handle_vectorVar.size();
            TorrentHandle[] torrentHandleArr = new TorrentHandle[size];
            for (int i2 = 0; i2 < size; i2++) {
                torrentHandleArr[i2] = new TorrentHandle(torrent_handle_vectorVar.get(i2));
            }
            return torrentHandleArr;
        } catch (Throwable th) {
            LOG.error("getTorrentHandles(): error getting torrent handles", th);
            return new TorrentHandle[0];
        }
    }

    public boolean isDhtRunning() {
        if (this.session != null) {
            return this.session.is_dht_running();
        }
        return false;
    }

    public boolean isFirewalled() {
        return this.firewalled;
    }

    public boolean isPaused() {
        if (this.session != null) {
            return this.session.is_paused();
        }
        return false;
    }

    public boolean isRunning() {
        return this.session != null;
    }

    public Throwable lastAlertError() {
        return this.lastAlertError;
    }

    public List<String> listenEndpoints() {
        return new ArrayList(this.listenEndpoints.values());
    }

    public String listenInterfaces() {
        if (this.session == null) {
            return null;
        }
        return settings().listenInterfaces();
    }

    public void listenInterfaces(String str) {
        if (this.session != null) {
            applySettings(new SettingsPack().listenInterfaces(str));
        }
    }

    public String magnetPeers() {
        if (this.session == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (this.externalAddress != null && this.externalPort > 0) {
            sb.append("&x.pe=");
            sb.append(this.externalAddress);
            sb.append(":");
            sb.append(this.externalPort);
        }
        for (String str : this.listenEndpoints.values()) {
            sb.append("&x.pe=");
            sb.append(str);
        }
        return sb.toString();
    }

    public int maxActiveDownloads() {
        if (this.session == null) {
            return 0;
        }
        return settings().activeDownloads();
    }

    public void maxActiveDownloads(int i2) {
        if (this.session != null) {
            applySettings(new SettingsPack().activeDownloads(i2));
        }
    }

    public int maxActiveSeeds() {
        if (this.session == null) {
            return 0;
        }
        return settings().activeSeeds();
    }

    public void maxActiveSeeds(int i2) {
        if (this.session != null) {
            applySettings(new SettingsPack().activeSeeds(i2));
        }
    }

    public int maxConnections() {
        if (this.session == null) {
            return 0;
        }
        return settings().connectionsLimit();
    }

    public void maxConnections(int i2) {
        if (this.session != null) {
            applySettings(new SettingsPack().connectionsLimit(i2));
        }
    }

    public int maxPeers() {
        if (this.session == null) {
            return 0;
        }
        return settings().maxPeerlistSize();
    }

    public void maxPeers(int i2) {
        if (this.session != null) {
            applySettings(new SettingsPack().maxPeerlistSize(i2));
        }
    }

    public void moveStorage(File file) {
        if (this.session != null) {
            try {
                torrent_handle_vector torrent_handle_vectorVar = this.session.get_torrents();
                int size = torrent_handle_vectorVar.size();
                String absolutePath = file.getAbsolutePath();
                for (int i2 = 0; i2 < size; i2++) {
                    torrent_handle torrent_handleVar = torrent_handle_vectorVar.get(i2);
                    torrent_status status = torrent_handleVar.status();
                    boolean z = (status.getIs_seeding() || status.getIs_finished()) ? false : true;
                    if (torrent_handleVar.is_valid() && z) {
                        torrent_handleVar.move_storage(absolutePath);
                    }
                }
            } catch (Throwable th) {
                LOG.error("Error changing save path for session", th);
            }
        }
    }

    public void onAfterStart() {
    }

    public void onAfterStop() {
    }

    public void onApplySettings(SettingsPack settingsPack) {
    }

    public void onBeforeStart() {
    }

    public void onBeforeStop() {
    }

    public void pause() {
        if (this.session == null || this.session.is_paused()) {
            return;
        }
        this.session.pause();
    }

    public void postDhtStats() {
        if (this.session != null) {
            this.session.post_dht_stats();
        }
    }

    public void postSessionStats() {
        if (this.session != null) {
            this.session.post_session_stats();
        }
    }

    public void postTorrentUpdates() {
        if (this.session != null) {
            this.session.post_torrent_updates();
        }
    }

    public void remove(TorrentHandle torrentHandle) {
        if (this.session == null || !torrentHandle.isValid()) {
            return;
        }
        this.session.remove_torrent(torrentHandle.swig());
    }

    public void remove(TorrentHandle torrentHandle, remove_flags_t remove_flags_tVar) {
        if (this.session == null || !torrentHandle.isValid()) {
            return;
        }
        this.session.remove_torrent(torrentHandle.swig(), remove_flags_tVar);
    }

    public void removeListener(AlertListener alertListener) {
        modifyListeners(false, alertListener);
    }

    public void reopenNetworkSockets() {
        if (this.session != null) {
            this.session.reopen_network_sockets();
        }
    }

    public void restart() {
        this.sync.lock();
        try {
            session_params session_state = this.session.session_state();
            stop();
            Thread.sleep(REQUEST_STATS_RESOLUTION_MILLIS);
            start(new SessionParams(session_state));
        } catch (InterruptedException unused) {
        } catch (Throwable th) {
            this.sync.unlock();
            throw th;
        }
        this.sync.unlock();
    }

    public void resume() {
        if (this.session != null) {
            this.session.resume();
        }
    }

    public byte[] saveState() {
        if (this.session == null) {
            return null;
        }
        return Vectors.byte_vector2bytes(session_params.write_session_params_buf(this.session.session_state()));
    }

    public SettingsPack settings() {
        if (this.session != null) {
            return new SettingsPack(this.session.get_settings());
        }
        return null;
    }

    public void start() {
        start(new SessionParams());
    }

    public void start(SessionParams sessionParams) {
        if (this.session == null) {
            this.sync.lock();
            try {
                if (this.session == null) {
                    onBeforeStart();
                    resetState();
                    SettingsPack settings = sessionParams.getSettings();
                    settings.setInteger(settings_pack.int_types.alert_mask.swigValue(), alertMask(this.logging).to_int());
                    if (!settings.hasValue(settings_pack.int_types.max_metadata_size.swigValue())) {
                        settings.setMaxMetadataSize(2097152);
                    }
                    if (!settings.hasValue(settings_pack.string_types.dht_bootstrap_nodes.swigValue())) {
                        settings.setDhtBootstrapNodes(defaultDHTBootstrapNodes());
                    }
                    this.session = new session(sessionParams.swig());
                    alertsLoop();
                    port_filter port_filterVar = new port_filter();
                    port_filterVar.add_rule(0, 79, 1L);
                    port_filterVar.add_rule(81, 442, 1L);
                    port_filterVar.add_rule(444, 1023, 1L);
                    this.session.set_port_filter(port_filterVar);
                    onAfterStart();
                }
            } finally {
                this.sync.unlock();
            }
        }
    }

    public void startDht() {
        toggleDht(true);
    }

    public SessionStats stats() {
        return this.stats;
    }

    public void stop() {
        if (this.session != null) {
            this.sync.lock();
            try {
                if (this.session != null) {
                    onBeforeStop();
                    session sessionVar = this.session;
                    this.session = null;
                    sessionVar.post_session_stats();
                    try {
                        Thread.sleep(750L);
                    } catch (InterruptedException unused) {
                    }
                    Thread thread = this.alertsLoop;
                    if (thread != null) {
                        try {
                            thread.join();
                        } catch (Throwable unused2) {
                        }
                    }
                    resetState();
                    sessionVar.delete();
                    onAfterStop();
                }
            } finally {
                this.sync.unlock();
            }
        }
    }

    public void stopDht() {
        toggleDht(false);
    }

    public session swig() {
        return this.session;
    }

    public long totalDownload() {
        return this.stats.totalDownload();
    }

    public long totalUpload() {
        return this.stats.totalUpload();
    }

    public long uploadRate() {
        return this.stats.uploadRate();
    }

    public int uploadRateLimit() {
        if (this.session == null) {
            return 0;
        }
        return settings().uploadRateLimit();
    }

    public void uploadRateLimit(int i2) {
        if (this.session != null) {
            applySettings(new SettingsPack().uploadRateLimit(i2));
        }
    }
}
