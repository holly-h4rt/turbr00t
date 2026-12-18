package i;

import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rg0 implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Class f12919;

    public rg0(Enum[] enumArr) {
        enumArr.getClass();
        Class<?> componentType = enumArr.getClass().getComponentType();
        componentType.getClass();
        this.f12919 = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.f12919.getEnumConstants();
        enumConstants.getClass();
        return new qg0((Enum[]) enumConstants);
    }
}
