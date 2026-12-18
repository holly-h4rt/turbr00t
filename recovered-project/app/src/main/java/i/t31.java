package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class t31 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Integer f13789;

    static {
        Integer num;
        Object obj;
        Integer num2 = null;
        try {
            obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Throwable unused) {
        }
        if (obj instanceof Integer) {
            num = (Integer) obj;
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f13789 = num2;
        }
        num = null;
        if (num != null) {
            num2 = num;
        }
        f13789 = num2;
    }
}
