package kotlin.reflect.jvm.internal.impl.types;

import i.y21;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ClassifierBasedTypeConstructor implements TypeConstructor {
    private int hashCode;

    private final boolean hasMeaningfulFqName(ClassifierDescriptor classifierDescriptor) {
        return (ErrorUtils.isError(classifierDescriptor) || DescriptorUtils.isLocal(classifierDescriptor)) ? false : true;
    }

    public final boolean areFqNamesEqual(ClassifierDescriptor classifierDescriptor, ClassifierDescriptor classifierDescriptor2) {
        classifierDescriptor.getClass();
        classifierDescriptor2.getClass();
        if (!y21.m9980(classifierDescriptor.getName(), classifierDescriptor2.getName())) {
            return false;
        }
        DeclarationDescriptor containingDeclaration = classifierDescriptor.getContainingDeclaration();
        DeclarationDescriptor containingDeclaration2 = classifierDescriptor2.getContainingDeclaration();
        while (true) {
            if (containingDeclaration == null || containingDeclaration2 == null) {
                break;
            }
            if (containingDeclaration instanceof ModuleDescriptor) {
                return containingDeclaration2 instanceof ModuleDescriptor;
            }
            if (containingDeclaration2 instanceof ModuleDescriptor) {
                return false;
            }
            if (containingDeclaration instanceof PackageFragmentDescriptor) {
                if (!(containingDeclaration2 instanceof PackageFragmentDescriptor) || !y21.m9980(((PackageFragmentDescriptor) containingDeclaration).getFqName(), ((PackageFragmentDescriptor) containingDeclaration2).getFqName())) {
                    return false;
                }
            } else {
                if ((containingDeclaration2 instanceof PackageFragmentDescriptor) || !y21.m9980(containingDeclaration.getName(), containingDeclaration2.getName())) {
                    return false;
                }
                containingDeclaration = containingDeclaration.getContainingDeclaration();
                containingDeclaration2 = containingDeclaration2.getContainingDeclaration();
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof TypeConstructor) && obj.hashCode() == hashCode()) {
            TypeConstructor typeConstructor = (TypeConstructor) obj;
            if (typeConstructor.getParameters().size() == getParameters().size()) {
                ClassifierDescriptor mo11013getDeclarationDescriptor = mo11013getDeclarationDescriptor();
                ClassifierDescriptor mo11013getDeclarationDescriptor2 = typeConstructor.mo11013getDeclarationDescriptor();
                if (mo11013getDeclarationDescriptor2 != null && hasMeaningfulFqName(mo11013getDeclarationDescriptor) && hasMeaningfulFqName(mo11013getDeclarationDescriptor2)) {
                    return isSameClassifier(mo11013getDeclarationDescriptor2);
                }
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: getDeclarationDescriptor */
    public abstract ClassifierDescriptor mo11013getDeclarationDescriptor();

    public int hashCode() {
        int i2 = this.hashCode;
        if (i2 == 0) {
            ClassifierDescriptor mo11013getDeclarationDescriptor = mo11013getDeclarationDescriptor();
            i2 = hasMeaningfulFqName(mo11013getDeclarationDescriptor) ? DescriptorUtils.getFqName(mo11013getDeclarationDescriptor).hashCode() : System.identityHashCode(this);
            this.hashCode = i2;
        }
        return i2;
    }

    public abstract boolean isSameClassifier(ClassifierDescriptor classifierDescriptor);
}
