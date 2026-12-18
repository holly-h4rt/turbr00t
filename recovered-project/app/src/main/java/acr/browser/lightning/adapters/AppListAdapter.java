package acr.browser.lightning.adapters;

import acr.browser.lightning.utils.App;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.y;
import com.aspsine.multithreaddownload.StringPair;
import com.turbr00t.idm.R;
import i.n2;
import i.zw1;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AppListAdapter extends m {
    private final TextView noRecord;
    private final List<App> originalValues;
    private String selectedClassName;
    private String selectedPackageName;
    private final List<App> values;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ViewHolder extends y {
        public ImageView icon;
        public TextView name;
        public TextView packageName;
        public RadioButton selection;

        public ViewHolder(View view) {
            super(view);
            this.icon = (ImageView) view.findViewById(R.id.icon);
            this.name = (TextView) view.findViewById(R.id.name);
            this.packageName = (TextView) view.findViewById(R.id.packageName);
            this.selection = (RadioButton) view.findViewById(R.id.selection);
            view.setOnClickListener(new n2(this, 1));
        }

        public /* synthetic */ void lambda$new$0(View view) {
            int i2;
            int adapterPosition = getAdapterPosition();
            if (adapterPosition != -1) {
                App app = (App) AppListAdapter.this.values.get(adapterPosition);
                if (app.getPackageName().equals(AppListAdapter.this.selectedPackageName)) {
                    return;
                }
                if (!TextUtils.isEmpty(AppListAdapter.this.selectedPackageName)) {
                    i2 = 0;
                    while (i2 < AppListAdapter.this.values.size()) {
                        if (((App) AppListAdapter.this.values.get(i2)).getPackageName().equals(AppListAdapter.this.selectedPackageName)) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                i2 = -1;
                AppListAdapter.this.selectedPackageName = app.getPackageName();
                AppListAdapter.this.selectedClassName = app.getClassName();
                if (i2 != -1) {
                    AppListAdapter.this.notifyItemChanged(i2);
                }
                AppListAdapter.this.notifyItemChanged(adapterPosition);
            }
        }

        /* renamed from: ۦۖ۫ */
        public static /* synthetic */ void m1167(ViewHolder viewHolder, View view) {
            viewHolder.lambda$new$0(view);
        }
    }

    public AppListAdapter(TextView textView, List<App> list, String str) {
        this.noRecord = textView;
        this.values = new ArrayList(list);
        this.originalValues = list;
        if (TextUtils.isEmpty(str) || !str.contains("`~>")) {
            this.selectedPackageName = str;
            return;
        }
        String[] split = str.split("\\Q`~>\\E");
        this.selectedPackageName = split[0];
        this.selectedClassName = split[1];
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemCount() {
        return this.values.size();
    }

    public StringPair getSelectedPackageAndClassName() {
        return new StringPair(this.selectedPackageName, this.selectedClassName);
    }

    public String getSelectedPackageName() {
        return this.selectedPackageName;
    }

    @Override // androidx.recyclerview.widget.m
    public void onBindViewHolder(ViewHolder viewHolder, int i2) {
        App app = this.values.get(i2);
        viewHolder.icon.setImageDrawable(app.getIcon());
        viewHolder.name.setText(app.getAppName());
        viewHolder.packageName.setText(app.getPackageName());
        viewHolder.selection.setChecked(app.getPackageName().equals(this.selectedPackageName));
    }

    @Override // androidx.recyclerview.widget.m
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new ViewHolder(zw1.m10442(viewGroup, R.layout.row_app, viewGroup, false));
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
            Locale locale = this.noRecord.getResources().getConfiguration().locale;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            String lowerCase2 = str.toLowerCase(locale);
            ArrayList arrayList = new ArrayList(this.originalValues.size());
            for (App app : this.originalValues) {
                if ((app.getAppName() != null && app.getAppName().toLowerCase(locale).contains(lowerCase2)) || (app.getPackageName() != null && app.getPackageName().toLowerCase(Locale.ROOT).contains(lowerCase))) {
                    arrayList.add(app);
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
}
