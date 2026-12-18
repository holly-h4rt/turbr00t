package acr.browser.lightning.fragment;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.bus.BookmarkEvents;
import acr.browser.lightning.database.BookmarkLocalSync;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.utils.Preconditions;
import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import carbon.widget.CheckBox;
import carbon.widget.RadioButton;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import i.bi1;
import i.ci;
import i.d43;
import i.ei1;
import i.kr0;
import i.lx0;
import i.lx1;
import i.m1;
import i.m30;
import i.mi1;
import i.ol;
import i.t80;
import idm.internet.download.manager.AppSettingInfo;
import idm.internet.download.manager.EEditTextPreference;
import idm.internet.download.manager.ESwitchPreference;
import idm.internet.download.manager.FolderPicker;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BookmarkSettingsFragment extends PreferenceFragment implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    private static final String SETTINGS_BOOKMARK_ITEM_WIDTH = "bm_item_width";
    private static final String SETTINGS_DELETE_BOOKMARKS = "delete_bookmarks";
    private static final String SETTINGS_EXCLUDE_BOOKMARK_SEARCH_SUGGESTION = "exclude_bookmark_search_sug";
    private static final String SETTINGS_EXPORT = "export_bookmark";
    private static final String SETTINGS_FOLDER_FIRST = "bookmark_show_folders_first";
    private static final String SETTINGS_IMPORT = "import_bookmark";
    private ESwitchPreference allowBookmarkletSearchSuggestion;
    private EEditTextPreference itemWidth;
    private Activity mActivity;

    @Inject
    BookmarkManager mBookmarkManager;

    @Inject
    ol mEventBus;
    private BookmarkLocalSync mSync;
    private AppSettingInfo settingInfo;
    private static final String[] REQUIRED_PERMISSIONS = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private static final File mPath = new File(d43.m4541());

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.fragment.BookmarkSettingsFragment$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends kr0 {
        private String path = "";
        final /* synthetic */ List val$options;
        final /* synthetic */ String val$result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, String str, List list) {
            super(activity);
            r3 = str;
            r4 = list;
            this.path = "";
        }

        @Override // i.xg0
        public Void doInBackground() {
            BookmarkSettingsFragment bookmarkSettingsFragment = BookmarkSettingsFragment.this;
            BookmarkManager bookmarkManager = bookmarkSettingsFragment.mBookmarkManager;
            Activity activity = bookmarkSettingsFragment.getActivity();
            String str = r3;
            List list = r4;
            boolean z = false;
            boolean z2 = list != null && list.contains(1);
            List list2 = r4;
            if (list2 != null && list2.contains(2)) {
                z = true;
            }
            this.path = bookmarkManager.exportBookmarks(activity, str, z2, z);
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r4) {
            super.onPostExecute(r4);
            Utils.showSnackbar(BookmarkSettingsFragment.this.getActivity(), BookmarkSettingsFragment.this.getActivity().getString(R.string.bookmark_export_path) + ' ' + this.path);
        }
    }

    private BookmarkLocalSync getSync() {
        Preconditions.checkNonNull(this.mActivity);
        BookmarkLocalSync bookmarkLocalSync = this.mSync;
        if (bookmarkLocalSync != null) {
            return bookmarkLocalSync;
        }
        BookmarkLocalSync bookmarkLocalSync2 = new BookmarkLocalSync(this.mActivity);
        this.mSync = bookmarkLocalSync2;
        return bookmarkLocalSync2;
    }

    private void initPrefs() {
        Preference findPreference = findPreference(SETTINGS_EXPORT);
        Preference findPreference2 = findPreference(SETTINGS_IMPORT);
        Preference findPreference3 = findPreference(SETTINGS_DELETE_BOOKMARKS);
        EEditTextPreference eEditTextPreference = (EEditTextPreference) findPreference(SETTINGS_BOOKMARK_ITEM_WIDTH);
        this.itemWidth = eEditTextPreference;
        eEditTextPreference.f17752 = getString(R.string.minimum_x, 40);
        this.itemWidth.setOnPreferenceChangeListener(this);
        findPreference.setOnPreferenceClickListener(this);
        findPreference2.setOnPreferenceClickListener(this);
        findPreference3.setOnPreferenceClickListener(this);
        ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference(SETTINGS_FOLDER_FIRST);
        ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference(SETTINGS_EXCLUDE_BOOKMARK_SEARCH_SUGGESTION);
        ESwitchPreference eSwitchPreference3 = (ESwitchPreference) findPreference("allow_bookmarklet_search_sug");
        this.allowBookmarkletSearchSuggestion = eSwitchPreference3;
        eSwitchPreference.f17777 = this;
        eSwitchPreference2.f17777 = this;
        eSwitchPreference3.f17777 = this;
        updateBookmarkletSearchSuggestionEnabled(eSwitchPreference2.m10719());
        updateBookmarkItemWidthSummary();
    }

    public void lambda$onPreferenceClick$0(RadioButton radioButton, CheckBox checkBox, mi1 mi1Var, m30 m30Var) {
        try {
            ArrayList arrayList = new ArrayList(2);
            if (radioButton.isChecked()) {
                arrayList.add(1);
            }
            if (checkBox.isChecked()) {
                arrayList.add(2);
            }
            startActivityForResult(new Intent(getActivity(), (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", mPath.getAbsolutePath()).putExtra("extra_return_object", arrayList), 142);
        } catch (Exception e) {
            d43.m4315(getActivity(), e.getMessage(), 1);
        }
    }

    public /* synthetic */ void lambda$onResume$2(ListView listView, int i2, int i3, int i4, int i5) {
        try {
            Object itemAtPosition = listView.getItemAtPosition(i2);
            if (itemAtPosition instanceof lx1) {
                ((lx1) itemAtPosition).mo7044(getActivity().getTheme());
            }
        } catch (Throwable unused) {
        }
        if (i3 >= 0) {
            try {
                if (i3 < listView.getCount()) {
                    Object itemAtPosition2 = listView.getItemAtPosition(i3);
                    if (itemAtPosition2 instanceof lx1) {
                        ((lx1) itemAtPosition2).mo7044(getActivity().getTheme());
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (i4 >= 0) {
            try {
                if (i4 < listView.getCount()) {
                    Object itemAtPosition3 = listView.getItemAtPosition(i4);
                    if (itemAtPosition3 instanceof lx1) {
                        ((lx1) itemAtPosition3).mo7044(getActivity().getTheme());
                    }
                }
            } catch (Throwable unused3) {
            }
        }
        if (i5 >= 0) {
            try {
                if (i5 < listView.getCount()) {
                    Object itemAtPosition4 = listView.getItemAtPosition(i5);
                    if (itemAtPosition4 instanceof lx1) {
                        ((lx1) itemAtPosition4).mo7044(getActivity().getTheme());
                    }
                }
            } catch (Throwable unused4) {
            }
        }
    }

    public /* synthetic */ void lambda$onResume$3(int i2, ListView listView, int i3, int i4, int i5) {
        if (i2 > 0) {
            listView.setSelection(i2);
        }
        listView.postDelayed(new ci(this, listView, i2, i3, i4, i5), 250L);
    }

    public /* synthetic */ void lambda$showDeleteBookmarksDialog$1(mi1 mi1Var, m30 m30Var) {
        this.mBookmarkManager.deleteAllBookmarks();
        try {
            this.mEventBus.m7683(new BookmarkEvents.BookmarkChanged(null, null));
        } catch (Throwable unused) {
        }
    }

    private void showDeleteBookmarksDialog() {
        Activity activity = getActivity();
        if (activity != null) {
            ei1 ei1Var = new ei1(activity);
            ei1Var.title(R.string.action_delete);
            ei1Var.content(R.string.action_delete_all_bookmarks);
            ei1Var.negativeText(R.string.no).positiveText(R.string.yes);
            ei1Var.onPositive(new bi1(this, 14));
            ei1Var.show();
        }
    }

    private void updateBookmarkItemWidthSummary() {
        String string;
        int i2 = d43.m4567(getActivity()).f11330;
        EEditTextPreference eEditTextPreference = this.itemWidth;
        if (i2 > 0) {
            string = d43.m4567(getActivity()).f11330 + "px";
        } else {
            string = getString(R.string.bookmark_item_width_best_fit, getString(R.string.agent_default));
        }
        eEditTextPreference.setSummary(string);
    }

    private void updateBookmarkletSearchSuggestionEnabled(boolean z) {
        ESwitchPreference eSwitchPreference = this.allowBookmarkletSearchSuggestion;
        if (eSwitchPreference != null) {
            eSwitchPreference.setEnabled(!z);
        }
    }

    public String getTAG() {
        return BookmarkSettingsFragment.class.getName();
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 114) {
            if (i3 == -1) {
                String stringExtra = intent.getStringExtra("result");
                if (!d43.m4749(stringExtra)) {
                    this.mBookmarkManager.importBookmarksFromFile(new lx0(stringExtra), getActivity());
                    try {
                        this.mEventBus.m7683(new BookmarkEvents.BookmarkChanged(null, null));
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
        } else {
            if (i2 != 142) {
                return;
            }
            if (i3 == -1) {
                String stringExtra2 = intent.getStringExtra("result");
                List list = (List) intent.getSerializableExtra("extra_return_object");
                if (!d43.m4749(stringExtra2)) {
                    new kr0(getActivity()) { // from class: acr.browser.lightning.fragment.BookmarkSettingsFragment.1
                        private String path = "";
                        final /* synthetic */ List val$options;
                        final /* synthetic */ String val$result;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(Activity activity, String stringExtra22, List list2) {
                            super(activity);
                            r3 = stringExtra22;
                            r4 = list2;
                            this.path = "";
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            BookmarkSettingsFragment bookmarkSettingsFragment = BookmarkSettingsFragment.this;
                            BookmarkManager bookmarkManager = bookmarkSettingsFragment.mBookmarkManager;
                            Activity activity = bookmarkSettingsFragment.getActivity();
                            String str = r3;
                            List list2 = r4;
                            boolean z = false;
                            boolean z2 = list2 != null && list2.contains(1);
                            List list22 = r4;
                            if (list22 != null && list22.contains(2)) {
                                z = true;
                            }
                            this.path = bookmarkManager.exportBookmarks(activity, str, z2, z);
                            return null;
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r4) {
                            super.onPostExecute(r4);
                            Utils.showSnackbar(BookmarkSettingsFragment.this.getActivity(), BookmarkSettingsFragment.this.getActivity().getString(R.string.bookmark_export_path) + ' ' + this.path);
                        }
                    }.execute();
                    return;
                }
            }
        }
        d43.m4315(getActivity(), getString(R.string.some_error_occurred_try_again), 1);
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        addPreferencesFromResource(R.xml.preference_bookmarks);
        Activity activity = getActivity();
        this.mActivity = activity;
        this.mSync = new BookmarkLocalSync(activity);
        initPrefs();
        t80.m9254().m9263(getActivity(), REQUIRED_PERMISSIONS, null);
        try {
            if (getArguments() != null) {
                this.settingInfo = (AppSettingInfo) getArguments().getParcelable("ext_app_setting");
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mActivity = null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:11:0x0084
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(android.preference.Preference r4, java.lang.Object r5) {
        /*
            r3 = this;
            r0 = 1
            if (r5 == 0) goto L85
            r1 = 0
            java.lang.String r4 = r4.getKey()     // Catch: java.lang.Throwable -> L84
            int r2 = r4.hashCode()     // Catch: java.lang.Throwable -> L84
            switch(r2) {
                case -931132354: goto L6b;
                case -533550094: goto L48;
                case -239310947: goto L2f;
                case 1636068878: goto L11;
                default: goto Lf;
            }     // Catch: java.lang.Throwable -> L84
        Lf:
            goto L84
        L11:
            java.lang.String r2 = "bm_item_width"
            boolean r4 = r4.equals(r2)     // Catch: java.lang.Throwable -> L84
            if (r4 == 0) goto L84
            android.app.Activity r4 = r3.getActivity()     // Catch: java.lang.Throwable -> L84
            i.ox0 r4 = i.d43.m4567(r4)     // Catch: java.lang.Throwable -> L84
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L84
            int r5 = i.d43.m4499(r1, r5)     // Catch: java.lang.Throwable -> L84
            r4.f11330 = r5     // Catch: java.lang.Throwable -> L84
            r3.updateBookmarkItemWidthSummary()     // Catch: java.lang.Throwable -> L84
            goto L85
        L2f:
            java.lang.String r2 = "bookmark_show_folders_first"
            boolean r4 = r4.equals(r2)     // Catch: java.lang.Throwable -> L84
            if (r4 == 0) goto L84
            android.app.Activity r3 = r3.getActivity()     // Catch: java.lang.Throwable -> L84
            i.ox0 r3 = i.d43.m4567(r3)     // Catch: java.lang.Throwable -> L84
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L84
            boolean r4 = r5.booleanValue()     // Catch: java.lang.Throwable -> L84
            r3.f10950 = r4     // Catch: java.lang.Throwable -> L84
            goto L85
        L48:
            java.lang.String r2 = "exclude_bookmark_search_sug"
            boolean r4 = r4.equals(r2)     // Catch: java.lang.Throwable -> L84
            if (r4 == 0) goto L84
            android.app.Activity r4 = r3.getActivity()     // Catch: java.lang.Throwable -> L84
            i.ox0 r4 = i.d43.m4567(r4)     // Catch: java.lang.Throwable -> L84
            r2 = r5
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L84
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L84
            r4.f11347 = r2     // Catch: java.lang.Throwable -> L84
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L84
            boolean r4 = r5.booleanValue()     // Catch: java.lang.Throwable -> L84
            r3.updateBookmarkletSearchSuggestionEnabled(r4)     // Catch: java.lang.Throwable -> L84
            goto L85
        L6b:
            java.lang.String r2 = "allow_bookmarklet_search_sug"
            boolean r4 = r4.equals(r2)     // Catch: java.lang.Throwable -> L84
            if (r4 == 0) goto L84
            android.app.Activity r3 = r3.getActivity()     // Catch: java.lang.Throwable -> L84
            i.ox0 r3 = i.d43.m4567(r3)     // Catch: java.lang.Throwable -> L84
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L84
            boolean r4 = r5.booleanValue()     // Catch: java.lang.Throwable -> L84
            r3.f11349 = r4     // Catch: java.lang.Throwable -> L84
            goto L85
        L84:
            r0 = r1
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: acr.browser.lightning.fragment.BookmarkSettingsFragment.onPreferenceChange(android.preference.Preference, java.lang.Object):boolean");
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        String key = preference.getKey();
        key.getClass();
        char c = 65535;
        switch (key.hashCode()) {
            case 835890320:
                if (key.equals(SETTINGS_IMPORT)) {
                    c = 0;
                    break;
                }
                break;
            case 1328916585:
                if (key.equals(SETTINGS_DELETE_BOOKMARKS)) {
                    c = 1;
                    break;
                }
                break;
            case 2129440097:
                if (key.equals(SETTINGS_EXPORT)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                try {
                    startActivityForResult(new Intent(getActivity(), (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor).putExtra("path", mPath.getAbsolutePath()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor);
                    break;
                } catch (Exception e) {
                    d43.m4315(getActivity(), e.getMessage(), 1);
                    break;
                }
            case 1:
                showDeleteBookmarksDialog();
                break;
            case 2:
                View inflate = getActivity().getLayoutInflater().inflate(R.layout.dialog_export_bookmarks, (ViewGroup) null);
                ETextView eTextView = (ETextView) inflate.findViewById(R.id.type_label);
                RadioButton radioButton = (RadioButton) inflate.findViewById(R.id.rbHtml);
                CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cbJavascript);
                checkBox.setText(getString(R.string.export_x, getString(R.string.bookmarklet)));
                eTextView.setText(getString(R.string.export_x, getString(R.string.type)));
                new ei1(getActivity()).title(getString(R.string.export_x, getString(R.string.action_bookmarks))).canceledOnTouchOutside(false).customView(inflate, false).positiveText(R.string.export).negativeText(R.string.action_cancel).onPositive(new m1(this, radioButton, checkBox, 7)).show();
                break;
            default:
                return false;
        }
        return true;
    }

    @Override // android.app.Fragment
    public void onResume() {
        BookmarkSettingsFragment bookmarkSettingsFragment;
        ListView listView;
        super.onResume();
        try {
            AppSettingInfo appSettingInfo = this.settingInfo;
            if (appSettingInfo != null) {
                int i2 = appSettingInfo.f17542;
                int i3 = appSettingInfo.f17543;
                int i4 = appSettingInfo.f17554;
                int i5 = appSettingInfo.f17555;
                if (getView() == null || i2 < 0 || (listView = (ListView) getView().findViewById(android.R.id.list)) == null) {
                    bookmarkSettingsFragment = this;
                } else {
                    bookmarkSettingsFragment = this;
                    listView.postDelayed(new ci(bookmarkSettingsFragment, i2, listView, i3, i4, i5), 250L);
                }
                bookmarkSettingsFragment.settingInfo = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
