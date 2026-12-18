package i;

import java.io.Closeable;
import java.io.Flushable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface nf2 extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    void close();

    void flush();

    dn2 timeout();

    void write(zk zkVar, long j);
}
