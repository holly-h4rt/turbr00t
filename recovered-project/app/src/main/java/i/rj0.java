package i;

import java.io.File;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rj0 extends p71 implements lq0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f12940;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Serializable f12941;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj0(int i2, Serializable serializable) {
        super(0);
        this.f12940 = i2;
        this.f12941 = serializable;
    }

    @Override // i.lq0
    public final Object invoke() {
        if (this.f12940 == 0) {
            Object obj = sj0.f13498;
            File file = (File) this.f12941;
            synchronized (obj) {
                sj0.f13499.remove(file.getAbsolutePath());
            }
            return zw2.f17509;
        }
        File file2 = (File) ((jx1) this.f12941).invoke();
        String name = file2.getName();
        name.getClass();
        int m3984 = cj2.m3984(name, '.', 0, 6);
        if (!(m3984 != -1 ? name.substring(m3984 + 1, name.length()) : "").equals("preferences_pb")) {
            l50.m6676(file2, "File extension for file: ", " does not match required extension for Preferences file: preferences_pb");
            return null;
        }
        File absoluteFile = file2.getAbsoluteFile();
        absoluteFile.getClass();
        return absoluteFile;
    }
}
