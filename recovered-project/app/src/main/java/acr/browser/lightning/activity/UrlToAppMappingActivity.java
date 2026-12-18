package acr.browser.lightning.activity;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.ab2;
import i.bb1;
import i.c01;
import i.cz;
import i.d43;
import i.ei1;
import i.m30;
import i.mi1;
import i.mz;
import i.om2;
import i.ox0;
import i.zj1;
import i.zx2;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UrlToAppMappingActivity extends ObjectCrudActivity<zx2> {
    protected static final int SORT_DOMAIN_NAME_ASC = 1;
    protected static final int SORT_DOMAIN_NAME_DESC = 2;
    protected static final int SORT_MAPPING_ASC = 3;
    protected static final int SORT_MAPPING_DESC = 4;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.UrlToAppMappingActivity$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends bb1 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ String val$domainStr;
        final /* synthetic */ String val$mappingStr;
        final /* synthetic */ int val$position;
        final /* synthetic */ zx2 val$record;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c01 c01Var, boolean z, zx2 zx2Var, String str, String str2, int i2, mi1 mi1Var) {
            super(c01Var, z);
            r4 = zx2Var;
            r5 = str;
            r6 = str2;
            r7 = i2;
            r8 = mi1Var;
        }

        @Override // i.xg0
        public zx2 doInBackground() {
            zx2 zx2Var = r4;
            zx2 zx2Var2 = new zx2(zx2Var == null ? 0L : zx2Var.f17514, r5, r6);
            zx2 zx2Var3 = r4;
            zx2Var2.setSelected(zx2Var3 != null && zx2Var3.isSelected());
            mz.m7342(UrlToAppMappingActivity.this.getApplicationContext()).m7442(zx2Var2, UrlToAppMappingActivity.this.getString(R.string.record_already_exists));
            return zx2Var2;
        }

        @Override // i.bb1
        public void onSuccess2(zx2 zx2Var) {
            zx2 zx2Var2 = r4;
            UrlToAppMappingActivity urlToAppMappingActivity = UrlToAppMappingActivity.this;
            if (zx2Var2 == null) {
                urlToAppMappingActivity.addRecord(zx2Var);
            } else {
                urlToAppMappingActivity.updateRecord(r7, zx2Var);
            }
            d43.m4244(UrlToAppMappingActivity.this.getApplicationContext(), UrlToAppMappingActivity.this.getString(r4 == null ? R.string.record_added : R.string.record_updated), 1);
            r8.dismiss();
        }
    }

    public /* synthetic */ void lambda$openMappingDialog$1(MaterialEditText materialEditText, EditText editText, zx2 zx2Var, int i2, mi1 mi1Var, m30 m30Var) {
        String m4508 = d43.m4508(MyAppCompatActivity.getTrimmedText(materialEditText));
        String trimmedText = MyAppCompatActivity.getTrimmedText(editText);
        if (!TextUtils.isEmpty(m4508) && !TextUtils.isEmpty(trimmedText)) {
            if ("intent".equalsIgnoreCase(m4508)) {
                materialEditText.setError(getString(R.string.enter_valid_x, getString(R.string.schema)));
                return;
            } else {
                new bb1(mi1Var, false) { // from class: acr.browser.lightning.activity.UrlToAppMappingActivity.1
                    final /* synthetic */ mi1 val$dialog;
                    final /* synthetic */ String val$domainStr;
                    final /* synthetic */ String val$mappingStr;
                    final /* synthetic */ int val$position;
                    final /* synthetic */ zx2 val$record;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(mi1 mi1Var2, boolean z, zx2 zx2Var2, String m45082, String trimmedText2, int i22, mi1 mi1Var22) {
                        super(mi1Var22, z);
                        r4 = zx2Var2;
                        r5 = m45082;
                        r6 = trimmedText2;
                        r7 = i22;
                        r8 = mi1Var22;
                    }

                    @Override // i.xg0
                    public zx2 doInBackground() {
                        zx2 zx2Var2 = r4;
                        zx2 zx2Var22 = new zx2(zx2Var2 == null ? 0L : zx2Var2.f17514, r5, r6);
                        zx2 zx2Var3 = r4;
                        zx2Var22.setSelected(zx2Var3 != null && zx2Var3.isSelected());
                        mz.m7342(UrlToAppMappingActivity.this.getApplicationContext()).m7442(zx2Var22, UrlToAppMappingActivity.this.getString(R.string.record_already_exists));
                        return zx2Var22;
                    }

                    @Override // i.bb1
                    public void onSuccess2(zx2 zx2Var2) {
                        zx2 zx2Var22 = r4;
                        UrlToAppMappingActivity urlToAppMappingActivity = UrlToAppMappingActivity.this;
                        if (zx2Var22 == null) {
                            urlToAppMappingActivity.addRecord(zx2Var2);
                        } else {
                            urlToAppMappingActivity.updateRecord(r7, zx2Var2);
                        }
                        d43.m4244(UrlToAppMappingActivity.this.getApplicationContext(), UrlToAppMappingActivity.this.getString(r4 == null ? R.string.record_added : R.string.record_updated), 1);
                        r8.dismiss();
                    }
                }.execute();
                return;
            }
        }
        if (TextUtils.isEmpty(m45082)) {
            materialEditText.setError(getString(R.string.enter_x, getString(R.string.title_domain)));
        }
        if (TextUtils.isEmpty(trimmedText2)) {
            editText.setError(getString(R.string.enter_x, getString(R.string.app_mapping)));
        }
    }

    private void openMappingDialog(int i2, zx2 zx2Var) {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_open_in_app_mapping, (ViewGroup) null);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.domain);
        EditText editText = (EditText) inflate.findViewById(R.id.mapping);
        if (zx2Var != null) {
            materialEditText.setText(zx2Var.f17513);
            editText.setText(zx2Var.f17515);
        }
        new ei1(this).autoDismiss(false).title(R.string.domain_to_app_mapping).canceledOnTouchOutside(false).customView(inflate, true).positiveText(zx2Var == null ? R.string.add : R.string.update).negativeText(R.string.action_cancel).onNegative(new ab2(22)).onPositive(new zj1(this, materialEditText, editText, zx2Var, i2)).show();
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public CharSequence getActivityTitle(Context context) {
        return context.getString(R.string.domain_to_app_mapping);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public String getDatabaseTableName() {
        return "url_app_mapping_details";
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public String getDatabaseTableSortBy(int i2) {
        return i2 != 2 ? i2 != 3 ? i2 != 4 ? "domain" : "mapping desc" : "mapping" : "domain desc";
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public String getExportDataForRecord(zx2 zx2Var) {
        return zx2Var.f17513 + " " + zx2Var.f17515;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public String getExportNamePrefix() {
        return "1DM_Open_url_in_app_mapping_";
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public zx2 getImportRecordFromData(String str) {
        try {
            String[] split = str.trim().split("\\s+");
            if (split.length >= 2) {
                String m4508 = d43.m4508(split[0].trim());
                String trim = split[1].trim();
                if (!TextUtils.isEmpty(m4508) && !TextUtils.isEmpty(trim) && !"intent".equalsIgnoreCase(m4508)) {
                    return new zx2(0L, m4508, trim);
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public int getMenuXml() {
        return R.menu.menu_url_to_app_mapping;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public zx2 getNextRecord(Cursor cursor) {
        return new zx2(cursor.getLong(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex("domain")), cursor.getString(cursor.getColumnIndex("mapping")));
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public String getResetAssetFile() {
        return "domain_app_mapping.txt";
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public int getSortId() {
        return d43.m4567(this).f10975;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public int getSortIdFromMenuId(int i2) {
        switch (i2) {
            case R.id.domain_name_desc /* 2131362504 */:
                return 2;
            case R.id.mapping_asc /* 2131362911 */:
                return 3;
            case R.id.mapping_desc /* 2131362912 */:
                return 4;
            default:
                return 1;
        }
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public boolean isExportSupported() {
        return true;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public boolean isHelpSupported() {
        return true;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public boolean isImportSupported() {
        return true;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public boolean isResetSupported() {
        return true;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public boolean isSortSupported() {
        return true;
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public void onAddRecordAction() {
        openMappingDialog(-1, null);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public void onEditRecordAction(int i2, zx2 zx2Var) {
        openMappingDialog(i2, zx2Var);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public void saveRecords(List<zx2> list, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            List<zx2> allRecordsFromDatabase = getAllRecordsFromDatabase();
            for (zx2 zx2Var : allRecordsFromDatabase) {
                linkedHashMap.put(zx2Var.f17513, zx2Var.f17515);
            }
            allRecordsFromDatabase.clear();
        }
        for (zx2 zx2Var2 : list) {
            if (!linkedHashMap.containsKey(zx2Var2.f17513)) {
                linkedHashMap.put(zx2Var2.f17513, zx2Var2.f17515);
            }
        }
        om2.m7696(((cz) ((om2) mz.m7342(getApplicationContext()).f9939).f10826).getWritableDatabase(), linkedHashMap);
        linkedHashMap.clear();
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public void saveSortId(int i2) {
        ox0 m4567 = d43.m4567(this);
        m4567.f10975 = i2;
        d43.m4566(d43.f4112).m7594(m4567.f10975, "dtamsi");
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public void setMenuIdFromSortId(Menu menu, int i2) {
        menu.findItem(i2 == 4 ? R.id.mapping_desc : i2 == 3 ? R.id.mapping_asc : i2 == 2 ? R.id.domain_name_desc : R.id.domain_name_asc).setChecked(true);
    }

    @Override // acr.browser.lightning.activity.ObjectCrudActivity
    public void showHelp() {
        new ei1(this).title(R.string.information).canceledOnTouchOutside(false).content(TextUtils.concat(getBoldStringNewLineSupport(R.string.help_website_domain_to_app_mapping_new, R.string.title_domain, R.string.app_mapping), "\n● play.google.com com.android.vending/com.google.android.finsky.activities.MainActivity\n● *.youtube.com com.google.android.youtube,com.google.android.apps.youtube.music\n● reddit com.reddit.frontpage")).positiveText(getString(R.string.action_ok)).show();
    }
}
