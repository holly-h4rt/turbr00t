package i;

import android.database.Cursor;
import android.widget.Filter;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class vy extends Filter {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public uy f15484;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return this.f15484.convertToString((Cursor) obj);
    }

    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor runQueryOnBackgroundThread = this.f15484.runQueryOnBackgroundThread(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (runQueryOnBackgroundThread != null) {
            filterResults.count = runQueryOnBackgroundThread.getCount();
        } else {
            filterResults.count = 0;
            runQueryOnBackgroundThread = null;
        }
        filterResults.values = runQueryOnBackgroundThread;
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        uy uyVar = this.f15484;
        Cursor cursor = uyVar.getCursor();
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        uyVar.changeCursor((Cursor) obj);
    }
}
