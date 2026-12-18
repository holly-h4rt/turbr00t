package i;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vl2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f15313;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f15314;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public ul2 f15315;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ed1 f15316 = new ed1(this, 24);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final LinkedList f15317 = new LinkedList();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Activity f15318;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f15319;

    public vl2(Activity activity) {
        this.f15318 = activity;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9720() {
        ed1 ed1Var = this.f15316;
        try {
            tl2 tl2Var = (tl2) this.f15317.remove();
            Activity activity = this.f15318;
            int i2 = yl2.f16828;
            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
            viewGroup.addView(new yl2(activity, viewGroup, (ViewGroup) viewGroup.findViewById(R.id.content), tl2Var, ed1Var), new ViewGroup.LayoutParams(-1, -1));
        } catch (NoSuchElementException unused) {
            ul2 ul2Var = this.f15315;
            if (ul2Var != null) {
                ul2Var.mo5795();
            }
        }
    }
}
