package com.google.android.gms.common.util;

import com.google.android.gms.internal.common.zzp;
import com.google.android.gms.internal.common.zzw;
import i.jk;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class HttpUtils {
    private static final Pattern zza = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
    private static final Pattern zzb = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
    private static final Pattern zzc = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");

    private HttpUtils() {
    }

    public static Map<String, String> parse(URI uri, String str) {
        Map<String, String> map = Collections.EMPTY_MAP;
        String rawQuery = uri.getRawQuery();
        if (rawQuery == null || rawQuery.length() <= 0) {
            return map;
        }
        HashMap hashMap = new HashMap();
        zzw zza2 = zzw.zza(zzp.zzb('='));
        Iterator it = zzw.zza(zzp.zzb('&')).zzb().zzc(rawQuery).iterator();
        while (it.hasNext()) {
            List zzd = zza2.zzd((String) it.next());
            String str2 = null;
            if (zzd.isEmpty() || zzd.size() > 2) {
                jk.m6316("bad parameter");
                return null;
            }
            String zza3 = zza((String) zzd.get(0), str);
            if (zzd.size() == 2) {
                str2 = zza((String) zzd.get(1), str);
            }
            hashMap.put(zza3, str2);
        }
        return hashMap;
    }

    private static String zza(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLDecoder.decode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
