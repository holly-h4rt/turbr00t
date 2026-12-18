package i;

import com.google.android.material.color.utilities.DynamicColor;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.Hct;
import com.google.android.material.color.utilities.TemperatureCache;
import com.google.android.material.color.utilities.TonalPalette;
import java.util.function.Function;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vd0 implements Function {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f15173;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15174;

    public /* synthetic */ vd0(Object obj, int i2) {
        this.f15174 = i2;
        this.f15173 = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        TonalPalette lambda$fromArgb$0;
        Double lambda$fromArgb$1;
        int i2 = this.f15174;
        Object obj2 = this.f15173;
        if (i2 == 0) {
            lambda$fromArgb$0 = DynamicColor.lambda$fromArgb$0((TonalPalette) obj2, (DynamicScheme) obj);
            return lambda$fromArgb$0;
        }
        if (i2 == 1) {
            lambda$fromArgb$1 = DynamicColor.lambda$fromArgb$1((Hct) obj2, (DynamicScheme) obj);
            return lambda$fromArgb$1;
        }
        if (i2 == 2) {
            return ((Class) obj2).cast((Node) obj);
        }
        if (i2 != 3) {
            return TemperatureCache.m3011((TemperatureCache) obj2, (Hct) obj);
        }
        return new ry1((ProfileBoundaryInterface) obj2);
    }
}
