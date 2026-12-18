package kotlin.reflect.jvm.internal.impl.load.kotlin;

import i.xf0;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface PackagePartProvider {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Empty implements PackagePartProvider {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider
        public List<String> findPackageParts(String str) {
            str.getClass();
            return xf0.f16260;
        }
    }

    List<String> findPackageParts(String str);
}
