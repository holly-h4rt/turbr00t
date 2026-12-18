package i;

import acr.browser.lightning.activity.ManualFilterSourceActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.activity.ObjectCrudActivity;
import acr.browser.lightning.activity.PageResourceListActivity;
import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.fragment.MediaSettingsFragment;
import acr.browser.lightning.utils.IPreferenceBinder;
import acr.browser.lightning.view.LightningWebClient;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.preference.Preference;
import android.preference.PreferenceManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.fragment.app.FragmentActivity;
import carbon.widget.CheckBox;
import carbon.widget.RadioButton;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.NotificationOptOutActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class hu0 implements li1, ix0, f62, y2, di1, gn, PopupMenu.OnMenuItemClickListener, ki1, i01, ii1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6846;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f6847;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f6848;

    public /* synthetic */ hu0(int i2, Object obj, Object obj2) {
        this.f6846 = i2;
        this.f6847 = obj;
        this.f6848 = obj2;
    }

    public /* synthetic */ hu0(MediaSettingsFragment mediaSettingsFragment, int[] iArr, String[] strArr) {
        this.f6846 = 21;
        this.f6847 = mediaSettingsFragment;
        this.f6848 = strArr;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        MyAppCompatActivity myAppCompatActivity = (MyAppCompatActivity) this.f6847;
        i01 i01Var = (i01) this.f6848;
        String str = null;
        myAppCompatActivity.setActivityResultListener(null);
        if (i2 != 153) {
            return false;
        }
        if (i3 == -1 && intent != null) {
            str = intent.getStringExtra("result");
        }
        i01Var.mo3821(str);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d1  */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Integer[], java.io.Serializable] */
    @Override // i.li1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(mi1 mi1Var, m30 m30Var) {
        xg0 g9Var;
        Activity activity;
        String string;
        String obj;
        ei1 positiveText;
        ei1 content;
        String string2;
        int length;
        int i2 = this.f6846;
        Object obj2 = this.f6848;
        Object obj3 = this.f6847;
        if (i2 != 0) {
            if (i2 == 8) {
                ((LightningWebClient) obj3).lambda$onFormResubmission$17((Message) obj2, mi1Var, m30Var);
                return;
            }
            if (i2 == 19) {
                ((ManualFilterSourceActivity) obj3).lambda$deleteRecords$9((Collection) obj2, mi1Var, m30Var);
                return;
            }
            if (i2 != 22) {
                int i3 = 0;
                if (i2 == 2) {
                    Preference preference = (Preference) obj3;
                    MaterialEditText materialEditText = (MaterialEditText) obj2;
                    int i4 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                    ox0 m4567 = d43.m4567(preference.getContext());
                    m4567.f11143 = null;
                    m4567.f11159 = null;
                    obj = materialEditText.getText() != null ? materialEditText.getText().toString() : "";
                    if (!TextUtils.isEmpty(obj)) {
                        String[] split = obj.split("(\r?\n|\t)|\\s+", -1);
                        LinkedHashSet linkedHashSet = new LinkedHashSet(split.length);
                        for (String str : split) {
                            String trim = str.trim();
                            if (trim.length() > 0) {
                                linkedHashSet.add(trim);
                            }
                        }
                        if (linkedHashSet.size() > 0) {
                            d43.m4566(preference.getContext()).m7590(preference.getKey(), TextUtils.join("\n", linkedHashSet));
                            ox0 m45672 = d43.m4567(preference.getContext());
                            m45672.f11143 = (String[]) linkedHashSet.toArray(new String[0]);
                            m45672.f11159 = null;
                            linkedHashSet.clear();
                            Context context = preference.getContext();
                            String[] strArr = d43.m4567(preference.getContext()).f11143;
                            preference.setSummary(d43.m4451(context, R.string.x_trackers, String.valueOf(strArr != null ? 0 : strArr.length)));
                            return;
                        }
                    }
                    d43.m4566(preference.getContext()).m7609(preference.getKey());
                    Context context2 = preference.getContext();
                    String[] strArr2 = d43.m4567(preference.getContext()).f11143;
                    preference.setSummary(d43.m4451(context2, R.string.x_trackers, String.valueOf(strArr2 != null ? 0 : strArr2.length)));
                    return;
                }
                if (i2 == 3) {
                    IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = (IDMSettingsActivity.TorrentPreferenceFragment) obj3;
                    Preference preference2 = (Preference) obj2;
                    int i5 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                    MaterialEditText materialEditText2 = mi1Var.f9660;
                    obj = materialEditText2 != null ? d43.m4429(materialEditText2.getText()) : "";
                    if (TextUtils.isEmpty(obj)) {
                        d43.m4567(torrentPreferenceFragment.getActivity()).m7969(null);
                        d43.m4567(torrentPreferenceFragment.getActivity()).f11348 = obj;
                        d43.m4566(d43.f4112).m7590("dturl", obj);
                        mi1Var.dismiss();
                        IPreferenceBinder.bindPreferenceSummaryToValue(preference2);
                        activity = torrentPreferenceFragment.getActivity();
                        string = torrentPreferenceFragment.getString(R.string.success_action);
                    } else if (d43.m4277(obj)) {
                        g9Var = new idm.internet.download.manager.k(torrentPreferenceFragment, mi1Var, obj, mi1Var, preference2);
                    } else {
                        positiveText = new ei1(torrentPreferenceFragment.getActivity()).title(R.string.title_error).cancelable(false).content(R.string.invalid_url).positiveText(R.string.action_ok);
                    }
                } else {
                    if (i2 == 4) {
                        ((WebView) obj3).evaluateJavascript("javascript:(function() {var m_sid_t = '';if(window.localStorage) {m_sid_t = window.localStorage.getItem('sid');}if(m_sid_t === null || m_sid_t.length == 0) {if(typeof u_sid !== 'undefined') {m_sid_t = u_sid;}}if(m_sid_t === null) {m_sid_t = '';}return m_sid_t;})();", new sy0(i3, (vy0) obj2, mi1Var));
                        return;
                    }
                    if (i2 == 15) {
                        fd1 fd1Var = (fd1) obj3;
                        RadioButton radioButton = (RadioButton) obj2;
                        MainActivity mainActivity = (MainActivity) fd1Var.f5531;
                        try {
                            new t3(fd1Var, mi1Var, new lx0(mi1Var.f9660.getText().toString().trim()), mi1Var, radioButton, 3).execute();
                            return;
                        } catch (Throwable th) {
                            content = new ei1(mainActivity).title(mainActivity.getString(R.string.title_error) + "!").content(d43.m4429(th.getMessage(), mainActivity.getString(R.string.invalid_path)));
                            string2 = mainActivity.getString(R.string.action_ok);
                        }
                    } else {
                        if (i2 == 16) {
                            MainActivity.a aVar = (MainActivity.a) obj3;
                            TextView textView = (TextView) obj2;
                            int m4499 = d43.m4499(-1, mi1Var.f9660.getText());
                            textView.setText(m4499 >= 0 ? String.valueOf(m4499) : aVar.getString(R.string.agent_default));
                            return;
                        }
                        switch (i2) {
                            case 10:
                                ((dc1) obj3).f4347.f4993.f16182.m5347((vb1) obj2);
                                return;
                            case 11:
                                MainActivity mainActivity2 = (MainActivity) obj3;
                                nx0 nx0Var = (nx0) obj2;
                                int i6 = MainActivity.f17890;
                                int m7286 = mi1Var.m7286();
                                List asList = Arrays.asList(mainActivity2.getResources().getStringArray(R.array.languages_iso_code));
                                String str2 = (m7286 < 0 || m7286 >= asList.size()) ? "en" : (String) asList.get(m7286);
                                d43.m4567(mainActivity2.getApplicationContext()).f11010 = str2;
                                nx0Var.m7590("idm_pref_language", str2);
                                mainActivity2.recreate();
                                return;
                            case 12:
                                MainActivity mainActivity3 = (MainActivity) obj3;
                                HashMap hashMap = (HashMap) obj2;
                                int i7 = MainActivity.f17890;
                                Integer[] m7287 = mi1Var.m7287();
                                if (m7287 != null && (length = m7287.length) != 0) {
                                    mi1Var.dismiss();
                                    ?? r2 = new Integer[length];
                                    while (i3 < length) {
                                        r2[i3] = (Integer) hashMap.get(m7287[i3]);
                                        i3++;
                                    }
                                    mainActivity3.startActivityForResult(new Intent(mainActivity3, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("extra_return_object", (Serializable) r2), 128);
                                    return;
                                }
                                content = new ei1(mainActivity3).title(mainActivity3.getString(R.string.title_error)).content(mainActivity3.getString(R.string.no_option_selected));
                                string2 = mainActivity3.getString(R.string.close);
                                break;
                            case 13:
                                int i8 = MainActivity.f17890;
                                boolean z = !((CheckBox) obj2).isChecked();
                                ((ox0) obj3).f11377 = z;
                                d43.m4566(d43.f4112).m7591("sbscm", z);
                                return;
                            default:
                                switch (i2) {
                                    case 24:
                                        ((PageResourceListActivity) obj3).lambda$onCreate$0((TextView) obj2, mi1Var, m30Var);
                                        return;
                                    case 25:
                                        ((PageResourceListActivity) obj3).lambda$showCosmeticInfo$8((ai) obj2, mi1Var, m30Var);
                                        return;
                                    case 26:
                                        ((PasswordManagerActivity) obj3).lambda$showPlaintextExportWarning$46((String) obj2, mi1Var, m30Var);
                                        return;
                                    default:
                                        ((PasswordManagerActivity) obj3).lambda$showImportPasswordDialog$41((MaterialEditText) obj2, mi1Var, m30Var);
                                        return;
                                }
                        }
                    }
                    positiveText = content.positiveText(string2);
                }
                positiveText.show();
                return;
            }
            activity = (NotificationOptOutActivity) obj3;
            int i9 = NotificationOptOutActivity.f17969;
            PreferenceManager.getDefaultSharedPreferences(activity.getApplicationContext()).edit().putBoolean("noo_" + ((String) obj2), true).apply();
            string = activity.getString(R.string.success_action);
            d43.m4244(activity, string, 1);
            return;
        }
        int i10 = HostsWhitelistManagement.f17835;
        g9Var = new g9((HostsWhitelistManagement) obj3, mi1Var, (Collection) obj2, mi1Var, 3);
        g9Var.execute();
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        FragmentActivity activity;
        CharSequence m4451;
        FragmentActivity activity2;
        CharSequence m44512;
        boolean lambda$onCreateSheetView$7;
        int i2 = this.f6846;
        Object obj = this.f6848;
        Object obj2 = this.f6847;
        if (i2 == 17) {
            MainActivity.a aVar = (MainActivity.a) obj2;
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
            if (menuItem.getItemId() == 1) {
                if (d43.m4371(aVar.getActivity(), spannableStringBuilder, false)) {
                    activity2 = aVar.getActivity();
                    m44512 = d43.m4451(aVar.getActivity(), R.string.x_copied_to_clipboard, aVar.getString(R.string.additional_information));
                    d43.m4244(activity2, m44512, 1);
                } else {
                    activity = aVar.getActivity();
                    m4451 = d43.m4451(aVar.getActivity(), R.string.unable_to_copy_x, aVar.getString(R.string.additional_information));
                    d43.m4315(activity, m4451, 1);
                }
            }
        } else {
            if (i2 != 18) {
                lambda$onCreateSheetView$7 = ((PreviewBottomSheet) obj2).lambda$onCreateSheetView$7((String) obj, menuItem);
                return lambda$onCreateSheetView$7;
            }
            DownloadInfo downloadInfo = (DownloadInfo) obj;
            MainActivity.a aVar2 = ((idm.internet.download.manager.c0) obj2).f18147;
            if (menuItem.getItemId() == 1) {
                aVar2.startActivity(new Intent(aVar2.getActivity(), (Class<?>) rz0.m8960(aVar2.getActivity(), false)).putExtra("reordered", true).addFlags(131072).putExtra("extra_called_from_within_app", true).setData(Uri.parse(downloadInfo.getRefererAnyForRefresh())));
            } else if (menuItem.getItemId() == 2) {
                if (d43.m4371(aVar2.getActivity().getApplicationContext(), downloadInfo.getRefererAnyForRefresh(), false)) {
                    activity2 = aVar2.getActivity();
                    m44512 = aVar2.getString(R.string.copy_page_url_clipboard_success);
                    d43.m4244(activity2, m44512, 1);
                } else {
                    activity = aVar2.getActivity();
                    m4451 = aVar2.getString(R.string.copy_page_url_clipboard_failure);
                    d43.m4315(activity, m4451, 1);
                }
            }
        }
        return true;
    }

    @Override // i.f62
    public Object run() {
        Activity activity = (Activity) this.f6847;
        activity.startActivity((Intent) this.f6848);
        activity.overridePendingTransition(0, 0);
        return Boolean.TRUE;
    }

    @Override // i.i01
    /* renamed from: ۦۖۡ */
    public void mo3821(String str) {
        ((ObjectCrudActivity) this.f6847).lambda$exportData$4((List) this.f6848, str);
    }

    @Override // i.ix0
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean mo5931(String str) {
        ((ArrayList) this.f6848).add(new lx0(((lx0) this.f6847).f9191, str));
        return false;
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        int i2 = this.f6846;
        Object obj = this.f6848;
        Object obj2 = this.f6847;
        if (i2 == 7) {
            o11 o11Var = (o11) obj;
            Activity activity = ((r11) obj2).f12653;
            new ei1(activity).title(activity.getString(R.string.sort)).items(activity.getString(R.string.date_desc), activity.getString(R.string.date_asc), activity.getString(R.string.name_desc), activity.getString(R.string.name_asc), activity.getString(R.string.size_desc), activity.getString(R.string.size_asc)).itemsCallbackSingleChoice(Math.max(o11Var.f10506, 0), new jw0(16)).positiveText(activity.getString(R.string.action_ok)).negativeText(activity.getString(R.string.action_cancel)).onPositive(new z80(o11Var, 20)).show();
        } else {
            MainActivity mainActivity = ((kd1) obj2).f8349;
            if (d43.m4371(mainActivity, TextUtils.concat(mainActivity.getString(R.string.my_app_name), "\n\n", ((TextView) obj).getText()), false)) {
                d43.m4244(mainActivity, mainActivity.getString(R.string.message_text_copied), 1);
            } else {
                d43.m4315(mainActivity, mainActivity.getString(R.string.unable_to_copy_text), 1);
            }
        }
    }

    @Override // i.gn
    /* renamed from: ۦۖ۫ */
    public Object mo5681(fn fnVar) {
        Executor executor = (Executor) this.f6847;
        vc3 vc3Var = (vc3) this.f6848;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        na1 na1Var = new na1(atomicBoolean, 0);
        n52 n52Var = fnVar.f5678;
        if (n52Var != null) {
            n52Var.addListener(na1Var, f70.f5422);
        }
        executor.execute(new z81(atomicBoolean, fnVar, vc3Var, 2));
        return "setForegroundAsync";
    }

    @Override // i.ii1
    /* renamed from: ۦۖ۬ */
    public void mo5475(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        ((PasswordManagerActivity) this.f6847).lambda$showGeneratedPasswordRecoveryListDialog$21((List) this.f6848, mi1Var, view, i2, charSequence);
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$mediaPlaybackOnMinimizeDialog$11;
        boolean lambda$showOverlaySeekStepDialog$10;
        int i3 = this.f6846;
        Object obj = this.f6848;
        Object obj2 = this.f6847;
        if (i3 != 20) {
            lambda$showOverlaySeekStepDialog$10 = ((MediaSettingsFragment) obj2).lambda$showOverlaySeekStepDialog$10(ox0.f10925, (String[]) obj, mi1Var, view, i2, charSequence);
            return lambda$showOverlaySeekStepDialog$10;
        }
        lambda$mediaPlaybackOnMinimizeDialog$11 = ((MediaSettingsFragment) obj2).lambda$mediaPlaybackOnMinimizeDialog$11((int[]) obj, mi1Var, view, i2, charSequence);
        return lambda$mediaPlaybackOnMinimizeDialog$11;
    }
}
