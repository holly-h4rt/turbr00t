package i;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o11 extends ArrayAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f10506;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f10507;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ r11 f10508;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList f10509;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o11(r11 r11Var, Context context, ArrayList arrayList, boolean z) {
        super(context, 0, arrayList);
        this.f10508 = r11Var;
        this.f10506 = 1;
        ArrayList arrayList2 = new ArrayList();
        this.f10509 = arrayList2;
        this.f10507 = z;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [i.q11, java.lang.Object] */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        q11 q11Var;
        View view2;
        Activity activity = this.f10508.f12653;
        p11 p11Var = (p11) getItem(i2);
        if (view == null) {
            View inflate = activity.getLayoutInflater().inflate(R.layout.import_link_row, viewGroup, false);
            ?? obj = new Object();
            obj.f11934 = inflate.findViewById(R.id.selection);
            obj.f11933 = (CheckBox) inflate.findViewById(R.id.checkbox);
            obj.f11935 = (ETextView) inflate.findViewById(R.id.url);
            obj.f11932 = (ETextView) inflate.findViewById(R.id.file_name);
            inflate.setTag(obj);
            view2 = inflate;
            q11Var = obj;
        } else {
            q11 q11Var2 = (q11) view.getTag();
            view2 = view;
            q11Var = q11Var2;
        }
        q11Var.f11934.setOnClickListener(new r60(14, p11Var, q11Var));
        q11Var.f11933.setChecked(p11Var.f11446);
        q11Var.f11935.setText(this.f10507 ? activity.getString(R.string.this_is_secure_url) : p11Var.f11445);
        q11Var.f11932.setTextWithVisibility(p11Var.f11444);
        return view2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList m7622() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < getCount(); i2++) {
            if (((p11) getItem(i2)).f11446) {
                arrayList.add((p11) getItem(i2));
            }
        }
        return arrayList;
    }
}
