package i;

import android.view.View;
import android.widget.AdapterView;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gd1 implements AdapterView.OnItemClickListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ hd1 f6104;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ mg1 f6105;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f6106;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ View f6107;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f6108;

    public gd1(hd1 hd1Var, mg1 mg1Var, mi1 mi1Var, StringBuilder sb, View view) {
        this.f6104 = hd1Var;
        this.f6105 = mg1Var;
        this.f6106 = mi1Var;
        this.f6108 = sb;
        this.f6107 = view;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        g60 g60Var;
        String string;
        MainActivity mainActivity = this.f6104.f6590;
        mg1 mg1Var = this.f6105;
        lg1 lg1Var = (lg1) mg1Var.getItem(i2);
        boolean z = lg1Var.f8975;
        String str = lg1Var.f8974;
        mi1 mi1Var = this.f6106;
        if (z) {
            lg1Var.f8972 = !lg1Var.f8972;
            CheckBox checkBox = (CheckBox) view.findViewById(R.id.selection);
            if (checkBox != null) {
                checkBox.setChecked(lg1Var.f8972);
            } else {
                mg1Var.notifyDataSetChanged();
            }
            int i3 = 0;
            for (int i4 = 0; i4 < mg1Var.getCount(); i4++) {
                lg1 lg1Var2 = (lg1) mg1Var.getItem(i4);
                if (lg1Var2.f8975 && lg1Var2.f8972) {
                    i3++;
                }
            }
            if (i3 > 1) {
                mi1Var.m7277(mainActivity.getString(R.string.add));
                string = mainActivity.getString(R.string.start);
            } else {
                if (!d43.m4729()) {
                    mi1Var.m7277(null);
                }
                string = mainActivity.getString(R.string.select);
            }
            mi1Var.m7278(string);
            return;
        }
        if (!d43.m4729()) {
            mi1Var.m7277(null);
        }
        mi1Var.m7278(mainActivity.getString(R.string.select));
        boolean equals = str.equals("../");
        View view2 = this.f6107;
        StringBuilder sb = this.f6108;
        if (!equals) {
            if (!sb.toString().endsWith("/")) {
                sb.append("/");
            }
            sb.append(str);
            g60Var = new g60(mainActivity, sb, false, view2, mg1Var);
        } else {
            if (sb.lastIndexOf("/") == -1) {
                return;
            }
            String sb2 = sb.toString();
            sb.setLength(0);
            sb.append(sb2.substring(0, sb2.lastIndexOf(47)));
            if (sb.length() == 0) {
                sb.append("/");
            }
            g60Var = new g60(mainActivity, sb, true, view2, mg1Var);
        }
        g60Var.execute();
    }
}
