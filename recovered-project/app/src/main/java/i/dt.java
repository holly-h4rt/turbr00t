package i;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt implements ComponentFactory {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f4600;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f4601;

    public /* synthetic */ dt(Object obj, int i2) {
        this.f4601 = i2;
        this.f4600 = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        Object lambda$of$2;
        Object lambda$intoSet$4;
        Object lambda$intoSet$3;
        Object lambda$of$0;
        Object lambda$of$1;
        int i2 = this.f4601;
        Object obj = this.f4600;
        if (i2 == 0) {
            lambda$of$2 = Component.lambda$of$2(obj, componentContainer);
            return lambda$of$2;
        }
        if (i2 == 1) {
            lambda$intoSet$4 = Component.lambda$intoSet$4(obj, componentContainer);
            return lambda$intoSet$4;
        }
        if (i2 == 2) {
            lambda$intoSet$3 = Component.lambda$intoSet$3(obj, componentContainer);
            return lambda$intoSet$3;
        }
        if (i2 != 3) {
            lambda$of$1 = Component.lambda$of$1(obj, componentContainer);
            return lambda$of$1;
        }
        lambda$of$0 = Component.lambda$of$0(obj, componentContainer);
        return lambda$of$0;
    }
}
