package i;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class o9 implements tv2 {
    @Override // i.tv2
    /* renamed from: ۦۖۧ */
    public final Object mo3847(float f, Number number, Number number2) {
        int intValue = ((Integer) number).intValue();
        int i2 = intValue >> 24;
        int i3 = (intValue >> 16) & 255;
        int i4 = (intValue >> 8) & 255;
        int i5 = intValue & 255;
        int intValue2 = ((Integer) number2).intValue();
        return Integer.valueOf((i5 + ((int) (f * ((intValue2 & 255) - i5)))) | ((i2 + ((int) (((intValue2 >> 24) - i2) * f))) << 24) | ((i3 + ((int) ((((intValue2 >> 16) & 255) - i3) * f))) << 16) | ((i4 + ((int) ((((intValue2 >> 8) & 255) - i4) * f))) << 8));
    }
}
