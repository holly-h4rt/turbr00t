package i;

import java.io.OutputStream;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface i52 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    static a11 m6020(y01 y01Var, byte[] bArr) {
        return new a11(y01Var, bArr);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    static a11 m6021(y01 y01Var, String str) {
        return new a11(y01Var, str == null ? null : str.getBytes("UTF-8"));
    }

    long contentLength();

    List getAdditionalContent();

    byte[] getContent();

    bk1 getContentType();

    default void writeTo(OutputStream outputStream) {
        if (getContent() != null) {
            outputStream.write(getContent());
        }
        if (getAdditionalContent() != null) {
            for (byte[] bArr : getAdditionalContent()) {
                if (bArr != null) {
                    outputStream.write(bArr);
                }
            }
        }
    }
}
