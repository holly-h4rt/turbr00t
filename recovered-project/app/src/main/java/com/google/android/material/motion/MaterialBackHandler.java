package com.google.android.material.motion;

import i.fc;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface MaterialBackHandler {
    void cancelBackProgress();

    void handleBackInvoked();

    void startBackProgress(fc fcVar);

    void updateBackProgress(fc fcVar);
}
