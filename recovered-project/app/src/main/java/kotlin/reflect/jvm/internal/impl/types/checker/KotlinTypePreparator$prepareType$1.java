package kotlin.reflect.jvm.internal.impl.types.checker;

import i.mq0;
import i.vq0;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class KotlinTypePreparator$prepareType$1 extends vq0 implements mq0 {
    public KotlinTypePreparator$prepareType$1(Object obj) {
        super(obj, "prepareType", 1, "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0, KotlinTypePreparator.class);
    }

    @Override // i.mq0
    public final UnwrappedType invoke(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return ((KotlinTypePreparator) this.receiver).prepareType(kotlinTypeMarker);
    }
}
