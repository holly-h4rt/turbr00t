package i;

import acr.browser.lightning.view.BookmarksWriter;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ok1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final va3 f10767;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f10768;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f10769;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f10770;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f10771;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final Pattern f10762 = Pattern.compile("/(file|folder|embed)/([A-Za-z0-9_-]{8})/?", 2);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final Pattern f10765 = Pattern.compile("([!]|[FE]!)(([A-Za-z0-9_-]){8})(?:!(.*))?", 2);

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final Pattern f10766 = Pattern.compile("[A-Za-z0-9_-]{8}");

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final Pattern f10763 = Pattern.compile("[A-Za-z0-9_+/,=-]*");

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final Pattern f10764 = Pattern.compile("(?:[0-9]+s)?(?:1a)?(?:1m)?(?:1v)?(?:1c)?");

    public ok1(String str, String str2, String str3, boolean z, boolean z2) {
        this.f10770 = str;
        this.f10769 = str2;
        this.f10771 = str3;
        this.f10768 = z;
        this.f10767 = (!z || z2) ? va3.MEGA_FILE : va3.MEGA_FOLDER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ok1 m7673(String str) {
        String path;
        boolean equalsIgnoreCase;
        boolean equalsIgnoreCase2;
        String group;
        int i2;
        String str2;
        boolean z;
        String str3;
        String str4;
        int indexOf;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String decode = Uri.decode(str);
        if (decode.startsWith("mega://")) {
            decode = "https://mega.nz/".concat(decode.substring(7));
        }
        if (!decode.contains("://")) {
            decode = "https://".concat(decode);
        }
        Uri parse = Uri.parse(decode);
        if ((!"https".equalsIgnoreCase(parse.getScheme()) && !"http".equalsIgnoreCase(parse.getScheme())) || !m7674(parse.getHost()) || parse.getUserInfo() != null) {
            return null;
        }
        if ((parse.getPort() != -1 && parse.getPort() != 80 && parse.getPort() != 443) || (path = parse.getPath()) == null) {
            return null;
        }
        String encodedFragment = parse.getEncodedFragment();
        Matcher matcher = f10762.matcher(path);
        if (matcher.matches()) {
            equalsIgnoreCase = BookmarksWriter.FOLDER.equalsIgnoreCase(matcher.group(1));
            equalsIgnoreCase2 = "embed".equalsIgnoreCase(matcher.group(1));
            group = matcher.group(2);
            if (encodedFragment == null) {
                encodedFragment = "";
            }
            if (equalsIgnoreCase) {
                int indexOf2 = encodedFragment.indexOf("/file/");
                int indexOf3 = encodedFragment.indexOf("/folder/");
                if (indexOf2 >= 0 && indexOf3 >= 0) {
                    return null;
                }
                int max = Math.max(indexOf2, indexOf3);
                if (max >= 0) {
                    i2 = (~indexOf2) >>> 31;
                    str2 = encodedFragment.substring((indexOf2 >= 0 ? 6 : 8) + max);
                    encodedFragment = encodedFragment.substring(0, max);
                    str3 = str2;
                    z = i2;
                    boolean z2 = equalsIgnoreCase;
                    String str5 = group;
                    if (equalsIgnoreCase2 && encodedFragment.contains("!")) {
                        indexOf = encodedFragment.indexOf(33);
                        if (f10764.matcher(encodedFragment.substring(indexOf + 1)).matches()) {
                            return null;
                        }
                        encodedFragment = encodedFragment.substring(0, indexOf);
                    }
                    str4 = encodedFragment;
                    if (!f10763.matcher(str4).matches()) {
                        return null;
                    }
                    if (str3 == null || f10766.matcher(str3).matches()) {
                        return new ok1(str5, str4, str3, z2, z);
                    }
                    return null;
                }
                str2 = null;
                i2 = 0;
                str3 = str2;
                z = i2;
                boolean z22 = equalsIgnoreCase;
                String str52 = group;
                if (equalsIgnoreCase2) {
                    indexOf = encodedFragment.indexOf(33);
                    if (f10764.matcher(encodedFragment.substring(indexOf + 1)).matches()) {
                    }
                }
                str4 = encodedFragment;
                if (!f10763.matcher(str4).matches()) {
                }
            } else {
                str3 = null;
                z = 0;
                boolean z222 = equalsIgnoreCase;
                String str522 = group;
                if (equalsIgnoreCase2) {
                }
                str4 = encodedFragment;
                if (!f10763.matcher(str4).matches()) {
                }
            }
        } else {
            if ((!path.isEmpty() && !path.equals("/")) || encodedFragment == null) {
                return null;
            }
            Matcher matcher2 = f10765.matcher(encodedFragment);
            if (!matcher2.matches()) {
                return null;
            }
            equalsIgnoreCase = "F!".equalsIgnoreCase(matcher2.group(1));
            equalsIgnoreCase2 = "E!".equalsIgnoreCase(matcher2.group(1));
            group = matcher2.group(2);
            String group2 = matcher2.group(4) != null ? matcher2.group(4) : "";
            if (equalsIgnoreCase) {
                int indexOf4 = group2.indexOf(63);
                int indexOf5 = group2.indexOf(33);
                if (indexOf4 >= 0 && indexOf5 >= 0) {
                    return null;
                }
                int max2 = Math.max(indexOf4, indexOf5);
                if (max2 >= 0) {
                    i2 = (~indexOf4) >>> 31;
                    String substring = group2.substring(max2 + 1);
                    String substring2 = group2.substring(0, max2);
                    str2 = substring;
                    encodedFragment = substring2;
                    str3 = str2;
                    z = i2;
                    boolean z2222 = equalsIgnoreCase;
                    String str5222 = group;
                    if (equalsIgnoreCase2) {
                    }
                    str4 = encodedFragment;
                    if (!f10763.matcher(str4).matches()) {
                    }
                }
            }
            encodedFragment = group2;
            str2 = null;
            i2 = 0;
            str3 = str2;
            z = i2;
            boolean z22222 = equalsIgnoreCase;
            String str52222 = group;
            if (equalsIgnoreCase2) {
            }
            str4 = encodedFragment;
            if (!f10763.matcher(str4).matches()) {
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m7674(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.equals("mega.nz") || lowerCase.endsWith(".mega.nz") || lowerCase.equals("mega.co.nz") || lowerCase.endsWith(".mega.co.nz") || lowerCase.equals("mega.io") || lowerCase.endsWith(".mega.io") || lowerCase.equals("mega.app") || lowerCase.endsWith(".mega.app");
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String m7675() {
        StringBuilder sb = new StringBuilder("https://mega.nz/");
        sb.append(this.f10768 ? "folder/" : "file/");
        sb.append(this.f10770);
        sb.append("#");
        sb.append(this.f10769.replace('+', '-').replace('/', '_').replace("=", "").replace(",", ""));
        String sb2 = sb.toString();
        String str = this.f10771;
        if (str != null) {
            return vs1.m9757(zw1.m10436(sb2), this.f10767 == va3.MEGA_FILE ? "/file/" : "/folder/", str);
        }
        return sb2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m7676() {
        String str = this.f10769;
        if (!str.isEmpty()) {
            try {
                int length = Base64.decode(str.replace('-', '+').replace('_', '/').replace(",", ""), 2).length;
                if (this.f10768) {
                    if (length == 16 || length == 32) {
                        return true;
                    }
                } else if (length == 32) {
                    return true;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return false;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m7677(String str) {
        if (!this.f10768 || !f10766.matcher(str).matches()) {
            jk.m6316("A shared folder and a file handle are required");
            return null;
        }
        return "https://mega.nz/folder/" + this.f10770 + "#" + this.f10769.replace('+', '-').replace('/', '_').replace("=", "").replace(",", "") + "/file/" + str;
    }
}
