package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.utils.ShortcutMenuStrip;
import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AdblockWhitelistActivity;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.CustomThemePreviewActivity;
import idm.internet.download.manager.DownloaderForSkipEditor;
import idm.internet.download.manager.HostsWhitelistManagement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w3 extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15533;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f15534;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w3(Object obj, c01 c01Var, int i2) {
        super(c01Var);
        this.f15533 = i2;
        this.f15534 = obj;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        AtomicBoolean atomicBoolean;
        int i2 = this.f15533;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    CustomThemePreviewActivity customThemePreviewActivity = (CustomThemePreviewActivity) this.f15534;
                    d43.m4566(customThemePreviewActivity.getApplicationContext()).m7594(customThemePreviewActivity.f17614.isDark() ? 3 : 2, "idm_pref_theme");
                    d43.m4566(customThemePreviewActivity.getApplicationContext()).m7590(customThemePreviewActivity.f17614.isDark() ? "theme_custom_dark_colors" : "theme_custom_light_colors", customThemePreviewActivity.f17614.getData());
                    d43.m4567(customThemePreviewActivity.getApplicationContext()).m7959(customThemePreviewActivity.f17614.getTitle(), customThemePreviewActivity.f17614.getAuthor(), customThemePreviewActivity.f17614.getDescription(), customThemePreviewActivity.f17614.getUrl(), customThemePreviewActivity.f17614.isDark());
                    d43.m4561(customThemePreviewActivity.getApplicationContext(), true);
                } else {
                    if (i2 == 3) {
                        synchronized (rz0.f13196) {
                            if (!rz0.m9007()) {
                                if (Utils.getShortcutMenuStrip().isEnabled()) {
                                    SQLiteStatement compileStatement = ((cz) ((om2) mz.m7342(d43.f4112).f9939).f10826).getWritableDatabase().compileStatement("insert into browser_shortcut_menu_strip(action_id, label, data, data2, apply_icon_color) select ?, null, null, 0, 0 where not exists (select 1 from browser_shortcut_menu_strip where action_id = ?)");
                                    try {
                                        compileStatement.bindLong(1, 82L);
                                        compileStatement.bindLong(2, 82L);
                                        boolean z2 = compileStatement.executeInsert() != -1;
                                        compileStatement.close();
                                        if (z2) {
                                            Utils.setShortcutMenuStrip(ShortcutMenuStrip.newInstance(d43.m4567(d43.f4112).f11353).setRefresh(null, true));
                                        }
                                    } finally {
                                    }
                                } else if (TextUtils.isEmpty(d43.m4567(d43.f4112).f11350)) {
                                    ArrayList arrayList = new ArrayList(rz0.O());
                                    ToolbarMenuInfo toolbarMenuInfo = new ToolbarMenuInfo();
                                    toolbarMenuInfo.setActionId(82);
                                    toolbarMenuInfo.setOrderId(arrayList.size());
                                    arrayList.add(toolbarMenuInfo);
                                    rz0.m9043(arrayList);
                                    Utils.setRefreshToolbarShortcuts(null, true);
                                }
                            }
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    Object obj = this.f15534;
                    if (i2 != 4) {
                        HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj;
                        om2 om2Var = (om2) mz.m7342(hostsWhitelistManagement.getApplicationContext()).f9939;
                        om2Var.getClass();
                        try {
                            SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
                            writableDatabase.delete("host_whitelist", null, null);
                            writableDatabase.execSQL("delete from sqlite_sequence where name='host_whitelist'");
                        } catch (Exception unused) {
                        }
                        atomicBoolean = hostsWhitelistManagement.f17838;
                    } else {
                        DownloaderForSkipEditor downloaderForSkipEditor = (DownloaderForSkipEditor) obj;
                        try {
                            zf m4562 = d43.m4562(downloaderForSkipEditor.getApplicationContext());
                            rz0.m9059(downloaderForSkipEditor.getApplicationContext(), m4562.f17300);
                            d43.m4567(downloaderForSkipEditor.getApplicationContext()).m7976(downloaderForSkipEditor.getApplicationContext(), m4562);
                            return null;
                        } catch (Throwable unused2) {
                        }
                    }
                }
            } else {
                BadFiltersManagement badFiltersManagement = (BadFiltersManagement) this.f15534;
                zj0 m8972 = rz0.m8972(badFiltersManagement.getApplicationContext());
                if (m8972 != null) {
                    SQLiteDatabase writableDatabase2 = m8972.getWritableDatabase();
                    writableDatabase2.delete("bad_filters", null, null);
                    try {
                        writableDatabase2.execSQL("delete from sqlite_sequence where name='bad_filters'");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    atomicBoolean = badFiltersManagement.f17564;
                } else {
                    mw.m7326("Unable to open database");
                }
            }
            atomicBoolean.set(true);
        } else {
            AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) this.f15534;
            Iterator it = ((ArrayList) adblockWhitelistActivity.f17537.f4834).iterator();
            while (it.hasNext()) {
                ((WebsiteSettingsInfo) it.next()).setAdblock(-1);
            }
            mz.m7342(adblockWhitelistActivity.getApplicationContext()).m7434((ArrayList) adblockWhitelistActivity.f17537.f4834);
            d43.m4239(true);
        }
        return null;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        xg0 a4Var;
        int i2 = this.f15533;
        Object obj2 = this.f15534;
        if (i2 == 0) {
            a4Var = new a4((AdblockWhitelistActivity) obj2);
        } else if (i2 == 1) {
            a4Var = new dg((BadFiltersManagement) obj2);
        } else {
            if (i2 == 2) {
                CustomThemePreviewActivity customThemePreviewActivity = (CustomThemePreviewActivity) obj2;
                if (rz0.f13213.get() > 0) {
                    rz0.m9053(customThemePreviewActivity.getApplicationContext());
                    return;
                } else {
                    d43.m4244(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.success_action), 1);
                    customThemePreviewActivity.finish();
                    return;
                }
            }
            if (i2 == 3) {
                if (Boolean.TRUE.equals((Boolean) obj)) {
                    Activity activity = (Activity) ((mm) obj2).f9697;
                    if (activity instanceof BrowserActivity) {
                        ((BrowserActivity) activity).refreshShortcutMenus();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i2 == 4) {
                return;
            } else {
                a4Var = new dg((HostsWhitelistManagement) obj2);
            }
        }
        a4Var.execute();
    }
}
