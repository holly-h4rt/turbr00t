package i;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class et0 {
    private static final int VIEW_HOLDER_FOOTER = -99998;
    private static final int VIEW_HOLDER_HEADER = -99999;
    private final androidx.recyclerview.widget.m mAdapter;
    private final List<Object> mAdapterData;
    private final List<Object> mOriginalValues;
    private final dt0 mType;
    private final List<Object> mValues;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public et0(dt0 dt0Var, List list, boolean z) {
        List<Object> subList;
        int size;
        this.mType = dt0Var;
        ArrayList arrayList = new ArrayList(list.size() + 2);
        this.mAdapterData = arrayList;
        dt0 dt0Var2 = dt0.f4603;
        dt0 dt0Var3 = dt0.f4602;
        if (dt0Var == dt0Var3 || dt0Var == dt0Var2) {
            arrayList.add(getItemInstance());
        }
        arrayList.addAll(list);
        dt0 dt0Var4 = dt0.f4605;
        if (dt0Var == dt0Var3 || dt0Var == dt0Var4) {
            arrayList.add(getItemInstance());
        }
        if (dt0Var == dt0Var3) {
            size = arrayList.size() - 1;
        } else {
            if (dt0Var != dt0Var2) {
                if (dt0Var != dt0Var4) {
                    this.mValues = arrayList;
                    this.mOriginalValues = z ? new ArrayList(this.mValues) : null;
                    this.mAdapter = new ct0(this);
                } else {
                    subList = arrayList.subList(0, arrayList.size() - 1);
                    this.mValues = subList;
                    this.mOriginalValues = z ? new ArrayList(this.mValues) : null;
                    this.mAdapter = new ct0(this);
                }
            }
            size = arrayList.size();
        }
        subList = arrayList.subList(1, size);
        this.mValues = subList;
        this.mOriginalValues = z ? new ArrayList(this.mValues) : null;
        this.mAdapter = new ct0(this);
    }

    public static int access$200(et0 et0Var, int i2) {
        int itemViewType = et0Var.getItemViewType(i2);
        if (itemViewType != VIEW_HOLDER_HEADER && itemViewType != VIEW_HOLDER_FOOTER) {
            return itemViewType;
        }
        jw0.m6363(TextUtils.concat("ViewType ", String.valueOf(VIEW_HOLDER_HEADER), " and ", String.valueOf(VIEW_HOLDER_FOOTER), " are reserved for header and footer").toString());
        return 0;
    }

    public final void add(int i2, Object obj, boolean z) {
        List<Object> list = this.mOriginalValues;
        if (list != null) {
            Object item = getItem(i2);
            List<Object> list2 = this.mOriginalValues;
            list.add(list2 == null ? -1 : list2.indexOf(item), obj);
        }
        this.mValues.add(i2, obj);
        if (z) {
            notifyItemInserted(i2);
        }
    }

    public final void add(Object obj, boolean z) {
        List<Object> list = this.mOriginalValues;
        if (list != null) {
            list.add(obj);
        }
        this.mValues.add(obj);
        if (z) {
            notifyItemInserted(getItemCount() - 1);
        }
    }

    public final void addAll(Collection<Object> collection, boolean z) {
        List<Object> list = this.mOriginalValues;
        if (list != null) {
            list.addAll(collection);
        }
        int itemCount = getItemCount();
        this.mValues.addAll(collection);
        if (z) {
            notifyItemRangeInserted(itemCount, collection.size());
        }
    }

    public final void clear(boolean z) {
        List<Object> list = this.mOriginalValues;
        if (list != null) {
            list.clear();
        }
        int itemCount = getItemCount();
        this.mValues.clear();
        if (z) {
            notifyItemRangeRemoved(0, itemCount);
        }
    }

    public void destroy() {
        List<Object> list = this.mOriginalValues;
        if (list != null) {
            list.clear();
        }
        this.mValues.clear();
        this.mAdapterData.clear();
    }

    public final void filter() {
        if (this.mOriginalValues != null) {
            this.mValues.clear();
            for (Object obj : this.mOriginalValues) {
                if (!shouldFilterItem(obj)) {
                    this.mValues.add(obj);
                }
            }
            notifyDataSetChanged();
        }
    }

    public final androidx.recyclerview.widget.m getAdapter() {
        return this.mAdapter;
    }

    public abstract View getFooterView(et0 et0Var, LayoutInflater layoutInflater, ViewGroup viewGroup);

    public abstract View getHeaderView(et0 et0Var, LayoutInflater layoutInflater, ViewGroup viewGroup);

    public final Object getItem(int i2) {
        return this.mValues.get(i2);
    }

    public final int getItemCount() {
        return this.mValues.size();
    }

    public long getItemId(int i2) {
        dt0 dt0Var = this.mType;
        if (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) {
            i2++;
        }
        return this.mAdapter.getItemId(i2);
    }

    public abstract Object getItemInstance();

    public int getItemViewType(int i2) {
        return 0;
    }

    public final List<Object> getValues() {
        return this.mValues;
    }

    public final boolean hasObservers() {
        return this.mAdapter.hasObservers();
    }

    public final boolean hasStableIds() {
        return this.mAdapter.hasStableIds();
    }

    public final void notifyDataSetChanged() {
        this.mAdapter.notifyDataSetChanged();
    }

    public final void notifyItemChanged(int i2) {
        dt0 dt0Var = this.mType;
        if (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) {
            i2++;
        }
        this.mAdapter.notifyItemChanged(i2);
    }

    public final void notifyItemChanged(int i2, Object obj) {
        dt0 dt0Var = this.mType;
        if (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) {
            i2++;
        }
        this.mAdapter.notifyItemChanged(i2, obj);
    }

    public final void notifyItemInserted(int i2) {
        dt0 dt0Var = this.mType;
        if (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) {
            i2++;
        }
        this.mAdapter.notifyItemInserted(i2);
    }

    public final void notifyItemMoved(int i2, int i3) {
        this.mAdapter.notifyItemMoved(i2, i3);
    }

    public final void notifyItemRangeChanged(int i2, int i3) {
        dt0 dt0Var = this.mType;
        if (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) {
            i2++;
        }
        this.mAdapter.notifyItemRangeChanged(i2, i3);
    }

    public final void notifyItemRangeChanged(int i2, int i3, Object obj) {
        dt0 dt0Var = this.mType;
        if (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) {
            i2++;
        }
        this.mAdapter.notifyItemRangeChanged(i2, i3, obj);
    }

    public final void notifyItemRangeInserted(int i2, int i3) {
        dt0 dt0Var = this.mType;
        if (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) {
            i2++;
        }
        this.mAdapter.notifyItemRangeInserted(i2, i3);
    }

    public final void notifyItemRangeRemoved(int i2, int i3) {
        dt0 dt0Var = this.mType;
        if (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) {
            i2++;
        }
        this.mAdapter.notifyItemRangeRemoved(i2, i3);
    }

    public final void notifyItemRemoved(int i2) {
        dt0 dt0Var = this.mType;
        if (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) {
            i2++;
        }
        this.mAdapter.notifyItemRemoved(i2);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(et0 et0Var, gt0 gt0Var, int i2);

    public abstract gt0 onCreateViewHolder(et0 et0Var, ViewGroup viewGroup, int i2);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(gt0 gt0Var) {
        return false;
    }

    public void onViewAttachedToWindow(gt0 gt0Var) {
    }

    public void onViewDetachedFromWindow(gt0 gt0Var) {
    }

    public void onViewRecycled(gt0 gt0Var) {
    }

    public void registerAdapterDataObserver(z22 z22Var) {
        this.mAdapter.registerAdapterDataObserver(z22Var);
    }

    public final void remove(int i2, boolean z) {
        List<Object> list = this.mOriginalValues;
        if (list != null) {
            Object item = getItem(i2);
            List<Object> list2 = this.mOriginalValues;
            list.remove(list2 == null ? -1 : list2.indexOf(item));
        }
        this.mValues.remove(i2);
        if (z) {
            notifyItemRemoved(i2);
        }
    }

    public void setHasStableIds(boolean z) {
        this.mAdapter.setHasStableIds(z);
    }

    public boolean shouldFilterItem(Object obj) {
        throw new RuntimeException("Filtering is enabled but shouldFilterItem is not overridden");
    }

    public void unregisterAdapterDataObserver(z22 z22Var) {
        this.mAdapter.unregisterAdapterDataObserver(z22Var);
    }

    public final void update(int i2, Object obj, boolean z) {
        List<Object> list = this.mOriginalValues;
        if (list != null) {
            Object item = getItem(i2);
            List<Object> list2 = this.mOriginalValues;
            list.set(list2 == null ? -1 : list2.indexOf(item), obj);
        }
        this.mValues.set(i2, obj);
        if (z) {
            notifyItemChanged(i2);
        }
    }
}
