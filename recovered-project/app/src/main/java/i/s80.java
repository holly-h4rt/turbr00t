package i;

import com.aspsine.multithreaddownload.DownloadInfo;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s80 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public DownloadInfo f13383;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f13384;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public List f13385;

    public s80(DownloadInfo downloadInfo, List list) {
        this.f13383 = downloadInfo;
        this.f13385 = list;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final DownloadInfo m9108() {
        return this.f13383;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9109() {
        this.f13383 = null;
        List list = this.f13385;
        if (list != null) {
            list.clear();
            this.f13385 = null;
        }
    }
}
