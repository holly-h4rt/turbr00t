package i;

import com.google.android.material.card.MaterialCardViewHelper;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ea2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final HashMap f4951;

    static {
        HashMap hashMap = new HashMap(13);
        f4951 = hashMap;
        hashMap.put("normal", 400);
        hashMap.put("bold", 700);
        zw1.m10440(1, hashMap, "bolder", -1, "lighter");
        zw1.m10440(100, hashMap, "100", m31.DEFAULT_DRAG_ANIMATION_DURATION, "200");
        hashMap.put("300", Integer.valueOf(MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION));
        hashMap.put("400", 400);
        zw1.m10440(500, hashMap, "500", 600, "600");
        hashMap.put("700", 700);
        hashMap.put("800", 800);
        hashMap.put("900", 900);
    }
}
