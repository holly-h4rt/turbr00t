package i;

import android.net.Uri;
import java.io.File;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n12 extends f80 {
    private File mFile;

    public n12(File file) {
        super(null);
        this.mFile = file;
    }

    @Override // i.f80
    /* renamed from: ۦۖ۫ */
    public final Uri mo2273() {
        return Uri.fromFile(this.mFile);
    }
}
