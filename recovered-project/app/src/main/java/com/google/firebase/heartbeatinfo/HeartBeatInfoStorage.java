package com.google.firebase.heartbeatinfo;

import android.content.Context;
import com.google.firebase.datastorage.JavaDataStorage;
import com.google.firebase.datastorage.JavaDataStorageKt;
import i.f30;
import i.mq0;
import i.mx1;
import i.sn1;
import i.vk0;
import i.zw2;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class HeartBeatInfoStorage {
    private static final String HEARTBEAT_PREFERENCES_NAME = "FirebaseHeartBeat";
    private static final int HEART_BEAT_COUNT_LIMIT = 30;
    private static final String PREFERENCES_NAME = "FirebaseAppHeartBeat";
    private static HeartBeatInfoStorage instance;
    private final JavaDataStorage firebaseDataStore;
    private static final mx1 GLOBAL = new mx1("fire-global");
    private static final mx1 HEART_BEAT_COUNT_TAG = new mx1("fire-count");
    private static final mx1 LAST_STORED_DATE = new mx1("last-used-date");

    public HeartBeatInfoStorage(Context context, String str) {
        this.firebaseDataStore = new JavaDataStorage(context, f30.m5292(HEARTBEAT_PREFERENCES_NAME, str));
    }

    public HeartBeatInfoStorage(JavaDataStorage javaDataStorage) {
        this.firebaseDataStore = javaDataStorage;
    }

    private long cleanUpStoredHeartBeats(sn1 sn1Var) {
        long longValue = ((Long) JavaDataStorageKt.getOrDefault(sn1Var, HEART_BEAT_COUNT_TAG, 0L)).longValue();
        Set hashSet = new HashSet();
        String str = null;
        String str2 = "";
        for (Map.Entry entry : sn1Var.mo7983().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Set<String> set = (Set) entry.getValue();
                for (String str3 : set) {
                    if (str == null || str.compareTo(str3) > 0) {
                        str2 = ((mx1) entry.getKey()).f9887;
                        hashSet = set;
                        str = str3;
                    }
                }
            }
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet2.remove(str);
        str2.getClass();
        sn1Var.m9184(new mx1(str2), hashSet2);
        long j = longValue - 1;
        sn1Var.m9186(HEART_BEAT_COUNT_TAG, Long.valueOf(j));
        return j;
    }

    private String getFormattedDate(long j) {
        return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    private mx1 getStoredUserAgentString(sn1 sn1Var, String str) {
        for (Map.Entry entry : sn1Var.mo7983().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((mx1) entry.getKey()).f9887;
                        str2.getClass();
                        return new mx1(str2);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public zw2 lambda$deleteAllHeartBeats$0(sn1 sn1Var) {
        Map mo7983 = sn1Var.mo7983();
        LinkedHashMap linkedHashMap = sn1Var.f13552;
        Iterator it = mo7983.entrySet().iterator();
        long j = 0;
        while (true) {
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getValue() instanceof Set) {
                    mx1 mx1Var = (mx1) entry.getKey();
                    Set set = (Set) entry.getValue();
                    String formattedDate = getFormattedDate(System.currentTimeMillis());
                    if (set.contains(formattedDate)) {
                        Object[] objArr = {formattedDate};
                        HashSet hashSet = new HashSet(1);
                        Object obj = objArr[0];
                        Objects.requireNonNull(obj);
                        if (!hashSet.add(obj)) {
                            vk0.m9707(obj, "duplicate element: ");
                            break;
                        }
                        sn1Var.m9186(mx1Var, Collections.unmodifiableSet(hashSet));
                        j++;
                    } else {
                        mx1Var.getClass();
                        sn1Var.m9185();
                        linkedHashMap.remove(mx1Var);
                    }
                }
            } else {
                mx1 mx1Var2 = HEART_BEAT_COUNT_TAG;
                if (j == 0) {
                    mx1Var2.getClass();
                    sn1Var.m9185();
                    linkedHashMap.remove(mx1Var2);
                } else {
                    sn1Var.m9186(mx1Var2, Long.valueOf(j));
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ zw2 lambda$postHeartBeatCleanUp$1(String str, sn1 sn1Var) {
        sn1Var.m9186(LAST_STORED_DATE, str);
        removeStoredDate(sn1Var, str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public zw2 lambda$storeHeartBeat$2(String str, String str2, mx1 mx1Var, sn1 sn1Var) {
        mx1 mx1Var2 = LAST_STORED_DATE;
        if (((String) JavaDataStorageKt.getOrDefault(sn1Var, mx1Var2, "")).equals(str)) {
            mx1 storedUserAgentString = getStoredUserAgentString(sn1Var, str);
            if (storedUserAgentString != null && !storedUserAgentString.f9887.equals(str2)) {
                updateStoredUserAgent(sn1Var, mx1Var, str);
            }
        } else {
            mx1 mx1Var3 = HEART_BEAT_COUNT_TAG;
            long longValue = ((Long) JavaDataStorageKt.getOrDefault(sn1Var, mx1Var3, 0L)).longValue();
            if (longValue + 1 == 30) {
                longValue = cleanUpStoredHeartBeats(sn1Var);
            }
            HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(sn1Var, mx1Var, new HashSet()));
            hashSet.add(str);
            sn1Var.m9186(mx1Var, hashSet);
            sn1Var.m9186(mx1Var3, Long.valueOf(longValue + 1));
            sn1Var.m9186(mx1Var2, str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ zw2 lambda$updateGlobalHeartBeat$3(long j, sn1 sn1Var) {
        sn1Var.m9186(GLOBAL, Long.valueOf(j));
        return null;
    }

    private void removeStoredDate(sn1 sn1Var, String str) {
        mx1 storedUserAgentString = getStoredUserAgentString(sn1Var, str);
        if (storedUserAgentString != null) {
            HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(sn1Var, storedUserAgentString, new HashSet()));
            hashSet.remove(str);
            boolean isEmpty = hashSet.isEmpty();
            sn1Var.getClass();
            if (!isEmpty) {
                sn1Var.m9184(storedUserAgentString, hashSet);
            } else {
                sn1Var.m9185();
                sn1Var.f13552.remove(storedUserAgentString);
            }
        }
    }

    private void updateStoredUserAgent(sn1 sn1Var, mx1 mx1Var, String str) {
        removeStoredDate(sn1Var, str);
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(sn1Var, mx1Var, new HashSet()));
        hashSet.add(str);
        sn1Var.m9186(mx1Var, hashSet);
    }

    public synchronized void deleteAllHeartBeats() {
        this.firebaseDataStore.editSync(new mq0() { // from class: com.google.firebase.heartbeatinfo.b
            @Override // i.mq0
            public final Object invoke(Object obj) {
                zw2 lambda$deleteAllHeartBeats$0;
                lambda$deleteAllHeartBeats$0 = HeartBeatInfoStorage.this.lambda$deleteAllHeartBeats$0((sn1) obj);
                return lambda$deleteAllHeartBeats$0;
            }
        });
    }

    public synchronized List<HeartBeatResult> getAllHeartBeats() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String formattedDate = getFormattedDate(System.currentTimeMillis());
        for (Map.Entry<mx1, Object> entry : this.firebaseDataStore.getAllSync().entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(formattedDate);
                if (!hashSet.isEmpty()) {
                    arrayList.add(HeartBeatResult.create(entry.getKey().f9887, new ArrayList(hashSet)));
                }
            }
        }
        updateGlobalHeartBeat(System.currentTimeMillis());
        return arrayList;
    }

    public int getHeartBeatCount() {
        return ((Long) this.firebaseDataStore.getSync(HEART_BEAT_COUNT_TAG, 0L)).intValue();
    }

    public synchronized long getLastGlobalHeartBeat() {
        return ((Long) this.firebaseDataStore.getSync(GLOBAL, -1L)).longValue();
    }

    public boolean isSameDateUtc(long j, long j2) {
        return getFormattedDate(j).equals(getFormattedDate(j2));
    }

    public synchronized void postHeartBeatCleanUp() {
        final String formattedDate = getFormattedDate(System.currentTimeMillis());
        this.firebaseDataStore.editSync(new mq0() { // from class: com.google.firebase.heartbeatinfo.c
            @Override // i.mq0
            public final Object invoke(Object obj) {
                zw2 lambda$postHeartBeatCleanUp$1;
                lambda$postHeartBeatCleanUp$1 = HeartBeatInfoStorage.this.lambda$postHeartBeatCleanUp$1(formattedDate, (sn1) obj);
                return lambda$postHeartBeatCleanUp$1;
            }
        });
    }

    public synchronized boolean shouldSendGlobalHeartBeat(long j) {
        return shouldSendSdkHeartBeat(GLOBAL, j);
    }

    public synchronized boolean shouldSendSdkHeartBeat(mx1 mx1Var, long j) {
        if (isSameDateUtc(((Long) this.firebaseDataStore.getSync(mx1Var, -1L)).longValue(), j)) {
            return false;
        }
        this.firebaseDataStore.putSync(mx1Var, Long.valueOf(j));
        return true;
    }

    public synchronized void storeHeartBeat(long j, final String str) {
        final String formattedDate = getFormattedDate(j);
        str.getClass();
        final mx1 mx1Var = new mx1(str);
        this.firebaseDataStore.editSync(new mq0() { // from class: com.google.firebase.heartbeatinfo.a
            @Override // i.mq0
            public final Object invoke(Object obj) {
                zw2 lambda$storeHeartBeat$2;
                lambda$storeHeartBeat$2 = HeartBeatInfoStorage.this.lambda$storeHeartBeat$2(formattedDate, str, mx1Var, (sn1) obj);
                return lambda$storeHeartBeat$2;
            }
        });
    }

    public synchronized void updateGlobalHeartBeat(final long j) {
        this.firebaseDataStore.editSync(new mq0() { // from class: com.google.firebase.heartbeatinfo.d
            @Override // i.mq0
            public final Object invoke(Object obj) {
                zw2 lambda$updateGlobalHeartBeat$3;
                lambda$updateGlobalHeartBeat$3 = HeartBeatInfoStorage.lambda$updateGlobalHeartBeat$3(j, (sn1) obj);
                return lambda$updateGlobalHeartBeat$3;
            }
        });
    }
}
