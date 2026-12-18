package i;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import java.nio.ByteBuffer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hf0 extends InputConnectionWrapper {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final hq f6622;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final TextView f6623;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf0(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        hq hqVar = new hq(17);
        this.f6623 = textView;
        this.f6622 = hqVar;
        if (af0.f2696 != null) {
            af0 m3466 = af0.m3466();
            if (m3466.m3470() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            ve0 ve0Var = m3466.f2698;
            ve0Var.getClass();
            Bundle bundle = editorInfo.extras;
            tl1 tl1Var = (tl1) ve0Var.f15207.f11547;
            int m3971 = tl1Var.m3971(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", m3971 != 0 ? ((ByteBuffer) tl1Var.f3721).getInt(m3971 + tl1Var.f3719) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i2, int i3) {
        Editable editableText = this.f6623.getEditableText();
        this.f6622.getClass();
        return hq.m5877(this, editableText, i2, i3, false) || super.deleteSurroundingText(i2, i3);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        Editable editableText = this.f6623.getEditableText();
        this.f6622.getClass();
        return hq.m5877(this, editableText, i2, i3, true) || super.deleteSurroundingTextInCodePoints(i2, i3);
    }
}
