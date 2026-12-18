package i;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i5 implements AdapterView.OnItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ AlertController$RecycleListView f7017;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ m5 f7018;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ j5 f7019;

    public i5(j5 j5Var, AlertController$RecycleListView alertController$RecycleListView, m5 m5Var) {
        this.f7019 = j5Var;
        this.f7017 = alertController$RecycleListView;
        this.f7018 = m5Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        j5 j5Var = this.f7019;
        boolean[] zArr = j5Var.f7586;
        AlertController$RecycleListView alertController$RecycleListView = this.f7017;
        if (zArr != null) {
            zArr[i2] = alertController$RecycleListView.isItemChecked(i2);
        }
        j5Var.f7588.onClick(this.f7018.f9372, i2, alertController$RecycleListView.isItemChecked(i2));
    }
}
