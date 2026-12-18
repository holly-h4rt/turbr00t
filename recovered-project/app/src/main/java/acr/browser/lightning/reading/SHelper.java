package acr.browser.lightning.reading;

import i.d43;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import java.util.regex.Pattern;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.jsoup.nodes.Element;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
class SHelper {
    private static final Pattern SPACE = Pattern.compile(" ");
    private static final String UTF8 = "UTF-8";

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class DefaultTrustManager implements X509TrustManager {
        private DefaultTrustManager() {
        }

        public /* synthetic */ DefaultTrustManager(int i2) {
            this();
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            Date date = new Date();
            for (X509Certificate x509Certificate : x509CertificateArr) {
                x509Certificate.checkValidity(date);
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            Date date = new Date();
            for (X509Certificate x509Certificate : x509CertificateArr) {
                x509Certificate.checkValidity(date);
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    public static String completeDate(String str) {
        String str2;
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(47);
        if (indexOf <= 0) {
            str2 = "/01/01";
        } else {
            if (str.indexOf(47, indexOf + 1) > 0) {
                return str;
            }
            str2 = "/01";
        }
        return str.concat(str2);
    }

    public static int count(String str, String str2) {
        int indexOf = str.indexOf(str2);
        if (indexOf >= 0) {
            return count(str.substring(str2.length() + indexOf), str2) + 1;
        }
        return 0;
    }

    public static int countLetters(String str) {
        int length = str.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (Character.isLetter(str.charAt(i3))) {
                i2++;
            }
        }
        return i2;
    }

    public static void enableAnySSL() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(new KeyManager[0], new TrustManager[]{new DefaultTrustManager(0)}, new SecureRandom());
            SSLContext.setDefault(sSLContext);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String encodingCleanup(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        boolean z = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (!Character.isDigit(charAt) && !Character.isLetter(charAt) && charAt != '-' && charAt != '_') {
                if (z) {
                    break;
                }
            } else {
                sb.append(charAt);
                z = true;
            }
        }
        return sb.toString().trim();
    }

    public static String estimateDate(String str) {
        int i2;
        int indexOf = str.indexOf("://");
        if (indexOf > 0) {
            str = str.substring(indexOf + 3);
        }
        String[] split = str.split("/");
        int i3 = -1;
        int i4 = 0;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (true) {
            if (i4 >= split.length) {
                break;
            }
            String str2 = split[i4];
            if (str2.length() == 4) {
                try {
                    i7 = Integer.parseInt(str2);
                    if (i7 < 1970 || i7 > 3000) {
                        i7 = -1;
                    } else {
                        i6 = i4;
                    }
                } catch (Exception unused) {
                }
            } else if (str2.length() != 2) {
                continue;
            } else if (i5 < 0 && i4 == i6 + 1) {
                i8 = Integer.parseInt(str2);
                if (i8 < 1 || i8 > 12) {
                    i8 = -1;
                } else {
                    i5 = i4;
                }
            } else if (i4 == i5 + 1) {
                try {
                    i2 = Integer.parseInt(str2);
                } catch (Exception unused2) {
                    i2 = -1;
                }
                if (i2 >= 1 && i2 <= 31) {
                    i3 = i2;
                    break;
                }
            } else {
                continue;
            }
            i4++;
        }
        if (i7 < 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder(i7);
        if (i8 >= 1) {
            sb.append('/');
            if (i8 < 10) {
                sb.append('0');
            }
            sb.append(i8);
            if (i3 >= 1) {
                sb.append('/');
                if (i3 < 10) {
                    sb.append('0');
                }
                sb.append(i3);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String extractDomain(String str, boolean z) {
        int i2;
        if (!str.startsWith("http://")) {
            i2 = str.startsWith("https://") ? 8 : 7;
            if (z) {
                if (str.startsWith("www.")) {
                    str = str.substring(4);
                }
                if (str.startsWith("m.")) {
                    str = str.substring(2);
                }
            }
            int indexOf = str.indexOf(47);
            return indexOf <= 0 ? str.substring(0, indexOf) : str;
        }
        str = str.substring(i2);
        if (z) {
        }
        int indexOf2 = str.indexOf(47);
        if (indexOf2 <= 0) {
        }
    }

    public static String extractHost(String str) {
        return extractDomain(str, false);
    }

    public static String getDefaultFavicon(String str) {
        return useDomainOfFirstArg4Second(str, "/favicon.ico");
    }

    public static String getLongestSubstring(String str, String str2) {
        int i2;
        int i3;
        int[] longestSubstring = longestSubstring(str, str2);
        return (longestSubstring == null || (i2 = longestSubstring[0]) >= (i3 = longestSubstring[1])) ? "" : str.substring(i2, i3);
    }

    public static String getUrlFromUglyFacebookRedirect(String str) {
        if (str.startsWith("https://www.facebook.com/l.php?u=")) {
            return urlDecode(str.substring(33));
        }
        return null;
    }

    public static String getUrlFromUglyGoogleRedirect(String str) {
        int i2;
        if (!str.startsWith("https://www.google.com/url?")) {
            if (!str.startsWith("https://www.google.com/amp/s/")) {
                i2 = str.startsWith("https://google.com/amp/s/") ? 25 : 29;
            }
            return d43.m4466(urlDecode(str.substring(i2)));
        }
        for (String str2 : urlDecode(str.substring(27)).split("&")) {
            if (str2.startsWith("q=")) {
                return str2.substring(2);
            }
        }
        return null;
    }

    public static String innerTrim(String str) {
        if (str.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt == ' ' || charAt == '\t' || charAt == '\n') {
                z = true;
            } else {
                if (z) {
                    sb.append(' ');
                }
                sb.append(charAt);
                z = false;
            }
        }
        return sb.toString().trim();
    }

    public static boolean isApp(String str) {
        return str.endsWith(".exe") || str.endsWith(".bin") || str.endsWith(".bat") || str.endsWith(".dmg");
    }

    public static boolean isAudio(String str) {
        return str.endsWith(".mp3") || str.endsWith(".ogg") || str.endsWith(".m3u") || str.endsWith(".wav");
    }

    public static boolean isDoc(String str) {
        return str.endsWith(".pdf") || str.endsWith(".ppt") || str.endsWith(".doc") || str.endsWith(".swf") || str.endsWith(".rtf") || str.endsWith(".xls");
    }

    public static boolean isImage(String str) {
        return str.endsWith(".png") || str.endsWith(".jpeg") || str.endsWith(".gif") || str.endsWith(".jpg") || str.endsWith(".bmp") || str.endsWith(".ico") || str.endsWith(".eps") || str.endsWith(".avif") || str.endsWith(".heic") || str.endsWith(".heif") || str.endsWith(".jxl");
    }

    public static boolean isPackage(String str) {
        return str.endsWith(".gz") || str.endsWith(".tgz") || str.endsWith(".zip") || str.endsWith(".rar") || str.endsWith(".deb") || str.endsWith(".rpm") || str.endsWith(".7z");
    }

    public static boolean isVideo(String str) {
        return str.endsWith(".mpeg") || str.endsWith(".mpg") || str.endsWith(".avi") || str.endsWith(".mov") || str.endsWith(".mpg4") || str.endsWith(".mp4") || str.endsWith(".flv") || str.endsWith(".wmv");
    }

    public static boolean isVideoLink(String str) {
        String extractDomain = extractDomain(str, true);
        return extractDomain.startsWith("youtube.com") || extractDomain.startsWith("video.yahoo.com") || extractDomain.startsWith("vimeo.com") || extractDomain.startsWith("blip.tv");
    }

    private static int[] longestSubstring(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return null;
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, str.length(), str2.length());
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            for (int i6 = 0; i6 < str2.length(); i6++) {
                if (str.charAt(i5) == str2.charAt(i6)) {
                    if (i5 == 0 || i6 == 0) {
                        iArr[i5][i6] = 1;
                    } else {
                        iArr[i5][i6] = iArr[i5 - 1][i6 - 1] + 1;
                    }
                    int i7 = iArr[i5][i6];
                    if (i7 > i4) {
                        i2 = (i5 - i7) + 1;
                        i3 = i5 + 1;
                        i4 = i7;
                    }
                }
            }
        }
        return new int[]{i2, i3};
    }

    public static String printNode(Element element) {
        return printNode(element, 0);
    }

    private static String printNode(Element element, int i2) {
        StringBuilder sb = new StringBuilder(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(' ');
        }
        sb.append(element.tagName());
        sb.append(':');
        sb.append(element.ownText());
        sb.append('\n');
        Iterator<T> it = element.children().iterator();
        while (it.hasNext()) {
            sb.append(printNode((Element) it.next(), i2 + 1));
            sb.append('\n');
        }
        return sb.toString();
    }

    public static String removeHashbang(String str) {
        return str.replaceFirst("#!", "");
    }

    public static String replaceSpaces(String str) {
        if (str.isEmpty()) {
            return str;
        }
        String trim = str.trim();
        return trim.contains(" ") ? SPACE.matcher(trim).replaceAll("%20") : trim;
    }

    private static String urlDecode(String str) {
        try {
            return URLDecoder.decode(str, UTF8);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public static String urlEncode(String str) {
        try {
            return URLEncoder.encode(str, UTF8);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public static String useDomainOfFirstArg4Second(String str, String str2) {
        try {
            return new URL(new URL(str), str2).toString();
        } catch (MalformedURLException unused) {
            return str2;
        }
    }
}
