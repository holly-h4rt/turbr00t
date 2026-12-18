package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import i.ck0;
import i.dk0;
import i.ia;
import i.kh1;
import i.lr;
import i.mq0;
import i.nr;
import i.xf0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLoadingKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ClassDeclaredMemberIndex implements DeclaredMemberIndex {
    private final Map<Name, JavaRecordComponent> components;
    private final Map<Name, JavaField> fields;
    private final JavaClass jClass;
    private final mq0 memberFilter;
    private final mq0 methodFilter;
    private final Map<Name, List<JavaMethod>> methods;

    public ClassDeclaredMemberIndex(JavaClass javaClass, mq0 mq0Var) {
        javaClass.getClass();
        mq0Var.getClass();
        this.jClass = javaClass;
        this.memberFilter = mq0Var;
        mq0 mq0Var2 = new mq0(this) { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.ClassDeclaredMemberIndex$$Lambda$0
            private final ClassDeclaredMemberIndex arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.mq0
            public Object invoke(Object obj) {
                boolean methodFilter$lambda$0;
                methodFilter$lambda$0 = ClassDeclaredMemberIndex.methodFilter$lambda$0(this.arg$0, (JavaMethod) obj);
                return Boolean.valueOf(methodFilter$lambda$0);
            }
        };
        this.methodFilter = mq0Var2;
        dk0 dk0Var = new dk0(lr.m6827(javaClass.getMethods()), true, mq0Var2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ck0 ck0Var = new ck0(dk0Var);
        while (ck0Var.hasNext()) {
            Object next = ck0Var.next();
            Name name = ((JavaMethod) next).getName();
            Object obj = linkedHashMap.get(name);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(name, obj);
            }
            ((List) obj).add(next);
        }
        this.methods = linkedHashMap;
        ia m6827 = lr.m6827(this.jClass.getFields());
        mq0 mq0Var3 = this.memberFilter;
        mq0Var3.getClass();
        dk0 dk0Var2 = new dk0(m6827, true, mq0Var3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ck0 ck0Var2 = new ck0(dk0Var2);
        while (ck0Var2.hasNext()) {
            Object next2 = ck0Var2.next();
            linkedHashMap2.put(((JavaField) next2).getName(), next2);
        }
        this.fields = linkedHashMap2;
        Collection<JavaRecordComponent> recordComponents = this.jClass.getRecordComponents();
        mq0 mq0Var4 = this.memberFilter;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : recordComponents) {
            if (((Boolean) mq0Var4.invoke(obj2)).booleanValue()) {
                arrayList.add(obj2);
            }
        }
        int m6547 = kh1.m6547(nr.m7566(arrayList, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m6547 < 16 ? 16 : m6547);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next3 = it.next();
            linkedHashMap3.put(((JavaRecordComponent) next3).getName(), next3);
        }
        this.components = linkedHashMap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean methodFilter$lambda$0(ClassDeclaredMemberIndex classDeclaredMemberIndex, JavaMethod javaMethod) {
        javaMethod.getClass();
        return ((Boolean) classDeclaredMemberIndex.memberFilter.invoke(javaMethod)).booleanValue() && !JavaLoadingKt.isObjectMethodInInterface(javaMethod);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public JavaField findFieldByName(Name name) {
        name.getClass();
        return this.fields.get(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public Collection<JavaMethod> findMethodsByName(Name name) {
        name.getClass();
        List<JavaMethod> list = this.methods.get(name);
        return list == null ? xf0.f16260 : list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public JavaRecordComponent findRecordComponentByName(Name name) {
        name.getClass();
        return this.components.get(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public Set<Name> getFieldNames() {
        ia m6827 = lr.m6827(this.jClass.getFields());
        mq0 mq0Var = this.memberFilter;
        mq0Var.getClass();
        dk0 dk0Var = new dk0(m6827, true, mq0Var);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ck0 ck0Var = new ck0(dk0Var);
        while (ck0Var.hasNext()) {
            linkedHashSet.add(((JavaField) ck0Var.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public Set<Name> getMethodNames() {
        ia m6827 = lr.m6827(this.jClass.getMethods());
        mq0 mq0Var = this.methodFilter;
        mq0Var.getClass();
        dk0 dk0Var = new dk0(m6827, true, mq0Var);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ck0 ck0Var = new ck0(dk0Var);
        while (ck0Var.hasNext()) {
            linkedHashSet.add(((JavaMethod) ck0Var.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public Set<Name> getRecordComponentNames() {
        return this.components.keySet();
    }
}
