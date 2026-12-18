package idm.internet.download.manager.adblocker;

import i.d43;
import i.f30;
import i.y92;
import i.zw1;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final Object f18059;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static volatile boolean f18060;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static Map f18061;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static Map f18062;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static Map f18064;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final Object f18065;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static Map f18066;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static Map f18067;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Map f18069 = Collections.singletonMap("warOrigin", "https://localhost/idm-adblocker-war");

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Pattern f18068 = Pattern.compile("\\{\\{(\\d+)\\}\\}");

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final y92 f18070 = new y92();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final ConcurrentHashMap f18063 = new ConcurrentHashMap(100);

    static {
        Map map = Collections.EMPTY_MAP;
        f18061 = map;
        f18062 = map;
        f18066 = map;
        f18067 = map;
        f18064 = map;
        f18065 = new Object();
        f18059 = new Object();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static ByteArrayInputStream m10898(String str) {
        try {
            byte[] m10899 = m10899(str);
            if (m10899 == null) {
                m10899 = new byte[0];
            }
            return new ByteArrayInputStream(m10899);
        } catch (Throwable unused) {
            return new ByteArrayInputStream(new byte[0]);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static byte[] m10899(String str) {
        byte[] bArr;
        InputStream inputStream;
        try {
            ConcurrentHashMap concurrentHashMap = f18063;
            byte[] bArr2 = (byte[]) concurrentHashMap.get(str);
            if (bArr2 != null) {
                return bArr2;
            }
            synchronized (f18065) {
                bArr = (byte[]) concurrentHashMap.get(str);
                if (bArr == null) {
                    try {
                        inputStream = d43.f4112.getAssets().open("adblocker/".concat(str));
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
                            byte[] bArr3 = new byte[8192];
                            while (true) {
                                int read = inputStream.read(bArr3);
                                if (read == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr3, 0, read);
                            }
                            bArr = byteArrayOutputStream.toByteArray();
                            f18063.put(str, bArr);
                            d43.m4387(inputStream);
                        } catch (Throwable th) {
                            th = th;
                            d43.m4387(inputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                    }
                }
            }
            return bArr;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m10900() {
        InputStream inputStream;
        if (f18060) {
            return;
        }
        synchronized (f18059) {
            if (!f18060) {
                try {
                    inputStream = d43.f4112.getAssets().open("adblocker/js_resources.txt");
                    try {
                        m10903(inputStream);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    inputStream = null;
                }
                try {
                    d43.m4387(inputStream);
                } catch (Throwable unused3) {
                }
                f18060 = true;
            }
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static a m10901(int i2, String str) {
        if (i2 != 0 && str != null) {
            try {
                m10900();
                String m10904 = m10904(str);
                String str2 = (String) (i2 == 1 ? f18062 : f18067).get(m10904);
                Map map = i2 == 1 ? f18061 : f18066;
                if (str2 != null) {
                    m10904 = str2;
                }
                return (a) map.get(m10904);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static boolean m10902(String str, HashMap hashMap, HashSet hashSet, HashSet hashSet2) {
        if (hashSet2.contains(str)) {
            return true;
        }
        if (hashSet.add(str)) {
            a aVar = (a) hashMap.get(str);
            if (aVar != null) {
                for (String str2 : aVar.f18058) {
                    if (hashMap.containsKey(str2) && m10902(str2, hashMap, hashSet, hashSet2)) {
                    }
                }
                hashSet.remove(str);
                hashSet2.add(str);
                return true;
            }
            hashSet.remove(str);
        }
        return false;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m10903(InputStream inputStream) {
        WebResource$CatalogUpstream webResource$CatalogUpstream;
        boolean z;
        Map map;
        Map map2;
        try {
            WebResource$Catalog webResource$Catalog = (WebResource$Catalog) f18070.m10085(new InputStreamReader(inputStream, StandardCharsets.UTF_8), WebResource$Catalog.class);
            if (webResource$Catalog == null || webResource$Catalog.format != 2 || (webResource$CatalogUpstream = webResource$Catalog.upstream) == null || !"2c23c298d5fa7d998d9d397a610ece42ff405abc".equals(webResource$CatalogUpstream.ublockOrigin) || !"487f00d3b71cc9d4da51870cec4387900b0fbe11".equals(webResource$Catalog.upstream.adguardScriptlets) || webResource$Catalog.resources == null) {
                return;
            }
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            HashMap hashMap5 = new HashMap();
            for (WebResource$CatalogResource webResource$CatalogResource : webResource$Catalog.resources) {
                if (webResource$CatalogResource == null || webResource$CatalogResource.name == null || webResource$CatalogResource.kind == null || webResource$CatalogResource.code == null) {
                    return;
                }
                if ("ubo".equals(webResource$CatalogResource.dialect)) {
                    z = true;
                } else if (!"adguard".equals(webResource$CatalogResource.dialect)) {
                    return;
                } else {
                    z = 2;
                }
                a aVar = new a(webResource$CatalogResource);
                if (z) {
                    if (!hashMap5.containsKey(webResource$CatalogResource.name)) {
                        hashMap5.put(webResource$CatalogResource.name, aVar);
                    }
                }
                if (webResource$CatalogResource.scriptlet) {
                    if (z) {
                        map = hashMap;
                        map2 = hashMap2;
                    } else {
                        map = hashMap3;
                        map2 = hashMap4;
                    }
                    String str = aVar.f18056;
                    if (!map.containsKey(str) && !map2.containsKey(str)) {
                        map.put(str, aVar);
                        List<String> list = webResource$CatalogResource.aliases;
                        if (list != null) {
                            for (String str2 : list) {
                                if (str2 != null) {
                                    String m10904 = m10904(str2);
                                    String str3 = aVar.f18056;
                                    if (!m10904.equals(str3) && !map.containsKey(m10904) && ((String) map2.get(m10904)) == null) {
                                        map2.put(m10904, str3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            Iterator it = hashMap5.keySet().iterator();
            while (it.hasNext()) {
                if (!m10902((String) it.next(), hashMap5, hashSet, hashSet2)) {
                    return;
                }
            }
            f18061 = hashMap;
            f18062 = hashMap2;
            f18066 = hashMap3;
            f18067 = hashMap4;
            f18064 = hashMap5;
            f18060 = true;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static String m10904(String str) {
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        return lowerCase.endsWith(".js") ? f30.m5277(3, 0, lowerCase) : lowerCase;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m10905(a aVar, List list, StringBuilder sb) {
        String str = aVar.f18057;
        String str2 = aVar.f18055;
        String str3 = aVar.f18053;
        int i2 = 0;
        if ("template".equals(str)) {
            Matcher matcher = f18068.matcher(str3);
            while (matcher.find()) {
                sb.append((CharSequence) str3, i2, matcher.start());
                int parseInt = Integer.parseInt(matcher.group(1)) - 1;
                sb.append((parseInt < 0 || parseInt >= list.size()) ? "" : (String) list.get(parseInt));
                i2 = matcher.end();
            }
            sb.append((CharSequence) str3, i2, str3.length());
        } else {
            if (!"code".equals(str) || str2.length() == 0) {
                return false;
            }
            sb.append("(function(){const scriptletGlobals=");
            Map map = f18069;
            y92 y92Var = f18070;
            y92Var.m10095(map, sb);
            sb.append(";\n");
            if (!m10907(aVar, new LinkedHashSet(), sb)) {
                return false;
            }
            zw1.m10434(sb, str3, "\ntry{", str2, ".apply(null,");
            y92Var.m10095(list, sb);
            sb.append(");}catch(e){}})();");
        }
        return true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m10906(a aVar, List list, StringBuilder sb) {
        if (!"corelibs".equals(aVar.f18057)) {
            return false;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("name", aVar.f18056);
        hashMap.put("args", list);
        hashMap.put("domainName", "");
        hashMap.put("verbose", Boolean.FALSE);
        hashMap.put("engine", "corelibs");
        hashMap.put("ruleText", "");
        hashMap.put("uniqueId", "");
        sb.append('(');
        sb.append(aVar.f18053);
        sb.append(")(");
        y92 y92Var = f18070;
        y92Var.m10095(hashMap, sb);
        sb.append(',');
        y92Var.m10095(list, sb);
        sb.append(");");
        return true;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m10907(a aVar, LinkedHashSet linkedHashSet, StringBuilder sb) {
        for (String str : aVar.f18058) {
            if (linkedHashSet.add(str)) {
                a aVar2 = (a) f18064.get(str);
                if (aVar2 == null || !m10907(aVar2, linkedHashSet, sb)) {
                    return false;
                }
                sb.append(aVar2.f18053);
                sb.append('\n');
            }
        }
        return true;
    }
}
