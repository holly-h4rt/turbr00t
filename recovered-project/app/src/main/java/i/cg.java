package i;

import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.adblocker.BadFilterInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cg extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CardView f3701;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TextView f3702;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ e4 f3703;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final View f3704;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(e4 e4Var, View view) {
        super(view);
        this.f3703 = e4Var;
        this.f3701 = (CardView) view.findViewById(R.id.row);
        this.f3702 = (TextView) view.findViewById(R.id.filter);
        View findViewById = view.findViewById(R.id.delete);
        this.f3704 = findViewById;
        final int i2 = 0;
        this.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: i.bg

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ cg f3249;

            {
                this.f3249 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                cg cgVar = this.f3249;
                if (i3 != 0) {
                    int adapterPosition = cgVar.getAdapterPosition();
                    if (adapterPosition != -1) {
                        e4 e4Var2 = cgVar.f3703;
                        BadFiltersManagement badFiltersManagement = (BadFiltersManagement) e4Var2.f4830;
                        List singletonList = Collections.singletonList((BadFilterInfo) e4Var2.f4832.get(adapterPosition));
                        int i4 = BadFiltersManagement.f17562;
                        badFiltersManagement.m10482(singletonList, true);
                        return;
                    }
                    return;
                }
                e4 e4Var3 = cgVar.f3703;
                int adapterPosition2 = cgVar.getAdapterPosition();
                if (adapterPosition2 != -1) {
                    ArrayList arrayList = e4Var3.f4832;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) e4Var3.f4833;
                    BadFilterInfo badFilterInfo = (BadFilterInfo) arrayList.get(adapterPosition2);
                    if (linkedHashMap.size() > 0) {
                        if (linkedHashMap.containsKey(Integer.valueOf(badFilterInfo.getId()))) {
                            linkedHashMap.remove(Integer.valueOf(badFilterInfo.getId()));
                        } else {
                            linkedHashMap.put(Integer.valueOf(badFilterInfo.getId()), badFilterInfo);
                        }
                        if (linkedHashMap.size() > 0) {
                            e4Var3.notifyItemChanged(adapterPosition2);
                        } else {
                            e4Var3.notifyDataSetChanged();
                        }
                        BadFiltersManagement.m10481((BadFiltersManagement) e4Var3.f4830);
                    }
                }
            }
        });
        this.itemView.setOnLongClickListener(new c4(this, 2));
        final int i3 = 1;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: i.bg

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ cg f3249;

            {
                this.f3249 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i3;
                cg cgVar = this.f3249;
                if (i32 != 0) {
                    int adapterPosition = cgVar.getAdapterPosition();
                    if (adapterPosition != -1) {
                        e4 e4Var2 = cgVar.f3703;
                        BadFiltersManagement badFiltersManagement = (BadFiltersManagement) e4Var2.f4830;
                        List singletonList = Collections.singletonList((BadFilterInfo) e4Var2.f4832.get(adapterPosition));
                        int i4 = BadFiltersManagement.f17562;
                        badFiltersManagement.m10482(singletonList, true);
                        return;
                    }
                    return;
                }
                e4 e4Var3 = cgVar.f3703;
                int adapterPosition2 = cgVar.getAdapterPosition();
                if (adapterPosition2 != -1) {
                    ArrayList arrayList = e4Var3.f4832;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) e4Var3.f4833;
                    BadFilterInfo badFilterInfo = (BadFilterInfo) arrayList.get(adapterPosition2);
                    if (linkedHashMap.size() > 0) {
                        if (linkedHashMap.containsKey(Integer.valueOf(badFilterInfo.getId()))) {
                            linkedHashMap.remove(Integer.valueOf(badFilterInfo.getId()));
                        } else {
                            linkedHashMap.put(Integer.valueOf(badFilterInfo.getId()), badFilterInfo);
                        }
                        if (linkedHashMap.size() > 0) {
                            e4Var3.notifyItemChanged(adapterPosition2);
                        } else {
                            e4Var3.notifyDataSetChanged();
                        }
                        BadFiltersManagement.m10481((BadFiltersManagement) e4Var3.f4830);
                    }
                }
            }
        });
    }
}
