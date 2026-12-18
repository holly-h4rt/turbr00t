package acr.browser.lightning.utils;

import acr.browser.lightning.adapters.ShortcutMenuStripAdapter;
import android.view.View;
import com.aspsine.multithreaddownload.core.MenuStripInfo;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface MenuStripCallback {
    void onClick(ShortcutMenuStripAdapter shortcutMenuStripAdapter, View view, int i2, MenuStripInfo menuStripInfo);

    boolean onLongClick(ShortcutMenuStripAdapter shortcutMenuStripAdapter, View view, int i2, MenuStripInfo menuStripInfo);
}
