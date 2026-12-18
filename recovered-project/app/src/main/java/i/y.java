package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class y implements Iterator, t61 {
    private Object nextValue;
    private int state;

    public abstract void computeNext();

    public final void done() {
        this.state = 2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i2 = this.state;
        if (i2 == 0) {
            this.state = 3;
            computeNext();
            if (this.state != 1) {
                return false;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                return false;
            }
            jk.m6316("hasNext called when the iterator is in the FAILED state.");
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        if (r3.state != 1) goto L8;
     */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object next() {
        int i2 = this.state;
        if (i2 != 1) {
            if (i2 != 2) {
                this.state = 3;
                computeNext();
            }
            jw0.m6360();
            return null;
        }
        this.state = 0;
        return this.nextValue;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setNext(Object obj) {
        this.nextValue = obj;
        this.state = 1;
    }
}
