package i;

import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AdblockWhitelistActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d4 extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CardView f4041;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TextView f4042;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ e4 f4043;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final View f4044;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(e4 e4Var, View view) {
        super(view);
        this.f4043 = e4Var;
        this.f4041 = (CardView) view.findViewById(R.id.row);
        this.f4042 = (TextView) view.findViewById(R.id.domain);
        View findViewById = view.findViewById(R.id.delete);
        this.f4044 = findViewById;
        final int i2 = 0;
        this.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: i.b4

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ d4 f2975;

            {
                this.f2975 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                d4 d4Var = this.f2975;
                if (i3 != 0) {
                    int adapterPosition = d4Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        e4 e4Var2 = d4Var.f4043;
                        AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) e4Var2.f4830;
                        List singletonList = Collections.singletonList((WebsiteSettingsInfo) e4Var2.f4832.get(adapterPosition));
                        int i4 = AdblockWhitelistActivity.f17534;
                        adblockWhitelistActivity.deleteRecords(singletonList, true);
                        return;
                    }
                    return;
                }
                e4 e4Var3 = d4Var.f4043;
                int adapterPosition2 = d4Var.getAdapterPosition();
                if (adapterPosition2 != -1) {
                    ArrayList arrayList = e4Var3.f4832;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) e4Var3.f4833;
                    WebsiteSettingsInfo websiteSettingsInfo = (WebsiteSettingsInfo) arrayList.get(adapterPosition2);
                    if (linkedHashMap.size() > 0) {
                        if (linkedHashMap.containsKey(Long.valueOf(websiteSettingsInfo.getId()))) {
                            linkedHashMap.remove(Long.valueOf(websiteSettingsInfo.getId()));
                        } else {
                            linkedHashMap.put(Long.valueOf(websiteSettingsInfo.getId()), websiteSettingsInfo);
                        }
                        if (linkedHashMap.size() > 0) {
                            e4Var3.notifyItemChanged(adapterPosition2);
                        } else {
                            e4Var3.notifyDataSetChanged();
                        }
                        AdblockWhitelistActivity.m10462((AdblockWhitelistActivity) e4Var3.f4830);
                    }
                }
            }
        });
        this.itemView.setOnLongClickListener(new c4(this, 0));
        final int i3 = 1;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: i.b4

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ d4 f2975;

            {
                this.f2975 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i3;
                d4 d4Var = this.f2975;
                if (i32 != 0) {
                    int adapterPosition = d4Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        e4 e4Var2 = d4Var.f4043;
                        AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) e4Var2.f4830;
                        List singletonList = Collections.singletonList((WebsiteSettingsInfo) e4Var2.f4832.get(adapterPosition));
                        int i4 = AdblockWhitelistActivity.f17534;
                        adblockWhitelistActivity.deleteRecords(singletonList, true);
                        return;
                    }
                    return;
                }
                e4 e4Var3 = d4Var.f4043;
                int adapterPosition2 = d4Var.getAdapterPosition();
                if (adapterPosition2 != -1) {
                    ArrayList arrayList = e4Var3.f4832;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) e4Var3.f4833;
                    WebsiteSettingsInfo websiteSettingsInfo = (WebsiteSettingsInfo) arrayList.get(adapterPosition2);
                    if (linkedHashMap.size() > 0) {
                        if (linkedHashMap.containsKey(Long.valueOf(websiteSettingsInfo.getId()))) {
                            linkedHashMap.remove(Long.valueOf(websiteSettingsInfo.getId()));
                        } else {
                            linkedHashMap.put(Long.valueOf(websiteSettingsInfo.getId()), websiteSettingsInfo);
                        }
                        if (linkedHashMap.size() > 0) {
                            e4Var3.notifyItemChanged(adapterPosition2);
                        } else {
                            e4Var3.notifyDataSetChanged();
                        }
                        AdblockWhitelistActivity.m10462((AdblockWhitelistActivity) e4Var3.f4830);
                    }
                }
            }
        });
    }
}
