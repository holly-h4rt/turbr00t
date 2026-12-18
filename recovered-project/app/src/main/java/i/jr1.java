package i;

import kotlin.reflect.KProperty;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jr1 implements t12 {
    private Object value;

    public jr1(Object obj) {
        this.value = obj;
    }

    public void afterChange(KProperty<?> kProperty, Object obj, Object obj2) {
        kProperty.getClass();
    }

    public abstract boolean beforeChange(KProperty kProperty, Object obj, Object obj2);

    @Override // i.s12
    public Object getValue(Object obj, KProperty<?> kProperty) {
        kProperty.getClass();
        return this.value;
    }

    @Override // i.t12
    public void setValue(Object obj, KProperty<?> kProperty, Object obj2) {
        kProperty.getClass();
        Object obj3 = this.value;
        if (beforeChange(kProperty, obj3, obj2)) {
            this.value = obj2;
            afterChange(kProperty, obj3, obj2);
        }
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
