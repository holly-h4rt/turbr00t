package i;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bl2 extends View {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ViewGroup f3320;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ dl2 f3321;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl2(dl2 dl2Var, Context context, ViewGroup viewGroup) {
        super(context);
        this.f3321 = dl2Var;
        this.f3320 = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        dl2 dl2Var = this.f3321;
        ArrayList arrayList = dl2Var.f4520;
        Drawable background = this.f3320.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        if (dl2Var.f4518 != color) {
            dl2Var.f4518 = color;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((nz1) arrayList.get(size)).m7619(color);
            }
        }
    }
}
