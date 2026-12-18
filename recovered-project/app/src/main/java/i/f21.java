package i;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f21 implements g21 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final InputContentInfo f5330;

    public f21(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f5330 = new InputContentInfo(uri, clipDescription, uri2);
    }

    public f21(Object obj) {
        this.f5330 = (InputContentInfo) obj;
    }

    @Override // i.g21
    public final ClipDescription getDescription() {
        return this.f5330.getDescription();
    }

    @Override // i.g21
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Uri mo5256() {
        return this.f5330.getLinkUri();
    }

    @Override // i.g21
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Object mo5257() {
        return this.f5330;
    }

    @Override // i.g21
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Uri mo5258() {
        return this.f5330.getContentUri();
    }

    @Override // i.g21
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo5259() {
        this.f5330.requestPermission();
    }
}
