package i;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class k73 extends DataSetObserver {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ViewPager f8258;

    public k73(ViewPager viewPager) {
        this.f8258 = viewPager;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        this.f8258.dataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f8258.dataSetChanged();
    }
}
