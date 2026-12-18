package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import i.f80;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
class TreeDocumentFile extends f80 {
    private Context mContext;
    private Uri mUri;

    public TreeDocumentFile(f80 f80Var, Context context, Uri uri) {
        super(f80Var);
        this.mContext = context;
        this.mUri = uri;
    }

    @Override // i.f80
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Uri mo2273() {
        return this.mUri;
    }
}
