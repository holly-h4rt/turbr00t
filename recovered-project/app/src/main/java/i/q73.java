package i;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q73 implements y1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12079;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ p7 f12080;

    public /* synthetic */ q73(p7 p7Var, int i2) {
        this.f12079 = i2;
        this.f12080 = p7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0014, code lost:
    
        if (r1.f1696 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0020, code lost:
    
        r1.m2596(r2, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if (r1.f1696 != false) goto L9;
     */
    @Override // i.y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean perform(View view, q1 q1Var) {
        int i2;
        ViewPager2 viewPager2;
        int i3 = this.f12079;
        p7 p7Var = this.f12080;
        int currentItem = ((ViewPager2) view).getCurrentItem();
        if (i3 != 0) {
            i2 = currentItem - 1;
            viewPager2 = (ViewPager2) p7Var.f11545;
        } else {
            i2 = currentItem + 1;
            viewPager2 = (ViewPager2) p7Var.f11545;
        }
        return true;
    }
}
