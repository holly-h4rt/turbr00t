package i;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import i.ab2;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sw implements rw, tw {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Uri f13632;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Bundle f13633;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f13634;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ClipData f13635;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13636 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f13637;

    public /* synthetic */ sw() {
    }

    public sw(sw swVar) {
        ClipData clipData = swVar.f13635;
        clipData.getClass();
        this.f13635 = clipData;
        int i2 = swVar.f13637;
        if (i2 < 0) {
            Locale locale = Locale.US;
            jk.m6316("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (i2 > 5) {
            Locale locale2 = Locale.US;
            jk.m6316("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.f13637 = i2;
        int i3 = swVar.f13634;
        if ((i3 & 1) != i3) {
            throw new IllegalArgumentException(ab2.AnonymousClass0.m("Requested flags 0x", Integer.toHexString(i3), ", but only 0x1 are allowed"));
        }
        this.f13634 = i3;
        this.f13632 = swVar.f13632;
        this.f13633 = swVar.f13633;
    }

    @Override // i.rw
    public uw build() {
        return new uw(new sw(this));
    }

    @Override // i.tw
    public int getFlags() {
        return this.f13634;
    }

    @Override // i.tw
    public int getSource() {
        return this.f13637;
    }

    @Override // i.rw
    public void setExtras(Bundle bundle) {
        this.f13633 = bundle;
    }

    @Override // i.rw
    public void setFlags(int i2) {
        this.f13634 = i2;
    }

    public String toString() {
        String str;
        if (this.f13636 != 1) {
            return super.toString();
        }
        Uri uri = this.f13632;
        StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
        sb.append(this.f13635.getDescription());
        sb.append(", source=");
        int i2 = this.f13637;
        sb.append(i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? String.valueOf(i2) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
        sb.append(", flags=");
        int i3 = this.f13634;
        sb.append((i3 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i3));
        if (uri == null) {
            str = "";
        } else {
            str = ", hasLinkUri(" + uri.toString().length() + ")";
        }
        sb.append(str);
        return vs1.m9757(sb, this.f13633 != null ? ", hasExtras" : "", "}");
    }

    @Override // i.rw
    /* renamed from: ۦۖۨ */
    public void mo8704(Uri uri) {
        this.f13632 = uri;
    }

    @Override // i.tw
    /* renamed from: ۦۖ۫ */
    public ClipData mo8705() {
        return this.f13635;
    }

    @Override // i.tw
    /* renamed from: ۦۖ۬ */
    public ContentInfo mo8706() {
        return null;
    }
}
