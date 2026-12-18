package i;

import acr.browser.lightning.database.passwords.PasswordDatabase;
import android.os.Parcel;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class nf implements uf, PopupMenu.OnDismissListener, nz0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10233;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ List f10234;

    public /* synthetic */ nf(List list, int i2) {
        this.f10233 = i2;
        this.f10234 = list;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnDismissListener
    public void onDismiss(PopupMenu popupMenu) {
        int i2 = this.f10233;
        List list = this.f10234;
        if (i2 != 1) {
            list.clear();
        } else {
            list.clear();
        }
    }

    @Override // i.nz0
    /* renamed from: ۦۖ۠ */
    public Object mo6371(PasswordDatabase passwordDatabase) {
        return Integer.valueOf(passwordDatabase.importRecordsAtomically(this.f10234));
    }

    @Override // i.uf
    /* renamed from: ۦۖۨ */
    public void mo3793(Parcel parcel) {
        List<MenuStripInfo> list = this.f10234;
        parcel.writeInt(list.size());
        for (MenuStripInfo menuStripInfo : list) {
            parcel.writeInt(menuStripInfo.getActionId());
            parcel.writeString(menuStripInfo.getLabel());
            parcel.writeString(menuStripInfo.getData());
            parcel.writeInt(menuStripInfo.getData2() ? 1 : 0);
            parcel.writeInt(menuStripInfo.isApplyIconColor() ? 1 : 0);
        }
    }
}
