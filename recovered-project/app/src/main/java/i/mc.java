package i;

import android.text.TextUtils;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mc {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f9545;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f9546;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long f9547;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f9548;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f9549;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final long f9550;

    public mc(String str, String str2, long j, String str3, long j2) {
        this.f9549 = str;
        this.f9548 = str2;
        this.f9550 = j;
        this.f9547 = j2;
        this.f9545 = str3;
        this.f9546 = m7211(str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m7211(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(46)) <= 0) {
            return false;
        }
        return str.substring(0, lastIndexOf).toLowerCase(Locale.ROOT).endsWith("_encrypted");
    }

    public final String toString() {
        return "BackupFileInfo{name='" + this.f9549 + "', path='" + this.f9548 + "', size=" + this.f9550 + ", lastModified=" + this.f9547 + ", mimeType='" + this.f9545 + "', passwordProtected=" + this.f9546 + '}';
    }
}
