package i;

import java.io.File;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qj0 extends p71 implements mq0 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final qj0 f12333;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final qj0 f12334;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f12335;

    static {
        int i2 = 1;
        f12334 = new qj0(i2, 0);
        f12333 = new qj0(i2, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj0(int i2, int i3) {
        super(i2);
        this.f12335 = i3;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        String valueOf;
        if (this.f12335 == 0) {
            File file = (File) obj;
            file.getClass();
            String absolutePath = file.getCanonicalFile().getAbsolutePath();
            absolutePath.getClass();
            return new mf2(absolutePath);
        }
        Map.Entry entry = (Map.Entry) obj;
        entry.getClass();
        Object value = entry.getValue();
        if (value instanceof byte[]) {
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "[");
            int i2 = 0;
            for (byte b : (byte[]) value) {
                i2++;
                if (i2 > 1) {
                    sb.append((CharSequence) ", ");
                }
                sb.append((CharSequence) String.valueOf((int) b));
            }
            sb.append((CharSequence) "]");
            valueOf = sb.toString();
        } else {
            valueOf = String.valueOf(entry.getValue());
        }
        return zw1.m10438(new StringBuilder("  "), ((mx1) entry.getKey()).f9887, " = ", valueOf);
    }
}
