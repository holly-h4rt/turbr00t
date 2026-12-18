package i;

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface k01 {
    Bitmap getIconBitmap();

    String getIconKey();

    int getIconResDark();

    int getIconResLight();

    CharSequence getName(Context context);

    boolean isDisabled();

    boolean isSelected();

    k01 setIconBitmap(Bitmap bitmap);

    void setOrderId(int i2);

    void setSelected(boolean z);
}
