package i;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yb1 extends o31 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ fc1 f16687;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ mi1 f16688;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb1(fc1 fc1Var, mi1 mi1Var) {
        super(0, 12);
        this.f16687 = fc1Var;
        this.f16688 = mi1Var;
    }

    @Override // i.o31
    public final int getSwipeDirs(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        if (yVar instanceof zb1) {
            return 0;
        }
        return super.getSwipeDirs(recyclerView, yVar);
    }

    @Override // i.m31
    public final boolean onMove(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, androidx.recyclerview.widget.y yVar2) {
        return false;
    }

    @Override // i.m31
    public final void onSwiped(androidx.recyclerview.widget.y yVar, int i2) {
        int adapterPosition = yVar.getAdapterPosition();
        xb1 xb1Var = this.f16687.f5509;
        xb1Var.f16180.remove(adapterPosition);
        xb1Var.notifyItemRemoved(adapterPosition);
        if (xb1Var.f16180.size() == 0) {
            this.f16688.dismiss();
        }
    }
}
