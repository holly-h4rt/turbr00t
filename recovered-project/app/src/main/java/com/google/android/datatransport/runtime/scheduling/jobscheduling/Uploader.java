package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.PseudonymousIdUpdateReceiver;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import i.ee;
import i.i9;
import i.le1;
import i.ma1;
import i.x12;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class Uploader {
    private static final String CLIENT_HEALTH_METRICS_LOG_SOURCE = "GDT_CLIENT_METRICS";
    private static final String LOG_TAG = "Uploader";
    private final BackendRegistry backendRegistry;
    private final ClientHealthMetricsStore clientHealthMetricsStore;
    private final Clock clock;
    private final Context context;
    private final EventStore eventStore;
    private final Executor executor;
    private final SynchronizationGuard guard;
    private final Clock uptimeClock;
    private final WorkScheduler workScheduler;

    @Inject
    public Uploader(Context context, BackendRegistry backendRegistry, EventStore eventStore, WorkScheduler workScheduler, Executor executor, SynchronizationGuard synchronizationGuard, Clock clock, Clock clock2, ClientHealthMetricsStore clientHealthMetricsStore) {
        this.context = context;
        this.backendRegistry = backendRegistry;
        this.eventStore = eventStore;
        this.workScheduler = workScheduler;
        this.executor = executor;
        this.guard = synchronizationGuard;
        this.clock = clock;
        this.uptimeClock = clock2;
        this.clientHealthMetricsStore = clientHealthMetricsStore;
    }

    public /* synthetic */ Boolean lambda$logAndUpdateState$2(TransportContext transportContext) {
        return Boolean.valueOf(this.eventStore.hasPendingEventsFor(transportContext));
    }

    public /* synthetic */ Iterable lambda$logAndUpdateState$3(TransportContext transportContext) {
        return this.eventStore.loadBatch(transportContext);
    }

    public /* synthetic */ Object lambda$logAndUpdateState$4(List list, TransportContext transportContext, long j) {
        this.eventStore.recordFailure(list);
        this.eventStore.recordNextCallTime(transportContext, this.clock.getTime() + j);
        return null;
    }

    public /* synthetic */ Object lambda$logAndUpdateState$5(List list) {
        this.eventStore.recordSuccess(list);
        return null;
    }

    public /* synthetic */ Object lambda$logAndUpdateState$6() {
        this.clientHealthMetricsStore.resetClientMetrics();
        return null;
    }

    public /* synthetic */ Object lambda$logAndUpdateState$7(Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            this.clientHealthMetricsStore.recordLogEventDropped(((Integer) r0.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    public /* synthetic */ Object lambda$logAndUpdateState$8(TransportContext transportContext, long j) {
        this.eventStore.recordNextCallTime(transportContext, this.clock.getTime() + j);
        return null;
    }

    public /* synthetic */ Object lambda$upload$0(TransportContext transportContext, int i2) {
        this.workScheduler.schedule(transportContext, i2 + 1);
        return null;
    }

    public /* synthetic */ void lambda$upload$1(TransportContext transportContext, int i2, Runnable runnable) {
        try {
            try {
                SynchronizationGuard synchronizationGuard = this.guard;
                EventStore eventStore = this.eventStore;
                Objects.requireNonNull(eventStore);
                synchronizationGuard.runCriticalSection(new le1(eventStore, 19));
                if (isNetworkAvailable()) {
                    logAndUpdateState(transportContext, i2);
                } else {
                    this.guard.runCriticalSection(new i9(this, transportContext, i2, 8));
                }
            } catch (SynchronizationException unused) {
                this.workScheduler.schedule(transportContext, i2 + 1);
            }
        } finally {
            runnable.run();
        }
    }

    /* renamed from: ۦۖۢ */
    public static /* synthetic */ Object m2782(Uploader uploader) {
        return uploader.lambda$logAndUpdateState$6();
    }

    public EventInternal createMetricsEvent(TransportBackend transportBackend, String str) {
        SynchronizationGuard synchronizationGuard = this.guard;
        ClientHealthMetricsStore clientHealthMetricsStore = this.clientHealthMetricsStore;
        Objects.requireNonNull(clientHealthMetricsStore);
        return transportBackend.decorate(EventInternal.builder().setEventMillis(this.clock.getTime()).setUptimeMillis(this.uptimeClock.getTime()).setTransportName(CLIENT_HEALTH_METRICS_LOG_SOURCE).setPseudonymousId(str).setEncodedPayload(new EncodedPayload(Encoding.of("proto"), ((ClientMetrics) synchronizationGuard.runCriticalSection(new le1(clientHealthMetricsStore, 18))).toByteArray())).build());
    }

    public boolean isNetworkAvailable() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x01aa, code lost:
    
        r7 = r0;
        r16.guard.runCriticalSection(new i.oc0(r16, r17, r3, 5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01bc, code lost:
    
        if (r16.eventStore.hasPendingEventsFor(r17) == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01be, code lost:
    
        r16.workScheduler.schedule(r17, r18, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01c4, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BackendResponse logAndUpdateState(final TransportContext transportContext, int i2) {
        long j;
        PseudonymousIdUpdateReceiver pseudonymousIdUpdateReceiver;
        TransportBackend transportBackend = this.backendRegistry.get(transportContext.getBackendName());
        long j2 = 0;
        BackendResponse ok = BackendResponse.ok(0L, null);
        while (true) {
            final int i3 = 0;
            final int i4 = 1;
            if (!((Boolean) this.guard.runCriticalSection(new SynchronizationGuard.CriticalSection(this) { // from class: i.sx2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ Uploader f13664;

                {
                    this.f13664 = this;
                }

                @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                public final Object execute() {
                    Boolean lambda$logAndUpdateState$2;
                    Iterable lambda$logAndUpdateState$3;
                    int i5 = i3;
                    TransportContext transportContext2 = transportContext;
                    Uploader uploader = this.f13664;
                    if (i5 != 0) {
                        lambda$logAndUpdateState$3 = uploader.lambda$logAndUpdateState$3(transportContext2);
                        return lambda$logAndUpdateState$3;
                    }
                    lambda$logAndUpdateState$2 = uploader.lambda$logAndUpdateState$2(transportContext2);
                    return lambda$logAndUpdateState$2;
                }
            })).booleanValue()) {
                j = j2;
                break;
            }
            Iterable<PersistedEvent> iterable = (Iterable) this.guard.runCriticalSection(new SynchronizationGuard.CriticalSection(this) { // from class: i.sx2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ Uploader f13664;

                {
                    this.f13664 = this;
                }

                @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                public final Object execute() {
                    Boolean lambda$logAndUpdateState$2;
                    Iterable lambda$logAndUpdateState$3;
                    int i5 = i4;
                    TransportContext transportContext2 = transportContext;
                    Uploader uploader = this.f13664;
                    if (i5 != 0) {
                        lambda$logAndUpdateState$3 = uploader.lambda$logAndUpdateState$3(transportContext2);
                        return lambda$logAndUpdateState$3;
                    }
                    lambda$logAndUpdateState$2 = uploader.lambda$logAndUpdateState$2(transportContext2);
                    return lambda$logAndUpdateState$2;
                }
            });
            ArrayList arrayList = new ArrayList();
            if (!iterable.iterator().hasNext()) {
                return ok;
            }
            if (transportBackend == null) {
                Logging.d(LOG_TAG, "Unknown backend for %s, deleting event batch for it...", transportContext);
                ok = BackendResponse.fatalError();
            } else {
                ArrayList arrayList2 = new ArrayList();
                PersistedEvent persistedEvent = (PersistedEvent) iterable.iterator().next();
                String pseudonymousId = persistedEvent.getEvent().getPseudonymousId();
                String pseudonymousIdUpdateReceiverClassName = persistedEvent.getEvent().getPseudonymousIdUpdateReceiverClassName();
                for (PersistedEvent persistedEvent2 : iterable) {
                    EventInternal event = persistedEvent2.getEvent();
                    String pseudonymousId2 = event.getPseudonymousId();
                    String pseudonymousIdUpdateReceiverClassName2 = event.getPseudonymousIdUpdateReceiverClassName();
                    if (Objects.equals(pseudonymousId, pseudonymousId2) && Objects.equals(pseudonymousIdUpdateReceiverClassName, pseudonymousIdUpdateReceiverClassName2)) {
                        arrayList2.add(event);
                        arrayList.add(persistedEvent2);
                    }
                }
                if (transportContext.shouldUploadClientHealthMetrics()) {
                    arrayList2.add(createMetricsEvent(transportBackend, pseudonymousId));
                }
                BackendResponse send = transportBackend.send(BackendRequest.builder().setEvents(arrayList2).setExtras(transportContext.getExtras()).build());
                if (pseudonymousIdUpdateReceiverClassName != null && send.getUpdatedPseudonymousId() != null) {
                    try {
                        Class<?> cls = Class.forName(pseudonymousIdUpdateReceiverClassName);
                        if (PseudonymousIdUpdateReceiver.class.isAssignableFrom(cls) && (pseudonymousIdUpdateReceiver = (PseudonymousIdUpdateReceiver) cls.getConstructor(Context.class).newInstance(this.context)) != null) {
                            pseudonymousIdUpdateReceiver.setUpdatedPseudonymousId(send.getUpdatedPseudonymousId());
                        }
                    } catch (Exception e) {
                        Logging.e(LOG_TAG, "Could not update pseudonymous id via ".concat(pseudonymousIdUpdateReceiverClassName), e);
                    }
                }
                ok = send;
            }
            BackendResponse.Status status = ok.getStatus();
            BackendResponse.Status status2 = BackendResponse.Status.TRANSIENT_ERROR;
            SynchronizationGuard synchronizationGuard = this.guard;
            if (status == status2) {
                synchronizationGuard.runCriticalSection(new ma1(this, arrayList, transportContext, 19));
                this.workScheduler.schedule(transportContext, i2 + 1, true);
                return ok;
            }
            synchronizationGuard.runCriticalSection(new x12(7, this, arrayList));
            if (ok.getStatus() == BackendResponse.Status.OK) {
                long max = Math.max(0L, ok.getNextRequestWaitMillis());
                if (transportContext.shouldUploadClientHealthMetrics()) {
                    this.guard.runCriticalSection(new le1(this, 20));
                }
                j = max;
            } else {
                if (ok.getStatus() == BackendResponse.Status.INVALID_PAYLOAD) {
                    HashMap hashMap = new HashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String transportName = ((PersistedEvent) it.next()).getEvent().getTransportName();
                        hashMap.put(transportName, !hashMap.containsKey(transportName) ? 1 : Integer.valueOf(((Integer) hashMap.get(transportName)).intValue() + 1));
                    }
                    this.guard.runCriticalSection(new x12(8, this, hashMap));
                }
                j2 = 0;
            }
        }
    }

    public void upload(TransportContext transportContext, int i2, Runnable runnable) {
        this.executor.execute(new ee(this, transportContext, i2, runnable));
    }
}
