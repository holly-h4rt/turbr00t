package i;

import android.text.TextUtils;
import idm.internet.download.manager.userscript.UserScriptLog;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d13 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final long f4005;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final long f4006;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f4007;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f4008;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f4009;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f4010;

    public d13(String str, String str2, String str3, String str4, long j, long j2) {
        if (j > 0 && j2 > 0 && j > j2) {
            jk.m6316("Invalid log date range");
            throw null;
        }
        this.f4009 = str;
        this.f4008 = str2;
        this.f4010 = str3;
        this.f4007 = TextUtils.isEmpty(str4) ? null : str4.toLowerCase(Locale.ROOT);
        this.f4005 = j;
        this.f4006 = j2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m4186(d13 d13Var, long j, ArrayList arrayList) {
        long j2 = d13Var.f4006;
        long j3 = d13Var.f4005;
        String str = d13Var.f4010;
        String str2 = d13Var.f4008;
        StringBuilder sb = new StringBuilder("id<=?");
        arrayList.add(String.valueOf(j));
        String str3 = d13Var.f4009;
        if (!TextUtils.isEmpty(str3)) {
            sb.append(" AND script_id=? COLLATE NOCASE");
            arrayList.add(str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" AND (level IS NULL OR level=? COLLATE NOCASE");
            arrayList.add(str2);
            if (UserScriptLog.PERMISSION_DENIED.equalsIgnoreCase(str2)) {
                sb.append(" OR permission_denied=1");
            }
            sb.append(')');
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(" AND (method IS NULL OR method=? COLLATE NOCASE)");
            arrayList.add(str);
        }
        if (j3 > 0) {
            sb.append(" AND timestamp>=?");
            arrayList.add(String.valueOf(j3));
        }
        if (j2 > 0) {
            sb.append(" AND (timestamp<=? OR timestamp IS NULL)");
            arrayList.add(String.valueOf(j2));
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m4187(d13 d13Var, String str, String str2) {
        String str3 = d13Var.f4007;
        return str3 == null || (str != null && str.toLowerCase(Locale.ROOT).contains(str3)) || (str2 != null && str2.toLowerCase(Locale.ROOT).contains(str3));
    }
}
