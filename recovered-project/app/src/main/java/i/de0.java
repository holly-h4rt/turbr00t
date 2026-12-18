package i;

import android.widget.ListView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class de0 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f4378;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ int f4379;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ int f4380;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4381 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ee0 f4382;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f4383;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ListView f4384;

    public /* synthetic */ de0(ee0 ee0Var, int i2, ListView listView, int i3, int i4, int i5) {
        this.f4382 = ee0Var;
        this.f4383 = i2;
        this.f4384 = listView;
        this.f4378 = i3;
        this.f4379 = i4;
        this.f4380 = i5;
    }

    public /* synthetic */ de0(ee0 ee0Var, ListView listView, int i2, int i3, int i4, int i5) {
        this.f4382 = ee0Var;
        this.f4384 = listView;
        this.f4383 = i2;
        this.f4378 = i3;
        this.f4379 = i4;
        this.f4380 = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f4381 == 0) {
            int i2 = this.f4383;
            ListView listView = this.f4384;
            if (i2 > 0) {
                listView.setSelection(i2);
            }
            listView.postDelayed(new de0(this.f4382, listView, i2, this.f4378, this.f4379, this.f4380), 250L);
            return;
        }
        ee0 ee0Var = this.f4382;
        ListView listView2 = this.f4384;
        try {
            Object itemAtPosition = listView2.getItemAtPosition(this.f4383);
            if (itemAtPosition instanceof lx1) {
                ((lx1) itemAtPosition).mo7044(ee0Var.getActivity().getTheme());
            }
        } catch (Throwable unused) {
        }
        int i3 = this.f4378;
        if (i3 >= 0) {
            try {
                if (i3 < listView2.getCount()) {
                    Object itemAtPosition2 = listView2.getItemAtPosition(i3);
                    if (itemAtPosition2 instanceof lx1) {
                        ((lx1) itemAtPosition2).mo7044(ee0Var.getActivity().getTheme());
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        int i4 = this.f4379;
        if (i4 >= 0) {
            try {
                if (i4 < listView2.getCount()) {
                    Object itemAtPosition3 = listView2.getItemAtPosition(i4);
                    if (itemAtPosition3 instanceof lx1) {
                        ((lx1) itemAtPosition3).mo7044(ee0Var.getActivity().getTheme());
                    }
                }
            } catch (Throwable unused3) {
            }
        }
        int i5 = this.f4380;
        if (i5 >= 0) {
            try {
                if (i5 < listView2.getCount()) {
                    Object itemAtPosition4 = listView2.getItemAtPosition(i5);
                    if (itemAtPosition4 instanceof lx1) {
                        ((lx1) itemAtPosition4).mo7044(ee0Var.getActivity().getTheme());
                    }
                }
            } catch (Throwable unused4) {
            }
        }
    }
}
