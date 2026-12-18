package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.view.View;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.UserScriptLog;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j03 extends xg0 {
    public final /* synthetic */ UserScriptLogActivity O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final String f7490;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final String f7491;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final String f7492;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CancellationSignal f7493 = new CancellationSignal();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long f7494;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final String f7495;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f7496;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f7497;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public d13 f7498;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public long f7499;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f7500;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public ArrayList f7501;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public ArrayList f7502;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final long f7503;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final long f7504;

    public j03(UserScriptLogActivity userScriptLogActivity) {
        this.O = userScriptLogActivity;
        this.f7494 = userScriptLogActivity.f18288;
        this.f7496 = userScriptLogActivity.f18296;
        this.f7495 = userScriptLogActivity.f18290;
        this.f7490 = userScriptLogActivity.f18294;
        this.f7491 = userScriptLogActivity.f18297;
        this.f7492 = userScriptLogActivity.f18293;
        this.f7503 = userScriptLogActivity.f18298;
        this.f7504 = userScriptLogActivity.f18291;
        this.f7499 = userScriptLogActivity.f18283;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x022d, code lost:
    
        r7.f4804 = true;
     */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        String str;
        Cursor rawQuery;
        long j;
        String str2;
        k13 m6389 = k13.m6389(this.O.getApplicationContext());
        long j2 = 0;
        if (this.f7494 == 0) {
            rawQuery = m6389.getReadableDatabase().rawQuery("SELECT coalesce(max(id),0) FROM userscript_logs", null);
            try {
                rawQuery.moveToFirst();
                long j3 = rawQuery.getLong(0);
                rawQuery.close();
                this.f7499 = j3;
            } finally {
            }
        }
        CancellationSignal cancellationSignal = this.f7493;
        m6389.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor rawQuery2 = m6389.getReadableDatabase().rawQuery("SELECT script_id,min(script_name) FROM userscript_logs WHERE script_id IS NOT NULL AND script_id<>'' GROUP BY script_id COLLATE NOCASE ORDER BY 2 COLLATE NOCASE", null, cancellationSignal);
        while (rawQuery2.moveToNext()) {
            try {
                cancellationSignal.throwIfCanceled();
                arrayList.add(new yx2(rawQuery2.getString(0), d43.m4429(rawQuery2.getString(1), rawQuery2.getString(0))));
            } finally {
            }
        }
        rawQuery2.close();
        this.f7501 = arrayList;
        CancellationSignal cancellationSignal2 = this.f7493;
        ArrayList arrayList2 = new ArrayList();
        rawQuery2 = m6389.getReadableDatabase().rawQuery("SELECT DISTINCT method COLLATE NOCASE FROM userscript_logs WHERE method IS NOT NULL AND method<>'' ORDER BY 1", null, cancellationSignal2);
        while (rawQuery2.moveToNext()) {
            try {
                cancellationSignal2.throwIfCanceled();
                arrayList2.add(rawQuery2.getString(0));
            } finally {
            }
        }
        rawQuery2.close();
        this.f7502 = arrayList2;
        Cursor rawQuery3 = m6389.getReadableDatabase().rawQuery("SELECT max_size_mb FROM userscript_log_maintenance WHERE id=1", null);
        try {
            if (!rawQuery3.moveToFirst()) {
                throw new IllegalStateException("Missing log maintenance settings");
            }
            int i2 = rawQuery3.getInt(0);
            rawQuery3.close();
            this.f7500 = i2;
            String str3 = this.f7495;
            if (!TextUtils.isEmpty(str3)) {
                Iterator it = this.f7501.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        UserScript m6441 = m6389.m6441(str3);
                        String m4429 = d43.m4429(m6441 != null ? m6441.getName() : null, str3);
                        int i3 = 0;
                        while (i3 < this.f7501.size() && ((yx2) this.f7501.get(i3)).f17012.compareToIgnoreCase(m4429) <= 0) {
                            i3++;
                        }
                        this.f7501.add(i3, new yx2(str3, m4429));
                    } else if (((yx2) it.next()).f17013.equalsIgnoreCase(str3)) {
                        break;
                    }
                }
            }
            Iterator it2 = this.f7501.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((yx2) it2.next()).f17013.equalsIgnoreCase(this.f7496)) {
                    this.f7497 = this.f7496;
                    break;
                }
            }
            d13 d13Var = new d13(this.f7497, this.f7490, this.f7491, this.f7492, this.f7503, this.f7504);
            this.f7498 = d13Var;
            long j4 = this.f7499;
            long j5 = this.f7494;
            CancellationSignal cancellationSignal3 = this.f7493;
            if (j5 < 0) {
                jk.m6316("Invalid log page");
                return null;
            }
            SQLiteDatabase readableDatabase = m6389.getReadableDatabase();
            ArrayList arrayList3 = new ArrayList();
            String m4186 = d13.m4186(d13Var, j4, arrayList3);
            if (d13Var.f4007 == null) {
                str = j5 + ",501";
            } else {
                str = null;
            }
            if (d13Var.f4007 == null) {
                j5 = 0;
            }
            e13 e13Var = new e13();
            String[] strArr = m6389.f8129;
            if (strArr != null) {
                j = 0;
            } else {
                ArrayList arrayList4 = new ArrayList();
                rawQuery = readableDatabase.rawQuery("PRAGMA table_info(userscript_logs)", null);
                try {
                    int columnIndexOrThrow = rawQuery.getColumnIndexOrThrow("name");
                    while (rawQuery.moveToNext()) {
                        String string = rawQuery.getString(columnIndexOrThrow);
                        long j6 = j2;
                        if ("message".equals(string)) {
                            str2 = "substr(message, 1, 2000) AS message";
                        } else if ("url".equals(string)) {
                            str2 = "substr(url, 1, 1000) AS url";
                        } else {
                            arrayList4.add(string);
                            j2 = j6;
                        }
                        arrayList4.add(str2);
                        j2 = j6;
                    }
                    j = j2;
                    rawQuery.close();
                    strArr = (String[]) arrayList4.toArray(new String[0]);
                    m6389.f8129 = strArr;
                } finally {
                }
            }
            Cursor query = readableDatabase.query(false, "userscript_logs", strArr, m4186, (String[]) arrayList3.toArray(new String[0]), null, null, "timestamp DESC,id DESC", str, cancellationSignal3);
            while (true) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    cancellationSignal3.throwIfCanceled();
                    UserScriptLog m6393 = k13.m6393(query);
                    if (d13.m4187(d13Var, m6393.getMessage(), m6393.getUrl())) {
                        if (j5 > j) {
                            j5--;
                        } else {
                            if (e13Var.f4805.size() == 500) {
                                break;
                            }
                            e13Var.f4805.add(m6393);
                        }
                    }
                } finally {
                }
            }
            query.close();
            return e13Var;
        } finally {
            if (rawQuery3 == null) {
                throw th;
            }
            try {
                rawQuery3.close();
                throw th;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
    }

    @Override // i.xg0
    public final void onError(Throwable th) {
        UserScriptLogActivity userScriptLogActivity = this.O;
        if (userScriptLogActivity.f18289 != this || userScriptLogActivity.isFinishing() || userScriptLogActivity.isDestroyed()) {
            return;
        }
        userScriptLogActivity.f18285 = false;
        userScriptLogActivity.f18303.setVisibility(8);
        userScriptLogActivity.invalidateOptionsMenu();
        d43.m4243(userScriptLogActivity.getApplicationContext(), th);
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        e13 e13Var = (e13) obj;
        UserScriptLogActivity userScriptLogActivity = this.O;
        if (userScriptLogActivity.f18289 != this || userScriptLogActivity.isFinishing() || userScriptLogActivity.isDestroyed()) {
            return;
        }
        userScriptLogActivity.f18285 = false;
        userScriptLogActivity.f18307 = true;
        userScriptLogActivity.f18301 = this.f7500;
        userScriptLogActivity.f18283 = this.f7499;
        userScriptLogActivity.f18299 = this.f7498;
        userScriptLogActivity.f18284 = e13Var.f4804;
        userScriptLogActivity.f18300.f8741.add(new yx2("", userScriptLogActivity.f18292));
        userScriptLogActivity.f18300.f8741.addAll(this.f7501);
        Collections.addAll(userScriptLogActivity.f18300.f8740, userScriptLogActivity.f18292, UserScriptLog.LEVEL_INFO, UserScriptLog.LEVEL_ERROR, UserScriptLog.PERMISSION_DENIED);
        userScriptLogActivity.f18300.f8735.add(userScriptLogActivity.f18292);
        userScriptLogActivity.f18300.f8735.addAll(this.f7502);
        String str = this.f7497;
        userScriptLogActivity.f18296 = str;
        userScriptLogActivity.f18295 = userScriptLogActivity.f18300.m6661(str);
        userScriptLogActivity.f18303.setVisibility(8);
        l03 l03Var = userScriptLogActivity.f18300;
        ArrayList arrayList = e13Var.f4805;
        ArrayList arrayList2 = l03Var.f8739;
        arrayList2.clear();
        ArrayList arrayList3 = l03Var.f8738;
        arrayList3.clear();
        arrayList2.addAll(arrayList);
        arrayList3.addAll(arrayList);
        UserScriptLogActivity userScriptLogActivity2 = l03Var.f8743;
        MyAppCompatActivity.setVisibility(userScriptLogActivity2.f18304, arrayList3.isEmpty() ? 0 : 8);
        if (userScriptLogActivity2.f18305 != null && userScriptLogActivity2.O != null) {
            boolean isEmpty = userScriptLogActivity2.f18300.f8738.isEmpty();
            View view = userScriptLogActivity2.O;
            if (isEmpty) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
                userScriptLogActivity2.f18305.setText(userScriptLogActivity2.getString(R.string.userscript_log_page_range, Long.valueOf(userScriptLogActivity2.f18288 + 1), Long.valueOf(userScriptLogActivity2.f18288 + userScriptLogActivity2.f18300.f8738.size())));
                int i2 = userScriptLogActivity2.f18295;
                if (i2 <= 0 || i2 >= userScriptLogActivity2.f18300.f8741.size()) {
                    userScriptLogActivity2.f18302.setText(R.string.all_scripts);
                } else {
                    userScriptLogActivity2.f18302.setText(((yx2) userScriptLogActivity2.f18300.f8741.get(userScriptLogActivity2.f18295)).f17012);
                }
            }
        }
        l03Var.notifyDataSetChanged();
        userScriptLogActivity.invalidateOptionsMenu();
    }

    @Override // i.xg0
    public final void onPreExecute() {
        UserScriptLogActivity userScriptLogActivity = this.O;
        userScriptLogActivity.f18285 = true;
        userScriptLogActivity.invalidateOptionsMenu();
        userScriptLogActivity.f18303.setVisibility(0);
        l03 l03Var = userScriptLogActivity.f18300;
        ArrayList arrayList = l03Var.f8738;
        int size = arrayList.size();
        l03Var.f8739.clear();
        arrayList.clear();
        l03Var.f8741.clear();
        l03Var.f8740.clear();
        l03Var.f8735.clear();
        if (size > 0) {
            l03Var.notifyItemRangeRemoved(0, size);
        }
        userScriptLogActivity.f18304.setVisibility(8);
    }
}
