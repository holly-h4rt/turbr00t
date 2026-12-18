package i;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class de2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f4395;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f4396;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final SharedPreferences f4397;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f4398;

    public de2(Context context, String str, String str2, String str3) {
        this.f4396 = str2;
        this.f4398 = str;
        this.f4395 = str3;
        this.f4397 = context.getSharedPreferences(str, 4);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SharedPreferencesImport(@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append("){sharedPrefsName='");
        sb.append(this.f4398);
        sb.append("', sharedPrefsKey='");
        sb.append(this.f4396);
        sb.append("', trayKey='");
        return vs1.m9757(sb, this.f4395, "'}");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m4814(ot2 ot2Var) {
        if (ot2Var == null) {
            Log.wtf("Tray", "migration " + this + " failed, saved data in tray is null");
            return;
        }
        String str = ot2Var.f10876;
        SharedPreferences sharedPreferences = this.f4397;
        Map<String, ?> all = sharedPreferences.getAll();
        String str2 = this.f4396;
        String obj = all.get(str2).toString();
        if (str == null ? obj == null : str.equals(obj)) {
            sharedPreferences.edit().remove(str2).apply();
        }
    }
}
