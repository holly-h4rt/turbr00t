package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import i.vs1;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DataBufferIterator<T> implements Iterator<T> {
    protected final DataBuffer zaa;
    protected int zab = -1;

    public DataBufferIterator(DataBuffer dataBuffer) {
        this.zaa = (DataBuffer) Preconditions.checkNotNull(dataBuffer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zab < this.zaa.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            int i2 = this.zab;
            throw new NoSuchElementException(vs1.m9732(new StringBuilder(String.valueOf(i2).length() + 35), "Cannot advance the iterator beyond ", i2));
        }
        DataBuffer dataBuffer = this.zaa;
        int i3 = this.zab + 1;
        this.zab = i3;
        return dataBuffer.get(i3);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
