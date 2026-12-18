package i;

import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import android.app.Activity;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l60 implements ReorderableSelectableDialog.Callback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Activity f8816;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f8817;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ idm.internet.download.manager.g f8818;

    public l60(ArrayList arrayList, Activity activity, idm.internet.download.manager.g gVar) {
        this.f8817 = arrayList;
        this.f8816 = activity;
        this.f8818 = gVar;
    }

    @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
    public final void onCancel() {
    }

    @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
    public final void onSave(List list) {
        int i2;
        ArrayList arrayList = this.f8817;
        boolean z = false;
        if (arrayList.size() == list.size()) {
            for (0; i2 < arrayList.size(); i2 + 1) {
                HomeTabInfo homeTabInfo = (HomeTabInfo) arrayList.get(i2);
                HomeTabInfo homeTabInfo2 = (HomeTabInfo) list.get(i2);
                i2 = (homeTabInfo.getKey().equals(homeTabInfo2.getKey()) && homeTabInfo.isSelected() == homeTabInfo2.isSelected() && homeTabInfo.getOrderId() == homeTabInfo2.getOrderId()) ? i2 + 1 : 0;
            }
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            HomeTabInfo homeTabInfo3 = (HomeTabInfo) it.next();
            if (homeTabInfo3.getKey().equals(HomeTabInfo.MISSING_FILES_FRAG_POS)) {
                z = homeTabInfo3.isSelected();
                break;
            }
        }
        Activity activity = this.f8816;
        ox0 m4567 = d43.m4567(activity);
        String m10100 = ((y92) p7.m8078().f11545).m10100(list);
        m4567.f11247 = m10100;
        d43.m4566(d43.f4112).m7590("home_tab_selection", m10100);
        d43.m4567(activity).f11249 = z;
        d43.m4566(d43.f4112).m7591("show_missing_files_tab", z);
        this.f8818.onSave(list);
    }
}
