package i;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qw implements rw, tw {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f12549;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12550 = 0;

    public qw(ClipData clipData, int i2) {
        this.f12549 = pw.m8262(clipData, i2);
    }

    public qw(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.f12549 = contentInfo;
    }

    @Override // i.rw
    public uw build() {
        return new uw(new qw(((ContentInfo.Builder) this.f12549).build()));
    }

    @Override // i.tw
    public int getFlags() {
        return ((ContentInfo) this.f12549).getFlags();
    }

    @Override // i.tw
    public int getSource() {
        return ((ContentInfo) this.f12549).getSource();
    }

    @Override // i.rw
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f12549).setExtras(bundle);
    }

    @Override // i.rw
    public void setFlags(int i2) {
        ((ContentInfo.Builder) this.f12549).setFlags(i2);
    }

    public String toString() {
        if (this.f12550 != 1) {
            return super.toString();
        }
        return "ContentInfoCompat{" + ((ContentInfo) this.f12549) + "}";
    }

    @Override // i.rw
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void mo8704(Uri uri) {
        ((ContentInfo.Builder) this.f12549).setLinkUri(uri);
    }

    @Override // i.tw
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ClipData mo8705() {
        return ((ContentInfo) this.f12549).getClip();
    }

    @Override // i.tw
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public ContentInfo mo8706() {
        return (ContentInfo) this.f12549;
    }
}
