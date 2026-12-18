package i;

import android.os.ParcelFileDescriptor;
import android.os.StatFs;
import android.system.Os;
import android.system.StructStatVfs;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uh2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public long f14707 = 0;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public long f14706 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public long f14708 = 0;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public long f14701 = 0;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f14699 = 0;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f14700 = 0;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public String f14704 = "";

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public String f14705 = "";

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public String f14702 = "";

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public String f14703 = "";

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
    
        if (r4.startsWith(r6 + "/") == false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uh2(String str, String str2, boolean z) {
        try {
            m9493(str, str2);
        } catch (Throwable unused) {
            if (!z) {
                return;
            }
            String m4642 = d43.m4642(d43.f4112, true);
            String m46422 = d43.m4642(d43.f4112, false);
            if (!TextUtils.isEmpty(m4642)) {
            }
            if (!TextUtils.isEmpty(m46422)) {
                if (str.startsWith(m46422 + "/")) {
                    m4642 = m46422;
                    if (TextUtils.isEmpty(m4642)) {
                        try {
                            m9493(m4642, str2);
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    return;
                }
            }
            m4642 = null;
            if (TextUtils.isEmpty(m4642)) {
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m9490(String str, HashMap hashMap) {
        if (!d43.m4749(str)) {
            String m4251 = d43.m4251(str, "/");
            if (!d43.m4749(m4251)) {
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (d43.m4251((String) entry.getKey(), "/").equals(m4251)) {
                        return (String) entry.getValue();
                    }
                }
            }
        }
        return "";
    }

    public final String toString() {
        return "Total: " + this.f14707 + ", Free: " + this.f14706 + ", Used: " + this.f14708 + ", Available: " + this.f14701;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x015f, code lost:
    
        r9.f14703 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0102 -> B:55:0x0103). Please report as a decompilation issue!!! */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9491(HashMap hashMap) {
        String str;
        String m4519;
        int lastIndexOf;
        String m9490;
        if (d43.m4749(this.f14704) || hashMap.size() == 0) {
            return;
        }
        String m4251 = d43.m4251(this.f14704, "/");
        if (d43.m4749(m4251)) {
            return;
        }
        Iterator it = hashMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                String str2 = this.f14704;
                Locale locale = Locale.ROOT;
                if (str2.toLowerCase(locale).startsWith("/storage/emulated/") || this.f14704.toLowerCase(locale).startsWith("/mnt/shell/emulated/")) {
                    try {
                        m4519 = d43.m4519(this.f14704.trim(), "/");
                        lastIndexOf = m4519.lastIndexOf(47);
                    } catch (Exception unused) {
                    }
                    if (lastIndexOf > 0) {
                        str = m4519.substring(0, lastIndexOf);
                    } else {
                        if (lastIndexOf == 0 && m4519.length() > lastIndexOf + 1) {
                            str = "/";
                        }
                        str = null;
                    }
                    if (!d43.m4749(str)) {
                        str = d43.m4251(str, "/");
                    }
                } else {
                    str = "";
                }
                if (d43.m4749(str)) {
                    return;
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (d43.m4251((String) entry.getKey(), "/").equals(str)) {
                        this.f14703 = m9490("/data", hashMap);
                        this.f14702 = (String) entry.getValue();
                        if (d43.m4749(this.f14703) || d43.m4749(this.f14702) || !this.f14703.equalsIgnoreCase(this.f14702)) {
                            return;
                        }
                    }
                }
                return;
            }
            Map.Entry entry2 = (Map.Entry) it.next();
            String m42512 = d43.m4251((String) entry2.getKey(), "/");
            if (m42512.equals(m4251)) {
                Locale locale2 = Locale.ROOT;
                if (m42512.toLowerCase(locale2).startsWith("storage/emulated") || m42512.toLowerCase(locale2).startsWith("mnt/shell/emulated/")) {
                    m9490 = m9490("/data", hashMap);
                } else {
                    if (m42512.toLowerCase(locale2).startsWith("storage/") || m42512.toLowerCase(locale2).startsWith("removable/")) {
                        String[] split = m42512.split("/");
                        if (split.length > 1) {
                            m9490 = m9490("/mnt/media_rw/" + split[1], hashMap);
                        }
                    }
                    this.f14702 = (String) entry2.getValue();
                    if (d43.m4749(this.f14703) || d43.m4749(this.f14702) || !this.f14703.equalsIgnoreCase(this.f14702)) {
                        return;
                    }
                }
                this.f14703 = m9490;
                this.f14702 = (String) entry2.getValue();
                if (d43.m4749(this.f14703)) {
                    return;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m9492() {
        if (d43.m4749(this.f14703) || d43.m4749(this.f14702)) {
            return !d43.m4749(this.f14702) ? this.f14702 : this.f14703;
        }
        return this.f14702 + " -> " + this.f14703;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9493(String str, String str2) {
        StatFs statFs;
        this.f14704 = str;
        this.f14705 = str2;
        try {
            statFs = new StatFs(str);
        } catch (Throwable th) {
            ParcelFileDescriptor parcelFileDescriptor = null;
            statFs = null;
            try {
                ParcelFileDescriptor openFileDescriptor = d43.f4112.getContentResolver().openFileDescriptor(new lx0(this.f14704).m7017(), "r");
                try {
                    StructStatVfs fstatvfs = Os.fstatvfs(openFileDescriptor.getFileDescriptor());
                    long j = fstatvfs.f_blocks;
                    long j2 = fstatvfs.f_frsize;
                    this.f14707 = j * j2;
                    this.f14706 = fstatvfs.f_bfree * j2;
                    this.f14701 = fstatvfs.f_bavail * j2;
                    d43.m4387(openFileDescriptor);
                } catch (Throwable unused) {
                    parcelFileDescriptor = openFileDescriptor;
                    d43.m4387(parcelFileDescriptor);
                    throw th;
                }
            } catch (Throwable unused2) {
            }
        }
        if (statFs != null) {
            this.f14707 = statFs.getTotalBytes();
            this.f14706 = statFs.getFreeBytes();
            this.f14701 = statFs.getAvailableBytes();
        }
        long j3 = this.f14707;
        long j4 = this.f14706;
        long j5 = j3 - j4;
        this.f14708 = j5;
        if (j3 > 0) {
            this.f14699 = (int) ((j5 * 100) / j3);
            this.f14700 = (int) ((j4 * 100) / j3);
            long j6 = (this.f14701 * 100) / j3;
        }
    }
}
