package i;

import com.arthenica.ffmpegkit.FFmpegKitConfig;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ci0 extends LinkedHashMap {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3734;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ci0(int i2, float f, boolean z, int i3) {
        super(i2, f, z);
        this.f3734 = i3;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        int i2 = this.f3734;
        int size = size();
        if (i2 != 0) {
            if (i2 != 1) {
                if (size <= 256) {
                    return false;
                }
            } else {
                if (size <= 50) {
                    return false;
                }
                bj0 bj0Var = (bj0) entry.getValue();
                int i3 = bj0Var.f3295 - 1;
                bj0Var.f3295 = i3;
                if (i3 == 0) {
                    bj0Var.f3298.close();
                }
            }
        } else if (size <= FFmpegKitConfig.f1784) {
            return false;
        }
        return true;
    }
}
