package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import i.mq0;
import i.vq0;
import java.io.InputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class BuiltInsLoaderImpl$createPackageFragmentProvider$1 extends vq0 implements mq0 {
    public BuiltInsLoaderImpl$createPackageFragmentProvider$1(Object obj) {
        super(obj, "loadResource", 1, "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0, BuiltInsResourceLoader.class);
    }

    @Override // i.mq0
    public final InputStream invoke(String str) {
        str.getClass();
        return ((BuiltInsResourceLoader) this.receiver).loadResource(str);
    }
}
