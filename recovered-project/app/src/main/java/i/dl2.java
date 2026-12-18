package i;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dl2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f4518;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public j21 f4519;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f4520 = new ArrayList();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final bl2 f4521;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public j21 f4522;

    public dl2(ViewGroup viewGroup) {
        j21 j21Var = j21.f7521;
        this.f4522 = j21Var;
        this.f4519 = j21Var;
        Drawable background = viewGroup.getBackground();
        this.f4518 = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        bl2 bl2Var = new bl2(this, viewGroup.getContext(), viewGroup);
        this.f4521 = bl2Var;
        bl2Var.setWillNotDraw(true);
        le1 le1Var = new le1(this, 16);
        u53 u53Var = i63.f7043;
        z53.m10315(bl2Var, le1Var);
        i63.m6024(bl2Var, new cl2(this));
        viewGroup.addView(bl2Var, 0);
    }
}
