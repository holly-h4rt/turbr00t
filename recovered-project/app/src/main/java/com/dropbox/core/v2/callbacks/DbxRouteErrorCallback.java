package com.dropbox.core.v2.callbacks;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class DbxRouteErrorCallback<T> implements Runnable {
    private T routeError = null;

    public T getRouteError() {
        return this.routeError;
    }

    public void setRouteError(T t) {
        this.routeError = t;
    }
}
