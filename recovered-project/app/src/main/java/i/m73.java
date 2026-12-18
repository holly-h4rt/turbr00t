package i;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m73 extends p73 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f9462;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9463;

    public m73() {
        this.f9463 = 2;
        this.f9462 = new ArrayList(3);
    }

    public /* synthetic */ m73(ViewPager2 viewPager2, int i2) {
        this.f9463 = i2;
        this.f9462 = viewPager2;
    }

    @Override // i.p73
    public void onPageScrollStateChanged(int i2) {
        int i3 = this.f9463;
        Object obj = this.f9462;
        if (i3 == 0) {
            if (i2 == 0) {
                ((ViewPager2) obj).m2593();
            }
        } else if (i3 == 2) {
            try {
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((p73) it.next()).onPageScrollStateChanged(i2);
                }
            } catch (ConcurrentModificationException e) {
                ab2.m3400("Adding and removing callbacks during dispatch to callbacks is not supported", e);
            }
        }
    }

    @Override // i.p73
    public void onPageScrolled(int i2, float f, int i3) {
        if (this.f9463 == 2) {
            try {
                Iterator it = ((ArrayList) this.f9462).iterator();
                while (it.hasNext()) {
                    ((p73) it.next()).onPageScrolled(i2, f, i3);
                }
            } catch (ConcurrentModificationException e) {
                ab2.m3400("Adding and removing callbacks during dispatch to callbacks is not supported", e);
            }
        }
    }

    @Override // i.p73
    public final void onPageSelected(int i2) {
        int i3 = this.f9463;
        Object obj = this.f9462;
        if (i3 == 0) {
            ViewPager2 viewPager2 = (ViewPager2) obj;
            if (viewPager2.f1693 != i2) {
                viewPager2.f1693 = i2;
                viewPager2.f1695.m8108();
                return;
            }
            return;
        }
        if (i3 == 1) {
            ViewPager2 viewPager22 = (ViewPager2) obj;
            viewPager22.clearFocus();
            if (viewPager22.hasFocus()) {
                viewPager22.f1700.requestFocus(2);
                return;
            }
            return;
        }
        try {
            Iterator it = ((ArrayList) obj).iterator();
            while (it.hasNext()) {
                ((p73) it.next()).onPageSelected(i2);
            }
        } catch (ConcurrentModificationException e) {
            ab2.m3400("Adding and removing callbacks during dispatch to callbacks is not supported", e);
        }
    }
}
