package i;

import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import org.jsoup.helper.DataUtil;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tx2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public StringBuilder f14288;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public URL f14289;

    public tx2(URL url) {
        this.f14289 = url;
        if (url.getQuery() != null) {
            StringBuilder borrowBuilder = StringUtil.borrowBuilder();
            borrowBuilder.append(this.f14289.getQuery());
            this.f14288 = borrowBuilder;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9406(StringBuilder sb, String str, boolean z) {
        int i2 = 0;
        while (i2 < str.length()) {
            int codePointAt = str.codePointAt(i2);
            if (codePointAt == 32) {
                sb.append(z ? '+' : "%20");
            } else if (codePointAt == 37) {
                if (i2 < str.length() - 2) {
                    int i3 = i2 + 1;
                    if (m9407(str.charAt(i3))) {
                        int i4 = i2 + 2;
                        if (m9407(str.charAt(i4))) {
                            sb.append('%');
                            sb.append(str.charAt(i3));
                            sb.append(str.charAt(i4));
                            i2 = i4;
                        }
                    }
                }
                sb.append("%25");
            } else if (codePointAt < 32 || codePointAt >= 127 || "<>\"{}|\\^[]`#".indexOf(codePointAt) != -1) {
                sb.append(URLEncoder.encode(new String(Character.toChars(codePointAt)), DataUtil.UTF_8.name()));
                if (Character.charCount(codePointAt) == 2) {
                    i2++;
                }
            } else {
                sb.append((char) codePointAt);
            }
            i2++;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m9407(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'F') || (c >= 'a' && c <= 'f');
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final URL m9408() {
        String str;
        try {
            String protocol = this.f14289.getProtocol();
            String userInfo = this.f14289.getUserInfo();
            try {
                str = URLDecoder.decode(this.f14289.getHost(), DataUtil.UTF_8.name());
            } catch (UnsupportedEncodingException e) {
                jw0.m6359(e);
                str = null;
            }
            URI uri = new URI(protocol, userInfo, IDN.toASCII(str), this.f14289.getPort(), null, null, null);
            StringBuilder borrowBuilder = StringUtil.borrowBuilder();
            borrowBuilder.append(uri.toASCIIString());
            m9406(borrowBuilder, this.f14289.getPath(), false);
            if (this.f14288 != null) {
                borrowBuilder.append('?');
                String releaseBuilder = StringUtil.releaseBuilder(this.f14288);
                this.f14288 = null;
                m9406(borrowBuilder, releaseBuilder, true);
            }
            if (this.f14289.getRef() != null) {
                borrowBuilder.append('#');
                m9406(borrowBuilder, this.f14289.getRef(), false);
            }
            URL url = new URL(StringUtil.releaseBuilder(borrowBuilder));
            this.f14289 = url;
            return url;
        } catch (UnsupportedEncodingException | MalformedURLException | URISyntaxException unused) {
            return this.f14289;
        }
    }
}
