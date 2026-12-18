package com.google.firebase.datastorage;

import android.content.Context;
import android.os.Process;
import i.a42;
import i.ay;
import i.bn;
import i.e20;
import i.ed1;
import i.ek2;
import i.ge2;
import i.gi;
import i.gz1;
import i.ie2;
import i.j41;
import i.je2;
import i.kx1;
import i.mq0;
import i.mx1;
import i.ox1;
import i.pz;
import i.qe3;
import i.s10;
import i.s12;
import i.sn1;
import i.u70;
import i.uk2;
import i.vf0;
import i.wz;
import i.y21;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.reflect.KProperty;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u00122\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R%\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120'*\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/google/firebase/datastorage/JavaDataStorage;", "", "Landroid/content/Context;", "context", "", "name", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "T", "Li/mx1;", "key", "defaultValue", "getSync", "(Li/mx1;Ljava/lang/Object;)Ljava/lang/Object;", "", "contains", "(Li/mx1;)Z", "value", "Li/ox1;", "putSync", "(Li/mx1;Ljava/lang/Object;)Li/ox1;", "", "getAllSync", "()Ljava/util/Map;", "Lkotlin/Function1;", "Li/sn1;", "Li/zw2;", "transform", "editSync", "(Li/mq0;)Li/ox1;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Ljava/lang/ThreadLocal;", "editLock", "Ljava/lang/ThreadLocal;", "Li/pz;", "dataStore$delegate", "Li/s12;", "getDataStore", "(Landroid/content/Context;)Li/pz;", "dataStore", "Li/pz;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class JavaDataStorage {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new gz1(bn.NO_RECEIVER, JavaDataStorage.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0)};
    private final Context context;
    private final pz dataStore;

    /* renamed from: dataStore$delegate, reason: from kotlin metadata */
    private final s12 dataStore;
    private final ThreadLocal<Boolean> editLock;
    private final String name;

    public JavaDataStorage(Context context, String str) {
        context.getClass();
        str.getClass();
        this.context = context;
        this.name = str;
        this.editLock = new ThreadLocal<>();
        ed1 ed1Var = new ed1(new j41(this, 0), 13);
        j41 j41Var = new j41(this, 1);
        e20 e20Var = u70.f14475;
        s10 s10Var = s10.f13261;
        ek2 m5588 = gi.m5588();
        s10Var.getClass();
        this.dataStore = new kx1(str, ed1Var, j41Var, qe3.m8500(y21.m10019(s10Var, m5588)));
        this.dataStore = getDataStore(context);
    }

    public static final ox1 dataStore_delegate$lambda$0(JavaDataStorage javaDataStorage, ay ayVar) {
        ayVar.getClass();
        a42.f2510.getOrCreateKotlinClass(JavaDataStorage.class).getSimpleName();
        String str = javaDataStorage.name;
        Process.myPid();
        return new sn1(true);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [i.uk2, i.he2] */
    public static final List dataStore_delegate$lambda$1(JavaDataStorage javaDataStorage, Context context) {
        context.getClass();
        String str = javaDataStorage.name;
        LinkedHashSet linkedHashSet = ie2.f7237;
        str.getClass();
        linkedHashSet.getClass();
        return qe3.m8502(new ge2(context, str, je2.f7776, new wz(linkedHashSet, null, 3), new uk2(3, null)));
    }

    private final pz getDataStore(Context context) {
        return (pz) this.dataStore.getValue(context, $$delegatedProperties[0]);
    }

    public final <T> boolean contains(mx1 key) {
        key.getClass();
        return ((Boolean) qe3.m8523(vf0.f15229, new JavaDataStorage$contains$1(this, key, null))).booleanValue();
    }

    public final ox1 editSync(mq0 transform) {
        transform.getClass();
        return (ox1) qe3.m8523(vf0.f15229, new JavaDataStorage$editSync$1(this, transform, null));
    }

    public final Map<mx1, Object> getAllSync() {
        return (Map) qe3.m8523(vf0.f15229, new JavaDataStorage$getAllSync$1(this, null));
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getName() {
        return this.name;
    }

    public final <T> T getSync(mx1 key, T defaultValue) {
        key.getClass();
        return (T) qe3.m8523(vf0.f15229, new JavaDataStorage$getSync$1(this, key, defaultValue, null));
    }

    public final <T> ox1 putSync(mx1 key, T value) {
        key.getClass();
        return (ox1) qe3.m8523(vf0.f15229, new JavaDataStorage$putSync$1(this, key, value, null));
    }
}
