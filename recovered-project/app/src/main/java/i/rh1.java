package i;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.turbr00t.idm.R;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rh1 extends ArrayAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f12922;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Integer f12923;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f12924;

    public rh1(Context context, Integer num, List list, int i2) {
        super(context, 0, list);
        this.f12923 = num;
        this.f12922 = context;
        this.f12924 = i2;
    }

    public rh1(Context context, Integer num, String[] strArr) {
        super(context, 0, strArr);
        this.f12923 = num;
        this.f12922 = context;
        this.f12924 = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, i.ph1] */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        ph1 ph1Var;
        String str = (String) getItem(i2);
        if (view == null) {
            int i3 = this.f12924;
            View inflate = LayoutInflater.from(this.f12922).inflate(i3 > 1 ? R.layout.simple_row_multiline : R.layout.simple_row, (ViewGroup) null, false);
            ?? obj = new Object();
            TextView textView = (TextView) inflate.findViewById(R.id.text1);
            obj.f11699 = textView;
            if (i3 > 1) {
                textView.setSingleLine(false);
                obj.f11699.setMaxLines(i3);
                obj.f11699.setEllipsize(TextUtils.TruncateAt.END);
            }
            Integer num = this.f12923;
            if (num != null) {
                obj.f11699.setTextColor(num.intValue());
            }
            inflate.setTag(obj);
            view = inflate;
            ph1Var = obj;
        } else {
            ph1Var = (ph1) view.getTag();
        }
        ph1Var.f11699.setText(str);
        return view;
    }
}
