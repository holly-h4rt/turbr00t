package i;

import android.text.TextUtils;
import java.net.Proxy;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hz2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f6940;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f6941;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f6942;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Proxy.Type f6943;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f6944;

    public hz2(Proxy.Type type, String str, int i2, String str2, String str3) {
        this.f6943 = type;
        this.f6942 = str.toLowerCase(Locale.ROOT);
        this.f6944 = i2;
        this.f6941 = str2;
        this.f6940 = str3;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static hz2 m5965(JSONObject jSONObject) {
        Proxy.Type type;
        String lowerCase = jSONObject.optString("type", "").toLowerCase(Locale.ROOT);
        if (!"direct".equals(lowerCase)) {
            if ("socks".equals(lowerCase) || "socks4".equals(lowerCase)) {
                type = Proxy.Type.SOCKS;
            } else if ("http".equals(lowerCase) || "https".equals(lowerCase)) {
                type = Proxy.Type.HTTP;
            }
            Proxy.Type type2 = type;
            String trim = jSONObject.optString("host", "").trim();
            int optInt = jSONObject.optInt("port", 0);
            if (!TextUtils.isEmpty(trim) && optInt > 0 && optInt <= 65535) {
                return new hz2(type2, trim, optInt, jSONObject.optString("username", ""), jSONObject.optString("password", ""));
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hz2) {
            hz2 hz2Var = (hz2) obj;
            if (this.f6944 == hz2Var.f6944 && this.f6943 == hz2Var.f6943 && this.f6942.equals(hz2Var.f6942) && this.f6941.equals(hz2Var.f6941) && this.f6940.equals(hz2Var.f6940)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f6943, this.f6942, Integer.valueOf(this.f6944), this.f6941, this.f6940);
    }
}
