package i;

import android.text.TextUtils;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class y3 implements Predicate {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16520;

    public /* synthetic */ y3(int i2) {
        this.f16520 = i2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f16520;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? ((Map) obj).isEmpty() : TextUtils.isEmpty((String) obj) : new lx0((String) obj).m7005() : ((WebsiteSettingsInfo) obj).getAdblock() == 0;
    }
}
