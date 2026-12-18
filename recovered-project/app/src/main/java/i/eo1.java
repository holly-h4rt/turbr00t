package i;

import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eo1 implements Comparator {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final eo1 f5163 = new eo1(0);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final eo1 f5164 = new eo1(1);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5165;

    public /* synthetic */ eo1(int i2) {
        this.f5165 = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = this.f5165;
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return i2 != 0 ? comparable2.compareTo(comparable) : comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return this.f5165 != 0 ? f5163 : f5164;
    }
}
