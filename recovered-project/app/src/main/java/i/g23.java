package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningView;
import android.text.TextUtils;
import androidx.appcompat.widget.ListPopupWindow;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class g23 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ CharSequence f5900;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f5901;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ l23 f5902;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ListPopupWindow f5903;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningView f5904;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ k13 f5905;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f5906;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f5907;

    public /* synthetic */ g23(ListPopupWindow listPopupWindow, LightningView lightningView, String str, k13 k13Var, String str2, ArrayList arrayList, l23 l23Var, BrowserActivity browserActivity) {
        this.f5903 = listPopupWindow;
        this.f5904 = lightningView;
        this.f5906 = str;
        this.f5905 = k13Var;
        this.f5900 = str2;
        this.f5901 = arrayList;
        this.f5902 = l23Var;
        this.f5907 = browserActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListPopupWindow listPopupWindow = this.f5903;
        if (listPopupWindow.isShowing()) {
            LightningView lightningView = this.f5904;
            String url = lightningView.getUrl();
            if (TextUtils.equals(this.f5906, url)) {
                ArrayList m8495 = qe3.m8495(lightningView.getUserscriptMenuItems().values(), this.f5905.m6419(url, lightningView.isIncognito()), this.f5900);
                if (!m8495.isEmpty()) {
                    ArrayList arrayList = this.f5901;
                    arrayList.clear();
                    arrayList.addAll(m8495);
                    l23 l23Var = this.f5902;
                    l23Var.notifyDataSetChanged();
                    listPopupWindow.setContentWidth(qe3.m8535(this.f5907, l23Var));
                    listPopupWindow.show();
                    return;
                }
            }
            listPopupWindow.dismiss();
        }
    }
}
