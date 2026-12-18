package i;

import android.media.Ringtone;
import android.view.ViewGroup;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t62 extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f13837 = new ArrayList();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f13838 = -1;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Ringtone f13839;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9235(t62 t62Var, ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = t62Var.f13837;
        t62Var.m9236();
        if (z) {
            t62Var.f13838 = -1;
        }
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        t62Var.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f13837.size();
    }

    @Override // androidx.recyclerview.widget.m
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        s62 s62Var = (s62) yVar;
        s62Var.f13371.setText(((v62) this.f13837.get(i2)).f15028);
        s62Var.f13371.setChecked(this.f13838 == i2);
    }

    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new s62(this, zw1.m10442(viewGroup, R.layout.row_ringtone, viewGroup, false));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9236() {
        try {
            Ringtone ringtone = this.f13839;
            if (ringtone == null || !ringtone.isPlaying()) {
                return;
            }
            this.f13839.stop();
        } catch (Throwable unused) {
        }
    }
}
