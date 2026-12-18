package i;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class fj0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final HashMap f5627;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final HashMap f5628;

    static {
        HashMap hashMap = new HashMap();
        f5628 = hashMap;
        HashMap hashMap2 = new HashMap();
        f5627 = hashMap2;
        hashMap.put("srt", "application/x-subrip");
        hashMap.put("vtt", "text/vtt");
        hashMap.put("ssa", "text/x-ssa");
        hashMap.put("ass", "text/x-ssa");
        hashMap.put("ttml", "application/ttml+xml");
        hashMap.put("dfxp", "application/ttml+xml");
        hashMap.put("xml", "application/ttml+xml");
        hashMap.put("smi", "application/x-sami");
        hashMap.put("sami", "application/x-sami");
        hashMap.put("mpl", "application/x-mpl2");
        hashMap.put("mpl2", "application/x-mpl2");
        hashMap.put("sbv", "application/x-subrip");
        hashMap.put("lrc", "application/x-subrip");
        hashMap.put("rt", "application/x-realtext");
        hashMap.put("jss", "application/x-jacosub");
        hashMap.put("stl", "application/x-stl");
        hashMap.put("pjs", "application/x-pjs");
        hashMap.put("vplayer", "application/x-vplayer");
        hashMap.put("arib", "application/x-arib-caption");
        hashMap.put("b24", "application/x-arib-caption");
        hashMap.put("ttx", "application/x-dvb-teletext");
        hashMap.put("teletext", "application/x-dvb-teletext");
        hashMap.put("vbi", "application/x-ivtv-vbi");
        hashMap.put("sub", "application/x-microdvd");
        hashMap.put("idx", "application/vobsub");
        hashMap.put("sup", "application/pgs");
        hashMap.put("pgs", "application/pgs");
        hashMap.put("dvbsub", "application/dvbsubs");
        hashMap2.put("application/x-subrip", "application/x-subrip");
        hashMap2.put("text/srt", "application/x-subrip");
        hashMap2.put("text/vtt", "text/vtt");
        hashMap2.put("text/webvtt", "text/vtt");
        hashMap2.put("text/x-ssa", "text/x-ssa");
        hashMap2.put("text/x-ass", "text/x-ssa");
        hashMap2.put("application/x-ssa", "text/x-ssa");
        hashMap2.put("application/x-substation-alpha", "text/x-ssa");
        hashMap2.put("application/ttml+xml", "application/ttml+xml");
        hashMap2.put("application/x-ttml", "application/ttml+xml");
        hashMap2.put("application/dfxp+xml", "application/ttml+xml");
        hashMap2.put("application/x-dfxp+xml", "application/ttml+xml");
        hashMap2.put("application/x-ttml+xml", "application/ttml+xml");
        hashMap2.put("application/imsc1+xml", "application/ttml+xml");
        hashMap2.put("application/x-imsc", "application/ttml+xml");
        hashMap2.put("application/x-sami", "application/x-sami");
        hashMap2.put("application/smil", "application/x-sami");
        hashMap2.put("application/x-microdvd", "application/x-microdvd");
        hashMap2.put("application/x-subviewer", "application/x-subviewer");
        hashMap2.put("application/x-mpl2", "application/x-mpl2");
        hashMap2.put("application/vobsub", "application/vobsub");
        hashMap2.put("application/x-vobsub", "application/vobsub");
        hashMap2.put("application/x-svcd-sub", "application/vobsub");
        hashMap2.put("application/pgs", "application/pgs");
        hashMap2.put("application/x-pgs", "application/pgs");
        hashMap2.put("application/x-xsub", "application/x-xsub");
        hashMap2.put("video/x-divx-sub", "application/x-xsub");
        hashMap2.put("application/dvbsubs", "application/dvbsubs");
        hashMap2.put("application/x-dvbsub", "application/dvbsubs");
        hashMap2.put("application/x-dvbsubs", "application/dvbsubs");
        hashMap2.put("application/x-quicktime-tx3g", "application/x-quicktime-tx3g");
        hashMap2.put("application/x-mov-text", "application/x-quicktime-tx3g");
        hashMap2.put("video/mp4v-es", "application/x-quicktime-tx3g");
        hashMap2.put("text/3gpp-tt", "application/x-quicktime-tx3g");
        hashMap2.put("application/mp4-is-text", "application/x-quicktime-tx3g");
        hashMap2.put("text/realtext", "application/x-realtext");
        hashMap2.put("application/x-realtext", "application/x-realtext");
        hashMap2.put("text/x-jacosub", "application/x-jacosub");
        hashMap2.put("application/x-jacosub", "application/x-jacosub");
        hashMap2.put("application/x-ebu-stl", "application/x-stl");
        hashMap2.put("text/x-stl", "application/x-stl");
        hashMap2.put("application/x-stl", "application/x-stl");
        hashMap2.put("application/x-pjs", "application/x-pjs");
        hashMap2.put("text/x-pjs", "application/x-pjs");
        hashMap2.put("application/x-vplayer", "application/x-vplayer");
        hashMap2.put("text/x-vplayer", "application/x-vplayer");
        hashMap2.put("application/x-hdmv-text-subtitle", "application/x-hdmv-text-subtitle");
        hashMap2.put("application/hdmv-text-subtitle", "application/x-hdmv-text-subtitle");
        hashMap2.put("application/x-textst", "application/x-hdmv-text-subtitle");
        hashMap2.put("application/x-arib-caption", "application/x-arib-caption");
        hashMap2.put("application/arib-caption", "application/x-arib-caption");
        hashMap2.put("text/x-arib-caption", "application/x-arib-caption");
        hashMap2.put("application/x-dvb-teletext", "application/x-dvb-teletext");
        hashMap2.put("application/dvb-teletext", "application/x-dvb-teletext");
        hashMap2.put("text/x-dvb-teletext", "application/x-dvb-teletext");
        hashMap2.put("application/x-ivtv-vbi", "application/x-ivtv-vbi");
        hashMap2.put("application/ivtv-vbi", "application/x-ivtv-vbi");
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m5395(String str) {
        return str == null || str.trim().isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d4, code lost:
    
        if (r9 != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0141, code lost:
    
        if (r2 != null) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m5396(Uri uri, ContentResolver contentResolver, byte[] bArr) {
        Uri uri2;
        ContentResolver contentResolver2;
        String str;
        int i2;
        String str2;
        String str3;
        InputStream byteArrayInputStream;
        String str4;
        Cursor query;
        int columnIndex;
        String str5 = null;
        if (contentResolver != null && "content".equals(uri.getScheme())) {
            try {
                uri2 = uri;
                contentResolver2 = contentResolver;
                try {
                    query = contentResolver2.query(uri2, new String[]{"_display_name"}, null, null, null);
                } catch (RuntimeException unused) {
                }
            } catch (RuntimeException unused2) {
            }
            if (query != null) {
                try {
                    if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_display_name")) >= 0) {
                        str = query.getString(columnIndex);
                        if (!m5395(str)) {
                            query.close();
                            String[] strArr = {str, uri2.getQueryParameter("filename"), uri2.getPath(), Uri.decode(uri2.getLastPathSegment())};
                            i2 = 0;
                            while (true) {
                                if (i2 >= 4) {
                                    str2 = null;
                                    break;
                                }
                                str2 = strArr[i2];
                                if (!m5395(str2)) {
                                    break;
                                }
                                i2++;
                            }
                            if (!m5395(str2)) {
                                int indexOf = str2.indexOf(63);
                                if (indexOf >= 0) {
                                    str2 = str2.substring(0, indexOf);
                                }
                                int max = Math.max(str2.lastIndexOf(47), str2.lastIndexOf(92));
                                int lastIndexOf = str2.lastIndexOf(46);
                                if (lastIndexOf > max && lastIndexOf != str2.length() - 1) {
                                    str3 = str2.substring(lastIndexOf + 1).toLowerCase(Locale.ROOT);
                                    if (str3 != null) {
                                        return null;
                                    }
                                    if ("sub".equals(str3) && (contentResolver2 != null || bArr != null)) {
                                        try {
                                            byteArrayInputStream = bArr != null ? new ByteArrayInputStream(bArr) : contentResolver2.openInputStream(uri2);
                                        } catch (IOException | RuntimeException unused3) {
                                        }
                                        if (byteArrayInputStream != null) {
                                            try {
                                                String readLine = new BufferedReader(new InputStreamReader(byteArrayInputStream)).readLine();
                                                if (readLine != null) {
                                                    String trim = readLine.trim();
                                                    if (trim.matches("^\\{\\d+\\}\\{\\d+\\}.*")) {
                                                        str4 = "application/x-microdvd";
                                                    } else if (trim.matches("^\\d{1,3}:\\d{1,2}:\\d{1,2}[.,]\\d{1,3}\\s*,.*")) {
                                                        str4 = "application/x-subviewer";
                                                    } else if (trim.matches("^\\[\\d+]\\[\\d+].*")) {
                                                        byteArrayInputStream.close();
                                                        str5 = "application/x-mpl2";
                                                        if (str5 != null) {
                                                            return str5;
                                                        }
                                                    }
                                                    byteArrayInputStream.close();
                                                    str5 = str4;
                                                    if (str5 != null) {
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                        byteArrayInputStream.close();
                                        if (str5 != null) {
                                        }
                                    } else if ("txt".equals(str3) && (contentResolver2 != null || bArr != null)) {
                                        try {
                                            byteArrayInputStream = bArr != null ? new ByteArrayInputStream(bArr) : contentResolver2.openInputStream(uri2);
                                        } catch (IOException | RuntimeException unused4) {
                                        }
                                        if (byteArrayInputStream != null) {
                                            try {
                                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream));
                                                String readLine2 = bufferedReader.readLine();
                                                if (readLine2 != null) {
                                                    String trim2 = readLine2.trim();
                                                    if (trim2.matches("^\\d{1,3}:\\d{1,2}:\\d{1,2}(?:\\.\\d{1,2})?(?:(?:\\s*[:=]\\s*)|\\s+).*$")) {
                                                        byteArrayInputStream.close();
                                                        str5 = "application/x-vplayer";
                                                    } else {
                                                        String readLine3 = bufferedReader.readLine();
                                                        if (readLine3 != null && trim2.matches("^\\[\\d+]\\[\\d*].*")) {
                                                            if (readLine3.trim().matches("^\\[\\d+]\\[\\d*].*")) {
                                                                byteArrayInputStream.close();
                                                                str5 = "application/x-mpl2";
                                                            }
                                                        }
                                                    }
                                                    if (str5 != null) {
                                                        return str5;
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                        byteArrayInputStream.close();
                                        if (str5 != null) {
                                        }
                                    }
                                    return (String) f5628.get(str3);
                                }
                            }
                            str3 = null;
                            if (str3 != null) {
                            }
                        }
                    }
                } finally {
                }
            }
            if (query != null) {
                query.close();
            }
            str = null;
            String[] strArr2 = {str, uri2.getQueryParameter("filename"), uri2.getPath(), Uri.decode(uri2.getLastPathSegment())};
            i2 = 0;
            while (true) {
                if (i2 >= 4) {
                }
                i2++;
            }
            if (!m5395(str2)) {
            }
            str3 = null;
            if (str3 != null) {
            }
        }
        uri2 = uri;
        contentResolver2 = contentResolver;
        str = null;
        String[] strArr22 = {str, uri2.getQueryParameter("filename"), uri2.getPath(), Uri.decode(uri2.getLastPathSegment())};
        i2 = 0;
        while (true) {
            if (i2 >= 4) {
            }
            i2++;
        }
        if (!m5395(str2)) {
        }
        str3 = null;
        if (str3 != null) {
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m5397(String str) {
        if (m5395(str)) {
            return str;
        }
        String trim = str.toLowerCase(Locale.ROOT).trim();
        int indexOf = trim.indexOf(59);
        if (indexOf >= 0) {
            trim = trim.substring(0, indexOf).trim();
        }
        String str2 = (String) f5627.get(trim);
        return str2 != null ? str2 : trim;
    }
}
