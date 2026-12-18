package i;

import acr.browser.lightning.activity.ManualFilterSourceActivity;
import acr.browser.lightning.fragment.MediaSettingsFragment;
import android.view.View;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.google.android.datatransport.Transformer;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.rengwuxian.materialedittext.MaterialEditText;
import i.ab2;
import idm.internet.download.manager.MainActivity;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class hb1 implements ki1, li1, ji1, OnFailureListener, hi1, ShapeAppearanceModel.CornerSizeUnaryOperator, Transformer, eu {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f6559;

    public /* synthetic */ hb1(int i2) {
        this.f6559 = i2;
    }

    /* renamed from: ۦۖ۠ */
    public static /* synthetic */ void m5790(Object obj, String str) {
        throw new IOException(ab2.AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖۡ */
    public static /* synthetic */ void m5791(String str, f61 f61Var) {
        throw new ri2(str, f61Var);
    }

    @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
    public CornerSize apply(CornerSize cornerSize) {
        CornerSize lambda$setShapeAppearanceModel$0;
        lambda$setShapeAppearanceModel$0 = MaskableFrameLayout.lambda$setShapeAppearanceModel$0(cornerSize);
        return lambda$setShapeAppearanceModel$0;
    }

    @Override // com.google.android.datatransport.Transformer
    public Object apply(Object obj) {
        return ((MessagingClientEventExtension) obj).toByteArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0010. Please report as an issue. */
    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f6559;
        if (i2 != 2 && i2 != 3) {
            if (i2 == 20) {
                mi1Var.dismiss();
                return;
            }
            if (i2 == 22) {
                mi1Var.dismiss();
                return;
            }
            switch (i2) {
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    break;
                case 11:
                    int i3 = MainActivity.f17890;
                    MaterialEditText materialEditText = mi1Var.f9660;
                    if (materialEditText != null) {
                        materialEditText.setText("");
                        return;
                    }
                    return;
                case 12:
                case 13:
                case 14:
                case 15:
                    mi1Var.dismiss();
                default:
                    mi1Var.dismiss();
                    return;
            }
        }
        int i4 = MainActivity.f17890;
        mi1Var.dismiss();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        exc.printStackTrace();
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        if (this.f6559 != 19) {
            ManualFilterSourceActivity.lambda$editRecords$5(mi1Var, charSequence);
        } else {
            ManualFilterSourceActivity.lambda$showManualFilterSourceAddCombinedInfo$2(mi1Var, charSequence);
        }
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        boolean lambda$showPersistSettingsDialog$0;
        int i2 = this.f6559;
        if (i2 == 4) {
            int i3 = MainActivity.f17890;
            return false;
        }
        if (i2 == 16) {
            return false;
        }
        lambda$showPersistSettingsDialog$0 = MediaSettingsFragment.lambda$showPersistSettingsDialog$0(mi1Var, numArr, charSequenceArr);
        return lambda$showPersistSettingsDialog$0;
    }

    @Override // i.eu
    /* renamed from: ۦۖۨ */
    public void mo3540(Object obj) {
        try {
            ((xm) obj).cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        if (this.f6559 != 1) {
            AlphanumComparator alphanumComparator = jk1.f7859;
        } else {
            int i3 = MainActivity.f17890;
        }
        return false;
    }
}
