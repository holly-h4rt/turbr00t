package i;

import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface zj2 {
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    static String m10391(String str) {
        m10392();
        if (str == null || str.isEmpty()) {
            return "";
        }
        String[] split = str.replace("\r\n", "\n").replace('\r', '\n').replaceAll("(?i)&nbsp;", " ").replaceAll("(?i)&lt;", "<").replaceAll("(?i)&gt;", ">").replaceAll("(?i)&amp;", "&").replaceAll("(?i)&quot;", "\"").replaceAll("[\u200b\u200c\u200d\ufeff\u00ad\u2028\u2029]", "").replace((char) 160, ' ').replace((char) 8239, ' ').replace((char) 8199, ' ').replace((char) 8201, ' ').replace((char) 12288, ' ').replace('\t', ' ').replaceAll("<[^>]+>", "").replaceAll(" {2,}", " ").split("\n", -1);
        StringBuilder sb = new StringBuilder();
        for (String str2 : split) {
            String trim = str2.trim();
            if (!trim.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(trim);
            }
        }
        return sb.toString().trim();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    static void m10392() {
        if (Thread.currentThread().isInterrupted()) {
            throw new CancellationException();
        }
    }

    /* renamed from: ۦۖۚ */
    List mo3977(byte[] bArr);

    /* renamed from: ۦۖۡ */
    default void mo3978() {
    }

    /* renamed from: ۦۖۢ */
    default void mo5943(xj2 xj2Var) {
    }
}
