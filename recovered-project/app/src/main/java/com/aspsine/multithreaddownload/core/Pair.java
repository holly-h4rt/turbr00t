package com.aspsine.multithreaddownload.core;

import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class Pair<S, T> {

    @md2("key")
    @xh0
    private S key;

    @md2("value")
    @xh0
    private T value;

    public Pair() {
    }

    public Pair(S s) {
        this.key = s;
        this.value = null;
    }

    public Pair(S s, T t) {
        this.key = s;
        this.value = t;
    }

    public S getKey() {
        return this.key;
    }

    public T getValue() {
        return this.value;
    }

    public void setKey(S s) {
        this.key = s;
    }

    public void setValue(T t) {
        this.value = t;
    }
}
