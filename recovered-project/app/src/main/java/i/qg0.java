package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qg0 extends d0 implements pg0, RandomAccess, Serializable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Enum[] f12300;

    public qg0(Enum[] enumArr) {
        enumArr.getClass();
        this.f12300 = enumArr;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new rg0(this.f12300);
    }

    @Override // i.t, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) ja.m6230(r3.ordinal(), this.f12300)) == r3;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Enum[] enumArr = this.f12300;
        int length = enumArr.length;
        if (i2 >= 0 && i2 < length) {
            return enumArr[i2];
        }
        l50.m6673(vs1.m9735(i2, length, "index: ", ", size: "));
        return null;
    }

    @Override // i.d0, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int ordinal = r3.ordinal();
        if (((Enum) ja.m6230(ordinal, this.f12300)) == r3) {
            return ordinal;
        }
        return -1;
    }

    @Override // i.d0, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int ordinal = r3.ordinal();
        if (((Enum) ja.m6230(ordinal, this.f12300)) == r3) {
            return ordinal;
        }
        return -1;
    }

    @Override // i.t
    /* renamed from: ۦۖ۫ */
    public final int mo3796() {
        return this.f12300.length;
    }
}
