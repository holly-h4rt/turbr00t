package i;

import android.view.View;
import java.io.File;
import java.util.HashMap;
import java.util.zip.ZipException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zf {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashMap f17300;

    public zf(int i2) {
        this.f17300 = i2 != 1 ? new HashMap() : new HashMap();
    }

    public zf(HashMap hashMap) {
        this.f17300 = hashMap;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m10352(String str) {
        if (str == null || str.isEmpty() || str.equals(".") || str.equals("..")) {
            throw new ZipException("Invalid backup filename");
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '/' || charAt == '\\' || charAt == 0) {
                throw new ZipException("Invalid backup filename");
            }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int m10353(String str) {
        return m10355(0, str);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public long m10354(long j, String str) {
        try {
            String m10358 = m10358(str, "");
            return !d43.m4749(m10358) ? Long.parseLong(m10358) : j;
        } catch (Exception unused) {
            return j;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int m10355(int i2, String str) {
        try {
            String m10358 = m10358(str, "");
            return !d43.m4749(m10358) ? Integer.parseInt(m10358) : i2;
        } catch (Exception unused) {
            return i2;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean m10356(String str) {
        return this.f17300.containsKey(str);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public String m10357(String str) {
        return m10358(str, "");
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public String m10358(String str, String str2) {
        HashMap hashMap = this.f17300;
        try {
            return hashMap.containsKey(str) ? (String) hashMap.get(str) : str2;
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean m10359(String str, boolean z) {
        try {
            String str2 = (String) this.f17300.get(str);
            if (d43.m4749(str2)) {
                return z;
            }
            if (str2.equalsIgnoreCase("true")) {
                return true;
            }
            if (str2.equalsIgnoreCase("false")) {
                return false;
            }
            return z;
        } catch (Exception unused) {
            return z;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public xf m10360(File file) {
        String absolutePath = file.getAbsolutePath();
        HashMap hashMap = this.f17300;
        xf xfVar = (xf) hashMap.get(absolutePath);
        if (xfVar != null) {
            return xfVar;
        }
        xf xfVar2 = new xf(file.getCanonicalFile());
        hashMap.put(absolutePath, xfVar2);
        return xfVar2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float m10361(View view, String str) {
        HashMap hashMap;
        float[] fArr;
        HashMap hashMap2 = this.f17300;
        if (!hashMap2.containsKey(view) || (hashMap = (HashMap) hashMap2.get(view)) == null || !hashMap.containsKey(str) || (fArr = (float[]) hashMap.get(str)) == null || fArr.length <= 0) {
            return Float.NaN;
        }
        return fArr[0];
    }
}
