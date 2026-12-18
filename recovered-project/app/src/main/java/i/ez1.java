package i;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ez1 extends gz1 implements KProperty2 {
    @Override // i.bn
    public final KCallable computeReflected() {
        return a42.f2510.property2(this);
    }

    @Override // kotlin.reflect.KProperty2
    public final Object getDelegate(Object obj, Object obj2) {
        return ((KProperty2) getReflected()).getDelegate(obj, obj2);
    }

    @Override // kotlin.reflect.KProperty
    public final KProperty2.Getter getGetter() {
        return ((KProperty2) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.KProperty2, i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((fz1) this).get(obj, obj2);
    }
}
