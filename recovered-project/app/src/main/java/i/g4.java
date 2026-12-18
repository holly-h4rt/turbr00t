package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.dialog.AdblockerHelper;
import acr.browser.lightning.fragment.AdvancedSettingsFragment;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.TileInfo;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class g4 implements li1, lf, ff, ii1, rn, ge0, ki1, j62 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f5911;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5912;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5913;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f5914;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f5915;

    public /* synthetic */ g4(ImageView imageView, LightningView lightningView, EditText editText, AtomicReference atomicReference) {
        this.f5912 = 7;
        this.f5915 = imageView;
        this.f5914 = lightningView;
        this.f5913 = editText;
        this.f5911 = atomicReference;
    }

    public /* synthetic */ g4(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f5912 = i2;
        this.f5913 = obj;
        this.f5915 = obj2;
        this.f5914 = obj3;
        this.f5911 = obj4;
    }

    public /* synthetic */ g4(Object obj, Object obj2, Object obj3, Object obj4, int i2, boolean z) {
        this.f5912 = i2;
        this.f5915 = obj;
        this.f5913 = obj2;
        this.f5914 = obj3;
        this.f5911 = obj4;
    }

    @Override // i.rn
    public void onCancel() {
        View view = (View) this.f5913;
        androidx.fragment.app.f fVar = (androidx.fragment.app.f) this.f5915;
        androidx.fragment.app.d dVar = (androidx.fragment.app.d) this.f5914;
        androidx.fragment.app.z zVar = (androidx.fragment.app.z) this.f5911;
        view.clearAnimation();
        fVar.f1157.endViewTransition(view);
        dVar.m2297();
        if (FragmentManager.isLoggingEnabled(2)) {
            zVar.toString();
        }
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        xg0 j60Var;
        int i2 = this.f5912;
        Object obj = this.f5911;
        Object obj2 = this.f5914;
        Object obj3 = this.f5915;
        Object obj4 = this.f5913;
        if (i2 == 0) {
            AdblockerHelper.m1441((EditText) obj4, (Activity) obj3, (AdBlock) obj2, (ge0) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 1) {
            AdvancedSettingsFragment.m1562((AdvancedSettingsFragment) obj3, (EditText) obj4, (EditText) obj2, (ESwitch) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 5) {
            BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj4;
            int i3 = BackupRestoreActivity.f18095;
            p7.m8078().m8122(new l1(backupRestoreActivity, (cr) obj3, (ArrayList) obj2, new ei1(backupRestoreActivity).title(R.string.delete_backups).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), (af) obj, 2));
            return;
        }
        if (i2 == 6) {
            ((BrowserActivity) obj4).lambda$onExitButtonPressed$61((CheckBox) obj3, (CheckBox) obj2, (pi) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 7) {
            BrowserActivity.lambda$addPageToHomeScreen$120((ImageView) obj3, (LightningView) obj2, (EditText) obj4, (AtomicReference) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 9) {
            TileInfo tileInfo = (TileInfo) obj3;
            tileInfo.setLabel(d43.m4649((EditText) obj4));
            tileInfo.setSubtitle(d43.m4649((EditText) obj2));
            tileInfo.setIconBitmap((Bitmap) ((AtomicReference) obj).get());
            return;
        }
        if (i2 == 10) {
            j60Var = new j60((Activity) obj3, (ur2) obj4, (DownloadInfo) obj2, (lr2) obj, mi1Var);
        } else if (i2 == 12) {
            Downloader downloader = (Downloader) obj4;
            DownloadInfo downloadInfo = (DownloadInfo) obj2;
            List list = (List) obj;
            int i4 = Downloader.f17708;
            mi1 mi1Var2 = (mi1) ((AtomicReference) obj3).get();
            boolean isConnectOk = downloadInfo.isConnectOk();
            Set set = idm.internet.download.manager.a.f18045;
            if (mi1Var2 == null) {
                return;
            } else {
                j60Var = new o50(mi1Var2, downloader, downloadInfo, isConnectOk, list, mi1Var2);
            }
        } else {
            if (i2 == 14) {
                MainActivity mainActivity = (MainActivity) obj4;
                Runnable runnable = (Runnable) obj;
                int i5 = MainActivity.f17890;
                boolean isChecked = ((CheckBox) obj2).isChecked();
                ((ox0) obj3).f11373 = isChecked;
                d43.m4566(d43.f4112).m7591("idm_pref_hide_bo_message", isChecked);
                mainActivity.m10784(runnable != null);
                return;
            }
            if (i2 != 15) {
                ((PasswordManagerActivity) obj4).lambda$showEncryptedExportPasswordDialog$43((MaterialEditText) obj3, (MaterialEditText) obj2, (String) obj, mi1Var, m30Var);
                return;
            } else {
                idm.internet.download.manager.y yVar = (idm.internet.download.manager.y) obj4;
                j60Var = new idm.internet.download.manager.x(yVar, yVar.f18359.getActivity(), (MaterialEditText) obj3, (MaterialEditText) obj2, (Collection) obj, mi1Var);
            }
        }
        j60Var.execute();
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        DomainPartLimit domainPartLimit = (DomainPartLimit) this.f5913;
        String str = (String) this.f5915;
        String str2 = (String) this.f5914;
        CheckBox checkBox = (CheckBox) this.f5911;
        int i2 = DomainPartLimitActivity.f17619;
        t80.m9252().m9257().m7438(domainPartLimit != null ? domainPartLimit.getId() : 0L, str, d43.m4499(0, str2), checkBox.isChecked(), true);
    }

    @Override // i.ff
    /* renamed from: ۦۖ۠ */
    public void mo5373(String str, Integer[] numArr) {
        BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) this.f5913;
        cr crVar = (cr) this.f5915;
        mc mcVar = (mc) this.f5914;
        bf bfVar = (bf) this.f5911;
        int i2 = BackupRestoreActivity.f18095;
        if (numArr.length == 0) {
            d43.m4315(backupRestoreActivity, backupRestoreActivity.getString(R.string.no_option_selected), 1);
            return;
        }
        List asList = Arrays.asList(numArr);
        mi1 show = new ei1(backupRestoreActivity).title(R.string.restore_in_progress).content(R.string.backup_downloading).progress(false, 100).positiveText(R.string.action_cancel).cancelable(false).show();
        if (crVar.mo4054() == 0) {
            backupRestoreActivity.m10937(new lx0(mcVar.f9548), asList, str, false, show, null, bfVar);
        } else {
            backupRestoreActivity.m10952(show, R.string.backup_downloading, mcVar.f9550 <= 0);
            p7.m8078().m8122(new ke(backupRestoreActivity, crVar, mcVar, show, asList, str, bfVar, 0));
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void m5473(long j, long j2, boolean z) {
        lz2 lz2Var = (lz2) this.f5913;
        String str = (String) this.f5915;
        String str2 = (String) this.f5914;
        String str3 = (String) this.f5911;
        lz2Var.getClass();
        lz2Var.m7133(str, str2, z ? "uploadload" : "uploadprogress", 0, "", "", "", 1, 0, true, j, j2, null, str3, null);
    }

    @Override // i.j62
    /* renamed from: ۦۖۨ */
    public boolean mo4981(b01 b01Var) {
        p7 p7Var = (p7) this.f5913;
        l50 l50Var = (l50) this.f5915;
        a52 a52Var = (a52) this.f5914;
        AtomicReference atomicReference = (AtomicReference) this.f5911;
        cp1 cp1Var = (cp1) b01Var;
        p7Var.getClass();
        if (!l50Var.mo4981(cp1Var) || !cp1Var.m4047(a52Var) || p7Var.O(cp1Var)) {
            return true;
        }
        atomicReference.set(cp1Var);
        return false;
    }

    @Override // i.lf
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void mo5474(boolean z) {
        BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) this.f5913;
        Integer[] numArr = (Integer[]) this.f5915;
        String str = (String) this.f5914;
        Runnable runnable = (Runnable) this.f5911;
        int i2 = BackupRestoreActivity.f18095;
        if (!Arrays.equals(numArr, backupRestoreActivity.m10947()) || !TextUtils.equals(str, BackupRestoreActivity.m10922(backupRestoreActivity.f18117))) {
            backupRestoreActivity.m10940(runnable);
            return;
        }
        backupRestoreActivity.f18124 = z;
        try {
            if (backupRestoreActivity.m10941() && runnable != null) {
                runnable.run();
            }
        } finally {
            backupRestoreActivity.f18124 = false;
        }
    }

    @Override // i.ii1
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void mo5475(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) this.f5913;
        cr crVar = (cr) this.f5915;
        Integer[] numArr = (Integer[]) this.f5914;
        String str = (String) this.f5911;
        int i3 = BackupRestoreActivity.f18095;
        if (i2 != 0) {
            backupRestoreActivity.m10939(str, numArr);
            return;
        }
        mi1 show = new ei1(backupRestoreActivity).title(R.string.backup_in_progress).content(R.string.backup_preparing).progress(false, 100).positiveText(R.string.action_cancel).cancelable(false).show();
        backupRestoreActivity.m10952(show, R.string.backup_preparing, true);
        p7.m8078().m8122(new l1(backupRestoreActivity, crVar, numArr, str, show, 1));
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = (IDMSettingsActivity.AdvancePreferenceFragment) this.f5913;
        StringBuilder sb = (StringBuilder) this.f5915;
        AtomicInteger atomicInteger = (AtomicInteger) this.f5914;
        nx0 nx0Var = (nx0) this.f5911;
        int i3 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
        if (i2 == 3) {
            new ei1(advancePreferenceFragment.getActivity()).title(advancePreferenceFragment.getString(R.string.agent_custom)).input((CharSequence) advancePreferenceFragment.getString(R.string.title_user_agent), (CharSequence) sb.toString(), true, (hi1) new jw0(4)).inputMatchParent(true).positiveText(advancePreferenceFragment.getString(R.string.action_ok)).onPositive(new m1(atomicInteger, sb, nx0Var, 24)).dismissListener(new idm.internet.download.manager.f(sb, atomicInteger, mi1Var)).show();
        } else {
            mi1Var.dismiss();
        }
        return true;
    }
}
