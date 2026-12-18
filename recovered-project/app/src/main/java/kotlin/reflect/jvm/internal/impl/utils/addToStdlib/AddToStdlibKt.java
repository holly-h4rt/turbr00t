package kotlin.reflect.jvm.internal.impl.utils.addToStdlib;

import i.lq0;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class AddToStdlibKt {
    private static final ConcurrentHashMap<lq0, Object> constantMap = new ConcurrentHashMap<>();

    public static final Void shouldNotBeCalled(String str) {
        str.getClass();
        throw new IllegalStateException(str.toString());
    }

    public static /* synthetic */ Void shouldNotBeCalled$default(String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "should not be called";
        }
        return shouldNotBeCalled(str);
    }
}
