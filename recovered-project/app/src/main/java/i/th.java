package i;

import android.security.identity.IdentityCredential;
import android.security.identity.PresentationSession;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class th {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final IdentityCredential f14073;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final PresentationSession f14074;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final KeyAgreement f14075;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final long f14076;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Cipher f14077;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Signature f14078;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Mac f14079;

    public th(long j) {
        this.f14078 = null;
        this.f14077 = null;
        this.f14079 = null;
        this.f14075 = null;
        this.f14073 = null;
        this.f14074 = null;
        this.f14076 = j;
    }

    public th(IdentityCredential identityCredential) {
        this.f14078 = null;
        this.f14077 = null;
        this.f14079 = null;
        this.f14075 = null;
        this.f14073 = identityCredential;
        this.f14074 = null;
        this.f14076 = 0L;
    }

    public th(PresentationSession presentationSession) {
        this.f14078 = null;
        this.f14077 = null;
        this.f14079 = null;
        this.f14075 = null;
        this.f14073 = null;
        this.f14074 = presentationSession;
        this.f14076 = 0L;
    }

    public th(Signature signature) {
        this.f14078 = signature;
        this.f14077 = null;
        this.f14079 = null;
        this.f14075 = null;
        this.f14073 = null;
        this.f14074 = null;
        this.f14076 = 0L;
    }

    public th(Cipher cipher) {
        this.f14078 = null;
        this.f14077 = cipher;
        this.f14079 = null;
        this.f14075 = null;
        this.f14073 = null;
        this.f14074 = null;
        this.f14076 = 0L;
    }

    public th(KeyAgreement keyAgreement) {
        this.f14078 = null;
        this.f14077 = null;
        this.f14079 = null;
        this.f14075 = keyAgreement;
        this.f14073 = null;
        this.f14074 = null;
        this.f14076 = 0L;
    }

    public th(Mac mac) {
        this.f14078 = null;
        this.f14077 = null;
        this.f14079 = mac;
        this.f14075 = null;
        this.f14073 = null;
        this.f14074 = null;
        this.f14076 = 0L;
    }
}
