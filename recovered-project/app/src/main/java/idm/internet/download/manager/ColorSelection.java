package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.view.ESearchView;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rengwuxian.materialedittext.ERecyclerView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.bi1;
import i.cs;
import i.d43;
import i.ei1;
import i.gs;
import i.hs;
import i.is;
import i.jk;
import i.k9;
import i.ox0;
import i.rz0;
import i.ti;
import i.v3;
import i.vs1;
import idm.internet.download.manager.ColorSelection;
import idm.internet.download.manager.CustomColor;
import java.util.ArrayList;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ColorSelection extends MyAppCompatActivity implements cs {

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ int f17589 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public MyTextView f17590;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String f17591;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public EditText f17592;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public k9 f17593;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Integer f17595;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f17594 = false;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f17596 = false;

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.c01, i.o01
    public final boolean isDarkTheme() {
        int i2;
        return this.f17594 || (i2 = d43.m4567(getApplicationContext()).f11017) == 1 || i2 == 3;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        String stringExtra;
        ox0 m4567 = d43.m4567(getApplicationContext());
        m4567.f11019 = m4567.f11018;
        m4567.f11018 = m4567.f11017;
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            if (intent == null) {
                stringExtra = null;
            } else {
                try {
                    stringExtra = intent.getStringExtra("result");
                } catch (Throwable unused) {
                    return;
                }
            }
            int i4 = 1;
            if (d43.m4749(stringExtra)) {
                d43.m4315(getApplicationContext(), i2 == 14 ? getString(R.string.invalid_file) : getString(R.string.invalid_path), 1);
                return;
            }
            if (i2 == 13) {
                new is(this, this, stringExtra, 0).execute();
            } else if (i2 == 14) {
                try {
                    new is(this, this, stringExtra, i4).execute();
                } catch (Throwable th) {
                    d43.m4315(getApplicationContext(), th.getMessage(), 1);
                }
            }
        }
    }

    @Override // i.cs
    public final void onColorSelected(int i2, int i3) {
        try {
            k9 k9Var = this.f17593;
            ArrayList arrayList = (ArrayList) k9Var.f8276;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (((CustomColor) arrayList.get(i4)).f17600 == i2) {
                    CustomColor customColor = (CustomColor) arrayList.get(i4);
                    customColor.f17598 = i3;
                    customColor.f17604 = true;
                    k9Var.notifyItemChanged(i4);
                    return;
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        rz0.m9050();
        ox0 m4567 = d43.m4567(getApplicationContext());
        m4567.f11019 = m4567.f11018;
        m4567.f11018 = m4567.f11017;
        BrowserApp.initApp(getApplication(), getApplicationContext());
        this.f17594 = getIntent() != null ? getIntent().getBooleanExtra("dark", isDarkTheme()) : isDarkTheme();
        super.onCreate(bundle);
        final int i2 = 1;
        final int i3 = 0;
        this.f17596 = getIntent() != null && getIntent().getBooleanExtra("show", false);
        setContentView(R.layout.activity_color_selection);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        ERecyclerView eRecyclerView = (ERecyclerView) findViewById(R.id.color_list);
        FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(R.id.fab);
        MyTextView myTextView = (MyTextView) findViewById(R.id.noRecord);
        this.f17590 = myTextView;
        myTextView.setTextColor(d43.m4483(getApplicationContext()));
        this.f17593 = new k9(this, m10502());
        eRecyclerView.setItemAnimator(null);
        eRecyclerView.setLayoutManager(new LinearLayoutManager());
        eRecyclerView.setAdapter(this.f17593);
        Intent intent = getIntent();
        toolbar.setTitle((intent == null || d43.m4749(intent.getStringExtra("name"))) ? getString(R.string.theme_custom) : intent.getStringExtra("name"));
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.fs

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ColorSelection f5733;

            {
                this.f5733 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                ColorSelection colorSelection = this.f5733;
                if (i4 == 0) {
                    int i5 = ColorSelection.f17589;
                    try {
                        colorSelection.finish();
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                int i6 = ColorSelection.f17589;
                nx0 m4566 = d43.m4566(colorSelection.getApplicationContext());
                String str = colorSelection.f17594 ? "theme_custom_dark_colors" : "theme_custom_light_colors";
                ArrayList arrayList = (ArrayList) colorSelection.f17593.f8278;
                StringBuilder sb = new StringBuilder();
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    CustomColor customColor = (CustomColor) arrayList.get(i7);
                    if (customColor.f17604) {
                        if (sb.length() > 0) {
                            sb.append(",");
                        }
                        sb.append("color_");
                        sb.append(customColor.f17600);
                        sb.append(":");
                        sb.append(customColor.f17598);
                    }
                }
                m4566.m7590(str, sb.toString());
                colorSelection.f17596 = true;
                colorSelection.finish();
            }
        });
        floatingActionButton.setOnClickListener(new View.OnClickListener(this) { // from class: i.fs

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ColorSelection f5733;

            {
                this.f5733 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                ColorSelection colorSelection = this.f5733;
                if (i4 == 0) {
                    int i5 = ColorSelection.f17589;
                    try {
                        colorSelection.finish();
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                int i6 = ColorSelection.f17589;
                nx0 m4566 = d43.m4566(colorSelection.getApplicationContext());
                String str = colorSelection.f17594 ? "theme_custom_dark_colors" : "theme_custom_light_colors";
                ArrayList arrayList = (ArrayList) colorSelection.f17593.f8278;
                StringBuilder sb = new StringBuilder();
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    CustomColor customColor = (CustomColor) arrayList.get(i7);
                    if (customColor.f17604) {
                        if (sb.length() > 0) {
                            sb.append(",");
                        }
                        sb.append("color_");
                        sb.append(customColor.f17600);
                        sb.append(":");
                        sb.append(customColor.f17598);
                    }
                }
                m4566.m7590(str, sb.toString());
                colorSelection.f17596 = true;
                colorSelection.finish();
            }
        });
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        if (menu != null) {
            menu.clear();
        }
        getMenuInflater().inflate(R.menu.menu_custom_theme, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(findItem, m7873.intValue());
        }
        ESearchView eSearchView = (ESearchView) findItem.getActionView();
        EditText editText = (EditText) eSearchView.findViewById(R.id.search_src_text);
        this.f17592 = editText;
        Integer m7844 = d43.m4567(getApplicationContext()).m7844(null);
        if (m7844 != null) {
            d43.m4226(editText, m7844.intValue());
        }
        if (m7873 != null) {
            try {
                ImageView imageView = (ImageView) eSearchView.findViewById(R.id.search_close_btn);
                if (imageView != null) {
                    imageView.setColorFilter(m7873.intValue());
                }
                if (editText != null) {
                    editText.setTextColor(m7873.intValue());
                    editText.setHintTextColor(m7873.intValue() & (-2130706433));
                }
            } catch (Throwable unused) {
            }
        }
        if (editText != null) {
            editText.setHint(R.string.hint_search);
            if (m7873 == null) {
                editText.setHintTextColor(editText.getCurrentTextColor() & (-2130706433));
            }
        } else {
            eSearchView.setQueryHint(getString(R.string.search_hint));
        }
        eSearchView.setOnQueryTextListener(new gs(this, eSearchView));
        findItem.setOnActionExpandListener(new v3(2, this, eSearchView));
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f17592 = null;
        if (this.f17596) {
            d43.m4561(getApplicationContext(), true);
            rz0.m9053(getApplicationContext());
        }
        super.onDestroy();
    }

    @Override // i.cs
    public final void onDialogCancelClicked(int i2) {
    }

    @Override // i.cs
    public final void onDialogDismissed(int i2) {
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ei1 positiveText;
        Intent putExtra;
        int itemId = menuItem.getItemId();
        int i2 = 0;
        if (itemId != R.id.action_reset) {
            int i3 = 13;
            if (itemId == R.id.action_export_theme) {
                ox0 m4567 = d43.m4567(getApplicationContext());
                m4567.f11018 = m4567.f11019;
                putExtra = new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140);
            } else if (itemId == R.id.action_import_theme) {
                ox0 m45672 = d43.m4567(getApplicationContext());
                m45672.f11018 = m45672.f11019;
                putExtra = new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor);
                i3 = 14;
            } else {
                if (itemId == R.id.action_share_theme) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append(d43.m4601());
                        sb.append("/1DM_Theme_");
                        sb.append(this.f17594 ? "Dark-" : "Light-");
                        sb.append(d43.f4175.format(new Date()));
                        sb.append(".txt");
                        new hs(i2, this, this, sb.toString()).execute();
                        return true;
                    } catch (Throwable th) {
                        d43.m4315(getApplicationContext(), th.getMessage(), 1);
                        return true;
                    }
                }
                if (itemId != R.id.action_submit_theme) {
                    if (itemId == R.id.action_download_theme) {
                        PreviewBottomSheet.newInstance("https://www.apps2sd.info/themes/?dark=".concat(this.f17594 ? HomeTabInfo.ALL_FRAG_POS : "0"), Boolean.TRUE, null, null, false, d43.m4567(getApplicationContext()).f11258).show(this);
                        return true;
                    }
                    if (itemId == R.id.action_about) {
                        ox0 m45673 = d43.m4567(this);
                        String str = this.f17594 ? m45673.f11269 : m45673.f11280;
                        ei1 title = new ei1(this).title(R.string.current_theme_details);
                        String string = getString(R.string.type);
                        String string2 = getString(this.f17594 ? R.string.theme_dark_custom : R.string.theme_light_custom);
                        String string3 = getString(R.string.hint_title);
                        ox0 m45674 = d43.m4567(this);
                        String m4429 = d43.m4429(this.f17594 ? m45674.f11271 : m45674.f11278, "-");
                        String string4 = getString(R.string.author_name);
                        ox0 m45675 = d43.m4567(this);
                        Spanned fromHtml = Html.fromHtml(TextUtils.concat(string, "<b>: ", string2, "</b><br />", string3, "<b>: ", m4429, "</b><br />", string4, "<b>: ", d43.m4429(this.f17594 ? m45675.f11268 : m45675.f11279, "-"), "</b><br />", getString(R.string.theme_link)).toString());
                        CharSequence m4327 = d43.m4327(": ");
                        ox0 m45676 = d43.m4567(this);
                        positiveText = title.content(TextUtils.concat(fromHtml, m4327, d43.m4327(d43.m4425(rz0.m8986(this, this.f17594 ? m45676.f11274 : m45676.f11270), "-")), Html.fromHtml(TextUtils.concat((TextUtils.isEmpty(str) || str.length() < 30) ? "<br />" : "<br /><br />", getString(R.string.description), "<b>: ", d43.m4429(str, "-")).toString()))).positiveText(getString(R.string.close));
                    }
                    return true;
                }
                String m10503 = m10503();
                if (d43.m4749(m10503)) {
                    positiveText = new ei1(this).canceledOnTouchOutside(false).title(getString(R.string.title_error) + "!").content(getString(R.string.err_theme_missing)).positiveText(getString(R.string.action_ok));
                } else {
                    View inflate = getLayoutInflater().inflate(R.layout.submit_theme_layout, (ViewGroup) null, false);
                    ((MyTextView) inflate.findViewById(R.id.note)).setTextColor(d43.m4483(getApplicationContext()));
                    MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.title);
                    MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.description);
                    MaterialEditText materialEditText3 = (MaterialEditText) inflate.findViewById(R.id.author);
                    MaterialEditText materialEditText4 = (MaterialEditText) inflate.findViewById(R.id.email);
                    positiveText = new ei1(this).autoDismiss(false).canceledOnTouchOutside(false).title(getString(R.string.submit_theme) + "!").customView(inflate, false).negativeText(getString(R.string.action_cancel)).positiveText(getString(R.string.action_submit)).onPositive(new ti((Object) this, (Object) materialEditText, (KeyEvent.Callback) materialEditText2, (Object) materialEditText3, (Object) materialEditText4, (Object) m10503, 2)).onNegative(new jk(19));
                }
            }
            startActivityForResult(putExtra, i3);
            return true;
        }
        positiveText = new ei1(this).canceledOnTouchOutside(false).title(getString(R.string.confirm)).content(getString(R.string.q_reset_colors)).negativeText(getString(R.string.action_cancel)).positiveText(getString(R.string.action_yes)).onPositive(new bi1(this, 20));
        positiveText.show();
        return true;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final String m10501(boolean z, boolean z2) {
        if (z2) {
            return vs1.m9757(new StringBuilder("<b>"), z ? getString(R.string.theme_dark) : getString(R.string.theme_light), "</b>");
        }
        return z ? getString(R.string.theme_dark) : getString(R.string.theme_light);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final ArrayList m10502() {
        ArrayList arrayList = new ArrayList();
        CustomColor customColor = new CustomColor(this, 29, R.string.status_bar_color_title, R.string.status_bar_color_desc, m10504(29, false));
        customColor.m10505(getApplicationContext());
        arrayList.add(customColor);
        CustomColor customColor2 = new CustomColor(this, 30, R.string.navigation_bar_color_title, R.string.navigation_bar_color_desc, m10504(30, false));
        customColor2.m10505(getApplicationContext());
        arrayList.add(customColor2);
        CustomColor customColor3 = new CustomColor(this, 1, R.string.toolbar_color_title, R.string.toolbar_color_desc, m10504(1, false));
        customColor3.m10505(getApplicationContext());
        arrayList.add(customColor3);
        CustomColor customColor4 = new CustomColor(this, 2, R.string.toolbar_text_color_title, R.string.toolbar_text_color_desc, m10504(2, false));
        customColor4.m10505(getApplicationContext());
        arrayList.add(customColor4);
        CustomColor customColor5 = new CustomColor(this, 4, R.string.icon_color_title, R.string.icon_color_desc, m10504(4, false));
        customColor5.m10505(getApplicationContext());
        arrayList.add(customColor5);
        CustomColor customColor6 = new CustomColor(this, 3, R.string.background_color_title, R.string.background_color_desc, m10504(3, false));
        customColor6.m10505(getApplicationContext());
        arrayList.add(customColor6);
        CustomColor customColor7 = new CustomColor(this, 40, R.string.background_dialog_color_title, R.string.background_dialog_color_desc, m10504(40, false));
        customColor7.m10505(getApplicationContext());
        arrayList.add(customColor7);
        CustomColor customColor8 = new CustomColor(this, 5, R.string.background_popup_color_title, R.string.background_popup_color_desc, m10504(5, false));
        customColor8.m10505(getApplicationContext());
        arrayList.add(customColor8);
        CustomColor customColor9 = new CustomColor(this, 6, R.string.popup_text_color_title, R.string.popup_text_color_desc, m10504(6, false));
        customColor9.m10505(getApplicationContext());
        arrayList.add(customColor9);
        CustomColor customColor10 = new CustomColor(this, 39, R.string.popup_icon_color_title, R.string.popup_icon_color_desc, m10504(39, false));
        customColor10.m10505(getApplicationContext());
        arrayList.add(customColor10);
        CustomColor customColor11 = new CustomColor(this, 7, R.string.primary_color_title, R.string.primary_color_desc, m10504(7, false));
        customColor11.m10505(getApplicationContext());
        arrayList.add(customColor11);
        CustomColor customColor12 = new CustomColor(this, 8, R.string.accent_color_title, R.string.accent_color_desc, m10504(8, false));
        customColor12.m10505(getApplicationContext());
        arrayList.add(customColor12);
        CustomColor customColor13 = new CustomColor(this, 33, R.string.fab_color_title, R.string.fab_color_desc, m10504(33, false));
        customColor13.m10505(getApplicationContext());
        arrayList.add(customColor13);
        CustomColor customColor14 = new CustomColor(this, 16, R.string.text_color_title, R.string.text_color_desc, m10504(16, false));
        customColor14.m10505(getApplicationContext());
        arrayList.add(customColor14);
        CustomColor customColor15 = new CustomColor(this, 22, R.string.text_color_disabled_title, R.string.text_color_disabled_desc, m10504(22, false));
        customColor15.m10505(getApplicationContext());
        arrayList.add(customColor15);
        CustomColor customColor16 = new CustomColor(this, 17, R.string.edittext_color_title, R.string.edittext_color_desc, m10504(17, false));
        customColor16.m10505(getApplicationContext());
        arrayList.add(customColor16);
        CustomColor customColor17 = new CustomColor(this, 23, R.string.success_color_toast_title, R.string.success_color_toast_desc, m10504(23, false));
        customColor17.m10505(getApplicationContext());
        arrayList.add(customColor17);
        CustomColor customColor18 = new CustomColor(this, 13, R.string.success_color_title, R.string.success_color_desc, m10504(13, false));
        customColor18.m10505(getApplicationContext());
        arrayList.add(customColor18);
        CustomColor customColor19 = new CustomColor(this, 24, R.string.failure_color_toast_title, R.string.failure_color_toast_desc, m10504(24, false));
        customColor19.m10505(getApplicationContext());
        arrayList.add(customColor19);
        CustomColor customColor20 = new CustomColor(this, 14, R.string.failure_color_title, R.string.failure_color_desc, m10504(14, false));
        customColor20.m10505(getApplicationContext());
        arrayList.add(customColor20);
        CustomColor customColor21 = new CustomColor(this, 34, R.string.progressview_background_color_title, R.string.progressview_background_color_desc, m10504(34, false));
        customColor21.m10505(getApplicationContext());
        arrayList.add(customColor21);
        CustomColor customColor22 = new CustomColor(this, 9, R.string.progressview_normal_color_title, R.string.progressview_normal_color_desc, m10504(9, false));
        customColor22.m10505(getApplicationContext());
        arrayList.add(customColor22);
        CustomColor customColor23 = new CustomColor(this, 10, R.string.progressview_text_color_title, R.string.progressview_text_color_desc, m10504(10, false));
        customColor23.m10505(getApplicationContext());
        arrayList.add(customColor23);
        CustomColor customColor24 = new CustomColor(this, 32, R.string.progressview_pause_color_title, R.string.progressview_pause_color_desc, m10504(32, false));
        customColor24.m10505(getApplicationContext());
        arrayList.add(customColor24);
        CustomColor customColor25 = new CustomColor(this, 31, R.string.progressview_finish_color_title, R.string.progressview_finish_color_desc, m10504(31, false));
        customColor25.m10505(getApplicationContext());
        arrayList.add(customColor25);
        CustomColor customColor26 = new CustomColor(this, 11, R.string.progressview_error_color_title, R.string.progressview_error_color_desc, m10504(11, false));
        customColor26.m10505(getApplicationContext());
        arrayList.add(customColor26);
        CustomColor customColor27 = new CustomColor(this, 12, R.string.progressview_selection_color_title, R.string.progressview_selection_color_desc, m10504(12, false));
        customColor27.m10505(getApplicationContext());
        arrayList.add(customColor27);
        CustomColor customColor28 = new CustomColor(this, 15, R.string.vpn_offer_color_title, R.string.vpn_offer_color_desc, m10504(15, false));
        customColor28.m10505(getApplicationContext());
        arrayList.add(customColor28);
        CustomColor customColor29 = new CustomColor(this, 18, R.string.tab_active_text_color_title, R.string.tab_active_text_color_desc, m10504(18, false));
        customColor29.m10505(getApplicationContext());
        arrayList.add(customColor29);
        CustomColor customColor30 = new CustomColor(this, 19, R.string.tab_inactive_text_color_title, R.string.tab_inactive_text_color_desc, m10504(19, false));
        customColor30.m10505(getApplicationContext());
        arrayList.add(customColor30);
        CustomColor customColor31 = new CustomColor(this, 20, R.string.tab_selection_color_title, R.string.tab_selection_color_desc, m10504(20, false));
        customColor31.m10505(getApplicationContext());
        arrayList.add(customColor31);
        CustomColor customColor32 = new CustomColor(this, 21, R.string.divider_color_title, R.string.divider_color_desc, m10504(21, false));
        customColor32.m10505(getApplicationContext());
        arrayList.add(customColor32);
        CustomColor customColor33 = new CustomColor(this, 25, R.string.add_link_menu_color_title, R.string.add_link_menu_color_desc, m10504(25, false));
        customColor33.m10505(getApplicationContext());
        arrayList.add(customColor33);
        CustomColor customColor34 = new CustomColor(this, 26, R.string.clipboard_menu_color_title, R.string.clipboard_menu_color_desc, m10504(26, false));
        customColor34.m10505(getApplicationContext());
        arrayList.add(customColor34);
        CustomColor customColor35 = new CustomColor(this, 27, R.string.import_text_menu_color_title, R.string.import_text_menu_color_desc, m10504(27, false));
        customColor35.m10505(getApplicationContext());
        arrayList.add(customColor35);
        CustomColor customColor36 = new CustomColor(this, 28, R.string.overlay_color_title, R.string.overlay_color_desc, m10504(28, false));
        customColor36.m10505(getApplicationContext());
        arrayList.add(customColor36);
        CustomColor customColor37 = new CustomColor(this, 36, R.string.browser_address_bar_inner_background_color_title, R.string.browser_address_bar_inner_background_color_desc, m10504(36, false));
        customColor37.m10505(getApplicationContext());
        arrayList.add(customColor37);
        CustomColor customColor38 = new CustomColor(this, 37, R.string.browser_address_bar_progress_color_title, R.string.browser_address_bar_progress_color_desc, m10504(37, false));
        customColor38.m10505(getApplicationContext());
        arrayList.add(customColor38);
        CustomColor customColor39 = new CustomColor(this, 35, R.string.browser_address_bar_focus_overlay_color_title, R.string.browser_address_bar_focus_overlay_color_desc, m10504(35, false));
        customColor39.m10505(getApplicationContext());
        arrayList.add(customColor39);
        CustomColor customColor40 = new CustomColor(this, 38, R.string.browser_current_tab_selection_color_title, R.string.browser_current_tab_selection_color_desc, m10504(38, false));
        customColor40.m10505(getApplicationContext());
        arrayList.add(customColor40);
        return arrayList;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final String m10503() {
        try {
            return d43.m4566(getApplicationContext()).m7603(this.f17594 ? "theme_custom_dark_colors" : "theme_custom_light_colors", "");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x037e, code lost:
    
        if (r11.f17594 != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0410, code lost:
    
        if (r11.f17594 != false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ac, code lost:
    
        if (i.rz0.m9013(getApplicationContext()) != false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0417, code lost:
    
        return r13.getColor(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0412, code lost:
    
        r12 = r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0028. Please report as an issue. */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m10504(int i2, boolean z) {
        int intValue;
        Integer m7872;
        int i3;
        int i4;
        Resources resources;
        int i5;
        int i6;
        Integer num = 0;
        int defaultColor = new TextView(this).getTextColors().getDefaultColor();
        Integer num2 = null;
        switch (i2) {
            case 1:
                if (!z) {
                    ox0 m4567 = d43.m4567(getApplicationContext());
                    try {
                        num2 = getColorFromAttr(android.R.attr.colorPrimary);
                    } catch (Throwable unused) {
                    }
                    m7872 = m4567.m7872(num2);
                    intValue = m7872.intValue();
                    return intValue;
                }
                num2 = getColorFromAttr(android.R.attr.colorPrimary);
                intValue = num2.intValue();
                return intValue;
            case 2:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7873(Integer.valueOf(getResources().getColor(R.color.white)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(R.color.white);
            case 3:
                Integer colorFromAttr = z ? getColorFromAttr(android.R.attr.windowBackground) : d43.m4567(getApplicationContext()).m7838(getColorFromAttr(android.R.attr.windowBackground));
                this.f17595 = colorFromAttr;
                return colorFromAttr.intValue();
            case 4:
                if (z) {
                    return 0;
                }
                m7872 = d43.m4567(getApplicationContext()).m7856(num);
                intValue = m7872.intValue();
                return intValue;
            case 5:
                i3 = R.color.background_material_light_app;
                i4 = R.color.background_material_dark_app;
                if (!z) {
                    ox0 m45672 = d43.m4567(getApplicationContext());
                    Resources resources2 = getResources();
                    if (this.f17594) {
                        i3 = R.color.background_material_dark_app;
                    }
                    m7872 = m45672.m7860(Integer.valueOf(resources2.getColor(i3)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                resources = getResources();
                break;
            case 6:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7854(Integer.valueOf(defaultColor));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return defaultColor;
            case 7:
                if (!z) {
                    ox0 m45673 = d43.m4567(getApplicationContext());
                    try {
                        num2 = getColorFromAttr(android.R.attr.colorPrimary);
                    } catch (Throwable unused2) {
                    }
                    m7872 = m45673.m7855(num2);
                    intValue = m7872.intValue();
                    return intValue;
                }
                num2 = getColorFromAttr(android.R.attr.colorPrimary);
                intValue = num2.intValue();
                return intValue;
            case 8:
                if (!z) {
                    ox0 m45674 = d43.m4567(getApplicationContext());
                    try {
                        num2 = getColorFromAttr(android.R.attr.colorAccent);
                    } catch (Throwable unused3) {
                    }
                    m7872 = m45674.m7844(num2);
                    intValue = m7872.intValue();
                    return intValue;
                }
                getColorFromAttr(android.R.attr.colorAccent);
                break;
            case 9:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7882(getColorFromAttr(R.attr.progressViewColor));
                    intValue = m7872.intValue();
                    return intValue;
                }
                m7872 = getColorFromAttr(R.attr.progressViewColor);
                intValue = m7872.intValue();
                return intValue;
            case 10:
                i5 = R.attr.progressViewTextColor;
                if (!z) {
                    ox0 m45675 = d43.m4567(getApplicationContext());
                    if (this.f17594) {
                        defaultColor = getColorFromAttr(R.attr.progressViewTextColor).intValue();
                    }
                    m7872 = m45675.m7885(Integer.valueOf(defaultColor));
                    intValue = m7872.intValue();
                    return intValue;
                }
                break;
            case 11:
                i6 = R.color.progressview_error;
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7887(Integer.valueOf(getResources().getColor(R.color.progressview_error)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(i6);
            case 12:
                i6 = R.color.progressview_selection;
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7880(Integer.valueOf(getResources().getColor(R.color.progressview_selection)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(i6);
            case 13:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7884(Integer.valueOf(getResources().getColor(R.color.successColor)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(R.color.successColor);
            case 14:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7858(Integer.valueOf(getResources().getColor(R.color.failureColor)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(R.color.failureColor);
            case 15:
                i6 = R.color.vpnHeader;
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7871(Integer.valueOf(getResources().getColor(R.color.vpnHeader)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(i6);
            case 16:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7879(Integer.valueOf(defaultColor));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return defaultColor;
            case 17:
                i5 = R.attr.editTextTextColor;
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7863(getColorFromAttr(R.attr.editTextTextColor));
                    intValue = m7872.intValue();
                    return intValue;
                }
                m7872 = getColorFromAttr(i5);
                intValue = m7872.intValue();
                return intValue;
            case 18:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7874(Integer.valueOf(getResources().getColor(R.color.white)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(R.color.white);
            case 19:
                i6 = R.color.tabNotSelected;
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7875(Integer.valueOf(getResources().getColor(R.color.tabNotSelected)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(i6);
            case 20:
                i6 = R.color.tabIndicator;
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7878(Integer.valueOf(getResources().getColor(R.color.tabIndicator)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(i6);
            case 21:
                i5 = R.attr.layoutDivider;
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7862(getColorFromAttr(R.attr.layoutDivider));
                    intValue = m7872.intValue();
                    return intValue;
                }
                m7872 = getColorFromAttr(i5);
                intValue = m7872.intValue();
                return intValue;
            case 22:
                if (z) {
                    return d43.m4259(null, this.f17595, this.f17594 ? 3 : 2);
                }
                m7872 = d43.m4567(getApplicationContext()).m7877(Integer.valueOf(defaultColor));
                intValue = m7872.intValue();
                return intValue;
            case 23:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7876(Integer.valueOf(getResources().getColor(R.color.successColor)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(R.color.successColor);
            case 24:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7859(Integer.valueOf(getResources().getColor(R.color.failureColor)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(R.color.failureColor);
            case 25:
                i6 = R.color.primary;
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7867(Integer.valueOf(getResources().getColor(R.color.primary)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(i6);
            case 26:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7868(Integer.valueOf(getResources().getColor(R.color.failureColor)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(R.color.failureColor);
            case 27:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7865(Integer.valueOf(getResources().getColor(R.color.successColor)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(R.color.successColor);
            case 28:
                i6 = R.color.transparent_cccccc;
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).O(Integer.valueOf(getResources().getColor(R.color.transparent_cccccc)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                return getResources().getColor(i6);
            case 29:
                m7872 = z ? getPrimaryColorDark() : d43.m4567(getApplicationContext()).m7883(getPrimaryColorDark());
                intValue = m7872.intValue();
                return intValue;
            case 30:
                if (z) {
                    try {
                        num = getColorFromAttr(android.R.attr.navigationBarColor);
                    } catch (Throwable unused4) {
                    }
                    return num.intValue();
                }
                ox0 m45676 = d43.m4567(getApplicationContext());
                try {
                    num = getColorFromAttr(android.R.attr.navigationBarColor);
                } catch (Throwable unused5) {
                }
                m7872 = m45676.m7857(num);
                intValue = m7872.intValue();
                return intValue;
            case 31:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7886(getColorFromAttr(R.attr.progressViewColor));
                    intValue = m7872.intValue();
                    return intValue;
                }
                m7872 = getColorFromAttr(R.attr.progressViewColor);
                intValue = m7872.intValue();
                return intValue;
            case 32:
                if (!z) {
                    m7872 = d43.m4567(getApplicationContext()).m7881(getColorFromAttr(R.attr.progressViewColor));
                    intValue = m7872.intValue();
                    return intValue;
                }
                m7872 = getColorFromAttr(R.attr.progressViewColor);
                intValue = m7872.intValue();
                return intValue;
            case 33:
                if (!z) {
                    ox0 m45677 = d43.m4567(getApplicationContext());
                    try {
                        num2 = getColorFromAttr(android.R.attr.colorAccent);
                    } catch (Throwable unused6) {
                    }
                    m7872 = m45677.m7866(num2);
                    intValue = m7872.intValue();
                    return intValue;
                }
                getColorFromAttr(android.R.attr.colorAccent);
                break;
            case 34:
                if (z) {
                    return 0;
                }
                m7872 = d43.m4567(getApplicationContext()).m7853(num);
                intValue = m7872.intValue();
                return intValue;
            case 35:
                i3 = R.color.browser_overlay_light;
                i4 = R.color.browser_overlay_dark;
                if (!z) {
                    ox0 m45678 = d43.m4567(getApplicationContext());
                    Resources resources3 = getResources();
                    if (rz0.m9013(getApplicationContext())) {
                        i3 = R.color.browser_overlay_dark;
                    }
                    m7872 = m45678.m7839(Integer.valueOf(resources3.getColor(i3)));
                    intValue = m7872.intValue();
                    return intValue;
                }
                resources = getResources();
                break;
            case 36:
                if (z) {
                    return 0;
                }
                m7872 = d43.m4567(getApplicationContext()).m7851(num);
                intValue = m7872.intValue();
                return intValue;
            case 37:
                if (z) {
                    return -65536;
                }
                m7872 = d43.m4567(getApplicationContext()).m7849(-65536);
                intValue = m7872.intValue();
                return intValue;
            case 38:
                if (z) {
                    return 0;
                }
                m7872 = d43.m4567(getApplicationContext()).m7869(num);
                intValue = m7872.intValue();
                return intValue;
            case 39:
                if (z) {
                    return 0;
                }
                m7872 = d43.m4567(getApplicationContext()).m7861(num);
                intValue = m7872.intValue();
                return intValue;
            case 40:
                m7872 = z ? getColorFromAttr(android.R.attr.windowBackground) : d43.m4567(getApplicationContext()).m7864(d43.m4567(getApplicationContext()).m7838(getColorFromAttr(android.R.attr.windowBackground)));
                intValue = m7872.intValue();
                return intValue;
            default:
                return 0;
        }
    }
}
