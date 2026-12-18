package acr.browser.lightning.search;

import acr.browser.lightning.database.BookMarkItem;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
interface SuggestionsResult {
    void resultReceived(List<BookMarkItem> list);
}
