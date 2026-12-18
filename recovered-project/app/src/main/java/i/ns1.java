package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ns1 {
    public void onComplete() {
    }

    public void onError(Throwable th) {
        throw new RuntimeException("Exception thrown: override onError to handle it", th);
    }

    public void onNext(Object obj) {
    }

    public void onStart() {
    }
}
