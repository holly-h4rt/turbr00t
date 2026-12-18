package i;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class o31 extends m31 {
    private int mDefaultDragDirs;
    private int mDefaultSwipeDirs;

    public o31(int i2, int i3) {
        this.mDefaultSwipeDirs = i3;
        this.mDefaultDragDirs = i2;
    }

    public int getDragDirs(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        return this.mDefaultDragDirs;
    }

    @Override // i.m31
    public int getMovementFlags(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        return m31.makeMovementFlags(getDragDirs(recyclerView, yVar), getSwipeDirs(recyclerView, yVar));
    }

    public int getSwipeDirs(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        return this.mDefaultSwipeDirs;
    }

    public void setDefaultDragDirs(int i2) {
        this.mDefaultDragDirs = i2;
    }

    public void setDefaultSwipeDirs(int i2) {
        this.mDefaultSwipeDirs = i2;
    }
}
