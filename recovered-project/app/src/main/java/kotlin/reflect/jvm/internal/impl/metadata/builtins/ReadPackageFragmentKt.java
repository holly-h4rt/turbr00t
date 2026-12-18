package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import i.ut1;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ReadPackageFragmentKt {
    public static final ut1 readBuiltinsPackageFragment(InputStream inputStream) {
        ProtoBuf.PackageFragment packageFragment;
        inputStream.getClass();
        try {
            BuiltInsBinaryVersion readFrom = BuiltInsBinaryVersion.Companion.readFrom(inputStream);
            if (readFrom.isCompatibleWithCurrentCompilerVersion()) {
                ExtensionRegistryLite newInstance = ExtensionRegistryLite.newInstance();
                BuiltInsProtoBuf.registerAllExtensions(newInstance);
                packageFragment = ProtoBuf.PackageFragment.parseFrom(inputStream, newInstance);
            } else {
                packageFragment = null;
            }
            ut1 ut1Var = new ut1(packageFragment, readFrom);
            inputStream.close();
            return ut1Var;
        } finally {
        }
    }
}
