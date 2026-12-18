package com.frostwire.jlibtorrent;

import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class IntSeries {
    private final long[] buffer;
    private int end;
    private int head;
    private int size;

    public IntSeries(int i2) {
        this(new long[i2]);
    }

    public IntSeries(long[] jArr) {
        if (jArr == null) {
            jk.m6316("buffer to hold data can't be null");
            throw null;
        }
        if (jArr.length == 0) {
            jk.m6316("buffer to hold data can't be of size 0");
            throw null;
        }
        this.buffer = jArr;
        this.head = -1;
        this.end = -1;
        this.size = 0;
    }

    public void add(long j) {
        int i2 = this.head;
        if (i2 == -1) {
            this.end = 0;
            this.head = 0;
            this.buffer[0] = j;
            this.size = 1;
            return;
        }
        int i3 = this.end + 1;
        long[] jArr = this.buffer;
        int length = jArr.length;
        int i4 = i3 % length;
        this.end = i4;
        jArr[i4] = j;
        if (i4 <= i2) {
            i2 = (i2 + 1) % length;
            this.head = i2;
        }
        if (i2 <= i4) {
            this.size = (i4 - i2) + 1;
        } else {
            this.size = length;
        }
    }

    public long get(int i2) {
        return this.buffer[(this.head + i2) % this.size];
    }

    public long last() {
        int i2 = this.end;
        if (i2 != 0) {
            return this.buffer[i2];
        }
        return 0L;
    }

    public int size() {
        return this.size;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        int i2 = 0;
        while (true) {
            long[] jArr = this.buffer;
            if (i2 >= jArr.length) {
                sb.append(" ]");
                return "{ head: " + this.head + ", end: " + this.end + ", size: " + size() + ", buffer: " + sb.toString() + " }";
            }
            sb.append(jArr[i2]);
            if (i2 != this.buffer.length - 1) {
                sb.append(", ");
            }
            i2++;
        }
    }
}
