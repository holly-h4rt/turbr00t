package com.google.android.gms.common;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final /* synthetic */ class zac implements SuccessContinuation {
    static final /* synthetic */ zac zaa = new zac();

    private /* synthetic */ zac() {
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final /* synthetic */ Task then(Object obj) {
        String str = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_PACKAGE;
        return Tasks.forResult(null);
    }
}
