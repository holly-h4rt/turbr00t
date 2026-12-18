package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.IntentSender;
import androidx.activity.result.IntentSenderRequest;
import i.x2;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class zaa implements DialogInterface.OnClickListener {
    final /* synthetic */ Activity zaa;
    final /* synthetic */ int zab;
    final /* synthetic */ x2 zac;
    final /* synthetic */ GoogleApiAvailability zad;

    public zaa(GoogleApiAvailability googleApiAvailability, Activity activity, int i2, x2 x2Var) {
        this.zaa = activity;
        this.zab = i2;
        this.zac = x2Var;
        Objects.requireNonNull(googleApiAvailability);
        this.zad = googleApiAvailability;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        dialogInterface.dismiss();
        PendingIntent errorResolutionPendingIntent = this.zad.getErrorResolutionPendingIntent(this.zaa, this.zab, 0);
        if (errorResolutionPendingIntent != null) {
            IntentSender intentSender = errorResolutionPendingIntent.getIntentSender();
            intentSender.getClass();
            this.zac.mo4195(new IntentSenderRequest(intentSender, null, 0, 0));
        }
    }
}
