package kotlin.reflect.jvm.internal.impl.km.jvm.internal;

import i.jk;
import i.mw;
import i.ut1;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.km.InconsistentKotlinMetadataException;
import kotlin.reflect.jvm.internal.impl.km.KmClass;
import kotlin.reflect.jvm.internal.impl.km.KmLambda;
import kotlin.reflect.jvm.internal.impl.km.KmPackage;
import kotlin.reflect.jvm.internal.impl.km.internal.ReadersKt;
import kotlin.reflect.jvm.internal.impl.km.jvm.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.km.jvm.KotlinClassMetadata;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.MetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JvmReadUtils {
    public static final JvmReadUtils INSTANCE = new JvmReadUtils();

    private JvmReadUtils() {
    }

    private final void checkMetadataVersionForRead(Metadata metadata, boolean z) {
        if (metadata.mv().length != 0) {
            throwIfNotCompatible$kotlin_metadata_jvm(new MetadataVersion(metadata.mv(), (metadata.xi() & 8) != 0), z);
        } else {
            jk.m6316("Provided Metadata instance does not have metadataVersion in it and therefore is malformed and cannot be read.");
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [int, boolean] */
    private final boolean isLessThan14(Metadata metadata) {
        return new JvmMetadataVersion(metadata.mv()).compareTo(new JvmMetadataVersion(1, 4, 0)) >>> 31;
    }

    public final KmClass readKmClass$kotlin_metadata_jvm(Metadata metadata) {
        metadata.getClass();
        ut1 readClassDataFrom = JvmProtoBufUtil.readClassDataFrom(JvmExceptionUtilsKt.requireNotEmpty(metadata), metadata.d2());
        return ReadersKt.toKmClass$default((ProtoBuf.Class) readClassDataFrom.f14852, (JvmNameResolver) readClassDataFrom.f14851, isLessThan14(metadata), null, 4, null);
    }

    public final KmLambda readKmLambda$kotlin_metadata_jvm(Metadata metadata) {
        ut1 readFunctionDataFrom;
        metadata.getClass();
        String[] d1 = metadata.d1();
        if (d1.length == 0) {
            d1 = null;
        }
        if (d1 == null || (readFunctionDataFrom = JvmProtoBufUtil.readFunctionDataFrom(d1, metadata.d2())) == null) {
            return null;
        }
        return ReadersKt.toKmLambda((ProtoBuf.Function) readFunctionDataFrom.f14852, (JvmNameResolver) readFunctionDataFrom.f14851, isLessThan14(metadata));
    }

    public final KmPackage readKmPackage$kotlin_metadata_jvm(Metadata metadata) {
        metadata.getClass();
        ut1 readPackageDataFrom = JvmProtoBufUtil.readPackageDataFrom(JvmExceptionUtilsKt.requireNotEmpty(metadata), metadata.d2());
        return ReadersKt.toKmPackage$default((ProtoBuf.Package) readPackageDataFrom.f14852, (JvmNameResolver) readPackageDataFrom.f14851, isLessThan14(metadata), null, 4, null);
    }

    public final KotlinClassMetadata readMetadataImpl$kotlin_metadata_jvm(Metadata metadata, boolean z) {
        metadata.getClass();
        checkMetadataVersionForRead(metadata, z);
        try {
            int k = metadata.k();
            return k != 1 ? k != 2 ? k != 3 ? k != 4 ? k != 5 ? new KotlinClassMetadata.Unknown(metadata, z) : new KotlinClassMetadata.MultiFileClassPart(metadata, z) : new KotlinClassMetadata.MultiFileClassFacade(metadata, z) : new KotlinClassMetadata.SyntheticClass(metadata, z) : new KotlinClassMetadata.FileFacade(metadata, z) : new KotlinClassMetadata.Class(metadata, z);
        } catch (Throwable th) {
            if ((th instanceof IllegalArgumentException) || (th instanceof VirtualMachineError) || (th instanceof ThreadDeath)) {
                throw th;
            }
            throw new InconsistentKotlinMetadataException("Exception occurred when reading Kotlin metadata", th);
        }
    }

    public final void throwIfNotCompatible$kotlin_metadata_jvm(MetadataVersion metadataVersion, boolean z) {
        String str;
        metadataVersion.getClass();
        boolean isAtLeast = metadataVersion.isAtLeast(1, 1, 0);
        if (z ? isAtLeast : metadataVersion.isCompatibleWithCurrentCompilerVersion()) {
            return;
        }
        if (isAtLeast) {
            StringBuilder sb = new StringBuilder("while maximum supported version is ");
            sb.append(metadataVersion.isStrictSemantics() ? MetadataVersion.INSTANCE : MetadataVersion.INSTANCE_NEXT);
            sb.append(". To support newer versions, update the kotlin-metadata-jvm library.");
            str = sb.toString();
        } else {
            str = "while minimum supported version is 1.1.0 (Kotlin 1.0).";
        }
        mw.m7328("Provided Metadata instance has version ", metadataVersion, ", ", str);
    }
}
