package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import i.f30;
import i.g10;
import i.ha;
import i.jw0;
import i.kh1;
import i.lr;
import i.mr;
import i.nr;
import i.v11;
import i.yc0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class JvmNameResolverBase implements NameResolver {
    public static final Companion Companion = new Companion(null);
    private static final List<String> PREDEFINED_STRINGS;
    private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;

    /* renamed from: kotlin, reason: collision with root package name */
    private static final String f18721kotlin;
    private final Set<Integer> localNameIndices;
    private final List<JvmProtoBuf.StringTableTypes.Record> records;
    private final String[] strings;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        String m6817 = lr.m6817(mr.m7318('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        f18721kotlin = m6817;
        List<String> m7318 = mr.m7318(m6817.concat("/Any"), m6817.concat("/Nothing"), m6817.concat("/Unit"), m6817.concat("/Throwable"), m6817.concat("/Number"), m6817.concat("/Byte"), m6817.concat("/Double"), m6817.concat("/Float"), m6817.concat("/Int"), m6817.concat("/Long"), m6817.concat("/Short"), m6817.concat("/Boolean"), m6817.concat("/Char"), m6817.concat("/CharSequence"), m6817.concat("/String"), m6817.concat("/Comparable"), m6817.concat("/Enum"), m6817.concat("/Array"), m6817.concat("/ByteArray"), m6817.concat("/DoubleArray"), m6817.concat("/FloatArray"), m6817.concat("/IntArray"), m6817.concat("/LongArray"), m6817.concat("/ShortArray"), m6817.concat("/BooleanArray"), m6817.concat("/CharArray"), m6817.concat("/Cloneable"), m6817.concat("/Annotation"), m6817.concat("/collections/Iterable"), m6817.concat("/collections/MutableIterable"), m6817.concat("/collections/Collection"), m6817.concat("/collections/MutableCollection"), m6817.concat("/collections/List"), m6817.concat("/collections/MutableList"), m6817.concat("/collections/Set"), m6817.concat("/collections/MutableSet"), m6817.concat("/collections/Map"), m6817.concat("/collections/MutableMap"), m6817.concat("/collections/Map.Entry"), m6817.concat("/collections/MutableMap.MutableEntry"), m6817.concat("/collections/Iterator"), m6817.concat("/collections/MutableIterator"), m6817.concat("/collections/ListIterator"), m6817.concat("/collections/MutableListIterator"));
        PREDEFINED_STRINGS = m7318;
        ha m6851 = lr.m6851(m7318);
        int m6547 = kh1.m6547(nr.m7566(m6851, 10));
        if (m6547 < 16) {
            m6547 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m6547);
        Iterator it = m6851.iterator();
        while (true) {
            yc0 yc0Var = (yc0) it;
            if (!yc0Var.f16693.hasNext()) {
                PREDEFINED_STRINGS_MAP = linkedHashMap;
                return;
            } else {
                v11 v11Var = (v11) yc0Var.next();
                linkedHashMap.put((String) v11Var.f14948, Integer.valueOf(v11Var.f14949));
            }
        }
    }

    public JvmNameResolverBase(String[] strArr, Set<Integer> set, List<JvmProtoBuf.StringTableTypes.Record> list) {
        strArr.getClass();
        set.getClass();
        list.getClass();
        this.strings = strArr;
        this.localNameIndices = set;
        this.records = list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getQualifiedClassName(int i2) {
        return getString(i2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getString(int i2) {
        String str;
        JvmProtoBuf.StringTableTypes.Record record = this.records.get(i2);
        if (record.hasString()) {
            str = record.getString();
        } else {
            if (record.hasPredefinedIndex()) {
                List<String> list = PREDEFINED_STRINGS;
                int size = list.size();
                int predefinedIndex = record.getPredefinedIndex();
                if (predefinedIndex >= 0 && predefinedIndex < size) {
                    str = list.get(record.getPredefinedIndex());
                }
            }
            str = this.strings[i2];
        }
        if (record.getSubstringIndexCount() >= 2) {
            List<Integer> substringIndexList = record.getSubstringIndexList();
            substringIndexList.getClass();
            Integer num = substringIndexList.get(0);
            Integer num2 = substringIndexList.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= str.length()) {
                str = str.substring(num.intValue(), num2.intValue());
            }
        }
        if (record.getReplaceCharCount() >= 2) {
            List<Integer> replaceCharList = record.getReplaceCharList();
            replaceCharList.getClass();
            Integer num3 = replaceCharList.get(0);
            Integer num4 = replaceCharList.get(1);
            str.getClass();
            str = str.replace((char) num3.intValue(), (char) num4.intValue());
            str.getClass();
        }
        JvmProtoBuf.StringTableTypes.Record.Operation operation = record.getOperation();
        if (operation == null) {
            operation = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[operation.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                str.getClass();
            } else {
                if (i3 != 3) {
                    jw0.m6365();
                    return null;
                }
                if (str.length() >= 2) {
                    str = f30.m5277(1, 1, str);
                }
            }
            str = str.replace('$', '.');
            str.getClass();
        }
        str.getClass();
        return str;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public boolean isLocalClassName(int i2) {
        return this.localNameIndices.contains(Integer.valueOf(i2));
    }
}
