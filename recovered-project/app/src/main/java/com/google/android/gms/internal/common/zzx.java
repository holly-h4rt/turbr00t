package com.google.android.gms.internal.common;

import i.zw1;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zzx {
    public static String zza(String str, Object... objArr) {
        int length = objArr.length;
        StringBuilder sb = new StringBuilder(str.length() + (length << 4));
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int indexOf = str.indexOf("%s", i3);
            if (indexOf == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, indexOf);
            sb.append(zzb(objArr[i2]));
            i3 = indexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i2 < length) {
            String str2 = " [";
            while (i2 < length) {
                sb.append(str2);
                sb.append(zzb(objArr[i2]));
                i2++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    private static String zzb(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String m10438 = zw1.m10438(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger logger = Logger.getLogger("i.lt2");
            Level level = Level.WARNING;
            "Exception during lenientFormat for ".concat(m10438);
            logger.getClass();
            String name2 = e.getClass().getName();
            StringBuilder sb = new StringBuilder(m10438.length() + 8 + name2.length() + 1);
            zw1.m10434(sb, "<", m10438, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }
}
