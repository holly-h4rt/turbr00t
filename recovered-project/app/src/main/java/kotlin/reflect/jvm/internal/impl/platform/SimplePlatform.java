package kotlin.reflect.jvm.internal.impl.platform;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class SimplePlatform {
    private final String platformName;
    private final TargetPlatformVersion targetPlatformVersion;

    public String getTargetName() {
        return getTargetPlatformVersion().getDescription();
    }

    public TargetPlatformVersion getTargetPlatformVersion() {
        return this.targetPlatformVersion;
    }

    public String toString() {
        String targetName = getTargetName();
        int length = targetName.length();
        String str = this.platformName;
        if (length <= 0) {
            return str;
        }
        return str + " (" + targetName + ')';
    }
}
