package com.google.android.gms.cloudmessaging;

import android.content.Context;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class CloudMessaging {
    private CloudMessaging() {
    }

    public static CloudMessagingClient getClient(Context context) {
        return new com.google.android.gms.internal.cloudmessaging.zzm(context);
    }
}
