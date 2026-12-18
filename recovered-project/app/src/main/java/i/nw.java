package i;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nw {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f10394;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Map f10395;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final List f10396;

    public nw(Map map, boolean z, List list) {
        this.f10395 = map;
        this.f10394 = z;
        this.f10396 = list;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m7577(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#r8-abstract-class";
    }

    public final String toString() {
        return this.f10395.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f8, code lost:
    
        if (i.lt2.m6883(r0[0]) == java.lang.String.class) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0088  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ar1 m7578(yv2 yv2Var, boolean z) {
        String str;
        ne0 ne0Var;
        ar1 bi1Var;
        final Type type = yv2Var.getType();
        Class rawType = yv2Var.getRawType();
        Map map = this.f10395;
        ar1 ar1Var = null;
        if (map.get(type) != null || map.get(rawType) != null) {
            mw.m7332();
            return null;
        }
        final int i2 = 0;
        final int i3 = 1;
        ar1 ar1Var2 = EnumSet.class.isAssignableFrom(rawType) ? new ar1() { // from class: i.lw

            /* compiled from: RBMods */
            /* renamed from: i.lw$0, reason: invalid class name */
            /* loaded from: classes3.dex */
            public final /* synthetic */ class AnonymousClass0 {
                public static /* synthetic */ void m(String str, Object obj) {
                    throw new RuntimeException(str + obj);
                }
            }

            @Override // i.ar1
            /* renamed from: ۦۖۢ */
            public final Object mo3545() {
                String str2;
                int i4 = i2;
                Type type2 = type;
                if (i4 != 0) {
                    if (type2 instanceof ParameterizedType) {
                        Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                        if (type3 instanceof Class) {
                            return new EnumMap((Class) type3);
                        }
                    }
                    str2 = "Invalid EnumMap type: ";
                } else {
                    if (type2 instanceof ParameterizedType) {
                        Type type4 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                        if (type4 instanceof Class) {
                            return EnumSet.noneOf((Class) type4);
                        }
                    }
                    str2 = "Invalid EnumSet type: ";
                }
                AnonymousClass0.m(str2, type2);
                return null;
            }
        } : rawType == EnumMap.class ? new ar1() { // from class: i.lw

            /* compiled from: RBMods */
            /* renamed from: i.lw$0, reason: invalid class name */
            /* loaded from: classes3.dex */
            public final /* synthetic */ class AnonymousClass0 {
                public static /* synthetic */ void m(String str, Object obj) {
                    throw new RuntimeException(str + obj);
                }
            }

            @Override // i.ar1
            /* renamed from: ۦۖۢ */
            public final Object mo3545() {
                String str2;
                int i4 = i3;
                Type type2 = type;
                if (i4 != 0) {
                    if (type2 instanceof ParameterizedType) {
                        Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                        if (type3 instanceof Class) {
                            return new EnumMap((Class) type3);
                        }
                    }
                    str2 = "Invalid EnumMap type: ";
                } else {
                    if (type2 instanceof ParameterizedType) {
                        Type type4 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                        if (type4 instanceof Class) {
                            return EnumSet.noneOf((Class) type4);
                        }
                    }
                    str2 = "Invalid EnumSet type: ";
                }
                AnonymousClass0.m(str2, type2);
                return null;
            }
        } : null;
        if (ar1Var2 == null) {
            gi.m5598(this.f10396);
            if (!Modifier.isAbstract(rawType.getModifiers())) {
                try {
                    Constructor declaredConstructor = rawType.getDeclaredConstructor(null);
                    ji jiVar = e42.f4843;
                    try {
                        declaredConstructor.setAccessible(true);
                        str = null;
                    } catch (Exception e) {
                        str = "Failed making constructor '" + e42.m5074(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage() + e42.m5071(e);
                    }
                    ar1Var2 = str != null ? new ne0(str, 1) : new bi1(declaredConstructor, 22);
                } catch (NoSuchMethodException unused) {
                }
                if (ar1Var2 == null) {
                    int i4 = 23;
                    if (Collection.class.isAssignableFrom(rawType)) {
                        if (rawType.isAssignableFrom(ArrayList.class)) {
                            ar1Var = new jk(23);
                        } else if (rawType.isAssignableFrom(LinkedHashSet.class)) {
                            ar1Var = new jk(26);
                        } else if (rawType.isAssignableFrom(TreeSet.class)) {
                            ar1Var = new jk(27);
                        } else if (rawType.isAssignableFrom(ArrayDeque.class)) {
                            ar1Var = new jk(28);
                        }
                    } else if (Map.class.isAssignableFrom(rawType)) {
                        if (rawType.isAssignableFrom(aa1.class)) {
                            if (type instanceof ParameterizedType) {
                                Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                if (actualTypeArguments.length != 0) {
                                }
                            }
                            ar1Var = new jk(29);
                        }
                        if (rawType.isAssignableFrom(LinkedHashMap.class)) {
                            ar1Var = new mw(0);
                        } else if (rawType.isAssignableFrom(TreeMap.class)) {
                            ar1Var = new mw(1);
                        } else if (rawType.isAssignableFrom(ConcurrentHashMap.class)) {
                            ar1Var = new jk(24);
                        } else if (rawType.isAssignableFrom(ConcurrentSkipListMap.class)) {
                            ar1Var = new jk(25);
                        }
                    }
                    if (ar1Var != null) {
                        return ar1Var;
                    }
                    String m7577 = m7577(rawType);
                    if (m7577 == null) {
                        if (!z) {
                            ne0Var = new ne0("Unable to create instance of " + rawType + "; Register an InstanceCreator or a TypeAdapter for this type.", 1);
                        } else if (this.f10394) {
                            bi1Var = new bi1(rawType, i4);
                        } else {
                            String str2 = "Unable to create instance of " + rawType + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
                            if (rawType.getDeclaredConstructors().length == 0) {
                                str2 = str2.concat(" Or adjust your R8 configuration to keep the no-args constructor of the class.");
                            }
                            ne0Var = new ne0(str2, 1);
                        }
                        return ne0Var;
                    }
                    bi1Var = new ne0(m7577, 1);
                    return bi1Var;
                }
            }
            ar1Var2 = null;
            if (ar1Var2 == null) {
            }
        }
        return ar1Var2;
    }
}
