package i;

import android.content.Context;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface w52 extends xm, Closeable {
    void O(String str);

    w52 body();

    void close();

    String getAdditionalHeaders();

    String getContentEncoding();

    String getContentType();

    String header(String str);

    w52 headers();

    String message();

    z01 request();

    /* renamed from: ۥۡ۬ۗ */
    InputStream mo8306();

    /* renamed from: ۦۖۜ */
    default boolean mo8307() {
        return false;
    }

    /* renamed from: ۦۖۡ */
    String mo8308(String str);

    /* renamed from: ۦۖۤ */
    void mo8310();

    /* renamed from: ۦۖۥ */
    boolean mo8311();

    /* renamed from: ۦۖۦ */
    boolean mo8312(boolean z);

    /* renamed from: ۦۖۧ */
    int mo8313();

    /* renamed from: ۦۗۗ */
    String mo8314(String str);

    /* renamed from: ۦۗۘ */
    String mo8315();

    /* renamed from: ۦۗۚ */
    InputStream mo8316();

    /* renamed from: ۦۗۛ */
    String mo8317();

    /* renamed from: ۦۗ۟ */
    void mo8318(Context context);

    /* renamed from: ۦۗۡ */
    int mo8319();

    /* renamed from: ۦۗ۬ */
    void mo8320(int i2);

    /* renamed from: ۦۘۖ */
    void mo8321();

    /* renamed from: ۦۘۘ */
    void mo8322(Context context);

    /* renamed from: ۦۘۚ */
    boolean mo8323();

    /* renamed from: ۦۘۛ */
    String mo8324(int i2);

    /* renamed from: ۦۘۜ */
    String mo8325();

    /* renamed from: ۦۘ۠ */
    Map mo8326();

    /* renamed from: ۦۘۢ */
    w52 mo8327(Map map);

    /* renamed from: ۦۘۤ */
    default boolean mo8328() {
        return false;
    }

    /* renamed from: ۦۘۦ */
    boolean mo8329();

    /* renamed from: ۦۘۨ */
    void mo8330(ByteArrayInputStream byteArrayInputStream, String str);

    /* renamed from: ۦۘ۫ */
    void mo8331(String str);

    /* renamed from: ۦۙ۫ */
    byte[] mo8332();
}
