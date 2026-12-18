package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import i.g10;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class MetadataVersion extends BinaryVersion {
    public static final Companion Companion = new Companion(null);
    public static final MetadataVersion INSTANCE;
    public static final MetadataVersion INSTANCE_NEXT;
    public static final MetadataVersion INVALID_VERSION;
    private final boolean isStrictSemantics;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    static {
        MetadataVersion metadataVersion = new MetadataVersion(2, 3, 0);
        INSTANCE = metadataVersion;
        INSTANCE_NEXT = metadataVersion.next();
        INVALID_VERSION = new MetadataVersion(new int[0]);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MetadataVersion(int... iArr) {
        this(iArr, false);
        iArr.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetadataVersion(int[] iArr, boolean z) {
        super(Arrays.copyOf(iArr, iArr.length));
        iArr.getClass();
        this.isStrictSemantics = z;
    }

    private final boolean isCompatibleInternal(MetadataVersion metadataVersion) {
        if ((getMajor() == 1 && getMinor() == 0) || getMajor() == 0) {
            return false;
        }
        return !newerThan(metadataVersion);
    }

    private final boolean newerThan(MetadataVersion metadataVersion) {
        if (getMajor() <= metadataVersion.getMajor()) {
            return getMajor() >= metadataVersion.getMajor() && getMinor() > metadataVersion.getMinor();
        }
        return true;
    }

    public final boolean isCompatible(MetadataVersion metadataVersion) {
        metadataVersion.getClass();
        return isCompatibleInternal(metadataVersion.lastSupportedVersionWithThisLanguageVersion(this.isStrictSemantics));
    }

    public boolean isCompatibleWithCurrentCompilerVersion() {
        return isCompatibleInternal(this.isStrictSemantics ? INSTANCE : INSTANCE_NEXT);
    }

    public final boolean isStrictSemantics() {
        return this.isStrictSemantics;
    }

    public final MetadataVersion lastSupportedVersionWithThisLanguageVersion(boolean z) {
        MetadataVersion metadataVersion = z ? INSTANCE : INSTANCE_NEXT;
        return metadataVersion.newerThan(this) ? metadataVersion : this;
    }

    public final MetadataVersion next() {
        return (getMajor() == 1 && getMinor() == 9) ? new MetadataVersion(2, 0, 0) : new MetadataVersion(getMajor(), getMinor() + 1, 0);
    }
}
