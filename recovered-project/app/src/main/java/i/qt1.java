package i;

import android.view.View;
import androidx.viewpager.widget.PagerTabStrip;
import androidx.viewpager.widget.ViewPager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class qt1 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12511;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PagerTabStrip f12512;

    public /* synthetic */ qt1(PagerTabStrip pagerTabStrip, int i2) {
        this.f12511 = i2;
        this.f12512 = pagerTabStrip;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f12511;
        ViewPager viewPager = this.f12512.f1667;
        viewPager.setCurrentItem(i2 != 0 ? viewPager.getCurrentItem() + 1 : viewPager.getCurrentItem() - 1);
    }
}
