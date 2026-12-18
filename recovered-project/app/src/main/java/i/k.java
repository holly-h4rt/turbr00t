package i;

import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.view.ReorderableSelectableAdapter;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class k implements DialogInterface.OnShowListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8072;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f8073;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f8074;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f8075;

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, int i2) {
        this.f8072 = i2;
        this.f8073 = obj;
        this.f8075 = obj2;
        this.f8074 = obj3;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f8072;
        Object obj = this.f8074;
        Object obj2 = this.f8075;
        Object obj3 = this.f8073;
        if (i2 == 0) {
            r.m8753((r) obj3, (l) obj2, (p) obj);
        } else if (i2 != 1) {
            ((ReorderableSelectableDialog) obj3).lambda$show$4((ReorderableSelectableAdapter) obj2, (RecyclerView) obj, dialogInterface);
        } else {
            CheckBox checkBox = (CheckBox) obj3;
            checkBox.setOnClickListener(new nk((ur2) obj2, (Activity) obj, dialogInterface, checkBox, 1));
        }
    }
}
