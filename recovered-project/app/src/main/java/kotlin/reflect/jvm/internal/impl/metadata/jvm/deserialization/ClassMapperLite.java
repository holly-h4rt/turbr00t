package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.aspsine.multithreaddownload.core.DataUsageInfo;
import i.f30;
import i.lr;
import i.mr;
import i.qe3;
import i.vs1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ClassMapperLite {
    public static final ClassMapperLite INSTANCE = new ClassMapperLite();

    /* renamed from: kotlin, reason: collision with root package name */
    private static final String f18720kotlin;
    private static final Map<String, String> map;

    static {
        String str;
        String m6817 = lr.m6817(mr.m7318('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        f18720kotlin = m6817;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List m7318 = mr.m7318("Boolean", "Z", "Char", "C", "Byte", DataUsageInfo.BOTH, "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", DataUsageInfo.DAY);
        int m8507 = qe3.m8507(0, m7318.size() - 1, 2);
        if (m8507 >= 0) {
            int i2 = 0;
            while (true) {
                StringBuilder sb = new StringBuilder();
                str = f18720kotlin;
                sb.append(str);
                sb.append('/');
                sb.append((String) m7318.get(i2));
                int i3 = i2 + 1;
                linkedHashMap.put(sb.toString(), m7318.get(i3));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append('/');
                linkedHashMap.put(vs1.m9757(sb2, (String) m7318.get(i2), "Array"), "[" + ((String) m7318.get(i3)));
                if (i2 == m8507) {
                    break;
                } else {
                    i2 += 2;
                }
            }
            m6817 = str;
        }
        linkedHashMap.put(m6817 + "/Unit", "V");
        map$lambda$0$add(linkedHashMap, "Any", "java/lang/Object");
        map$lambda$0$add(linkedHashMap, "Nothing", "java/lang/Void");
        map$lambda$0$add(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : mr.m7318("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            map$lambda$0$add(linkedHashMap, str2, f30.m5292("java/lang/", str2));
        }
        for (String str3 : mr.m7318("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            map$lambda$0$add(linkedHashMap, f30.m5292("collections/", str3), f30.m5292("java/util/", str3));
            map$lambda$0$add(linkedHashMap, f30.m5292("collections/Mutable", str3), f30.m5292("java/util/", str3));
        }
        map$lambda$0$add(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        map$lambda$0$add(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        map$lambda$0$add(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        map$lambda$0$add(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i4 = 0; i4 < 23; i4++) {
            String m5276 = f30.m5276(i4, "Function");
            StringBuilder sb3 = new StringBuilder();
            String str4 = f18720kotlin;
            sb3.append(str4);
            sb3.append("/jvm/functions/Function");
            sb3.append(i4);
            map$lambda$0$add(linkedHashMap, m5276, sb3.toString());
            map$lambda$0$add(linkedHashMap, f30.m5276(i4, "reflect/KFunction"), vs1.m9737(str4, "/reflect/KFunction"));
        }
        for (String str5 : mr.m7318("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            map$lambda$0$add(linkedHashMap, vs1.m9737(str5, ".Companion"), f18720kotlin + "/jvm/internal/" + str5 + "CompanionObject");
        }
        map = linkedHashMap;
    }

    private ClassMapperLite() {
    }

    private static final void map$lambda$0$add(Map<String, String> map2, String str, String str2) {
        map2.put(f18720kotlin + '/' + str, "L" + str2 + ';');
    }

    public static final String mapClass(String str) {
        str.getClass();
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        StringBuilder sb = new StringBuilder("L");
        String replace = str.replace('.', '$');
        replace.getClass();
        sb.append(replace);
        sb.append(';');
        return sb.toString();
    }
}
