package i;

import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.rengwuxian.materialedittext.EButton;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.MarginRelativeLayout;
import com.rengwuxian.materialedittext.NonCustomColorImageView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.UserScriptWebsiteSource;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sz2 extends r {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public NonCustomColorImageView f13686;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public NonCustomColorImageView f13687;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public TextView f13688;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public fd1 f13689;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public MarginRelativeLayout f13690;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public LinearLayout f13691;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public LinearLayout f13692;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public oz2 f13694;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public FrameLayout f13696;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public LinearLayout f13697;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final ArrayList f13695 = new ArrayList();

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final ArrayList f13693 = new ArrayList();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static boolean m9211(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str.trim().equalsIgnoreCase(str2.trim());
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m9212(sz2 sz2Var) {
        ArrayList arrayList = sz2Var.f13695;
        arrayList.clear();
        arrayList.add(new oz2(1, R.string.action));
        sz2Var.m9219(new oz2(3, R.string.userscript_sources), false);
    }

    @Override // i.r
    public final void configureSheet(p pVar) {
        pVar.f11424 = 16;
        pVar.f11425 = true;
        pVar.f11426 = true;
    }

    @Override // i.r, i.c01
    public final View getAnchorView() {
        MarginRelativeLayout marginRelativeLayout = this.f13690;
        View sheetView = getSheetView();
        HashMap hashMap = d43.O;
        return marginRelativeLayout == null ? sheetView : marginRelativeLayout;
    }

    @Override // i.r, i.c01
    public final View getElevatedAnchorView() {
        return this.f13697;
    }

    @Override // i.r
    public final View onCreateSheetView(q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        MarginRelativeLayout marginRelativeLayout = (MarginRelativeLayout) layoutInflater.inflate(R.layout.bottom_sheet_userscript_add, (ViewGroup) null, false);
        this.f13690 = marginRelativeLayout;
        return marginRelativeLayout;
    }

    @Override // i.r
    public final boolean onSheetBackPressed(q qVar) {
        m9213();
        return true;
    }

    @Override // i.r
    public final void onSheetViewCreated(q qVar, View view) {
        this.f13692 = (LinearLayout) view.findViewById(R.id.userscriptAddHeader);
        this.f13691 = (LinearLayout) view.findViewById(R.id.userscriptAddToolbar);
        this.f13686 = (NonCustomColorImageView) view.findViewById(R.id.userscriptAddBack);
        this.f13687 = (NonCustomColorImageView) view.findViewById(R.id.userscriptAddClose);
        this.f13688 = (TextView) view.findViewById(R.id.userscriptAddTitle);
        this.f13696 = (FrameLayout) view.findViewById(R.id.userscriptAddContent);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.userscriptAddActions);
        this.f13697 = linearLayout;
        applyStandardSheetChrome(this.f13692, this.f13691, this.f13688, new View[]{this.f13686, this.f13687}, this.f13696, linearLayout, new View[0]);
        this.f13687.setOnClickListener(new mz2(this, 4));
        this.f13686.setOnClickListener(new mz2(this, 5));
        m9219(new oz2(1, R.string.action), false);
    }

    @Override // i.r
    public final void onSheetViewDestroyed(q qVar, View view) {
        this.f13690 = null;
        this.f13692 = null;
        this.f13691 = null;
        this.f13686 = null;
        this.f13687 = null;
        this.f13688 = null;
        this.f13696 = null;
        this.f13697 = null;
        this.f13695.clear();
        this.f13694 = null;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m9213() {
        ArrayList arrayList = this.f13695;
        if (arrayList.isEmpty()) {
            dismiss();
        } else {
            m9219((oz2) arrayList.remove(arrayList.size() - 1), false);
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m9214(String str) {
        fd1 fd1Var = this.f13689;
        if (fd1Var != null) {
            UserScriptListActivity userScriptListActivity = (UserScriptListActivity) fd1Var.f5531;
            PreviewBottomSheet.newInstance(userScriptListActivity, str, userScriptListActivity.f18281).setOnDismissListener((DialogInterface.OnDismissListener) new i(userScriptListActivity, 9)).show(userScriptListActivity);
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final View m9215(String str, int i2, View.OnClickListener onClickListener) {
        View inflate = getSheetLayoutInflater().inflate(R.layout.row_userscript_add_action, (ViewGroup) this.f13696, false);
        EImageView eImageView = (EImageView) inflate.findViewById(R.id.actionIcon);
        ETextView eTextView = (ETextView) inflate.findViewById(R.id.actionTitle);
        m9220(eImageView, i2);
        eTextView.setText(str);
        inflate.setOnClickListener(onClickListener);
        return inflate;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int m9216(int i2, int i3) {
        return isSheetDarkTheme() ? i3 : i2;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final UserScriptWebsiteSource m9217(EditText editText, EditText editText2, boolean z, long j) {
        boolean z2;
        boolean z3;
        String trim = editText2.getText() == null ? "" : editText2.getText().toString().trim();
        if (TextUtils.isEmpty(trim) || !d43.m4277(trim)) {
            editText2.setError(getString(R.string.please_enter_valid_x, getString(R.string.website_address).toLowerCase(editText2.getResources().getConfiguration().locale)));
            z2 = true;
        } else {
            z2 = false;
        }
        String m4687 = d43.m4687(trim, false, false);
        if (!z) {
            if (z2) {
                return null;
            }
            return new UserScriptWebsiteSource(0L, null, m4687);
        }
        String trim2 = editText.getText() != null ? editText.getText().toString().trim() : "";
        if (TextUtils.isEmpty(trim2)) {
            editText.setError(getString(R.string.enter_x, getString(R.string.name).toLowerCase(editText.getResources().getConfiguration().locale)));
            z2 = true;
        }
        boolean isEmpty = TextUtils.isEmpty(trim2);
        ArrayList arrayList = this.f13693;
        if (!isEmpty) {
            String string = getString(R.string.custom_website);
            String string2 = getSheetContext().f11923.getApplicationContext().getString(R.string.custom_website);
            String string3 = getString(R.string.app_name_browser);
            String string4 = getSheetContext().f11923.getApplicationContext().getString(R.string.app_name_browser);
            if (!m9211(trim2, string) && !m9211(trim2, string2) && !m9211(trim2, string3) && !m9211(trim2, string4)) {
                List m7933 = d43.m4567(getSheetContext().f11923).m7933();
                if (m7933 != null) {
                    Iterator it = ((ArrayList) m7933).iterator();
                    while (it.hasNext()) {
                        yx2 yx2Var = (yx2) it.next();
                        if (yx2Var != null && m9211(trim2, yx2Var.f17012)) {
                            break;
                        }
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    UserScriptWebsiteSource userScriptWebsiteSource = (UserScriptWebsiteSource) it2.next();
                    if (userScriptWebsiteSource == null || userScriptWebsiteSource.getId() == j || !m9211(trim2, userScriptWebsiteSource.getTitle())) {
                    }
                }
            }
            editText.setError(getString(R.string.record_already_exists));
            z2 = true;
        }
        if (!TextUtils.isEmpty(m4687)) {
            List m79332 = d43.m4567(getSheetContext().f11923).m7933();
            if (m79332 != null) {
                Iterator it3 = ((ArrayList) m79332).iterator();
                while (it3.hasNext()) {
                    yx2 yx2Var2 = (yx2) it3.next();
                    if (yx2Var2 != null) {
                        String str = yx2Var2.f17013;
                        if ((TextUtils.isEmpty(m4687) || TextUtils.isEmpty(str)) ? false : d43.m4204(m4687.trim(), str.trim())) {
                            break;
                        }
                    }
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                UserScriptWebsiteSource userScriptWebsiteSource2 = (UserScriptWebsiteSource) it4.next();
                if (userScriptWebsiteSource2 != null && userScriptWebsiteSource2.getId() != j) {
                    String url = userScriptWebsiteSource2.getUrl();
                    if ((TextUtils.isEmpty(m4687) || TextUtils.isEmpty(url)) ? false : d43.m4204(m4687.trim(), url.trim())) {
                        editText2.setError(getString(R.string.record_already_exists));
                        z3 = true;
                    }
                }
            }
        }
        z3 = z2;
        if (z3) {
            return null;
        }
        return new UserScriptWebsiteSource(j, trim2, m4687);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m9218(UserScriptWebsiteSource userScriptWebsiteSource) {
        View inflate = getSheetLayoutInflater().inflate(R.layout.dialog_userscript_website_source, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.source_title);
        EditText editText2 = (EditText) inflate.findViewById(R.id.source_url);
        EButton eButton = (EButton) inflate.findViewById(R.id.userscriptSourceOpen);
        EButton eButton2 = (EButton) inflate.findViewById(R.id.userscriptSourceCancel);
        EButton eButton3 = (EButton) inflate.findViewById(R.id.userscriptSourceSave);
        if (userScriptWebsiteSource != null) {
            editText.setText(userScriptWebsiteSource.getTitle());
            editText2.setText(userScriptWebsiteSource.getUrl());
        }
        mi1 build = new ei1(getSheetActivity()).title(R.string.custom_website).autoDismiss(false).canceledOnTouchOutside(false).customView(inflate, false).build();
        eButton3.setOnClickListener(new c50(this, editText, editText2, userScriptWebsiteSource, build, 3));
        eButton2.setOnClickListener(new nr2(build, 4));
        eButton.setOnClickListener(new nk(this, editText, editText2, build, 10));
        build.show();
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m9219(oz2 oz2Var, boolean z) {
        View inflate;
        oz2 oz2Var2;
        if (z && (oz2Var2 = this.f13694) != null) {
            this.f13695.add(oz2Var2);
        }
        this.f13694 = oz2Var;
        this.f13696.removeAllViews();
        this.f13688.setText(getString(oz2Var.f11421));
        int i2 = 0;
        this.f13686.setVisibility(0);
        int i3 = 1;
        int i4 = 2;
        int i5 = 3;
        if (oz2Var.f11422 != 3) {
            inflate = getSheetLayoutInflater().inflate(R.layout.bottom_sheet_userscript_add_actions, (ViewGroup) this.f13696, false);
            LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.userscriptAddActionList);
            linearLayout.addView(m9215(getString(R.string.install_from_file), m9216(R.drawable.ic_action_browse_folder_light, R.drawable.ic_action_browse_folder_dark), new mz2(this, i2)));
            linearLayout.addView(m9215(getString(R.string.install_from_url), m9216(R.drawable.ic_action_link_light, R.drawable.ic_action_link_dark), new mz2(this, i3)));
            linearLayout.addView(m9215(getString(R.string.install_from_clipboard), m9216(R.drawable.ic_action_clipboard_light, R.drawable.ic_action_clipboard_dark), new mz2(this, i4)));
            linearLayout.addView(m9215(getString(R.string.browse_websites), m9216(R.drawable.ic_action_web_light, R.drawable.ic_action_web_dark), new mz2(this, i5)));
        } else {
            inflate = getSheetLayoutInflater().inflate(R.layout.bottom_sheet_userscript_website_sources, (ViewGroup) this.f13696, false);
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.userscriptWebsiteSourcesList);
            Context context = getSheetContext().f11923;
            recyclerView.setLayoutManager(new LinearLayoutManager());
            recyclerView.setHasFixedSize(true);
            ArrayList arrayList = new ArrayList();
            List m7933 = d43.m4567(getSheetContext().f11923).m7933();
            if (m7933 != null) {
                Iterator it = ((ArrayList) m7933).iterator();
                while (it.hasNext()) {
                    yx2 yx2Var = (yx2) it.next();
                    if (yx2Var != null) {
                        String str = yx2Var.f17013;
                        String str2 = yx2Var.f17012;
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                            arrayList.add(new rz2(1, str2, str, null));
                        }
                    }
                }
            }
            Iterator it2 = this.f13693.iterator();
            while (it2.hasNext()) {
                UserScriptWebsiteSource userScriptWebsiteSource = (UserScriptWebsiteSource) it2.next();
                if (userScriptWebsiteSource != null && !TextUtils.isEmpty(userScriptWebsiteSource.getTitle()) && !TextUtils.isEmpty(userScriptWebsiteSource.getUrl())) {
                    arrayList.add(new rz2(2, userScriptWebsiteSource.getTitle(), userScriptWebsiteSource.getUrl(), userScriptWebsiteSource));
                }
            }
            arrayList.add(new rz2(3, getString(R.string.custom_website), null, null));
            arrayList.add(new rz2(4, getString(R.string.app_name_browser), null, null));
            recyclerView.setAdapter(new fu0(this, arrayList, 2));
        }
        this.f13696.addView(inflate);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m9220(EImageView eImageView, int i2) {
        eImageView.setImageResource(i2);
        eImageView.setColorFilter(getSheetColors().f9274);
    }
}
