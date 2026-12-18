package acr.browser.lightning.view;

import acr.browser.lightning.view.IText;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.turbr00t.idm.R;
import i.zw1;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ObjectMaterialDialogAdapter<T extends IText> extends BaseAdapter {
    private final List<T> values;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class ViewHolder {
        public TextView title;

        private ViewHolder() {
        }

        public /* synthetic */ ViewHolder(int i2) {
            this();
        }
    }

    public ObjectMaterialDialogAdapter(List<T> list) {
        this.values = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.values.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        return this.values.get(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        T t = this.values.get(i2);
        if (view == null) {
            view = zw1.m10442(viewGroup, R.layout.object_md_list_item, viewGroup, false);
            viewHolder = new ViewHolder(0);
            viewHolder.title = (TextView) view.findViewById(R.id.title);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.title.setText(t.getText(i2));
        return view;
    }
}
