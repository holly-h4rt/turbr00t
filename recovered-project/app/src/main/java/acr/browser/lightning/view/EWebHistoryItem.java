package acr.browser.lightning.view;

import android.text.TextUtils;
import android.webkit.WebHistoryItem;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class EWebHistoryItem implements IText {
    private boolean current;
    private WebHistoryItem item;

    public EWebHistoryItem(WebHistoryItem webHistoryItem, boolean z) {
        this.item = webHistoryItem;
        this.current = z;
    }

    public WebHistoryItem getItem() {
        return this.item;
    }

    @Override // acr.browser.lightning.view.IText
    public CharSequence getText(int i2) {
        if (this.item == null) {
            return "";
        }
        boolean z = this.current;
        String valueOf = String.valueOf(i2 + 1);
        WebHistoryItem webHistoryItem = this.item;
        return z ? d43.m4327(TextUtils.concat(valueOf, ". ", d43.m4429(webHistoryItem.getTitle(), this.item.getUrl()))) : TextUtils.concat(valueOf, ". ", d43.m4429(webHistoryItem.getTitle(), this.item.getUrl()));
    }

    public boolean isCurrent() {
        return this.current;
    }

    public void setCurrent(boolean z) {
        this.current = z;
    }

    public void setItem(WebHistoryItem webHistoryItem) {
        this.item = webHistoryItem;
    }
}
