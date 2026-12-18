package i;

import android.R;
import android.content.Context;
import android.database.Cursor;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g5 extends CursorAdapter {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ j5 f5944;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f5945;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f5946;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ m5 f5947;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AlertController$RecycleListView f5948;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(j5 j5Var, ContextThemeWrapper contextThemeWrapper, Cursor cursor, AlertController$RecycleListView alertController$RecycleListView, m5 m5Var) {
        super((Context) contextThemeWrapper, cursor, false);
        this.f5944 = j5Var;
        this.f5948 = alertController$RecycleListView;
        this.f5947 = m5Var;
        Cursor cursor2 = getCursor();
        this.f5945 = cursor2.getColumnIndexOrThrow(j5Var.f7582);
        this.f5946 = cursor2.getColumnIndexOrThrow(j5Var.f7580);
    }

    @Override // android.widget.CursorAdapter
    public final void bindView(View view, Context context, Cursor cursor) {
        ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f5945));
        this.f5948.setItemChecked(cursor.getPosition(), cursor.getInt(this.f5946) == 1);
    }

    @Override // android.widget.CursorAdapter
    public final View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5944.f7577.inflate(this.f5947.f9375, viewGroup, false);
    }
}
