package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.view.IBookMarkListener;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class jj implements li1, IBookMarkListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7846;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f7847;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f7848;

    public /* synthetic */ jj(BrowserActivity browserActivity, String str, int i2) {
        this.f7846 = i2;
        this.f7847 = browserActivity;
        this.f7848 = str;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f7846;
        String str = this.f7848;
        BrowserActivity browserActivity = this.f7847;
        if (i2 != 0) {
            browserActivity.lambda$initialize$23(str, mi1Var, m30Var);
        } else {
            browserActivity.lambda$showDownloadDialogList$44(str, mi1Var, m30Var);
        }
    }

    @Override // acr.browser.lightning.view.IBookMarkListener
    public void saveBookMark(BookMarkItem bookMarkItem) {
        this.f7847.lambda$addBookmark$150(this.f7848, bookMarkItem);
    }
}
