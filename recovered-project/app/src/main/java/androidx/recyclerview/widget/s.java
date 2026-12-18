package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import i.fq;
import i.i63;
import i.jk;
import i.l50;
import i.m32;
import i.mw;
import i.n32;
import i.qk0;
import i.u32;
import i.v32;
import i.vk0;
import i.vs1;
import i.x0;
import i.y0;
import i.zw1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f1508;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f1509;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final List f1510;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public n32 f1511;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ RecyclerView f1512;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ArrayList f1513;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f1514;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f1515;

    public s(RecyclerView recyclerView) {
        this.f1512 = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f1514 = arrayList;
        this.f1513 = null;
        this.f1515 = new ArrayList();
        this.f1510 = Collections.unmodifiableList(arrayList);
        this.f1508 = 2;
        this.f1509 = 2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m2528(ViewGroup viewGroup, boolean z) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                m2528((ViewGroup) childAt, true);
            }
        }
        if (z) {
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
            } else {
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m2529(View view) {
        ArrayList arrayList;
        y childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean hasAnyOfTheFlags = childViewHolderInt.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f1512;
        if (!hasAnyOfTheFlags && childViewHolderInt.isUpdated() && !recyclerView.canReuseUpdatedViewHolder(childViewHolderInt)) {
            if (this.f1513 == null) {
                this.f1513 = new ArrayList();
            }
            childViewHolderInt.setScrapContainer(this, true);
            arrayList = this.f1513;
        } else if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !recyclerView.mAdapter.hasStableIds()) {
            jk.m6316(vs1.m9736(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
            return;
        } else {
            childViewHolderInt.setScrapContainer(this, false);
            arrayList = this.f1514;
        }
        arrayList.add(childViewHolderInt);
    }

    /* JADX WARN: Code restructure failed: missing block: B:238:0x0430, code lost:
    
        if ((r12 + r10) >= r30) goto L235;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x039c  */
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y m2530(int i2, long j) {
        y yVar;
        boolean z;
        long j2;
        long j3;
        boolean z2;
        long j4;
        boolean z3;
        boolean z4;
        StringBuilder sb;
        ViewGroup.LayoutParams layoutParams;
        RecyclerView.LayoutParams layoutParams2;
        ViewGroup.LayoutParams generateLayoutParams;
        RecyclerView findNestedRecyclerView;
        y yVar2;
        View view;
        y yVar3;
        boolean z5;
        int size;
        int m2460;
        RecyclerView recyclerView = this.f1512;
        if (i2 < 0 || i2 >= recyclerView.mState.m8759()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i2 + "(" + i2 + "). Item count:" + recyclerView.mState.m8759() + recyclerView.exceptionLabel());
        }
        if (recyclerView.mState.f12701) {
            ArrayList arrayList = this.f1513;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        yVar = (y) this.f1513.get(i3);
                        if (!yVar.wasReturnedFromScrap() && yVar.getLayoutPosition() == i2) {
                            yVar.addFlags(32);
                            break;
                        }
                        i3++;
                    } else if (recyclerView.mAdapter.hasStableIds() && (m2460 = recyclerView.mAdapterHelper.m2460(i2, 0)) > 0 && m2460 < recyclerView.mAdapter.getItemCount()) {
                        long itemId = recyclerView.mAdapter.getItemId(m2460);
                        for (int i4 = 0; i4 < size; i4++) {
                            y yVar4 = (y) this.f1513.get(i4);
                            if (!yVar4.wasReturnedFromScrap() && yVar4.getItemId() == itemId) {
                                yVar4.addFlags(32);
                                yVar = yVar4;
                                break;
                            }
                        }
                    }
                }
                if (yVar != null) {
                    z = true;
                    ArrayList arrayList2 = this.f1514;
                    ArrayList arrayList3 = this.f1515;
                    if (yVar == null) {
                        int size2 = arrayList2.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            yVar3 = (y) arrayList2.get(i5);
                            if (!yVar3.wasReturnedFromScrap() && yVar3.getLayoutPosition() == i2 && !yVar3.isInvalid() && (recyclerView.mState.f12701 || !yVar3.isRemoved())) {
                                yVar3.addFlags(32);
                                break;
                            }
                        }
                        ArrayList arrayList4 = recyclerView.mChildHelper.f1469;
                        int size3 = arrayList4.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size3) {
                                view = null;
                                break;
                            }
                            view = (View) arrayList4.get(i6);
                            y childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                            if (childViewHolderInt.getLayoutPosition() == i2 && !childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved()) {
                                break;
                            }
                            i6++;
                        }
                        if (view != null) {
                            y childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                            b bVar = recyclerView.mChildHelper;
                            fq fqVar = bVar.f1467;
                            int indexOfChild = bVar.f1468.f15532.indexOfChild(view);
                            if (indexOfChild < 0) {
                                vk0.m9707(view, "view is not a child, cannot hide ");
                                return null;
                            }
                            if (!fqVar.m5421(indexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                            }
                            fqVar.m5423(indexOfChild);
                            bVar.m2474(view);
                            int m2479 = recyclerView.mChildHelper.m2479(view);
                            if (m2479 == -1) {
                                sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                sb.append(childViewHolderInt2);
                                jk.m6318(vs1.m9736(recyclerView, sb));
                                return null;
                            }
                            recyclerView.mChildHelper.m2484(m2479);
                            m2529(view);
                            childViewHolderInt2.addFlags(8224);
                            yVar = childViewHolderInt2;
                        } else {
                            int size4 = arrayList3.size();
                            for (int i7 = 0; i7 < size4; i7++) {
                                yVar3 = (y) arrayList3.get(i7);
                                if (!yVar3.isInvalid() && yVar3.getLayoutPosition() == i2 && !yVar3.isAttachedToTransitionOverlay()) {
                                    arrayList3.remove(i7);
                                    if (RecyclerView.sVerboseLoggingEnabled) {
                                        yVar3.toString();
                                    }
                                    yVar = yVar3;
                                }
                            }
                            yVar = null;
                        }
                        if (yVar != null) {
                            if (!yVar.isRemoved()) {
                                int i8 = yVar.mPosition;
                                if (i8 < 0 || i8 >= recyclerView.mAdapter.getItemCount()) {
                                    StringBuilder sb2 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                                    sb2.append(yVar);
                                    l50.m6673(vs1.m9736(recyclerView, sb2));
                                    return null;
                                }
                                z5 = (recyclerView.mState.f12701 || recyclerView.mAdapter.getItemViewType(yVar.mPosition) == yVar.getItemViewType()) && (!recyclerView.mAdapter.hasStableIds() || yVar.getItemId() == recyclerView.mAdapter.getItemId(yVar.mPosition));
                            } else {
                                if (RecyclerView.sDebugAssertionsEnabled && !recyclerView.mState.f12701) {
                                    sb = new StringBuilder("should not receive a removed view unless it is pre layout");
                                    jk.m6318(vs1.m9736(recyclerView, sb));
                                    return null;
                                }
                                z5 = recyclerView.mState.f12701;
                            }
                            if (z5) {
                                z = true;
                            } else {
                                yVar.addFlags(4);
                                if (yVar.isScrap()) {
                                    recyclerView.removeDetachedView(yVar.itemView, false);
                                    yVar.unScrap();
                                } else if (yVar.wasReturnedFromScrap()) {
                                    yVar.clearReturnedFromScrapFlag();
                                }
                                m2532(yVar);
                                yVar = null;
                            }
                        }
                    }
                    if (yVar != null) {
                        int m24602 = recyclerView.mAdapterHelper.m2460(i2, 0);
                        if (m24602 < 0 || m24602 >= recyclerView.mAdapter.getItemCount()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i2 + "(offset:" + m24602 + ").state:" + recyclerView.mState.m8759() + recyclerView.exceptionLabel());
                        }
                        int itemViewType = recyclerView.mAdapter.getItemViewType(m24602);
                        j2 = 0;
                        if (recyclerView.mAdapter.hasStableIds()) {
                            long itemId2 = recyclerView.mAdapter.getItemId(m24602);
                            int size5 = arrayList2.size() - 1;
                            while (true) {
                                if (size5 >= 0) {
                                    j3 = 4;
                                    y yVar5 = (y) arrayList2.get(size5);
                                    if (yVar5.getItemId() == itemId2 && !yVar5.wasReturnedFromScrap()) {
                                        if (itemViewType == yVar5.getItemViewType()) {
                                            yVar5.addFlags(32);
                                            if (yVar5.isRemoved() && !recyclerView.mState.f12701) {
                                                yVar5.setFlags(2, 14);
                                            }
                                            yVar = yVar5;
                                        } else {
                                            arrayList2.remove(size5);
                                            recyclerView.removeDetachedView(yVar5.itemView, false);
                                            y childViewHolderInt3 = RecyclerView.getChildViewHolderInt(yVar5.itemView);
                                            childViewHolderInt3.mScrapContainer = null;
                                            childViewHolderInt3.mInChangeScrap = false;
                                            childViewHolderInt3.clearReturnedFromScrapFlag();
                                            m2532(childViewHolderInt3);
                                        }
                                    }
                                    size5--;
                                } else {
                                    j3 = 4;
                                    int size6 = arrayList3.size() - 1;
                                    while (true) {
                                        if (size6 < 0) {
                                            break;
                                        }
                                        y yVar6 = (y) arrayList3.get(size6);
                                        if (yVar6.getItemId() != itemId2 || yVar6.isAttachedToTransitionOverlay()) {
                                            size6--;
                                        } else if (itemViewType == yVar6.getItemViewType()) {
                                            arrayList3.remove(size6);
                                            yVar = yVar6;
                                        } else {
                                            m2538(size6);
                                        }
                                    }
                                    yVar = null;
                                }
                            }
                            if (yVar != null) {
                                yVar.mPosition = m24602;
                                z = true;
                            }
                        } else {
                            j3 = 4;
                        }
                        if (yVar == null) {
                            int i9 = RecyclerView.HORIZONTAL;
                            m32 m32Var = (m32) m2536().f9979.get(itemViewType);
                            if (m32Var != null) {
                                ArrayList arrayList5 = m32Var.f9342;
                                if (!arrayList5.isEmpty()) {
                                    for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                                        if (!((y) arrayList5.get(size7)).isAttachedToTransitionOverlay()) {
                                            yVar2 = (y) arrayList5.remove(size7);
                                            break;
                                        }
                                    }
                                }
                            }
                            yVar2 = null;
                            if (yVar2 != null) {
                                yVar2.resetInternal();
                                if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                                    View view2 = yVar2.itemView;
                                    if (view2 instanceof ViewGroup) {
                                        m2528((ViewGroup) view2, false);
                                    }
                                }
                            }
                            yVar = yVar2;
                        }
                        if (yVar == null) {
                            long nanoTime = recyclerView.getNanoTime();
                            if (j != Long.MAX_VALUE) {
                                long j5 = this.f1511.m7458(itemViewType).f9343;
                                if (j5 != 0 && j5 + nanoTime >= j) {
                                    return null;
                                }
                            }
                            yVar = recyclerView.mAdapter.createViewHolder(recyclerView, itemViewType);
                            if (RecyclerView.ALLOW_THREAD_GAP_WORK && (findNestedRecyclerView = RecyclerView.findNestedRecyclerView(yVar.itemView)) != null) {
                                yVar.mNestedRecyclerView = new WeakReference<>(findNestedRecyclerView);
                            }
                            long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                            m32 m7458 = this.f1511.m7458(itemViewType);
                            long j6 = m7458.f9343;
                            if (j6 != 0) {
                                nanoTime2 = (nanoTime2 / j3) + ((j6 / j3) * 3);
                            }
                            m7458.f9343 = nanoTime2;
                        }
                    } else {
                        j2 = 0;
                        j3 = 4;
                    }
                    if (z && !recyclerView.mState.f12701 && yVar.hasAnyOfTheFlags(8192)) {
                        yVar.setFlags(0, 8192);
                        if (recyclerView.mState.f12700) {
                            recyclerView.recordAnimationInfoIfBouncedHiddenView(yVar, recyclerView.mItemAnimator.recordPreLayoutInformation(recyclerView.mState, yVar, n.buildAdapterChangeFlagsForAnimations(yVar) | 4096, yVar.getUnmodifiedPayloads()));
                        }
                    }
                    if (!recyclerView.mState.f12701 && yVar.isBound()) {
                        yVar.mPreLayoutPosition = i2;
                    } else if (yVar.isBound() || yVar.needsUpdate() || yVar.isInvalid()) {
                        if (!RecyclerView.sDebugAssertionsEnabled && yVar.isRemoved()) {
                            sb = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                            sb.append(yVar);
                            jk.m6318(vs1.m9736(recyclerView, sb));
                            return null;
                        }
                        int m24603 = recyclerView.mAdapterHelper.m2460(i2, 0);
                        yVar.mBindingAdapter = null;
                        yVar.mOwnerRecyclerView = recyclerView;
                        int itemViewType2 = yVar.getItemViewType();
                        long nanoTime3 = recyclerView.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            long j7 = this.f1511.m7458(itemViewType2).f9340;
                            if (j7 != j2) {
                            }
                        }
                        if (yVar.isTmpDetached()) {
                            z2 = false;
                        } else {
                            recyclerView.attachViewToParent(yVar.itemView, recyclerView.getChildCount(), yVar.itemView.getLayoutParams());
                            z2 = true;
                        }
                        recyclerView.mAdapter.bindViewHolder(yVar, m24603);
                        if (z2) {
                            recyclerView.detachViewFromParent(yVar.itemView);
                        }
                        long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
                        m32 m74582 = this.f1511.m7458(yVar.getItemViewType());
                        j4 = m74582.f9340;
                        if (j4 != j2) {
                            nanoTime4 = (nanoTime4 / j3) + ((j4 / j3) * 3);
                        }
                        m74582.f9340 = nanoTime4;
                        if (recyclerView.isAccessibilityEnabled()) {
                            z3 = true;
                        } else {
                            View view3 = yVar.itemView;
                            if (view3.getImportantForAccessibility() == 0) {
                                z3 = true;
                                view3.setImportantForAccessibility(1);
                            } else {
                                z3 = true;
                            }
                            v32 v32Var = recyclerView.mAccessibilityDelegate;
                            if (v32Var != null) {
                                y0 itemDelegate = v32Var.getItemDelegate();
                                if (itemDelegate instanceof u32) {
                                    u32 u32Var = (u32) itemDelegate;
                                    View.AccessibilityDelegate m6033 = i63.m6033(view3);
                                    y0 y0Var = m6033 != null ? m6033 instanceof x0 ? ((x0) m6033).f15965 : new y0(m6033) : null;
                                    if (y0Var != null && y0Var != u32Var) {
                                        u32Var.f14406.put(view3, y0Var);
                                    }
                                }
                                i63.m6030(view3, itemDelegate);
                            }
                        }
                        if (recyclerView.mState.f12701) {
                            yVar.mPreLayoutPosition = i2;
                        }
                        z4 = z3;
                        layoutParams = yVar.itemView.getLayoutParams();
                        if (layoutParams == null) {
                            generateLayoutParams = recyclerView.generateDefaultLayoutParams();
                        } else {
                            if (recyclerView.checkLayoutParams(layoutParams)) {
                                layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                                layoutParams2.mViewHolder = yVar;
                                if (z || !z4) {
                                    z3 = false;
                                }
                                layoutParams2.mPendingInvalidate = z3;
                                return yVar;
                            }
                            generateLayoutParams = recyclerView.generateLayoutParams(layoutParams);
                        }
                        layoutParams2 = (RecyclerView.LayoutParams) generateLayoutParams;
                        yVar.itemView.setLayoutParams(layoutParams2);
                        layoutParams2.mViewHolder = yVar;
                        if (z) {
                        }
                        z3 = false;
                        layoutParams2.mPendingInvalidate = z3;
                        return yVar;
                    }
                    z4 = false;
                    z3 = true;
                    layoutParams = yVar.itemView.getLayoutParams();
                    if (layoutParams == null) {
                    }
                    layoutParams2 = (RecyclerView.LayoutParams) generateLayoutParams;
                    yVar.itemView.setLayoutParams(layoutParams2);
                    layoutParams2.mViewHolder = yVar;
                    if (z) {
                    }
                    z3 = false;
                    layoutParams2.mPendingInvalidate = z3;
                    return yVar;
                }
            }
            yVar = null;
            if (yVar != null) {
            }
        } else {
            yVar = null;
        }
        z = false;
        ArrayList arrayList22 = this.f1514;
        ArrayList arrayList32 = this.f1515;
        if (yVar == null) {
        }
        if (yVar != null) {
        }
        if (z) {
            yVar.setFlags(0, 8192);
            if (recyclerView.mState.f12700) {
            }
        }
        if (!recyclerView.mState.f12701) {
        }
        if (yVar.isBound()) {
        }
        if (!RecyclerView.sDebugAssertionsEnabled) {
        }
        int m246032 = recyclerView.mAdapterHelper.m2460(i2, 0);
        yVar.mBindingAdapter = null;
        yVar.mOwnerRecyclerView = recyclerView;
        int itemViewType22 = yVar.getItemViewType();
        long nanoTime32 = recyclerView.getNanoTime();
        if (j != Long.MAX_VALUE) {
        }
        if (yVar.isTmpDetached()) {
        }
        recyclerView.mAdapter.bindViewHolder(yVar, m246032);
        if (z2) {
        }
        long nanoTime42 = recyclerView.getNanoTime() - nanoTime32;
        m32 m745822 = this.f1511.m7458(yVar.getItemViewType());
        j4 = m745822.f9340;
        if (j4 != j2) {
        }
        m745822.f9340 = nanoTime42;
        if (recyclerView.isAccessibilityEnabled()) {
        }
        if (recyclerView.mState.f12701) {
        }
        z4 = z3;
        layoutParams = yVar.itemView.getLayoutParams();
        if (layoutParams == null) {
        }
        layoutParams2 = (RecyclerView.LayoutParams) generateLayoutParams;
        yVar.itemView.setLayoutParams(layoutParams2);
        layoutParams2.mViewHolder = yVar;
        if (z) {
        }
        z3 = false;
        layoutParams2.mPendingInvalidate = z3;
        return yVar;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m2531(View view) {
        y childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean isTmpDetached = childViewHolderInt.isTmpDetached();
        RecyclerView recyclerView = this.f1512;
        if (isTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (childViewHolderInt.isScrap()) {
            childViewHolderInt.unScrap();
        } else if (childViewHolderInt.wasReturnedFromScrap()) {
            childViewHolderInt.clearReturnedFromScrapFlag();
        }
        m2532(childViewHolderInt);
        if (recyclerView.mItemAnimator == null || childViewHolderInt.isRecyclable()) {
            return;
        }
        recyclerView.mItemAnimator.endAnimation(childViewHolderInt);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m2532(y yVar) {
        StringBuilder sb;
        boolean z;
        boolean z2;
        boolean isScrap = yVar.isScrap();
        RecyclerView recyclerView = this.f1512;
        if (isScrap || yVar.itemView.getParent() != null) {
            StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb2.append(yVar.isScrap());
            sb2.append(" isAttached:");
            sb2.append(yVar.itemView.getParent() != null);
            sb2.append(recyclerView.exceptionLabel());
            throw new IllegalArgumentException(sb2.toString());
        }
        if (yVar.isTmpDetached()) {
            sb = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
        } else {
            if (yVar.shouldIgnore()) {
                sb = new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.");
                jk.m6316(vs1.m9736(recyclerView, sb));
            }
            boolean doesTransientStatePreventRecycling = yVar.doesTransientStatePreventRecycling();
            m mVar = recyclerView.mAdapter;
            boolean z3 = mVar != null && doesTransientStatePreventRecycling && mVar.onFailedToRecycleView(yVar);
            boolean z4 = RecyclerView.sDebugAssertionsEnabled;
            ArrayList arrayList = this.f1515;
            if (!z4 || !arrayList.contains(yVar)) {
                if (z3 || yVar.isRecyclable()) {
                    if (this.f1509 <= 0 || yVar.hasAnyOfTheFlags(526)) {
                        z = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.f1509 && size > 0) {
                            m2538(0);
                            size--;
                        }
                        if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0) {
                            c cVar = recyclerView.mPrefetchRegistry;
                            int i2 = yVar.mPosition;
                            if (cVar.f1473 != null) {
                                int i3 = cVar.f1470 << 1;
                                for (int i4 = 0; i4 < i3; i4 += 2) {
                                    if (cVar.f1473[i4] == i2) {
                                        break;
                                    }
                                }
                            }
                            loop1: while (true) {
                                int i5 = size - 1;
                                if (i5 < 0) {
                                    break;
                                }
                                int i6 = ((y) arrayList.get(i5)).mPosition;
                                c cVar2 = recyclerView.mPrefetchRegistry;
                                if (cVar2.f1473 == null) {
                                    break;
                                }
                                int i7 = cVar2.f1470 << 1;
                                for (int i8 = 0; i8 < i7; i8 += 2) {
                                    if (cVar2.f1473[i8] == i6) {
                                        break;
                                    }
                                }
                                break loop1;
                                size = i5;
                            }
                        }
                        arrayList.add(size, yVar);
                        z = true;
                    }
                    if (!z) {
                        m2542(yVar, true);
                        r2 = true;
                    }
                    z2 = r2;
                    r2 = z;
                } else {
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        recyclerView.exceptionLabel();
                    }
                    z2 = false;
                }
                recyclerView.mViewInfoStore.m8764(yVar);
                if (r2 || z2 || !doesTransientStatePreventRecycling) {
                    return;
                }
                qk0.m8559(yVar.itemView);
                yVar.mBindingAdapter = null;
                yVar.mOwnerRecyclerView = null;
                return;
            }
            sb = new StringBuilder("cached view received recycle internal? ");
        }
        sb.append(yVar);
        jk.m6316(vs1.m9736(recyclerView, sb));
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m2533() {
        r rVar = this.f1512.mLayout;
        this.f1509 = this.f1508 + (rVar != null ? rVar.mPrefetchMaxCountObserved : 0);
        ArrayList arrayList = this.f1515;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f1509; size--) {
            m2538(size);
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m2534(y yVar) {
        (yVar.mInChangeScrap ? this.f1513 : this.f1514).remove(yVar);
        yVar.mScrapContainer = null;
        yVar.mInChangeScrap = false;
        yVar.clearReturnedFromScrapFlag();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final View m2535(int i2) {
        return m2530(i2, Long.MAX_VALUE).itemView;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i.n32, java.lang.Object] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final n32 m2536() {
        if (this.f1511 == null) {
            ?? obj = new Object();
            obj.f9979 = new SparseArray();
            obj.f9978 = 0;
            obj.f9980 = Collections.newSetFromMap(new IdentityHashMap());
            this.f1511 = obj;
            m2539();
        }
        return this.f1511;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2537() {
        ArrayList arrayList = this.f1515;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m2538(size);
        }
        arrayList.clear();
        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
            c cVar = this.f1512.mPrefetchRegistry;
            int[] iArr = cVar.f1473;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            cVar.f1470 = 0;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m2538(int i2) {
        int i3 = RecyclerView.HORIZONTAL;
        ArrayList arrayList = this.f1515;
        y yVar = (y) arrayList.get(i2);
        if (RecyclerView.sVerboseLoggingEnabled) {
            Objects.toString(yVar);
        }
        m2542(yVar, true);
        arrayList.remove(i2);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2539() {
        if (this.f1511 != null) {
            RecyclerView recyclerView = this.f1512;
            if (recyclerView.mAdapter == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            n32 n32Var = this.f1511;
            n32Var.f9980.add(recyclerView.mAdapter);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2540(m mVar, boolean z) {
        n32 n32Var = this.f1511;
        if (n32Var != null) {
            SparseArray sparseArray = n32Var.f9979;
            Set set = n32Var.f9980;
            set.remove(mVar);
            if (set.size() != 0 || z) {
                return;
            }
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                ArrayList arrayList = ((m32) sparseArray.get(sparseArray.keyAt(i2))).f9342;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qk0.m8559(((y) arrayList.get(i3)).itemView);
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2541() {
        this.f1514.clear();
        m2537();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2542(y yVar, boolean z) {
        RecyclerView.clearNestedRecyclerViewIfNotNested(yVar);
        View view = yVar.itemView;
        RecyclerView recyclerView = this.f1512;
        v32 v32Var = recyclerView.mAccessibilityDelegate;
        if (v32Var != null) {
            y0 itemDelegate = v32Var.getItemDelegate();
            i63.m6030(view, itemDelegate instanceof u32 ? (y0) ((u32) itemDelegate).f14406.remove(view) : null);
        }
        if (z) {
            if (recyclerView.mRecyclerListeners.size() > 0) {
                recyclerView.mRecyclerListeners.get(0).getClass();
                mw.m7332();
                return;
            }
            m mVar = recyclerView.mAdapter;
            if (mVar != null) {
                mVar.onViewRecycled(yVar);
            }
            if (recyclerView.mState != null) {
                recyclerView.mViewInfoStore.m8764(yVar);
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Objects.toString(yVar);
            }
        }
        yVar.mBindingAdapter = null;
        yVar.mOwnerRecyclerView = null;
        n32 m2536 = m2536();
        m2536.getClass();
        int itemViewType = yVar.getItemViewType();
        ArrayList arrayList = m2536.m7458(itemViewType).f9342;
        if (((m32) m2536.f9979.get(itemViewType)).f9341 <= arrayList.size()) {
            qk0.m8559(yVar.itemView);
        } else if (RecyclerView.sDebugAssertionsEnabled && arrayList.contains(yVar)) {
            jk.m6316("this scrap item already exists");
        } else {
            yVar.resetInternal();
            arrayList.add(yVar);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m2543(int i2) {
        RecyclerView recyclerView = this.f1512;
        if (i2 >= 0 && i2 < recyclerView.mState.m8759()) {
            return recyclerView.mState.f12701 ? recyclerView.mAdapterHelper.m2460(i2, 0) : i2;
        }
        StringBuilder m10439 = zw1.m10439(i2, "invalid position ", ". State item count is ");
        m10439.append(recyclerView.mState.m8759());
        m10439.append(recyclerView.exceptionLabel());
        throw new IndexOutOfBoundsException(m10439.toString());
    }
}
