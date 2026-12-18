package i;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface kl extends fg2, ReadableByteChannel {
    InputStream inputStream();

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j);

    /* renamed from: ۦۖۚ */
    xl mo3603(long j);

    /* renamed from: ۦۗۥ */
    String mo3609(long j);

    /* renamed from: ۦۗ۫ */
    byte[] mo3611();

    /* renamed from: ۦۘ۟ */
    void mo3612(long j);
}
