package i;

import android.util.Base64InputStream;
import java.io.InputStreamReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zc extends InputStreamReader {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ we f17234;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(Base64InputStream base64InputStream, we weVar) {
        super(base64InputStream);
        this.f17234 = weVar;
    }

    @Override // java.io.InputStreamReader, java.io.Reader
    public final int read(char[] cArr, int i2, int i3) {
        if (!this.f17234.isCancelled()) {
            return super.read(cArr, i2, i3);
        }
        vk0.m9708("Backup restore cancelled");
        return 0;
    }
}
