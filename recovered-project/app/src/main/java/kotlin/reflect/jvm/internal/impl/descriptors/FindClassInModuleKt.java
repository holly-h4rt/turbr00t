package kotlin.reflect.jvm.internal.impl.descriptors;

import i.cd2;
import i.dz1;
import i.ed2;
import i.lr;
import i.mq0;
import i.os2;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class FindClassInModuleKt {
    public static final ClassDescriptor findClassAcrossModuleDependencies(ModuleDescriptor moduleDescriptor, ClassId classId) {
        moduleDescriptor.getClass();
        classId.getClass();
        ClassifierDescriptor findClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies(moduleDescriptor, classId);
        if (findClassifierAcrossModuleDependencies instanceof ClassDescriptor) {
            return (ClassDescriptor) findClassifierAcrossModuleDependencies;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ClassifierDescriptor findClassifierAcrossModuleDependencies(ModuleDescriptor moduleDescriptor, ClassId classId) {
        ClassifierDescriptor mo11015getContributedClassifier;
        moduleDescriptor.getClass();
        classId.getClass();
        ModuleDescriptor resolutionAnchorIfAny = ResolutionAnchorProviderKt.getResolutionAnchorIfAny(moduleDescriptor);
        if (resolutionAnchorIfAny == null) {
            PackageViewDescriptor packageViewDescriptor = moduleDescriptor.getPackage(classId.getPackageFqName());
            List<Name> pathSegments = classId.getRelativeClassName().pathSegments();
            mo11015getContributedClassifier = packageViewDescriptor.getMemberScope().mo11015getContributedClassifier((Name) lr.m6823(pathSegments), NoLookupLocation.FROM_DESERIALIZATION);
            if (mo11015getContributedClassifier == null) {
                return null;
            }
            for (Name name : pathSegments.subList(1, pathSegments.size())) {
                if (!(mo11015getContributedClassifier instanceof ClassDescriptor)) {
                    return null;
                }
                ClassifierDescriptor mo11015getContributedClassifier2 = ((ClassDescriptor) mo11015getContributedClassifier).getUnsubstitutedInnerClassesScope().mo11015getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                mo11015getContributedClassifier = mo11015getContributedClassifier2 instanceof ClassDescriptor ? (ClassDescriptor) mo11015getContributedClassifier2 : null;
                if (mo11015getContributedClassifier == null) {
                    return null;
                }
            }
        } else {
            PackageViewDescriptor packageViewDescriptor2 = resolutionAnchorIfAny.getPackage(classId.getPackageFqName());
            List<Name> pathSegments2 = classId.getRelativeClassName().pathSegments();
            ClassifierDescriptor mo11015getContributedClassifier3 = packageViewDescriptor2.getMemberScope().mo11015getContributedClassifier((Name) lr.m6823(pathSegments2), NoLookupLocation.FROM_DESERIALIZATION);
            if (mo11015getContributedClassifier3 != null) {
                for (Name name2 : pathSegments2.subList(1, pathSegments2.size())) {
                    if (mo11015getContributedClassifier3 instanceof ClassDescriptor) {
                        ClassifierDescriptor mo11015getContributedClassifier4 = ((ClassDescriptor) mo11015getContributedClassifier3).getUnsubstitutedInnerClassesScope().mo11015getContributedClassifier(name2, NoLookupLocation.FROM_DESERIALIZATION);
                        mo11015getContributedClassifier3 = mo11015getContributedClassifier4 instanceof ClassDescriptor ? (ClassDescriptor) mo11015getContributedClassifier4 : null;
                        if (mo11015getContributedClassifier3 != null) {
                        }
                    }
                }
                if (mo11015getContributedClassifier3 == null) {
                    return mo11015getContributedClassifier3;
                }
                PackageViewDescriptor packageViewDescriptor3 = moduleDescriptor.getPackage(classId.getPackageFqName());
                List<Name> pathSegments3 = classId.getRelativeClassName().pathSegments();
                mo11015getContributedClassifier = packageViewDescriptor3.getMemberScope().mo11015getContributedClassifier((Name) lr.m6823(pathSegments3), NoLookupLocation.FROM_DESERIALIZATION);
                if (mo11015getContributedClassifier == null) {
                    return null;
                }
                for (Name name3 : pathSegments3.subList(1, pathSegments3.size())) {
                    if (!(mo11015getContributedClassifier instanceof ClassDescriptor)) {
                        return null;
                    }
                    ClassifierDescriptor mo11015getContributedClassifier5 = ((ClassDescriptor) mo11015getContributedClassifier).getUnsubstitutedInnerClassesScope().mo11015getContributedClassifier(name3, NoLookupLocation.FROM_DESERIALIZATION);
                    mo11015getContributedClassifier = mo11015getContributedClassifier5 instanceof ClassDescriptor ? (ClassDescriptor) mo11015getContributedClassifier5 : null;
                    if (mo11015getContributedClassifier == null) {
                        return null;
                    }
                }
            }
            mo11015getContributedClassifier3 = null;
            if (mo11015getContributedClassifier3 == null) {
            }
        }
        return mo11015getContributedClassifier;
    }

    public static final ClassDescriptor findNonGenericClassAcrossDependencies(ModuleDescriptor moduleDescriptor, ClassId classId, NotFoundClasses notFoundClasses) {
        moduleDescriptor.getClass();
        classId.getClass();
        notFoundClasses.getClass();
        ClassDescriptor findClassAcrossModuleDependencies = findClassAcrossModuleDependencies(moduleDescriptor, classId);
        if (findClassAcrossModuleDependencies != null) {
            return findClassAcrossModuleDependencies;
        }
        cd2 m5114 = ed2.m5114(classId, new dz1() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1
            @Override // i.dz1, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassId) obj).getOuterClassId();
            }
        });
        FindClassInModuleKt$$Lambda$0 findClassInModuleKt$$Lambda$0 = new mq0() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$$Lambda$0
            @Override // i.mq0
            public Object invoke(Object obj) {
                int findNonGenericClassAcrossDependencies$lambda$0;
                findNonGenericClassAcrossDependencies$lambda$0 = FindClassInModuleKt.findNonGenericClassAcrossDependencies$lambda$0((ClassId) obj);
                return Integer.valueOf(findNonGenericClassAcrossDependencies$lambda$0);
            }
        };
        findClassInModuleKt$$Lambda$0.getClass();
        return notFoundClasses.getClass(classId, ed2.m5121(new os2(m5114, findClassInModuleKt$$Lambda$0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findNonGenericClassAcrossDependencies$lambda$0(ClassId classId) {
        classId.getClass();
        return 0;
    }

    public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(ModuleDescriptor moduleDescriptor, ClassId classId) {
        moduleDescriptor.getClass();
        classId.getClass();
        ClassifierDescriptor findClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies(moduleDescriptor, classId);
        if (findClassifierAcrossModuleDependencies instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) findClassifierAcrossModuleDependencies;
        }
        return null;
    }
}
