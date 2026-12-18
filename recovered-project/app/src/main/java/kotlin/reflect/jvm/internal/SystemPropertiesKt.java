package kotlin.reflect.jvm.internal;

import i.a62;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"useK1Implementation", "", "getUseK1Implementation", "()Z", "loadMetadataDirectly", "getLoadMetadataDirectly", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SystemPropertiesKt {
    private static final boolean loadMetadataDirectly;
    private static final boolean useK1Implementation;

    static {
        Object a62Var;
        Object a62Var2;
        try {
            a62Var = System.getProperty("kotlin.reflect.jvm.useK1Implementation");
        } catch (Throwable th) {
            a62Var = new a62(th);
        }
        if (a62Var instanceof a62) {
            a62Var = null;
        }
        String str = (String) a62Var;
        boolean z = false;
        useK1Implementation = str != null && Boolean.parseBoolean(str);
        try {
            a62Var2 = System.getProperty("kotlin.reflect.jvm.loadMetadataDirectly");
        } catch (Throwable th2) {
            a62Var2 = new a62(th2);
        }
        String str2 = (String) (a62Var2 instanceof a62 ? null : a62Var2);
        if (str2 != null && Boolean.parseBoolean(str2)) {
            z = true;
        }
        loadMetadataDirectly = z;
    }

    public static final boolean getLoadMetadataDirectly() {
        return loadMetadataDirectly;
    }

    public static final boolean getUseK1Implementation() {
        return useK1Implementation;
    }
}
