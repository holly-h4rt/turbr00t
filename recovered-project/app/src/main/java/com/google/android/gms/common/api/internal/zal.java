package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import i.aa;
import i.df2;
import java.util.Iterator;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zal {
    private int zad;
    private final aa zab = new df2(0);
    private final TaskCompletionSource zac = new TaskCompletionSource();
    private boolean zae = false;
    private final aa zaa = new df2(0);

    /* JADX WARN: Type inference failed for: r0v0, types: [i.df2, i.aa] */
    /* JADX WARN: Type inference failed for: r0v2, types: [i.df2, i.aa] */
    public zal(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zaa.put(((HasApiKey) it.next()).getApiKey(), null);
        }
        this.zad = this.zaa.f4431;
    }

    public final Set zaa() {
        return this.zaa.keySet();
    }

    public final Task zab() {
        return this.zac.getTask();
    }

    public final void zac(ApiKey apiKey, ConnectionResult connectionResult, String str) {
        aa aaVar = this.zaa;
        aaVar.put(apiKey, connectionResult);
        aa aaVar2 = this.zab;
        aaVar2.put(apiKey, str);
        this.zad--;
        if (!connectionResult.isSuccess()) {
            this.zae = true;
        }
        if (this.zad == 0) {
            if (!this.zae) {
                this.zac.setResult(aaVar2);
            } else {
                this.zac.setException(new AvailabilityException(aaVar));
            }
        }
    }
}
