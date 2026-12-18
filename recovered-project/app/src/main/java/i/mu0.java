package i;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.cardview.widget.CardView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.HostSource;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsWhitelistManagement;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mu0 extends androidx.recyclerview.widget.y {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ e4 f9836;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CardView f9837;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final CheckBox f9838;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final View f9839;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final TextView f9840;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu0(e4 e4Var, View view) {
        super(view);
        this.f9836 = e4Var;
        this.f9837 = (CardView) view.findViewById(R.id.row);
        this.f9838 = (CheckBox) view.findViewById(R.id.selection);
        this.f9840 = (TextView) view.findViewById(R.id.domain);
        View findViewById = view.findViewById(R.id.action);
        this.f9839 = findViewById;
        final int i2 = 0;
        this.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: i.lu0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ mu0 f9153;

            {
                this.f9153 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                mu0 mu0Var = this.f9153;
                if (i3 != 0) {
                    e4 e4Var2 = mu0Var.f9836;
                    int adapterPosition = mu0Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        ArrayList arrayList = e4Var2.f4832;
                        HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) e4Var2.f4830;
                        HostSource hostSource = (HostSource) arrayList.get(adapterPosition);
                        PopupMenu popupMenu = new PopupMenu(hostsWhitelistManagement, view2);
                        hostsWhitelistManagement.getMenuInflater().inflate(R.menu.menu_hosts_source_row, popupMenu.getMenu());
                        popupMenu.setOnMenuItemClickListener(new i9(mu0Var, adapterPosition, hostSource, 4));
                        popupMenu.show();
                        return;
                    }
                    return;
                }
                e4 e4Var3 = mu0Var.f9836;
                int adapterPosition2 = mu0Var.getAdapterPosition();
                if (adapterPosition2 != -1) {
                    ArrayList arrayList2 = e4Var3.f4832;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) e4Var3.f4833;
                    HostSource hostSource2 = (HostSource) arrayList2.get(adapterPosition2);
                    if (linkedHashMap.size() <= 0) {
                        hostSource2.setSelection(!hostSource2.isSelection());
                        p7.m8078().m8122(new ja0(9, mu0Var, hostSource2));
                        e4Var3.notifyItemChanged(adapterPosition2);
                        return;
                    }
                    if (linkedHashMap.containsKey(Integer.valueOf(hostSource2.getId()))) {
                        linkedHashMap.remove(Integer.valueOf(hostSource2.getId()));
                    } else {
                        linkedHashMap.put(Integer.valueOf(hostSource2.getId()), hostSource2);
                    }
                    if (linkedHashMap.size() > 0) {
                        e4Var3.notifyItemChanged(adapterPosition2);
                    } else {
                        e4Var3.notifyDataSetChanged();
                    }
                    HostsWhitelistManagement.m10726((HostsWhitelistManagement) e4Var3.f4830);
                }
            }
        });
        this.itemView.setOnLongClickListener(new c4(this, 6));
        final int i3 = 1;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: i.lu0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ mu0 f9153;

            {
                this.f9153 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i3;
                mu0 mu0Var = this.f9153;
                if (i32 != 0) {
                    e4 e4Var2 = mu0Var.f9836;
                    int adapterPosition = mu0Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        ArrayList arrayList = e4Var2.f4832;
                        HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) e4Var2.f4830;
                        HostSource hostSource = (HostSource) arrayList.get(adapterPosition);
                        PopupMenu popupMenu = new PopupMenu(hostsWhitelistManagement, view2);
                        hostsWhitelistManagement.getMenuInflater().inflate(R.menu.menu_hosts_source_row, popupMenu.getMenu());
                        popupMenu.setOnMenuItemClickListener(new i9(mu0Var, adapterPosition, hostSource, 4));
                        popupMenu.show();
                        return;
                    }
                    return;
                }
                e4 e4Var3 = mu0Var.f9836;
                int adapterPosition2 = mu0Var.getAdapterPosition();
                if (adapterPosition2 != -1) {
                    ArrayList arrayList2 = e4Var3.f4832;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) e4Var3.f4833;
                    HostSource hostSource2 = (HostSource) arrayList2.get(adapterPosition2);
                    if (linkedHashMap.size() <= 0) {
                        hostSource2.setSelection(!hostSource2.isSelection());
                        p7.m8078().m8122(new ja0(9, mu0Var, hostSource2));
                        e4Var3.notifyItemChanged(adapterPosition2);
                        return;
                    }
                    if (linkedHashMap.containsKey(Integer.valueOf(hostSource2.getId()))) {
                        linkedHashMap.remove(Integer.valueOf(hostSource2.getId()));
                    } else {
                        linkedHashMap.put(Integer.valueOf(hostSource2.getId()), hostSource2);
                    }
                    if (linkedHashMap.size() > 0) {
                        e4Var3.notifyItemChanged(adapterPosition2);
                    } else {
                        e4Var3.notifyDataSetChanged();
                    }
                    HostsWhitelistManagement.m10726((HostsWhitelistManagement) e4Var3.f4830);
                }
            }
        });
    }
}
