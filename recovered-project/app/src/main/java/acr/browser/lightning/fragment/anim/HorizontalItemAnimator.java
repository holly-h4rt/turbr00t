package acr.browser.lightning.fragment.anim;

import acr.browser.lightning.interpolator.BezierDecelerateInterpolator;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.recyclerview.widget.y;
import i.f30;
import i.f83;
import i.ff2;
import i.i63;
import i.u53;
import i.x73;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class HorizontalItemAnimator extends ff2 {
    private static final boolean DEBUG = false;
    private final ArrayList<y> mPendingRemovals = new ArrayList<>();
    private final ArrayList<y> mPendingAdditions = new ArrayList<>();
    private final ArrayList<MoveInfo> mPendingMoves = new ArrayList<>();
    private final ArrayList<ChangeInfo> mPendingChanges = new ArrayList<>();
    private final ArrayList<ArrayList<y>> mAdditionsList = new ArrayList<>();
    private final ArrayList<ArrayList<MoveInfo>> mMovesList = new ArrayList<>();
    private final ArrayList<ArrayList<ChangeInfo>> mChangesList = new ArrayList<>();
    private final ArrayList<y> mAddAnimations = new ArrayList<>();
    private final ArrayList<y> mMoveAnimations = new ArrayList<>();
    private final ArrayList<y> mRemoveAnimations = new ArrayList<>();
    private final ArrayList<y> mChangeAnimations = new ArrayList<>();

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class ChangeInfo {
        public int fromX;
        public int fromY;
        public y newHolder;
        public y oldHolder;
        public int toX;
        public int toY;

        private ChangeInfo(y yVar, y yVar2) {
            this.oldHolder = yVar;
            this.newHolder = yVar2;
        }

        private ChangeInfo(y yVar, y yVar2, int i2, int i3, int i4, int i5) {
            this(yVar, yVar2);
            this.fromX = i2;
            this.fromY = i3;
            this.toX = i4;
            this.toY = i5;
        }

        public /* synthetic */ ChangeInfo(y yVar, y yVar2, int i2, int i3, int i4, int i5, int i6) {
            this(yVar, yVar2, i2, i3, i4, i5);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
            sb.append(this.oldHolder);
            sb.append(", newHolder=");
            sb.append(this.newHolder);
            sb.append(", fromX=");
            sb.append(this.fromX);
            sb.append(", fromY=");
            sb.append(this.fromY);
            sb.append(", toX=");
            sb.append(this.toX);
            sb.append(", toY=");
            return f30.m5297(sb, this.toY, '}');
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class MoveInfo {
        public final int fromX;
        public final int fromY;
        public final y holder;
        public final int toX;
        public final int toY;

        private MoveInfo(y yVar, int i2, int i3, int i4, int i5) {
            this.holder = yVar;
            this.fromX = i2;
            this.fromY = i3;
            this.toX = i4;
            this.toY = i5;
        }

        public /* synthetic */ MoveInfo(y yVar, int i2, int i3, int i4, int i5, int i6) {
            this(yVar, i2, i3, i4, i5);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class VpaListenerAdapter implements f83 {
        private VpaListenerAdapter() {
        }

        public /* synthetic */ VpaListenerAdapter(int i2) {
            this();
        }

        @Override // i.f83
        public void onAnimationCancel(View view) {
        }

        @Override // i.f83
        public void onAnimationEnd(View view) {
        }

        @Override // i.f83
        public void onAnimationStart(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateAddImpl(final y yVar) {
        final x73 m6039 = i63.m6039(yVar.itemView);
        this.mAddAnimations.add(yVar);
        m6039.m9901(1.0f);
        m6039.m9899(0.0f);
        m6039.m9897(new BezierDecelerateInterpolator());
        m6039.m9902(getAddDuration());
        m6039.m9895(new VpaListenerAdapter() { // from class: acr.browser.lightning.fragment.anim.HorizontalItemAnimator.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
            public void onAnimationCancel(View view) {
                u53 u53Var = i63.f7043;
                view.setTranslationY(0.0f);
                view.setAlpha(1.0f);
            }

            @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
            public void onAnimationEnd(View view) {
                m6039.m9895(null);
                HorizontalItemAnimator.this.dispatchAddFinished(yVar);
                HorizontalItemAnimator.this.mAddAnimations.remove(yVar);
                HorizontalItemAnimator.this.dispatchFinishedWhenDone();
            }

            @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
            public void onAnimationStart(View view) {
                HorizontalItemAnimator.this.dispatchAddStarting(yVar);
            }
        });
        m6039.m9896();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateChangeImpl(final ChangeInfo changeInfo) {
        y yVar = changeInfo.oldHolder;
        View view = yVar == null ? null : yVar.itemView;
        y yVar2 = changeInfo.newHolder;
        final View view2 = yVar2 != null ? yVar2.itemView : null;
        if (view != null) {
            final x73 m6039 = i63.m6039(view);
            m6039.m9902(getChangeDuration());
            this.mChangeAnimations.add(changeInfo.oldHolder);
            m6039.m9898(changeInfo.toX - changeInfo.fromX);
            m6039.m9899(changeInfo.toY - changeInfo.fromY);
            m6039.m9901(0.0f);
            m6039.m9895(new VpaListenerAdapter() { // from class: acr.browser.lightning.fragment.anim.HorizontalItemAnimator.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
                public void onAnimationEnd(View view3) {
                    m6039.m9895(null);
                    u53 u53Var = i63.f7043;
                    view3.setAlpha(1.0f);
                    view3.setTranslationX(0.0f);
                    view3.setTranslationY(0.0f);
                    HorizontalItemAnimator.this.dispatchChangeFinished(changeInfo.oldHolder, true);
                    HorizontalItemAnimator.this.mChangeAnimations.remove(changeInfo.oldHolder);
                    HorizontalItemAnimator.this.dispatchFinishedWhenDone();
                }

                @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
                public void onAnimationStart(View view3) {
                    HorizontalItemAnimator.this.dispatchChangeStarting(changeInfo.oldHolder, true);
                }
            });
            m6039.m9896();
        }
        if (view2 != null) {
            final x73 m60392 = i63.m6039(view2);
            this.mChangeAnimations.add(changeInfo.newHolder);
            m60392.m9898(0.0f);
            m60392.m9899(0.0f);
            m60392.m9902(getChangeDuration());
            m60392.m9901(1.0f);
            m60392.m9895(new VpaListenerAdapter() { // from class: acr.browser.lightning.fragment.anim.HorizontalItemAnimator.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
                public void onAnimationEnd(View view3) {
                    m60392.m9895(null);
                    View view4 = view2;
                    u53 u53Var = i63.f7043;
                    view4.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    HorizontalItemAnimator.this.dispatchChangeFinished(changeInfo.newHolder, false);
                    HorizontalItemAnimator.this.mChangeAnimations.remove(changeInfo.newHolder);
                    HorizontalItemAnimator.this.dispatchFinishedWhenDone();
                }

                @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
                public void onAnimationStart(View view3) {
                    HorizontalItemAnimator.this.dispatchChangeStarting(changeInfo.newHolder, false);
                }
            });
            m60392.m9896();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateMoveImpl(final y yVar, int i2, int i3, int i4, int i5) {
        View view = yVar.itemView;
        final int i6 = i4 - i2;
        final int i7 = i5 - i3;
        if (i6 != 0) {
            i63.m6039(view).m9898(0.0f);
        }
        if (i7 != 0) {
            i63.m6039(view).m9899(0.0f);
        }
        final x73 m6039 = i63.m6039(view);
        this.mMoveAnimations.add(yVar);
        m6039.m9902(getMoveDuration());
        m6039.m9895(new VpaListenerAdapter() { // from class: acr.browser.lightning.fragment.anim.HorizontalItemAnimator.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
            public void onAnimationCancel(View view2) {
                if (i6 != 0) {
                    u53 u53Var = i63.f7043;
                    view2.setTranslationX(0.0f);
                }
                if (i7 != 0) {
                    u53 u53Var2 = i63.f7043;
                    view2.setTranslationY(0.0f);
                }
            }

            @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
            public void onAnimationEnd(View view2) {
                m6039.m9895(null);
                HorizontalItemAnimator.this.dispatchMoveFinished(yVar);
                HorizontalItemAnimator.this.mMoveAnimations.remove(yVar);
                HorizontalItemAnimator.this.dispatchFinishedWhenDone();
            }

            @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
            public void onAnimationStart(View view2) {
                HorizontalItemAnimator.this.dispatchMoveStarting(yVar);
            }
        });
        m6039.m9896();
    }

    private void animateRemoveImpl(final y yVar) {
        final x73 m6039 = i63.m6039(yVar.itemView);
        this.mRemoveAnimations.add(yVar);
        m6039.m9902(getRemoveDuration());
        m6039.m9901(0.0f);
        m6039.m9899(yVar.itemView.getHeight());
        m6039.m9897(new AccelerateInterpolator());
        m6039.m9895(new VpaListenerAdapter() { // from class: acr.browser.lightning.fragment.anim.HorizontalItemAnimator.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
            public void onAnimationEnd(View view) {
                m6039.m9895(null);
                u53 u53Var = i63.f7043;
                view.setAlpha(1.0f);
                view.setTranslationY(0.0f);
                HorizontalItemAnimator.this.dispatchRemoveFinished(yVar);
                HorizontalItemAnimator.this.mRemoveAnimations.remove(yVar);
                HorizontalItemAnimator.this.dispatchFinishedWhenDone();
            }

            @Override // acr.browser.lightning.fragment.anim.HorizontalItemAnimator.VpaListenerAdapter, i.f83
            public void onAnimationStart(View view) {
                HorizontalItemAnimator.this.dispatchRemoveStarting(yVar);
            }
        });
        m6039.m9896();
    }

    private static void cancelAll(List<y> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i63.m6039(list.get(size).itemView).m9900();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    private void endChangeAnimation(List<ChangeInfo> list, y yVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ChangeInfo changeInfo = list.get(size);
            if (endChangeAnimationIfNecessary(changeInfo, yVar) && changeInfo.oldHolder == null && changeInfo.newHolder == null) {
                list.remove(changeInfo);
            }
        }
    }

    private void endChangeAnimationIfNecessary(ChangeInfo changeInfo) {
        y yVar = changeInfo.oldHolder;
        if (yVar != null) {
            endChangeAnimationIfNecessary(changeInfo, yVar);
        }
        y yVar2 = changeInfo.newHolder;
        if (yVar2 != null) {
            endChangeAnimationIfNecessary(changeInfo, yVar2);
        }
    }

    private boolean endChangeAnimationIfNecessary(ChangeInfo changeInfo, y yVar) {
        boolean z = false;
        if (changeInfo.newHolder == yVar) {
            changeInfo.newHolder = null;
        } else {
            if (changeInfo.oldHolder != yVar) {
                return false;
            }
            changeInfo.oldHolder = null;
            z = true;
        }
        View view = yVar.itemView;
        u53 u53Var = i63.f7043;
        view.setAlpha(1.0f);
        yVar.itemView.setTranslationX(0.0f);
        yVar.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(yVar, z);
        return true;
    }

    private void resetAnimation(y yVar) {
        endAnimation(yVar);
    }

    @Override // i.ff2
    public boolean animateAdd(y yVar) {
        resetAnimation(yVar);
        View view = yVar.itemView;
        u53 u53Var = i63.f7043;
        view.setAlpha(0.0f);
        yVar.itemView.setTranslationY(r0.getHeight());
        this.mPendingAdditions.add(yVar);
        return true;
    }

    @Override // i.ff2
    public boolean animateChange(y yVar, y yVar2, int i2, int i3, int i4, int i5) {
        if (yVar == yVar2) {
            if (i2 - i4 != 0 || i3 - i5 != 0) {
                return animateMove(yVar, i2, i3, i4, i5);
            }
            dispatchMoveFinished(yVar);
            return false;
        }
        View view = yVar.itemView;
        u53 u53Var = i63.f7043;
        float translationX = view.getTranslationX();
        float translationY = yVar.itemView.getTranslationY();
        float alpha = yVar.itemView.getAlpha();
        resetAnimation(yVar);
        int i6 = (int) ((i4 - i2) - translationX);
        int i7 = (int) ((i5 - i3) - translationY);
        yVar.itemView.setTranslationX(translationX);
        yVar.itemView.setTranslationY(translationY);
        yVar.itemView.setAlpha(alpha);
        if (yVar2 != null) {
            resetAnimation(yVar2);
            yVar2.itemView.setTranslationX(-i6);
            yVar2.itemView.setTranslationY(-i7);
            yVar2.itemView.setAlpha(0.0f);
        }
        this.mPendingChanges.add(new ChangeInfo(yVar, yVar2, i2, i3, i4, i5, 0));
        return true;
    }

    @Override // i.ff2
    public boolean animateMove(y yVar, int i2, int i3, int i4, int i5) {
        View view = yVar.itemView;
        u53 u53Var = i63.f7043;
        int translationX = (int) (view.getTranslationX() + i2);
        int translationY = (int) (yVar.itemView.getTranslationY() + i3);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            dispatchMoveFinished(yVar);
            return false;
        }
        resetAnimation(yVar);
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        this.mPendingMoves.add(new MoveInfo(yVar, translationX, translationY, i4, i5, 0));
        return true;
    }

    @Override // i.ff2
    public boolean animateRemove(y yVar) {
        resetAnimation(yVar);
        this.mPendingRemovals.add(yVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public void endAnimation(y yVar) {
        View view = yVar.itemView;
        i63.m6039(view).m9900();
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.mPendingMoves.get(size).holder == yVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(yVar);
                this.mPendingMoves.remove(size);
            }
        }
        endChangeAnimation(this.mPendingChanges, yVar);
        if (this.mPendingRemovals.remove(yVar)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(yVar);
        }
        if (this.mPendingAdditions.remove(yVar)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(yVar);
        }
        for (int size2 = this.mChangesList.size() - 1; size2 >= 0; size2--) {
            ArrayList<ChangeInfo> arrayList = this.mChangesList.get(size2);
            endChangeAnimation(arrayList, yVar);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList<MoveInfo> arrayList2 = this.mMovesList.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).holder == yVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(yVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.mMovesList.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.mAdditionsList.size() - 1; size5 >= 0; size5--) {
            ArrayList<y> arrayList3 = this.mAdditionsList.get(size5);
            if (arrayList3.remove(yVar)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(yVar);
                if (arrayList3.isEmpty()) {
                    this.mAdditionsList.remove(size5);
                }
            }
        }
        this.mRemoveAnimations.remove(yVar);
        this.mAddAnimations.remove(yVar);
        this.mChangeAnimations.remove(yVar);
        this.mMoveAnimations.remove(yVar);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.n
    public void endAnimations() {
        ArrayList<ChangeInfo> arrayList;
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            MoveInfo moveInfo = this.mPendingMoves.get(size);
            View view = moveInfo.holder.itemView;
            u53 u53Var = i63.f7043;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(moveInfo.holder);
            this.mPendingMoves.remove(size);
        }
        for (int size2 = this.mPendingRemovals.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished(this.mPendingRemovals.get(size2));
            this.mPendingRemovals.remove(size2);
        }
        int size3 = this.mPendingAdditions.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            y yVar = this.mPendingAdditions.get(size3);
            View view2 = yVar.itemView;
            u53 u53Var2 = i63.f7043;
            view2.setAlpha(1.0f);
            dispatchAddFinished(yVar);
            this.mPendingAdditions.remove(size3);
        }
        int size4 = this.mPendingChanges.size();
        while (true) {
            size4--;
            arrayList = this.mPendingChanges;
            if (size4 < 0) {
                break;
            } else {
                endChangeAnimationIfNecessary(arrayList.get(size4));
            }
        }
        arrayList.clear();
        if (isRunning()) {
            for (int size5 = this.mMovesList.size() - 1; size5 >= 0; size5--) {
                ArrayList<MoveInfo> arrayList2 = this.mMovesList.get(size5);
                for (int size6 = arrayList2.size() - 1; size6 >= 0; size6--) {
                    MoveInfo moveInfo2 = arrayList2.get(size6);
                    View view3 = moveInfo2.holder.itemView;
                    u53 u53Var3 = i63.f7043;
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    dispatchMoveFinished(moveInfo2.holder);
                    arrayList2.remove(size6);
                    if (arrayList2.isEmpty()) {
                        this.mMovesList.remove(arrayList2);
                    }
                }
            }
            for (int size7 = this.mAdditionsList.size() - 1; size7 >= 0; size7--) {
                ArrayList<y> arrayList3 = this.mAdditionsList.get(size7);
                for (int size8 = arrayList3.size() - 1; size8 >= 0; size8--) {
                    y yVar2 = arrayList3.get(size8);
                    View view4 = yVar2.itemView;
                    u53 u53Var4 = i63.f7043;
                    view4.setAlpha(1.0f);
                    dispatchAddFinished(yVar2);
                    arrayList3.remove(size8);
                    if (arrayList3.isEmpty()) {
                        this.mAdditionsList.remove(arrayList3);
                    }
                }
            }
            for (int size9 = this.mChangesList.size() - 1; size9 >= 0; size9--) {
                ArrayList<ChangeInfo> arrayList4 = this.mChangesList.get(size9);
                for (int size10 = arrayList4.size() - 1; size10 >= 0; size10--) {
                    endChangeAnimationIfNecessary(arrayList4.get(size10));
                    if (arrayList4.isEmpty()) {
                        this.mChangesList.remove(arrayList4);
                    }
                }
            }
            cancelAll(this.mRemoveAnimations);
            cancelAll(this.mMoveAnimations);
            cancelAll(this.mAddAnimations);
            cancelAll(this.mChangeAnimations);
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.n
    public boolean isRunning() {
        return (this.mPendingAdditions.isEmpty() && this.mPendingChanges.isEmpty() && this.mPendingMoves.isEmpty() && this.mPendingRemovals.isEmpty() && this.mMoveAnimations.isEmpty() && this.mRemoveAnimations.isEmpty() && this.mAddAnimations.isEmpty() && this.mChangeAnimations.isEmpty() && this.mMovesList.isEmpty() && this.mAdditionsList.isEmpty() && this.mChangesList.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.n
    public void runPendingAnimations() {
        boolean isEmpty = this.mPendingRemovals.isEmpty();
        boolean isEmpty2 = this.mPendingMoves.isEmpty();
        boolean isEmpty3 = this.mPendingChanges.isEmpty();
        boolean isEmpty4 = this.mPendingAdditions.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        Iterator<y> it = this.mPendingRemovals.iterator();
        while (it.hasNext()) {
            animateRemoveImpl(it.next());
        }
        this.mPendingRemovals.clear();
        if (!isEmpty2) {
            final ArrayList<MoveInfo> arrayList = new ArrayList<>();
            arrayList.addAll(this.mPendingMoves);
            this.mMovesList.add(arrayList);
            this.mPendingMoves.clear();
            Runnable runnable = new Runnable() { // from class: acr.browser.lightning.fragment.anim.HorizontalItemAnimator.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        MoveInfo moveInfo = (MoveInfo) it2.next();
                        HorizontalItemAnimator.this.animateMoveImpl(moveInfo.holder, moveInfo.fromX, moveInfo.fromY, moveInfo.toX, moveInfo.toY);
                    }
                    arrayList.clear();
                    HorizontalItemAnimator.this.mMovesList.remove(arrayList);
                }
            };
            if (isEmpty) {
                runnable.run();
            } else {
                View view = arrayList.get(0).holder.itemView;
                long removeDuration = getRemoveDuration();
                u53 u53Var = i63.f7043;
                view.postOnAnimationDelayed(runnable, removeDuration);
            }
        }
        if (!isEmpty3) {
            final ArrayList<ChangeInfo> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.mPendingChanges);
            this.mChangesList.add(arrayList2);
            this.mPendingChanges.clear();
            Runnable runnable2 = new Runnable() { // from class: acr.browser.lightning.fragment.anim.HorizontalItemAnimator.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        HorizontalItemAnimator.this.animateChangeImpl((ChangeInfo) it2.next());
                    }
                    arrayList2.clear();
                    HorizontalItemAnimator.this.mChangesList.remove(arrayList2);
                }
            };
            if (isEmpty) {
                runnable2.run();
            } else {
                View view2 = arrayList2.get(0).oldHolder.itemView;
                long removeDuration2 = getRemoveDuration();
                u53 u53Var2 = i63.f7043;
                view2.postOnAnimationDelayed(runnable2, removeDuration2);
            }
        }
        if (isEmpty4) {
            return;
        }
        final ArrayList<y> arrayList3 = new ArrayList<>();
        arrayList3.addAll(this.mPendingAdditions);
        this.mAdditionsList.add(arrayList3);
        this.mPendingAdditions.clear();
        Runnable runnable3 = new Runnable() { // from class: acr.browser.lightning.fragment.anim.HorizontalItemAnimator.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    HorizontalItemAnimator.this.animateAddImpl((y) it2.next());
                }
                arrayList3.clear();
                HorizontalItemAnimator.this.mAdditionsList.remove(arrayList3);
            }
        };
        if (isEmpty && isEmpty2 && isEmpty3) {
            runnable3.run();
            return;
        }
        long max = Math.max(!isEmpty2 ? getMoveDuration() : 0L, isEmpty3 ? 0L : getChangeDuration()) + (!isEmpty ? getRemoveDuration() : 0L);
        View view3 = arrayList3.get(0).itemView;
        u53 u53Var3 = i63.f7043;
        view3.postOnAnimationDelayed(runnable3, max);
    }
}
