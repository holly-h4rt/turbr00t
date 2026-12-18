package i;

import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ni2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final JSONObject f10269;

    public ni2(JSONObject jSONObject) {
        this.f10269 = jSONObject;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m7546() {
        return m7547("codec_type");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m7547(String str) {
        JSONObject jSONObject = this.f10269;
        if (jSONObject.has(str)) {
            return jSONObject.optString(str);
        }
        return null;
    }
}
