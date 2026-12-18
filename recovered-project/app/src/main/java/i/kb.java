package i;

import com.arthenica.ffmpegkit.FFmpegKitConfig;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kb {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public volatile t0 f8318;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public volatile boolean f8319;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m6492(fd1 fd1Var) {
        String m7547;
        if (fd1Var != null) {
            ArrayList arrayList = (ArrayList) fd1Var.f5531;
            if (!arrayList.isEmpty() && (m7547 = ((ni2) arrayList.get(0)).m7547("codec_name")) != null && !m7547.isEmpty()) {
                return m7547;
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m6493(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r15v1, types: [i.t0, i.jj1] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final fd1 m6494(String str, lx0 lx0Var) {
        qb1 qb1Var;
        if (this.f8319) {
            return null;
        }
        String O = lx0Var.O("r");
        try {
            ?? t0Var = new t0(new String[]{"-v", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "-hide_banner", "-select_streams", str, "-show_entries", "stream=codec_name,pix_fmt:format=format_name:format_tags=major_brand", "-of", "json", "-i", O}, 5);
            this.f8318 = t0Var;
            if (!this.f8319) {
                FFmpegKitConfig.m2634(t0Var);
            }
            fd1 fd1Var = (this.f8319 || (qb1Var = t0Var.f13703) == null || qb1Var.f12167 != 0) ? null : t0Var.f7855;
            this.f8318 = null;
            d43.m4739(O);
            return fd1Var;
        } catch (Throwable th) {
            this.f8318 = null;
            d43.m4739(O);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x018e, code lost:
    
        if ("qt".equals((r5 == null ? null : r5.optJSONObject("tags")).optString("major_brand").trim()) == false) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0283 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lx0 m6495(lx0 lx0Var, lx0 lx0Var2, lx0 lx0Var3, boolean z) {
        lx0 lx0Var4;
        boolean z2;
        String str;
        String str2;
        boolean z3;
        t0 t0Var;
        String str3;
        boolean z4;
        boolean z5;
        qb1 qb1Var;
        if (!this.f8319) {
            FFmpegKitConfig.m2641();
            try {
                fd1 m6494 = m6494("v:0", lx0Var);
                fd1 m64942 = m6494 == null ? null : m6494("a:0", lx0Var2);
                FFmpegKitConfig.m2639();
                String m6492 = m6492(m6494);
                String m64922 = m6492(m64942);
                if (!this.f8319 && m6492 != null && m64922 != null) {
                    jb jbVar = jb.MOV;
                    jb jbVar2 = jb.MP4;
                    ArrayList arrayList = new ArrayList(3);
                    if (m6493(m6492, "vp8", "vp9", "av1") && m6493(m64922, "opus", "vorbis")) {
                        arrayList.add(jb.WEBM);
                    } else if (m6493(m6492, "h264", "hevc", "mpeg4", "av1", "vp9") && m6493(m64922, "aac", "mp3", "ac3", "eac3", "alac")) {
                        arrayList.add(jbVar2);
                    } else if ((m6493(m6492, "h264", "hevc", "mpeg4", "mjpeg", "jpeg2000", "png", "prores", "dnxhd", "qtrle", "rpza", "svq1", "svq3", "dvvideo") || ("rawvideo".equals(m6492) && m6493(((ni2) ((ArrayList) m6494.f5531).get(0)).m7547("pix_fmt"), "yuyv422", "uyvy422", "rgb555be", "rgb555le", "rgb565le", "rgb565be", "gray16be", "rgb24", "bgr24", "argb", "bgra", "rgba", "abgr", "rgb48be", "gray"))) && m6493(m64922, "aac", "mp3", "ac3", "eac3", "alac", "pcm_s8", "pcm_u8", "pcm_s16le", "pcm_s16be", "pcm_s24le", "pcm_s24be", "pcm_s32le", "pcm_s32be", "pcm_f32le", "pcm_f32be", "pcm_f64le", "pcm_f64be", "pcm_alaw", "pcm_mulaw")) {
                        arrayList.add(jbVar);
                    }
                    arrayList.add(jb.MKV);
                    JSONObject optJSONObject = ((JSONObject) m6494.f5530).optJSONObject("format");
                    String optString = (optJSONObject == null || !optJSONObject.has("format_name")) ? null : optJSONObject.optString("format_name");
                    if (optString != null) {
                        String[] split = optString.split(",");
                        int length = split.length;
                        jb jbVar3 = null;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            String str4 = split[i2];
                            if (!"mov".equals(str4)) {
                                jb[] values = jb.values();
                                fd1 fd1Var = m6494;
                                int length2 = values.length;
                                String[] strArr = split;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length2) {
                                        break;
                                    }
                                    int i4 = length2;
                                    jb jbVar4 = values[i3];
                                    int i5 = i3;
                                    if (jbVar4.f7667.equals(str4)) {
                                        jbVar3 = jbVar4;
                                        break;
                                    }
                                    i3 = i5 + 1;
                                    length2 = i4;
                                }
                                if (jbVar3 != null) {
                                    break;
                                }
                                i2++;
                                m6494 = fd1Var;
                                split = strArr;
                            } else {
                                JSONObject optJSONObject2 = ((JSONObject) m6494.f5530).optJSONObject("format");
                                if ((optJSONObject2 == null ? null : optJSONObject2.optJSONObject("tags")) != null) {
                                    JSONObject optJSONObject3 = ((JSONObject) m6494.f5530).optJSONObject("format");
                                }
                                jbVar = jbVar2;
                                jbVar3 = jbVar;
                            }
                        }
                        if (jbVar3 != null && !arrayList.contains(jbVar3)) {
                            arrayList.add(jbVar3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        jb jbVar5 = (jb) it.next();
                        if (this.f8319) {
                            break;
                        }
                        String m4587 = d43.m4587(lx0Var3.f9191.getName(), jbVar5.f7666);
                        if (jbVar5.f7666.equalsIgnoreCase(d43.m4542(lx0Var3.f9191.getName(), false))) {
                            lx0Var4 = lx0Var3;
                        } else {
                            String parent = lx0Var3.f9191.getParent();
                            if (z) {
                                m4587 = d43.m4545(lx0Var3.f9191.getParent(), m4587);
                            }
                            lx0Var4 = new lx0(parent, m4587);
                        }
                        try {
                            lx0Var4.m7000();
                            str = lx0Var.O("r");
                        } catch (Throwable th) {
                            th = th;
                            z2 = false;
                            str = null;
                        }
                        try {
                            str2 = lx0Var2.O("r");
                            try {
                                str3 = lx0Var4.O("w");
                                try {
                                    di0 di0Var = new di0(new String[]{"-y", "-i", str, "-i", str2, "-map", "0:v:0", "-map", "1:a:0", "-c", "copy", "-f", jbVar5.f7667, str3}, FFmpegKitConfig.f1783);
                                    this.f8318 = di0Var;
                                    if (!this.f8319) {
                                        FFmpegKitConfig.m2636(di0Var);
                                    }
                                    if (this.f8319 || (qb1Var = di0Var.f13703) == null || qb1Var.f12167 != 0) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                        try {
                                            if (lx0Var4.m7021(false) > 0) {
                                                z5 = true;
                                                if (!z5) {
                                                    this.f8318 = null;
                                                    d43.m4739(str);
                                                    d43.m4739(str2);
                                                    d43.m4739(str3);
                                                    if (!z5) {
                                                        lx0Var4.m7000();
                                                    }
                                                    return lx0Var4;
                                                }
                                                try {
                                                    if (!this.f8319) {
                                                        Objects.toString(di0Var.f13703);
                                                        lx0Var4.f9191.getName();
                                                    }
                                                    this.f8318 = null;
                                                    d43.m4739(str);
                                                    d43.m4739(str2);
                                                    d43.m4739(str3);
                                                    if (!z5) {
                                                        lx0Var4.m7000();
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    z3 = z5;
                                                    t0Var = null;
                                                    this.f8318 = t0Var;
                                                    d43.m4739(str);
                                                    d43.m4739(str2);
                                                    d43.m4739(str3);
                                                    if (!z3) {
                                                        lx0Var4.m7000();
                                                    }
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z3 = z4;
                                            t0Var = null;
                                            this.f8318 = t0Var;
                                            d43.m4739(str);
                                            d43.m4739(str2);
                                            d43.m4739(str3);
                                            if (!z3) {
                                            }
                                            throw th;
                                        }
                                    }
                                    z5 = z4;
                                    if (!z5) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z4 = false;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                z2 = false;
                                z3 = z2;
                                t0Var = null;
                                str3 = null;
                                this.f8318 = t0Var;
                                d43.m4739(str);
                                d43.m4739(str2);
                                d43.m4739(str3);
                                if (!z3) {
                                }
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            z2 = false;
                            str2 = null;
                            z3 = z2;
                            t0Var = null;
                            str3 = null;
                            this.f8318 = t0Var;
                            d43.m4739(str);
                            d43.m4739(str2);
                            d43.m4739(str3);
                            if (!z3) {
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th7) {
                FFmpegKitConfig.m2639();
                throw th7;
            }
        }
        return null;
    }
}
