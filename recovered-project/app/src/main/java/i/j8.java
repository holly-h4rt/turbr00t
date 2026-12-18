package i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Tracker;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.DownloaderForSkipEditor;
import idm.internet.download.manager.IDMVpnService;
import idm.internet.download.manager.IntegerPair;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.TorrentDetails;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j8 extends BroadcastReceiver {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f7633;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7634;

    public /* synthetic */ j8(Object obj, int i2) {
        this.f7634 = i2;
        this.f7633 = obj;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m6204(Context context, Intent intent) {
        DownloadInfo m10840;
        TorrentDetails torrentDetails;
        p7 m8078;
        y7 y7Var;
        IntegerPair integerPair;
        try {
            String action = intent.getAction();
            if (d43.m4749(action)) {
                return;
            }
            int compareTo = action.compareTo("com.turbr00t.idm:action_torrent_announce_recheck_status");
            int i2 = 0;
            int i3 = R.string.torrent_not_running;
            if (compareTo == 0) {
                String stringExtra = intent.getStringExtra("message");
                boolean booleanExtra = intent.getBooleanExtra("success", false);
                if (d43.m4749(stringExtra)) {
                    TorrentDetails torrentDetails2 = (TorrentDetails) this.f7633;
                    stringExtra = booleanExtra ? torrentDetails2.getString(R.string.success_action) : torrentDetails2.getString(R.string.torrent_not_running);
                }
                if (booleanExtra) {
                    d43.m4244(context, stringExtra, 1);
                    return;
                } else {
                    d43.m4315(context, stringExtra, 1);
                    return;
                }
            }
            if (action.compareTo("com.turbr00t.idm:action_torrent_apply_rejected") == 0) {
                if (d43.m4273(((TorrentDetails) this.f7633).f18019.getUUID(), intent.getStringExtra("extra_download_info_uuid"))) {
                    if (((TorrentDetails) this.f7633).f18019.getTorrent().reconcileFileSettings(intent.getLongExtra("torrent_edit", 0L), intent.getStringExtra("torrent_file_priorities"), intent.getBooleanExtra("torrent_sequential", false))) {
                        Fragment fragment = (Fragment) ((TorrentDetails) this.f7633).f18022.f14480.get(2);
                        if (fragment instanceof wr2) {
                            ((wr2) fragment).m9833(((TorrentDetails) this.f7633).f18019);
                        }
                    }
                    boolean booleanExtra2 = intent.getBooleanExtra("accepted", false);
                    TorrentDetails torrentDetails3 = (TorrentDetails) this.f7633;
                    if (booleanExtra2) {
                        d43.m4244(context, torrentDetails3.getString(R.string.success_action), 1);
                        return;
                    }
                    if (intent.getBooleanExtra("files_apply", false)) {
                        i3 = R.string.torrent_file_changes_not_applied;
                    }
                    d43.m4315(context, torrentDetails3.getString(i3), 1);
                    return;
                }
                return;
            }
            if (action.compareTo("com.turbr00t.idm:action_download_broad_cast") == 0) {
                DownloadInfo downloadInfo = (DownloadInfo) intent.getParcelableExtra("extra_download_info");
                if (downloadInfo == null || downloadInfo.getState() != 107) {
                    return;
                }
            } else {
                DownloadInfo downloadInfo2 = null;
                if (action.compareTo("com.turbr00t.idm:action_download_broad_cast_multi") != 0) {
                    if (action.compareTo("com.turbr00t.idm:action_download_state_broad_cast_minimal") == 0) {
                        HashMap m9000 = rz0.m9000(intent);
                        if (m9000 == null || (integerPair = (IntegerPair) m9000.get(Integer.valueOf(((TorrentDetails) this.f7633).f18019.getId()))) == null) {
                            return;
                        } else {
                            ((TorrentDetails) this.f7633).f18019.setState(integerPair.f17888);
                        }
                    } else if (action.compareTo("com.turbr00t.idm:action_download_finished_minimal") == 0) {
                        try {
                            TorrentDetails torrentDetails4 = (TorrentDetails) this.f7633;
                            if (torrentDetails4.f18028 != null && (m10840 = torrentDetails4.m10840()) != null && m10840.isTorrent()) {
                                ((TorrentDetails) this.f7633).f18019.copy(m10840, false);
                                ((TorrentDetails) this.f7633).m10838();
                                return;
                            }
                        } catch (Throwable unused) {
                        }
                        DownloadInfo downloadInfo3 = (DownloadInfo) intent.getParcelableExtra("extra_download_info");
                        if (downloadInfo3 == null || !downloadInfo3.getUUID().equalsIgnoreCase(((TorrentDetails) this.f7633).f18019.getUUID())) {
                            return;
                        }
                        ((TorrentDetails) this.f7633).f18019.copy(downloadInfo3, true);
                        ((TorrentDetails) this.f7633).f18019.getTorrent().setPeers(null);
                    } else {
                        if (action.compareTo("com.turbr00t.idm:action_download_finished") != 0) {
                            if (action.compareTo("com.turbr00t.idm:action_check_app_running_state") != 0) {
                                if (d43.m4677(action)) {
                                    m8078 = p7.m8078();
                                    y7Var = new y7(context, 19);
                                } else if (d43.m4626(action)) {
                                    m8078 = p7.m8078();
                                    y7Var = new y7(context, 20);
                                } else {
                                    if (action.compareTo("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND") != 0) {
                                        if (action.compareTo("com.turbr00t.idm:action_service_stopped") == 0) {
                                            if (!intent.getBooleanExtra("close_app", false)) {
                                                return;
                                            }
                                        } else {
                                            if (action.compareTo("com.turbr00t.idm:action_exit_app_ui") != 0) {
                                                return;
                                            }
                                            if (!intent.getBooleanExtra("extra_force", false) && rz0.f13230.get()) {
                                                return;
                                            }
                                        }
                                        torrentDetails = (TorrentDetails) this.f7633;
                                        torrentDetails.f18031 = true;
                                        torrentDetails.finish();
                                    }
                                    if (rz0.f13230.get()) {
                                        i2 = -1;
                                    }
                                }
                                m8078.m8122(y7Var);
                                return;
                            }
                            if (!((TorrentDetails) this.f7633).f18037) {
                                setResultCode(-1);
                                return;
                            }
                            setResultCode(i2);
                            return;
                        }
                        DownloadInfo downloadInfo4 = (DownloadInfo) intent.getParcelableExtra("extra_download_info");
                        if (downloadInfo4 == null || !downloadInfo4.getUUID().equalsIgnoreCase(((TorrentDetails) this.f7633).f18019.getUUID())) {
                            return;
                        } else {
                            ((TorrentDetails) this.f7633).f18019.copy(downloadInfo4, false);
                        }
                    }
                    ((TorrentDetails) this.f7633).m10838();
                    return;
                }
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_download_info_list");
                if (parcelableArrayListExtra == null || parcelableArrayListExtra.size() == 0) {
                    return;
                }
                Iterator it = parcelableArrayListExtra.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DownloadInfo downloadInfo5 = (DownloadInfo) it.next();
                    if (d43.m4273(((TorrentDetails) this.f7633).f18019.getUUID(), downloadInfo5.getUUID())) {
                        downloadInfo2 = downloadInfo5;
                        break;
                    }
                }
                parcelableArrayListExtra.clear();
                if (downloadInfo2 == null || downloadInfo2.getState() != 107) {
                    return;
                }
            }
            torrentDetails = (TorrentDetails) this.f7633;
            int i4 = TorrentDetails.f18018;
            torrentDetails.finish();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (((idm.internet.download.manager.NotificationOptOutActivity) r13.f7633).f17971 == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x047a, code lost:
    
        if (((idm.internet.download.manager.Downloader) r13.f7633).f17714 == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x04b2, code lost:
    
        if (i.rz0.f13230.get() != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
    
        if (i.rz0.f13230.get() != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0127, code lost:
    
        if (((idm.internet.download.manager.MainActivity) r13.f7633).f17927 == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014a, code lost:
    
        if (i.rz0.f13230.get() != false) goto L221;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:362:0x05de. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        Boolean bool;
        p7 m8078;
        y7 y7Var;
        ng1 ng1Var;
        ArrayList parcelableArrayListExtra;
        boolean z = true;
        int i2 = 0;
        try {
            switch (this.f7634) {
                case 0:
                    ((k8) this.f7633).mo6077();
                    return;
                case 1:
                    context.getClass();
                    intent.getClass();
                    xg xgVar = (xg) this.f7633;
                    int i3 = xgVar.f16267;
                    if (i3 == 0) {
                        String action = intent.getAction();
                        if (action != null) {
                            qb1 m8390 = qb1.m8390();
                            String str = yg.f16746;
                            m8390.getClass();
                            switch (action.hashCode()) {
                                case -1886648615:
                                    if (!action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                        return;
                                    }
                                    bool = Boolean.FALSE;
                                    break;
                                case -54942926:
                                    if (!action.equals("android.os.action.DISCHARGING")) {
                                        return;
                                    }
                                    bool = Boolean.FALSE;
                                    break;
                                case 948344062:
                                    if (!action.equals("android.os.action.CHARGING")) {
                                        return;
                                    }
                                    bool = Boolean.TRUE;
                                    break;
                                case 1019184907:
                                    if (!action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                        return;
                                    }
                                    bool = Boolean.TRUE;
                                    break;
                                default:
                                    return;
                            }
                        } else {
                            return;
                        }
                    } else if (i3 != 1) {
                        if (intent.getAction() == null) {
                            return;
                        }
                        qb1 m83902 = qb1.m8390();
                        int i4 = li2.f9000;
                        intent.getAction();
                        m83902.getClass();
                        String action2 = intent.getAction();
                        if (action2 == null) {
                            return;
                        }
                        int hashCode = action2.hashCode();
                        if (hashCode != -1181163412) {
                            if (hashCode != -730838620 || !action2.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                return;
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!action2.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                return;
                            }
                            bool = Boolean.FALSE;
                        }
                    } else {
                        if (intent.getAction() == null) {
                            return;
                        }
                        qb1 m83903 = qb1.m8390();
                        String str2 = zg.f17306;
                        intent.getAction();
                        m83903.getClass();
                        String action3 = intent.getAction();
                        if (action3 == null) {
                            return;
                        }
                        int hashCode2 = action3.hashCode();
                        if (hashCode2 != -1980154005) {
                            if (hashCode2 != 490310653 || !action3.equals("android.intent.action.BATTERY_LOW")) {
                                return;
                            }
                            bool = Boolean.FALSE;
                        } else {
                            if (!action3.equals("android.intent.action.BATTERY_OKAY")) {
                                return;
                            }
                            bool = Boolean.TRUE;
                        }
                    }
                    xgVar.m7764(bool);
                    return;
                case 2:
                    DownloadService downloadService = (DownloadService) this.f7633;
                    try {
                        String action4 = intent.getAction();
                        if (d43.m4749(action4)) {
                            return;
                        }
                        if ("com.turbr00t.idm:ACTION_TEMP_FILES_DELETED".equals(action4)) {
                            DownloadService.m10538(downloadService, intent.getStringExtra("extra_download_info_uuid"));
                            return;
                        }
                        if (action4.compareTo("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_CHANGE") == 0 || action4.compareTo("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_TOGGLE") == 0 || action4.compareTo("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_RESET") == 0) {
                            setResultCode(-1);
                        }
                        downloadService.f17649.execute(new xd(this, action4, intent, context, 10));
                        return;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                case 3:
                    String action5 = intent.getAction();
                    if (d43.m4749(action5)) {
                        return;
                    }
                    if (action5.compareTo("com.turbr00t.idm:action_check_app_running_state") != 0) {
                        if (!d43.m4677(action5)) {
                            if (!d43.m4626(action5)) {
                                if (action5.compareTo("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND") != 0) {
                                    if (action5.compareTo("com.turbr00t.idm:action_userscript_download_cancel") == 0) {
                                        String stringExtra = intent.getStringExtra("extra_script_id");
                                        String stringExtra2 = intent.getStringExtra("extra_download_id");
                                        if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2) || !stringExtra.equals(((Downloader) this.f7633).O) || !stringExtra2.equals(((Downloader) this.f7633).f17726)) {
                                            return;
                                        }
                                        ((Downloader) this.f7633).finish();
                                        return;
                                    }
                                    return;
                                }
                                break;
                            } else {
                                m8078 = p7.m8078();
                                y7Var = new y7(context, 8);
                            }
                        } else {
                            m8078 = p7.m8078();
                            y7Var = new y7(context, 7);
                        }
                        m8078.m8122(y7Var);
                        return;
                    }
                    break;
                    setResultCode(i2);
                    return;
                case 4:
                    String action6 = intent.getAction();
                    if (d43.m4749(action6)) {
                        return;
                    }
                    if (action6.compareTo("com.turbr00t.idm:action_check_app_running_state") != 0) {
                        if (d43.m4677(action6)) {
                            m8078 = p7.m8078();
                            y7Var = new y7(context, 9);
                        } else if (d43.m4626(action6)) {
                            m8078 = p7.m8078();
                            y7Var = new y7(context, 10);
                        } else {
                            if (action6.compareTo("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND") != 0) {
                                return;
                            }
                            if (rz0.f13230.get()) {
                                i2 = -1;
                            }
                        }
                        m8078.m8122(y7Var);
                        return;
                    }
                    if (!((DownloaderForSkipEditor) this.f7633).f17731) {
                        setResultCode(-1);
                        return;
                    }
                    setResultCode(i2);
                    return;
                case 5:
                    if (intent == null || !"com.turbr00t.idm:action_tile_update".equals(intent.getAction())) {
                        return;
                    }
                    ((je0) this.f7633).m6247(true);
                    return;
                case 6:
                    Network network = ((IDMVpnService) this.f7633).f17885;
                    Network network2 = ((IDMVpnService) this.f7633).f17884;
                    if (((IDMVpnService) this.f7633).f17871 == null || network == null || network2 == null) {
                        return;
                    }
                    Bundle resultExtras = getResultExtras(true);
                    resultExtras.putLong("vpn_network", network.getNetworkHandle());
                    resultExtras.putLong("underlying_network", network2.getNetworkHandle());
                    setResultCode(-1);
                    return;
                case 7:
                    if (((MainActivity) this.f7633).f17927 || ((MainActivity) this.f7633).isFinishing()) {
                        return;
                    }
                    String action7 = intent.getAction();
                    if (d43.m4749(action7)) {
                        return;
                    }
                    if (action7.compareTo("com.turbr00t.idm:ACTION_TRACKER_REPLACED") == 0) {
                        String stringExtra3 = intent.getStringExtra("extra_download_info_uuid");
                        if (d43.m4749(stringExtra3) || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_tracker_list")) == null || parcelableArrayListExtra.size() <= 0 || !((MainActivity) this.f7633).f17892.containsKey(stringExtra3)) {
                            return;
                        }
                        ((DownloadInfo) ((MainActivity) this.f7633).f17892.get(stringExtra3)).getTorrent().setTrackers((Tracker[]) parcelableArrayListExtra.toArray(new Tracker[0]));
                        return;
                    }
                    if (action7.compareTo("com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED") != 0) {
                        if (action7.compareTo("android.net.conn.CONNECTIVITY_CHANGE") == 0) {
                            ((MainActivity) this.f7633).f17933.execute(new pg1(this, i2));
                            return;
                        }
                        if (action7.compareTo("com.turbr00t.idm:action_check_app_running_state") != 0) {
                            if (d43.m4626(action7)) {
                                m8078 = p7.m8078();
                                y7Var = new y7(context, 12);
                                m8078.m8122(y7Var);
                                return;
                            }
                            if (action7.compareTo("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND") != 0) {
                                if (action7.compareTo("com.turbr00t.idm:action_download_broad_cast_multi") == 0) {
                                    ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("extra_download_info_list");
                                    if (parcelableArrayListExtra2 == null || parcelableArrayListExtra2.size() == 0) {
                                        return;
                                    }
                                    try {
                                        Iterator it = parcelableArrayListExtra2.iterator();
                                        while (it.hasNext()) {
                                            DownloadInfo downloadInfo = (DownloadInfo) it.next();
                                            if (downloadInfo.getState() != 107 && downloadInfo.getState() != 113 && ((MainActivity) this.f7633).f17893.containsKey(Integer.valueOf(downloadInfo.getId()))) {
                                                IntegerPair integerPair = (IntegerPair) ((MainActivity) this.f7633).f17893.get(Integer.valueOf(downloadInfo.getId()));
                                                integerPair.f17888 = downloadInfo.getState();
                                                integerPair.f17889 = downloadInfo.getRetries();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        Iterator it2 = parcelableArrayListExtra2.iterator();
                                        while (it2.hasNext()) {
                                            DownloadInfo downloadInfo2 = (DownloadInfo) it2.next();
                                            downloadInfo2.setMissing(false);
                                            if (((MainActivity) this.f7633).f17892.containsKey(downloadInfo2.getUUID())) {
                                                int state = downloadInfo2.getState();
                                                ConcurrentHashMap concurrentHashMap = ((MainActivity) this.f7633).f17892;
                                                if (state == 107) {
                                                    concurrentHashMap.remove(downloadInfo2.getUUID());
                                                } else {
                                                    ((DownloadInfo) concurrentHashMap.get(downloadInfo2.getUUID())).copy(downloadInfo2, true);
                                                }
                                            } else if (downloadInfo2.getState() != 107 && downloadInfo2.getState() != 113) {
                                                ((MainActivity) this.f7633).f17892.put(downloadInfo2.getUUID(), downloadInfo2);
                                            }
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                    parcelableArrayListExtra2.clear();
                                } else if (action7.compareTo("com.turbr00t.idm:action_download_broad_cast") == 0) {
                                    DownloadInfo downloadInfo3 = (DownloadInfo) intent.getParcelableExtra("extra_download_info");
                                    if (downloadInfo3 == null) {
                                        return;
                                    }
                                    try {
                                        if (downloadInfo3.getState() != 107 && downloadInfo3.getState() != 113 && ((MainActivity) this.f7633).f17893.containsKey(Integer.valueOf(downloadInfo3.getId()))) {
                                            IntegerPair integerPair2 = (IntegerPair) ((MainActivity) this.f7633).f17893.get(Integer.valueOf(downloadInfo3.getId()));
                                            integerPair2.f17888 = downloadInfo3.getState();
                                            integerPair2.f17889 = downloadInfo3.getRetries();
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                    try {
                                        downloadInfo3.setMissing(false);
                                        if (((MainActivity) this.f7633).f17892.containsKey(downloadInfo3.getUUID())) {
                                            int state2 = downloadInfo3.getState();
                                            ConcurrentHashMap concurrentHashMap2 = ((MainActivity) this.f7633).f17892;
                                            if (state2 == 107) {
                                                concurrentHashMap2.remove(downloadInfo3.getUUID());
                                            } else {
                                                ((DownloadInfo) concurrentHashMap2.get(downloadInfo3.getUUID())).copy(downloadInfo3, true);
                                            }
                                        } else if (downloadInfo3.getState() != 107 && downloadInfo3.getState() != 113) {
                                            ((MainActivity) this.f7633).f17892.put(downloadInfo3.getUUID(), downloadInfo3);
                                        }
                                    } catch (Throwable unused4) {
                                    }
                                } else if (action7.compareTo("com.turbr00t.idm:action_download_state_broad_cast") == 0) {
                                    HashMap m9000 = rz0.m9000(intent);
                                    if (m9000 != null) {
                                        ((MainActivity) this.f7633).f17893.clear();
                                        ((MainActivity) this.f7633).f17893.putAll(m9000);
                                    } else {
                                        z = false;
                                    }
                                    ng1Var = new ng1((MainActivity) this.f7633, false, 0);
                                    ng1Var.f10241 = z;
                                } else if (action7.compareTo("com.turbr00t.idm:action_download_state_broad_cast_minimal") == 0) {
                                    HashMap m90002 = rz0.m9000(intent);
                                    if (m90002 != null) {
                                        ((MainActivity) this.f7633).f17893.clear();
                                        ((MainActivity) this.f7633).f17893.putAll(m90002);
                                        for (DownloadInfo downloadInfo4 : ((MainActivity) this.f7633).f17892.values()) {
                                            if (m90002.containsKey(Integer.valueOf(downloadInfo4.getId()))) {
                                                downloadInfo4.setState(((IntegerPair) m90002.get(Integer.valueOf(downloadInfo4.getId()))).f17888);
                                                downloadInfo4.setRetries(((IntegerPair) m90002.get(Integer.valueOf(downloadInfo4.getId()))).f17889);
                                            }
                                        }
                                    }
                                } else {
                                    if (action7.compareTo("com.turbr00t.idm:action_service_stopped") != 0) {
                                        if (action7.compareTo("com.turbr00t.idm:action_exit_app_ui") == 0) {
                                            if (intent.getBooleanExtra("extra_force", false) || !rz0.f13230.get()) {
                                                ((MainActivity) this.f7633).m10778(true, false);
                                                return;
                                            }
                                            return;
                                        }
                                        if (action7.compareTo("com.turbr00t.idm:action_service_started") == 0) {
                                            ((MainActivity) this.f7633).f17893.clear();
                                            MainActivity mainActivity = (MainActivity) this.f7633;
                                            if (mainActivity.f17930 == null) {
                                                MainActivity.m10769(mainActivity);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    boolean booleanExtra = intent.getBooleanExtra("close_app", false);
                                    MainActivity mainActivity2 = (MainActivity) this.f7633;
                                    if (booleanExtra) {
                                        mainActivity2.m10778(true, false);
                                        return;
                                    } else {
                                        mainActivity2.f17893.clear();
                                        ng1Var = new ng1((MainActivity) this.f7633, false);
                                    }
                                }
                                ((MainActivity) this.f7633).f17926.m8890();
                                return;
                            }
                            break;
                        } else {
                            break;
                        }
                        setResultCode(i2);
                        return;
                    }
                    ng1Var = new ng1((MainActivity) this.f7633, false, 0);
                    ng1Var.execute();
                    return;
                case 8:
                    String action8 = intent.getAction();
                    if (d43.m4749(action8)) {
                        return;
                    }
                    if (action8.compareTo("com.turbr00t.idm:action_check_app_running_state") != 0) {
                        if (d43.m4677(action8)) {
                            m8078 = p7.m8078();
                            y7Var = new y7(context, 13);
                        } else if (d43.m4626(action8)) {
                            m8078 = p7.m8078();
                            y7Var = new y7(context, 14);
                        } else if (action8.compareTo("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND") == 0) {
                            break;
                        } else {
                            return;
                        }
                        m8078.m8122(y7Var);
                        return;
                    }
                    break;
                    setResultCode(i2);
                    return;
                case 9:
                    if (getResultCode() == -1) {
                        ((ct1) this.f7633).f3850 = true;
                        return;
                    }
                    return;
                case 10:
                    m6204(context, intent);
                    return;
                default:
                    if (intent.getIntExtra("sender_pid", 0) != Process.myPid()) {
                        p7.m8078().m8122(new m03((k13) this.f7633, 4));
                        return;
                    }
                    return;
            }
        } catch (Throwable unused5) {
        }
    }
}
