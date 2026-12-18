package acr.browser.lightning.fragment;

import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.fragment.AccessibilitySettingsFragment;
import acr.browser.lightning.utils.ShortcutMenuStrip;
import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.preference.Preference;
import android.text.TextUtils;
import android.view.View;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;
import com.turbr00t.idm.R;
import i.bb1;
import i.c01;
import i.d43;
import i.ei1;
import i.ge0;
import i.he0;
import i.j1;
import i.k1;
import i.kr0;
import i.l1;
import i.lx0;
import i.m1;
import i.m30;
import i.mi1;
import i.n1;
import i.ox0;
import i.p1;
import i.p7;
import i.pe2;
import i.rz0;
import i.t8;
import i.z0;
import idm.internet.download.manager.EEditTextPreference;
import idm.internet.download.manager.EListPreference;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AccessibilitySettingsFragment extends LightningPreferenceFragment implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    private static final String BACK_BUTTON_LONG_PRESS = "back_button_long_press";
    private static final String BACK_BUTTON_PRESS = "back_button_press";
    private static final int REQUEST_MENU_STRIP_SETTINGS = 1;
    private static final String SETTINGS_BOTTOM_ADDRESS_BAR = "bottom_address_bar";
    private static final String SETTINGS_ENABLE_LEFT_RIGHT_GESTURE_ADDRESS_BAR_TO_SWITCH_TABS = "enable_lr_ges_ab_sw_tabs";
    private static final String SETTINGS_EXTRA_SPACE_ADDRESS_BAR_ICONS = "esabi";
    private static final String SETTINGS_HAND_MODE_HEIGHT_PERCENTAGE = "hand_mode_height_percentage";
    private static final String SETTINGS_SHORTCUTS_ADDRESS_BAR = "shortcuts_address_bar";
    private static final String SETTINGS_SHORTCUT_MENU_STRIP = "shortcut_menu_strip";
    public static final int SHORTCUT_MENU_STRIP_INDEX = 9;
    public static final int TOOLBAR_SHORTCUT_MENU_INDEX = 7;
    private EListPreference backButtonLongPress;
    private EListPreference backButtonPress;
    private EEditTextPreference browserMenuHeightPreference;
    private EEditTextPreference extraSpaceAddressBarIcons;
    private EEditTextPreference handModeHeightPreference;
    private final Map<String, Bitmap> iconCache = new HashMap();

    @Inject
    BookmarkManager mBookmarkManager;
    private Preference shortcutMenuStrip;
    private Preference shortcutsAddressBar;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.fragment.AccessibilitySettingsFragment$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements ReorderableSelectableDialog.Callback<ToolbarMenuInfo> {
        final /* synthetic */ String val$filesDir;
        final /* synthetic */ String val$filesDirTemp;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.fragment.AccessibilitySettingsFragment$1$1 */
        /* loaded from: classes.dex */
        public class C00131 extends bb1 {
            final /* synthetic */ ge0 val$runnable2;
            final /* synthetic */ StringBuilder val$sb;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00131(c01 c01Var, ge0 ge0Var, StringBuilder sb) {
                super(c01Var);
                r3 = ge0Var;
                r4 = sb;
            }

            @Override // i.xg0
            public Void doInBackground() {
                r3.mo7149run();
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r4) {
                AccessibilitySettingsFragment.this.shortcutsAddressBar.setSummary(d43.m4429(r4, AccessibilitySettingsFragment.this.getString(R.string.state_disabled)));
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.fragment.AccessibilitySettingsFragment$1$2 */
        /* loaded from: classes.dex */
        public class AnonymousClass2 extends kr0 {
            final /* synthetic */ ge0 val$runnable2;
            final /* synthetic */ StringBuilder val$sb;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Activity activity, ge0 ge0Var, StringBuilder sb) {
                super(activity);
                r3 = ge0Var;
                r4 = sb;
            }

            @Override // i.xg0
            public Void doInBackground() {
                r3.mo7149run();
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r4) {
                super.onPostExecute(r4);
                AccessibilitySettingsFragment.this.shortcutsAddressBar.setSummary(d43.m4429(r4, AccessibilitySettingsFragment.this.getString(R.string.state_disabled)));
            }
        }

        public AnonymousClass1(String str, String str2) {
            this.val$filesDir = str;
            this.val$filesDirTemp = str2;
        }

        public void lambda$onSave$0(List list, StringBuilder sb, String str, String str2) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ToolbarMenuInfo toolbarMenuInfo = (ToolbarMenuInfo) it.next();
                if (toolbarMenuInfo.getActionId() == 54) {
                    ox0 m4567 = d43.m4567(AccessibilitySettingsFragment.this.getActivity());
                    boolean isSelected = toolbarMenuInfo.isSelected();
                    m4567.f11318 = isSelected;
                    d43.m4566(d43.f4112).m7591("toolbar_download_br", isSelected);
                } else if (toolbarMenuInfo.isSelected()) {
                    arrayList.add(toolbarMenuInfo);
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(toolbarMenuInfo.getName(AccessibilitySettingsFragment.this.getActivity()));
                }
                try {
                    if (toolbarMenuInfo.getIconBitmap() == null) {
                        d43.m4407(str, toolbarMenuInfo.getIconKey() + ".png");
                    } else {
                        File file = new File(str2, toolbarMenuInfo.getIconKey() + ".png");
                        if (file.exists()) {
                            d43.m4375(file, new File(str, toolbarMenuInfo.getIconKey() + ".png"));
                            d43.m4407(str2, toolbarMenuInfo.getIconKey() + ".png");
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            rz0.m9043(arrayList);
            Utils.setRefreshToolbarShortcuts(null, true);
            AccessibilitySettingsFragment.this.iconCache.clear();
        }

        @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
        public void onCancel() {
        }

        @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
        public void onSave(final List<ToolbarMenuInfo> list) {
            final StringBuilder sb = new StringBuilder();
            final String str = this.val$filesDir;
            final String str2 = this.val$filesDirTemp;
            ge0 ge0Var = new ge0() { // from class: acr.browser.lightning.fragment.a
                @Override // i.ge0
                /* renamed from: run */
                public final void mo7149run() {
                    AccessibilitySettingsFragment.AnonymousClass1.this.lambda$onSave$0(list, sb, str, str2);
                }
            };
            boolean z = AccessibilitySettingsFragment.this.getActivity() instanceof c01;
            AccessibilitySettingsFragment accessibilitySettingsFragment = AccessibilitySettingsFragment.this;
            (z ? new bb1((c01) accessibilitySettingsFragment.getActivity()) { // from class: acr.browser.lightning.fragment.AccessibilitySettingsFragment.1.1
                final /* synthetic */ ge0 val$runnable2;
                final /* synthetic */ StringBuilder val$sb;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00131(c01 c01Var, ge0 ge0Var2, final StringBuilder sb2) {
                    super(c01Var);
                    r3 = ge0Var2;
                    r4 = sb2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    r3.mo7149run();
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(Void r4) {
                    AccessibilitySettingsFragment.this.shortcutsAddressBar.setSummary(d43.m4429(r4, AccessibilitySettingsFragment.this.getString(R.string.state_disabled)));
                }
            } : new kr0(accessibilitySettingsFragment.getActivity()) { // from class: acr.browser.lightning.fragment.AccessibilitySettingsFragment.1.2
                final /* synthetic */ ge0 val$runnable2;
                final /* synthetic */ StringBuilder val$sb;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(Activity activity, ge0 ge0Var2, final StringBuilder sb2) {
                    super(activity);
                    r3 = ge0Var2;
                    r4 = sb2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    r3.mo7149run();
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    AccessibilitySettingsFragment.this.shortcutsAddressBar.setSummary(d43.m4429(r4, AccessibilitySettingsFragment.this.getString(R.string.state_disabled)));
                }
            }).execute();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.fragment.AccessibilitySettingsFragment$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends bb1 {
        final /* synthetic */ Runnable val$runnable;
        final /* synthetic */ ge0 val$runnable2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c01 c01Var, ge0 ge0Var, Runnable runnable) {
            super(c01Var);
            r3 = ge0Var;
            r4 = runnable;
        }

        @Override // i.xg0
        public Void doInBackground() {
            r3.mo7149run();
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r1) {
            r4.run();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.fragment.AccessibilitySettingsFragment$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends kr0 {
        final /* synthetic */ Runnable val$runnable;
        final /* synthetic */ ge0 val$runnable2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Activity activity, ge0 ge0Var, Runnable runnable) {
            super(activity);
            r3 = ge0Var;
            r4 = runnable;
        }

        @Override // i.xg0
        public Void doInBackground() {
            r3.mo7149run();
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r1) {
            super.onPostExecute(r1);
            r4.run();
        }
    }

    private List<ToolbarMenuInfo> getAddressBarShortcuts(List<ToolbarMenuInfo> list) {
        int i2;
        int i3;
        List O = rz0.O();
        ArrayList arrayList = new ArrayList(O.size());
        Iterator it = O.iterator();
        while (true) {
            i2 = 0;
            i3 = 1;
            if (!it.hasNext()) {
                break;
            }
            ToolbarMenuInfo toolbarMenuInfo = (ToolbarMenuInfo) it.next();
            for (int i4 = 0; i4 < list.size(); i4++) {
                ToolbarMenuInfo toolbarMenuInfo2 = list.get(i4);
                if (toolbarMenuInfo.getActionId() == toolbarMenuInfo2.getActionId() && ((TextUtils.isEmpty(toolbarMenuInfo.getData()) && TextUtils.isEmpty(toolbarMenuInfo2.getData())) || d43.m4273(toolbarMenuInfo.getData(), toolbarMenuInfo2.getData()))) {
                    arrayList.add(Integer.valueOf(i4));
                    toolbarMenuInfo2.setOrderId(toolbarMenuInfo.getOrderId());
                    toolbarMenuInfo2.setSelected(true);
                    break;
                }
            }
        }
        Collections.sort(arrayList, new k1(i2));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            arrayList2.add(list.get(num.intValue()));
            list.remove(num.intValue());
        }
        if (arrayList2.size() > 0) {
            Collections.sort(arrayList2, new k1(i3));
            list.addAll(0, arrayList2);
        }
        return list;
    }

    private void initPrefs() {
        findPreference(SETTINGS_BOTTOM_ADDRESS_BAR).setOnPreferenceChangeListener(this);
        findPreference("rtbldbab").setOnPreferenceChangeListener(this);
        findPreference(SETTINGS_ENABLE_LEFT_RIGHT_GESTURE_ADDRESS_BAR_TO_SWITCH_TABS).setOnPreferenceChangeListener(this);
        findPreference("uomlpab").setOnPreferenceChangeListener(this);
        this.shortcutMenuStrip = findPreference(SETTINGS_SHORTCUT_MENU_STRIP);
        this.shortcutsAddressBar = findPreference(SETTINGS_SHORTCUTS_ADDRESS_BAR);
        this.extraSpaceAddressBarIcons = (EEditTextPreference) findPreference(SETTINGS_EXTRA_SPACE_ADDRESS_BAR_ICONS);
        this.handModeHeightPreference = (EEditTextPreference) findPreference(SETTINGS_HAND_MODE_HEIGHT_PERCENTAGE);
        this.browserMenuHeightPreference = (EEditTextPreference) findPreference("bmhpct");
        this.backButtonPress = (EListPreference) findPreference(BACK_BUTTON_PRESS);
        this.backButtonLongPress = (EListPreference) findPreference(BACK_BUTTON_LONG_PRESS);
        Preference findPreference = findPreference("create_browser_shortcut");
        findPreference.setSummary(getString(R.string.create_browser_shortcut_desc, getString(R.string.app_name_browser)));
        final int i2 = 0;
        findPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.o1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ AccessibilitySettingsFragment f10503;

            {
                this.f10503 = this;
            }

            @Override // android.preference.Preference.OnPreferenceClickListener
            public final boolean onPreferenceClick(Preference preference) {
                boolean lambda$initPrefs$0;
                boolean lambda$initPrefs$6;
                int i3 = i2;
                AccessibilitySettingsFragment accessibilitySettingsFragment = this.f10503;
                if (i3 != 0) {
                    lambda$initPrefs$6 = accessibilitySettingsFragment.lambda$initPrefs$6(preference);
                    return lambda$initPrefs$6;
                }
                lambda$initPrefs$0 = accessibilitySettingsFragment.lambda$initPrefs$0(preference);
                return lambda$initPrefs$0;
            }
        });
        Preference findPreference2 = findPreference("add_browser_launcher");
        findPreference2.setTitle(getString(R.string.add_browser_launcher_desc, getString(R.string.app_name_browser)));
        AtomicInteger atomicInteger = new AtomicInteger(d43.m4567(getActivity()).f11182);
        setLauncherSummary(findPreference2, atomicInteger.get());
        findPreference2.setOnPreferenceClickListener(new p1(this, findPreference2, atomicInteger, i2));
        final int i3 = 1;
        this.shortcutsAddressBar.setTitle(TextUtils.concat(getString(R.string.shortcuts_address_bar), " (", getString(R.string.note_shortcuts_address_bar), ")"));
        setMenuStripSummary();
        List<ToolbarMenuInfo> addressBarShortcuts = getAddressBarShortcuts(ShortcutMenuStrip.getItemsForSelectionToolbar(getActivity(), this.mBookmarkManager));
        StringBuilder sb = new StringBuilder();
        for (ToolbarMenuInfo toolbarMenuInfo : addressBarShortcuts) {
            if (toolbarMenuInfo.isSelected()) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(toolbarMenuInfo.getName(getActivity()));
            }
        }
        this.shortcutsAddressBar.setSummary(d43.m4429(sb, getString(R.string.state_disabled)));
        this.extraSpaceAddressBarIcons.setSummary(d43.m4567(getActivity()).f11331 + " dp");
        this.handModeHeightPreference.f17752 = getString(R.string.minimum_x, 40) + "%";
        int i4 = d43.m4567(getActivity()).f11322;
        this.handModeHeightPreference.setSummary(i4 > 0 ? d43.m4567(getActivity()).f11322 + "%" : TextUtils.concat(getString(R.string.agent_default), " (60%)"));
        int i5 = d43.m4567(getActivity()).f10963;
        this.browserMenuHeightPreference.setSummary(i5 > 0 ? d43.m4567(getActivity()).f10963 + "%" : TextUtils.concat(getString(R.string.agent_default), " (100%)"));
        this.shortcutMenuStrip.setOnPreferenceClickListener(this);
        this.shortcutsAddressBar.setOnPreferenceClickListener(this);
        this.extraSpaceAddressBarIcons.setOnPreferenceChangeListener(this);
        this.handModeHeightPreference.setOnPreferenceChangeListener(this);
        this.browserMenuHeightPreference.setOnPreferenceChangeListener(this);
        this.backButtonPress.setOnPreferenceChangeListener(this);
        this.backButtonLongPress.setOnPreferenceChangeListener(this);
        setBackButtonPressSummary(d43.m4567(getActivity()).f11304);
        setBackButtonLongPressSummary(d43.m4567(getActivity()).f11303);
        findPreference("translation_settings").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener(this) { // from class: i.o1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ AccessibilitySettingsFragment f10503;

            {
                this.f10503 = this;
            }

            @Override // android.preference.Preference.OnPreferenceClickListener
            public final boolean onPreferenceClick(Preference preference) {
                boolean lambda$initPrefs$0;
                boolean lambda$initPrefs$6;
                int i32 = i3;
                AccessibilitySettingsFragment accessibilitySettingsFragment = this.f10503;
                if (i32 != 0) {
                    lambda$initPrefs$6 = accessibilitySettingsFragment.lambda$initPrefs$6(preference);
                    return lambda$initPrefs$6;
                }
                lambda$initPrefs$0 = accessibilitySettingsFragment.lambda$initPrefs$0(preference);
                return lambda$initPrefs$0;
            }
        });
    }

    public static /* synthetic */ int lambda$getAddressBarShortcuts$7(Integer num, Integer num2) {
        return Integer.compare(num2.intValue(), num.intValue());
    }

    public static /* synthetic */ int lambda$getAddressBarShortcuts$8(ToolbarMenuInfo toolbarMenuInfo, ToolbarMenuInfo toolbarMenuInfo2) {
        return Long.compare(toolbarMenuInfo.getOrderId(), toolbarMenuInfo2.getOrderId());
    }

    public boolean lambda$initPrefs$0(Preference preference) {
        try {
            if (rz0.m8938(getActivity()) && !pe2.m8197(getActivity())) {
                d43.m4244(getActivity(), getString(R.string.message_added_to_homescreen), 1);
            }
        } catch (Throwable th) {
            d43.m4315(getActivity(), th.getMessage(), 1);
        }
        return false;
    }

    public static /* synthetic */ boolean lambda$initPrefs$1(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        return true;
    }

    public static void lambda$initPrefs$3(Context context, boolean z) {
        try {
            t8.m9250(context);
            if (z) {
                d43.m4244(context, context.getString(R.string.request_app_restart), 1);
            }
        } catch (Throwable th) {
            d43.m4315(context, th.getMessage(), 1);
        }
    }

    public void lambda$initPrefs$4(AtomicInteger atomicInteger, Preference preference, mi1 mi1Var, m30 m30Var) {
        if (mi1Var.m7286() < 0) {
            he0.m5796(mi1Var.f9645, getString(R.string.select_an_option), -1).show();
            return;
        }
        int m7286 = mi1Var.m7286();
        boolean z = m7286 != atomicInteger.get();
        atomicInteger.set(m7286);
        d43.m4567(getActivity()).m7971(m7286);
        setLauncherSummary(preference, m7286);
        p7.m8078().m8122(new j1(0, getActivity().getApplicationContext(), z));
        mi1Var.dismiss();
    }

    public boolean lambda$initPrefs$5(Preference preference, AtomicInteger atomicInteger, Preference preference2) {
        try {
            new ei1(getActivity()).autoDismiss(false).title(preference.getTitle()).items(getString(R.string.no), getString(R.string.normal_browser), getString(R.string.incognito_browser)).itemsCallbackSingleChoice(atomicInteger.get(), new z0(13)).positiveText(R.string.action_save).negativeText(R.string.action_cancel).onNegative(new z0(14)).onPositive(new m1(this, atomicInteger, preference, 1)).show();
        } catch (Throwable th) {
            d43.m4315(getActivity(), th.getMessage(), 1);
        }
        return false;
    }

    public /* synthetic */ boolean lambda$initPrefs$6(Preference preference) {
        idm.internet.download.manager.a.m10880(getActivity());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context] */
    public void lambda$onDestroy$11() {
        try {
            Activity activity = getActivity();
            ?? r1 = d43.f4112;
            if (activity == null) {
                activity = r1;
            }
            d43.m4408(new lx0(activity.getFilesDir(), "icons/.tmp"));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    public void lambda$openAddressBarShortcutSetup$10(ToolbarMenuInfo toolbarMenuInfo, List list) {
        Activity activity = getActivity();
        ?? r3 = d43.f4112;
        if (activity == null) {
            activity = r3;
        }
        File file = new File(activity.getFilesDir(), "icons");
        try {
            String iconKey = toolbarMenuInfo.getIconKey();
            this.iconCache.put(iconKey, ShortcutMenuStrip.tryGetBitmap(new File(file, iconKey + ".png").getAbsolutePath()));
        } catch (Throwable unused) {
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                String iconKey2 = ((ToolbarMenuInfo) it.next()).getIconKey();
                this.iconCache.put(iconKey2, ShortcutMenuStrip.tryGetBitmap(new File(file, iconKey2 + ".png").getAbsolutePath()));
            } catch (Throwable unused2) {
            }
        }
    }

    public /* synthetic */ void lambda$openAddressBarShortcutSetup$9(ToolbarMenuInfo toolbarMenuInfo, List list, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(toolbarMenuInfo);
        arrayList.addAll(getAddressBarShortcuts(list));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ToolbarMenuInfo toolbarMenuInfo2 = (ToolbarMenuInfo) it.next();
            toolbarMenuInfo2.setIconBitmap(this.iconCache.get(toolbarMenuInfo2.getIconKey()));
        }
        new ReorderableSelectableDialog(getActivity(), arrayList, d43.m4716(getActivity()), true, true, true, ReorderableSelectableDialog.IconType.EDITABLE, "icons/.tmp", getString(R.string.select_reorder_shortcut_items), new AnonymousClass1(str, str2)).show(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context] */
    private void openAddressBarShortcutSetup() {
        Activity activity = getActivity();
        ?? r2 = d43.f4112;
        if (activity == null) {
            activity = r2;
        }
        String absolutePath = new File(activity.getFilesDir(), "icons").getAbsolutePath();
        Activity activity2 = getActivity();
        ?? r22 = d43.f4112;
        if (activity2 == null) {
            activity2 = r22;
        }
        String absolutePath2 = new File(activity2.getFilesDir(), "icons/.tmp").getAbsolutePath();
        ToolbarMenuInfo downloadCounterInfo = ShortcutMenuStrip.getDownloadCounterInfo();
        List<ToolbarMenuInfo> itemsForSelectionToolbar = ShortcutMenuStrip.getItemsForSelectionToolbar(getActivity(), this.mBookmarkManager);
        l1 l1Var = new l1(this, downloadCounterInfo, itemsForSelectionToolbar, absolutePath, absolutePath2, 0);
        if (this.iconCache.size() != 0) {
            l1Var.run();
        } else {
            m1 m1Var = new m1(this, downloadCounterInfo, itemsForSelectionToolbar, 0);
            (getActivity() instanceof c01 ? new bb1((c01) getActivity()) { // from class: acr.browser.lightning.fragment.AccessibilitySettingsFragment.2
                final /* synthetic */ Runnable val$runnable;
                final /* synthetic */ ge0 val$runnable2;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(c01 c01Var, ge0 m1Var2, Runnable l1Var2) {
                    super(c01Var);
                    r3 = m1Var2;
                    r4 = l1Var2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    r3.mo7149run();
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(Void r1) {
                    r4.run();
                }
            } : new kr0(getActivity()) { // from class: acr.browser.lightning.fragment.AccessibilitySettingsFragment.3
                final /* synthetic */ Runnable val$runnable;
                final /* synthetic */ ge0 val$runnable2;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(Activity activity3, ge0 m1Var2, Runnable l1Var2) {
                    super(activity3);
                    r3 = m1Var2;
                    r4 = l1Var2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    r3.mo7149run();
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r1) {
                    super.onPostExecute(r1);
                    r4.run();
                }
            }).execute();
        }
    }

    private void setBackButtonLongPressSummary(int i2) {
        EListPreference eListPreference;
        int i3;
        switch (i2) {
            case 1:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.close_tab;
                break;
            case 2:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.close_other_tabs;
                break;
            case 3:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.close_all_tabs;
                break;
            case 4:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.close_all_tabs_exit;
                break;
            case 5:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.remember_tabs_exit_browser;
                break;
            case 6:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.show_url_stack;
                break;
            case 7:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.return_to_idm;
                break;
            case 8:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.reload_all_tabs;
                break;
            case 9:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.load_all_lazy_tabs;
                break;
            default:
                eListPreference = this.backButtonLongPress;
                i3 = R.string.agent_default;
                break;
        }
        eListPreference.setSummary(getString(i3));
    }

    private void setBackButtonPressSummary(int i2) {
        this.backButtonPress.setSummary(getString(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? R.string.do_nothing : R.string.return_to_idm : R.string.remember_tabs_exit_browser : R.string.close_all_tabs_exit : R.string.back_button_behaviour_desc));
    }

    private void setLauncherSummary(Preference preference, int i2) {
        preference.setSummary(getString(i2 != 1 ? i2 != 2 ? R.string.no : R.string.incognito_browser : R.string.normal_browser));
    }

    private void setMenuStripSummary() {
        this.shortcutMenuStrip.setSummary(getString((Utils.getShortcutMenuStrip().hasMenu() && Utils.getShortcutMenuStrip().isEnabled()) ? R.string.state_enabled : R.string.state_disabled));
    }

    /* renamed from: ۦۖۙ */
    public static /* synthetic */ int m1542(ToolbarMenuInfo toolbarMenuInfo, ToolbarMenuInfo toolbarMenuInfo2) {
        return lambda$getAddressBarShortcuts$8(toolbarMenuInfo, toolbarMenuInfo2);
    }

    /* renamed from: ۦۖۚ */
    public static /* synthetic */ void m1543(AccessibilitySettingsFragment accessibilitySettingsFragment, ToolbarMenuInfo toolbarMenuInfo, List list) {
        accessibilitySettingsFragment.lambda$openAddressBarShortcutSetup$10(toolbarMenuInfo, list);
    }

    /* renamed from: ۦۖ۠ */
    public static /* synthetic */ int m1547(Integer num, Integer num2) {
        return lambda$getAddressBarShortcuts$7(num, num2);
    }

    /* renamed from: ۦۖۦ */
    public static /* synthetic */ void m1552(AccessibilitySettingsFragment accessibilitySettingsFragment, AtomicInteger atomicInteger, Preference preference, mi1 mi1Var, m30 m30Var) {
        accessibilitySettingsFragment.lambda$initPrefs$4(atomicInteger, preference, mi1Var, m30Var);
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment
    public String getTAG() {
        return AccessibilitySettingsFragment.class.getName();
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1) {
            setMenuStripSummary();
        }
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.preference_accessibility);
        initPrefs();
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onDestroy() {
        try {
            this.iconCache.clear();
        } catch (Throwable unused) {
        }
        p7.m8078().m8122(new n1(this, 0));
        super.onDestroy();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0073. Please report as an issue. */
    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        char c;
        EEditTextPreference eEditTextPreference;
        CharSequence concat;
        StringBuilder sb;
        int i2;
        if (obj != null) {
            String key = preference.getKey();
            key.getClass();
            switch (key.hashCode()) {
                case -1385437628:
                    if (key.equals("bmhpct")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1338163563:
                    if (key.equals(BACK_BUTTON_LONG_PRESS)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -588167774:
                    if (key.equals(SETTINGS_ENABLE_LEFT_RIGHT_GESTURE_ADDRESS_BAR_TO_SWITCH_TABS)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -403399381:
                    if (key.equals("rtbldbab")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -254424008:
                    if (key.equals("uomlpab")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -78546202:
                    if (key.equals(SETTINGS_HAND_MODE_HEIGHT_PERCENTAGE)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 96797946:
                    if (key.equals(SETTINGS_EXTRA_SPACE_ADDRESS_BAR_ICONS)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 751975732:
                    if (key.equals(SETTINGS_BOTTOM_ADDRESS_BAR)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1347769678:
                    if (key.equals(BACK_BUTTON_PRESS)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    d43.m4567(getActivity()).f10963 = d43.m4499(0, obj.toString());
                    int i3 = d43.m4567(getActivity()).f10963;
                    eEditTextPreference = this.browserMenuHeightPreference;
                    if (i3 > 0) {
                        sb = new StringBuilder();
                        i2 = d43.m4567(getActivity()).f10963;
                        sb.append(i2);
                        sb.append("%");
                        concat = sb.toString();
                        eEditTextPreference.setSummary(concat);
                        break;
                    } else {
                        concat = TextUtils.concat(getString(R.string.agent_default), " (100%)");
                        eEditTextPreference.setSummary(concat);
                    }
                case 1:
                    int parseInt = Integer.parseInt(obj.toString());
                    d43.m4567(getActivity()).f11303 = parseInt;
                    setBackButtonLongPressSummary(parseInt);
                    break;
                case 2:
                    d43.m4567(getActivity()).f11367 = ((Boolean) obj).booleanValue();
                    break;
                case 3:
                    d43.m4567(getActivity()).f11379 = ((Boolean) obj).booleanValue();
                    break;
                case 4:
                    d43.m4567(getActivity()).f11385 = ((Boolean) obj).booleanValue();
                    return true;
                case 5:
                    d43.m4567(getActivity()).f11322 = d43.m4499(0, obj.toString());
                    int i4 = d43.m4567(getActivity()).f11322;
                    eEditTextPreference = this.handModeHeightPreference;
                    if (i4 > 0) {
                        sb = new StringBuilder();
                        i2 = d43.m4567(getActivity()).f11322;
                        sb.append(i2);
                        sb.append("%");
                        concat = sb.toString();
                        eEditTextPreference.setSummary(concat);
                        break;
                    } else {
                        concat = TextUtils.concat(getString(R.string.agent_default), " (60%)");
                        eEditTextPreference.setSummary(concat);
                    }
                case 6:
                    int m4499 = d43.m4499(0, obj.toString());
                    if (m4499 != d43.m4567(getActivity()).f11331) {
                        d43.m4567(getActivity()).f11331 = m4499;
                        Utils.setRefreshToolbarShortcuts(null, true);
                        this.extraSpaceAddressBarIcons.setSummary(d43.m4567(getActivity()).f11331 + " dp");
                        return true;
                    }
                    break;
                case 7:
                    d43.m4567(getActivity()).f11351 = ((Boolean) obj).booleanValue();
                    return true;
                case '\b':
                    int parseInt2 = Integer.parseInt(obj.toString());
                    d43.m4567(getActivity()).f11304 = parseInt2;
                    setBackButtonPressSummary(parseInt2);
                    return true;
                default:
                    return false;
            }
        }
        return true;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        String key = preference.getKey();
        key.getClass();
        if (key.equals(SETTINGS_SHORTCUTS_ADDRESS_BAR)) {
            openAddressBarShortcutSetup();
            return false;
        }
        if (!key.equals(SETTINGS_SHORTCUT_MENU_STRIP)) {
            return false;
        }
        startActivityForResult(new Intent(getActivity(), (Class<?>) ShortcutMenuStripSettingsActivity.class), 1);
        return false;
    }
}
