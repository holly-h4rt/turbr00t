package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import i.lq0;
import i.nr;
import i.ut1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.IndexedParametersSubstitution;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class CapturedTypeConstructorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final TypeProjection createCapturedIfNeeded(final TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        TypeProjectionImpl typeProjectionImpl;
        if (typeParameterDescriptor == null || typeProjection.getProjectionKind() == Variance.INVARIANT) {
            return typeProjection;
        }
        if (typeParameterDescriptor.getVariance() != typeProjection.getProjectionKind()) {
            typeProjectionImpl = new TypeProjectionImpl(createCapturedType(typeProjection));
        } else if (typeProjection.isStarProjection()) {
            StorageManager storageManager = LockBasedStorageManager.NO_LOCKS;
            storageManager.getClass();
            typeProjectionImpl = new TypeProjectionImpl(new LazyWrappedType(storageManager, new lq0(typeProjection) { // from class: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt$$Lambda$0
                private final TypeProjection arg$0;

                {
                    this.arg$0 = typeProjection;
                }

                @Override // i.lq0
                public Object invoke() {
                    KotlinType createCapturedIfNeeded$lambda$0;
                    createCapturedIfNeeded$lambda$0 = CapturedTypeConstructorKt.createCapturedIfNeeded$lambda$0(this.arg$0);
                    return createCapturedIfNeeded$lambda$0;
                }
            }));
        } else {
            typeProjectionImpl = new TypeProjectionImpl(typeProjection.getType());
        }
        return typeProjectionImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType createCapturedIfNeeded$lambda$0(TypeProjection typeProjection) {
        KotlinType type = typeProjection.getType();
        type.getClass();
        return type;
    }

    public static final KotlinType createCapturedType(TypeProjection typeProjection) {
        typeProjection.getClass();
        return new CapturedType(typeProjection, null, false, null, 14, null);
    }

    public static final boolean isCaptured(KotlinType kotlinType) {
        kotlinType.getClass();
        return kotlinType.getConstructor() instanceof CapturedTypeConstructor;
    }

    public static final TypeSubstitution wrapWithCapturingSubstitution(final TypeSubstitution typeSubstitution, final boolean z) {
        typeSubstitution.getClass();
        if (!(typeSubstitution instanceof IndexedParametersSubstitution)) {
            return new DelegatedTypeSubstitution(typeSubstitution) { // from class: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt$wrapWithCapturingSubstitution$2
                @Override // kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution, kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                public boolean approximateContravariantCapturedTypes() {
                    return z;
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution, kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                /* renamed from: get */
                public TypeProjection mo11018get(KotlinType kotlinType) {
                    TypeProjection createCapturedIfNeeded;
                    kotlinType.getClass();
                    TypeProjection mo11018get = super.mo11018get(kotlinType);
                    if (mo11018get == null) {
                        return null;
                    }
                    ClassifierDescriptor mo11013getDeclarationDescriptor = kotlinType.getConstructor().mo11013getDeclarationDescriptor();
                    createCapturedIfNeeded = CapturedTypeConstructorKt.createCapturedIfNeeded(mo11018get, mo11013getDeclarationDescriptor instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) mo11013getDeclarationDescriptor : null);
                    return createCapturedIfNeeded;
                }
            };
        }
        IndexedParametersSubstitution indexedParametersSubstitution = (IndexedParametersSubstitution) typeSubstitution;
        TypeParameterDescriptor[] parameters = indexedParametersSubstitution.getParameters();
        TypeProjection[] arguments = indexedParametersSubstitution.getArguments();
        TypeParameterDescriptor[] parameters2 = indexedParametersSubstitution.getParameters();
        arguments.getClass();
        parameters2.getClass();
        int min = Math.min(arguments.length, parameters2.length);
        ArrayList arrayList = new ArrayList(min);
        for (int i2 = 0; i2 < min; i2++) {
            arrayList.add(new ut1(arguments[i2], parameters2[i2]));
        }
        ArrayList arrayList2 = new ArrayList(nr.m7566(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ut1 ut1Var = (ut1) it.next();
            arrayList2.add(createCapturedIfNeeded((TypeProjection) ut1Var.f14851, (TypeParameterDescriptor) ut1Var.f14852));
        }
        return new IndexedParametersSubstitution(parameters, (TypeProjection[]) arrayList2.toArray(new TypeProjection[0]), z);
    }

    public static /* synthetic */ TypeSubstitution wrapWithCapturingSubstitution$default(TypeSubstitution typeSubstitution, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return wrapWithCapturingSubstitution(typeSubstitution, z);
    }
}
