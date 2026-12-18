package i;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface n01 {
    Bitmap getIconBitmap();

    Drawable getIconDrawable();

    CharSequence getName();

    CharSequence getSubName();

    boolean isMatch(Pattern pattern);

    boolean isSelected();

    void setSelected(boolean z);
}
