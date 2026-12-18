package i;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ur0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f14823;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String f14824;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f14825;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f14826;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f14827;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final va3 f14828;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final Pattern f14821 = Pattern.compile("[A-Za-z0-9_-]+");

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final Pattern f14822 = Pattern.compile("/a/[A-Za-z0-9.-]+/.*");

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final Pattern f14819 = Pattern.compile("/file/(?:u/[0-9]+/)?d/([A-Za-z0-9_-]+)(?:/(?:view|edit|preview))?/?");

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final Pattern f14820 = Pattern.compile("/(?:drive/(?:u/[0-9]+/)?)?folders/([A-Za-z0-9_-]+)/?");

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final Pattern f14818 = Pattern.compile("/(document|spreadsheets|presentation|drawings)/(?:u/[0-9]+/)?d/([A-Za-z0-9_-]+)(?:/(edit|view|preview|copy|present|export)(?:/([A-Za-z0-9]+))?)?/?");

    public ur0(String str, String str2, va3 va3Var, boolean z, boolean z2, String str3) {
        this.f14827 = str;
        this.f14826 = str2;
        this.f14828 = va3Var;
        this.f14825 = z;
        this.f14823 = z2;
        this.f14824 = str3;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static ur0 m9531(String str) {
        String substring;
        String str2;
        boolean z;
        boolean z2;
        String fragment;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.contains("://")) {
            str = "https://".concat(str);
        }
        Uri parse = Uri.parse(str);
        if ((!"https".equalsIgnoreCase(parse.getScheme()) && !"http".equalsIgnoreCase(parse.getScheme())) || parse.getUserInfo() != null) {
            return null;
        }
        if (parse.getPort() != -1 && parse.getPort() != 80 && parse.getPort() != 443) {
            return null;
        }
        String host = parse.getHost();
        String path = parse.getPath();
        if (host == null || path == null) {
            return null;
        }
        String lowerCase = host.toLowerCase(Locale.ROOT);
        boolean z3 = false;
        boolean z4 = true;
        boolean z5 = lowerCase.equals("drive.google.com") || lowerCase.equals("docs.google.com");
        if (z5 && f14822.matcher(path).matches()) {
            path = path.substring(path.indexOf(47, 3));
        }
        va3 va3Var = va3.GOOGLE_DRIVE_FILE;
        if (z5) {
            Matcher matcher = f14819.matcher(path);
            Matcher matcher2 = f14820.matcher(path);
            Matcher matcher3 = f14818.matcher(path);
            if (matcher2.matches()) {
                substring = matcher2.group(1);
            } else if (matcher.matches()) {
                substring = matcher.group(1);
                str2 = null;
                z4 = false;
                z2 = z4;
                z = z3;
            } else {
                if (lowerCase.equals("docs.google.com") && matcher3.matches()) {
                    substring = matcher3.group(2);
                    if (!"export".equals(matcher3.group(3))) {
                        str2 = parse.buildUpon().fragment(null).build().toString();
                    }
                    str2 = parse.buildUpon().fragment(null).build().toString();
                    z4 = false;
                } else if (path.equals("/open") || path.equals("/uc") || path.equals("/download") || path.equals("/folderview") || path.equals("/embeddedfolderview")) {
                    substring = m9532(parse, "id");
                    boolean equals = path.equals("/open");
                    if (path.endsWith("folderview")) {
                        va3Var = va3.GOOGLE_DRIVE_FOLDER;
                    }
                    str2 = null;
                    z4 = false;
                    z3 = equals;
                } else if (lowerCase.equals("docs.google.com") && (path.equals("/feeds/download/documents/export/Export") || path.equals("/feeds/download/presentations/Export") || path.equals("/spreadsheets/export"))) {
                    substring = m9532(parse, "id");
                    str2 = parse.buildUpon().fragment(null).build().toString();
                    z4 = false;
                } else if ((path.equals("/drive") || path.equals("/drive/")) && (fragment = parse.getFragment()) != null && fragment.startsWith("folders/")) {
                    substring = fragment.substring(8);
                } else {
                    substring = null;
                    str2 = null;
                    z4 = false;
                }
                z2 = z4;
                z = z3;
            }
            va3Var = va3.GOOGLE_DRIVE_FOLDER;
            str2 = null;
            z4 = false;
            z2 = z4;
            z = z3;
        } else {
            if (lowerCase.equals("drive.usercontent.google.com") && (path.equals("/download") || path.equals("/uc"))) {
                substring = m9532(parse, "id");
            } else if ((lowerCase.equals("docs.googleusercontent.com") || lowerCase.endsWith("-docs.googleusercontent.com")) && path.startsWith("/docs/securesc/")) {
                if (path.endsWith("/")) {
                    path = f30.m5277(1, 0, path);
                }
                substring = path.substring(path.lastIndexOf(47) + 1);
            } else {
                substring = null;
            }
            str2 = null;
            z = false;
            z2 = false;
        }
        String str3 = substring;
        va3 va3Var2 = va3Var;
        String m9532 = m9532(parse, "resourcekey");
        if (str3 == null) {
            return null;
        }
        Pattern pattern = f14821;
        if (!pattern.matcher(str3).matches()) {
            return null;
        }
        if (m9532 != null && !pattern.matcher(m9532).matches()) {
            return null;
        }
        if (str2 != null && m9532 != null && Uri.parse(str2).getQueryParameter("resourcekey") == null) {
            str2 = Uri.parse(str2).buildUpon().appendQueryParameter("resourcekey", m9532).build().toString();
        }
        return new ur0(str3, m9532, va3Var2, z, z2, str2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m9532(Uri uri, String str) {
        String str2 = null;
        for (String str3 : uri.getQueryParameterNames()) {
            if (str.equalsIgnoreCase(str3)) {
                for (String str4 : uri.getQueryParameters(str3)) {
                    if (str2 != null && !str2.equals(str4)) {
                        return "";
                    }
                    str2 = str4;
                }
            }
        }
        return str2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String m9533() {
        String str = this.f14826;
        if (str == null) {
            return null;
        }
        return zw1.m10438(new StringBuilder(), this.f14827, "/", str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m9534() {
        String str = this.f14824;
        if (str != null) {
            return str;
        }
        Uri.Builder appendQueryParameter = Uri.parse("https://drive.google.com/uc").buildUpon().appendQueryParameter("export", "download").appendQueryParameter("id", this.f14827);
        String str2 = this.f14826;
        if (str2 != null) {
            appendQueryParameter.appendQueryParameter("resourcekey", str2);
        }
        return appendQueryParameter.build().toString();
    }
}
