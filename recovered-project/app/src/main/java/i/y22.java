package i;

import android.database.Observable;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class y22 extends Observable {
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m10024(int i2, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((z22) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i2, i3);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m10025(int i2, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((z22) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i2, i3);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10026(int i2, int i3, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((z22) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i2, i3, obj);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m10027() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((z22) ((Observable) this).mObservers.get(size)).onStateRestorationPolicyChanged();
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10028() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((z22) ((Observable) this).mObservers.get(size)).onChanged();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m10029() {
        return !((Observable) this).mObservers.isEmpty();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m10030(int i2, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((z22) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i2, i3, 1);
        }
    }
}
