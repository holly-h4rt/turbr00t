package androidx.drawerlayout.widget;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import i.k63;
import i.l63;
import i.n1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class c extends k63 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ DrawerLayout f1088;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public l63 f1089;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f1090;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final n1 f1091 = new n1(this, 22);

    public c(DrawerLayout drawerLayout, int i2) {
        this.f1088 = drawerLayout;
        this.f1090 = i2;
    }

    @Override // i.k63
    public final int clampViewPositionHorizontal(View view, int i2, int i3) {
        DrawerLayout drawerLayout = this.f1088;
        if (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i2, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i2, width));
    }

    @Override // i.k63
    public final int clampViewPositionVertical(View view, int i2, int i3) {
        return view.getTop();
    }

    @Override // i.k63
    public final int getViewHorizontalDragRange(View view) {
        if (this.f1088.isDrawerView(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // i.k63
    public final void onEdgeDragStarted(int i2, int i3) {
        int i4 = i2 & 1;
        DrawerLayout drawerLayout = this.f1088;
        View findDrawerWithGravity = drawerLayout.findDrawerWithGravity(i4 == 1 ? 3 : 5);
        if (findDrawerWithGravity == null || drawerLayout.getDrawerLockMode(findDrawerWithGravity) != 0) {
            return;
        }
        this.f1089.m6703(i3, findDrawerWithGravity);
    }

    @Override // i.k63
    public final boolean onEdgeLock(int i2) {
        return false;
    }

    @Override // i.k63
    public final void onEdgeTouched(int i2, int i3) {
        this.f1088.postDelayed(this.f1091, 160L);
    }

    @Override // i.k63
    public final void onViewCaptured(View view, int i2) {
        ((DrawerLayout.LayoutParams) view.getLayoutParams()).f1080 = false;
        int i3 = this.f1090 == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.f1088;
        View findDrawerWithGravity = drawerLayout.findDrawerWithGravity(i3);
        if (findDrawerWithGravity != null) {
            drawerLayout.closeDrawer(findDrawerWithGravity);
        }
    }

    @Override // i.k63
    public final void onViewDragStateChanged(int i2) {
        this.f1088.updateDrawerState(i2, this.f1089.f8845);
    }

    @Override // i.k63
    public final void onViewPositionChanged(View view, int i2, int i3, int i4, int i5) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.f1088;
        float width2 = (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3) ? i2 + width : drawerLayout.getWidth() - i2) / width;
        drawerLayout.setDrawerViewOffset(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // i.k63
    public final void onViewReleased(View view, float f, float f2) {
        int i2;
        DrawerLayout drawerLayout = this.f1088;
        float drawerViewOffset = drawerLayout.getDrawerViewOffset(view);
        int width = view.getWidth();
        if (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3)) {
            i2 = (f > 0.0f || (f == 0.0f && drawerViewOffset > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f < 0.0f || (f == 0.0f && drawerViewOffset > 0.5f)) {
                width2 -= width;
            }
            i2 = width2;
        }
        this.f1089.m6689(i2, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // i.k63
    public final boolean tryCaptureView(View view, int i2) {
        DrawerLayout drawerLayout = this.f1088;
        return drawerLayout.isDrawerView(view) && drawerLayout.checkDrawerViewAbsoluteGravity(view, this.f1090) && drawerLayout.getDrawerLockMode(view) == 0;
    }
}
