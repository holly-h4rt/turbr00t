package i;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ec2 implements gc2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ScrollFeedbackProvider f4994;

    public ec2(NestedScrollView nestedScrollView) {
        this.f4994 = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // i.gc2
    public final void onScrollLimit(int i2, int i3, int i4, boolean z) {
        this.f4994.onScrollLimit(i2, i3, i4, z);
    }

    @Override // i.gc2
    public final void onScrollProgress(int i2, int i3, int i4, int i5) {
        this.f4994.onScrollProgress(i2, i3, i4, i5);
    }
}
