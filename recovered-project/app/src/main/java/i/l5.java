package i;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.rengwuxian.materialedittext.EProgressBar;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MyTextView;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l5 extends ArrayAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8805 = 0;

    public /* synthetic */ l5(Context context, int i2, int i3, Object[] objArr) {
        super(context, i2, i3, objArr);
    }

    public /* synthetic */ l5(Context context, List list, int i2) {
        super(context, i2, list);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i2) {
        return this.f8805 != 0 ? super.getItemId(i2) : i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [i.vh2, java.lang.Object] */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        View view2;
        vh2 vh2Var;
        String str;
        if (this.f8805 != 1) {
            return super.getView(i2, view, viewGroup);
        }
        uh2 uh2Var = (uh2) getItem(i2);
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(R.layout.stat_row, (ViewGroup) null, false);
            ?? obj = new Object();
            obj.f15258 = (MyTextView) inflate.findViewById(R.id.title);
            obj.f15257 = (MyTextView) inflate.findViewById(R.id.path);
            obj.f15259 = (EProgressBar) inflate.findViewById(R.id.progress);
            obj.f15256 = (MyTextView) inflate.findViewById(R.id.details);
            inflate.setTag(obj);
            view2 = inflate;
            vh2Var = obj;
        } else {
            view2 = view;
            vh2Var = (vh2) view.getTag();
        }
        vh2Var.f15258.setText(Html.fromHtml(uh2Var.f14705 + " (<b>" + uh2Var.f14700 + "% " + getContext().getString(R.string.free) + "</b>)"));
        MyTextView myTextView = vh2Var.f15257;
        StringBuilder sb = new StringBuilder();
        sb.append(uh2Var.f14704);
        if (d43.m4749(uh2Var.m9492())) {
            str = "";
        } else {
            str = " (<b>FS: " + uh2Var.m9492() + "</b>)";
        }
        sb.append(str);
        myTextView.setText(Html.fromHtml(sb.toString()));
        vh2Var.f15259.setProgress(uh2Var.f14699);
        vh2Var.f15256.setText(getContext().getString(R.string.storage_details, d43.m4673(uh2Var.f14707, null, 1, false, false), d43.m4673(uh2Var.f14708, null, 1, false, false), d43.m4673(uh2Var.f14706, null, 1, false, false)));
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        if (this.f8805 != 0) {
            return super.hasStableIds();
        }
        return true;
    }
}
