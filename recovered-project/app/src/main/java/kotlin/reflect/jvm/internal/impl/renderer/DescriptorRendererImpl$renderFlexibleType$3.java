package kotlin.reflect.jvm.internal.impl.renderer;

import i.mq0;
import i.vq0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class DescriptorRendererImpl$renderFlexibleType$3 extends vq0 implements mq0 {
    public DescriptorRendererImpl$renderFlexibleType$3(Object obj) {
        super(obj, "escape", 1, "escape(Ljava/lang/String;)Ljava/lang/String;", 0, DescriptorRendererImpl.class);
    }

    @Override // i.mq0
    public final String invoke(String str) {
        String escape;
        str.getClass();
        escape = ((DescriptorRendererImpl) this.receiver).escape(str);
        return escape;
    }
}
