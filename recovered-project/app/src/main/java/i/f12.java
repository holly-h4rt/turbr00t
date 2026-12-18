package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f12 extends g12 implements Serializable {
    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return e12.f4803;
    }

    @Override // i.g12
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int mo5252(int i2) {
        return g12.f5876.mo5252(i2);
    }
}
