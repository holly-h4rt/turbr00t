package i;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.IntentSenderRequest;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qt extends e3 {

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ tt f12504;

    public qt(tt ttVar) {
        this.f12504 = ttVar;
    }

    @Override // i.e3
    /* renamed from: ۦۖۨ */
    public final void mo5067(int i2, v2 v2Var, Object obj) {
        Bundle bundle;
        int i3;
        Handler handler;
        j3 j3Var;
        v2Var.getClass();
        tt ttVar = this.f12504;
        e1 mo9604 = v2Var.mo9604(ttVar, obj);
        if (mo9604 == null) {
            Intent mo9605 = v2Var.mo9605(ttVar, obj);
            if (mo9605.getExtras() != null) {
                Bundle extras = mo9605.getExtras();
                extras.getClass();
                if (extras.getClassLoader() == null) {
                    mo9605.setExtrasClassLoader(ttVar.getClassLoader());
                }
            }
            if (mo9605.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundle = mo9605.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                mo9605.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundle = null;
            }
            Bundle bundle2 = bundle;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(mo9605.getAction())) {
                String[] stringArrayExtra = mo9605.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                q2.m8304(ttVar, stringArrayExtra, i2);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(mo9605.getAction())) {
                ttVar.startActivityForResult(mo9605, i2, bundle2);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) mo9605.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                intentSenderRequest.getClass();
                i3 = i2;
            } catch (IntentSender.SendIntentException e) {
                e = e;
                i3 = i2;
            }
            try {
                ttVar.startIntentSenderForResult(intentSenderRequest.f583, i3, intentSenderRequest.f584, intentSenderRequest.f586, intentSenderRequest.f585, 0, bundle2);
                return;
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                handler = new Handler(Looper.getMainLooper());
                j3Var = new j3(this, i3, e, 3);
                handler.post(j3Var);
            }
        }
        handler = new Handler(Looper.getMainLooper());
        j3Var = new j3(this, i2, mo9604, 2);
        handler.post(j3Var);
    }
}
