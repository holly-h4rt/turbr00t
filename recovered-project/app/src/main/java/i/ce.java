package i;

import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.fragment.DisplaySettingsFragment;
import acr.browser.lightning.fragment.PrivacySettingsFragment;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningWebClient;
import android.content.Intent;
import android.webkit.WebView;
import com.aspsine.multithreaddownload.GoogleDriveOAuthTokenInfo;
import com.aspsine.multithreaddownload.core.Pair;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ce implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f3680;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3681;

    public /* synthetic */ ce(Object obj, int i2) {
        this.f3681 = i2;
        this.f3680 = obj;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f3681;
        Object obj2 = this.f3680;
        int i3 = 1;
        switch (i2) {
            case 0:
                BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj2;
                int i4 = BackupRestoreActivity.f18095;
                d43.m4567(backupRestoreActivity.getApplicationContext()).m7836((GoogleDriveOAuthTokenInfo) obj);
                backupRestoreActivity.runOnUiThread(new fe(backupRestoreActivity, i3));
                return;
            case 1:
                ((BrowserPresenter) obj2).lambda$setupTabs$0((Intent) obj);
                return;
            case 2:
                Pair pair = (Pair) obj;
                ((AtomicReference) obj2).set(pair != null ? (String) pair.getValue() : null);
                return;
            case 3:
                DisplaySettingsFragment.m1589((DisplaySettingsFragment) obj2, (Integer) obj);
                return;
            case 4:
                IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = (IDMSettingsActivity.TorrentPreferenceFragment) obj2;
                String str = (String) obj;
                int i5 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                d43.m4566(torrentPreferenceFragment.getActivity().getApplicationContext()).m7590("ip_filter_path", str);
                torrentPreferenceFragment.findPreference("ip_filter_path").setSummary(str);
                IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) torrentPreferenceFragment.getActivity();
                iDMSettingsActivity.f17851.setBol(true);
                iDMSettingsActivity.f17851.setKey(str);
                return;
            case 5:
                d43.m4243(((WebView) obj2).getContext(), (Throwable) obj);
                return;
            case 6:
                ((JSInterface) obj2).lambda$searchAutoSuggestion$38((List) obj);
                return;
            case 7:
                ((LightningWebClient) obj2).lambda$shouldOverrideLoading$20((UserScript) obj);
                return;
            case 8:
                du2 du2Var = (du2) obj;
                new d9((kd1) obj2, (c01) du2Var.f4618, du2Var, 2).execute();
                return;
            case 9:
                MainActivity.a aVar = (MainActivity.a) obj2;
                String str2 = (String) obj;
                if (!d43.m4749(str2)) {
                    d43.m4315(aVar.getActivity(), str2, 1);
                }
                aVar.m10806(false, true);
                return;
            case 10:
                ((PrivacySettingsFragment) obj2).lambda$onPreferenceClick$1((Boolean) obj);
                return;
            default:
                int i6 = UserScriptListActivity.f18279;
                p7.m8078().m8122(new zz2((UserScriptListActivity) obj2, (UserScript) obj, -1));
                return;
        }
    }
}
