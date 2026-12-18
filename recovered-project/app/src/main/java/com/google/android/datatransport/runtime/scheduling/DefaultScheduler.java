package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import i.m1;
import i.xd;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DefaultScheduler implements Scheduler {
    private static final Logger LOGGER = Logger.getLogger(TransportRuntime.class.getName());
    private final BackendRegistry backendRegistry;
    private final EventStore eventStore;
    private final Executor executor;
    private final SynchronizationGuard guard;
    private final WorkScheduler workScheduler;

    @Inject
    public DefaultScheduler(Executor executor, BackendRegistry backendRegistry, WorkScheduler workScheduler, EventStore eventStore, SynchronizationGuard synchronizationGuard) {
        this.executor = executor;
        this.backendRegistry = backendRegistry;
        this.workScheduler = workScheduler;
        this.eventStore = eventStore;
        this.guard = synchronizationGuard;
    }

    public /* synthetic */ Object lambda$schedule$0(TransportContext transportContext, EventInternal eventInternal) {
        this.eventStore.persist(transportContext, eventInternal);
        this.workScheduler.schedule(transportContext, 1);
        return null;
    }

    public /* synthetic */ void lambda$schedule$1(TransportContext transportContext, TransportScheduleCallback transportScheduleCallback, EventInternal eventInternal) {
        try {
            TransportBackend transportBackend = this.backendRegistry.get(transportContext.getBackendName());
            if (transportBackend == null) {
                String str = "Transport backend '" + transportContext.getBackendName() + "' is not registered";
                LOGGER.getClass();
                transportScheduleCallback.onSchedule(new IllegalArgumentException(str));
            } else {
                this.guard.runCriticalSection(new m1(this, transportContext, transportBackend.decorate(eventInternal), 11));
                transportScheduleCallback.onSchedule(null);
            }
        } catch (Exception e) {
            Logger logger = LOGGER;
            e.getMessage();
            logger.getClass();
            transportScheduleCallback.onSchedule(e);
        }
    }

    /* renamed from: ۦۖۨ */
    public static /* synthetic */ void m2776(DefaultScheduler defaultScheduler, TransportContext transportContext, TransportScheduleCallback transportScheduleCallback, EventInternal eventInternal) {
        defaultScheduler.lambda$schedule$1(transportContext, transportScheduleCallback, eventInternal);
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ Object m2777(DefaultScheduler defaultScheduler, TransportContext transportContext, EventInternal eventInternal) {
        return defaultScheduler.lambda$schedule$0(transportContext, eventInternal);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.Scheduler
    public void schedule(TransportContext transportContext, EventInternal eventInternal, TransportScheduleCallback transportScheduleCallback) {
        this.executor.execute(new xd(this, transportContext, transportScheduleCallback, eventInternal, 6));
    }
}
