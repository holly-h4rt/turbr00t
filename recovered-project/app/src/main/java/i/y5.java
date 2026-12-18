package i;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class y5 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Map f16561;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final CopyOnWriteArraySet f16562 = new CopyOnWriteArraySet();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = rr1.class.getPackage();
        String name = r2 != null ? r2.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(rr1.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(yv0.class.getName(), "okhttp.Http2");
        linkedHashMap.put(em2.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f16561 = kh1.m6544(linkedHashMap);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m10045(String str, String str2) {
        Logger logger = Logger.getLogger(str);
        if (f16562.add(logger)) {
            logger.getClass();
            if (Log.isLoggable(str2, 3)) {
                Level level = Level.FINE;
            } else if (Log.isLoggable(str2, 4)) {
                Level level2 = Level.INFO;
            } else {
                Level level3 = Level.WARNING;
            }
            z5 z5Var = z5.f17149;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m10046(String str, String str2, int i2, Throwable th) {
        int min;
        String str3 = (String) f16561.get(str);
        if (str3 == null) {
            str3 = cj2.m3996(23, str);
        }
        if (Log.isLoggable(str3, i2)) {
            if (th != null) {
                str2 = str2 + '\n' + Log.getStackTraceString(th);
            }
            int length = str2.length();
            int i3 = 0;
            while (i3 < length) {
                int m3990 = cj2.m3990(str2, '\n', i3, 4);
                if (m3990 == -1) {
                    m3990 = length;
                }
                while (true) {
                    min = Math.min(m3990, i3 + 4000);
                    Log.println(i2, str3, str2.substring(i3, min));
                    if (min >= m3990) {
                        break;
                    } else {
                        i3 = min;
                    }
                }
                i3 = min + 1;
            }
        }
    }
}
