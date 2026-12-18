package i;

import acr.browser.lightning.dialog.LightningDialogBuilder;
import android.view.View;
import android.widget.ArrayAdapter;
import com.rengwuxian.materialedittext.MaterialAutoCompleteTextView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class u81 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14487;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialAutoCompleteTextView f14488;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ArrayAdapter f14489;

    public /* synthetic */ u81(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter, int i2) {
        this.f14487 = i2;
        this.f14488 = materialAutoCompleteTextView;
        this.f14489 = arrayAdapter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f14487;
        ArrayAdapter arrayAdapter = this.f14489;
        MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f14488;
        if (i2 != 0) {
            LightningDialogBuilder.lambda$showAddBookmarkDialog$10(materialAutoCompleteTextView, arrayAdapter, view);
        } else {
            LightningDialogBuilder.lambda$showEditBookmarkDialog$4(materialAutoCompleteTextView, arrayAdapter, view);
        }
    }
}
