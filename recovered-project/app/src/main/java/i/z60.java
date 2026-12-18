package i;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z60 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final EnumSet f17160 = EnumSet.of(b70.AUTH, b70.AUTH_INT);

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        c70 c70Var = (c70) obj;
        c70 c70Var2 = (c70) obj2;
        byte[] bArr = d70.f4242;
        String str = c70Var2.f3586;
        int i2 = (!d70.m4766(str) || c70Var2.f3584.isEmpty()) ? -1 : 0;
        String str2 = c70Var.f3586;
        int i3 = i2 - ((!d70.m4766(str2) || c70Var.f3584.isEmpty()) ? -1 : 0);
        if (i3 == 0) {
            i3 = ((str.equals("SHA-256") || str.equals("SHA-256-sess")) ? 0 : -1) - ((str2.equals("SHA-256") || str2.equals("SHA-256-sess")) ? 0 : -1);
        }
        return i3 == 0 ? m10331(c70Var2) - m10331(c70Var) : i3;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m10331(c70 c70Var) {
        Set set = c70Var.f3584;
        if (set.containsAll(this.f17160)) {
            return 0;
        }
        if (set.contains(b70.AUTH)) {
            return -1;
        }
        if (set.contains(b70.UNSPECIFIED_RFC2069_COMPATIBLE)) {
            return -2;
        }
        return set.contains(b70.AUTH_INT) ? -3 : -4;
    }
}
