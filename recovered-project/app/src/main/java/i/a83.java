package i;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a83 implements z6, j43 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ v73 f2599;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2600;

    public /* synthetic */ a83(v73 v73Var, int i2) {
        this.f2600 = i2;
        this.f2599 = v73Var;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m3373(a7 a7Var) {
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    private final void m3374(a7 a7Var) {
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    private final void m3375(a7 a7Var) {
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    private final void m3376(a7 a7Var) {
    }

    @Override // i.z6
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo3377(a7 a7Var) {
        int i2 = this.f2600;
        v73 v73Var = this.f2599;
        if (i2 != 0) {
            i83 i83Var = (i83) v73Var;
            HashMap hashMap = i83Var.f7082;
            ei0 ei0Var = i83Var.f7089;
            if (ei0Var != null) {
                ei0Var.mo3377(a7Var);
            }
            hashMap.remove(a7Var);
            if (hashMap.isEmpty()) {
                i83Var.f7089 = null;
                return;
            }
            return;
        }
        d83 d83Var = (d83) v73Var;
        HashMap hashMap2 = d83Var.f4281;
        ei0 ei0Var2 = d83Var.f4287;
        if (ei0Var2 != null) {
            ei0Var2.mo3377(a7Var);
        }
        hashMap2.remove(a7Var);
        if (hashMap2.isEmpty()) {
            d83Var.f4287 = null;
        }
    }

    @Override // i.j43
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo3378(k43 k43Var) {
        View view;
        View view2;
        View view3;
        int i2 = this.f2600;
        v73 v73Var = this.f2599;
        int i3 = 64;
        int i4 = 32;
        int i5 = 0;
        if (i2 != 0) {
            float f = k43Var.f8197;
            i83 i83Var = (i83) v73Var;
            WeakReference weakReference = i83Var.f7091;
            h83 h83Var = (h83) i83Var.f7082.get(k43Var);
            if ((h83Var.f6517 & 511) != 0 && (view3 = (View) weakReference.get()) != null) {
                view3.invalidate();
            }
            ArrayList arrayList = h83Var.f6516;
            int size = arrayList.size();
            while (i5 < size) {
                g83 g83Var = (g83) arrayList.get(i5);
                float f2 = (g83Var.f6000 * f) + g83Var.f5998;
                int i6 = g83Var.f5999;
                b7 b7Var = i83Var.f7090;
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 4) {
                            if (i6 != 8) {
                                if (i6 != 16) {
                                    if (i6 != 32) {
                                        if (i6 != i3) {
                                            if (i6 == 128) {
                                                if (((View) b7Var.f3015.get()) != null) {
                                                    f2 -= r3.getLeft();
                                                }
                                            } else if (i6 == 256) {
                                                if (((View) b7Var.f3015.get()) != null) {
                                                    f2 -= r3.getTop();
                                                }
                                            } else if (i6 == 512) {
                                                b7Var.m3680(f2);
                                            }
                                        } else if (b7Var.f3025 != f2) {
                                            b7Var.m3684();
                                            b7Var.f3025 = f2;
                                            b7Var.m3682();
                                        }
                                    } else if (b7Var.f3014 != f2) {
                                        b7Var.m3684();
                                        b7Var.f3014 = f2;
                                        b7Var.m3682();
                                    }
                                } else if (b7Var.f3026 != f2) {
                                    b7Var.m3684();
                                    b7Var.f3026 = f2;
                                    b7Var.m3682();
                                }
                            } else if (b7Var.f3019 != f2) {
                                b7Var.m3684();
                                b7Var.f3019 = f2;
                                b7Var.m3682();
                            }
                        } else if (b7Var.f3021 != f2) {
                            b7Var.m3684();
                            b7Var.f3021 = f2;
                            b7Var.m3682();
                        }
                        i5++;
                        i3 = 64;
                    }
                    b7Var.m3679(f2);
                    i5++;
                    i3 = 64;
                }
                b7Var.m3678(f2);
                i5++;
                i3 = 64;
            }
            view = (View) weakReference.get();
            if (view == null) {
                return;
            }
        } else {
            float f3 = k43Var.f8197;
            d83 d83Var = (d83) v73Var;
            WeakReference weakReference2 = d83Var.f4289;
            c83 c83Var = (c83) d83Var.f4281.get(k43Var);
            if ((c83Var.f3606 & 511) != 0 && (view2 = (View) weakReference2.get()) != null) {
                view2.invalidate();
            }
            ArrayList arrayList2 = c83Var.f3605;
            int size2 = arrayList2.size();
            while (i5 < size2) {
                b83 b83Var = (b83) arrayList2.get(i5);
                float f4 = (b83Var.f3073 * f3) + b83Var.f3071;
                int i7 = b83Var.f3072;
                View view4 = (View) weakReference2.get();
                if (view4 != null) {
                    if (i7 == 1) {
                        view4.setTranslationX(f4);
                    } else if (i7 == 2) {
                        view4.setTranslationY(f4);
                    } else if (i7 == 4) {
                        view4.setScaleX(f4);
                    } else if (i7 == 8) {
                        view4.setScaleY(f4);
                    } else if (i7 == 16) {
                        view4.setRotation(f4);
                    } else if (i7 == i4) {
                        view4.setRotationX(f4);
                    } else if (i7 == 64) {
                        view4.setRotationY(f4);
                    } else if (i7 == 128) {
                        view4.setX(f4);
                    } else if (i7 == 256) {
                        view4.setY(f4);
                    } else if (i7 == 512) {
                        view4.setAlpha(f4);
                    }
                }
                i5++;
                i4 = 32;
            }
            view = (View) weakReference2.get();
            if (view == null) {
                return;
            }
        }
        view.invalidate();
    }

    @Override // i.z6
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo3379(a7 a7Var) {
    }

    @Override // i.z6
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo3380(a7 a7Var) {
    }

    @Override // i.z6
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo3381(a7 a7Var) {
        ei0 ei0Var;
        int i2 = this.f2600;
        v73 v73Var = this.f2599;
        if (i2 != 0) {
            ei0Var = ((i83) v73Var).f7089;
            if (ei0Var == null) {
                return;
            }
        } else {
            ei0Var = ((d83) v73Var).f4287;
            if (ei0Var == null) {
                return;
            }
        }
        ei0Var.mo3381(a7Var);
    }
}
