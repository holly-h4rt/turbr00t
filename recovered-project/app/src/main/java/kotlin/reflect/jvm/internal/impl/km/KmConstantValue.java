package kotlin.reflect.jvm.internal.impl.km;

import i.y21;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class KmConstantValue {
    private final Object value;

    public KmConstantValue(Object obj) {
        this.value = obj;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof KmConstantValue) && y21.m9980(this.value, ((KmConstantValue) obj).value);
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "KmConstantValue(value=" + this.value + ')';
    }
}
