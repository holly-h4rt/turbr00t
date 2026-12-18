package i;

import acr.browser.lightning.app.IDMContextWrapper;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.GoogleDriveOAuthTokenInfo;
import com.dropbox.core.oauth.DbxOAuthError;
import com.turbr00t.idm.R;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yr0 implements cr, ze0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Object f16943 = new Object();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static yr0 f16944;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Context f16945;

    public yr0(Context context, int i2) {
        if (i2 == 2 || i2 == 3 || i2 != 4) {
            this.f16945 = context.getApplicationContext();
            return;
        }
        this.f16945 = context;
        lt2.m6888(context, "preferences");
        lt2.m6888(context, "internal_preferences");
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static yr0 m10202(Context context) {
        yr0 yr0Var;
        synchronized (f16943) {
            yr0Var = f16944;
            if (yr0Var == null) {
                yr0Var = new yr0(context, 0);
                f16944 = yr0Var;
            }
        }
        return yr0Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i.yr0] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static yr0 m10203(Context context) {
        ?? obj = new Object();
        obj.f16945 = context;
        return obj;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m10204(int i2, qm qmVar) {
        if (i2 == 401) {
            throw new xr0();
        }
        if (i2 == 403) {
            try {
                String m8649 = qmVar.m8649();
                if (TextUtils.isEmpty(m8649)) {
                    return;
                }
                String lowerCase = m8649.toLowerCase(Locale.US);
                if (lowerCase.contains("expired") || lowerCase.contains("insufficientpermissions") || lowerCase.contains(DbxOAuthError.INVALID_GRANT) || lowerCase.contains("invalid credentials")) {
                    throw new xr0();
                }
            } catch (xr0 e) {
                throw e;
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int m10205() {
        Configuration configuration = this.f16945.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            return 5;
        }
        if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            return 4;
        }
        return i2 >= 360 ? 3 : 2;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int m10206() {
        Context context = this.f16945;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, t02.f13753, R.attr.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(13, 0);
        Resources resources = context.getResources();
        if (!context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs)) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(R.dimen.abc_action_bar_stacked_max_height));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public qm m10207(String str, aj0 aj0Var) {
        aj0Var.m3507();
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(120000);
        String m10208 = m10208();
        if (!TextUtils.isEmpty(m10208)) {
            httpURLConnection.setRequestProperty("Authorization", "Bearer " + m10208);
        }
        return new qm(httpURLConnection, aj0Var);
    }

    @Override // i.cr
    /* renamed from: ۦۖۘ */
    public void mo4052(ArrayList arrayList, aj0 aj0Var) {
        int i2 = 0;
        while (i2 < arrayList.size()) {
            try {
                int i3 = i2 + 99;
                int min = Math.min(i3, arrayList.size());
                m10210(aj0Var, new m1(this, arrayList.subList(i2, min), aj0Var));
                aj0Var.m3507();
                if (min < arrayList.size()) {
                    SystemClock.sleep(500L);
                }
                i2 = i3;
            } catch (CancellationException unused) {
                aj0Var.m3503();
                return;
            } catch (Exception e) {
                aj0Var.m3504(e.getMessage());
                return;
            }
        }
        aj0Var.m3506(null);
    }

    @Override // i.cr
    /* renamed from: ۦۖۙ */
    public String mo4053() {
        return m10209(R.string.google_drive, new Object[0]);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public String m10208() {
        try {
            GoogleDriveOAuthTokenInfo m7901 = d43.m4567(this.f16945).m7901();
            if (m7901 != null) {
                return m7901.getAccessToken();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // i.cr
    /* renamed from: ۦۖۛ */
    public int mo4054() {
        return 1;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String m10209(int i2, Object... objArr) {
        return IDMContextWrapper.wrapWithAppLanguage(this.f16945).getString(i2, objArr);
    }

    @Override // i.cr
    /* renamed from: ۦۖ۠ */
    public void mo4055(aj0 aj0Var) {
        try {
            ArrayList arrayList = new ArrayList();
            String[] strArr = {null};
            do {
                mj0 mj0Var = (mj0) m10210(aj0Var, new m1(this, strArr, aj0Var, 20));
                aj0Var.m3507();
                arrayList.addAll(mj0Var.f9666);
                String str = mj0Var.f9665;
                strArr[0] = str;
                if (!TextUtils.isEmpty(str)) {
                    SystemClock.sleep(500L);
                }
            } while (!TextUtils.isEmpty(strArr[0]));
            aj0Var.m3506(new mj0(arrayList, null));
        } catch (CancellationException unused) {
            aj0Var.m3503();
        } catch (Exception e) {
            aj0Var.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۡ */
    public void mo4056(aj0 aj0Var) {
        try {
            mo4055(new dd0((ki2) m10210(aj0Var, new s4(28, this, (te) aj0Var)), (te) aj0Var, 1));
        } catch (CancellationException unused) {
            aj0Var.m3503();
        } catch (Exception e) {
            aj0Var.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۢ */
    public boolean mo4057() {
        return m10208() != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m10210(aj0 aj0Var, wr0 wr0Var) {
        boolean z;
        ox0 m4567;
        GoogleDriveOAuthTokenInfo m7901;
        aj0Var.m3507();
        try {
            return wr0Var.execute();
        } catch (xr0 unused) {
            aj0Var.m3507();
            try {
                m4567 = d43.m4567(this.f16945);
                m7901 = m4567.m7901();
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused2) {
            }
            if (m7901 != null && !TextUtils.isEmpty(m7901.getRefreshToken()) && !m7901.isRefreshTokenExpired()) {
                String str = m4567.f10990;
                if (!TextUtils.isEmpty(str)) {
                    long currentTimeMillis = System.currentTimeMillis();
                    aj0Var.m3507();
                    String m4665 = d43.m4665(String.format(Locale.ROOT, m4567.f11358, str, "", m7901.getRefreshToken()), null, m4567.f11258, null);
                    if (!TextUtils.isEmpty(m4665)) {
                        JSONObject jSONObject = new JSONObject(m4665);
                        m7901.setAccessToken(jSONObject.getString("access_token"));
                        if (jSONObject.has("refresh_token")) {
                            m7901.setRefreshToken(jSONObject.getString("refresh_token"));
                        }
                        m7901.setExpiryEpoch((jSONObject.getLong("expires_in") * 1000) + currentTimeMillis);
                        if (jSONObject.has("refresh_token_expires_in")) {
                            m7901.setRefreshTokenExpiryEpoch((jSONObject.getLong("refresh_token_expires_in") * 1000) + currentTimeMillis);
                        }
                        m4567.m7836(m7901);
                        z = true;
                        aj0Var.m3507();
                        if (!z) {
                            return wr0Var.execute();
                        }
                        this.mo4060();
                        vk0.m9708(this.m10209(R.string.backup_authentication_expired_sign_in_again, new Object[0]));
                        return null;
                    }
                }
            }
            z = false;
            aj0Var.m3507();
            if (!z) {
            }
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۦ */
    public void mo4058(String str, lx0 lx0Var, long j, je jeVar, ue ueVar) {
        ue ueVar2;
        try {
            ueVar2 = ueVar;
        } catch (CancellationException unused) {
            ueVar2 = ueVar;
        } catch (Exception e) {
            e = e;
            ueVar2 = ueVar;
        }
        try {
            m10210(ueVar2, new vr0(this, str, lx0Var, j, jeVar, ueVar2, 1));
            ueVar2.m3506(null);
        } catch (CancellationException unused2) {
            ueVar2.m3503();
        } catch (Exception e2) {
            e = e2;
            ueVar2.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۧ */
    public void mo4059(String str, lx0 lx0Var, long j, je jeVar, td tdVar) {
        td tdVar2;
        try {
            tdVar2 = tdVar;
        } catch (CancellationException unused) {
            tdVar2 = tdVar;
        } catch (Exception e) {
            e = e;
            tdVar2 = tdVar;
        }
        try {
            tdVar2.m3506((String) m10210(tdVar2, new vr0(this, str, lx0Var, j, jeVar, tdVar2, 0)));
        } catch (CancellationException unused2) {
            tdVar2.m3503();
        } catch (Exception e2) {
            e = e2;
            tdVar2.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۨ */
    public void mo4060() {
        Throwable th;
        HttpURLConnection httpURLConnection;
        try {
            String m10208 = m10208();
            if (!TextUtils.isEmpty(m10208)) {
                try {
                    httpURLConnection = (HttpURLConnection) new URL("https://oauth2.googleapis.com/revoke?token=" + m10208).openConnection();
                    try {
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(10000);
                        httpURLConnection.getResponseCode();
                        HashMap hashMap = d43.O;
                        httpURLConnection.disconnect();
                    } catch (Throwable th2) {
                        th = th2;
                        HashMap hashMap2 = d43.O;
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = null;
                }
            }
        } catch (Exception unused2) {
        }
        d43.m4567(this.f16945).m7836(null);
    }

    @Override // i.ze0
    /* renamed from: ۦۖ۫ */
    public void mo7554(qe3 qe3Var) {
        au auVar = new au("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), auVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new o7(this, qe3Var, threadPoolExecutor, 22));
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean m10211(Uri uri, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("VALUE", str);
        contentValues.put("MIGRATED_KEY", str2);
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.f16945.getContentResolver().insert(uri, contentValues) != null;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public ArrayList m10212(Uri uri) {
        try {
            Cursor query = this.f16945.getContentResolver().query(uri, null, null, null, null);
            if (query == null) {
                throw new Exception("could not access stored data with uri " + uri);
            }
            ArrayList arrayList = new ArrayList();
            for (boolean moveToFirst = query.moveToFirst(); moveToFirst; moveToFirst = query.moveToNext()) {
                arrayList.add(new ot2(query.getString(query.getColumnIndexOrThrow("MODULE")), query.getString(query.getColumnIndexOrThrow("KEY")), query.getString(query.getColumnIndexOrThrow("MIGRATED_KEY")), query.getString(query.getColumnIndexOrThrow("VALUE")), new Date(query.getLong(query.getColumnIndexOrThrow("CREATED"))), new Date(query.getLong(query.getColumnIndexOrThrow("UPDATED")))));
            }
            query.close();
            return arrayList;
        } catch (Throwable th) {
            throw new Exception("Hard error accessing the ContentProvider", th);
        }
    }
}
