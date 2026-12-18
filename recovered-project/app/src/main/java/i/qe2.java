package i;

import acr.browser.lightning.utils.ShortcutMenuStrip;
import android.content.Context;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class qe2 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12267;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Context f12268;

    public /* synthetic */ qe2(Context context, int i2) {
        this.f12267 = i2;
        this.f12268 = context;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$getItemsForSelectionToolbar$1;
        int lambda$getItemsForSelection$0;
        if (this.f12267 != 0) {
            lambda$getItemsForSelection$0 = ShortcutMenuStrip.lambda$getItemsForSelection$0(this.f12268, (MenuStripInfo) obj, (MenuStripInfo) obj2);
            return lambda$getItemsForSelection$0;
        }
        lambda$getItemsForSelectionToolbar$1 = ShortcutMenuStrip.lambda$getItemsForSelectionToolbar$1(this.f12268, (ToolbarMenuInfo) obj, (ToolbarMenuInfo) obj2);
        return lambda$getItemsForSelectionToolbar$1;
    }
}
