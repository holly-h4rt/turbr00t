package i;

import acr.browser.lightning.dialog.BrowserDialog;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import com.aspsine.multithreaddownload.util.BrowserElementLongPressMenuOptionInfo;
import java.util.function.ToIntFunction;
import org.jsoup.select.Evaluator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class d implements ToIntFunction {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3952;

    public /* synthetic */ d(int i2) {
        this.f3952 = i2;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        int lambda$sortAndGet$12;
        int i2 = this.f3952;
        if (i2 == 0) {
            return ((Integer) obj).intValue();
        }
        if (i2 == 1) {
            return ((Evaluator) obj).mo6556();
        }
        if (i2 == 2) {
            return ((BrowserElementLongPressMenuOptionInfo) obj).getOrderId();
        }
        lambda$sortAndGet$12 = LightningDialogBuilder.lambda$sortAndGet$12((BrowserDialog.Item) obj);
        return lambda$sortAndGet$12;
    }
}
