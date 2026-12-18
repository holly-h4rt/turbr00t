package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class ResolvableApiException extends ApiException {
    public ResolvableApiException(Status status) {
        super(status);
    }

    public PendingIntent getResolution() {
        return getStatus().getResolution();
    }

    public void startResolutionForResult(Activity activity, int i2) {
        getStatus().startResolutionForResult(activity, i2);
    }
}
