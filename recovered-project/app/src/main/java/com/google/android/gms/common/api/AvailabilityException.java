package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.internal.Preconditions;
import i.aa;
import i.w9;
import i.x9;
import i.zw1;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AvailabilityException extends Exception {
    private final aa zaa;

    public AvailabilityException(aa aaVar) {
        this.zaa = aaVar;
    }

    public ConnectionResult getConnectionResult(GoogleApi<? extends Api.ApiOptions> googleApi) {
        aa aaVar = this.zaa;
        ApiKey<? extends Api.ApiOptions> apiKey = googleApi.getApiKey();
        Object obj = aaVar.get(apiKey);
        String zaa = apiKey.zaa();
        Preconditions.checkArgument(obj != null, zw1.m10438(new StringBuilder(String.valueOf(zaa).length() + 58), "The given API (", zaa, ") was not part of the availability request."));
        return (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) aaVar.get(apiKey));
    }

    public ConnectionResult getConnectionResult(HasApiKey<? extends Api.ApiOptions> hasApiKey) {
        aa aaVar = this.zaa;
        ApiKey<? extends Api.ApiOptions> apiKey = hasApiKey.getApiKey();
        Object obj = aaVar.get(apiKey);
        String zaa = apiKey.zaa();
        Preconditions.checkArgument(obj != null, zw1.m10438(new StringBuilder(String.valueOf(zaa).length() + 58), "The given API (", zaa, ") was not part of the availability request."));
        return (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) aaVar.get(apiKey));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        aa aaVar = this.zaa;
        Iterator it = ((x9) aaVar.keySet()).iterator();
        boolean z = true;
        while (true) {
            w9 w9Var = (w9) it;
            if (!w9Var.hasNext()) {
                break;
            }
            ApiKey apiKey = (ApiKey) w9Var.next();
            ConnectionResult connectionResult = (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) aaVar.get(apiKey));
            z &= !connectionResult.isSuccess();
            String zaa = apiKey.zaa();
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(zaa).length() + 2 + valueOf.length());
            sb.append(zaa);
            sb.append(": ");
            sb.append(valueOf);
            arrayList.add(sb.toString());
        }
        return (z ? "None of the queried APIs are available. " : "Some of the queried APIs are unavailable. ") + TextUtils.join("; ", arrayList);
    }
}
