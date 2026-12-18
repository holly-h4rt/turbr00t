package acr.browser.lightning.view;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.rengwuxian.materialedittext.EImageView;
import com.turbr00t.idm.R;
import i.n2;
import i.t8;
import i.zw1;
import idm.internet.download.manager.AppSettingInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SettingsSearchAdapter extends androidx.recyclerview.widget.m {
    private final boolean darkTheme;
    private final OnItemClickListener listener;
    private final TextView noRecord;
    private final List<AppSettingInfo> originalValues;
    private final List<AppSettingInfo> values;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void onItemClick(int i2, AppSettingInfo appSettingInfo);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ViewHolder extends androidx.recyclerview.widget.y {
        public TextView desc;
        public TextView group;
        public EImageView icon;
        public TextView title;

        public ViewHolder(View view) {
            super(view);
            this.icon = (EImageView) view.findViewById(R.id.icon);
            this.group = (TextView) view.findViewById(R.id.group);
            this.title = (TextView) view.findViewById(R.id.title);
            this.desc = (TextView) view.findViewById(R.id.desc);
            if (SettingsSearchAdapter.this.listener != null) {
                view.setOnClickListener(new n2(this, 22));
            }
        }

        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition = getAdapterPosition();
            SettingsSearchAdapter.this.listener.onItemClick(adapterPosition, (AppSettingInfo) SettingsSearchAdapter.this.values.get(adapterPosition));
        }

        /* renamed from: ۦۖ۫ */
        public static /* synthetic */ void m2100(ViewHolder viewHolder, View view) {
            viewHolder.lambda$new$0(view);
        }
    }

    public SettingsSearchAdapter(TextView textView, List<AppSettingInfo> list, boolean z, OnItemClickListener onItemClickListener) {
        this.noRecord = textView;
        this.values = new ArrayList(list);
        this.originalValues = list;
        this.darkTheme = z;
        this.listener = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemCount() {
        return this.values.size();
    }

    @Override // androidx.recyclerview.widget.m
    public void onBindViewHolder(ViewHolder viewHolder, int i2) {
        EImageView eImageView;
        int m9244;
        AppSettingInfo appSettingInfo = this.values.get(i2);
        if (appSettingInfo.f17544) {
            eImageView = viewHolder.icon;
            m9244 = this.darkTheme ? R.drawable.ic_action_browser_small_dark : R.drawable.ic_action_browser_small_light;
        } else {
            eImageView = viewHolder.icon;
            m9244 = t8.m9244(t8.m9241(eImageView.getContext()), this.darkTheme);
        }
        eImageView.setImageResource(m9244);
        setTextWithVisibility(viewHolder.group, appSettingInfo.f17545);
        setTextWithVisibility(viewHolder.title, appSettingInfo.f17548);
        setTextWithVisibility(viewHolder.desc, appSettingInfo.f17549);
    }

    @Override // androidx.recyclerview.widget.m
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new ViewHolder(zw1.m10442(viewGroup, R.layout.row_settings_search, viewGroup, false));
    }

    public void search(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int size = this.values.size();
        this.values.clear();
        if (size > 0) {
            notifyItemRangeRemoved(0, size);
        }
        if (TextUtils.isEmpty(str)) {
            this.values.addAll(this.originalValues);
        } else {
            Locale locale = this.noRecord.getResources().getConfiguration().locale;
            String lowerCase = str.toLowerCase(Locale.ENGLISH);
            String lowerCase2 = str.toLowerCase(locale);
            ArrayList arrayList = new ArrayList(this.originalValues.size());
            for (AppSettingInfo appSettingInfo : this.originalValues) {
                String str9 = appSettingInfo.f17548;
                if ((str9 != null && str9.toLowerCase(locale).contains(lowerCase2)) || (((str2 = appSettingInfo.f17552) != null && str2.toLowerCase(Locale.ENGLISH).contains(lowerCase)) || (((str3 = appSettingInfo.f17549) != null && str3.toLowerCase(locale).contains(lowerCase2)) || (((str4 = appSettingInfo.f17553) != null && str4.toLowerCase(Locale.ENGLISH).contains(lowerCase)) || (((str5 = appSettingInfo.f17545) != null && str5.toLowerCase(locale).contains(lowerCase2)) || (((str6 = appSettingInfo.f17547) != null && str6.toLowerCase(Locale.ENGLISH).contains(lowerCase)) || (((str7 = appSettingInfo.f17551) != null && str7.toLowerCase(locale).contains(lowerCase2)) || ((str8 = appSettingInfo.O) != null && str8.toLowerCase(Locale.ENGLISH).contains(lowerCase))))))))) {
                    arrayList.add(appSettingInfo);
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

    public void setTextWithVisibility(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        if (textView.getVisibility() != i2) {
            textView.setVisibility(i2);
        }
    }
}
