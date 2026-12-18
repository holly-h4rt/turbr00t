package i;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ln1 extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Activity f9057;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f9058;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final List f9059;

    public ln1(Activity activity, boolean z, List list) {
        this.f9057 = activity;
        this.f9058 = z;
        this.f9059 = list;
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f9059.size();
    }

    @Override // androidx.recyclerview.widget.m
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        kn1 kn1Var = (kn1) yVar;
        mn1 mn1Var = (mn1) this.f9059.get(i2);
        kn1Var.f8484.setImageResource(mn1Var.f9717);
        kn1Var.f8485.setText(mn1Var.f9716);
        kn1Var.f8486.setChecked(mn1Var.f9715);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.recyclerview.widget.y, i.kn1, java.lang.Object] */
    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        final int i3 = 0;
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_multi_post_url, viewGroup, false);
        final ?? yVar = new androidx.recyclerview.widget.y(inflate);
        EImageView eImageView = (EImageView) inflate.findViewById(R.id.icon);
        yVar.f8484 = eImageView;
        yVar.f8485 = (ETextView) inflate.findViewById(R.id.name);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.select);
        yVar.f8486 = checkBox;
        checkBox.setOnCheckedChangeListener(new a5(4, this, yVar));
        yVar.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: i.jn1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ln1 f7936;

            {
                this.f7936 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                kn1 kn1Var = yVar;
                ln1 ln1Var = this.f7936;
                if (i4 == 0) {
                    int adapterPosition = kn1Var.getAdapterPosition();
                    ((mn1) ln1Var.f9059.get(adapterPosition)).f9715 = !r2.f9715;
                    ln1Var.notifyItemChanged(adapterPosition);
                    return;
                }
                mn1 mn1Var = (mn1) ln1Var.f9059.get(kn1Var.getAdapterPosition());
                Activity activity = ln1Var.f9057;
                String str = mn1Var.f9718;
                int i5 = mn1Var.f9714;
                idm.internet.download.manager.a.m10876(activity, false, str, "", "", "", null, null, i5 == 2, i5 == 1, null, false, ln1Var.f9058);
            }
        });
        final int i4 = 1;
        eImageView.setOnClickListener(new View.OnClickListener(this) { // from class: i.jn1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ln1 f7936;

            {
                this.f7936 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                kn1 kn1Var = yVar;
                ln1 ln1Var = this.f7936;
                if (i42 == 0) {
                    int adapterPosition = kn1Var.getAdapterPosition();
                    ((mn1) ln1Var.f9059.get(adapterPosition)).f9715 = !r2.f9715;
                    ln1Var.notifyItemChanged(adapterPosition);
                    return;
                }
                mn1 mn1Var = (mn1) ln1Var.f9059.get(kn1Var.getAdapterPosition());
                Activity activity = ln1Var.f9057;
                String str = mn1Var.f9718;
                int i5 = mn1Var.f9714;
                idm.internet.download.manager.a.m10876(activity, false, str, "", "", "", null, null, i5 == 2, i5 == 1, null, false, ln1Var.f9058);
            }
        });
        return yVar;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList m6776() {
        ArrayList arrayList = new ArrayList();
        for (mn1 mn1Var : this.f9059) {
            if (mn1Var.f9715) {
                arrayList.add(mn1Var.f9718);
            }
        }
        return arrayList;
    }
}
