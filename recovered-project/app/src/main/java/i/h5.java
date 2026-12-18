package i;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h5 implements AdapterView.OnItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6458 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f6459;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f6460;

    public h5(Context context, StringBuilder sb) {
        this.f6459 = sb;
        this.f6460 = context;
    }

    public h5(j5 j5Var, m5 m5Var) {
        this.f6460 = j5Var;
        this.f6459 = m5Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        int i3 = this.f6458;
        Object obj = this.f6460;
        Object obj2 = this.f6459;
        if (i3 != 0) {
            StringBuilder sb = (StringBuilder) obj2;
            sb.setLength(0);
            Context context = (Context) obj;
            sb.append(d43.m4567(context).m7905(context, i2));
            return;
        }
        j5 j5Var = (j5) obj;
        m5 m5Var = (m5) obj2;
        j5Var.f7589.onClick(m5Var.f9372, i2);
        if (j5Var.f7584) {
            return;
        }
        m5Var.f9372.dismiss();
    }
}
