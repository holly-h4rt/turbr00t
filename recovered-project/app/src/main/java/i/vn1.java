package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class vn1 extends un1 {
    public vn1(Class cls, String str, String str2, int i2) {
        super(bn.NO_RECEIVER, cls, str, str2, i2);
    }

    @Override // kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    @Override // kotlin.reflect.KMutableProperty1
    public void set(Object obj, Object obj2) {
        getSetter().call(obj, obj2);
    }
}
