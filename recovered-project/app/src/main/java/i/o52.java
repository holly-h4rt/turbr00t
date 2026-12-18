package i;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class o52 extends uy {
    private int mDropDownLayout;
    private LayoutInflater mInflater;
    private int mLayout;

    public o52(Context context, int i2) {
        init(context, (Cursor) null, 1);
        this.mDropDownLayout = i2;
        this.mLayout = i2;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // i.uy
    public View newDropDownView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.mInflater.inflate(this.mDropDownLayout, viewGroup, false);
    }

    @Override // i.uy
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.mInflater.inflate(this.mLayout, viewGroup, false);
    }

    public void setDropDownViewResource(int i2) {
        this.mDropDownLayout = i2;
    }

    public void setViewResource(int i2) {
        this.mLayout = i2;
    }
}
