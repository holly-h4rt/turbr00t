package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.rengwuxian.materialedittext.PImageView;
import com.rengwuxian.materialedittext.PTextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AdblockWhitelistActivity;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.adblocker.BadFilterInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e4 extends androidx.recyclerview.widget.m {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Object f4830;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4831;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f4832;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object f4833;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f4834;

    public e4(ce0 ce0Var, ArrayList arrayList, Drawable drawable, ae0 ae0Var) {
        this.f4831 = 2;
        this.f4830 = ce0Var;
        this.f4832 = arrayList;
        this.f4834 = drawable;
        this.f4833 = ae0Var;
    }

    public e4(AdblockWhitelistActivity adblockWhitelistActivity, ArrayList arrayList) {
        this.f4831 = 0;
        this.f4830 = adblockWhitelistActivity;
        this.f4833 = new LinkedHashMap();
        this.f4832 = new ArrayList(arrayList);
        this.f4834 = arrayList;
    }

    public e4(BadFiltersManagement badFiltersManagement, ArrayList arrayList) {
        this.f4831 = 1;
        this.f4830 = badFiltersManagement;
        this.f4833 = new LinkedHashMap();
        this.f4832 = new ArrayList(arrayList);
        this.f4834 = arrayList;
    }

    public e4(HostsWhitelistManagement hostsWhitelistManagement, ArrayList arrayList) {
        this.f4831 = 3;
        this.f4830 = hostsWhitelistManagement;
        this.f4833 = new LinkedHashMap();
        this.f4832 = new ArrayList(arrayList);
        this.f4834 = arrayList;
    }

    public boolean clearSelection() {
        int i2 = this.f4831;
        Object obj = this.f4833;
        Object obj2 = this.f4830;
        if (i2 == 0) {
            AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) obj2;
            LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
            if (linkedHashMap.size() <= 0) {
                return false;
            }
            linkedHashMap.clear();
            notifyDataSetChanged();
            AdblockWhitelistActivity.m10462(adblockWhitelistActivity);
        } else if (i2 != 1) {
            HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj2;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) obj;
            if (linkedHashMap2.size() <= 0) {
                return false;
            }
            linkedHashMap2.clear();
            notifyDataSetChanged();
            HostsWhitelistManagement.m10726(hostsWhitelistManagement);
        } else {
            BadFiltersManagement badFiltersManagement = (BadFiltersManagement) obj2;
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) obj;
            if (linkedHashMap3.size() <= 0) {
                return false;
            }
            linkedHashMap3.clear();
            notifyDataSetChanged();
            BadFiltersManagement.m10481(badFiltersManagement);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f4832.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b3, code lost:
    
        if (r10 != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f3, code lost:
    
        r5 = com.turbr00t.idm.R.color.selection_overlay_dark;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c3, code lost:
    
        if (((java.util.LinkedHashMap) r2.f17565.f4833).size() == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0114, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0115, code lost:
    
        r11.setForeground(null);
        r0.setClickable(r4);
        r0.setFocusable(r4);
        r0.setEnabled(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0121, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f1, code lost:
    
        if (r10 != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0112, code lost:
    
        if (((java.util.LinkedHashMap) r2.f17537.f4833).size() != 0) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        View view;
        CardView cardView;
        AdblockWhitelistActivity adblockWhitelistActivity;
        AdblockWhitelistActivity adblockWhitelistActivity2;
        int i3 = this.f4831;
        Object obj = this.f4833;
        Object obj2 = this.f4830;
        ArrayList arrayList = this.f4832;
        int i4 = R.color.selection_overlay_light;
        if (i3 == 0) {
            d4 d4Var = (d4) yVar;
            AdblockWhitelistActivity adblockWhitelistActivity3 = (AdblockWhitelistActivity) obj2;
            WebsiteSettingsInfo websiteSettingsInfo = (WebsiteSettingsInfo) arrayList.get(i2);
            TextView textView = d4Var.f4042;
            view = d4Var.f4044;
            textView.setText(websiteSettingsInfo.getDomain());
            boolean containsKey = ((LinkedHashMap) obj).containsKey(Long.valueOf(websiteSettingsInfo.getId()));
            cardView = d4Var.f4041;
            if (containsKey) {
                boolean isDarkTheme = adblockWhitelistActivity3.isDarkTheme();
                adblockWhitelistActivity2 = adblockWhitelistActivity3;
                adblockWhitelistActivity = adblockWhitelistActivity3;
            } else {
                cardView.setForeground(null);
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((be0) yVar).f3225.setText((CharSequence) arrayList.get(i2));
                    return;
                }
                mu0 mu0Var = (mu0) yVar;
                HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj2;
                HostSource hostSource = (HostSource) arrayList.get(i2);
                CheckBox checkBox = mu0Var.f9838;
                CardView cardView2 = mu0Var.f9837;
                View view2 = mu0Var.f9839;
                checkBox.setChecked(hostSource.isSelection());
                mu0Var.f9840.setText(hostSource.getUrl());
                if (!((LinkedHashMap) obj).containsKey(Integer.valueOf(hostSource.getId()))) {
                    r4 = ((LinkedHashMap) hostsWhitelistManagement.f17839.f4833).size() == 0;
                    cardView2.setForeground(null);
                    view2.setClickable(r4);
                    view2.setFocusable(r4);
                    view2.setEnabled(r4);
                    return;
                }
                if (hostsWhitelistManagement.isDarkTheme()) {
                    i4 = R.color.selection_overlay_dark;
                }
                cardView2.setForeground(ContextCompat.getDrawable(hostsWhitelistManagement, i4));
                view2.setClickable(false);
                view2.setFocusable(false);
                view2.setEnabled(false);
                return;
            }
            cg cgVar = (cg) yVar;
            BadFiltersManagement badFiltersManagement = (BadFiltersManagement) obj2;
            BadFilterInfo badFilterInfo = (BadFilterInfo) arrayList.get(i2);
            TextView textView2 = cgVar.f3702;
            view = cgVar.f3704;
            textView2.setText(badFilterInfo.getFilter());
            boolean containsKey2 = ((LinkedHashMap) obj).containsKey(Integer.valueOf(badFilterInfo.getId()));
            cardView = cgVar.f3701;
            if (containsKey2) {
                boolean isDarkTheme2 = badFiltersManagement.isDarkTheme();
                adblockWhitelistActivity2 = badFiltersManagement;
                adblockWhitelistActivity = badFiltersManagement;
            } else {
                cardView.setForeground(null);
            }
        }
        cardView.setForeground(ContextCompat.getDrawable(adblockWhitelistActivity2, i4));
        view.setClickable(false);
        view.setFocusable(false);
        view.setEnabled(false);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.recyclerview.widget.y, i.be0] */
    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        int i3 = this.f4831;
        Object obj = this.f4830;
        final int i4 = 0;
        if (i3 == 0) {
            return new d4(this, ((AdblockWhitelistActivity) obj).getLayoutInflater().inflate(R.layout.website_whitelist_row, viewGroup, false));
        }
        final int i5 = 1;
        if (i3 == 1) {
            return new cg(this, ((BadFiltersManagement) obj).getLayoutInflater().inflate(R.layout.bad_filter_row, viewGroup, false));
        }
        if (i3 != 2) {
            return new mu0(this, ((HostsWhitelistManagement) obj).getLayoutInflater().inflate(R.layout.hosts_source_row, viewGroup, false));
        }
        Drawable drawable = (Drawable) this.f4834;
        View m10442 = zw1.m10442(viewGroup, R.layout.row_popup, viewGroup, false);
        final ?? yVar = new androidx.recyclerview.widget.y(m10442);
        PTextView pTextView = (PTextView) m10442.findViewById(R.id.text);
        yVar.f3225 = pTextView;
        PImageView pImageView = (PImageView) m10442.findViewById(R.id.icon);
        if (drawable != null) {
            pImageView.setImageDrawable(drawable);
            try {
                ViewGroup.LayoutParams layoutParams = pTextView.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int m4435 = d43.m4435(5.0f);
                    if (marginLayoutParams.leftMargin != m4435) {
                        marginLayoutParams.leftMargin = m4435;
                        pTextView.setLayoutParams(marginLayoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
            pImageView.setVisibility(0);
            pImageView.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ e4 f17257;

                {
                    this.f17257 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ce0 ce0Var;
                    int i6 = i4;
                    be0 be0Var = yVar;
                    e4 e4Var = this.f17257;
                    if (i6 == 0) {
                        ce0Var = (ce0) e4Var.f4830;
                        ArrayList arrayList = e4Var.f4832;
                        ae0 ae0Var = (ae0) e4Var.f4833;
                        if (ae0Var != null) {
                            int adapterPosition = be0Var.getAdapterPosition();
                            if (adapterPosition >= 0 && adapterPosition < arrayList.size()) {
                                ae0Var.onIconClick(ce0Var, adapterPosition, (CharSequence) arrayList.get(adapterPosition));
                                return;
                            }
                            if (arrayList.size() <= 0) {
                                return;
                            }
                            e4Var.notifyDataSetChanged();
                            return;
                        }
                        ce0Var.dismiss();
                    }
                    ce0Var = (ce0) e4Var.f4830;
                    ArrayList arrayList2 = e4Var.f4832;
                    ae0 ae0Var2 = (ae0) e4Var.f4833;
                    if (ae0Var2 != null) {
                        int adapterPosition2 = be0Var.getAdapterPosition();
                        if (adapterPosition2 >= 0 && adapterPosition2 < arrayList2.size()) {
                            ae0Var2.onItemClick(ce0Var, adapterPosition2, (CharSequence) arrayList2.get(adapterPosition2));
                            return;
                        }
                        if (arrayList2.size() <= 0) {
                            return;
                        }
                        e4Var.notifyDataSetChanged();
                        return;
                    }
                    try {
                        ce0Var.dismiss();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
        yVar.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ e4 f17257;

            {
                this.f17257 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ce0 ce0Var;
                int i6 = i5;
                be0 be0Var = yVar;
                e4 e4Var = this.f17257;
                if (i6 == 0) {
                    ce0Var = (ce0) e4Var.f4830;
                    ArrayList arrayList = e4Var.f4832;
                    ae0 ae0Var = (ae0) e4Var.f4833;
                    if (ae0Var != null) {
                        int adapterPosition = be0Var.getAdapterPosition();
                        if (adapterPosition >= 0 && adapterPosition < arrayList.size()) {
                            ae0Var.onIconClick(ce0Var, adapterPosition, (CharSequence) arrayList.get(adapterPosition));
                            return;
                        }
                        if (arrayList.size() <= 0) {
                            return;
                        }
                        e4Var.notifyDataSetChanged();
                        return;
                    }
                    ce0Var.dismiss();
                }
                ce0Var = (ce0) e4Var.f4830;
                ArrayList arrayList2 = e4Var.f4832;
                ae0 ae0Var2 = (ae0) e4Var.f4833;
                if (ae0Var2 != null) {
                    int adapterPosition2 = be0Var.getAdapterPosition();
                    if (adapterPosition2 >= 0 && adapterPosition2 < arrayList2.size()) {
                        ae0Var2.onItemClick(ce0Var, adapterPosition2, (CharSequence) arrayList2.get(adapterPosition2));
                        return;
                    }
                    if (arrayList2.size() <= 0) {
                        return;
                    }
                    e4Var.notifyDataSetChanged();
                    return;
                }
                try {
                    ce0Var.dismiss();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
        return yVar;
    }

    public void search(String str) {
        int i2 = this.f4831;
        Object obj = this.f4833;
        ArrayList arrayList = this.f4832;
        Object obj2 = this.f4834;
        Object obj3 = this.f4830;
        if (i2 == 0) {
            AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) obj3;
            ArrayList arrayList2 = (ArrayList) obj2;
            int size = arrayList.size();
            arrayList.clear();
            ((LinkedHashMap) obj).clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (TextUtils.isEmpty(str)) {
                arrayList.addAll(arrayList2);
            } else {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    WebsiteSettingsInfo websiteSettingsInfo = (WebsiteSettingsInfo) it.next();
                    if (websiteSettingsInfo.getDomain() != null && websiteSettingsInfo.getDomain().toLowerCase(Locale.ROOT).contains(lowerCase)) {
                        arrayList3.add(websiteSettingsInfo);
                    }
                }
                arrayList.addAll(arrayList3);
                arrayList3.clear();
            }
            if (arrayList.size() > 0) {
                notifyItemRangeInserted(0, arrayList.size());
            }
            MyAppCompatActivity.setVisibility(adblockWhitelistActivity.f17539, arrayList.size() == 0 ? 0 : 8);
            AdblockWhitelistActivity.m10462(adblockWhitelistActivity);
            return;
        }
        if (i2 != 1) {
            HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj3;
            ArrayList arrayList4 = (ArrayList) obj2;
            int size2 = arrayList.size();
            arrayList.clear();
            ((LinkedHashMap) obj).clear();
            if (size2 > 0) {
                notifyItemRangeRemoved(0, size2);
            }
            if (TextUtils.isEmpty(str)) {
                arrayList.addAll(arrayList4);
            } else {
                String lowerCase2 = str.toLowerCase(Locale.ROOT);
                ArrayList arrayList5 = new ArrayList(arrayList4.size());
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    HostSource hostSource = (HostSource) it2.next();
                    if (hostSource.getUrl() != null && hostSource.getUrl().toLowerCase(Locale.ROOT).contains(lowerCase2)) {
                        arrayList5.add(hostSource);
                    }
                }
                arrayList.addAll(arrayList5);
                arrayList5.clear();
            }
            if (arrayList.size() > 0) {
                notifyItemRangeInserted(0, arrayList.size());
            }
            MyAppCompatActivity.setVisibility(hostsWhitelistManagement.f17841, arrayList.size() == 0 ? 0 : 8);
            HostsWhitelistManagement.m10726(hostsWhitelistManagement);
            return;
        }
        BadFiltersManagement badFiltersManagement = (BadFiltersManagement) obj3;
        ArrayList arrayList6 = (ArrayList) obj2;
        int size3 = arrayList.size();
        arrayList.clear();
        ((LinkedHashMap) obj).clear();
        if (size3 > 0) {
            notifyItemRangeRemoved(0, size3);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.addAll(arrayList6);
        } else {
            String lowerCase3 = str.toLowerCase(Locale.ROOT);
            ArrayList arrayList7 = new ArrayList(arrayList6.size());
            Iterator it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                BadFilterInfo badFilterInfo = (BadFilterInfo) it3.next();
                if (badFilterInfo.getFilter() != null && badFilterInfo.getFilter().toLowerCase(Locale.ROOT).contains(lowerCase3)) {
                    arrayList7.add(badFilterInfo);
                }
            }
            arrayList.addAll(arrayList7);
            arrayList7.clear();
        }
        if (arrayList.size() > 0) {
            notifyItemRangeInserted(0, arrayList.size());
        }
        MyAppCompatActivity.setVisibility(badFiltersManagement.f17568, arrayList.size() == 0 ? 0 : 8);
        BadFiltersManagement.m10481(badFiltersManagement);
    }
}
