package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import carbon.widget.CheckBox;
import i.ki1;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements ki1, li1, PopupMenu.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f93;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f94;

    public /* synthetic */ j(Object obj, int i2) {
        this.f93 = i2;
        this.f94 = obj;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f93;
        Object obj = this.f94;
        if (i2 != 1) {
            ((t) obj).run();
        } else {
            ((CheckBox) obj).setChecked(false);
        }
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnDismissListener
    public void onDismiss(PopupMenu popupMenu) {
        ((TranslationBarController) this.f94).lambda$onMoreClicked$2(popupMenu);
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$showDownloadDialogList$54;
        lambda$showDownloadDialogList$54 = BrowserActivity.lambda$showDownloadDialogList$54((BrowserActivity.LinkAdapter) this.f94, mi1Var, view, i2, charSequence);
        return lambda$showDownloadDialogList$54;
    }
}
