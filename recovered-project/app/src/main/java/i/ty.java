package i;

import android.database.DataSetObserver;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ty extends DataSetObserver {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ uy f14290;

    public ty(uy uyVar) {
        this.f14290 = uyVar;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        uy uyVar = this.f14290;
        uyVar.mDataValid = true;
        uyVar.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        uy uyVar = this.f14290;
        uyVar.mDataValid = false;
        uyVar.notifyDataSetInvalidated();
    }
}
