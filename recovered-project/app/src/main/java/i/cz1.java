package i;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class cz1 extends gz1 implements KProperty1 {
    @Override // i.bn
    public KCallable computeReflected() {
        return a42.f2510.property1(this);
    }

    @Override // kotlin.reflect.KProperty1
    public Object getDelegate(Object obj) {
        return ((KProperty1) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.reflect.KProperty
    public KProperty1.Getter getGetter() {
        return ((KProperty1) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.KProperty1, i.mq0
    public Object invoke(Object obj) {
        return get(obj);
    }
}
