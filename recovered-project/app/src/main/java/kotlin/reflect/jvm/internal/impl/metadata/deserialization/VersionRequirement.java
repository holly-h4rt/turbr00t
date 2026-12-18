package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import acr.browser.lightning.view.Barcode;
import i.e30;
import i.g10;
import i.jw0;
import i.mq0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class VersionRequirement {
    public static final Companion Companion = new Companion(null);
    private final Integer errorCode;
    private final ProtoBuf.VersionRequirement.VersionKind kind;
    private final e30 level;
    private final String message;
    private final Version version;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProtoBuf.VersionRequirement.Level.values().length];
                try {
                    iArr[ProtoBuf.VersionRequirement.Level.WARNING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProtoBuf.VersionRequirement.Level.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ProtoBuf.VersionRequirement.Level.HIDDEN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        public final VersionRequirement create(int i2, NameResolver nameResolver, VersionRequirementTable versionRequirementTable) {
            e30 e30Var;
            nameResolver.getClass();
            versionRequirementTable.getClass();
            ProtoBuf.VersionRequirement versionRequirement = versionRequirementTable.get(i2);
            if (versionRequirement == null) {
                return null;
            }
            Version decode = Version.Companion.decode(versionRequirement.hasVersion() ? Integer.valueOf(versionRequirement.getVersion()) : null, versionRequirement.hasVersionFull() ? Integer.valueOf(versionRequirement.getVersionFull()) : null);
            ProtoBuf.VersionRequirement.Level level = versionRequirement.getLevel();
            level.getClass();
            int i3 = WhenMappings.$EnumSwitchMapping$0[level.ordinal()];
            if (i3 == 1) {
                e30Var = e30.f4819;
            } else if (i3 == 2) {
                e30Var = e30.f4820;
            } else {
                if (i3 != 3) {
                    jw0.m6365();
                    return null;
                }
                e30Var = e30.f4822;
            }
            e30 e30Var2 = e30Var;
            Integer valueOf = versionRequirement.hasErrorCode() ? Integer.valueOf(versionRequirement.getErrorCode()) : null;
            String string = versionRequirement.hasMessage() ? nameResolver.getString(versionRequirement.getMessage()) : null;
            ProtoBuf.VersionRequirement.VersionKind versionKind = versionRequirement.getVersionKind();
            versionKind.getClass();
            return new VersionRequirement(decode, versionKind, e30Var2, valueOf, string);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Version {
        public static final Companion Companion = new Companion(null);
        public static final Version INFINITY = new Version(Barcode.QR_CODE, Barcode.QR_CODE, Barcode.QR_CODE);
        private final int major;
        private final int minor;
        private final int patch;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(g10 g10Var) {
                this();
            }

            public final Version decode(Integer num, Integer num2) {
                return num2 != null ? new Version(num2.intValue() & 255, (num2.intValue() >> 8) & 255, (num2.intValue() >> 16) & 255) : num != null ? new Version(num.intValue() & 7, (num.intValue() >> 3) & 15, (num.intValue() >> 7) & 127) : Version.INFINITY;
            }
        }

        public Version(int i2, int i3, int i4) {
            this.major = i2;
            this.minor = i3;
            this.patch = i4;
        }

        public final String asString() {
            StringBuilder sb;
            int i2;
            int i3 = this.patch;
            int i4 = this.major;
            if (i3 == 0) {
                sb = new StringBuilder();
                sb.append(i4);
                sb.append('.');
                i2 = this.minor;
            } else {
                sb = new StringBuilder();
                sb.append(i4);
                sb.append('.');
                sb.append(this.minor);
                sb.append('.');
                i2 = this.patch;
            }
            sb.append(i2);
            return sb.toString();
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

        public final void encode(mq0 mq0Var, mq0 mq0Var2) {
            int i2;
            int i3;
            mq0Var.getClass();
            mq0Var2.getClass();
            if (equals(INFINITY)) {
                return;
            }
            int i4 = this.major;
            if (i4 > 7 || (i2 = this.minor) > 15 || (i3 = this.patch) > 127) {
                mq0Var2.invoke(Integer.valueOf((this.patch << 16) | (this.minor << 8) | i4));
            } else {
                mq0Var.invoke(Integer.valueOf((i2 << 3) | i4 | (i3 << 7)));
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Version) {
                Version version = (Version) obj;
                if (this.major == version.major && this.minor == version.minor && this.patch == version.patch) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.patch) + ((Integer.hashCode(this.minor) + (Integer.hashCode(this.major) * 31)) * 31);
        }

        public String toString() {
            return asString();
        }
    }

    public VersionRequirement(Version version, ProtoBuf.VersionRequirement.VersionKind versionKind, e30 e30Var, Integer num, String str) {
        version.getClass();
        versionKind.getClass();
        e30Var.getClass();
        this.version = version;
        this.kind = versionKind;
        this.level = e30Var;
        this.errorCode = num;
        this.message = str;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final ProtoBuf.VersionRequirement.VersionKind getKind() {
        return this.kind;
    }

    public final e30 getLevel() {
        return this.level;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Version getVersion() {
        return this.version;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("since ");
        sb.append(this.version);
        sb.append(' ');
        sb.append(this.level);
        String str2 = "";
        if (this.errorCode != null) {
            str = " error " + this.errorCode.intValue();
        } else {
            str = "";
        }
        sb.append(str);
        if (this.message != null) {
            str2 = ": " + this.message;
        }
        sb.append(str2);
        return sb.toString();
    }
}
