package i;

import android.database.DataSetObserver;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.PagerTitleStrip;
import androidx.viewpager.widget.ViewPager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class rt1 extends DataSetObserver implements i73, h73 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f13061;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PagerTitleStrip f13062;

    public rt1(PagerTitleStrip pagerTitleStrip) {
        this.f13062 = pagerTitleStrip;
    }

    @Override // i.h73
    public final void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        this.f13062.m2592(pagerAdapter, pagerAdapter2);
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        PagerTitleStrip pagerTitleStrip = this.f13062;
        pagerTitleStrip.m2591(pagerTitleStrip.f1667.getCurrentItem(), pagerTitleStrip.f1667.getAdapter());
        float f = pagerTitleStrip.f1665;
        if (f < 0.0f) {
            f = 0.0f;
        }
        pagerTitleStrip.mo2590(pagerTitleStrip.f1667.getCurrentItem(), f, true);
    }

    @Override // i.i73
    public final void onPageScrollStateChanged(int i2) {
        this.f13061 = i2;
    }

    @Override // i.i73
    public final void onPageScrolled(int i2, float f, int i3) {
        if (f > 0.5f) {
            i2++;
        }
        this.f13062.mo2590(i2, f, false);
    }

    @Override // i.i73
    public final void onPageSelected(int i2) {
        if (this.f13061 == 0) {
            PagerTitleStrip pagerTitleStrip = this.f13062;
            pagerTitleStrip.m2591(pagerTitleStrip.f1667.getCurrentItem(), pagerTitleStrip.f1667.getAdapter());
            float f = pagerTitleStrip.f1665;
            if (f < 0.0f) {
                f = 0.0f;
            }
            pagerTitleStrip.mo2590(pagerTitleStrip.f1667.getCurrentItem(), f, true);
        }
    }
}
