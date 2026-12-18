package i;

import android.app.Activity;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.GoogleDriveOAuthTokenInfo;
import com.aspsine.multithreaddownload.WebArchive;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.TorrentDetails;
import idm.internet.download.manager.userscript.UserScriptWebsiteSource;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d9 extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4291;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f4292;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f4293;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(sz2 sz2Var, c01 c01Var, UserScriptWebsiteSource userScriptWebsiteSource) {
        super(c01Var, false);
        this.f4291 = 4;
        this.f4293 = sz2Var;
        this.f4292 = userScriptWebsiteSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d9(Object obj, c01 c01Var, Object obj2, int i2) {
        super(c01Var);
        this.f4291 = i2;
        this.f4293 = obj;
        this.f4292 = obj2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        SQLiteDatabase writableDatabase;
        CharSequence concat;
        int i2 = this.f4291;
        Object obj = this.f4292;
        Object obj2 = this.f4293;
        if (i2 != 0) {
            String str = "";
            if (i2 == 1) {
                a60 a60Var = (a60) obj2;
                long currentTimeMillis = System.currentTimeMillis();
                String queryParameter = Uri.parse((String) obj).getQueryParameter("code");
                if (queryParameter != null) {
                    Locale locale = Locale.ROOT;
                    Activity activity = a60Var.f2551;
                    String m4665 = d43.m4665(String.format(locale, d43.m4567(activity).f11358, a60Var.f2549, queryParameter, ""), a60Var.f2550.toString(), a60Var.f2553, a60Var.f2554);
                    if (TextUtils.isEmpty(m4665)) {
                        throw new Exception(activity.getString(R.string.some_error_occurred_try_again));
                    }
                    GoogleDriveOAuthTokenInfo googleDriveOAuthTokenInfo = new GoogleDriveOAuthTokenInfo();
                    JSONObject jSONObject = new JSONObject(m4665);
                    googleDriveOAuthTokenInfo.setAccessToken(jSONObject.getString("access_token"));
                    if (jSONObject.has("refresh_token")) {
                        googleDriveOAuthTokenInfo.setRefreshToken(jSONObject.getString("refresh_token"));
                    }
                    googleDriveOAuthTokenInfo.setExpiryEpoch((jSONObject.getLong("expires_in") * 1000) + currentTimeMillis);
                    if (jSONObject.has("refresh_token_expires_in")) {
                        googleDriveOAuthTokenInfo.setRefreshTokenExpiryEpoch((jSONObject.getLong("refresh_token_expires_in") * 1000) + currentTimeMillis);
                    }
                    n9 n9Var = a60Var.f2552;
                    if (n9Var != null) {
                        n9Var.mo1159(googleDriveOAuthTokenInfo);
                    } else {
                        d43.m4567(activity).m7962(googleDriveOAuthTokenInfo);
                    }
                }
            } else {
                if (i2 == 2) {
                    du2 du2Var = (du2) obj;
                    Object obj3 = du2Var.f4619;
                    Object obj4 = du2Var.f4617;
                    boolean booleanValue = ((Boolean) obj3).booleanValue();
                    List list = (List) obj4;
                    om2 om2Var = (om2) mz.m7342(((kd1) obj2).f8349.getApplicationContext()).f9939;
                    om2Var.getClass();
                    try {
                        if (booleanValue) {
                            if (!d43.m4746(list)) {
                                writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
                                Iterator it = list.iterator();
                                if (it.hasNext()) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(String.valueOf(((ll2) it.next()).f9034));
                                    while (it.hasNext()) {
                                        sb.append((CharSequence) ",");
                                        sb.append(String.valueOf(((ll2) it.next()).f9034));
                                    }
                                    str = sb.toString();
                                }
                                concat = TextUtils.concat("delete from incognito_browser_tab_urls where tab_id in(", str, ")");
                                writableDatabase.execSQL(concat.toString());
                                return null;
                            }
                        } else if (!d43.m4746(list)) {
                            writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
                            Iterator it2 = list.iterator();
                            if (it2.hasNext()) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(String.valueOf(((ll2) it2.next()).f9034));
                                while (it2.hasNext()) {
                                    sb2.append((CharSequence) ",");
                                    sb2.append(String.valueOf(((ll2) it2.next()).f9034));
                                }
                                str = sb2.toString();
                            }
                            concat = TextUtils.concat("delete from browser_tab_urls where tab_id in(", str, ")");
                            writableDatabase.execSQL(concat.toString());
                            return null;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return null;
                    }
                    th.printStackTrace();
                    return null;
                }
                if (i2 == 3) {
                    mi1 mi1Var = (mi1) obj;
                    TorrentDetails torrentDetails = (TorrentDetails) ((ed1) obj2).f4996;
                    if (rz0.m9012(torrentDetails.getApplicationContext())) {
                        Activity activity2 = torrentDetails.getActivity2();
                        DownloadInfo downloadInfo = torrentDetails.f18019;
                        boolean z = mi1Var.m7287() != null && mi1Var.m7287().length > 0;
                        kr2 kr2Var = DownloadService.f17625;
                        try {
                            Intent intent = new Intent(activity2, (Class<?>) DownloadService.class);
                            intent.setAction("com.turbr00t.idm:action_delete");
                            intent.putExtra("extra_delete_file", z);
                            intent.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
                            rz0.m9082(activity2, intent);
                        } catch (Throwable unused) {
                        }
                    } else {
                        t80.m9252().m9281(Arrays.asList(torrentDetails.f18019.getUUID()));
                        d43.m4405(torrentDetails.getActivity2(), torrentDetails.f18019, mi1Var.m7287() != null && mi1Var.m7287().length > 0);
                        t80.m9252().m9257().m7370(Arrays.asList(torrentDetails.f18019.getUUID()));
                    }
                    int i3 = TorrentDetails.f18018;
                    SystemClock.sleep(500L);
                    return null;
                }
                k13 m6389 = k13.m6389(((sz2) obj2).getSheetContext().f11923);
                if (m6389.getWritableDatabase().delete("userscript_website_sources", "id=?", new String[]{String.valueOf(((UserScriptWebsiteSource) obj).getId())}) <= 0) {
                    throw new Exception(m6389.f8109.getString(R.string.some_error_occurred));
                }
            }
        } else {
            Archive archive = (Archive) obj2;
            for (WebArchive webArchive : ((LinkedHashMap) archive.f17560.f8278).values()) {
                try {
                    Archive.m10478(archive, webArchive.getPath());
                    Archive.m10478(archive, webArchive.getIcon_path());
                    mz m9257 = t80.m9252().m9257();
                    int id = webArchive.getId();
                    om2 om2Var2 = (om2) m9257.f9939;
                    om2Var2.getClass();
                    ((cz) om2Var2.f10826).getWritableDatabase().execSQL("delete from saved_pages where _id = ?", new Object[]{Integer.valueOf(id)});
                } catch (Throwable unused2) {
                }
            }
        }
        return null;
    }

    @Override // i.bb1
    public void onError2(Throwable th) {
        if (this.f4291 == 1) {
            ((a60) this.f4293).f2555.setEnabled(true);
        }
        super.onError2(th);
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        int i2 = this.f4291;
        Object obj2 = this.f4292;
        Object obj3 = this.f4293;
        if (i2 == 0) {
            ((mi1) obj2).dismiss();
            new l9((Archive) obj3, 0).execute();
            return;
        }
        if (i2 == 1) {
            ((a60) obj3).f2557.dismiss();
            return;
        }
        if (i2 == 2) {
            MainActivity mainActivity = ((kd1) obj3).f8349;
            d43.m4244(mainActivity, mainActivity.getString(R.string.x_records_deleted, Integer.valueOf(((List) ((du2) obj2).f4617).size())), 1);
            return;
        }
        if (i2 == 3) {
            ((TorrentDetails) ((ed1) obj3).f4996).finish();
            return;
        }
        sz2 sz2Var = (sz2) obj3;
        UserScriptWebsiteSource userScriptWebsiteSource = (UserScriptWebsiteSource) obj2;
        long id = userScriptWebsiteSource.getId();
        ArrayList arrayList = sz2Var.f13693;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (((UserScriptWebsiteSource) arrayList.get(size)).getId() == id) {
                arrayList.remove(size);
                break;
            }
            size--;
        }
        fd1 fd1Var = sz2Var.f13689;
        if (fd1Var != null) {
            long id2 = userScriptWebsiteSource.getId();
            ArrayList arrayList2 = ((UserScriptListActivity) fd1Var.f5531).f18280;
            int size2 = arrayList2.size() - 1;
            while (true) {
                if (size2 < 0) {
                    break;
                }
                if (((UserScriptWebsiteSource) arrayList2.get(size2)).getId() == id2) {
                    arrayList2.remove(size2);
                    break;
                }
                size2--;
            }
        }
        d43.m4244(sz2Var.getSheetContext().f11923, sz2Var.getString(R.string.success_action), 1);
        sz2.m9212(sz2Var);
    }
}
