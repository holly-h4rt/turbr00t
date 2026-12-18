package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class et implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5204;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ tt f5205;

    public /* synthetic */ et(tt ttVar, int i2) {
        this.f5204 = i2;
        this.f5205 = ttVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5204;
        tt ttVar = this.f5205;
        if (i2 == 0) {
            ttVar.invalidateMenu();
            return;
        }
        try {
            super/*android.app.Activity*/.onBackPressed();
        } catch (IllegalStateException e) {
            if (!y21.m9980(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!y21.m9980(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }
}
