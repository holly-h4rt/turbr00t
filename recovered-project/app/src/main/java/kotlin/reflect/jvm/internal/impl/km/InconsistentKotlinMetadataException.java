package kotlin.reflect.jvm.internal.impl.km;

import i.g10;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class InconsistentKotlinMetadataException extends IllegalArgumentException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InconsistentKotlinMetadataException(String str, Throwable th) {
        super(str, th);
        str.getClass();
    }

    public /* synthetic */ InconsistentKotlinMetadataException(String str, Throwable th, int i2, g10 g10Var) {
        this(str, (i2 & 2) != 0 ? null : th);
    }
}
