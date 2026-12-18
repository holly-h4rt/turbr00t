package i;

import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import android.app.Activity;
import com.aspsine.multithreaddownload.util.BrowserElementLongPressMenuOptionInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p50 implements ReorderableSelectableDialog.Callback {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ Activity f11499;

    public p50(Activity activity) {
        this.f11499 = activity;
    }

    @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
    public final void onCancel() {
    }

    @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
    public final void onSave(List list) {
        String str;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                list = null;
                break;
            } else if (((BrowserElementLongPressMenuOptionInfo) it.next()).isSelected()) {
                break;
            }
        }
        if (list != null) {
            LinkedHashMap linkedHashMap = rz0.O;
            if (list.size() > 0) {
                str = ((y92) p7.m8078().f11545).m10100(list);
                rz0.m9052(this.f11499, str);
            }
        }
        str = "";
        rz0.m9052(this.f11499, str);
    }
}
