package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.dialog.DataUsageDialog;
import acr.browser.lightning.utils.IPreferenceBinder;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.Intent;
import android.preference.Preference;
import android.text.TextUtils;
import android.widget.EditText;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.WebsiteDownloadLimit;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ck implements li1, y2, ge0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f3747;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f3748;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3749;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f3750;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f3751;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f3752;

    public /* synthetic */ ck(WebsiteLimit websiteLimit, String str, String str2, CheckBox checkBox, CheckBox checkBox2) {
        this.f3749 = 8;
        this.f3751 = websiteLimit;
        this.f3747 = str;
        this.f3752 = str2;
        this.f3750 = checkBox;
        this.f3748 = checkBox2;
    }

    public /* synthetic */ ck(p80 p80Var, Object obj, Object obj2, Serializable serializable, Object obj3, int i2) {
        this.f3749 = i2;
        this.f3751 = p80Var;
        this.f3752 = obj;
        this.f3750 = obj2;
        this.f3747 = serializable;
        this.f3748 = obj3;
    }

    public /* synthetic */ ck(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f3749 = i2;
        this.f3751 = obj;
        this.f3752 = obj2;
        this.f3747 = obj3;
        this.f3750 = obj4;
        this.f3748 = obj5;
    }

    public /* synthetic */ ck(Object obj, AtomicReference atomicReference, Object obj2, Serializable serializable, Object obj3, int i2) {
        this.f3749 = i2;
        this.f3751 = obj;
        this.f3750 = atomicReference;
        this.f3752 = obj2;
        this.f3747 = serializable;
        this.f3748 = obj3;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        boolean lambda$show$0;
        boolean lambda$selectStartPageTileIcon$19;
        int i4 = this.f3749;
        Object obj = this.f3748;
        Object obj2 = this.f3747;
        Object obj3 = this.f3750;
        Object obj4 = this.f3752;
        Object obj5 = this.f3751;
        if (i4 == 1) {
            lambda$show$0 = ((DataUsageDialog) obj5).lambda$show$0((AtomicReference) obj3, (EditText) obj4, (AtomicBoolean) obj2, (StringBuilder) obj, i2, i3, intent);
            return lambda$show$0;
        }
        if (i4 != 2) {
            lambda$selectStartPageTileIcon$19 = ((JSInterface) obj5).lambda$selectStartPageTileIcon$19((vw0) obj4, (Activity) obj3, (String) obj2, (LightningView) obj, i2, i3, intent);
            return lambda$selectStartPageTileIcon$19;
        }
        n9 n9Var = (n9) obj5;
        MyAppCompatActivity myAppCompatActivity = (MyAppCompatActivity) obj4;
        UserScript userScript = (UserScript) obj2;
        xz2 xz2Var = (xz2) obj3;
        Intent intent2 = (Intent) obj;
        if (i2 != 161) {
            return false;
        }
        if (i3 == -1) {
            try {
                if (n9Var == null) {
                    n1 n1Var = new n1(xz2Var, 11);
                    y13 m10991 = UserScriptPermissionActivity.m10991(intent);
                    if (m10991 != null && TextUtils.equals(userScript.getScriptId(), m10991.f16513.getScriptId())) {
                        new t3(myAppCompatActivity, myAppCompatActivity.getApplicationContext(), m10991, userScript, n1Var, 4).execute();
                    }
                } else {
                    y13 m109912 = UserScriptPermissionActivity.m10991(intent);
                    if (m109912 != null) {
                        UserScript userScript2 = m109912.f16513;
                        if (TextUtils.equals(userScript.getScriptId(), userScript2.getScriptId())) {
                            UserScriptPermissionActivity.m10992(userScript2, userScript);
                            xz2Var.m9961();
                        }
                    }
                }
            } finally {
                UserScriptPermissionActivity.m10991(intent2);
                myAppCompatActivity.setActivityResultListener(null);
            }
        }
        return true;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ei1 title;
        String string;
        lx0 lx0Var;
        int i2 = this.f3749;
        Object obj = this.f3748;
        Object obj2 = this.f3747;
        Object obj3 = this.f3752;
        Object obj4 = this.f3750;
        Object obj5 = this.f3751;
        if (i2 == 0) {
            ((BrowserActivity) obj5).lambda$addPageToHomeScreen$122((EditText) obj3, (String) obj2, (AtomicReference) obj4, (LightningView) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 3) {
            DomainPartLimitActivity domainPartLimitActivity = (DomainPartLimitActivity) obj5;
            DomainPartLimit domainPartLimit = (DomainPartLimit) obj4;
            CheckBox checkBox = (CheckBox) obj;
            int i3 = DomainPartLimitActivity.f17619;
            String m9734 = vs1.m9734((MaterialEditText) obj3);
            String obj6 = ((MaterialEditText) obj2).getText().toString();
            if (m9734.length() > 0) {
                String m4514 = d43.m4514(m9734);
                if (!d43.m4749(m4514)) {
                    mi1Var.dismiss();
                    new d60(domainPartLimitActivity, new g4(domainPartLimit, m4514, obj6, checkBox, 11)).execute();
                    return;
                }
                title = new ei1(domainPartLimitActivity).title(domainPartLimitActivity.getString(R.string.title_error) + "!");
                string = domainPartLimitActivity.getString(R.string.please_enter_valid_x, domainPartLimitActivity.getString(R.string.title_domain));
            } else {
                title = new ei1(domainPartLimitActivity).title(domainPartLimitActivity.getString(R.string.title_error) + "!");
                string = domainPartLimitActivity.getString(R.string.please_enter_valid_x, domainPartLimitActivity.getString(R.string.title_domain));
            }
            title.content(string).positiveText(domainPartLimitActivity.getString(R.string.action_ok)).show();
            return;
        }
        if (i2 == 4) {
            DownloadInfo downloadInfo = (DownloadInfo) obj3;
            AtomicReference atomicReference = (AtomicReference) obj4;
            AtomicReference atomicReference2 = (AtomicReference) obj2;
            AtomicReference atomicReference3 = (AtomicReference) obj;
            int i4 = Downloader.f17708;
            idm.internet.download.manager.a.m10855(((Downloader) obj5).getApplicationContext(), downloadInfo, true);
            if (atomicReference.get() != null) {
                ((xm) atomicReference.get()).cancel();
                atomicReference.set(null);
            }
            if (atomicReference2.get() != null) {
                ((zi0) atomicReference2.get()).m10368();
                atomicReference2.set(null);
            }
            if (atomicReference3.get() != null) {
                ((pu) atomicReference3.get()).m8258();
                atomicReference3.set(null);
            }
            if (downloadInfo.isTorrent() && d43.f4106.get() && !d43.m4749(downloadInfo.getTorrent().getTorrentFile()) && !t80.m9252().m9257().m7424(downloadInfo.getHash(), downloadInfo.getUUID())) {
                lx0Var = new lx0(downloadInfo.getTorrent().getTorrentFile());
            }
            mi1Var.dismiss();
        }
        if (i2 == 5) {
            String str = (String) obj2;
            mi1Var.dismiss();
            IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = ((idm.internet.download.manager.k) obj5).f18197;
            d43.m4567(torrentPreferenceFragment.getActivity()).m7969((String[]) ((Pair) obj3).getKey());
            d43.m4567(torrentPreferenceFragment.getActivity()).f11348 = str;
            d43.m4566(d43.f4112).m7590("dturl", str);
            ((mi1) obj4).dismiss();
            IPreferenceBinder.bindPreferenceSummaryToValue((Preference) obj);
            d43.m4244(torrentPreferenceFragment.getActivity(), torrentPreferenceFragment.getString(R.string.success_action), 1);
            return;
        }
        AtomicReference atomicReference4 = (AtomicReference) obj3;
        AtomicReference atomicReference5 = (AtomicReference) obj2;
        DownloadInfo downloadInfo2 = (DownloadInfo) obj;
        int i5 = MainActivity.f17890;
        ((AtomicBoolean) obj5).set(false);
        d43.m4364((AtomicReference) obj4);
        if (atomicReference4.get() != null) {
            ((zi0) atomicReference4.get()).m10368();
            atomicReference4.set(null);
        }
        if (atomicReference5.get() != null) {
            ((pu) atomicReference5.get()).m8258();
            atomicReference5.set(null);
        }
        if (downloadInfo2.isTorrent() && d43.f4106.get() && !d43.m4749(downloadInfo2.getTorrent().getTorrentFile()) && !t80.m9252().m9257().m7424(downloadInfo2.getHash(), downloadInfo2.getUUID())) {
            lx0Var = new lx0(downloadInfo2.getTorrent().getTorrentFile());
        }
        mi1Var.dismiss();
        lx0Var.m7000();
        mi1Var.dismiss();
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        WebsiteLimit websiteLimit = (WebsiteLimit) this.f3751;
        String str = (String) this.f3747;
        String str2 = (String) this.f3752;
        CheckBox checkBox = (CheckBox) this.f3750;
        CheckBox checkBox2 = (CheckBox) this.f3748;
        int i2 = WebsiteDownloadLimit.f18038;
        t80.m9252().m9257().m7433(new WebsiteLimit(websiteLimit != null ? websiteLimit.getId() : 0L, str, d43.m4499(0, str2), checkBox.isChecked(), checkBox2.isChecked()), true);
    }
}
