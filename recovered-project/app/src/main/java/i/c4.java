package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.activity.IncognitoActivity;
import acr.browser.lightning.adapters.ShortcutMenuStripAdapter;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.TranslateBarView;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.WebArchive;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import idm.internet.download.manager.AdblockWhitelistActivity;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.adblocker.BadFilterInfo;
import idm.internet.download.manager.userscript.UserScriptLog;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class c4 implements View.OnLongClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3550;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f3551;

    public /* synthetic */ c4(Object obj, int i2) {
        this.f3550 = i2;
        this.f3551 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00f0 A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:34:0x0080, B:36:0x008a, B:39:0x0092, B:41:0x009c, B:42:0x00a5, B:44:0x00ab, B:46:0x00b2, B:48:0x00b6, B:54:0x00cd, B:55:0x00cf, B:57:0x00d5, B:66:0x00f0, B:68:0x00fa, B:70:0x0100, B:72:0x010f, B:73:0x0108, B:76:0x0112, B:59:0x00e5, B:50:0x00c6), top: B:33:0x0080 }] */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        boolean lambda$initialize$22;
        boolean lambda$new$3;
        boolean lambda$new$2;
        boolean lambda$initWebView$0;
        int i2;
        int i3;
        boolean lambda$onCreateSheetView$9;
        boolean lambda$enableDownloadOption$35;
        boolean lambda$new$1;
        boolean lambda$init$2;
        boolean performLongClick;
        int i4 = this.f3550;
        Object obj = this.f3551;
        switch (i4) {
            case 0:
                d4 d4Var = (d4) obj;
                e4 e4Var = d4Var.f4043;
                LinkedHashMap linkedHashMap = (LinkedHashMap) e4Var.f4833;
                if (linkedHashMap.size() > 0) {
                    return false;
                }
                int adapterPosition = d4Var.getAdapterPosition();
                if (adapterPosition != -1) {
                    WebsiteSettingsInfo websiteSettingsInfo = (WebsiteSettingsInfo) e4Var.f4832.get(adapterPosition);
                    linkedHashMap.put(Long.valueOf(websiteSettingsInfo.getId()), websiteSettingsInfo);
                    e4Var.notifyDataSetChanged();
                    AdblockWhitelistActivity.m10462((AdblockWhitelistActivity) e4Var.f4830);
                    break;
                }
                break;
            case 1:
                j9 j9Var = (j9) obj;
                k9 k9Var = j9Var.f7636;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) k9Var.f8278;
                if (linkedHashMap2.size() > 0) {
                    return false;
                }
                int adapterPosition2 = j9Var.getAdapterPosition();
                if (adapterPosition2 != -1) {
                    WebArchive webArchive = (WebArchive) ((ArrayList) k9Var.f8276).get(adapterPosition2);
                    linkedHashMap2.put(Integer.valueOf(webArchive.getId()), webArchive);
                    k9Var.notifyDataSetChanged();
                    Archive.m10477((Archive) k9Var.f8277);
                    break;
                }
                break;
            case 2:
                cg cgVar = (cg) obj;
                e4 e4Var2 = cgVar.f3703;
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) e4Var2.f4833;
                if (linkedHashMap3.size() > 0) {
                    return false;
                }
                int adapterPosition3 = cgVar.getAdapterPosition();
                if (adapterPosition3 != -1) {
                    BadFilterInfo badFilterInfo = (BadFilterInfo) e4Var2.f4832.get(adapterPosition3);
                    linkedHashMap3.put(Integer.valueOf(badFilterInfo.getId()), badFilterInfo);
                    e4Var2.notifyDataSetChanged();
                    BadFiltersManagement.m10481((BadFiltersManagement) e4Var2.f4830);
                    break;
                }
                break;
            case 3:
                lambda$initialize$22 = ((BrowserActivity) obj).lambda$initialize$22(view);
                return lambda$initialize$22;
            case 4:
                lambda$new$3 = ((BrowserHistoryActivity.HistoryAdapter.ViewHolder) obj).lambda$new$3(view);
                return lambda$new$3;
            case 5:
                lambda$new$2 = ((GrabberActivity.LinkAdapter.ViewHolder) obj).lambda$new$2(view);
                return lambda$new$2;
            case 6:
                mu0 mu0Var = (mu0) obj;
                e4 e4Var3 = mu0Var.f9836;
                LinkedHashMap linkedHashMap4 = (LinkedHashMap) e4Var3.f4833;
                if (linkedHashMap4.size() > 0) {
                    return false;
                }
                int adapterPosition4 = mu0Var.getAdapterPosition();
                if (adapterPosition4 != -1) {
                    HostSource hostSource = (HostSource) e4Var3.f4832.get(adapterPosition4);
                    linkedHashMap4.put(Integer.valueOf(hostSource.getId()), hostSource);
                    e4Var3.notifyDataSetChanged();
                    HostsWhitelistManagement.m10726((HostsWhitelistManagement) e4Var3.f4830);
                    break;
                }
                break;
            case 7:
                lambda$initWebView$0 = ((LightningView) obj).lambda$initWebView$0(view);
                return lambda$initWebView$0;
            case 8:
                MainActivity mainActivity = (MainActivity) obj;
                int i5 = MainActivity.f17890;
                Context applicationContext = mainActivity.getApplicationContext();
                Context applicationContext2 = mainActivity.getApplicationContext();
                LinkedHashMap linkedHashMap5 = rz0.O;
                mainActivity.startActivityForResult(new Intent(applicationContext, (Class<?>) (d43.m4567(applicationContext2).f11156 ? acr.browser.lightning.activity.MainActivity.class : IncognitoActivity.class)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(131072), R.styleable.AppCompatTheme_windowFixedHeightMajor);
                break;
            case 9:
                idm.internet.download.manager.b2 b2Var = (idm.internet.download.manager.b2) obj;
                idm.internet.download.manager.c2 c2Var = b2Var.f18083;
                LinkedHashMap linkedHashMap6 = c2Var.f18151;
                ArrayList arrayList = c2Var.f18152;
                int adapterPosition5 = b2Var.getAdapterPosition();
                if (adapterPosition5 != -1) {
                    MainActivity.a aVar = c2Var.f18153;
                    if (adapterPosition5 < arrayList.size()) {
                        int size = linkedHashMap6.size();
                        if (size > 0) {
                            try {
                                DownloadInfo m10963 = c2Var.m10963(adapterPosition5);
                                if (!m10963.isPausingOrCancelingOrMergingOrMoving() && !m10963.isInProgress() && (size != 1 || !linkedHashMap6.containsKey(m10963.getUUID()))) {
                                    r8 = null;
                                    for (String str : linkedHashMap6.keySet()) {
                                    }
                                    int i6 = adapterPosition5 - 1;
                                    while (true) {
                                        if (i6 < 0) {
                                            i6 = -1;
                                            i2 = -1;
                                        } else if (c2Var.m10963(i6).getUUID().equals(str)) {
                                            i2 = adapterPosition5;
                                        } else {
                                            i6--;
                                        }
                                    }
                                    if (i6 == -1) {
                                        for (int i7 = adapterPosition5 + 1; i7 < arrayList.size(); i7++) {
                                            if (c2Var.m10963(i7).getUUID().equals(str)) {
                                                i2 = i7;
                                                if (adapterPosition5 != -1 && i2 != -1) {
                                                    for (i3 = adapterPosition5; i3 <= i2; i3++) {
                                                        DownloadInfo m109632 = c2Var.m10963(i3);
                                                        if (m109632.isPausingOrCancelingOrMergingOrMoving() || m109632.isInProgress()) {
                                                            linkedHashMap6.remove(m109632.getUUID());
                                                        } else {
                                                            linkedHashMap6.put(m109632.getUUID(), m109632);
                                                        }
                                                    }
                                                    linkedHashMap6.put(m10963.getUUID(), m10963);
                                                    c2Var.notifyItemRangeChanged(adapterPosition5, (i2 - adapterPosition5) + 1);
                                                    aVar.m10806(true, false);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    adapterPosition5 = i6;
                                    if (adapterPosition5 != -1) {
                                        while (i3 <= i2) {
                                        }
                                        linkedHashMap6.put(m10963.getUUID(), m10963);
                                        c2Var.notifyItemRangeChanged(adapterPosition5, (i2 - adapterPosition5) + 1);
                                        aVar.m10806(true, false);
                                    }
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                                break;
                            }
                        } else {
                            DownloadInfo m109633 = c2Var.m10963(adapterPosition5);
                            if (!m109633.isPausingOrCancelingOrMergingOrMoving()) {
                                if (m109633.isInProgress()) {
                                    aVar.m10812(m109633, false);
                                    break;
                                } else {
                                    linkedHashMap6.put(m109633.getUUID(), m109633);
                                    c2Var.notifyItemChanged(adapterPosition5);
                                    aVar.m10806(true, false);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 10:
                lambda$onCreateSheetView$9 = PreviewBottomSheet.lambda$onCreateSheetView$9((z81) obj, view);
                return lambda$onCreateSheetView$9;
            case 11:
                lambda$enableDownloadOption$35 = ((PreviewBottomSheet) obj).lambda$enableDownloadOption$35(view);
                return lambda$enableDownloadOption$35;
            case 12:
                lambda$new$1 = ((ShortcutMenuStripAdapter.ViewHolder) obj).lambda$new$1(view);
                return lambda$new$1;
            case 13:
                lambda$init$2 = ((TranslateBarView) obj).lambda$init$2(view);
                return lambda$init$2;
            case 14:
                k03 k03Var = (k03) obj;
                l03 l03Var = k03Var.f8091;
                ArrayList arrayList2 = l03Var.f8738;
                int adapterPosition6 = k03Var.getAdapterPosition();
                if (adapterPosition6 >= 0 && adapterPosition6 < arrayList2.size()) {
                    UserScriptLog userScriptLog = (UserScriptLog) arrayList2.get(adapterPosition6);
                    UserScriptLogActivity userScriptLogActivity = l03Var.f8743;
                    int i8 = UserScriptLogActivity.f18282;
                    idm.internet.download.manager.a.m10846(userScriptLogActivity, userScriptLogActivity.getString(com.turbr00t.idm.R.string.q_delete_this_record), new z81(userScriptLogActivity, k13.m6389(userScriptLogActivity.getApplicationContext()), userScriptLog, 14), true);
                    break;
                }
                break;
            default:
                performLongClick = ((View) obj).performLongClick();
                return performLongClick;
        }
        return true;
    }
}
