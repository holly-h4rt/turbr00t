package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Continuation {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2208;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f2209;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f2210;

    public /* synthetic */ h(String str, int i2, Object obj) {
        this.f2208 = i2;
        this.f2210 = obj;
        this.f2209 = str;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i2 = this.f2208;
        String str = this.f2209;
        Object obj = this.f2210;
        return i2 != 0 ? RequestDeduplicator.m3216((RequestDeduplicator) obj, str, task) : GmsRegistrationClient.m3208((GmsRegistrationClient) obj, str, task);
    }
}
