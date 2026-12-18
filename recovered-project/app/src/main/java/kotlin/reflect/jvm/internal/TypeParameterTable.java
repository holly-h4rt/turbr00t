package kotlin.reflect.jvm.internal;

import i.g10;
import i.ha;
import i.kh1;
import i.lr;
import i.nr;
import i.qe3;
import i.v11;
import i.xf0;
import i.yc0;
import i.yf0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.impl.km.Attributes;
import kotlin.reflect.jvm.internal.impl.km.KmType;
import kotlin.reflect.jvm.internal.impl.km.KmTypeParameter;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B5\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0086\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lkotlin/reflect/jvm/internal/TypeParameterTable;", "", "ownTypeParameters", "", "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "map", "", "", "Lkotlin/reflect/KTypeParameter;", "parent", "<init>", "(Ljava/util/List;Ljava/util/Map;Lkotlin/reflect/jvm/internal/TypeParameterTable;)V", "getOwnTypeParameters", "()Ljava/util/List;", "get", "id", "Companion", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TypeParameterTable {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final TypeParameterTable EMPTY = new TypeParameterTable(xf0.f16260, yf0.f16742, null);
    private final Map<Integer, KTypeParameter> map;
    private final List<KTypeParameterImpl> ownTypeParameters;
    private final TypeParameterTable parent;

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lkotlin/reflect/jvm/internal/TypeParameterTable$Companion;", "", "<init>", "()V", "EMPTY", "Lkotlin/reflect/jvm/internal/TypeParameterTable;", "create", "kmTypeParameters", "", "Lkotlin/reflect/jvm/internal/impl/km/KmTypeParameter;", "parent", "container", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "classLoader", "Ljava/lang/ClassLoader;", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v8, types: [kotlin.reflect.jvm.internal.KTypeParameterImpl] */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
        public final TypeParameterTable create(List<KmTypeParameter> kmTypeParameters, TypeParameterTable parent, KTypeParameterOwnerImpl container, ClassLoader classLoader) {
            KVariance kVariance;
            kmTypeParameters.getClass();
            container.getClass();
            classLoader.getClass();
            ArrayList arrayList = new ArrayList(nr.m7566(kmTypeParameters, 10));
            for (KmTypeParameter kmTypeParameter : kmTypeParameters) {
                String name = kmTypeParameter.getName();
                kVariance = ConvertFromMetadataKt.toKVariance(kmTypeParameter.getVariance());
                arrayList.add(new KTypeParameterImpl(container, name, kVariance, Attributes.isReified(kmTypeParameter)));
            }
            ha m6851 = lr.m6851(kmTypeParameters);
            int m6547 = kh1.m6547(nr.m7566(m6851, 10));
            if (m6547 < 16) {
                m6547 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(m6547);
            Iterator it = m6851.iterator();
            while (true) {
                yc0 yc0Var = (yc0) it;
                if (!yc0Var.f16693.hasNext()) {
                    break;
                }
                v11 v11Var = (v11) yc0Var.next();
                linkedHashMap.put(Integer.valueOf(((KmTypeParameter) v11Var.f14948).getId()), arrayList.get(v11Var.f14949));
            }
            TypeParameterTable typeParameterTable = new TypeParameterTable(arrayList, linkedHashMap, parent, null);
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                int i3 = i2 + 1;
                ?? r1 = (KTypeParameterImpl) it2.next();
                List<KmType> upperBounds = kmTypeParameters.get(i2).getUpperBounds();
                ?? arrayList2 = new ArrayList(nr.m7566(upperBounds, 10));
                Iterator it3 = upperBounds.iterator();
                while (it3.hasNext()) {
                    ClassLoader classLoader2 = classLoader;
                    arrayList2.add(ConvertFromMetadataKt.toKType$default((KmType) it3.next(), classLoader2, typeParameterTable, null, 4, null));
                    classLoader = classLoader2;
                }
                ClassLoader classLoader3 = classLoader;
                if (arrayList2.isEmpty()) {
                    arrayList2 = qe3.m8502(StandardKTypes.INSTANCE.getNULLABLE_ANY());
                }
                r1.setUpperBounds(arrayList2);
                i2 = i3;
                classLoader = classLoader3;
            }
            return typeParameterTable;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TypeParameterTable(List<KTypeParameterImpl> list, Map<Integer, ? extends KTypeParameter> map, TypeParameterTable typeParameterTable) {
        this.ownTypeParameters = list;
        this.map = map;
        this.parent = typeParameterTable;
    }

    public /* synthetic */ TypeParameterTable(List list, Map map, TypeParameterTable typeParameterTable, g10 g10Var) {
        this(list, map, typeParameterTable);
    }

    public final KTypeParameter get(int id) {
        KTypeParameter kTypeParameter = this.map.get(Integer.valueOf(id));
        if (kTypeParameter != null) {
            return kTypeParameter;
        }
        TypeParameterTable typeParameterTable = this.parent;
        if (typeParameterTable != null) {
            return typeParameterTable.get(id);
        }
        return null;
    }

    public final List<KTypeParameterImpl> getOwnTypeParameters() {
        return this.ownTypeParameters;
    }
}
