package i;

import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.view.IDMMenu;
import android.view.View;
import android.widget.AdapterView;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.TorrentFile;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class mx0 implements AdapterView.OnItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9885;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f9886;

    public /* synthetic */ mx0(Object obj, int i2) {
        this.f9885 = i2;
        this.f9886 = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        String name;
        int i3 = this.f9885;
        Object obj = this.f9886;
        if (i3 == 0) {
            ((IDMMenu) obj).lambda$initList$1(adapterView, view, i2, j);
            return;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                ((ShortcutMenuStripSettingsActivity.ShortcutAdapter) obj).lambda$getHeaderView$4(adapterView, view, i2, j);
                return;
            }
            qr2 qr2Var = (qr2) obj;
            ur2 ur2Var = qr2Var.f12487;
            List list = ur2Var.f14835;
            int adapterPosition = qr2Var.getAdapterPosition();
            if (adapterPosition < 0 || adapterPosition >= list.size()) {
                ur2Var.notifyDataSetChanged();
                return;
            }
            TorrentFile torrentFile = (TorrentFile) list.get(adapterPosition);
            if (!ur2Var.f14842) {
                ur2Var.m9538().getTorrent().setKeepUserFileSettings(true);
            }
            torrentFile.setPriority(torrentFile.getPriorityFromIndex(i2));
            if (ur2Var.f14833) {
                Torrent torrent = ur2Var.m9538().getTorrent();
                if (ur2Var.f14832.length() > 0) {
                    name = ur2Var.f14832 + "/" + torrentFile.getName();
                } else {
                    name = torrentFile.getName();
                }
                torrent.setPriority(name, torrentFile.getName(), torrentFile.getPriority());
                return;
            }
            return;
        }
        go1 go1Var = (go1) obj;
        to1 to1Var = go1Var.f6266;
        MaterialBetterSpinner materialBetterSpinner = go1Var.f6265;
        materialBetterSpinner.setSelectedIndex(i2);
        int adapterPosition2 = go1Var.getAdapterPosition();
        if (adapterPosition2 >= 0) {
            uo1 uo1Var = (uo1) to1Var.f14205.get(adapterPosition2);
            if (uo1Var.f14791) {
                return;
            }
            boolean z = i2 != uo1Var.f14790;
            uo1Var.f14790 = i2;
            if (!d43.m4749(uo1Var.f14793)) {
                ArrayList arrayList = uo1Var.f14786;
                if (arrayList == null || arrayList.size() <= 0) {
                    d43.m4566(materialBetterSpinner.getContext()).m7594(uo1Var.f14790, uo1Var.f14793);
                } else {
                    int i4 = uo1Var.f14790;
                    d43.m4566(materialBetterSpinner.getContext()).m7590(uo1Var.f14793, (i4 < 0 || i4 >= arrayList.size()) ? "" : (String) arrayList.get(uo1Var.f14790));
                }
                to1Var.m9370(true);
            }
            MainActivity mainActivity = to1Var.f14208;
            if (mainActivity == null || !z) {
                return;
            }
            if ("idm_pref_theme".equals(uo1Var.f14793) || "idm_pref_language".equals(uo1Var.f14793)) {
                d43.m4561(mainActivity.getApplicationContext(), true);
                rz0.m9053(mainActivity.getApplicationContext());
            }
        }
    }
}
