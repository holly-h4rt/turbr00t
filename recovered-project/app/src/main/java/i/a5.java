package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.bottomsheets.TranslationBottomSheet;
import acr.browser.lightning.fragment.AdvancedSettingsFragment;
import android.app.Activity;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class a5 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f2512;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2513;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f2514;

    public /* synthetic */ a5(int i2, Object obj, Object obj2) {
        this.f2513 = i2;
        this.f2512 = obj;
        this.f2514 = obj2;
    }

    public /* synthetic */ a5(TextView textView, EditText editText) {
        this.f2513 = 1;
        this.f2514 = textView;
        this.f2512 = editText;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.f2513;
        Object obj = this.f2514;
        Object obj2 = this.f2512;
        if (i2 == 0) {
            AdvancedSettingsFragment.m1557((EditText) obj2, (EditText) obj, compoundButton, z);
            return;
        }
        if (i2 == 1) {
            BrowserActivity.lambda$showMultiLinkDialog$34((TextView) obj, (EditText) obj2, compoundButton, z);
            return;
        }
        if (i2 == 2) {
            ((GrabberActivity) obj2).lambda$setupHeaderView$12((CheckBox) obj, compoundButton, z);
            return;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                ((mn1) ((ln1) obj2).f9059.get(((kn1) obj).getAdapterPosition())).f9715 = z;
                return;
            } else if (i2 != 5) {
                compoundButton.post(new j((w13) obj2, z, (CheckBox) obj, 8));
                return;
            } else {
                TranslationBottomSheet.lambda$onSheetViewCreated$2((MaterialBetterSpinner) obj2, (TextView) obj, compoundButton, z);
                return;
            }
        }
        d43.m4567((Activity) obj).f11166 = z;
        d43.m4566(d43.f4112).m7591("idm_convert_ts_files_ffmpeg", z);
        xb1 xb1Var = ((xb1) obj2).f16179.f5509;
        fc1 fc1Var = xb1Var.f16182;
        if (fc1.m5345(xb1Var.f16180, z)) {
            xb1Var.notifyDataSetChanged();
        }
    }
}
