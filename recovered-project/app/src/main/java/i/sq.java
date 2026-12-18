package i;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.reflect.KClass;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.FunctionWithAllInvokes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sq implements KClass, rq {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Map f13580;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Class f13581;

    static {
        List m7318 = mr.m7318(lq0.class, mq0.class, oq0.class, pq0.class, qq0.class, FunctionWithAllInvokes.class, rq0.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class);
        ArrayList arrayList = new ArrayList(nr.m7566(m7318, 10));
        int i2 = 0;
        for (Object obj : m7318) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                mr.m7317();
                throw null;
            }
            arrayList.add(new ut1((Class) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        f13580 = kh1.m6543(arrayList);
    }

    public sq(Class cls) {
        cls.getClass();
        this.f13581 = cls;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9188() {
        throw new zx();
    }

    @Override // kotlin.reflect.KClass
    public final boolean equals(Object obj) {
        return (obj instanceof sq) && gi.m5600(this).equals(gi.m5600((KClass) obj));
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public final List getAnnotations() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final Collection getConstructors() {
        m9188();
        throw null;
    }

    @Override // i.rq
    public final Class getJClass() {
        return this.f13581;
    }

    @Override // kotlin.reflect.KClass, kotlin.reflect.KDeclarationContainer
    public final Collection getMembers() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final Collection getNestedClasses() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final Object getObjectInstance() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final String getQualifiedName() {
        String m6867;
        Class cls = this.f13581;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String m68672 = lt2.m6867(cls.getName());
            return m68672 == null ? cls.getCanonicalName() : m68672;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (m6867 = lt2.m6867(componentType.getName())) != null) {
            str = m6867.concat("Array");
        }
        return str == null ? "kotlin.Array" : str;
    }

    @Override // kotlin.reflect.KClass
    public final List getSealedSubclasses() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final String getSimpleName() {
        String m6901;
        String str;
        Class cls = this.f13581;
        cls.getClass();
        String str2 = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String m69012 = lt2.m6901(cls.getName());
                return m69012 == null ? cls.getSimpleName() : m69012;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (m6901 = lt2.m6901(componentType.getName())) != null) {
                str2 = m6901.concat("Array");
            }
            return str2 == null ? "Array" : str2;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            str = enclosingMethod.getName() + '$';
        } else {
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                return cj2.m4003(simpleName);
            }
            str = enclosingConstructor.getName() + '$';
        }
        return cj2.m4002(simpleName, str);
    }

    @Override // kotlin.reflect.KClass
    public final List getSupertypes() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final List getTypeParameters() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final KVisibility getVisibility() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final int hashCode() {
        return gi.m5600(this).hashCode();
    }

    @Override // kotlin.reflect.KClass
    public final boolean isAbstract() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final boolean isCompanion() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final boolean isData() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final boolean isFinal() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final boolean isFun() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final boolean isInner() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final boolean isInstance(Object obj) {
        Class cls = this.f13581;
        cls.getClass();
        Map map = f13580;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return uv2.m9573(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = gi.m5600(a42.f2510.getOrCreateKotlinClass(cls));
        }
        return cls.isInstance(obj);
    }

    @Override // kotlin.reflect.KClass
    public final boolean isOpen() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final boolean isSealed() {
        m9188();
        throw null;
    }

    @Override // kotlin.reflect.KClass
    public final boolean isValue() {
        m9188();
        throw null;
    }

    public final String toString() {
        return this.f13581.toString() + " (Kotlin reflection is not available)";
    }
}
