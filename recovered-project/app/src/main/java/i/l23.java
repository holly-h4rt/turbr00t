package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l23 extends BaseAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final LayoutInflater f8775;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f8776;

    public l23(BrowserActivity browserActivity, ArrayList arrayList) {
        this.f8775 = LayoutInflater.from(browserActivity);
        this.f8776 = arrayList;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f8776.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return (k23) this.f8776.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i2) {
        return ((k23) this.f8776.get(i2)).f8141 != 1 ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View view2;
        k23 k23Var = (k23) this.f8776.get(i2);
        int i3 = k23Var.f8141;
        char c = k23Var.f8139;
        CharSequence charSequence = k23Var.f8142;
        CharSequence charSequence2 = k23Var.f8140;
        LayoutInflater layoutInflater = this.f8775;
        View view3 = view;
        if (i3 == 1) {
            TextView textView = view instanceof TextView ? (TextView) view : (TextView) layoutInflater.inflate(R.layout.userscript_menu_header, viewGroup, false);
            textView.setText(charSequence2);
            view2 = textView;
        } else {
            if (view == null) {
                view3 = layoutInflater.inflate(R.layout.userscript_menu_row, viewGroup, false);
            }
            ((TextView) view3.findViewById(R.id.userscript_menu_name)).setText(charSequence2);
            TextView textView2 = (TextView) view3.findViewById(R.id.userscript_menu_title);
            textView2.setText(charSequence);
            textView2.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
            TextView textView3 = (TextView) view3.findViewById(R.id.userscript_menu_key);
            textView3.setText(c == 0 ? null : String.valueOf(c).toUpperCase(Locale.ROOT));
            textView3.setVisibility(c == 0 ? 8 : 0);
            view2 = view3;
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i2) {
        return ((k23) this.f8776.get(i2)).f8141 != 1;
    }
}
