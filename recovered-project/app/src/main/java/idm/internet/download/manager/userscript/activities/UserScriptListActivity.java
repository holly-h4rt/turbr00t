package idm.internet.download.manager.userscript.activities;

import acr.browser.lightning.activity.ObjectCrudActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.utils.AdBlock;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;
import i.a03;
import i.d03;
import i.d43;
import i.e03;
import i.ei1;
import i.fd1;
import i.k13;
import i.l9;
import i.li1;
import i.ok;
import i.ox0;
import i.p7;
import i.sz2;
import i.tc1;
import i.y7;
import i.yw0;
import i.z81;
import idm.internet.download.manager.a;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UserScriptListActivity extends ObjectCrudActivity<UserScript> {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ int f18279 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f18280 = new ArrayList();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public AdBlock f18281;

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final CharSequence getActivityTitle(Context context) {
        return context.getString(R.string.userscripts);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final yw0 getCrudProvider() {
        return k13.m6389(getApplicationContext());
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final String getDatabaseTableName() {
        return "userscripts";
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final String getDatabaseTableSortBy(int i2) {
        switch (i2) {
            case 2:
                return "name COLLATE NOCASE DESC";
            case 3:
                return "created_at ASC";
            case 4:
                return "created_at DESC";
            case 5:
                return "updated_at ASC";
            case 6:
                return "updated_at DESC";
            case 7:
                return "execution_count ASC";
            case 8:
                return "execution_count DESC";
            default:
                return "name COLLATE NOCASE ASC";
        }
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final String getExportDataForRecord(UserScript userScript) {
        UserScript userScript2 = userScript;
        return userScript2.isUnreadable() ? "" : k13.m6389(getApplicationContext()).m6422(userScript2);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final String getExportFileExtension() {
        return "1dmus";
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final UserScript getImportRecordFromData(String str) {
        return UserScript.from(str);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final int getMenuXml() {
        return R.menu.menu_userscript_list;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final UserScript getNextRecord(Cursor cursor) {
        k13.m6389(getApplicationContext()).getClass();
        UserScript m6394 = k13.m6394(cursor);
        if (!m6394.isUnreadable()) {
            m6394.beginSettingsEdit();
        }
        return m6394;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final String getResetAssetFile() {
        return "";
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final CharSequence getRowMenuTitle(UserScript userScript) {
        return getString(R.string.updated_on_x, d43.m4246(userScript.getUpdatedAt(), false));
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final int getRowMenuXml(UserScript userScript) {
        return TextUtils.isEmpty(userScript.getUpdateCheckUrl()) ? R.menu.menu_userscript_item_local : R.menu.menu_userscript_item;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final int getSortId() {
        return d43.m4567(this).f10988;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final int getSortIdFromMenuId(int i2) {
        if (i2 == R.id.name_desc) {
            return 2;
        }
        if (i2 == R.id.date_added_asc) {
            return 3;
        }
        if (i2 == R.id.date_added_desc) {
            return 4;
        }
        if (i2 == R.id.date_updated_asc) {
            return 5;
        }
        if (i2 == R.id.date_updated_desc) {
            return 6;
        }
        if (i2 == R.id.execution_count_asc) {
            return 7;
        }
        return i2 == R.id.execution_count_desc ? 8 : 1;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final boolean handleRowMenuItemClick(int i2, MenuItem menuItem, UserScript userScript) {
        UserScript userScript2 = userScript;
        try {
            int itemId = menuItem.getItemId();
            if (itemId == R.id.action_view_info) {
                a.m10883(this, userScript2, null, null);
                return true;
            }
            if (itemId == R.id.action_check_updates) {
                m10987(i2, userScript2);
                return true;
            }
            if (itemId == R.id.action_manage_permissions) {
                startActivityForResult(new Intent(this, (Class<?>) UserScriptPermissionActivity.class).putExtra("extra_script_id", userScript2.getScriptId()), 1);
                return true;
            }
            if (itemId == R.id.action_view_logs) {
                startActivity(new Intent(this, (Class<?>) UserScriptLogActivity.class).putExtra("extra_script_id", userScript2 != null ? userScript2.getScriptId() : null));
                return true;
            }
            if (itemId != R.id.action_copy_source_url) {
                return false;
            }
            d43.m4371(this, userScript2.getSourceUrl(), false);
            d43.m4244(this, getString(R.string.x_copied_to_clipboard, getString(R.string.source_url)), 1);
            return true;
        } catch (Throwable th) {
            d43.m4243(this, th);
            return true;
        }
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final boolean handleToolbarMenuItemClick(MenuItem menuItem) {
        a03 a03Var;
        int i2 = 0;
        int i3 = 1;
        if (menuItem.getItemId() == R.id.action_enable_all) {
            ArrayList arrayList = new ArrayList();
            for (T t : getAdapter().getOriginalValues()) {
                if (!t.isUnreadable()) {
                    t.setEnabled(true);
                    arrayList.add(t.getScriptId());
                }
            }
            a03Var = new a03(this, this, arrayList, i2);
        } else {
            if (menuItem.getItemId() != R.id.action_disable_all) {
                if (menuItem.getItemId() == R.id.action_view_logs) {
                    startActivity(new Intent(this, (Class<?>) UserScriptLogActivity.class).putExtra("extra_script_id", (String) null));
                } else {
                    if (menuItem.getItemId() != R.id.action_auto_update_check) {
                        return false;
                    }
                    boolean z = !d43.m4567(getApplicationContext()).f11177;
                    d43.m4567(getApplicationContext()).f11177 = z;
                    menuItem.setChecked(z);
                    p7.m8078().m8122(new y7(getApplicationContext(), 21));
                }
                return true;
            }
            ArrayList arrayList2 = new ArrayList();
            for (T t2 : getAdapter().getOriginalValues()) {
                if (!t2.isUnreadable()) {
                    t2.setEnabled(false);
                    arrayList2.add(t2.getScriptId());
                }
            }
            a03Var = new a03(this, this, arrayList2, i3);
        }
        a03Var.execute();
        return false;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final boolean isExportSupported() {
        return true;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final boolean isHelpSupported() {
        return true;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final boolean isImportSupported() {
        return true;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final boolean isResetSupported() {
        return false;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final boolean isSortSupported() {
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        UserScript m6441;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1) {
            if (i3 == -1 && intent != null && (m6441 = k13.m6389(getApplicationContext()).m6441(intent.getStringExtra("extra_script_id"))) != null) {
                for (T t : getAdapter().getOriginalValues()) {
                    if (t.getId() == m6441.getId() && t != m6441) {
                        UserScriptPermissionActivity.m10992(m6441, t);
                        getAdapter().update(-1, t);
                        return;
                    }
                }
            }
            refreshData();
        }
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final void onAddRecordAction() {
        ArrayList arrayList = new ArrayList(this.f18280);
        sz2 sz2Var = new sz2();
        ArrayList arrayList2 = sz2Var.f13693;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        sz2Var.f13689 = new fd1(19, this, sz2Var);
        sz2Var.show(this);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final void onBindViewHolder(ObjectCrudActivity.ViewHolder viewHolder, int i2, UserScript userScript) {
        UserScript userScript2 = userScript;
        super.onBindViewHolder(viewHolder, i2, userScript2);
        viewHolder.name.setText("");
        if (viewHolder instanceof e03) {
            e03 e03Var = (e03) viewHolder;
            ESwitch eSwitch = e03Var.f4774;
            e03Var.f4771.setText(userScript2.getName());
            e03Var.f4772.setText(userScript2.getDescription());
            eSwitch.setChecked(userScript2.isEnabled());
            eSwitch.setEnabled(!userScript2.isUnreadable());
        }
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity, acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        if (!d43.m4567(getApplicationContext()).f11180) {
            final int i2 = 0;
            final int i3 = 1;
            new ei1(this).title(R.string.disclaimer).canceledOnTouchOutside(false).cancelable(false).content(R.string.userscripts_disclaimer).positiveText(R.string.action_i_agree).negativeText(R.string.action_cancel).onPositive(new li1(this) { // from class: i.yz2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ UserScriptListActivity f17055;

                {
                    this.f17055 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i2;
                    UserScriptListActivity userScriptListActivity = this.f17055;
                    if (i4 != 0) {
                        int i5 = UserScriptListActivity.f18279;
                        userScriptListActivity.finish();
                    } else {
                        int i6 = UserScriptListActivity.f18279;
                        d43.m4567(userScriptListActivity.getApplicationContext()).f11180 = true;
                        d43.m4566(d43.f4112).m7591("usd_shown", true);
                    }
                }
            }).onNegative(new li1(this) { // from class: i.yz2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ UserScriptListActivity f17055;

                {
                    this.f17055 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i3;
                    UserScriptListActivity userScriptListActivity = this.f17055;
                    if (i4 != 0) {
                        int i5 = UserScriptListActivity.f18279;
                        userScriptListActivity.finish();
                    } else {
                        int i6 = UserScriptListActivity.f18279;
                        d43.m4567(userScriptListActivity.getApplicationContext()).f11180 = true;
                        d43.m4566(d43.f4112).m7591("usd_shown", true);
                    }
                }
            }).show();
        }
        if (bundle == null) {
            m10985(getIntent());
        }
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity, android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        boolean onCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        MenuItem findItem = menu.findItem(R.id.action_auto_update_check);
        if (findItem != null) {
            findItem.setChecked(d43.m4567(getApplicationContext()).f11177);
        }
        return onCreateOptionsMenu;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final ObjectCrudActivity.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new e03(this, getLayoutInflater().inflate(R.layout.row_userscript, viewGroup, false));
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        k13.m6389(getApplicationContext()).m6418(this);
        super.onDestroy();
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final void onEditRecordAction(int i2, UserScript userScript) {
        UserScript userScript2 = userScript;
        if (userScript2.isUnreadable()) {
            d43.m4315(this, getString(R.string.invalid_userscript), 1);
        } else {
            m10986(i2, userScript2);
        }
    }

    @Override // i.tt, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        m10985(intent);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final /* bridge */ /* synthetic */ void onRecordDeleted(UserScript userScript, boolean z) {
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final void refreshData() {
        super.refreshData();
        new l9(this, 1).execute();
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final void saveRecords(List<UserScript> list, boolean z) {
        ArrayList arrayList = new ArrayList(list.size());
        for (UserScript userScript : list) {
            if (k13.m6397(userScript)) {
                arrayList.add(userScript);
            }
        }
        if (!arrayList.isEmpty() && !k13.m6389(getApplicationContext()).m6459(arrayList)) {
            throw new Exception(getString(R.string.userscripts_save_failed));
        }
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final void saveSortId(int i2) {
        ox0 m4567 = d43.m4567(this);
        m4567.f10988 = i2;
        d43.m4566(d43.f4112).m7594(m4567.f10988, "ussid");
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final void setMenuIdFromSortId(Menu menu, int i2) {
        menu.findItem(i2 == 2 ? R.id.name_desc : i2 == 3 ? R.id.date_added_asc : i2 == 4 ? R.id.date_added_desc : i2 == 5 ? R.id.date_updated_asc : i2 == 6 ? R.id.date_updated_desc : i2 == 7 ? R.id.execution_count_asc : i2 == 8 ? R.id.execution_count_desc : R.id.name_asc).setChecked(true);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public final void showHelp() {
        PreviewBottomSheet.newInstance(getApplicationContext(), d43.m4567(getApplicationContext()).f11088, this.f18281).show(this);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m10985(Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action == null || !action.startsWith("idmp.userscript.REVIEW_UPDATE")) {
            return;
        }
        String stringExtra = intent.getStringExtra("extra_script_id");
        k13 m6389 = k13.m6389(getApplicationContext());
        ok okVar = new ok(this, m6389, stringExtra, 3);
        m6389.getClass();
        p7.m8078().m8117(new z81(m6389, this, okVar, 15));
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m10986(int i2, UserScript userScript) {
        a.m10883(this, userScript, new tc1(this, i2, 1), null);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m10987(int i2, UserScript userScript) {
        UserScript m6441 = k13.m6389(getApplicationContext()).m6441(userScript.getScriptId());
        if (m6441 != null) {
            userScript = m6441;
        }
        if (TextUtils.isEmpty(userScript.getUpdateCheckUrl())) {
            d43.m4315(this, getString(R.string.no_update_url_available), 1);
        } else {
            new d03(this, this, userScript, i2).execute();
        }
    }
}
