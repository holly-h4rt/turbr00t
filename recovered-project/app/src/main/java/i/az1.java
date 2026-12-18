package i;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class az1 extends gz1 implements KProperty0 {
    @Override // i.bn
    public final KCallable computeReflected() {
        return a42.f2510.property0(this);
    }

    @Override // kotlin.reflect.KProperty0
    public final Object getDelegate() {
        return ((KProperty0) getReflected()).getDelegate();
    }

    @Override // kotlin.reflect.KProperty
    public final KProperty0.Getter getGetter() {
        return ((KProperty0) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.KProperty0, i.lq0
    public final Object invoke() {
        return ((jb1) this).get();
    }
}
