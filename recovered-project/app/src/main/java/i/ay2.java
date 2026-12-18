package i;

import acr.browser.lightning.constant.BookmarkPage;
import android.content.Context;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import java.util.Locale;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class ay2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final TreeSet f2905;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final TreeSet f2906;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final TreeSet f2907;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Pattern f2908 = Pattern.compile("(?i)((?:http|https|file)://|(?:inline|data|about|javascript):|(?:.*:.*@))(.*)");

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final TreeSet f2909;

    static {
        Pattern.compile("^http://(.*?)/?$");
        f2907 = d43.m4628("about:bookmarks", "about:bookmark", "about:favorites", "about:favorite", "chrome://bookmarks", "chrome://bookmark", "chrome://favorites", "chrome://favorite", "chrome-native://bookmarks", "edge://favorites", "edge://favorite", "edge://bookmarks", "edge://bookmark");
        f2909 = d43.m4628("about:home", "about:start", "about:homepage", "about:search", "edge://start", "edge://startpage");
        f2906 = d43.m4628("about:home#settings-search", "about:flags", "chrome://flags", "edge://flags");
        f2905 = d43.m4628("about:newtab", "about:new-tab", "chrome://newtab", "chrome://new-tab-page", "chrome://new-tab-page-third-party", "chrome-native://newtab", "edge://newtab", "edge://new-tab-page", "edge://new-tab-page-third-party");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0030, code lost:
    
        if (r0.contains(r2) == false) goto L14;
     */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m3566(Context context, String str) {
        String str2;
        TreeSet treeSet = f2906;
        if (str == null) {
            str2 = null;
        } else {
            String trim = str.trim();
            int indexOf = trim.indexOf(35);
            if (indexOf != -1) {
                str2 = trim.substring(0, indexOf);
                int length = str2.length();
                if (length > 0) {
                    int i2 = length - 1;
                    if (str2.charAt(i2) == '/') {
                        str2 = str2.substring(0, i2);
                    }
                }
            }
            int length2 = trim.length();
            if (length2 > 0) {
                int i3 = length2 - 1;
                if (trim.charAt(i3) == '/') {
                    trim = trim.substring(0, i3);
                }
            }
            str2 = trim;
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (f2907.contains(str2)) {
            return "about:bookmarks";
        }
        if (treeSet.contains(str2)) {
            return "about:home#settings-search";
        }
        if (!f2909.contains(str2)) {
            if (!f2905.contains(str2)) {
                return null;
            }
            if (!"about:home".equals(d43.m4567(context).m7895())) {
                return "about:blank";
            }
        }
        return "about:home";
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static String m3567(Context context, String str, String str2) {
        String trim = str.trim();
        String m3566 = m3566(context, trim);
        if (m3566 != null) {
            return m3566;
        }
        boolean z = trim.indexOf(32) != -1;
        Matcher matcher = f2908.matcher(trim);
        if (!matcher.matches()) {
            return (z || !Patterns.WEB_URL.matcher(trim).matches()) ? URLUtil.composeSearchUrl(trim, str2, "%s") : URLUtil.guessUrl(trim);
        }
        String group = matcher.group(1);
        String lowerCase = group.toLowerCase(Locale.ROOT);
        if (!lowerCase.equals(group)) {
            StringBuilder m10436 = zw1.m10436(lowerCase);
            m10436.append(matcher.group(2));
            trim = m10436.toString();
        }
        return (z && Patterns.WEB_URL.matcher(trim).matches()) ? trim.replace(" ", "%20") : trim;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m3568(String str) {
        try {
            if ("about:home".equalsIgnoreCase(str)) {
                return true;
            }
            if (str == null || !str.startsWith("file://")) {
                return false;
            }
            int indexOf = str.indexOf(63);
            if (indexOf != -1) {
                str = str.substring(0, indexOf);
            }
            return str.endsWith("homepage.html");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m3569(String str) {
        return str != null && (str.startsWith("file://") || str.startsWith("cid:"));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m3570(String str) {
        try {
            if ("about:bookmarks".equalsIgnoreCase(str)) {
                return true;
            }
            if (str == null || !str.startsWith("file://")) {
                return false;
            }
            int indexOf = str.indexOf(63);
            if (indexOf != -1) {
                str = str.substring(0, indexOf);
            }
            return str.endsWith(BookmarkPage.FILENAME);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m3571(String str) {
        try {
            if (!"about:home".equalsIgnoreCase(str) && !"about:bookmarks".equalsIgnoreCase(str) && !"about:home#settings-search".equalsIgnoreCase(str)) {
                if (str == null || !str.startsWith("file://")) {
                    return false;
                }
                int indexOf = str.indexOf(63);
                if (indexOf != -1) {
                    str = str.substring(0, indexOf);
                }
                if (!str.endsWith(BookmarkPage.FILENAME)) {
                    if (!str.endsWith("homepage.html")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
