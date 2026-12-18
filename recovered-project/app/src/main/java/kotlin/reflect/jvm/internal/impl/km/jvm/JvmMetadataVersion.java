package kotlin.reflect.jvm.internal.impl.km.jvm;

import i.g10;
import i.jk;
import i.y21;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.MetadataVersion;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JvmMetadataVersion implements Comparable<JvmMetadataVersion> {
    private final int major;
    private final int minor;
    private final int patch;
    public static final Companion Companion = new Companion(null);
    public static final JvmMetadataVersion LATEST_STABLE_SUPPORTED = new JvmMetadataVersion(MetadataVersion.INSTANCE.toArray());
    public static final JvmMetadataVersion HIGHEST_ALLOWED_TO_WRITE = new JvmMetadataVersion(MetadataVersion.INSTANCE_NEXT.toArray());

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    public JvmMetadataVersion(int i2, int i3, int i4) {
        this.major = i2;
        this.minor = i3;
        this.patch = i4;
        if (i2 < 0) {
            jk.m6316("Major version should be not less than 0");
            throw null;
        }
        if (i3 < 0) {
            jk.m6316("Minor version should be not less than 0");
            throw null;
        }
        if (i4 >= 0) {
            return;
        }
        jk.m6316("Patch version should be not less than 0");
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(int[] iArr) {
        this(iArr[0], iArr[1], iArr[2]);
        iArr.getClass();
    }

    @Override // java.lang.Comparable
    public int compareTo(JvmMetadataVersion jvmMetadataVersion) {
        jvmMetadataVersion.getClass();
        int m10004 = y21.m10004(this.major, jvmMetadataVersion.major);
        if (m10004 != 0) {
            return m10004;
        }
        int m100042 = y21.m10004(this.minor, jvmMetadataVersion.minor);
        return m100042 == 0 ? y21.m10004(this.patch, jvmMetadataVersion.patch) : m100042;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (JvmMetadataVersion.class.equals(obj != null ? obj.getClass() : null)) {
            obj.getClass();
            JvmMetadataVersion jvmMetadataVersion = (JvmMetadataVersion) obj;
            if (this.major == jvmMetadataVersion.major && this.minor == jvmMetadataVersion.minor && this.patch == jvmMetadataVersion.patch) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.major * 31) + this.minor) * 31) + this.patch;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.major);
        sb.append('.');
        sb.append(this.minor);
        sb.append('.');
        sb.append(this.patch);
        return sb.toString();
    }
}
