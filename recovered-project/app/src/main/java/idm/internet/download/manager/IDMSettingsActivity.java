package idm.internet.download.manager;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.AppCompatPreferenceActivity;
import acr.browser.lightning.activity.SettingsActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.utils.IPreferenceBinder;
import acr.browser.lightning.utils.ProxyUtils;
import acr.browser.lightning.utils.RecreateDownloadListEvent;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceManager;
import android.preference.PreferenceScreen;
import android.text.Html;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.ay0;
import i.ce;
import i.d43;
import i.ee0;
import i.ei1;
import i.fe0;
import i.gy0;
import i.iy0;
import i.kr2;
import i.n2;
import i.nx0;
import i.ox0;
import i.rz0;
import i.t8;
import i.ux0;
import i.vx0;
import idm.internet.download.manager.ColorSelection;
import idm.internet.download.manager.EEditTextPreference;
import idm.internet.download.manager.EListPreference;
import idm.internet.download.manager.EPreference;
import idm.internet.download.manager.ESwitchPreference;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.IDMSettingsActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntConsumer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class IDMSettingsActivity extends AppCompatPreferenceActivity {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Toolbar f17853;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f17854;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public CharSequence f17855;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final String f17843 = GeneralPreferenceFragment.class.getName();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final String f17844 = AutomationPreferenceFragment.class.getName();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final String f17849 = NotificationPreferenceFragment.class.getName();

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final String f17850 = RetryPreferenceFragment.class.getName();

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final String f17847 = ProxyPreferenceFragment.class.getName();

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final String f17845 = TorrentPreferenceFragment.class.getName();

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final String f17846 = AdvancePreferenceFragment.class.getName();

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final String f17848 = OverlayPreferenceFragment.class.getName();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f17852 = new ArrayList();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final StringPair f17851 = new StringPair();

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class AdvancePreferenceFragment extends ee0 {

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public static final /* synthetic */ int f17856 = 0;

        /* JADX WARN: Can't wrap try/catch for region: R(28:1|(1:3)|4|(1:6)(1:68)|7|(1:9)(2:59|(1:61)(2:62|(22:67|11|12|13|14|15|16|(1:18)(1:54)|19|20|21|22|23|(1:25)|26|27|(4:30|(1:39)(5:32|33|(1:35)|36|37)|38|28)|40|41|(1:43)|44|(2:46|47)(1:49))(1:66)))|10|11|12|13|14|15|16|(0)(0)|19|20|21|22|23|(0)|26|27|(1:28)|40|41|(0)|44|(0)(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x020d, code lost:
        
            r8 = r2.m10719();
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:18:0x01ae  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x020b  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0239  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0262  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x029a  */
        /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01b0  */
        /* JADX WARN: Type inference failed for: r2v11, types: [android.preference.Preference$OnPreferenceChangeListener, java.lang.Object] */
        @Override // i.ee0, android.preference.PreferenceFragment, android.app.Fragment
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onCreate(Bundle bundle) {
            int i2;
            StringBuilder sb;
            Iterator it;
            ESwitchPreference eSwitchPreference;
            Context applicationContext;
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.pref_advanced);
            Preference findPreference = findPreference("idm_pref_select_default_app_open_file_types");
            findPreference.setTitle(getString(R.string.select_default_app_to_open_x_files, "").replaceAll("\\s+", " "));
            boolean z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            findPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.qx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f12572;

                {
                    this.f12572 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    int i3 = objArr;
                    IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f12572;
                    if (i3 == 0) {
                        int i4 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                        IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) advancePreferenceFragment.getActivity();
                        e5 e5Var = new e5(6);
                        Set set = idm.internet.download.manager.a.f18045;
                        new t3(iDMSettingsActivity, iDMSettingsActivity.getActivity2(), new HashMap(5), iDMSettingsActivity, e5Var, 1).execute();
                        return false;
                    }
                    if (i3 == 1) {
                        int i5 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                        advancePreferenceFragment.startActivity(new Intent(advancePreferenceFragment.getActivity(), (Class<?>) AdblockerSourceManagementActivity.class));
                        return false;
                    }
                    int i6 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                    Activity activity = advancePreferenceFragment.getActivity();
                    idm.internet.download.manager.g gVar = new idm.internet.download.manager.g(advancePreferenceFragment);
                    Set set2 = idm.internet.download.manager.a.f18045;
                    ArrayList m9004 = rz0.m9004(activity);
                    ArrayList arrayList = new ArrayList(m9004.size());
                    Iterator it2 = m9004.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((HomeTabInfo) it2.next()).copy());
                    }
                    new ReorderableSelectableDialog(activity, arrayList, d43.m4716(activity), true, false, false, activity.getString(R.string.customize_home_tabs), new l60(m9004, activity, gVar)).show();
                    return true;
                }
            });
            Preference findPreference2 = findPreference("idm_convert_ts_files_ffmpeg_error");
            Preference findPreference3 = findPreference("idm_convert_ts_files_ffmpeg");
            final int i3 = 1;
            findPreference2.setTitle(d43.m4451(getActivity(), R.string.merge_files_as_x_audio_video_conversion_fail, ".ts"));
            final int i4 = 2;
            findPreference3.setTitle(TextUtils.concat(getString(R.string.convert_ts_files), " (", getString(R.string.note_file_conversion_subtitle_out_of_sync), ")"));
            ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference("usstdmtf");
            if (eSwitchPreference2 != null) {
                eSwitchPreference2.setTitle(d43.m4451(getActivity(), R.string.use_separate_service_to_delete_m3u8_temp_files_by_using_x, getString(R.string.remove_left_over_part_files)));
                eSwitchPreference2.m10718(d43.m4567(eSwitchPreference2.getContext()).f11025);
            }
            ESwitchPreference eSwitchPreference3 = (ESwitchPreference) findPreference("idm_pref_advance_download_method");
            eSwitchPreference3.setSummary(TextUtils.concat(d43.m4519(getString(R.string.advance_download_method_desc_full).trim(), ".").trim(), ". ", getString(R.string.advance_download_method_desc)));
            eSwitchPreference3.m10718(d43.m4567(eSwitchPreference3.getContext()).m7932());
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_timeout"));
            final nx0 m4566 = d43.m4566(getActivity().getApplicationContext());
            final Preference findPreference4 = findPreference("idm_pref_user_agent");
            String m7603 = m4566.m7603("idm_pref_user_agent", "");
            StringBuilder sb2 = d43.m4749(m7603) ? new StringBuilder() : new StringBuilder(m7603.trim());
            final AtomicInteger atomicInteger = new AtomicInteger(m4566.m7600(0, "idm_pref_user_agent_index"));
            if (atomicInteger.get() == 1) {
                i2 = R.string.agent_desktop;
            } else if (atomicInteger.get() == 2) {
                i2 = R.string.agent_mobile;
            } else {
                if (atomicInteger.get() != 3 || d43.m4749(sb2.toString())) {
                    findPreference4.setSummary(getString(R.string.agent_default));
                    atomicInteger.set(0);
                    final StringBuilder sb3 = sb2;
                    findPreference4.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: i.rx0
                        @Override // android.preference.Preference.OnPreferenceClickListener
                        public final boolean onPreferenceClick(Preference preference) {
                            int i5 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                            IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = IDMSettingsActivity.AdvancePreferenceFragment.this;
                            ei1 alwaysCallSingleChoiceCallback = new ei1(advancePreferenceFragment.getActivity()).autoDismiss(false).title(advancePreferenceFragment.getString(R.string.title_user_agent)).items(advancePreferenceFragment.getString(R.string.agent_default), advancePreferenceFragment.getString(R.string.agent_desktop), advancePreferenceFragment.getString(R.string.agent_mobile), advancePreferenceFragment.getString(R.string.agent_custom)).alwaysCallSingleChoiceCallback();
                            AtomicInteger atomicInteger2 = atomicInteger;
                            int i6 = atomicInteger2.get();
                            StringBuilder sb4 = sb3;
                            nx0 nx0Var = m4566;
                            alwaysCallSingleChoiceCallback.itemsCallbackSingleChoice(i6, new g4(advancePreferenceFragment, sb4, atomicInteger2, nx0Var, 13)).dismissListener(new idm.internet.download.manager.e(advancePreferenceFragment, atomicInteger2, findPreference4, nx0Var)).show();
                            return false;
                        }
                    });
                    findPreference("idm_pref_manage_hosts_file").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.qx0

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f12572;

                        {
                            this.f12572 = this;
                        }

                        @Override // android.preference.Preference.OnPreferenceClickListener
                        public final boolean onPreferenceClick(Preference preference) {
                            int i32 = i3;
                            IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f12572;
                            if (i32 == 0) {
                                int i42 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                                IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) advancePreferenceFragment.getActivity();
                                e5 e5Var = new e5(6);
                                Set set = idm.internet.download.manager.a.f18045;
                                new t3(iDMSettingsActivity, iDMSettingsActivity.getActivity2(), new HashMap(5), iDMSettingsActivity, e5Var, 1).execute();
                                return false;
                            }
                            if (i32 == 1) {
                                int i5 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                                advancePreferenceFragment.startActivity(new Intent(advancePreferenceFragment.getActivity(), (Class<?>) AdblockerSourceManagementActivity.class));
                                return false;
                            }
                            int i6 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                            Activity activity = advancePreferenceFragment.getActivity();
                            idm.internet.download.manager.g gVar = new idm.internet.download.manager.g(advancePreferenceFragment);
                            Set set2 = idm.internet.download.manager.a.f18045;
                            ArrayList m9004 = rz0.m9004(activity);
                            ArrayList arrayList = new ArrayList(m9004.size());
                            Iterator it2 = m9004.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((HomeTabInfo) it2.next()).copy());
                            }
                            new ReorderableSelectableDialog(activity, arrayList, d43.m4716(activity), true, false, false, activity.getString(R.string.customize_home_tabs), new l60(m9004, activity, gVar)).show();
                            return true;
                        }
                    });
                    final ESwitchPreference eSwitchPreference4 = (ESwitchPreference) findPreference("idm_pref_disable_url_handler_downloader");
                    Context applicationContext2 = getActivity().getApplicationContext();
                    boolean m10719 = eSwitchPreference4.m10719();
                    LinkedHashMap linkedHashMap = rz0.O;
                    m10719 = applicationContext2.getPackageManager().getComponentEnabledSetting(new ComponentName(applicationContext2.getPackageName(), "idm.internet.download.manager.UrlHandlerDownloader")) != 2;
                    eSwitchPreference4.m10718(m10719);
                    final PackageManager packageManager = getActivity().getApplicationContext().getPackageManager();
                    final ComponentName componentName = new ComponentName(getActivity().getPackageName(), "idm.internet.download.manager.UrlHandlerDownloader");
                    final int i5 = 0;
                    eSwitchPreference4.f17776 = new Preference.OnPreferenceClickListener(this) { // from class: i.sx0

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f13660;

                        {
                            this.f13660 = this;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
                        
                            if (r1.getComponentEnabledSetting(r0) != 2) goto L34;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
                        
                            r2.m10718(r5);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
                        
                            r5 = true;
                            r7 = r7;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:38:0x0054, code lost:
                        
                            if (r1.getComponentEnabledSetting(r0) != 2) goto L34;
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r2v0, types: [idm.internet.download.manager.ESwitchPreference] */
                        /* JADX WARN: Type inference failed for: r7v1, types: [int] */
                        /* JADX WARN: Type inference failed for: r7v10, types: [boolean] */
                        /* JADX WARN: Type inference failed for: r7v11 */
                        /* JADX WARN: Type inference failed for: r7v13 */
                        /* JADX WARN: Type inference failed for: r7v14, types: [int] */
                        /* JADX WARN: Type inference failed for: r7v18 */
                        /* JADX WARN: Type inference failed for: r7v19, types: [boolean] */
                        /* JADX WARN: Type inference failed for: r7v2 */
                        /* JADX WARN: Type inference failed for: r7v20 */
                        /* JADX WARN: Type inference failed for: r7v21 */
                        /* JADX WARN: Type inference failed for: r7v22 */
                        /* JADX WARN: Type inference failed for: r7v23 */
                        /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Throwable] */
                        /* JADX WARN: Type inference failed for: r7v5, types: [int] */
                        /* JADX WARN: Type inference failed for: r7v9 */
                        @Override // android.preference.Preference.OnPreferenceClickListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final boolean onPreferenceClick(Preference preference) {
                            boolean z2;
                            ?? r7 = i5;
                            ComponentName componentName2 = componentName;
                            PackageManager packageManager2 = packageManager;
                            ?? r2 = eSwitchPreference4;
                            IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f13660;
                            boolean z3 = false;
                            if (r7 != 0) {
                                r7 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                                try {
                                    if (r2.m10719()) {
                                        packageManager2.setComponentEnabledSetting(componentName2, 2, 1);
                                    } else {
                                        packageManager2.setComponentEnabledSetting(componentName2, 1, 1);
                                    }
                                    r7 = packageManager2.getComponentEnabledSetting(componentName2) == 2 ? 1 : 0;
                                    r2.m10718(r7);
                                } catch (Throwable th) {
                                    r7 = th;
                                    z2 = th;
                                }
                                return true;
                            }
                            r7 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                            try {
                                if (r2.m10719()) {
                                    packageManager2.setComponentEnabledSetting(componentName2, 2, 1);
                                } else {
                                    packageManager2.setComponentEnabledSetting(componentName2, 1, 1);
                                }
                                r7 = packageManager2.getComponentEnabledSetting(componentName2) == 2 ? 1 : 0;
                                r2.m10718(r7);
                            } catch (Throwable th2) {
                                r7 = th2;
                                z2 = th2;
                            }
                            return true;
                            d43.m4315(advancePreferenceFragment.getActivity().getApplicationContext(), r7.getMessage(), 1);
                            return true;
                        }
                    };
                    final ComponentName componentName2 = new ComponentName(getActivity().getPackageName(), "acr.browser.lightning.activity.BrowserLauncher");
                    final ESwitchPreference eSwitchPreference5 = (ESwitchPreference) findPreference("idm_pref_disable_url_handler_browser");
                    applicationContext = getActivity().getApplicationContext();
                    if (applicationContext.getPackageManager().getComponentEnabledSetting(new ComponentName(applicationContext.getPackageName(), "acr.browser.lightning.activity.BrowserLauncher")) == 2) {
                        z = true;
                    }
                    eSwitchPreference5.m10718(z);
                    final int i6 = 1;
                    eSwitchPreference5.f17776 = new Preference.OnPreferenceClickListener(this) { // from class: i.sx0

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f13660;

                        {
                            this.f13660 = this;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
                        
                            if (r1.getComponentEnabledSetting(r0) != 2) goto L34;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
                        
                            r2.m10718(r5);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
                        
                            r5 = true;
                            r7 = r7;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:38:0x0054, code lost:
                        
                            if (r1.getComponentEnabledSetting(r0) != 2) goto L34;
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r2v0, types: [idm.internet.download.manager.ESwitchPreference] */
                        /* JADX WARN: Type inference failed for: r7v1, types: [int] */
                        /* JADX WARN: Type inference failed for: r7v10, types: [boolean] */
                        /* JADX WARN: Type inference failed for: r7v11 */
                        /* JADX WARN: Type inference failed for: r7v13 */
                        /* JADX WARN: Type inference failed for: r7v14, types: [int] */
                        /* JADX WARN: Type inference failed for: r7v18 */
                        /* JADX WARN: Type inference failed for: r7v19, types: [boolean] */
                        /* JADX WARN: Type inference failed for: r7v2 */
                        /* JADX WARN: Type inference failed for: r7v20 */
                        /* JADX WARN: Type inference failed for: r7v21 */
                        /* JADX WARN: Type inference failed for: r7v22 */
                        /* JADX WARN: Type inference failed for: r7v23 */
                        /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Throwable] */
                        /* JADX WARN: Type inference failed for: r7v5, types: [int] */
                        /* JADX WARN: Type inference failed for: r7v9 */
                        @Override // android.preference.Preference.OnPreferenceClickListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final boolean onPreferenceClick(Preference preference) {
                            boolean z2;
                            ?? r7 = i6;
                            ComponentName componentName22 = componentName2;
                            PackageManager packageManager2 = packageManager;
                            ?? r2 = eSwitchPreference5;
                            IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f13660;
                            boolean z3 = false;
                            if (r7 != 0) {
                                r7 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                                try {
                                    if (r2.m10719()) {
                                        packageManager2.setComponentEnabledSetting(componentName22, 2, 1);
                                    } else {
                                        packageManager2.setComponentEnabledSetting(componentName22, 1, 1);
                                    }
                                    r7 = packageManager2.getComponentEnabledSetting(componentName22) == 2 ? 1 : 0;
                                    r2.m10718(r7);
                                } catch (Throwable th) {
                                    r7 = th;
                                    z2 = th;
                                }
                                return true;
                            }
                            r7 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                            try {
                                if (r2.m10719()) {
                                    packageManager2.setComponentEnabledSetting(componentName22, 2, 1);
                                } else {
                                    packageManager2.setComponentEnabledSetting(componentName22, 1, 1);
                                }
                                r7 = packageManager2.getComponentEnabledSetting(componentName22) == 2 ? 1 : 0;
                                r2.m10718(r7);
                            } catch (Throwable th2) {
                                r7 = th2;
                                z2 = th2;
                            }
                            return true;
                            d43.m4315(advancePreferenceFragment.getActivity().getApplicationContext(), r7.getMessage(), 1);
                            return true;
                        }
                    };
                    EPreference ePreference = (EPreference) findPreference("idm_pref_select_tabs");
                    ArrayList m9004 = rz0.m9004(getActivity());
                    sb = new StringBuilder();
                    it = m9004.iterator();
                    while (it.hasNext()) {
                        HomeTabInfo homeTabInfo = (HomeTabInfo) it.next();
                        if (homeTabInfo.isSelected()) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(homeTabInfo.getName(getActivity()));
                        }
                    }
                    if (sb.length() > 0) {
                        ePreference.setSummary(Html.fromHtml(getString(R.string.select_tabs_desc) + "<br />" + sb.toString()));
                    }
                    ePreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.qx0

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f12572;

                        {
                            this.f12572 = this;
                        }

                        @Override // android.preference.Preference.OnPreferenceClickListener
                        public final boolean onPreferenceClick(Preference preference) {
                            int i32 = i4;
                            IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f12572;
                            if (i32 == 0) {
                                int i42 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                                IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) advancePreferenceFragment.getActivity();
                                e5 e5Var = new e5(6);
                                Set set = idm.internet.download.manager.a.f18045;
                                new t3(iDMSettingsActivity, iDMSettingsActivity.getActivity2(), new HashMap(5), iDMSettingsActivity, e5Var, 1).execute();
                                return false;
                            }
                            if (i32 == 1) {
                                int i52 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                                advancePreferenceFragment.startActivity(new Intent(advancePreferenceFragment.getActivity(), (Class<?>) AdblockerSourceManagementActivity.class));
                                return false;
                            }
                            int i62 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                            Activity activity = advancePreferenceFragment.getActivity();
                            idm.internet.download.manager.g gVar = new idm.internet.download.manager.g(advancePreferenceFragment);
                            Set set2 = idm.internet.download.manager.a.f18045;
                            ArrayList m90042 = rz0.m9004(activity);
                            ArrayList arrayList = new ArrayList(m90042.size());
                            Iterator it2 = m90042.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((HomeTabInfo) it2.next()).copy());
                            }
                            new ReorderableSelectableDialog(activity, arrayList, d43.m4716(activity), true, false, false, activity.getString(R.string.customize_home_tabs), new l60(m90042, activity, gVar)).show();
                            return true;
                        }
                    });
                    eSwitchPreference = (ESwitchPreference) findPreference("download_diagnostics");
                    if (eSwitchPreference == null) {
                        eSwitchPreference.f17777 = new Object();
                        eSwitchPreference.m10720(getString(R.string.action_share), new n2(this, 7));
                        return;
                    }
                    return;
                }
                i2 = R.string.agent_custom;
            }
            findPreference4.setSummary(getString(i2));
            final StringBuilder sb32 = sb2;
            findPreference4.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: i.rx0
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    int i52 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                    IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = IDMSettingsActivity.AdvancePreferenceFragment.this;
                    ei1 alwaysCallSingleChoiceCallback = new ei1(advancePreferenceFragment.getActivity()).autoDismiss(false).title(advancePreferenceFragment.getString(R.string.title_user_agent)).items(advancePreferenceFragment.getString(R.string.agent_default), advancePreferenceFragment.getString(R.string.agent_desktop), advancePreferenceFragment.getString(R.string.agent_mobile), advancePreferenceFragment.getString(R.string.agent_custom)).alwaysCallSingleChoiceCallback();
                    AtomicInteger atomicInteger2 = atomicInteger;
                    int i62 = atomicInteger2.get();
                    StringBuilder sb4 = sb32;
                    nx0 nx0Var = m4566;
                    alwaysCallSingleChoiceCallback.itemsCallbackSingleChoice(i62, new g4(advancePreferenceFragment, sb4, atomicInteger2, nx0Var, 13)).dismissListener(new idm.internet.download.manager.e(advancePreferenceFragment, atomicInteger2, findPreference4, nx0Var)).show();
                    return false;
                }
            });
            findPreference("idm_pref_manage_hosts_file").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.qx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f12572;

                {
                    this.f12572 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    int i32 = i3;
                    IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f12572;
                    if (i32 == 0) {
                        int i42 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                        IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) advancePreferenceFragment.getActivity();
                        e5 e5Var = new e5(6);
                        Set set = idm.internet.download.manager.a.f18045;
                        new t3(iDMSettingsActivity, iDMSettingsActivity.getActivity2(), new HashMap(5), iDMSettingsActivity, e5Var, 1).execute();
                        return false;
                    }
                    if (i32 == 1) {
                        int i52 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                        advancePreferenceFragment.startActivity(new Intent(advancePreferenceFragment.getActivity(), (Class<?>) AdblockerSourceManagementActivity.class));
                        return false;
                    }
                    int i62 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                    Activity activity = advancePreferenceFragment.getActivity();
                    idm.internet.download.manager.g gVar = new idm.internet.download.manager.g(advancePreferenceFragment);
                    Set set2 = idm.internet.download.manager.a.f18045;
                    ArrayList m90042 = rz0.m9004(activity);
                    ArrayList arrayList = new ArrayList(m90042.size());
                    Iterator it2 = m90042.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((HomeTabInfo) it2.next()).copy());
                    }
                    new ReorderableSelectableDialog(activity, arrayList, d43.m4716(activity), true, false, false, activity.getString(R.string.customize_home_tabs), new l60(m90042, activity, gVar)).show();
                    return true;
                }
            });
            final ESwitchPreference eSwitchPreference42 = (ESwitchPreference) findPreference("idm_pref_disable_url_handler_downloader");
            Context applicationContext22 = getActivity().getApplicationContext();
            boolean m107192 = eSwitchPreference42.m10719();
            LinkedHashMap linkedHashMap2 = rz0.O;
            if (applicationContext22.getPackageManager().getComponentEnabledSetting(new ComponentName(applicationContext22.getPackageName(), "idm.internet.download.manager.UrlHandlerDownloader")) != 2) {
            }
            eSwitchPreference42.m10718(m107192);
            final PackageManager packageManager2 = getActivity().getApplicationContext().getPackageManager();
            final ComponentName componentName3 = new ComponentName(getActivity().getPackageName(), "idm.internet.download.manager.UrlHandlerDownloader");
            final int i52 = 0;
            eSwitchPreference42.f17776 = new Preference.OnPreferenceClickListener(this) { // from class: i.sx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f13660;

                {
                    this.f13660 = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
                
                    if (r1.getComponentEnabledSetting(r0) != 2) goto L34;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
                
                    r2.m10718(r5);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
                
                    r5 = true;
                    r7 = r7;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x0054, code lost:
                
                    if (r1.getComponentEnabledSetting(r0) != 2) goto L34;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v0, types: [idm.internet.download.manager.ESwitchPreference] */
                /* JADX WARN: Type inference failed for: r7v1, types: [int] */
                /* JADX WARN: Type inference failed for: r7v10, types: [boolean] */
                /* JADX WARN: Type inference failed for: r7v11 */
                /* JADX WARN: Type inference failed for: r7v13 */
                /* JADX WARN: Type inference failed for: r7v14, types: [int] */
                /* JADX WARN: Type inference failed for: r7v18 */
                /* JADX WARN: Type inference failed for: r7v19, types: [boolean] */
                /* JADX WARN: Type inference failed for: r7v2 */
                /* JADX WARN: Type inference failed for: r7v20 */
                /* JADX WARN: Type inference failed for: r7v21 */
                /* JADX WARN: Type inference failed for: r7v22 */
                /* JADX WARN: Type inference failed for: r7v23 */
                /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r7v5, types: [int] */
                /* JADX WARN: Type inference failed for: r7v9 */
                @Override // android.preference.Preference.OnPreferenceClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreferenceClick(Preference preference) {
                    boolean z2;
                    ?? r7 = i52;
                    ComponentName componentName22 = componentName3;
                    PackageManager packageManager22 = packageManager2;
                    ?? r2 = eSwitchPreference42;
                    IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f13660;
                    boolean z3 = false;
                    if (r7 != 0) {
                        r7 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                        try {
                            if (r2.m10719()) {
                                packageManager22.setComponentEnabledSetting(componentName22, 2, 1);
                            } else {
                                packageManager22.setComponentEnabledSetting(componentName22, 1, 1);
                            }
                            r7 = packageManager22.getComponentEnabledSetting(componentName22) == 2 ? 1 : 0;
                            r2.m10718(r7);
                        } catch (Throwable th) {
                            r7 = th;
                            z2 = th;
                        }
                        return true;
                    }
                    r7 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                    try {
                        if (r2.m10719()) {
                            packageManager22.setComponentEnabledSetting(componentName22, 2, 1);
                        } else {
                            packageManager22.setComponentEnabledSetting(componentName22, 1, 1);
                        }
                        r7 = packageManager22.getComponentEnabledSetting(componentName22) == 2 ? 1 : 0;
                        r2.m10718(r7);
                    } catch (Throwable th2) {
                        r7 = th2;
                        z2 = th2;
                    }
                    return true;
                    d43.m4315(advancePreferenceFragment.getActivity().getApplicationContext(), r7.getMessage(), 1);
                    return true;
                }
            };
            final ComponentName componentName22 = new ComponentName(getActivity().getPackageName(), "acr.browser.lightning.activity.BrowserLauncher");
            final ESwitchPreference eSwitchPreference52 = (ESwitchPreference) findPreference("idm_pref_disable_url_handler_browser");
            applicationContext = getActivity().getApplicationContext();
            if (applicationContext.getPackageManager().getComponentEnabledSetting(new ComponentName(applicationContext.getPackageName(), "acr.browser.lightning.activity.BrowserLauncher")) == 2) {
            }
            eSwitchPreference52.m10718(z);
            final int i62 = 1;
            eSwitchPreference52.f17776 = new Preference.OnPreferenceClickListener(this) { // from class: i.sx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f13660;

                {
                    this.f13660 = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
                
                    if (r1.getComponentEnabledSetting(r0) != 2) goto L34;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
                
                    r2.m10718(r5);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
                
                    r5 = true;
                    r7 = r7;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x0054, code lost:
                
                    if (r1.getComponentEnabledSetting(r0) != 2) goto L34;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v0, types: [idm.internet.download.manager.ESwitchPreference] */
                /* JADX WARN: Type inference failed for: r7v1, types: [int] */
                /* JADX WARN: Type inference failed for: r7v10, types: [boolean] */
                /* JADX WARN: Type inference failed for: r7v11 */
                /* JADX WARN: Type inference failed for: r7v13 */
                /* JADX WARN: Type inference failed for: r7v14, types: [int] */
                /* JADX WARN: Type inference failed for: r7v18 */
                /* JADX WARN: Type inference failed for: r7v19, types: [boolean] */
                /* JADX WARN: Type inference failed for: r7v2 */
                /* JADX WARN: Type inference failed for: r7v20 */
                /* JADX WARN: Type inference failed for: r7v21 */
                /* JADX WARN: Type inference failed for: r7v22 */
                /* JADX WARN: Type inference failed for: r7v23 */
                /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r7v5, types: [int] */
                /* JADX WARN: Type inference failed for: r7v9 */
                @Override // android.preference.Preference.OnPreferenceClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreferenceClick(Preference preference) {
                    boolean z2;
                    ?? r7 = i62;
                    ComponentName componentName222 = componentName22;
                    PackageManager packageManager22 = packageManager2;
                    ?? r2 = eSwitchPreference52;
                    IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f13660;
                    boolean z3 = false;
                    if (r7 != 0) {
                        r7 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                        try {
                            if (r2.m10719()) {
                                packageManager22.setComponentEnabledSetting(componentName222, 2, 1);
                            } else {
                                packageManager22.setComponentEnabledSetting(componentName222, 1, 1);
                            }
                            r7 = packageManager22.getComponentEnabledSetting(componentName222) == 2 ? 1 : 0;
                            r2.m10718(r7);
                        } catch (Throwable th) {
                            r7 = th;
                            z2 = th;
                        }
                        return true;
                    }
                    r7 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                    try {
                        if (r2.m10719()) {
                            packageManager22.setComponentEnabledSetting(componentName222, 2, 1);
                        } else {
                            packageManager22.setComponentEnabledSetting(componentName222, 1, 1);
                        }
                        r7 = packageManager22.getComponentEnabledSetting(componentName222) == 2 ? 1 : 0;
                        r2.m10718(r7);
                    } catch (Throwable th2) {
                        r7 = th2;
                        z2 = th2;
                    }
                    return true;
                    d43.m4315(advancePreferenceFragment.getActivity().getApplicationContext(), r7.getMessage(), 1);
                    return true;
                }
            };
            EPreference ePreference2 = (EPreference) findPreference("idm_pref_select_tabs");
            ArrayList m90042 = rz0.m9004(getActivity());
            sb = new StringBuilder();
            it = m90042.iterator();
            while (it.hasNext()) {
            }
            if (sb.length() > 0) {
            }
            ePreference2.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.qx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f12572;

                {
                    this.f12572 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    int i32 = i4;
                    IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f12572;
                    if (i32 == 0) {
                        int i42 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                        IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) advancePreferenceFragment.getActivity();
                        e5 e5Var = new e5(6);
                        Set set = idm.internet.download.manager.a.f18045;
                        new t3(iDMSettingsActivity, iDMSettingsActivity.getActivity2(), new HashMap(5), iDMSettingsActivity, e5Var, 1).execute();
                        return false;
                    }
                    if (i32 == 1) {
                        int i522 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                        advancePreferenceFragment.startActivity(new Intent(advancePreferenceFragment.getActivity(), (Class<?>) AdblockerSourceManagementActivity.class));
                        return false;
                    }
                    int i622 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                    Activity activity = advancePreferenceFragment.getActivity();
                    idm.internet.download.manager.g gVar = new idm.internet.download.manager.g(advancePreferenceFragment);
                    Set set2 = idm.internet.download.manager.a.f18045;
                    ArrayList m900422 = rz0.m9004(activity);
                    ArrayList arrayList = new ArrayList(m900422.size());
                    Iterator it2 = m900422.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((HomeTabInfo) it2.next()).copy());
                    }
                    new ReorderableSelectableDialog(activity, arrayList, d43.m4716(activity), true, false, false, activity.getString(R.string.customize_home_tabs), new l60(m900422, activity, gVar)).show();
                    return true;
                }
            });
            eSwitchPreference = (ESwitchPreference) findPreference("download_diagnostics");
            if (eSwitchPreference == null) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class AutomationPreferenceFragment extends ee0 {

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public static final /* synthetic */ int f17857 = 0;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public static CharSequence m10729(Activity activity) {
            String m7603 = d43.m4566(activity).m7603("idm_pref_move_files_download_finish_path", "");
            if (TextUtils.isEmpty(m7603) || !d43.m4566(activity).m7605("idm_pref_move_files_download_finish", false) || (!d43.m4566(activity).m7605("idm_pref_move_files_download_finish_non_torrent", true) && !d43.m4566(activity).m7605("idm_pref_move_files_download_finish_torrent", true))) {
                return activity.getString(R.string.state_disabled);
            }
            return TextUtils.concat(d43.m4451(activity, R.string.files_will_moved_to_location_x, m7603), "\n\n", activity.getString(!d43.m4566(activity).m7605("idm_pref_move_file_disable_cataloguing", d43.m4566(activity).m7605("idm_pref_disable_cataloguing", false)) ? R.string.cataloging_is_enabled_new_location : R.string.cataloging_is_disabled_new_location));
        }

        @Override // i.ee0, android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.pref_automation);
            findPreference("idm_pref_delete_links_after_days_only_finished").setOnPreferenceClickListener(new ux0(this, 0));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_delete_links_after_days"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_adfa"), HomeTabInfo.ALL_FRAG_POS);
            Preference findPreference = findPreference("idm_pref_move_files_download_finish");
            findPreference.setOnPreferenceClickListener(new fe0(1, this, findPreference));
            findPreference.setSummary(m10729(getActivity()));
            Preference findPreference2 = findPreference("switch_off_wifi_all_downloads_finish");
            Preference findPreference3 = findPreference("switch_off_wifi_all_downloads_finish_only");
            findPreference2.setTitle(TextUtils.concat(getString(R.string.switch_off_wifi_on_all_downloads_finish), " (", d43.m4327(getString(R.string.feature_not_supported_android_x, "10+")), ")"));
            findPreference3.setTitle(TextUtils.concat(getString(R.string.switch_off_wifi_on_all_downloads_finish_only), " (", d43.m4327(getString(R.string.feature_not_supported_android_x, "10+")), ")"));
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class BrowserPreferenceFragment extends ee0 {
        @Override // i.ee0, android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.pref_empty);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class GeneralPreferenceFragment extends ee0 {

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public static final /* synthetic */ int f17858 = 0;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public static void m10730(Preference preference, CharSequence[] charSequenceArr, Set set) {
            CharSequence charSequence;
            if (set == null) {
                charSequence = TextUtils.join(", ", charSequenceArr);
            } else {
                if (set.size() != 0) {
                    StringBuilder sb = new StringBuilder();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        Integer num = (Integer) it.next();
                        if (num.intValue() >= 0 && num.intValue() < charSequenceArr.length) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(charSequenceArr[num.intValue()]);
                        }
                    }
                    if (sb.length() != 0) {
                        preference.setSummary(sb);
                        return;
                    }
                }
                charSequence = "N/A";
            }
            preference.setSummary(charSequence);
        }

        @Override // android.preference.PreferenceFragment, android.app.Fragment
        public final void onActivityResult(int i2, int i3, Intent intent) {
            ox0 m4567 = d43.m4567(getActivity());
            m4567.f11018 = m4567.f11019;
            super.onActivityResult(i2, i3, intent);
        }

        /* JADX WARN: Type inference failed for: r8v15, types: [java.lang.CharSequence[], java.io.Serializable] */
        @Override // i.ee0, android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.pref_general_n);
            final Preference findPreference = findPreference("idm_pref_primary_tile");
            final Preference findPreference2 = findPreference("idm_pref_secondary_tile");
            final Preference findPreference3 = findPreference("idm_pref_tertiary_tile");
            final Preference findPreference4 = findPreference("idm_pref_quaternary_tile");
            findPreference.setTitle(getString(R.string.select_x_tile_action, getString(R.string.primary)));
            findPreference2.setTitle(getString(R.string.select_x_tile_action, getString(R.string.secondary)));
            findPreference3.setTitle(getString(R.string.select_x_tile_action, getString(R.string.third)));
            findPreference4.setTitle(getString(R.string.select_x_tile_action, getString(R.string.fourth)));
            findPreference.setSummary(a.m10844(getActivity(), d43.m4567(getActivity()).f11272));
            findPreference2.setSummary(a.m10844(getActivity(), d43.m4567(getActivity()).f11316));
            findPreference3.setSummary(a.m10844(getActivity(), d43.m4567(getActivity()).f11317));
            findPreference4.setSummary(a.m10844(getActivity(), d43.m4567(getActivity()).f11313));
            final int i2 = 0;
            findPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.wx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f15931;

                {
                    this.f15931 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    IDMSettingsActivity iDMSettingsActivity;
                    Runnable runnable;
                    int i3;
                    int i4 = i2;
                    final Preference preference2 = findPreference;
                    final IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f15931;
                    final int i5 = 3;
                    final int i6 = 1;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            final int i7 = 2;
                            if (i4 != 2) {
                                int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                iDMSettingsActivity = (IDMSettingsActivity) generalPreferenceFragment.getActivity();
                                runnable = new Runnable() { // from class: i.cy0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Activity activity;
                                        int i9;
                                        int i10 = i7;
                                        Preference preference3 = preference2;
                                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                        if (i10 == 0) {
                                            int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i9 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                        } else if (i10 == 1) {
                                            int i12 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i9 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                        } else if (i10 != 2) {
                                            int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i9 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                        } else {
                                            int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i9 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                        }
                                        preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i9));
                                    }
                                };
                                i3 = 6;
                            } else {
                                int i9 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                idm.internet.download.manager.a.m10889((IDMSettingsActivity) generalPreferenceFragment.getActivity(), 5, new Runnable() { // from class: i.cy0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Activity activity;
                                        int i92;
                                        int i10 = i5;
                                        Preference preference3 = preference2;
                                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                        if (i10 == 0) {
                                            int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                        } else if (i10 == 1) {
                                            int i12 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                        } else if (i10 != 2) {
                                            int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                        } else {
                                            int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                        }
                                        preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                    }
                                });
                            }
                        } else {
                            int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            iDMSettingsActivity = (IDMSettingsActivity) generalPreferenceFragment.getActivity();
                            runnable = new Runnable() { // from class: i.cy0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Activity activity;
                                    int i92;
                                    int i102 = i6;
                                    Preference preference3 = preference2;
                                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                    if (i102 == 0) {
                                        int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                    } else if (i102 == 1) {
                                        int i12 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                    } else if (i102 != 2) {
                                        int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                    } else {
                                        int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                    }
                                    preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                }
                            };
                            i3 = 4;
                        }
                        idm.internet.download.manager.a.m10889(iDMSettingsActivity, i3, runnable);
                    } else {
                        int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        final int i12 = 0;
                        idm.internet.download.manager.a.m10889((IDMSettingsActivity) generalPreferenceFragment.getActivity(), 3, new Runnable() { // from class: i.cy0
                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity activity;
                                int i92;
                                int i102 = i12;
                                Preference preference3 = preference2;
                                IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                if (i102 == 0) {
                                    int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                } else if (i102 == 1) {
                                    int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                } else if (i102 != 2) {
                                    int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                } else {
                                    int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                }
                                preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                            }
                        });
                    }
                    return true;
                }
            });
            final int i3 = 1;
            findPreference2.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.wx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f15931;

                {
                    this.f15931 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    IDMSettingsActivity iDMSettingsActivity;
                    Runnable runnable;
                    int i32;
                    int i4 = i3;
                    final Preference preference2 = findPreference2;
                    final IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f15931;
                    final int i5 = 3;
                    final int i6 = 1;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            final int i7 = 2;
                            if (i4 != 2) {
                                int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                iDMSettingsActivity = (IDMSettingsActivity) generalPreferenceFragment.getActivity();
                                runnable = new Runnable() { // from class: i.cy0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Activity activity;
                                        int i92;
                                        int i102 = i7;
                                        Preference preference3 = preference2;
                                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                        if (i102 == 0) {
                                            int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                        } else if (i102 == 1) {
                                            int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                        } else if (i102 != 2) {
                                            int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                        } else {
                                            int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                        }
                                        preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                    }
                                };
                                i32 = 6;
                            } else {
                                int i9 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                idm.internet.download.manager.a.m10889((IDMSettingsActivity) generalPreferenceFragment.getActivity(), 5, new Runnable() { // from class: i.cy0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Activity activity;
                                        int i92;
                                        int i102 = i5;
                                        Preference preference3 = preference2;
                                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                        if (i102 == 0) {
                                            int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                        } else if (i102 == 1) {
                                            int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                        } else if (i102 != 2) {
                                            int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                        } else {
                                            int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                        }
                                        preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                    }
                                });
                            }
                        } else {
                            int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            iDMSettingsActivity = (IDMSettingsActivity) generalPreferenceFragment.getActivity();
                            runnable = new Runnable() { // from class: i.cy0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Activity activity;
                                    int i92;
                                    int i102 = i6;
                                    Preference preference3 = preference2;
                                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                    if (i102 == 0) {
                                        int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                    } else if (i102 == 1) {
                                        int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                    } else if (i102 != 2) {
                                        int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                    } else {
                                        int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                    }
                                    preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                }
                            };
                            i32 = 4;
                        }
                        idm.internet.download.manager.a.m10889(iDMSettingsActivity, i32, runnable);
                    } else {
                        int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        final int i12 = 0;
                        idm.internet.download.manager.a.m10889((IDMSettingsActivity) generalPreferenceFragment.getActivity(), 3, new Runnable() { // from class: i.cy0
                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity activity;
                                int i92;
                                int i102 = i12;
                                Preference preference3 = preference2;
                                IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                if (i102 == 0) {
                                    int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                } else if (i102 == 1) {
                                    int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                } else if (i102 != 2) {
                                    int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                } else {
                                    int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                }
                                preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                            }
                        });
                    }
                    return true;
                }
            });
            final int i4 = 2;
            findPreference3.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.wx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f15931;

                {
                    this.f15931 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    IDMSettingsActivity iDMSettingsActivity;
                    Runnable runnable;
                    int i32;
                    int i42 = i4;
                    final Preference preference2 = findPreference3;
                    final IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f15931;
                    final int i5 = 3;
                    final int i6 = 1;
                    if (i42 != 0) {
                        if (i42 != 1) {
                            final int i7 = 2;
                            if (i42 != 2) {
                                int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                iDMSettingsActivity = (IDMSettingsActivity) generalPreferenceFragment.getActivity();
                                runnable = new Runnable() { // from class: i.cy0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Activity activity;
                                        int i92;
                                        int i102 = i7;
                                        Preference preference3 = preference2;
                                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                        if (i102 == 0) {
                                            int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                        } else if (i102 == 1) {
                                            int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                        } else if (i102 != 2) {
                                            int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                        } else {
                                            int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                        }
                                        preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                    }
                                };
                                i32 = 6;
                            } else {
                                int i9 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                idm.internet.download.manager.a.m10889((IDMSettingsActivity) generalPreferenceFragment.getActivity(), 5, new Runnable() { // from class: i.cy0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Activity activity;
                                        int i92;
                                        int i102 = i5;
                                        Preference preference3 = preference2;
                                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                        if (i102 == 0) {
                                            int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                        } else if (i102 == 1) {
                                            int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                        } else if (i102 != 2) {
                                            int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                        } else {
                                            int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                        }
                                        preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                    }
                                });
                            }
                        } else {
                            int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            iDMSettingsActivity = (IDMSettingsActivity) generalPreferenceFragment.getActivity();
                            runnable = new Runnable() { // from class: i.cy0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Activity activity;
                                    int i92;
                                    int i102 = i6;
                                    Preference preference3 = preference2;
                                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                    if (i102 == 0) {
                                        int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                    } else if (i102 == 1) {
                                        int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                    } else if (i102 != 2) {
                                        int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                    } else {
                                        int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                    }
                                    preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                }
                            };
                            i32 = 4;
                        }
                        idm.internet.download.manager.a.m10889(iDMSettingsActivity, i32, runnable);
                    } else {
                        int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        final int i12 = 0;
                        idm.internet.download.manager.a.m10889((IDMSettingsActivity) generalPreferenceFragment.getActivity(), 3, new Runnable() { // from class: i.cy0
                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity activity;
                                int i92;
                                int i102 = i12;
                                Preference preference3 = preference2;
                                IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                if (i102 == 0) {
                                    int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                } else if (i102 == 1) {
                                    int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                } else if (i102 != 2) {
                                    int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                } else {
                                    int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                }
                                preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                            }
                        });
                    }
                    return true;
                }
            });
            final int i5 = 3;
            findPreference4.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.wx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f15931;

                {
                    this.f15931 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    IDMSettingsActivity iDMSettingsActivity;
                    Runnable runnable;
                    int i32;
                    int i42 = i5;
                    final Preference preference2 = findPreference4;
                    final IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f15931;
                    final int i52 = 3;
                    final int i6 = 1;
                    if (i42 != 0) {
                        if (i42 != 1) {
                            final int i7 = 2;
                            if (i42 != 2) {
                                int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                iDMSettingsActivity = (IDMSettingsActivity) generalPreferenceFragment.getActivity();
                                runnable = new Runnable() { // from class: i.cy0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Activity activity;
                                        int i92;
                                        int i102 = i7;
                                        Preference preference3 = preference2;
                                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                        if (i102 == 0) {
                                            int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                        } else if (i102 == 1) {
                                            int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                        } else if (i102 != 2) {
                                            int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                        } else {
                                            int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                        }
                                        preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                    }
                                };
                                i32 = 6;
                            } else {
                                int i9 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                idm.internet.download.manager.a.m10889((IDMSettingsActivity) generalPreferenceFragment.getActivity(), 5, new Runnable() { // from class: i.cy0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Activity activity;
                                        int i92;
                                        int i102 = i52;
                                        Preference preference3 = preference2;
                                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                        if (i102 == 0) {
                                            int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                        } else if (i102 == 1) {
                                            int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                        } else if (i102 != 2) {
                                            int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                        } else {
                                            int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                            activity = generalPreferenceFragment2.getActivity();
                                            i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                        }
                                        preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                    }
                                });
                            }
                        } else {
                            int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            iDMSettingsActivity = (IDMSettingsActivity) generalPreferenceFragment.getActivity();
                            runnable = new Runnable() { // from class: i.cy0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Activity activity;
                                    int i92;
                                    int i102 = i6;
                                    Preference preference3 = preference2;
                                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                    if (i102 == 0) {
                                        int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                    } else if (i102 == 1) {
                                        int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                    } else if (i102 != 2) {
                                        int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                    } else {
                                        int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                        activity = generalPreferenceFragment2.getActivity();
                                        i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                    }
                                    preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                                }
                            };
                            i32 = 4;
                        }
                        idm.internet.download.manager.a.m10889(iDMSettingsActivity, i32, runnable);
                    } else {
                        int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        final int i12 = 0;
                        idm.internet.download.manager.a.m10889((IDMSettingsActivity) generalPreferenceFragment.getActivity(), 3, new Runnable() { // from class: i.cy0
                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity activity;
                                int i92;
                                int i102 = i12;
                                Preference preference3 = preference2;
                                IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment2 = generalPreferenceFragment;
                                if (i102 == 0) {
                                    int i112 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11272;
                                } else if (i102 == 1) {
                                    int i122 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11316;
                                } else if (i102 != 2) {
                                    int i13 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11317;
                                } else {
                                    int i14 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    activity = generalPreferenceFragment2.getActivity();
                                    i92 = d43.m4567(generalPreferenceFragment2.getActivity()).f11313;
                                }
                                preference3.setSummary(idm.internet.download.manager.a.m10844(activity, i92));
                            }
                        });
                    }
                    return true;
                }
            });
            EListPreference eListPreference = (EListPreference) findPreference("idm_pref_customize_progress_bar");
            eListPreference.setEntries(new CharSequence[]{getString(R.string.display_progress_2).replace("%%", "%"), TextUtils.concat(getString(R.string.display_progress_1), " (", d43.m4327(getString(R.string.dynamic)), ")"), TextUtils.concat(getString(R.string.display_progress_1), " (", d43.m4327(getString(R.string.fixed)), ")"), TextUtils.concat(getString(R.string.display_progress_x, "% + MB / MB"), " (", d43.m4327(getString(R.string.dynamic)), ")"), TextUtils.concat(getString(R.string.display_progress_x, "% + MB / MB"), " (", d43.m4327(getString(R.string.fixed)), ")")});
            eListPreference.setEntryValues(new String[]{"0", HomeTabInfo.ALL_FRAG_POS, HomeTabInfo.DOWNLOADING_FRAG_POS, HomeTabInfo.ACTIVE_FRAG_POS, HomeTabInfo.INACTIVE_FRAG_POS});
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_show_persistent_notification"), false);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_disable_animations"), false);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("sdusbps"), false);
            IPreferenceBinder.bindPreferenceSummaryToValue(eListPreference);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_dvlc"), "0");
            ListPreference listPreference = (ListPreference) findPreference("idm_pref_language");
            int findIndexOfValue = listPreference.findIndexOfValue(listPreference.getValue());
            final String str = d43.m4567(getActivity().getApplicationContext()).f11010;
            listPreference.setSummary(findIndexOfValue >= 0 ? listPreference.getEntries()[findIndexOfValue] : null);
            listPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: i.ey0
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    int i6 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                    if (obj != null) {
                        String obj2 = obj.toString();
                        ListPreference listPreference2 = (ListPreference) preference;
                        int findIndexOfValue2 = listPreference2.findIndexOfValue(obj2);
                        preference.setSummary(findIndexOfValue2 >= 0 ? listPreference2.getEntries()[findIndexOfValue2] : null);
                        if (!obj2.equals(str)) {
                            d43.m4566(preference.getContext()).m7590(preference.getKey(), obj2);
                            d43.m4561(preference.getContext(), true);
                            rz0.m9053(IDMSettingsActivity.GeneralPreferenceFragment.this.getActivity().getApplicationContext());
                        }
                    }
                    return true;
                }
            });
            Preference findPreference5 = findPreference("app_icon");
            int m9241 = t8.m9241(getActivity());
            int[] iArr = t8.f13853;
            if (!t8.m9240(m9241)) {
                m9241 = 0;
            }
            findPreference5.setSummary(iArr[m9241]);
            findPreference5.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.xx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f16435;

                {
                    this.f16435 = this;
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [i.dy0] */
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(final Preference preference) {
                    int i6 = i2;
                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f16435;
                    if (i6 != 0) {
                        int i7 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        try {
                            HashSet hashSet = new HashSet();
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(generalPreferenceFragment.getActivity());
                            for (String str2 : defaultSharedPreferences.getAll().keySet()) {
                                if (str2.startsWith("noo_")) {
                                    hashSet.add(str2);
                                }
                            }
                            if (hashSet.size() > 0) {
                                SharedPreferences.Editor edit = defaultSharedPreferences.edit();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    edit.remove((String) it.next());
                                }
                                edit.apply();
                                hashSet.clear();
                            }
                            d43.m4244(generalPreferenceFragment.getActivity(), generalPreferenceFragment.getString(R.string.success_action), 1);
                        } catch (Throwable th) {
                            d43.m4315(generalPreferenceFragment.getActivity(), th.getMessage(), 1);
                        }
                    } else {
                        int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        Activity activity = generalPreferenceFragment.getActivity();
                        if (activity != null) {
                            idm.internet.download.manager.a.m10870(activity, new IntConsumer() { // from class: i.dy0
                                @Override // java.util.function.IntConsumer
                                public final void accept(int i9) {
                                    int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    int[] iArr2 = t8.f13853;
                                    if (!t8.m9240(i9)) {
                                        i9 = 0;
                                    }
                                    preference.setSummary(iArr2[i9]);
                                }
                            });
                        }
                    }
                    return true;
                }
            });
            ListPreference listPreference2 = (ListPreference) findPreference("idm_pref_theme");
            int findIndexOfValue2 = listPreference2.findIndexOfValue(listPreference2.getValue());
            final int i6 = d43.m4567(getActivity().getApplicationContext()).f11017;
            listPreference2.setSummary(findIndexOfValue2 >= 0 ? listPreference2.getEntries()[findIndexOfValue2] : null);
            listPreference2.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: i.yx0
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    int i7 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                    if (obj != null) {
                        String obj2 = obj.toString();
                        ListPreference listPreference3 = (ListPreference) preference;
                        int findIndexOfValue3 = listPreference3.findIndexOfValue(obj2);
                        preference.setSummary(findIndexOfValue3 >= 0 ? listPreference3.getEntries()[findIndexOfValue3] : null);
                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = IDMSettingsActivity.GeneralPreferenceFragment.this;
                        boolean m7978 = d43.m4567(generalPreferenceFragment.getActivity()).m7978(generalPreferenceFragment.getActivity(), new zf(d43.m4576("idm_pref_theme", "folsystm", obj2, d43.m4566(generalPreferenceFragment.getActivity()).m7603("folsystm", ""))));
                        if (findIndexOfValue3 == 2 || findIndexOfValue3 == 3) {
                            generalPreferenceFragment.startActivityForResult(new Intent(generalPreferenceFragment.getActivity().getApplicationContext(), (Class<?>) ColorSelection.class).putExtra("show", i6 != findIndexOfValue3).putExtra("dark", findIndexOfValue3 == 3).putExtra("name", preference.getSummary()), 157);
                        } else if (m7978) {
                            rz0.m9053(generalPreferenceFragment.getActivity().getApplicationContext());
                        }
                    }
                    return true;
                }
            });
            ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference("folsystm");
            eSwitchPreference.setSummary(d43.m4451(getActivity(), R.string.follow_system_theme_desc, getString(R.string.theme_light), getString(R.string.theme_dark), getString(R.string.theme_light), getString(R.string.theme_dark), getString(R.string.theme_light_custom), getString(R.string.theme_dark_custom), getString(R.string.theme_light_custom), getString(R.string.theme_dark_custom)));
            eSwitchPreference.f17777 = new Preference.OnPreferenceChangeListener(this) { // from class: i.zx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f17511;

                {
                    this.f17511 = this;
                }

                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    Activity activity;
                    RecreateDownloadListEvent recreateDownloadListEvent;
                    int i7 = i2;
                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f17511;
                    if (i7 != 0) {
                        if (i7 == 1) {
                            int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        } else if (i7 != 2) {
                            int i9 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        } else {
                            int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        }
                        rz0.m9086(activity, recreateDownloadListEvent);
                    } else {
                        int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        if (obj != null) {
                            if (d43.m4567(generalPreferenceFragment.getActivity()).m7978(generalPreferenceFragment.getActivity(), new zf(d43.m4576("idm_pref_theme", "folsystm", d43.m4566(generalPreferenceFragment.getActivity()).m7603("idm_pref_theme", ""), obj.toString())))) {
                                rz0.m9053(generalPreferenceFragment.getActivity().getApplicationContext());
                            }
                        }
                    }
                    return true;
                }
            };
            final ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference("idm_pref_smart_download");
            final Preference findPreference6 = findPreference("idm_pref_smart_download_exclude_extensions");
            final ESwitchPreference eSwitchPreference3 = (ESwitchPreference) findPreference("idm_pref_smart_download_all");
            findPreference6.setEnabled(eSwitchPreference2.m10719() && !eSwitchPreference3.m10719());
            eSwitchPreference3.f17777 = new ay0(findPreference6, eSwitchPreference2, eSwitchPreference3);
            eSwitchPreference2.f17777 = new Preference.OnPreferenceChangeListener() { // from class: i.by0
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    int i7 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                    if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                        rz0.m9064(IDMSettingsActivity.GeneralPreferenceFragment.this.getActivity());
                    }
                    findPreference6.setEnabled(eSwitchPreference2.m10719() && !eSwitchPreference3.m10719());
                    return false;
                }
            };
            findPreference("reset_all_notification_opt_outs").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.xx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f16435;

                {
                    this.f16435 = this;
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [i.dy0] */
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(final Preference preference) {
                    int i62 = i3;
                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f16435;
                    if (i62 != 0) {
                        int i7 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        try {
                            HashSet hashSet = new HashSet();
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(generalPreferenceFragment.getActivity());
                            for (String str2 : defaultSharedPreferences.getAll().keySet()) {
                                if (str2.startsWith("noo_")) {
                                    hashSet.add(str2);
                                }
                            }
                            if (hashSet.size() > 0) {
                                SharedPreferences.Editor edit = defaultSharedPreferences.edit();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    edit.remove((String) it.next());
                                }
                                edit.apply();
                                hashSet.clear();
                            }
                            d43.m4244(generalPreferenceFragment.getActivity(), generalPreferenceFragment.getString(R.string.success_action), 1);
                        } catch (Throwable th) {
                            d43.m4315(generalPreferenceFragment.getActivity(), th.getMessage(), 1);
                        }
                    } else {
                        int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        Activity activity = generalPreferenceFragment.getActivity();
                        if (activity != null) {
                            idm.internet.download.manager.a.m10870(activity, new IntConsumer() { // from class: i.dy0
                                @Override // java.util.function.IntConsumer
                                public final void accept(int i9) {
                                    int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                                    int[] iArr2 = t8.f13853;
                                    if (!t8.m9240(i9)) {
                                        i9 = 0;
                                    }
                                    preference.setSummary(iArr2[i9]);
                                }
                            });
                        }
                    }
                    return true;
                }
            });
            Preference findPreference7 = findPreference("seactioncond");
            ?? r8 = {d43.m4519(getString(R.string.download_exists), "!"), getString(R.string.note_download_link_exists_but_file_doesnt_exist), d43.m4519(getString(R.string.file_exists), "!")};
            m10730(findPreference7, r8, d43.m4567(getActivity()).f11298);
            findPreference7.setOnPreferenceClickListener(new i.p1(this, findPreference7, r8, i3));
            findPreference("idm_pref_download_progress_height").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener(this) { // from class: i.zx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f17511;

                {
                    this.f17511 = this;
                }

                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    Activity activity;
                    RecreateDownloadListEvent recreateDownloadListEvent;
                    int i7 = i3;
                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f17511;
                    if (i7 != 0) {
                        if (i7 == 1) {
                            int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        } else if (i7 != 2) {
                            int i9 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        } else {
                            int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        }
                        rz0.m9086(activity, recreateDownloadListEvent);
                    } else {
                        int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        if (obj != null) {
                            if (d43.m4567(generalPreferenceFragment.getActivity()).m7978(generalPreferenceFragment.getActivity(), new zf(d43.m4576("idm_pref_theme", "folsystm", d43.m4566(generalPreferenceFragment.getActivity()).m7603("idm_pref_theme", ""), obj.toString())))) {
                                rz0.m9053(generalPreferenceFragment.getActivity().getApplicationContext());
                            }
                        }
                    }
                    return true;
                }
            });
            findPreference("show_full_name_progress_bar").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener(this) { // from class: i.zx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f17511;

                {
                    this.f17511 = this;
                }

                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    Activity activity;
                    RecreateDownloadListEvent recreateDownloadListEvent;
                    int i7 = i4;
                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f17511;
                    if (i7 != 0) {
                        if (i7 == 1) {
                            int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        } else if (i7 != 2) {
                            int i9 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        } else {
                            int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        }
                        rz0.m9086(activity, recreateDownloadListEvent);
                    } else {
                        int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        if (obj != null) {
                            if (d43.m4567(generalPreferenceFragment.getActivity()).m7978(generalPreferenceFragment.getActivity(), new zf(d43.m4576("idm_pref_theme", "folsystm", d43.m4566(generalPreferenceFragment.getActivity()).m7603("idm_pref_theme", ""), obj.toString())))) {
                                rz0.m9053(generalPreferenceFragment.getActivity().getApplicationContext());
                            }
                        }
                    }
                    return true;
                }
            });
            findPreference("idm_pref_download_progress_bottom").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener(this) { // from class: i.zx0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.GeneralPreferenceFragment f17511;

                {
                    this.f17511 = this;
                }

                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    Activity activity;
                    RecreateDownloadListEvent recreateDownloadListEvent;
                    int i7 = i5;
                    IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = this.f17511;
                    if (i7 != 0) {
                        if (i7 == 1) {
                            int i8 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        } else if (i7 != 2) {
                            int i9 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        } else {
                            int i10 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                            activity = generalPreferenceFragment.getActivity();
                            recreateDownloadListEvent = new RecreateDownloadListEvent();
                        }
                        rz0.m9086(activity, recreateDownloadListEvent);
                    } else {
                        int i11 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        if (obj != null) {
                            if (d43.m4567(generalPreferenceFragment.getActivity()).m7978(generalPreferenceFragment.getActivity(), new zf(d43.m4576("idm_pref_theme", "folsystm", d43.m4566(generalPreferenceFragment.getActivity()).m7603("idm_pref_theme", ""), obj.toString())))) {
                                rz0.m9053(generalPreferenceFragment.getActivity().getApplicationContext());
                            }
                        }
                    }
                    return true;
                }
            });
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class NotificationPreferenceFragment extends ee0 {

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public static final /* synthetic */ int f17859 = 0;

        @Override // i.ee0, android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.pref_notification);
            findPreference("idm_pref_notifications").setOnPreferenceClickListener(new ux0(this, 1));
            Preference findPreference = findPreference("idm_pref_close_app_on_exit_click");
            findPreference.setTitle(d43.m4451(findPreference.getContext(), R.string.close_app_on_exit_click_in_notification, getString(R.string.exit)));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_notifications"), true);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("hide_dn_lock_sc"), false);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_show_progressbar_notification"), true);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_show_action_buttons_notification"), true);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_vibrate_options"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_sound_options"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_sound_ringtone_start"), "");
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_sound_ringtone_error"), "content://settings/system/notification_sound");
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_sound_ringtone_complete"), "content://settings/system/notification_sound");
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_sound_ringtone_complete_all"), "content://settings/system/notification_sound");
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class OverlayPreferenceFragment extends ee0 {

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public static final /* synthetic */ int f17860 = 0;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.String[], java.io.Serializable] */
        @Override // i.ee0, android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            String str;
            int length;
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.pref_overlay);
            DisplayMetrics m4518 = d43.m4518(getActivity().getApplicationContext());
            SeekPreference seekPreference = (SeekPreference) findPreference("idm_pref_window_width_overlay");
            SeekPreference seekPreference2 = (SeekPreference) findPreference("idm_pref_window_height_overlay");
            SeekPreference seekPreference3 = (SeekPreference) findPreference("idm_pref_horizontal_offset_overlay");
            SeekPreference seekPreference4 = (SeekPreference) findPreference("idm_pref_vertical_offset_overlay");
            int i2 = 4;
            int i3 = m4518.widthPixels / 4;
            seekPreference.f17996 = i3;
            int i4 = m4518.heightPixels / 4;
            seekPreference2.f17996 = i4;
            seekPreference3.f17996 = i3;
            seekPreference4.f17996 = i4;
            final ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference("idm_pref_show_window_overlay");
            final ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference("idm_pref_combine_notifications_overlay");
            final EPreference ePreference = (EPreference) findPreference("idm_pref_information_shown_window_overlay");
            final int i5 = 1;
            final int i6 = 0;
            ePreference.setEnabled(eSwitchPreference.m10719() && !eSwitchPreference2.m10719());
            eSwitchPreference2.f17777 = new Preference.OnPreferenceChangeListener() { // from class: i.fy0
                /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
                
                    if (r4.m10719() == false) goto L13;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
                
                    if (r4.m10719() == false) goto L13;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
                
                    r3 = true;
                 */
                @Override // android.preference.Preference.OnPreferenceChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    boolean z;
                    int i7 = i6;
                    ESwitchPreference eSwitchPreference3 = eSwitchPreference2;
                    ESwitchPreference eSwitchPreference4 = eSwitchPreference;
                    EPreference ePreference2 = ePreference;
                    if (i7 != 0) {
                        int i8 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
                        if (eSwitchPreference4.m10719()) {
                        }
                        z = false;
                    } else {
                        int i9 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
                        if (eSwitchPreference4.m10719()) {
                        }
                        z = false;
                    }
                    ePreference2.setEnabled(z);
                    return false;
                }
            };
            eSwitchPreference.f17777 = new Preference.OnPreferenceChangeListener() { // from class: i.fy0
                /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
                
                    if (r4.m10719() == false) goto L13;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
                
                    if (r4.m10719() == false) goto L13;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
                
                    r3 = true;
                 */
                @Override // android.preference.Preference.OnPreferenceChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    boolean z;
                    int i7 = i5;
                    ESwitchPreference eSwitchPreference3 = eSwitchPreference2;
                    ESwitchPreference eSwitchPreference4 = eSwitchPreference;
                    EPreference ePreference2 = ePreference;
                    if (i7 != 0) {
                        int i8 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
                        if (eSwitchPreference4.m10719()) {
                        }
                        z = false;
                    } else {
                        int i9 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
                        if (eSwitchPreference4.m10719()) {
                        }
                        z = false;
                    }
                    ePreference2.setEnabled(z);
                    return false;
                }
            };
            if (eSwitchPreference.m10719() && !d43.m4357(getActivity().getApplicationContext())) {
                new ei1(getActivity()).title(getString(R.string.overlay_permission_required_title) + "!").cancelable(false).content(Html.fromHtml(getString(R.string.overlay_permission_required_desc, "<b>" + getString(R.string.my_app_name) + "</b>", "<b>" + getString(R.string.action_ok).toUpperCase(getResources().getConfiguration().locale) + "</b>"))).positiveText(getString(R.string.action_ok)).negativeText(getString(R.string.action_cancel)).onPositive(new gy0(this, eSwitchPreference, i6)).onNegative(new vx0(eSwitchPreference, i2)).show();
            }
            int i7 = 2;
            eSwitchPreference.f17776 = new fe0(i7, this, eSwitchPreference);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_horizontal_alignment_overlay"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_vertical_alignment_overlay"));
            ?? r11 = {getString(R.string.file_name), getString(R.string.progress), getString(R.string.speed), getString(R.string.eta)};
            Integer[] m4558 = d43.m4558(ePreference.getPersistedString("0,1,2,3"));
            if (m4558 == null || (length = m4558.length) == 0) {
                str = "";
            } else {
                Arrays.sort(m4558);
                StringBuilder sb = new StringBuilder();
                while (i6 < length) {
                    int intValue = m4558[i6].intValue();
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(r11[intValue]);
                    i6++;
                }
                str = sb.toString();
            }
            ePreference.setSummary(str);
            ePreference.setOnPreferenceClickListener(new i.p1(this, ePreference, r11, i7));
            findPreference("idm_pref_overlay_apply_changes").setOnPreferenceClickListener(new ux0(this, i7));
        }

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final void m10731() {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getActivity().getPackageName()));
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(268435456);
            startActivityForResult(intent, 1);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class ProxyPreferenceFragment extends ee0 {

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public static final /* synthetic */ int f17861 = 0;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public ProxyUtils f17862;

        @Override // i.ee0, android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            try {
                BrowserApp.getAppComponent().inject(this);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            addPreferencesFromResource(R.xml.pref_proxy);
            final EListPreference eListPreference = (EListPreference) findPreference("idm_pref_proxy_type");
            final EEditTextPreference eEditTextPreference = (EEditTextPreference) findPreference("idm_pref_proxy_host");
            final EEditTextPreference eEditTextPreference2 = (EEditTextPreference) findPreference("idm_pref_proxy_port");
            final EEditTextPreference eEditTextPreference3 = (EEditTextPreference) findPreference("idm_pref_proxy_user");
            final EEditTextPreference eEditTextPreference4 = (EEditTextPreference) findPreference("idm_pref_proxy_pass");
            final EListPreference eListPreference2 = (EListPreference) findPreference("idm_pref_proxy_provider");
            eListPreference.setEntries(new CharSequence[]{"NONE", "HTTP/HTTPS", TextUtils.concat("SOCKS4 (", d43.m4327(getString(R.string.probably_will_not_work)), ")"), "SOCKS5"});
            eListPreference.setEntryValues(new String[]{"0", HomeTabInfo.ALL_FRAG_POS, HomeTabInfo.DOWNLOADING_FRAG_POS, HomeTabInfo.ACTIVE_FRAG_POS});
            IPreferenceBinder.bindPreferenceSummaryToValue(eListPreference2);
            IPreferenceBinder.bindPreferenceSummaryToValue(eListPreference);
            IPreferenceBinder.bindPreferenceSummaryToValue(eEditTextPreference);
            IPreferenceBinder.bindPreferenceSummaryToValue(eEditTextPreference2);
            IPreferenceBinder.bindPreferenceSummaryToValue(eEditTextPreference3);
            IPreferenceBinder.bindPreferenceSummaryToValue(eEditTextPreference4);
            ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference("idm_pref_proxy");
            eSwitchPreference.f17776 = new fe0(3, this, eSwitchPreference);
            eListPreference2.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: i.hy0
                /* JADX WARN: Removed duplicated region for block: B:16:0x005d A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:3:0x0013, B:10:0x002a, B:13:0x0040, B:16:0x005d, B:17:0x0065), top: B:2:0x0013 }] */
                /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
                @Override // android.preference.Preference.OnPreferenceChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    int findIndexOfValue;
                    String str;
                    int i2;
                    EListPreference eListPreference3 = EListPreference.this;
                    EListPreference eListPreference4 = eListPreference;
                    EEditTextPreference eEditTextPreference5 = eEditTextPreference;
                    EEditTextPreference eEditTextPreference6 = eEditTextPreference2;
                    EEditTextPreference eEditTextPreference7 = eEditTextPreference3;
                    EEditTextPreference eEditTextPreference8 = eEditTextPreference4;
                    int i3 = IDMSettingsActivity.ProxyPreferenceFragment.f17861;
                    try {
                        findIndexOfValue = eListPreference3.findIndexOfValue(obj.toString());
                        str = findIndexOfValue == 1 ? "9050" : "4444";
                    } catch (Throwable unused) {
                    }
                    if (findIndexOfValue != 1) {
                        i2 = findIndexOfValue == 2 ? 1 : 3;
                        eListPreference3.setSummary(findIndexOfValue < 0 ? eListPreference3.getEntries()[findIndexOfValue] : null);
                        return true;
                    }
                    eListPreference4.setValueIndex(i2);
                    eEditTextPreference5.persistString("localhost");
                    eEditTextPreference6.persistString(str);
                    eEditTextPreference7.persistString("");
                    eEditTextPreference8.persistString("");
                    eListPreference4.setSummary(findIndexOfValue == 1 ? "SOCKS5" : "HTTP/HTTPS");
                    eEditTextPreference5.setSummary("localhost");
                    eEditTextPreference6.setSummary(str);
                    eEditTextPreference7.setSummary("");
                    eEditTextPreference8.setSummary("");
                    eEditTextPreference5.setEnabled(true);
                    eEditTextPreference6.setEnabled(true);
                    eEditTextPreference7.setEnabled(true);
                    eEditTextPreference8.setEnabled(true);
                    eListPreference3.setSummary(findIndexOfValue < 0 ? eListPreference3.getEntries()[findIndexOfValue] : null);
                    return true;
                }
            });
            ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference("idm_pref_proxy_disable_webrtc");
            eSwitchPreference2.f17777 = new iy0(eSwitchPreference2, 0);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class RetryPreferenceFragment extends ee0 {

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public static final /* synthetic */ int f17863 = 0;

        @Override // i.ee0, android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.pref_retry);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_retry_count"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_retry_interval"));
            ((ESwitchPreference) findPreference("always_retry_download")).f17777 = new iy0(this, 1);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class TorrentPreferenceFragment extends ee0 {

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public static final /* synthetic */ int f17864 = 0;

        @Override // android.preference.PreferenceFragment, android.app.Fragment
        public final void onActivityResult(int i2, int i3, Intent intent) {
            super.onActivityResult(i2, i3, intent);
            if (i2 == 115 && i3 == -1) {
                String stringExtra = intent.getStringExtra("result");
                if (d43.m4749(stringExtra)) {
                    return;
                }
                ce ceVar = new ce(this, 4);
                if (stringExtra.startsWith("content:")) {
                    new l(this, getActivity(), stringExtra, ceVar).execute();
                } else {
                    ceVar.mo1159(stringExtra);
                }
            }
        }

        @Override // i.ee0, android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            Activity activity;
            int i2;
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.pref_torrent);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_torrent_user_agent"));
            final int i3 = 1;
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("use_random_port"), true);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("acatracker"), true);
            final int i4 = 0;
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("idm_pref_add_tracker_auto"), false);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("enable_dht"), true);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("enable_lsd"), true);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("enable_pex"), true);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("enable_utp"), false);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("enable_upnp"), true);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("enable_nat_pmp"), true);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("sequential_download"), false);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("custom_port_number"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("encrypt_incoming_connection"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("encrypt_outgoing_connection"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("encrypt_level_connection"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("max_connection"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("max_peers"));
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("torrent_hash_piece_size"), "4194304");
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference("torrent_merge_buffer_size"), "1048576");
            Preference findPreference = findPreference("default_trackers");
            Preference findPreference2 = findPreference("dturl");
            Preference findPreference3 = findPreference("enable_ip_filtering");
            Preference findPreference4 = findPreference("ip_filter_path");
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference4);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference3);
            IPreferenceBinder.bindPreferenceSummaryToValue(findPreference2);
            Context context = findPreference.getContext();
            String[] strArr = d43.m4567(findPreference.getContext()).f11143;
            findPreference.setSummary(d43.m4451(context, R.string.x_trackers, String.valueOf(strArr == null ? 0 : strArr.length)));
            findPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.jy0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.TorrentPreferenceFragment f8040;

                {
                    this.f8040 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    int i5 = i4;
                    IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = this.f8040;
                    if (i5 == 0) {
                        int i6 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                        View inflate = torrentPreferenceFragment.getActivity().getLayoutInflater().inflate(R.layout.dialog_tracker, (ViewGroup) null, false);
                        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.tracker_box);
                        materialEditText.setText(d43.m4566(preference.getContext()).m7603(preference.getKey(), ""));
                        new ei1(torrentPreferenceFragment.getActivity()).canceledOnTouchOutside(false).title(torrentPreferenceFragment.getString(R.string.edit_trackers) + "(" + torrentPreferenceFragment.getString(R.string.one_per_line) + ")").negativeText(torrentPreferenceFragment.getString(R.string.action_cancel)).positiveText(torrentPreferenceFragment.getString(R.string.action_ok)).customView(inflate, true).onPositive(new hu0(2, preference, materialEditText)).show();
                    } else {
                        if (i5 != 1) {
                            int i7 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                            try {
                                IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) torrentPreferenceFragment.getActivity();
                                iDMSettingsActivity.f17851.setBol(true);
                                iDMSettingsActivity.f17851.setKey(((ESwitchPreference) preference).m10719() ? d43.m4566(preference.getContext()).m7603("ip_filter_path", "") : "");
                                return false;
                            } catch (Throwable th) {
                                d43.m4315(torrentPreferenceFragment.getActivity().getApplicationContext(), th.getMessage(), 1);
                                return false;
                            }
                        }
                        int i8 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                        try {
                            torrentPreferenceFragment.startActivityForResult(new Intent(torrentPreferenceFragment.getActivity().getApplicationContext(), (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground).putExtra("path", d43.m4541()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground);
                        } catch (Throwable th2) {
                            d43.m4315(torrentPreferenceFragment.getActivity().getApplicationContext(), th2.getMessage(), 1);
                        }
                    }
                    return true;
                }
            });
            findPreference2.setOnPreferenceClickListener(new fe0(4, this, findPreference2));
            findPreference4.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.jy0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.TorrentPreferenceFragment f8040;

                {
                    this.f8040 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    int i5 = i3;
                    IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = this.f8040;
                    if (i5 == 0) {
                        int i6 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                        View inflate = torrentPreferenceFragment.getActivity().getLayoutInflater().inflate(R.layout.dialog_tracker, (ViewGroup) null, false);
                        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.tracker_box);
                        materialEditText.setText(d43.m4566(preference.getContext()).m7603(preference.getKey(), ""));
                        new ei1(torrentPreferenceFragment.getActivity()).canceledOnTouchOutside(false).title(torrentPreferenceFragment.getString(R.string.edit_trackers) + "(" + torrentPreferenceFragment.getString(R.string.one_per_line) + ")").negativeText(torrentPreferenceFragment.getString(R.string.action_cancel)).positiveText(torrentPreferenceFragment.getString(R.string.action_ok)).customView(inflate, true).onPositive(new hu0(2, preference, materialEditText)).show();
                    } else {
                        if (i5 != 1) {
                            int i7 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                            try {
                                IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) torrentPreferenceFragment.getActivity();
                                iDMSettingsActivity.f17851.setBol(true);
                                iDMSettingsActivity.f17851.setKey(((ESwitchPreference) preference).m10719() ? d43.m4566(preference.getContext()).m7603("ip_filter_path", "") : "");
                                return false;
                            } catch (Throwable th) {
                                d43.m4315(torrentPreferenceFragment.getActivity().getApplicationContext(), th.getMessage(), 1);
                                return false;
                            }
                        }
                        int i8 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                        try {
                            torrentPreferenceFragment.startActivityForResult(new Intent(torrentPreferenceFragment.getActivity().getApplicationContext(), (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground).putExtra("path", d43.m4541()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground);
                        } catch (Throwable th2) {
                            d43.m4315(torrentPreferenceFragment.getActivity().getApplicationContext(), th2.getMessage(), 1);
                        }
                    }
                    return true;
                }
            });
            final int i5 = 2;
            findPreference3.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.jy0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ IDMSettingsActivity.TorrentPreferenceFragment f8040;

                {
                    this.f8040 = this;
                }

                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    int i52 = i5;
                    IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = this.f8040;
                    if (i52 == 0) {
                        int i6 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                        View inflate = torrentPreferenceFragment.getActivity().getLayoutInflater().inflate(R.layout.dialog_tracker, (ViewGroup) null, false);
                        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.tracker_box);
                        materialEditText.setText(d43.m4566(preference.getContext()).m7603(preference.getKey(), ""));
                        new ei1(torrentPreferenceFragment.getActivity()).canceledOnTouchOutside(false).title(torrentPreferenceFragment.getString(R.string.edit_trackers) + "(" + torrentPreferenceFragment.getString(R.string.one_per_line) + ")").negativeText(torrentPreferenceFragment.getString(R.string.action_cancel)).positiveText(torrentPreferenceFragment.getString(R.string.action_ok)).customView(inflate, true).onPositive(new hu0(2, preference, materialEditText)).show();
                    } else {
                        if (i52 != 1) {
                            int i7 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                            try {
                                IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) torrentPreferenceFragment.getActivity();
                                iDMSettingsActivity.f17851.setBol(true);
                                iDMSettingsActivity.f17851.setKey(((ESwitchPreference) preference).m10719() ? d43.m4566(preference.getContext()).m7603("ip_filter_path", "") : "");
                                return false;
                            } catch (Throwable th) {
                                d43.m4315(torrentPreferenceFragment.getActivity().getApplicationContext(), th.getMessage(), 1);
                                return false;
                            }
                        }
                        int i8 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                        try {
                            torrentPreferenceFragment.startActivityForResult(new Intent(torrentPreferenceFragment.getActivity().getApplicationContext(), (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground).putExtra("path", d43.m4541()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground);
                        } catch (Throwable th2) {
                            d43.m4315(torrentPreferenceFragment.getActivity().getApplicationContext(), th2.getMessage(), 1);
                        }
                    }
                    return true;
                }
            });
            ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference("disable_torrent");
            PreferenceScreen preferenceScreen = getPreferenceScreen();
            try {
                int preferenceCount = preferenceScreen.getPreferenceCount();
                while (i4 < preferenceCount) {
                    Preference preference = preferenceScreen.getPreference(i4);
                    if (!preference.getKey().equals(eSwitchPreference.getKey())) {
                        preference.setEnabled(!eSwitchPreference.m10719());
                    }
                    i4++;
                }
            } catch (Throwable unused) {
            }
            if (eSwitchPreference.m10719()) {
                activity = getActivity();
                i2 = R.string.action_yes;
            } else {
                activity = getActivity();
                i2 = R.string.action_no;
            }
            eSwitchPreference.setSummary(activity.getString(i2));
            eSwitchPreference.f17777 = new ay0(this, preferenceScreen, eSwitchPreference);
        }
    }

    @Override // android.preference.PreferenceActivity
    public final boolean isValidFragment(String str) {
        return GeneralPreferenceFragment.class.getName().equals(str) || AutomationPreferenceFragment.class.getName().equals(str) || NotificationPreferenceFragment.class.getName().equals(str) || RetryPreferenceFragment.class.getName().equals(str) || ProxyPreferenceFragment.class.getName().equals(str) || TorrentPreferenceFragment.class.getName().equals(str) || OverlayPreferenceFragment.class.getName().equals(str) || AdvancePreferenceFragment.class.getName().equals(str) || BrowserPreferenceFragment.class.getName().equals(str);
    }

    @Override // android.preference.PreferenceActivity
    public final void onBuildHeaders(List list) {
        ArrayList arrayList = this.f17852;
        loadHeadersFromResource(R.xml.pref_headers, list);
        try {
            arrayList.clear();
            arrayList.addAll(list);
        } catch (Throwable unused) {
        }
    }

    @Override // acr.browser.lightning.activity.AppCompatPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final AdapterView.OnItemClickListener onItemClickListener;
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
        LinearLayout linearLayout = (LinearLayout) viewGroup.getChildAt(0);
        LinearLayout linearLayout2 = (LinearLayout) View.inflate(this, R.layout.toolbar_settings_idm, null);
        viewGroup.removeAllViews();
        linearLayout2.addView(linearLayout);
        viewGroup.addView(linearLayout2);
        this.f17853 = (Toolbar) linearLayout2.findViewById(R.id.toolbar);
        String string = getString(R.string.settings);
        this.f17854 = string;
        this.f17853.setTitle(string);
        setSupportActionBar(this.f17853);
        getSupportActionBar().mo3418(true);
        try {
            Integer m7838 = d43.m4567(getApplicationContext()).m7838(null);
            if (m7838 != null) {
                getWindow().getDecorView().setBackgroundColor(m7838.intValue());
                getListView().setBackgroundColor(m7838.intValue());
            }
        } catch (Throwable unused) {
        }
        try {
            final ListView listView = (ListView) findViewById(android.R.id.list);
            if (listView == null || (onItemClickListener = listView.getOnItemClickListener()) == null) {
                return;
            }
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.px0
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                    ListView listView2 = listView;
                    AdapterView.OnItemClickListener onItemClickListener2 = onItemClickListener;
                    String str = IDMSettingsActivity.f17843;
                    IDMSettingsActivity iDMSettingsActivity = IDMSettingsActivity.this;
                    AtomicInteger atomicInteger2 = atomicInteger;
                    try {
                        if (i2 == 8) {
                            iDMSettingsActivity.startActivity(new Intent(iDMSettingsActivity, (Class<?>) SettingsActivity.class));
                            try {
                                if (iDMSettingsActivity.isMultiPane() && atomicInteger2.get() >= 0 && atomicInteger2.get() < iDMSettingsActivity.f17852.size()) {
                                    listView2.postDelayed(new o7(iDMSettingsActivity, atomicInteger2, listView2, 27), 1500L);
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        } else {
                            atomicInteger2.set(i2);
                            onItemClickListener2.onItemClick(adapterView, view, i2, j);
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        d43.m4315(iDMSettingsActivity, th2.getMessage(), 1);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_search, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (findItem != null) {
            if (m7873 != null) {
                try {
                    rz0.m9062(menu.findItem(R.id.action_search), m7873.intValue());
                } catch (Throwable unused) {
                }
            }
            findItem.setVisible(this.f17854.equals(this.f17855));
        }
        return true;
    }

    @Override // acr.browser.lightning.activity.AppCompatPreferenceActivity, android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        try {
            if (this.f17851.isBol()) {
                Context applicationContext = getApplicationContext();
                String key = this.f17851.getKey();
                kr2 kr2Var = DownloadService.f17625;
                if (rz0.m9012(applicationContext)) {
                    Intent intent = new Intent(applicationContext, (Class<?>) DownloadService.class);
                    intent.setAction("com.turbr00t.idm:action_torrent_enable_ip_filter");
                    intent.putExtra("extra_file_path", key);
                    rz0.m9082(applicationContext, intent);
                }
            }
        } catch (Throwable unused) {
        }
        try {
            if (rz0.f13213.get() > 0 || rz0.f13206) {
                return;
            }
            rz0.m9059(getApplicationContext(), null);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.preference.PreferenceActivity
    public final boolean onIsMultiPane() {
        return (getResources().getConfiguration().screenLayout & 15) >= 4;
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            super.onBackPressed();
            return true;
        }
        if (menuItem.getItemId() != R.id.action_search) {
            return super.onOptionsItemSelected(menuItem);
        }
        a.m10891(this);
        return true;
    }

    @Override // acr.browser.lightning.activity.AppCompatPreferenceActivity, android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i2) {
        super.onTitleChanged(charSequence, i2);
        try {
            if (charSequence == getActivity2().getApplicationContext().getString(R.string.settings)) {
                charSequence = getActivity2().getString(R.string.settings);
            }
            if (this.f17855 == null) {
                this.f17855 = charSequence;
            }
            Toolbar toolbar = this.f17853;
            if (toolbar != null) {
                try {
                    MenuItem findItem = toolbar.getMenu().findItem(R.id.action_search);
                    if (findItem != null) {
                        findItem.setVisible(TextUtils.isEmpty(charSequence) || this.f17854.equals(charSequence));
                    }
                } catch (Throwable unused) {
                }
                this.f17853.setTitle(d43.m4429(charSequence, this.f17855));
            }
        } catch (Throwable unused2) {
        }
    }
}
