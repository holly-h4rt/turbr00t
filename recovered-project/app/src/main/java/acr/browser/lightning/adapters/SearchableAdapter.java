package acr.browser.lightning.adapters;

import acr.browser.lightning.utils.Utils;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.y;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import i.d43;
import i.m01;
import i.n01;
import i.n2;
import i.zw1;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchableAdapter<T extends n01> extends m {
    private final Bitmap defaultIcon;
    private m01 listener;
    private final TextView noRecord;
    private final List<T> originalValues;
    private final boolean showSelectionState;
    private final boolean supportsIcon;
    private final List<T> values;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ViewHolder extends y {
        public ETextView name;
        public ETextView serial;
        public ETextView subName;

        public ViewHolder(View view) {
            super(view);
            this.serial = (ETextView) view.findViewById(R.id.serial);
            this.name = (ETextView) view.findViewById(R.id.name);
            this.subName = (ETextView) view.findViewById(R.id.subName);
            view.setOnClickListener(new n2(this, 20));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition;
            if (SearchableAdapter.this.listener == null || (adapterPosition = getAdapterPosition()) == -1) {
                return;
            }
            n01 n01Var = (n01) SearchableAdapter.this.values.get(adapterPosition);
            SearchableAdapter.this.listener.mo1158(adapterPosition, SearchableAdapter.this.originalValues.indexOf(n01Var), n01Var);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ViewHolderIcon extends SearchableAdapter<T>.ViewHolder {
        public ImageView icon;

        public ViewHolderIcon(View view) {
            super(view);
            this.icon = (ImageView) view.findViewById(R.id.icon);
        }
    }

    public SearchableAdapter(TextView textView, boolean z, Bitmap bitmap, List<T> list) {
        this(textView, z, bitmap, list, false);
    }

    public SearchableAdapter(TextView textView, boolean z, Bitmap bitmap, List<T> list, boolean z2) {
        this.noRecord = textView;
        this.supportsIcon = z;
        this.values = new ArrayList(list);
        this.defaultIcon = bitmap;
        this.originalValues = list;
        this.showSelectionState = z2;
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemCount() {
        return this.values.size();
    }

    @Override // androidx.recyclerview.widget.m
    public void onBindViewHolder(SearchableAdapter<T>.ViewHolder viewHolder, int i2) {
        T t = this.values.get(i2);
        viewHolder.serial.setText(TextUtils.concat(String.valueOf(i2 + 1), "."));
        viewHolder.name.setText((this.showSelectionState && t.isSelected()) ? d43.m4327(TextUtils.concat("[x] ", t.getName())) : t.getName());
        viewHolder.subName.setTextWithVisibility(t.getSubName());
        if (viewHolder instanceof ViewHolderIcon) {
            ImageView imageView = ((ViewHolderIcon) viewHolder).icon;
            Bitmap iconBitmap = t.getIconBitmap();
            if (iconBitmap != null) {
                imageView.setImageBitmap(iconBitmap);
            } else if (t.getIconDrawable() != null) {
                imageView.setImageDrawable(t.getIconDrawable());
            } else {
                imageView.setImageBitmap(this.defaultIcon);
            }
        }
    }

    @Override // androidx.recyclerview.widget.m
    public SearchableAdapter<T>.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return this.supportsIcon ? new ViewHolderIcon(zw1.m10442(viewGroup, R.layout.row_icon_name, viewGroup, false)) : new ViewHolder(zw1.m10442(viewGroup, R.layout.row_name, viewGroup, false));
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
        if (this.values.size() > 0) {
            notifyItemRangeInserted(0, this.values.size());
        }
        this.noRecord.setVisibility(this.values.size() != 0 ? 8 : 0);
    }

    public void setListener(m01 m01Var) {
        this.listener = m01Var;
    }
}
