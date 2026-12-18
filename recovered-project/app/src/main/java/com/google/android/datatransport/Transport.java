package com.google.android.datatransport;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface Transport<T> {
    void schedule(Event<T> event, TransportScheduleCallback transportScheduleCallback);

    void send(Event<T> event);
}
