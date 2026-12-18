package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class c31 extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f3549;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.c31, java.io.IOException] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static c31 m3903() {
        return new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.c31, java.io.IOException] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static c31 m3904() {
        return new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.b31, java.io.IOException] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static b31 m3905() {
        return new IOException("Protocol message tag had invalid wire type.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.c31, java.io.IOException] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static c31 m3906() {
        return new IOException("Protocol message had invalid UTF-8.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.c31, java.io.IOException] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static c31 m3907() {
        return new IOException("CodedInputStream encountered a malformed varint.");
    }
}
