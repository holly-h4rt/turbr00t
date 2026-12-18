package i;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fc3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final e10 f5523;

    public fc3(Window window, View view) {
        ed1 ed1Var = new ed1(view);
        int i2 = Build.VERSION.SDK_INT;
        this.f5523 = i2 >= 35 ? new dc3(window, ed1Var) : i2 >= 30 ? new dc3(window, ed1Var) : new bc3(window, ed1Var);
    }

    public fc3(WindowInsetsController windowInsetsController) {
        this.f5523 = Build.VERSION.SDK_INT >= 35 ? new dc3(windowInsetsController, new ed1(windowInsetsController)) : new dc3(windowInsetsController, new ed1(windowInsetsController));
    }
}
