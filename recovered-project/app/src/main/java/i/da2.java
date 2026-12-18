package i;

import com.google.firebase.messaging.Constants;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class da2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final HashMap f4308;

    static {
        HashMap hashMap = new HashMap(9);
        f4308 = hashMap;
        hashMap.put("xx-small", new c82(0.694f, 7));
        hashMap.put("x-small", new c82(0.833f, 7));
        hashMap.put("small", new c82(10.0f, 7));
        hashMap.put(Constants.ScionAnalytics.PARAM_MEDIUM, new c82(12.0f, 7));
        hashMap.put("large", new c82(14.4f, 7));
        hashMap.put("x-large", new c82(17.3f, 7));
        hashMap.put("xx-large", new c82(20.7f, 7));
        hashMap.put("smaller", new c82(83.33f, 9));
        hashMap.put("larger", new c82(120.0f, 9));
    }
}
