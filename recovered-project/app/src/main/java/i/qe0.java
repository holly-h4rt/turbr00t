package i;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.inputmethod.EditorInfo;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class qe0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String[] f12266 = new String[0];

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m8480(EditorInfo editorInfo, String[] strArr) {
        editorInfo.contentMimeTypes = strArr;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String[] m8481(EditorInfo editorInfo) {
        String[] strArr = editorInfo.contentMimeTypes;
        return strArr != null ? strArr : f12266;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m8482(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }
}
