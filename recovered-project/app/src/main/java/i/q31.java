package i;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q31 extends androidx.recyclerview.widget.o implements i32 {
    public long O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f11981;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public RecyclerView f11982;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final m31 f11984;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public float f11986;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f11989;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f11990;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public float f11991;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f11992;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f11993;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f11994;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f11995;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f11996;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public GestureDetector f12001;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public ArrayList f12002;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public Rect f12003;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public n31 f12004;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public VelocityTracker f12006;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public ArrayList f12007;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f11998 = new ArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float[] f11997 = new float[2];

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public androidx.recyclerview.widget.y f11999 = null;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f11987 = -1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f11985 = 0;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ArrayList f11988 = new ArrayList();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final zh1 f11983 = new zh1(this, 12);

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public View f12000 = null;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final j31 f12005 = new j31(this);

    public q31(m31 m31Var) {
        this.f11984 = m31Var;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static boolean m8335(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // androidx.recyclerview.widget.o
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, r32 r32Var) {
        rect.setEmpty();
    }

    @Override // androidx.recyclerview.widget.o
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, r32 r32Var) {
        float f;
        float f2;
        if (this.f11999 != null) {
            float[] fArr = this.f11997;
            m8342(fArr);
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.f11984.onDraw(canvas, recyclerView, this.f11999, this.f11988, this.f11985, f, f2);
    }

    @Override // androidx.recyclerview.widget.o
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, r32 r32Var) {
        float f;
        float f2;
        if (this.f11999 != null) {
            float[] fArr = this.f11997;
            m8342(fArr);
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.f11984.onDrawOver(canvas, recyclerView, this.f11999, this.f11988, this.f11985, f, f2);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m8336(int i2, int i3, MotionEvent motionEvent) {
        float x = motionEvent.getX(i3);
        float y = motionEvent.getY(i3);
        float f = x - this.f11992;
        this.f11996 = f;
        this.f11993 = y - this.f11990;
        if ((i2 & 4) == 0) {
            f = Math.max(0.0f, f);
            this.f11996 = f;
        }
        if ((i2 & 8) == 0) {
            this.f11996 = Math.min(0.0f, f);
        }
        if ((i2 & 1) == 0) {
            this.f11993 = Math.max(0.0f, this.f11993);
        }
        if ((i2 & 2) == 0) {
            this.f11993 = Math.min(0.0f, this.f11993);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m8337(androidx.recyclerview.widget.y yVar) {
        int i2;
        int i3;
        int i4;
        if (this.f11982.isLayoutRequested()) {
            return;
        }
        char c = 2;
        if (this.f11985 == 2) {
            m31 m31Var = this.f11984;
            float moveThreshold = m31Var.getMoveThreshold(yVar);
            int i5 = (int) (this.f11994 + this.f11996);
            int i6 = (int) (this.f11986 + this.f11993);
            if (Math.abs(i6 - yVar.itemView.getTop()) >= yVar.itemView.getHeight() * moveThreshold || Math.abs(i5 - yVar.itemView.getLeft()) >= yVar.itemView.getWidth() * moveThreshold) {
                ArrayList arrayList = this.f12007;
                if (arrayList == null) {
                    this.f12007 = new ArrayList();
                    this.f12002 = new ArrayList();
                } else {
                    arrayList.clear();
                    this.f12002.clear();
                }
                int boundingBoxMargin = m31Var.getBoundingBoxMargin();
                int round = Math.round(this.f11994 + this.f11996) - boundingBoxMargin;
                int round2 = Math.round(this.f11986 + this.f11993) - boundingBoxMargin;
                int i7 = boundingBoxMargin << 1;
                int width = yVar.itemView.getWidth() + round + i7;
                int height = yVar.itemView.getHeight() + round2 + i7;
                int i8 = (round + width) / 2;
                int i9 = (round2 + height) / 2;
                androidx.recyclerview.widget.r layoutManager = this.f11982.getLayoutManager();
                int childCount = layoutManager.getChildCount();
                int i10 = 0;
                while (i10 < childCount) {
                    char c2 = c;
                    View childAt = layoutManager.getChildAt(i10);
                    if (childAt == yVar.itemView || childAt.getBottom() < round2 || childAt.getTop() > height || childAt.getRight() < round || childAt.getLeft() > width) {
                        i2 = i8;
                    } else {
                        androidx.recyclerview.widget.y childViewHolder = this.f11982.getChildViewHolder(childAt);
                        i2 = i8;
                        if (m31Var.canDropOver(this.f11982, this.f11999, childViewHolder)) {
                            int abs = Math.abs(i2 - ((childAt.getRight() + childAt.getLeft()) / 2));
                            int abs2 = Math.abs(i9 - ((childAt.getBottom() + childAt.getTop()) / 2));
                            int i11 = (abs2 * abs2) + (abs * abs);
                            int size = this.f12007.size();
                            i3 = round;
                            i4 = round2;
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < size) {
                                int i14 = size;
                                if (i11 <= ((Integer) this.f12002.get(i12)).intValue()) {
                                    break;
                                }
                                i13++;
                                i12++;
                                size = i14;
                            }
                            this.f12007.add(i13, childViewHolder);
                            this.f12002.add(i13, Integer.valueOf(i11));
                            i10++;
                            c = c2;
                            round = i3;
                            i8 = i2;
                            round2 = i4;
                        }
                    }
                    i3 = round;
                    i4 = round2;
                    i10++;
                    c = c2;
                    round = i3;
                    i8 = i2;
                    round2 = i4;
                }
                ArrayList arrayList2 = this.f12007;
                if (arrayList2.size() != 0) {
                    androidx.recyclerview.widget.y chooseDropTarget = m31Var.chooseDropTarget(yVar, arrayList2, i5, i6);
                    if (chooseDropTarget == null) {
                        this.f12007.clear();
                        this.f12002.clear();
                        return;
                    }
                    int absoluteAdapterPosition = chooseDropTarget.getAbsoluteAdapterPosition();
                    int absoluteAdapterPosition2 = yVar.getAbsoluteAdapterPosition();
                    if (m31Var.onMove(this.f11982, yVar, chooseDropTarget)) {
                        this.f11984.onMoved(this.f11982, yVar, absoluteAdapterPosition2, chooseDropTarget, absoluteAdapterPosition, i5, i6);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        if ((r5 & r8) == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0092, code lost:
    
        r8 = i.m31.convertToRelativeDirection(r8, r19.f11982.getLayoutDirection());
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0080, code lost:
    
        if (r8 > 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0090, code lost:
    
        if ((r5 & r8) == 0) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df  */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8338(androidx.recyclerview.widget.y yVar, int i2) {
        boolean z;
        androidx.recyclerview.widget.y yVar2;
        int i3;
        VelocityTracker velocityTracker;
        float signum;
        if (yVar == this.f11999 && i2 == this.f11985) {
            return;
        }
        this.O = Long.MIN_VALUE;
        int i4 = this.f11985;
        m8343(yVar, true);
        this.f11985 = i2;
        if (i2 == 2) {
            if (yVar == null) {
                jk.m6316("Must pass a ViewHolder when dragging");
                return;
            }
            this.f12000 = yVar.itemView;
        }
        int i5 = (1 << ((i2 << 3) + 8)) - 1;
        androidx.recyclerview.widget.y yVar3 = this.f11999;
        m31 m31Var = this.f11984;
        boolean z2 = false;
        if (yVar3 != null) {
            if (yVar3.itemView.getParent() != null) {
                if (i4 != 2 && this.f11985 != 2) {
                    int movementFlags = m31Var.getMovementFlags(this.f11982, yVar3);
                    int convertToAbsoluteDirection = (m31Var.convertToAbsoluteDirection(movementFlags, this.f11982.getLayoutDirection()) & 65280) >> 8;
                    if (convertToAbsoluteDirection != 0) {
                        int i6 = (movementFlags & 65280) >> 8;
                        if (Math.abs(this.f11996) > Math.abs(this.f11993)) {
                            i3 = m8341(yVar3, convertToAbsoluteDirection);
                            if (i3 <= 0) {
                                i3 = m8340(yVar3, convertToAbsoluteDirection);
                            }
                            velocityTracker = this.f12006;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.f12006 = null;
                            }
                            float f = 0.0f;
                            if (i3 != 1 || i3 == 2) {
                                signum = Math.signum(this.f11993) * this.f11982.getHeight();
                            } else if (i3 == 4 || i3 == 8 || i3 == 16 || i3 == 32) {
                                signum = 0.0f;
                                f = Math.signum(this.f11996) * this.f11982.getWidth();
                            } else {
                                signum = 0.0f;
                            }
                            int i7 = i4 == 2 ? 8 : i3 > 0 ? 2 : 4;
                            float[] fArr = this.f11997;
                            m8342(fArr);
                            float f2 = fArr[0];
                            float f3 = fArr[1];
                            float f4 = f;
                            float f5 = signum;
                            z = false;
                            k31 k31Var = new k31(this, yVar3, i4, f2, f3, f4, f5, i3, yVar3);
                            long animationDuration = m31Var.getAnimationDuration(this.f11982, i7, f4 - f2, f5 - f3);
                            ValueAnimator valueAnimator = k31Var.f8160;
                            valueAnimator.setDuration(animationDuration);
                            this.f11988.add(k31Var);
                            yVar3.setIsRecyclable(false);
                            valueAnimator.start();
                            yVar2 = null;
                            z2 = true;
                        } else {
                            i3 = m8340(yVar3, convertToAbsoluteDirection);
                            if (i3 <= 0) {
                                i3 = m8341(yVar3, convertToAbsoluteDirection);
                                if (i3 > 0) {
                                }
                            }
                            velocityTracker = this.f12006;
                            if (velocityTracker != null) {
                            }
                            float f6 = 0.0f;
                            if (i3 != 1) {
                            }
                            signum = Math.signum(this.f11993) * this.f11982.getHeight();
                            if (i4 == 2) {
                            }
                            float[] fArr2 = this.f11997;
                            m8342(fArr2);
                            float f22 = fArr2[0];
                            float f32 = fArr2[1];
                            float f42 = f6;
                            float f52 = signum;
                            z = false;
                            k31 k31Var2 = new k31(this, yVar3, i4, f22, f32, f42, f52, i3, yVar3);
                            long animationDuration2 = m31Var.getAnimationDuration(this.f11982, i7, f42 - f22, f52 - f32);
                            ValueAnimator valueAnimator2 = k31Var2.f8160;
                            valueAnimator2.setDuration(animationDuration2);
                            this.f11988.add(k31Var2);
                            yVar3.setIsRecyclable(false);
                            valueAnimator2.start();
                            yVar2 = null;
                            z2 = true;
                        }
                    }
                }
                i3 = 0;
                velocityTracker = this.f12006;
                if (velocityTracker != null) {
                }
                float f62 = 0.0f;
                if (i3 != 1) {
                }
                signum = Math.signum(this.f11993) * this.f11982.getHeight();
                if (i4 == 2) {
                }
                float[] fArr22 = this.f11997;
                m8342(fArr22);
                float f222 = fArr22[0];
                float f322 = fArr22[1];
                float f422 = f62;
                float f522 = signum;
                z = false;
                k31 k31Var22 = new k31(this, yVar3, i4, f222, f322, f422, f522, i3, yVar3);
                long animationDuration22 = m31Var.getAnimationDuration(this.f11982, i7, f422 - f222, f522 - f322);
                ValueAnimator valueAnimator22 = k31Var22.f8160;
                valueAnimator22.setDuration(animationDuration22);
                this.f11988.add(k31Var22);
                yVar3.setIsRecyclable(false);
                valueAnimator22.start();
                yVar2 = null;
                z2 = true;
            } else {
                z = false;
                if (yVar3.itemView == this.f12000) {
                    yVar2 = null;
                    this.f12000 = null;
                } else {
                    yVar2 = null;
                }
                m31Var.clearView(this.f11982, yVar3);
                z2 = false;
            }
            this.f11999 = yVar2;
        } else {
            z = false;
        }
        if (yVar != null) {
            this.f11989 = (m31Var.getAbsoluteMovementFlags(this.f11982, yVar) & i5) >> (this.f11985 << 3);
            this.f11994 = yVar.itemView.getLeft();
            this.f11986 = yVar.itemView.getTop();
            this.f11999 = yVar;
            if (i2 == 2) {
                yVar.itemView.performHapticFeedback(z ? 1 : 0);
            }
        }
        ViewParent parent = this.f11982.getParent();
        if (parent != null) {
            if (this.f11999 != null) {
                z = true;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        if (!z2) {
            this.f11982.getLayoutManager().requestSimpleAnimationsInNextLayout();
        }
        m31Var.onSelectedChanged(this.f11999, this.f11985);
        this.f11982.invalidate();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8339(int i2, int i3, MotionEvent motionEvent) {
        androidx.recyclerview.widget.y yVar;
        int absoluteMovementFlags;
        View m8344;
        if (this.f11999 == null && i2 == 2 && this.f11985 != 2) {
            m31 m31Var = this.f11984;
            if (!m31Var.isItemViewSwipeEnabled() || this.f11982.getScrollState() == 1) {
                return;
            }
            androidx.recyclerview.widget.r layoutManager = this.f11982.getLayoutManager();
            int i4 = this.f11987;
            if (i4 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i4);
                float x = motionEvent.getX(findPointerIndex) - this.f11992;
                float y = motionEvent.getY(findPointerIndex) - this.f11990;
                float abs = Math.abs(x);
                float abs2 = Math.abs(y);
                float f = this.f11981;
                if ((abs >= f || abs2 >= f) && ((abs <= abs2 || !layoutManager.canScrollHorizontally()) && ((abs2 <= abs || !layoutManager.canScrollVertically()) && (m8344 = m8344(motionEvent)) != null))) {
                    yVar = this.f11982.getChildViewHolder(m8344);
                    if (yVar != null || (absoluteMovementFlags = (m31Var.getAbsoluteMovementFlags(this.f11982, yVar) & 65280) >> 8) == 0) {
                    }
                    float x2 = motionEvent.getX(i3);
                    float y2 = motionEvent.getY(i3);
                    float f2 = x2 - this.f11992;
                    float f3 = y2 - this.f11990;
                    float abs3 = Math.abs(f2);
                    float abs4 = Math.abs(f3);
                    float f4 = this.f11981;
                    if (abs3 >= f4 || abs4 >= f4) {
                        if (abs3 > abs4) {
                            if (f2 < 0.0f && (absoluteMovementFlags & 4) == 0) {
                                return;
                            }
                            if (f2 > 0.0f && (absoluteMovementFlags & 8) == 0) {
                                return;
                            }
                        } else {
                            if (f3 < 0.0f && (absoluteMovementFlags & 1) == 0) {
                                return;
                            }
                            if (f3 > 0.0f && (absoluteMovementFlags & 2) == 0) {
                                return;
                            }
                        }
                        this.f11993 = 0.0f;
                        this.f11996 = 0.0f;
                        this.f11987 = motionEvent.getPointerId(0);
                        m8338(yVar, 1);
                        return;
                    }
                    return;
                }
            }
            yVar = null;
            if (yVar != null) {
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m8340(androidx.recyclerview.widget.y yVar, int i2) {
        if ((i2 & 3) != 0) {
            int i3 = this.f11993 > 0.0f ? 2 : 1;
            VelocityTracker velocityTracker = this.f12006;
            m31 m31Var = this.f11984;
            if (velocityTracker != null && this.f11987 > -1) {
                velocityTracker.computeCurrentVelocity(1000, m31Var.getSwipeVelocityThreshold(this.f11995));
                float xVelocity = this.f12006.getXVelocity(this.f11987);
                float yVelocity = this.f12006.getYVelocity(this.f11987);
                int i4 = yVelocity > 0.0f ? 2 : 1;
                float abs = Math.abs(yVelocity);
                if ((i4 & i2) != 0 && i4 == i3 && abs >= m31Var.getSwipeEscapeVelocity(this.f11991) && abs > Math.abs(xVelocity)) {
                    return i4;
                }
            }
            float swipeThreshold = m31Var.getSwipeThreshold(yVar) * this.f11982.getHeight();
            if ((i2 & i3) != 0 && Math.abs(this.f11993) > swipeThreshold) {
                return i3;
            }
        }
        return 0;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m8341(androidx.recyclerview.widget.y yVar, int i2) {
        if ((i2 & 12) != 0) {
            int i3 = this.f11996 > 0.0f ? 8 : 4;
            VelocityTracker velocityTracker = this.f12006;
            m31 m31Var = this.f11984;
            if (velocityTracker != null && this.f11987 > -1) {
                velocityTracker.computeCurrentVelocity(1000, m31Var.getSwipeVelocityThreshold(this.f11995));
                float xVelocity = this.f12006.getXVelocity(this.f11987);
                float yVelocity = this.f12006.getYVelocity(this.f11987);
                int i4 = xVelocity > 0.0f ? 8 : 4;
                float abs = Math.abs(xVelocity);
                if ((i4 & i2) != 0 && i3 == i4 && abs >= m31Var.getSwipeEscapeVelocity(this.f11991) && abs > Math.abs(yVelocity)) {
                    return i4;
                }
            }
            float swipeThreshold = m31Var.getSwipeThreshold(yVar) * this.f11982.getWidth();
            if ((i2 & i3) != 0 && Math.abs(this.f11996) > swipeThreshold) {
                return i3;
            }
        }
        return 0;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m8342(float[] fArr) {
        if ((this.f11989 & 12) != 0) {
            fArr[0] = (this.f11994 + this.f11996) - this.f11999.itemView.getLeft();
        } else {
            fArr[0] = this.f11999.itemView.getTranslationX();
        }
        if ((this.f11989 & 3) != 0) {
            fArr[1] = (this.f11986 + this.f11993) - this.f11999.itemView.getTop();
        } else {
            fArr[1] = this.f11999.itemView.getTranslationY();
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m8343(androidx.recyclerview.widget.y yVar, boolean z) {
        ArrayList arrayList = this.f11988;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            k31 k31Var = (k31) arrayList.get(size);
            if (k31Var.f8155 == yVar) {
                k31Var.f8151 |= z;
                if (!k31Var.f8152) {
                    k31Var.f8160.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final View m8344(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        androidx.recyclerview.widget.y yVar = this.f11999;
        if (yVar != null) {
            View view = yVar.itemView;
            if (m8335(view, x, y, this.f11994 + this.f11996, this.f11986 + this.f11993)) {
                return view;
            }
        }
        ArrayList arrayList = this.f11988;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            k31 k31Var = (k31) arrayList.get(size);
            View view2 = k31Var.f8155.itemView;
            if (m8335(view2, x, y, k31Var.f8158, k31Var.f8159)) {
                return view2;
            }
        }
        return this.f11982.findChildViewUnder(x, y);
    }

    @Override // i.i32
    /* renamed from: ۦۖۨ */
    public final void mo5983(View view) {
    }

    @Override // i.i32
    /* renamed from: ۦۖ۫ */
    public final void mo5984(View view) {
        if (view == this.f12000) {
            this.f12000 = null;
        }
        androidx.recyclerview.widget.y childViewHolder = this.f11982.getChildViewHolder(view);
        if (childViewHolder != null) {
            androidx.recyclerview.widget.y yVar = this.f11999;
            if (yVar != null && childViewHolder == yVar) {
                m8338(null, 0);
                return;
            }
            m8343(childViewHolder, false);
            if (this.f11998.remove(childViewHolder.itemView)) {
                this.f11984.clearView(this.f11982, childViewHolder);
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m8345(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f11982;
        if (recyclerView2 != recyclerView) {
            j31 j31Var = this.f12005;
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.f11982.removeOnItemTouchListener(j31Var);
                this.f11982.removeOnChildAttachStateChangeListener(this);
                ArrayList arrayList = this.f11988;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    k31 k31Var = (k31) arrayList.get(0);
                    k31Var.f8160.cancel();
                    this.f11984.clearView(this.f11982, k31Var.f8155);
                }
                arrayList.clear();
                this.f12000 = null;
                VelocityTracker velocityTracker = this.f12006;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f12006 = null;
                }
                n31 n31Var = this.f12004;
                if (n31Var != null) {
                    n31Var.f9976 = false;
                    this.f12004 = null;
                }
                if (this.f12001 != null) {
                    this.f12001 = null;
                }
            }
            this.f11982 = recyclerView;
            if (recyclerView != null) {
                Resources resources = recyclerView.getResources();
                this.f11991 = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
                this.f11995 = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
                this.f11981 = ViewConfiguration.get(this.f11982.getContext()).getScaledTouchSlop();
                this.f11982.addItemDecoration(this);
                this.f11982.addOnItemTouchListener(j31Var);
                this.f11982.addOnChildAttachStateChangeListener(this);
                this.f12004 = new n31(this);
                this.f12001 = new GestureDetector(this.f11982.getContext(), this.f12004);
            }
        }
    }
}
