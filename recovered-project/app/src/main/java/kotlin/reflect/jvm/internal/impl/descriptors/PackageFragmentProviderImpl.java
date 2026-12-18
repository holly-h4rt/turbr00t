package kotlin.reflect.jvm.internal.impl.descriptors;

import i.dk0;
import i.ed2;
import i.ia;
import i.lr;
import i.mq0;
import i.os2;
import i.y21;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class PackageFragmentProviderImpl implements PackageFragmentProviderOptimized {
    private final Collection<PackageFragmentDescriptor> packageFragments;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageFragmentProviderImpl(Collection<? extends PackageFragmentDescriptor> collection) {
        collection.getClass();
        this.packageFragments = collection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FqName getSubPackagesOf$lambda$0(PackageFragmentDescriptor packageFragmentDescriptor) {
        packageFragmentDescriptor.getClass();
        return packageFragmentDescriptor.getFqName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getSubPackagesOf$lambda$1(FqName fqName, FqName fqName2) {
        fqName2.getClass();
        return !fqName2.isRoot() && y21.m9980(fqName2.parent(), fqName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    public void collectPackageFragments(FqName fqName, Collection<PackageFragmentDescriptor> collection) {
        fqName.getClass();
        collection.getClass();
        for (Object obj : this.packageFragments) {
            if (y21.m9980(((PackageFragmentDescriptor) obj).getFqName(), fqName)) {
                collection.add(obj);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    public List<PackageFragmentDescriptor> getPackageFragments(FqName fqName) {
        fqName.getClass();
        Collection<PackageFragmentDescriptor> collection = this.packageFragments;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (y21.m9980(((PackageFragmentDescriptor) obj).getFqName(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    public Collection<FqName> getSubPackagesOf(final FqName fqName, mq0 mq0Var) {
        fqName.getClass();
        mq0Var.getClass();
        ia m6827 = lr.m6827(this.packageFragments);
        PackageFragmentProviderImpl$$Lambda$0 packageFragmentProviderImpl$$Lambda$0 = new mq0() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl$$Lambda$0
            @Override // i.mq0
            public Object invoke(Object obj) {
                FqName subPackagesOf$lambda$0;
                subPackagesOf$lambda$0 = PackageFragmentProviderImpl.getSubPackagesOf$lambda$0((PackageFragmentDescriptor) obj);
                return subPackagesOf$lambda$0;
            }
        };
        packageFragmentProviderImpl$$Lambda$0.getClass();
        return ed2.m5121(new dk0(new os2(m6827, packageFragmentProviderImpl$$Lambda$0), true, new mq0(fqName) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl$$Lambda$1
            private final FqName arg$0;

            {
                this.arg$0 = fqName;
            }

            @Override // i.mq0
            public Object invoke(Object obj) {
                boolean subPackagesOf$lambda$1;
                subPackagesOf$lambda$1 = PackageFragmentProviderImpl.getSubPackagesOf$lambda$1(this.arg$0, (FqName) obj);
                return Boolean.valueOf(subPackagesOf$lambda$1);
            }
        }));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    public boolean isEmpty(FqName fqName) {
        fqName.getClass();
        Collection<PackageFragmentDescriptor> collection = this.packageFragments;
        if (collection != null && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (y21.m9980(((PackageFragmentDescriptor) it.next()).getFqName(), fqName)) {
                return false;
            }
        }
        return true;
    }
}
