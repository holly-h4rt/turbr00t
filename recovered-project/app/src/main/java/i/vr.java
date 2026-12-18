package i;

import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vr extends BaseAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final xr f15400;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int[] f15401;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f15402;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f15403;

    public vr(xr xrVar, int[] iArr, int i2, int i3) {
        this.f15400 = xrVar;
        this.f15401 = iArr;
        this.f15403 = i2;
        this.f15402 = i3;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f15401.length;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return Integer.valueOf(this.f15401[i2]);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        ur urVar;
        View view2;
        if (view == null) {
            urVar = new ur(this, viewGroup.getContext());
            view2 = urVar.f14816;
        } else {
            urVar = (ur) view.getTag();
            view2 = view;
        }
        vr vrVar = urVar.f14813;
        int[] iArr = vrVar.f15401;
        int i3 = iArr[i2];
        int alpha = Color.alpha(i3);
        ColorPanelView colorPanelView = urVar.f14815;
        colorPanelView.setColor(i3);
        ImageView imageView = urVar.f14817;
        int i4 = 0;
        imageView.setImageResource(vrVar.f15403 == i2 ? R.drawable.cpv_preset_checked : 0);
        if (alpha == 255) {
            if (i2 != vrVar.f15403 || os.m7746(iArr[i2]) < 0.65d) {
                imageView.setColorFilter((ColorFilter) null);
            }
            imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        } else if (alpha <= 165) {
            colorPanelView.setBorderColor(i3 | (-16777216));
            imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        } else {
            colorPanelView.setBorderColor(urVar.f14814);
            imageView.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        colorPanelView.setOnClickListener(new sr(urVar, i2));
        colorPanelView.setOnLongClickListener(new tr(urVar, i4));
        return view2;
    }
}
