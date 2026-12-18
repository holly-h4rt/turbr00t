package kotlin.reflect.jvm.internal;

import i.jw0;
import i.l50;
import i.lq0;
import i.nr;
import i.vv2;
import i.y21;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.types.DescriptorKType;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BE\b\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B\u001b\b\u0016\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0013B)\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\u001dR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b\u000f\u0010&R\u0016\u0010'\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u0010\u0012\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "Lkotlin/reflect/KTypeParameter;", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;", "Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;", "descriptor", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "_container", "Lkotlin/Function0;", "computeContainer", "", "name", "Lkotlin/reflect/KVariance;", "variance", "", "isReified", "<init>", "(Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;Li/lq0;Ljava/lang/String;Lkotlin/reflect/KVariance;Z)V", "container", "(Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;)V", "(Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;Ljava/lang/String;Lkotlin/reflect/KVariance;Z)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "Li/lq0;", "Ljava/lang/String;", "getName", "Lkotlin/reflect/KVariance;", "getVariance", "()Lkotlin/reflect/KVariance;", "Z", "()Z", "_descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;", "", "Lkotlin/reflect/KType;", "upperBounds", "Ljava/util/List;", "getUpperBounds", "()Ljava/util/List;", "setUpperBounds", "(Ljava/util/List;)V", "getContainer", "()Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class KTypeParameterImpl implements KTypeParameter, TypeConstructorMarker, TypeParameterMarker {
    private final KTypeParameterOwnerImpl _container;
    private final TypeParameterDescriptor _descriptor;
    private final lq0 computeContainer;
    private final boolean isReified;
    private final String name;
    public volatile List<? extends KType> upperBounds;
    private final KVariance variance;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KTypeParameterImpl(KTypeParameterOwnerImpl kTypeParameterOwnerImpl, String str, KVariance kVariance, boolean z) {
        this(null, kTypeParameterOwnerImpl, null, str, kVariance, z);
        kTypeParameterOwnerImpl.getClass();
        str.getClass();
        kVariance.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public KTypeParameterImpl(KTypeParameterOwnerImpl kTypeParameterOwnerImpl, final TypeParameterDescriptor typeParameterDescriptor) {
        this(typeParameterDescriptor, kTypeParameterOwnerImpl, r3, r4, KTypeParameterImplKt.access$toKVariance(r0), typeParameterDescriptor.isReified());
        typeParameterDescriptor.getClass();
        ReflectProperties.LazySoftVal lazySoft = ReflectProperties.lazySoft(new lq0(typeParameterDescriptor) { // from class: kotlin.reflect.jvm.internal.KTypeParameterImpl$$Lambda$0
            private final TypeParameterDescriptor arg$0;

            {
                this.arg$0 = typeParameterDescriptor;
            }

            @Override // i.lq0
            public Object invoke() {
                KTypeParameterOwnerImpl access$toContainer;
                access$toContainer = KTypeParameterImplKt.access$toContainer(this.arg$0);
                return access$toContainer;
            }
        });
        String asString = typeParameterDescriptor.getName().asString();
        asString.getClass();
        Variance variance = typeParameterDescriptor.getVariance();
        variance.getClass();
        List<KotlinType> upperBounds = typeParameterDescriptor.getUpperBounds();
        upperBounds.getClass();
        ArrayList arrayList = new ArrayList(nr.m7566(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(new DescriptorKType((KotlinType) it.next(), null, 2, 0 == true ? 1 : 0));
        }
        setUpperBounds(arrayList);
    }

    private KTypeParameterImpl(TypeParameterDescriptor typeParameterDescriptor, KTypeParameterOwnerImpl kTypeParameterOwnerImpl, lq0 lq0Var, String str, KVariance kVariance, boolean z) {
        this._container = kTypeParameterOwnerImpl;
        this.computeContainer = lq0Var;
        this.name = str;
        this.variance = kVariance;
        this.isReified = z;
        this._descriptor = typeParameterDescriptor;
    }

    private final KTypeParameterOwnerImpl getContainer() {
        KTypeParameterOwnerImpl kTypeParameterOwnerImpl = this._container;
        if (kTypeParameterOwnerImpl != null) {
            return kTypeParameterOwnerImpl;
        }
        lq0 lq0Var = this.computeContainer;
        lq0Var.getClass();
        return (KTypeParameterOwnerImpl) lq0Var.invoke();
    }

    public boolean equals(Object other) {
        if (other instanceof KTypeParameterImpl) {
            KTypeParameterImpl kTypeParameterImpl = (KTypeParameterImpl) other;
            if (y21.m9980(getContainer(), kTypeParameterImpl.getContainer()) && y21.m9980(getName(), kTypeParameterImpl.getName())) {
                return true;
            }
        }
        return false;
    }

    public final TypeParameterDescriptor getDescriptor() {
        TypeParameterDescriptor typeParameterDescriptor = this._descriptor;
        if (typeParameterDescriptor != null) {
            return typeParameterDescriptor;
        }
        l50.m6675(this, "Descriptor-less type parameter: ");
        return null;
    }

    @Override // kotlin.reflect.KTypeParameter
    public String getName() {
        return this.name;
    }

    @Override // kotlin.reflect.KTypeParameter
    public List<KType> getUpperBounds() {
        List list = this.upperBounds;
        if (list != null) {
            return list;
        }
        y21.m10008("upperBounds");
        throw null;
    }

    @Override // kotlin.reflect.KTypeParameter
    public KVariance getVariance() {
        return this.variance;
    }

    public int hashCode() {
        return getName().hashCode() + (getContainer().hashCode() * 31);
    }

    @Override // kotlin.reflect.KTypeParameter
    /* renamed from: isReified, reason: from getter */
    public boolean getIsReified() {
        return this.isReified;
    }

    public void setUpperBounds(List<? extends KType> list) {
        list.getClass();
        this.upperBounds = list;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i2 = vv2.f15453[getVariance().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                str = "in ";
            } else {
                if (i2 != 3) {
                    jw0.m6365();
                    return null;
                }
                str = "out ";
            }
            sb.append(str);
        }
        sb.append(getName());
        return sb.toString();
    }
}
