package com.dropbox.core.v2.callbacks;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface DbxGlobalCallbackFactory {
    DbxNetworkErrorCallback createNetworkErrorCallback(String str);

    <T> DbxRouteErrorCallback<T> createRouteErrorCallback(String str, T t);
}
