package com.google.android.gms.common.util;

import i.vs1;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MapUtils {
    public static void writeStringMapToJson(StringBuilder sb, HashMap<String, String> hashMap) {
        sb.append("{");
        boolean z = true;
        for (String str : hashMap.keySet()) {
            if (!z) {
                sb.append(",");
            }
            String str2 = hashMap.get(str);
            vs1.m9756(sb, "\"", str, "\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                vs1.m9756(sb, "\"", str2, "\"");
            }
            z = false;
        }
        sb.append("}");
    }
}
