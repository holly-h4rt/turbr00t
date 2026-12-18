package i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ce0 extends PopupWindow implements PopupWindow.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final View f3682;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final e4 f3683;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Boolean f3684;

    public ce0(Context context, View view, ArrayList arrayList, Drawable drawable, ae0 ae0Var) {
        super(context);
        int parseColor;
        this.f3682 = view;
        e4 e4Var = new e4(this, arrayList, drawable, ae0Var);
        this.f3683 = e4Var;
        setOnDismissListener(this);
        RecyclerView recyclerView = new RecyclerView(context, null);
        recyclerView.setMinimumWidth(d43.m4435(150.0f));
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setContentView(recyclerView);
        Integer m7860 = d43.m4567(context).m7860(null);
        if (m7860 != null) {
            parseColor = m7860.intValue();
        } else {
            Boolean bool = this.f3684;
            parseColor = Color.parseColor((bool != null ? !bool.booleanValue() : !d43.m4716(context)) ? "#efefef" : "#ff303030");
        }
        setBackgroundDrawable(m3955(context, parseColor));
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        recyclerView.setAdapter(e4Var);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ae0 ae0Var = (ae0) this.f3683.f4833;
        if (ae0Var != null) {
            ae0Var.onDismiss(this);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3954(int i2) {
        e4 e4Var = this.f3683;
        e4Var.f4832.remove(i2);
        e4Var.notifyItemRemoved(i2);
        if (e4Var.f4832.size() == 0) {
            try {
                dismiss();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LayerDrawable m3955(Context context, int i2) {
        HashMap hashMap = d43.O;
        float applyDimension = TypedValue.applyDimension(1, 8.0f, Resources.getSystem().getDisplayMetrics());
        GradientDrawable gradientDrawable = new GradientDrawable();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        Boolean bool = this.f3684;
        gradientDrawable.setColor(Color.parseColor((bool != null ? !bool.booleanValue() : !d43.m4716(context)) ? "#80bebebe" : "#80323232"));
        gradientDrawable2.setColor(i2);
        gradientDrawable.setCornerRadius(applyDimension);
        gradientDrawable2.setCornerRadius(applyDimension);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        layerDrawable.setLayerInset(1, 1, 1, 1, 1);
        return layerDrawable;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3956() {
        showAsDropDown(this.f3682);
    }
}
