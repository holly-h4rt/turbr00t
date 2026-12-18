package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.inject.Provider;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2150;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f2151;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f2152;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f2150 = i2;
        this.f2152 = obj;
        this.f2151 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2150;
        Object obj = this.f2151;
        Object obj2 = this.f2152;
        if (i2 == 0) {
            ((OptionalProvider) obj2).set((Provider) obj);
        } else if (i2 != 1) {
            EventBus.lambda$publish$0((Map.Entry) obj2, (Event) obj);
        } else {
            ((LazySet) obj2).add((Provider) obj);
        }
    }
}
