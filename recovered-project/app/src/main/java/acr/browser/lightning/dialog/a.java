package acr.browser.lightning.dialog;

import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.dialog.BrowserDialog;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f397;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BookMarkItem f398;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ BrowserDialog.Item f399;

    public /* synthetic */ a(BrowserDialog.Item item, BookMarkItem bookMarkItem, int i2) {
        this.f397 = i2;
        this.f399 = item;
        this.f398 = bookMarkItem;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f397;
        BookMarkItem bookMarkItem = this.f398;
        BrowserDialog.Item item = this.f399;
        if (i2 != 0) {
            ((LightningDialogBuilder.AnonymousClass11) item).lambda$onClick$0(bookMarkItem, mi1Var, m30Var);
        } else {
            ((LightningDialogBuilder.AnonymousClass10) item).lambda$onClick$0(bookMarkItem, mi1Var, m30Var);
        }
    }
}
