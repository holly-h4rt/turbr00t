package androidx.recyclerview.widget;

import i.ed1;
import i.jk;
import i.p3;
import i.tw1;
import i.vk0;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final l f1459;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final tw1 f1461 = new tw1(30);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f1460 = new ArrayList();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f1462 = new ArrayList();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f1458 = 0;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ed1 f1457 = new ed1(this, 8);

    public a(l lVar) {
        this.f1459 = lVar;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m2457(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            p3 p3Var = (p3) arrayList.get(i2);
            p3Var.f11487 = null;
            this.f1461.mo9197(p3Var);
        }
        arrayList.clear();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int m2458(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList = this.f1462;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            p3 p3Var = (p3) arrayList.get(size);
            int i10 = p3Var.f11486;
            int i11 = p3Var.f11485;
            if (i10 == 8) {
                int i12 = p3Var.f11484;
                if (i11 < i12) {
                    i6 = i12;
                    i5 = i11;
                } else {
                    i5 = i12;
                    i6 = i11;
                }
                if (i2 < i5 || i2 > i6) {
                    if (i2 < i11) {
                        if (i3 == 1) {
                            p3Var.f11485 = i11 + 1;
                            i7 = i12 + 1;
                        } else if (i3 == 2) {
                            p3Var.f11485 = i11 - 1;
                            i7 = i12 - 1;
                        }
                        p3Var.f11484 = i7;
                    }
                } else if (i5 == i11) {
                    if (i3 == 1) {
                        i9 = i12 + 1;
                    } else {
                        if (i3 == 2) {
                            i9 = i12 - 1;
                        }
                        i2++;
                    }
                    p3Var.f11484 = i9;
                    i2++;
                } else {
                    if (i3 == 1) {
                        i8 = i11 + 1;
                    } else {
                        if (i3 == 2) {
                            i8 = i11 - 1;
                        }
                        i2--;
                    }
                    p3Var.f11485 = i8;
                    i2--;
                }
            } else if (i11 > i2) {
                if (i3 == 1) {
                    i4 = i11 + 1;
                } else if (i3 == 2) {
                    i4 = i11 - 1;
                }
                p3Var.f11485 = i4;
            } else if (i10 == 1) {
                i2 -= p3Var.f11484;
            } else if (i10 == 2) {
                i2 += p3Var.f11484;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            p3 p3Var2 = (p3) arrayList.get(size2);
            int i13 = p3Var2.f11486;
            int i14 = p3Var2.f11484;
            tw1 tw1Var = this.f1461;
            if (i13 == 8) {
                if (i14 != p3Var2.f11485 && i14 >= 0) {
                }
                arrayList.remove(size2);
                p3Var2.f11487 = null;
                tw1Var.mo9197(p3Var2);
            } else {
                if (i14 > 0) {
                }
                arrayList.remove(size2);
                p3Var2.f11487 = null;
                tw1Var.mo9197(p3Var2);
            }
        }
        return i2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2459(p3 p3Var, int i2) {
        l lVar = this.f1459;
        lVar.m2519(p3Var);
        RecyclerView recyclerView = lVar.f1505;
        int i3 = p3Var.f11486;
        if (i3 != 2) {
            if (i3 != 4) {
                jk.m6316("only remove and update ops can be dispatched in first pass");
                return;
            } else {
                recyclerView.viewRangeUpdate(i2, p3Var.f11484, p3Var.f11487);
                recyclerView.mItemsChanged = true;
                return;
            }
        }
        int i4 = p3Var.f11484;
        recyclerView.offsetPositionRecordsForRemove(i2, i4, true);
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.f12705 += i4;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m2460(int i2, int i3) {
        ArrayList arrayList = this.f1462;
        int size = arrayList.size();
        while (i3 < size) {
            p3 p3Var = (p3) arrayList.get(i3);
            int i4 = p3Var.f11486;
            int i5 = p3Var.f11485;
            if (i4 == 8) {
                if (i5 == i2) {
                    i2 = p3Var.f11484;
                } else {
                    if (i5 < i2) {
                        i2--;
                    }
                    if (p3Var.f11484 <= i2) {
                        i2++;
                    }
                }
            } else if (i5 > i2) {
                continue;
            } else if (i4 == 2) {
                int i6 = p3Var.f11484;
                if (i2 < i5 + i6) {
                    return -1;
                }
                i2 -= i6;
            } else if (i4 == 1) {
                i2 += p3Var.f11484;
            }
            i3++;
        }
        return i2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2461(p3 p3Var) {
        int i2;
        tw1 tw1Var;
        int i3 = p3Var.f11486;
        if (i3 == 1 || i3 == 8) {
            jk.m6316("should not dispatch add or move for pre layout");
            return;
        }
        int m2458 = m2458(p3Var.f11485, i3);
        int i4 = p3Var.f11485;
        int i5 = p3Var.f11486;
        if (i5 == 2) {
            i2 = 0;
        } else {
            if (i5 != 4) {
                vk0.m9707(p3Var, "op should be remove or update.");
                return;
            }
            i2 = 1;
        }
        int i6 = 1;
        int i7 = 1;
        while (true) {
            int i8 = p3Var.f11484;
            tw1Var = this.f1461;
            if (i6 >= i8) {
                break;
            }
            int m24582 = m2458((i2 * i6) + p3Var.f11485, p3Var.f11486);
            int i9 = p3Var.f11486;
            if (i9 == 2 ? m24582 != m2458 : !(i9 == 4 && m24582 == m2458 + 1)) {
                p3 m2465 = m2465(p3Var.f11487, i9, m2458, i7);
                m2459(m2465, i4);
                m2465.f11487 = null;
                tw1Var.mo9197(m2465);
                if (p3Var.f11486 == 4) {
                    i4 += i7;
                }
                i7 = 1;
                m2458 = m24582;
            } else {
                i7++;
            }
            i6++;
        }
        Object obj = p3Var.f11487;
        p3Var.f11487 = null;
        tw1Var.mo9197(p3Var);
        if (i7 > 0) {
            p3 m24652 = m2465(obj, p3Var.f11486, m2458, i7);
            m2459(m24652, i4);
            m24652.f11487 = null;
            tw1Var.mo9197(m24652);
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2462(p3 p3Var) {
        RecyclerView recyclerView;
        this.f1462.add(p3Var);
        int i2 = p3Var.f11486;
        l lVar = this.f1459;
        if (i2 == 1) {
            int i3 = p3Var.f11485;
            int i4 = p3Var.f11484;
            recyclerView = lVar.f1505;
            recyclerView.offsetPositionRecordsForInsert(i3, i4);
        } else if (i2 == 2) {
            int i5 = p3Var.f11485;
            int i6 = p3Var.f11484;
            recyclerView = lVar.f1505;
            recyclerView.offsetPositionRecordsForRemove(i5, i6, false);
        } else {
            if (i2 == 4) {
                int i7 = p3Var.f11485;
                int i8 = p3Var.f11484;
                Object obj = p3Var.f11487;
                RecyclerView recyclerView2 = lVar.f1505;
                recyclerView2.viewRangeUpdate(i7, i8, obj);
                recyclerView2.mItemsChanged = true;
                return;
            }
            if (i2 != 8) {
                vk0.m9707(p3Var, "Unknown update op type for ");
                return;
            }
            int i9 = p3Var.f11485;
            int i10 = p3Var.f11484;
            recyclerView = lVar.f1505;
            recyclerView.offsetPositionRecordsForMove(i9, i10);
        }
        recyclerView.mItemsAddedOrRemoved = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0149, code lost:
    
        if (r5 > r14.f11485) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x017a, code lost:
    
        r2.set(r3, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0181, code lost:
    
        if (r13.f11485 == r13.f11484) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0183, code lost:
    
        r2.set(r7, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x018a, code lost:
    
        if (r4 == null) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018c, code lost:
    
        r2.add(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0187, code lost:
    
        r2.remove(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0175, code lost:
    
        r13.f11484 = r5 - r14.f11484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0173, code lost:
    
        if (r5 >= r14.f11485) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113 A[SYNTHETIC] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2463() {
        ArrayList arrayList;
        int i2;
        char c;
        int i3;
        int i4;
        int i5;
        boolean z;
        char c2;
        p3 m2465;
        int i6;
        int i7;
        p3 m24652;
        boolean z2;
        boolean z3;
        Object obj;
        p3 p3Var;
        int i8;
        ed1 ed1Var = this.f1457;
        ed1Var.getClass();
        while (true) {
            arrayList = this.f1460;
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                i2 = 8;
                c = 65535;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((p3) arrayList.get(size)).f11486 != 8) {
                    z4 = true;
                } else if (z4) {
                    break;
                }
                size--;
            }
            i3 = 4;
            i4 = 2;
            if (size == -1) {
                break;
            }
            int i9 = size + 1;
            a aVar = (a) ed1Var.f4996;
            tw1 tw1Var = aVar.f1461;
            p3 p3Var2 = (p3) arrayList.get(size);
            p3 p3Var3 = (p3) arrayList.get(i9);
            int i10 = p3Var3.f11486;
            if (i10 == 1) {
                int i11 = p3Var2.f11484;
                int i12 = p3Var3.f11485;
                int i13 = i11 < i12 ? -1 : 0;
                int i14 = p3Var2.f11485;
                if (i14 < i12) {
                    i13++;
                } else {
                    p3Var2.f11485 = i14 + p3Var3.f11484;
                }
                int i15 = p3Var3.f11485;
                if (i15 <= i11) {
                    p3Var2.f11484 = i11 + p3Var3.f11484;
                }
                p3Var3.f11485 = i15 + i13;
                arrayList.set(size, p3Var3);
                arrayList.set(i9, p3Var2);
            } else if (i10 == 2) {
                int i16 = p3Var2.f11485;
                int i17 = p3Var2.f11484;
                int i18 = p3Var3.f11485;
                if (i16 < i17) {
                    z3 = i18 == i16 && p3Var3.f11484 == i17 - i16;
                    z2 = false;
                } else if (i18 == i17 + 1 && p3Var3.f11484 == i16 - i17) {
                    z3 = true;
                    z2 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i17 < i18) {
                    i18--;
                    p3Var3.f11485 = i18;
                } else {
                    int i19 = p3Var3.f11484;
                    if (i17 < i18 + i19) {
                        p3Var3.f11484 = i19 - 1;
                        p3Var2.f11486 = 2;
                        p3Var2.f11484 = 1;
                        if (p3Var3.f11484 == 0) {
                            arrayList.remove(i9);
                            p3Var3.f11487 = null;
                            tw1Var.mo9197(p3Var3);
                        }
                    }
                }
                int i20 = p3Var2.f11485;
                if (i20 <= i18) {
                    p3Var3.f11485 = i18 + 1;
                } else {
                    int i21 = i18 + p3Var3.f11484;
                    if (i20 < i21) {
                        obj = null;
                        p3 m24653 = aVar.m2465(null, 2, i20 + 1, i21 - i20);
                        p3Var3.f11484 = p3Var2.f11485 - p3Var3.f11485;
                        p3Var = m24653;
                        if (!z3) {
                            arrayList.set(size, p3Var3);
                            arrayList.remove(i9);
                            p3Var2.f11487 = obj;
                            tw1Var.mo9197(p3Var2);
                        } else if (z2) {
                            if (p3Var != null) {
                                int i22 = p3Var2.f11485;
                                if (i22 > p3Var.f11485) {
                                    p3Var2.f11485 = i22 - p3Var.f11484;
                                }
                                int i23 = p3Var2.f11484;
                                if (i23 > p3Var.f11485) {
                                    p3Var2.f11484 = i23 - p3Var.f11484;
                                }
                            }
                            int i24 = p3Var2.f11485;
                            if (i24 > p3Var3.f11485) {
                                p3Var2.f11485 = i24 - p3Var3.f11484;
                            }
                            i8 = p3Var2.f11484;
                        } else {
                            if (p3Var != null) {
                                int i25 = p3Var2.f11485;
                                if (i25 >= p3Var.f11485) {
                                    p3Var2.f11485 = i25 - p3Var.f11484;
                                }
                                int i26 = p3Var2.f11484;
                                if (i26 >= p3Var.f11485) {
                                    p3Var2.f11484 = i26 - p3Var.f11484;
                                }
                            }
                            int i27 = p3Var2.f11485;
                            if (i27 >= p3Var3.f11485) {
                                p3Var2.f11485 = i27 - p3Var3.f11484;
                            }
                            i8 = p3Var2.f11484;
                        }
                    }
                }
                obj = null;
                p3Var = null;
                if (!z3) {
                }
            } else if (i10 == 4) {
                int i28 = p3Var2.f11484;
                int i29 = p3Var3.f11485;
                if (i28 < i29) {
                    p3Var3.f11485 = i29 - 1;
                } else {
                    int i30 = p3Var3.f11484;
                    if (i28 < i29 + i30) {
                        p3Var3.f11484 = i30 - 1;
                        m2465 = aVar.m2465(p3Var3.f11487, 4, p3Var2.f11485, 1);
                        i6 = p3Var2.f11485;
                        i7 = p3Var3.f11485;
                        if (i6 > i7) {
                            p3Var3.f11485 = i7 + 1;
                        } else {
                            int i31 = i7 + p3Var3.f11484;
                            if (i6 < i31) {
                                int i32 = i31 - i6;
                                m24652 = aVar.m2465(p3Var3.f11487, 4, i6 + 1, i32);
                                p3Var3.f11484 -= i32;
                                arrayList.set(i9, p3Var2);
                                if (p3Var3.f11484 > 0) {
                                    arrayList.set(size, p3Var3);
                                } else {
                                    arrayList.remove(size);
                                    p3Var3.f11487 = null;
                                    tw1Var.mo9197(p3Var3);
                                }
                                if (m2465 != null) {
                                    arrayList.add(size, m2465);
                                }
                                if (m24652 != null) {
                                    arrayList.add(size, m24652);
                                }
                            }
                        }
                        m24652 = null;
                        arrayList.set(i9, p3Var2);
                        if (p3Var3.f11484 > 0) {
                        }
                        if (m2465 != null) {
                        }
                        if (m24652 != null) {
                        }
                    }
                }
                m2465 = null;
                i6 = p3Var2.f11485;
                i7 = p3Var3.f11485;
                if (i6 > i7) {
                }
                m24652 = null;
                arrayList.set(i9, p3Var2);
                if (p3Var3.f11484 > 0) {
                }
                if (m2465 != null) {
                }
                if (m24652 != null) {
                }
            }
        }
        int size2 = arrayList.size();
        int i33 = 0;
        while (i33 < size2) {
            p3 p3Var4 = (p3) arrayList.get(i33);
            int i34 = p3Var4.f11486;
            if (i34 != 1) {
                tw1 tw1Var2 = this.f1461;
                l lVar = this.f1459;
                if (i34 == i4) {
                    int i35 = p3Var4.f11485;
                    int i36 = p3Var4.f11484 + i35;
                    int i37 = i35;
                    int i38 = 0;
                    char c3 = 65535;
                    while (i37 < i36) {
                        RecyclerView recyclerView = lVar.f1505;
                        y findViewHolderForPosition = recyclerView.findViewHolderForPosition(i37, true);
                        if (findViewHolderForPosition != null) {
                            if (recyclerView.mChildHelper.f1469.contains(findViewHolderForPosition.itemView)) {
                                int i39 = RecyclerView.HORIZONTAL;
                            }
                            if (findViewHolderForPosition == null || m2467(i37)) {
                                if (c3 != 0) {
                                    m2461(m2465(null, 2, i35, i38));
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c2 = 1;
                            } else {
                                if (c3 == 1) {
                                    m2462(m2465(null, 2, i35, i38));
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c2 = 0;
                            }
                            if (z) {
                                i38++;
                            } else {
                                i37 -= i38;
                                i36 -= i38;
                                i38 = 1;
                            }
                            i37++;
                            c3 = c2;
                        }
                        findViewHolderForPosition = null;
                        if (findViewHolderForPosition == null) {
                        }
                        if (c3 != 0) {
                        }
                        c2 = 1;
                        if (z) {
                        }
                        i37++;
                        c3 = c2;
                    }
                    if (i38 != p3Var4.f11484) {
                        p3Var4.f11487 = null;
                        tw1Var2.mo9197(p3Var4);
                        i5 = 2;
                        p3Var4 = m2465(null, 2, i35, i38);
                    } else {
                        i5 = 2;
                    }
                    if (c3 == 0) {
                        m2461(p3Var4);
                    }
                } else if (i34 != i3) {
                    if (i34 == i2) {
                        m2462(p3Var4);
                    }
                    i5 = i4;
                } else {
                    int i40 = p3Var4.f11485;
                    int i41 = p3Var4.f11484 + i40;
                    char c4 = c;
                    int i42 = i40;
                    int i43 = 0;
                    while (i40 < i41) {
                        RecyclerView recyclerView2 = lVar.f1505;
                        y findViewHolderForPosition2 = recyclerView2.findViewHolderForPosition(i40, true);
                        if (findViewHolderForPosition2 != null) {
                            if (recyclerView2.mChildHelper.f1469.contains(findViewHolderForPosition2.itemView)) {
                                int i44 = RecyclerView.HORIZONTAL;
                            }
                            if (findViewHolderForPosition2 == null || m2467(i40)) {
                                if (c4 == 0) {
                                    m2461(m2465(p3Var4.f11487, 4, i42, i43));
                                    i42 = i40;
                                    i43 = 0;
                                }
                                c4 = 1;
                            } else {
                                if (c4 == 1) {
                                    m2462(m2465(p3Var4.f11487, 4, i42, i43));
                                    i42 = i40;
                                    i43 = 0;
                                }
                                c4 = 0;
                            }
                            i43++;
                            i40++;
                        }
                        findViewHolderForPosition2 = null;
                        if (findViewHolderForPosition2 == null) {
                        }
                        if (c4 == 0) {
                        }
                        c4 = 1;
                        i43++;
                        i40++;
                    }
                    if (i43 != p3Var4.f11484) {
                        Object obj2 = p3Var4.f11487;
                        p3Var4.f11487 = null;
                        tw1Var2.mo9197(p3Var4);
                        p3Var4 = m2465(obj2, 4, i42, i43);
                    }
                    if (c4 == 0) {
                        m2461(p3Var4);
                    } else {
                        m2462(p3Var4);
                    }
                    i5 = 2;
                }
                i33++;
                i4 = i5;
                i3 = 4;
                i2 = 8;
                c = 65535;
            } else {
                i5 = i4;
            }
            m2462(p3Var4);
            i33++;
            i4 = i5;
            i3 = 4;
            i2 = 8;
            c = 65535;
        }
        arrayList.clear();
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m2464() {
        return this.f1460.size() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final p3 m2465(Object obj, int i2, int i3, int i4) {
        p3 p3Var = (p3) this.f1461.mo9196();
        p3 p3Var2 = p3Var;
        if (p3Var == null) {
            p3Var2 = new Object();
        }
        p3Var2.f11486 = i2;
        p3Var2.f11485 = i3;
        p3Var2.f11484 = i4;
        p3Var2.f11487 = obj;
        return p3Var2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2466() {
        ArrayList arrayList = this.f1462;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f1459.m2519((p3) arrayList.get(i2));
        }
        m2457(arrayList);
        this.f1458 = 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m2467(int i2) {
        ArrayList arrayList = this.f1462;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p3 p3Var = (p3) arrayList.get(i3);
            int i4 = p3Var.f11486;
            if (i4 != 8) {
                if (i4 == 1) {
                    int i5 = p3Var.f11485;
                    int i6 = p3Var.f11484 + i5;
                    while (i5 < i6) {
                        if (m2460(i5, i3 + 1) == i2) {
                            return true;
                        }
                        i5++;
                    }
                } else {
                    continue;
                }
            } else {
                if (m2460(p3Var.f11484, i3 + 1) == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2468() {
        RecyclerView recyclerView;
        m2466();
        ArrayList arrayList = this.f1460;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            p3 p3Var = (p3) arrayList.get(i2);
            int i3 = p3Var.f11486;
            l lVar = this.f1459;
            if (i3 != 1) {
                if (i3 == 2) {
                    lVar.m2519(p3Var);
                    int i4 = p3Var.f11485;
                    int i5 = p3Var.f11484;
                    RecyclerView recyclerView2 = lVar.f1505;
                    recyclerView2.offsetPositionRecordsForRemove(i4, i5, true);
                    recyclerView2.mItemsAddedOrRemoved = true;
                    recyclerView2.mState.f12705 += i5;
                } else if (i3 == 4) {
                    lVar.m2519(p3Var);
                    int i6 = p3Var.f11485;
                    int i7 = p3Var.f11484;
                    Object obj = p3Var.f11487;
                    RecyclerView recyclerView3 = lVar.f1505;
                    recyclerView3.viewRangeUpdate(i6, i7, obj);
                    recyclerView3.mItemsChanged = true;
                } else if (i3 == 8) {
                    lVar.m2519(p3Var);
                    int i8 = p3Var.f11485;
                    int i9 = p3Var.f11484;
                    recyclerView = lVar.f1505;
                    recyclerView.offsetPositionRecordsForMove(i8, i9);
                }
            } else {
                lVar.m2519(p3Var);
                int i10 = p3Var.f11485;
                int i11 = p3Var.f11484;
                recyclerView = lVar.f1505;
                recyclerView.offsetPositionRecordsForInsert(i10, i11);
            }
            recyclerView.mItemsAddedOrRemoved = true;
        }
        m2457(arrayList);
        this.f1458 = 0;
    }
}
