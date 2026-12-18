package kotlin.reflect.jvm.internal.impl.km;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class KmVersion {
    private final int major;
    private final int minor;
    private final int patch;

    public KmVersion(int i2, int i3, int i4) {
        this.major = i2;
        this.minor = i3;
        this.patch = i4;
    }

    public final int component1() {
        return this.major;
    }

    public final int component2() {
        return this.minor;
    }

    public final int component3() {
        return this.patch;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KmVersion) {
            KmVersion kmVersion = (KmVersion) obj;
            if (this.major == kmVersion.major && this.minor == kmVersion.minor && this.patch == kmVersion.patch) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.patch) + ((Integer.hashCode(this.minor) + (Integer.hashCode(this.major) * 31)) * 31);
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
