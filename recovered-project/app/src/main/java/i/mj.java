package i;

import android.view.View;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class mj implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9663;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f9664;

    public /* synthetic */ mj(MaterialEditText materialEditText, int i2) {
        this.f9663 = i2;
        this.f9664 = materialEditText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f9663;
        MaterialEditText materialEditText = this.f9664;
        if (i2 != 0) {
            materialEditText.setEnabled(true);
        } else {
            materialEditText.setEnabled(true);
        }
    }
}
