package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import i.df2;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zax implements zabv {
    private final Context zaa;
    private final zaaz zab;
    private final Looper zac;
    private final zabd zad;
    private final zabd zae;
    private final Map zaf;
    private final Api.Client zah;
    private Bundle zai;
    private final Lock zam;
    private final Set zag = Collections.newSetFromMap(new WeakHashMap());
    private ConnectionResult zaj = null;
    private ConnectionResult zak = null;
    private boolean zal = false;
    private int zan = 0;

    /* JADX WARN: Type inference failed for: r15v1, types: [i.df2, java.util.Map] */
    private zax(Context context, zaaz zaazVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map map, Map map2, ClientSettings clientSettings, Api.AbstractClientBuilder abstractClientBuilder, Api.Client client, ArrayList arrayList, ArrayList arrayList2, Map map3, Map map4) {
        byte[] bArr = null;
        this.zaa = context;
        this.zab = zaazVar;
        this.zam = lock;
        this.zac = looper;
        this.zah = client;
        this.zad = new zabd(context, zaazVar, lock, looper, googleApiAvailabilityLight, map2, null, map4, null, arrayList2, new zav(this, bArr));
        this.zae = new zabd(context, zaazVar, lock, looper, googleApiAvailabilityLight, map, clientSettings, map3, abstractClientBuilder, arrayList, new zaw(this, bArr));
        ?? df2Var = new df2(0);
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            df2Var.put((Api.AnyClientKey) it.next(), this.zad);
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            df2Var.put((Api.AnyClientKey) it2.next(), this.zae);
        }
        this.zaf = Collections.unmodifiableMap(df2Var);
    }

    private final void zaA() {
        Set set = this.zag;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((SignInConnectionListener) it.next()).onComplete();
        }
        set.clear();
    }

    private final boolean zaB() {
        ConnectionResult connectionResult = this.zak;
        return connectionResult != null && connectionResult.getErrorCode() == 4;
    }

    private final boolean zaC(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        zabd zabdVar = (zabd) this.zaf.get(apiMethodImpl.getClientKey());
        Preconditions.checkNotNull(zabdVar, "GoogleApiClient is not configured to use the API required for this call.");
        return zabdVar.equals(this.zae);
    }

    private final PendingIntent zaD() {
        Api.Client client = this.zah;
        if (client == null) {
            return null;
        }
        return com.google.android.gms.internal.base.zak.zaa(this.zaa, System.identityHashCode(this.zab), client.getSignInIntent(), com.google.android.gms.internal.base.zak.zaa | 134217728);
    }

    private static boolean zaE(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.isSuccess();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c6, code lost:
    
        i.jk.m6318(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return null;
     */
    /* JADX WARN: Type inference failed for: r13v0, types: [i.df2, java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v0, types: [i.df2, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v0, types: [i.df2, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v0, types: [i.df2, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zax zaa(Context context, zaaz zaazVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map map, ClientSettings clientSettings, Map map2, Api.AbstractClientBuilder abstractClientBuilder, ArrayList arrayList) {
        String str;
        ?? df2Var = new df2(0);
        ?? df2Var2 = new df2(0);
        Api.Client client = null;
        for (Map.Entry entry : map.entrySet()) {
            Api.Client client2 = (Api.Client) entry.getValue();
            if (true == client2.providesSignIn()) {
                client = client2;
            }
            boolean requiresSignIn = client2.requiresSignIn();
            Api.AnyClientKey anyClientKey = (Api.AnyClientKey) entry.getKey();
            if (requiresSignIn) {
                df2Var.put(anyClientKey, client2);
            } else {
                df2Var2.put(anyClientKey, client2);
            }
        }
        Preconditions.checkState(!df2Var.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ?? df2Var3 = new df2(0);
        ?? df2Var4 = new df2(0);
        Iterator it = map2.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    zas zasVar = (zas) arrayList.get(i2);
                    Api api = zasVar.zaa;
                    if (df2Var3.containsKey(api)) {
                        arrayList2.add(zasVar);
                    } else if (df2Var4.containsKey(api)) {
                        arrayList3.add(zasVar);
                    } else {
                        str = "Each ClientCallbacks must have a corresponding API in the isOptionalMap";
                    }
                }
                return new zax(context, zaazVar, lock, looper, googleApiAvailabilityLight, df2Var, df2Var2, clientSettings, abstractClientBuilder, client, arrayList2, arrayList3, df2Var3, df2Var4);
            }
            Api api2 = (Api) it.next();
            Api.AnyClientKey zac = api2.zac();
            if (!df2Var.containsKey(zac)) {
                if (!df2Var2.containsKey(zac)) {
                    str = "Each API in the isOptionalMap must have a corresponding client in the clients map.";
                    break;
                }
                df2Var4.put(api2, (Boolean) map2.get(api2));
            } else {
                df2Var3.put(api2, (Boolean) map2.get(api2));
            }
        }
    }

    private final void zaz(ConnectionResult connectionResult) {
        int i2 = this.zan;
        if (i2 != 1) {
            if (i2 != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.zan = 0;
            }
            this.zab.zab(connectionResult);
        }
        zaA();
        this.zan = 0;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final BaseImplementation.ApiMethodImpl zab(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        zabd zabdVar;
        if (!zaC(apiMethodImpl)) {
            zabdVar = this.zad;
        } else {
            if (zaB()) {
                apiMethodImpl.setFailedResult(new Status(4, (String) null, zaD()));
                return apiMethodImpl;
            }
            zabdVar = this.zae;
        }
        zabdVar.zab(apiMethodImpl);
        return apiMethodImpl;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final BaseImplementation.ApiMethodImpl zac(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        zabd zabdVar;
        if (!zaC(apiMethodImpl)) {
            zabdVar = this.zad;
        } else {
            if (zaB()) {
                apiMethodImpl.setFailedResult(new Status(4, (String) null, zaD()));
                return apiMethodImpl;
            }
            zabdVar = this.zae;
        }
        return zabdVar.zac(apiMethodImpl);
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final ConnectionResult zad(Api api) {
        Object obj = this.zaf.get(api.zac());
        zabd zabdVar = this.zae;
        return Objects.equal(obj, zabdVar) ? zaB() ? new ConnectionResult(4, zaD()) : zabdVar.zad(api) : this.zad.zad(api);
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zae() {
        this.zan = 2;
        this.zal = false;
        this.zak = null;
        this.zaj = null;
        this.zad.zae();
        this.zae.zae();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final ConnectionResult zaf() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final ConnectionResult zag(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zah() {
        this.zak = null;
        this.zaj = null;
        this.zan = 0;
        this.zad.zah();
        this.zae.zah();
        zaA();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r2.zan != 1) goto L11;
     */
    @Override // com.google.android.gms.common.api.internal.zabv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zai() {
        boolean z;
        this.zam.lock();
        try {
            if (this.zad.zai()) {
                z = true;
                if (!this.zae.zai() && !zaB()) {
                }
                return z;
            }
            z = false;
            return z;
        } finally {
            this.zam.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final boolean zaj() {
        this.zam.lock();
        try {
            return this.zan == 2;
        } finally {
            this.zam.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final boolean zak(SignInConnectionListener signInConnectionListener) {
        boolean z;
        this.zam.lock();
        try {
            if (zaj() || zai()) {
                zabd zabdVar = this.zae;
                if (!zabdVar.zai()) {
                    this.zag.add(signInConnectionListener);
                    z = true;
                    if (this.zan == 0) {
                        this.zan = 1;
                    }
                    this.zak = null;
                    zabdVar.zae();
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.zam.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zal() {
        this.zad.zal();
        this.zae.zal();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zam() {
        this.zam.lock();
        try {
            boolean zaj = zaj();
            this.zae.zah();
            this.zak = new ConnectionResult(4);
            if (zaj) {
                new com.google.android.gms.internal.base.zao(this.zac).post(new zau(this));
            } else {
                zaA();
            }
        } finally {
            this.zam.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zan(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.zae.zan(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.zad.zan(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final /* synthetic */ void zao() {
        ConnectionResult connectionResult;
        ConnectionResult connectionResult2;
        if (!zaE(this.zaj)) {
            if (this.zaj == null || !zaE(this.zak)) {
                connectionResult = this.zaj;
                if (connectionResult == null || (connectionResult2 = this.zak) == null) {
                    return;
                }
                if (this.zae.zaf < this.zad.zaf) {
                    connectionResult = connectionResult2;
                }
            } else {
                this.zae.zah();
                connectionResult = (ConnectionResult) Preconditions.checkNotNull(this.zaj);
            }
            zaz(connectionResult);
            return;
        }
        if (!zaE(this.zak) && !zaB()) {
            ConnectionResult connectionResult3 = this.zak;
            if (connectionResult3 != null) {
                if (this.zan == 1) {
                    zaA();
                    return;
                } else {
                    zaz(connectionResult3);
                    this.zad.zah();
                    return;
                }
            }
            return;
        }
        int i2 = this.zan;
        if (i2 != 1) {
            if (i2 != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                this.zan = 0;
            }
            ((zaaz) Preconditions.checkNotNull(this.zab)).zaa(this.zai);
        }
        zaA();
        this.zan = 0;
    }

    public final /* synthetic */ void zap(int i2, boolean z) {
        this.zab.zac(i2, z);
        this.zak = null;
        this.zaj = null;
    }

    public final /* synthetic */ void zaq(Bundle bundle) {
        Bundle bundle2 = this.zai;
        if (bundle2 == null) {
            this.zai = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    public final /* synthetic */ zabd zar() {
        return this.zad;
    }

    public final /* synthetic */ zabd zas() {
        return this.zae;
    }

    public final /* synthetic */ void zat(ConnectionResult connectionResult) {
        this.zaj = connectionResult;
    }

    public final /* synthetic */ ConnectionResult zau() {
        return this.zak;
    }

    public final /* synthetic */ void zav(ConnectionResult connectionResult) {
        this.zak = connectionResult;
    }

    public final /* synthetic */ boolean zaw() {
        return this.zal;
    }

    public final /* synthetic */ void zax(boolean z) {
        this.zal = z;
    }

    public final /* synthetic */ Lock zay() {
        return this.zam;
    }
}
