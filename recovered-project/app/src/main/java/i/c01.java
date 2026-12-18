package i;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface c01 {
    void close();

    Activity getActivity2();

    View getAnchorView();

    View getDecorView();

    View getElevatedAnchorView();

    Fragment getFragment();

    boolean isActivityDestroyed();

    boolean isDarkTheme();

    void setDisableBackPress(boolean z);
}
