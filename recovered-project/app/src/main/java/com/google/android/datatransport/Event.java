package com.google.android.datatransport;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class Event<T> {
    public static <T> Event<T> ofData(int i2, T t) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.DEFAULT, null, null);
    }

    public static <T> Event<T> ofData(int i2, T t, EventContext eventContext) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.DEFAULT, null, eventContext);
    }

    public static <T> Event<T> ofData(int i2, T t, ProductData productData) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.DEFAULT, productData, null);
    }

    public static <T> Event<T> ofData(int i2, T t, ProductData productData, EventContext eventContext) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.DEFAULT, productData, eventContext);
    }

    public static <T> Event<T> ofData(T t) {
        return new AutoValue_Event(null, t, Priority.DEFAULT, null, null);
    }

    public static <T> Event<T> ofData(T t, EventContext eventContext) {
        return new AutoValue_Event(null, t, Priority.DEFAULT, null, eventContext);
    }

    public static <T> Event<T> ofData(T t, ProductData productData) {
        return new AutoValue_Event(null, t, Priority.DEFAULT, productData, null);
    }

    public static <T> Event<T> ofData(T t, ProductData productData, EventContext eventContext) {
        return new AutoValue_Event(null, t, Priority.DEFAULT, productData, eventContext);
    }

    public static <T> Event<T> ofTelemetry(int i2, T t) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.VERY_LOW, null, null);
    }

    public static <T> Event<T> ofTelemetry(int i2, T t, EventContext eventContext) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.VERY_LOW, null, eventContext);
    }

    public static <T> Event<T> ofTelemetry(int i2, T t, ProductData productData) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.VERY_LOW, productData, null);
    }

    public static <T> Event<T> ofTelemetry(int i2, T t, ProductData productData, EventContext eventContext) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.VERY_LOW, productData, eventContext);
    }

    public static <T> Event<T> ofTelemetry(T t) {
        return new AutoValue_Event(null, t, Priority.VERY_LOW, null, null);
    }

    public static <T> Event<T> ofTelemetry(T t, EventContext eventContext) {
        return new AutoValue_Event(null, t, Priority.VERY_LOW, null, eventContext);
    }

    public static <T> Event<T> ofTelemetry(T t, ProductData productData) {
        return new AutoValue_Event(null, t, Priority.VERY_LOW, productData, null);
    }

    public static <T> Event<T> ofTelemetry(T t, ProductData productData, EventContext eventContext) {
        return new AutoValue_Event(null, t, Priority.VERY_LOW, productData, eventContext);
    }

    public static <T> Event<T> ofUrgent(int i2, T t) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.HIGHEST, null, null);
    }

    public static <T> Event<T> ofUrgent(int i2, T t, EventContext eventContext) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.HIGHEST, null, eventContext);
    }

    public static <T> Event<T> ofUrgent(int i2, T t, ProductData productData) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.HIGHEST, productData, null);
    }

    public static <T> Event<T> ofUrgent(int i2, T t, ProductData productData, EventContext eventContext) {
        return new AutoValue_Event(Integer.valueOf(i2), t, Priority.HIGHEST, productData, eventContext);
    }

    public static <T> Event<T> ofUrgent(T t) {
        return new AutoValue_Event(null, t, Priority.HIGHEST, null, null);
    }

    public static <T> Event<T> ofUrgent(T t, EventContext eventContext) {
        return new AutoValue_Event(null, t, Priority.HIGHEST, null, eventContext);
    }

    public static <T> Event<T> ofUrgent(T t, ProductData productData) {
        return new AutoValue_Event(null, t, Priority.HIGHEST, productData, null);
    }

    public static <T> Event<T> ofUrgent(T t, ProductData productData, EventContext eventContext) {
        return new AutoValue_Event(null, t, Priority.HIGHEST, productData, eventContext);
    }

    public abstract Integer getCode();

    public abstract EventContext getEventContext();

    public abstract T getPayload();

    public abstract Priority getPriority();

    public abstract ProductData getProductData();
}
