package i;

import acr.browser.lightning.activity.TabsManager;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.aspsine.multithreaddownload.util.Credential;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class de implements li1, ge0, z1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f4372;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f4373;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4374;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f4375;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f4376;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f4377;

    public /* synthetic */ de(TabsManager tabsManager, Intent intent, Activity activity, boolean z, AtomicReference atomicReference) {
        this.f4374 = 3;
        this.f4377 = tabsManager;
        this.f4376 = intent;
        this.f4372 = activity;
        this.f4375 = z;
        this.f4373 = atomicReference;
    }

    public /* synthetic */ de(Activity activity, Object obj, boolean z, Object obj2, Object obj3, int i2) {
        this.f4374 = i2;
        this.f4377 = activity;
        this.f4376 = obj;
        this.f4375 = z;
        this.f4372 = obj2;
        this.f4373 = obj3;
    }

    public /* synthetic */ de(Credential credential, String str, String str2, String str3, boolean z) {
        this.f4374 = 2;
        this.f4377 = credential;
        this.f4376 = str;
        this.f4372 = str2;
        this.f4373 = str3;
        this.f4375 = z;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f4374;
        Object obj = this.f4373;
        Object obj2 = this.f4372;
        Object obj3 = this.f4376;
        Object obj4 = this.f4377;
        MaterialEditText materialEditText = null;
        if (i2 == 0) {
            BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj4;
            ArrayList arrayList = (ArrayList) obj3;
            MaterialEditText materialEditText2 = (MaterialEditText) obj2;
            ff ffVar = (ff) obj;
            ArrayList arrayList2 = backupRestoreActivity.f18125;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((CheckBox) arrayList.get(i3)).isChecked()) {
                    arrayList3.add(Integer.valueOf(rz0.f13212[i3].f10205));
                }
            }
            if (arrayList3.isEmpty()) {
                d43.m4315(backupRestoreActivity, backupRestoreActivity.getString(R.string.no_option_selected), 1);
                return;
            }
            mi1Var.dismiss();
            if (!this.f4375) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((CheckBox) arrayList2.get(i4)).setChecked(arrayList3.contains(Integer.valueOf(rz0.f13212[i4].f10205)));
                }
            }
            ffVar.mo5373(materialEditText2.getVisibility() == 0 ? BackupRestoreActivity.m10922(materialEditText2) : null, (Integer[]) arrayList3.toArray(new Integer[0]));
            return;
        }
        Activity activity = (Activity) obj4;
        CustomDNSInfo customDNSInfo = (CustomDNSInfo) obj3;
        qi qiVar = new qi(2, (Runnable[]) obj2, (n9) obj);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        MaterialEditText materialEditText3 = new MaterialEditText(activity);
        materialEditText3.setSingleLine(true);
        materialEditText3.setInputType(1);
        materialEditText3.setHint(R.string.label);
        linearLayout.addView(materialEditText3, new LinearLayout.LayoutParams(-1, -2));
        MaterialEditText materialEditText4 = new MaterialEditText(activity);
        materialEditText4.setSingleLine(true);
        materialEditText4.setInputType(17);
        materialEditText4.setHint(R.string.enter_dns_server);
        linearLayout.addView(materialEditText4, new LinearLayout.LayoutParams(-1, -2));
        if (customDNSInfo.getType() == 1) {
            materialEditText = new MaterialEditText(activity);
            materialEditText.setSingleLine(true);
            materialEditText.setInputType(17);
            materialEditText.setHint(R.string.dns_tls_hostname);
            linearLayout.addView(materialEditText, new LinearLayout.LayoutParams(-1, -2));
        }
        new ei1(activity).title(R.string.add_dns_server).customView((View) linearLayout, true).showKeyboard(false).autoDismiss(false).canceledOnTouchOutside(false).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onPositive(new y30(materialEditText4, activity, customDNSInfo, this.f4375, materialEditText, materialEditText3, qiVar)).onNegative(new mw(16)).show();
    }

    @Override // i.z1
    public void onSubscribe(uj2 uj2Var) {
        ((TabsManager) this.f4377).lambda$initializeTabs$0((Intent) this.f4376, (Activity) this.f4372, this.f4375, (AtomicReference) this.f4373, (hr1) uj2Var);
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        Credential credential = (Credential) this.f4377;
        t80.m9252().m9257().m7437(credential != null ? credential.getId() : 0L, (String) this.f4376, (String) this.f4372, (String) this.f4373, this.f4375);
    }
}
