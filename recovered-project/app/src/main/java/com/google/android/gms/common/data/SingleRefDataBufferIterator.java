package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import i.jk;
import i.vs1;
import i.zw1;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {
    private Object zac;

    public SingleRefDataBufferIterator(DataBuffer dataBuffer) {
        super(dataBuffer);
    }

    @Override // com.google.android.gms.common.data.DataBufferIterator, java.util.Iterator
    public final Object next() {
        boolean hasNext = hasNext();
        int i2 = this.zab;
        if (!hasNext) {
            throw new NoSuchElementException(vs1.m9732(new StringBuilder(String.valueOf(i2).length() + 35), "Cannot advance the iterator beyond ", i2));
        }
        int i3 = i2 + 1;
        this.zab = i3;
        if (i3 == 0) {
            Object checkNotNull = Preconditions.checkNotNull(this.zaa.get(0));
            this.zac = checkNotNull;
            if (!(checkNotNull instanceof DataBufferRef)) {
                String valueOf = String.valueOf(checkNotNull.getClass());
                jk.m6318(zw1.m10438(new StringBuilder(valueOf.length() + 44), "DataBuffer reference of type ", valueOf, " is not movable"));
                return null;
            }
        } else {
            ((DataBufferRef) Preconditions.checkNotNull(this.zac)).zaa(this.zab);
        }
        return this.zac;
    }
}
