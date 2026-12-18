package com.google.firebase.messaging;

import com.google.android.gms.tasks.Task;
import i.df2;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class RequestDeduplicator {
    private final Executor executor;
    private final Map<String, Task<String>> getTokenRequests = new df2(0);

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public interface GetTokenRequest {
        Task<String> start();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map<java.lang.String, com.google.android.gms.tasks.Task<java.lang.String>>, i.df2] */
    public RequestDeduplicator(Executor executor) {
        this.executor = executor;
    }

    public /* synthetic */ Task lambda$getOrStartGetTokenRequest$0(String str, Task task) {
        synchronized (this) {
            this.getTokenRequests.remove(str);
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized Task<String> getOrStartGetTokenRequest(String str, GetTokenRequest getTokenRequest) {
        Task task;
        Task task2 = this.getTokenRequests.get(str);
        task = task2;
        if (task2 == null) {
            Task continueWithTask = getTokenRequest.start().continueWithTask(this.executor, new h(str, 1, this));
            this.getTokenRequests.put(str, continueWithTask);
            task = continueWithTask;
        }
        return task;
    }
}
