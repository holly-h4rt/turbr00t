package i;

import acr.browser.lightning.dialog.LightningDialogBuilder;
import android.widget.ArrayAdapter;
import com.rengwuxian.materialedittext.MaterialAutoCompleteTextView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class s81 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13386;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialAutoCompleteTextView f13387;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ArrayAdapter f13388;

    public /* synthetic */ s81(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter, int i2) {
        this.f13386 = i2;
        this.f13387 = materialAutoCompleteTextView;
        this.f13388 = arrayAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f13386;
        MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f13387;
        ArrayAdapter arrayAdapter = this.f13388;
        if (i2 == 0) {
            LightningDialogBuilder.lambda$showEditBookmarkDialog$3(materialAutoCompleteTextView, arrayAdapter);
            return;
        }
        if (i2 == 1) {
            LightningDialogBuilder.lambda$showAddBookmarkDialog$9(materialAutoCompleteTextView, arrayAdapter);
        } else if (i2 != 2) {
            LightningDialogBuilder.lambda$showAddBookmarkDialog$7(materialAutoCompleteTextView, arrayAdapter);
        } else {
            LightningDialogBuilder.lambda$showEditBookmarkDialog$1(materialAutoCompleteTextView, arrayAdapter);
        }
    }
}
