package i;

import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.view.LightningView;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ve2 implements AdapterView.OnItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15208;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f15209;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f15210;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f15211;

    public /* synthetic */ ve2(Object obj, Object obj2, Object obj3, int i2) {
        this.f15208 = i2;
        this.f15209 = obj;
        this.f15211 = obj2;
        this.f15210 = obj3;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        f23 f23Var;
        int i3 = this.f15208;
        Object obj = this.f15210;
        Object obj2 = this.f15211;
        Object obj3 = this.f15209;
        if (i3 == 0) {
            ((ShortcutMenuStripSettingsActivity.ShortcutAdapter) obj3).lambda$getHeaderView$3((TextView) obj2, (TextView) obj, adapterView, view, i2, j);
            return;
        }
        ListPopupWindow listPopupWindow = (ListPopupWindow) obj3;
        LightningView lightningView = (LightningView) obj2;
        k23 k23Var = (k23) ((ArrayList) obj).get(i2);
        int i4 = k23Var.f8141;
        if (i4 == 2 || (i4 == 0 && (f23Var = k23Var.f8137) != null && f23Var.f5349)) {
            listPopupWindow.dismiss();
        }
        k23Var.m6464(lightningView);
    }
}
