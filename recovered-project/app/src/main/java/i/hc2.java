package i;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hc2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final gc2 f6587;

    public hc2(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f6587 = new ec2(nestedScrollView);
        } else {
            this.f6587 = new fc2(0);
        }
    }
}
