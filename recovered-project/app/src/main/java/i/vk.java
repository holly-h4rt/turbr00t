package i;

import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.fragment.MediaSettingsFragment;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import carbon.widget.CheckBox;
import carbon.widget.RadioButton;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vk implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ View f15275;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f15276;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ TextView f15277;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15278;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f15279;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f15280;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f15281;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ Object f15282;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f15283;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f15284;

    public /* synthetic */ vk(BrowserHistoryActivity browserHistoryActivity, RadioButton radioButton, EditText editText, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioButton radioButton5, RadioButton radioButton6, RadioButton radioButton7) {
        this.f15278 = 0;
        this.f15279 = browserHistoryActivity;
        this.f15281 = radioButton;
        this.f15282 = editText;
        this.f15280 = radioButton2;
        this.f15275 = radioButton3;
        this.f15276 = radioButton4;
        this.f15277 = radioButton5;
        this.f15283 = radioButton6;
        this.f15284 = radioButton7;
    }

    public /* synthetic */ vk(GrabberActivity grabberActivity, EditText editText, EditText editText2, MaterialBetterSpinner materialBetterSpinner, MaterialBetterSpinner materialBetterSpinner2, EditText editText3, EditText editText4, MaterialBetterSpinner materialBetterSpinner3, MaterialBetterSpinner materialBetterSpinner4) {
        this.f15278 = 2;
        this.f15279 = grabberActivity;
        this.f15282 = editText;
        this.f15281 = editText2;
        this.f15280 = materialBetterSpinner;
        this.f15275 = materialBetterSpinner2;
        this.f15276 = editText3;
        this.f15277 = editText4;
        this.f15283 = materialBetterSpinner3;
        this.f15284 = materialBetterSpinner4;
    }

    public /* synthetic */ vk(MediaSettingsFragment mediaSettingsFragment, int[] iArr, int[] iArr2, TextView textView, TextView textView2, EditText editText, EditText editText2, EditText editText3, EditText editText4) {
        this.f15278 = 4;
        this.f15279 = mediaSettingsFragment;
        this.f15281 = iArr;
        this.f15280 = iArr2;
        this.f15275 = textView;
        this.f15276 = textView2;
        this.f15282 = editText;
        this.f15277 = editText2;
        this.f15283 = editText3;
        this.f15284 = editText4;
    }

    public /* synthetic */ vk(Object obj, Object obj2, Object obj3, View view, Object obj4, TextView textView, Object obj5, Object obj6, Object obj7, int i2) {
        this.f15278 = i2;
        this.f15279 = obj;
        this.f15281 = obj2;
        this.f15280 = obj3;
        this.f15275 = view;
        this.f15276 = obj4;
        this.f15277 = textView;
        this.f15283 = obj5;
        this.f15284 = obj6;
        this.f15282 = obj7;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        xg0 b60Var;
        int i2 = this.f15278;
        Object obj = this.f15282;
        Object obj2 = this.f15284;
        Object obj3 = this.f15283;
        TextView textView = this.f15277;
        Object obj4 = this.f15276;
        View view = this.f15275;
        Object obj5 = this.f15280;
        Object obj6 = this.f15281;
        Object obj7 = this.f15279;
        if (i2 == 0) {
            ((BrowserHistoryActivity) obj7).lambda$onOptionsItemSelected$3((RadioButton) obj6, (EditText) obj, (RadioButton) obj5, (RadioButton) view, (RadioButton) obj4, (RadioButton) textView, (RadioButton) obj3, (RadioButton) obj2, mi1Var, m30Var);
            return;
        }
        if (i2 == 1) {
            CustomDNSInfo customDNSInfo = (CustomDNSInfo) obj6;
            MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) obj5;
            ESwitch eSwitch = (ESwitch) view;
            Activity activity = (Activity) obj4;
            ESwitch eSwitch2 = (ESwitch) textView;
            ESwitch eSwitch3 = (ESwitch) obj3;
            n9 n9Var = (n9) obj2;
            CustomDNSInfo customDNSInfo2 = (CustomDNSInfo) obj;
            String trim = ((MaterialBetterSpinner) obj7).getText().toString().trim();
            if (!TextUtils.isEmpty(trim)) {
                customDNSInfo.setDnsServerIpv4(CustomDNSInfo.extractAddressFromOption(trim));
            }
            String trim2 = materialBetterSpinner.getText().toString().trim();
            if (!TextUtils.isEmpty(trim2)) {
                customDNSInfo.setDnsServerIpv6(CustomDNSInfo.extractAddressFromOption(trim2));
            }
            b60Var = new b60(mi1Var, eSwitch.isChecked(), customDNSInfo, activity, eSwitch2, eSwitch3, mi1Var, n9Var, customDNSInfo2);
        } else {
            if (i2 == 2) {
                ((GrabberActivity) obj7).lambda$onOptionsItemSelected$32((EditText) obj, (EditText) obj6, (MaterialBetterSpinner) obj5, (MaterialBetterSpinner) view, (EditText) obj4, (EditText) textView, (MaterialBetterSpinner) obj3, (MaterialBetterSpinner) obj2, mi1Var, m30Var);
                return;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    ((MediaSettingsFragment) obj7).lambda$showSubtitleDisplaySettingsDialog$8((int[]) obj6, (int[]) obj5, (TextView) view, (TextView) obj4, (EditText) obj, (EditText) textView, (EditText) obj3, (EditText) obj2, mi1Var, m30Var);
                    return;
                }
                UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) obj7;
                MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) obj4;
                MaterialBetterSpinner materialBetterSpinner3 = (MaterialBetterSpinner) textView;
                MaterialBetterSpinner materialBetterSpinner4 = (MaterialBetterSpinner) obj3;
                TextView textView2 = (TextView) obj2;
                TextView textView3 = (TextView) obj;
                int i3 = UserScriptLogActivity.f18282;
                ((AtomicLong) obj6).set(0L);
                ((AtomicLong) obj5).set(0L);
                View findViewById = view.findViewById(R.id.llFocus);
                if (findViewById != null) {
                    findViewById.requestFocus();
                }
                materialBetterSpinner2.setSelectedIndexAndText(0);
                materialBetterSpinner3.setSelectedText(userScriptLogActivity.f18292);
                materialBetterSpinner4.setSelectedText(userScriptLogActivity.f18292);
                materialBetterSpinner2.dismissDropDown();
                materialBetterSpinner3.dismissDropDown();
                materialBetterSpinner4.dismissDropDown();
                materialBetterSpinner2.clearFocus();
                materialBetterSpinner3.clearFocus();
                materialBetterSpinner4.clearFocus();
                textView2.setText(R.string.select_time);
                textView3.setText(R.string.select_time);
                return;
            }
            fe1 fe1Var = (fe1) obj7;
            ae1 ae1Var = (ae1) obj6;
            DownloadInfo downloadInfo = (DownloadInfo) obj5;
            CheckBox checkBox = (CheckBox) view;
            AtomicBoolean atomicBoolean = (AtomicBoolean) obj4;
            CheckBox checkBox2 = (CheckBox) textView;
            List list = (List) obj3;
            mi1 mi1Var2 = (mi1) obj2;
            String[] strArr = (String[]) obj;
            MainActivity mainActivity = ((je1) fe1Var.f5568).f7775;
            if (mi1Var.m7286() == 0) {
                ae1Var.mo1159(mi1Var);
                return;
            }
            if (mi1Var.m7286() == 1 || mi1Var.m7286() == 2) {
                b60Var = new pb0(fe1Var, mainActivity, mi1Var, downloadInfo, checkBox, atomicBoolean, checkBox2, list, mi1Var2);
            } else {
                if (strArr.length <= 4 || mi1Var.m7286() != 3) {
                    mi1Var.dismiss();
                    mi1Var2.dismiss();
                    return;
                }
                b60Var = new ie1(fe1Var, mainActivity, downloadInfo, list, mi1Var, mi1Var2, 0);
            }
        }
        b60Var.execute();
    }
}
