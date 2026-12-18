package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.api.Releasable;
import java.io.Closeable;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface DataBuffer<T> extends Iterable<T>, Releasable, Closeable {
    void close();

    T get(int i2);

    int getCount();

    Bundle getMetadata();

    boolean isClosed();

    @Override // java.lang.Iterable
    Iterator<T> iterator();

    default void release() {
        close();
    }

    Iterator<T> singleRefIterator();
}
