package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i.mq0;
import i.vq0;
import java.lang.reflect.Member;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ReflectJavaClass$constructors$1 extends vq0 implements mq0 {
    public static final ReflectJavaClass$constructors$1 INSTANCE = new ReflectJavaClass$constructors$1();

    public ReflectJavaClass$constructors$1() {
        super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
    }

    @Override // i.mq0
    public final Boolean invoke(Member member) {
        member.getClass();
        return Boolean.valueOf(member.isSynthetic());
    }
}
