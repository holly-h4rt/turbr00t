package acr.browser.lightning.adapters;

import acr.browser.lightning.utils.Utils;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.y;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import i.n01;
import i.n2;
import i.zw1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ActionableAdapter<T extends n01> extends m {
    private final Drawable defaultIcon;
    private final TextView noRecord;
    private final List<T> originalValues;
    private final List<T> values;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ViewHolder extends y {
        public ETextView name;
        public CheckBox select;
        public ETextView subName;

        public ViewHolder(View view) {
            super(view);
            this.select = (CheckBox) view.findViewById(R.id.select);
            this.name = (ETextView) view.findViewById(R.id.name);
            this.subName = (ETextView) view.findViewById(R.id.subName);
            view.setOnClickListener(new n2(this, 0));
        }

        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition = getAdapterPosition();
            if (adapterPosition != -1) {
                ((n01) ActionableAdapter.this.values.get(adapterPosition)).setSelected(!r0.isSelected());
                ActionableAdapter.this.notifyItemChanged(adapterPosition);
            }
        }

        /* renamed from: ۦۖ۫ */
        public static /* synthetic */ void m1162(ViewHolder viewHolder, View view) {
            viewHolder.lambda$new$0(view);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ViewHolderIcon extends ActionableAdapter<T>.ViewHolder {
        public ImageView icon;

        public ViewHolderIcon(View view) {
            super(view);
            this.icon = (ImageView) view.findViewById(R.id.icon);
        }
    }

    public ActionableAdapter(TextView textView, List<T> list, Drawable drawable) {
        this.noRecord = textView;
        this.values = new ArrayList(list);
        this.originalValues = list;
        this.defaultIcon = drawable;
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemCount() {
        return this.values.size();
    }

    public int getSelectedCount() {
        Iterator<T> it = this.originalValues.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().isSelected()) {
                i2++;
            }
        }
        return i2;
    }

    public List<T> getSelectedItems() {
        ArrayList arrayList = new ArrayList(this.originalValues.size());
        for (T t : this.originalValues) {
            if (t.isSelected()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.m
    public void onBindViewHolder(ActionableAdapter<T>.ViewHolder viewHolder, int i2) {
        T t = this.values.get(i2);
        viewHolder.select.setCheckedProgrammatically(t.isSelected());
        viewHolder.name.setText(t.getName());
        viewHolder.subName.setTextWithVisibility(t.getSubName());
        if (viewHolder instanceof ViewHolderIcon) {
            ImageView imageView = ((ViewHolderIcon) viewHolder).icon;
            if (t.getIconBitmap() != null) {
                imageView.setImageBitmap(t.getIconBitmap());
            } else {
                imageView.setImageDrawable(t.getIconDrawable() != null ? t.getIconDrawable() : this.defaultIcon);
            }
        }
    }

    @Override // androidx.recyclerview.widget.m
    public ActionableAdapter<T>.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return this.defaultIcon != null ? new ViewHolderIcon(zw1.m10442(viewGroup, R.layout.actionable_icon_row_name, viewGroup, false)) : new ViewHolder(zw1.m10442(viewGroup, R.layout.actionable_row_name, viewGroup, false));
    }

    public void search(String str) {
        int size = this.values.size();
        this.values.clear();
        if (size > 0) {
            notifyItemRangeRemoved(0, size);
        }
        if (TextUtils.isEmpty(str)) {
            this.values.addAll(this.originalValues);
        } else {
            Pattern searchPattern = Utils.searchPattern(str);
            ArrayList arrayList = new ArrayList(this.originalValues.size());
            for (T t : this.originalValues) {
                if (t.isMatch(searchPattern)) {
                    arrayList.add(t);
                }
            }
            this.values.addAll(arrayList);
            arrayList.clear();
        }
        if (!this.values.isEmpty()) {
            notifyItemRangeInserted(0, this.values.size());
        }
        this.noRecord.setVisibility(this.values.isEmpty() ? 0 : 8);
    }

    public void selectAll(boolean z) {
        Iterator<T> it = this.values.iterator();
        while (it.hasNext()) {
            it.next().setSelected(z);
        }
        notifyDataSetChanged();
    }
}
