package i;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class g63 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static uw m5489(View view, uw uwVar) {
        ContentInfo mo8706 = uwVar.f14906.mo8706();
        Objects.requireNonNull(mo8706);
        ContentInfo performReceiveContent = view.performReceiveContent(mo8706);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent != mo8706 ? new uw(new qw(performReceiveContent)) : uwVar;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String[] m5490(View view) {
        return view.getReceiveContentMimeTypes();
    }
}
