package i;

import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import android.widget.CheckedTextView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.media3.ui.TrackSelectionView;
import idm.internet.download.manager.HostsSourceManagement;
import java.util.HashMap;
import toan.android.floatingactionmenu.FloatingActionsMenu;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c2 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3527;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f3528;

    public /* synthetic */ c2(Object obj, int i2) {
        this.f3527 = i2;
        this.f3528 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        int i2 = this.f3527;
        Object obj = this.f3528;
        if (i2 == 0) {
            od1 od1Var = (od1) obj;
            if (!od1Var.f10668) {
                r60 r60Var = od1Var.f10674;
                if (r60Var != null) {
                    r60Var.onClick(view);
                    return;
                }
                return;
            }
            DrawerLayout drawerLayout = od1Var.f10675;
            int drawerLockMode = drawerLayout.getDrawerLockMode(8388611);
            if (drawerLayout.isDrawerVisible(8388611) && drawerLockMode != 2) {
                drawerLayout.closeDrawer(8388611);
                return;
            } else {
                if (drawerLockMode != 1) {
                    drawerLayout.openDrawer(8388611);
                    return;
                }
                return;
            }
        }
        if (i2 == 1) {
            m5 m5Var = (m5) obj;
            Message obtain = ((view != m5Var.f9364 || (message2 = m5Var.f9356) == null) && (view != m5Var.f9358 || (message2 = m5Var.f9392) == null)) ? (view != m5Var.f9384 || (message = m5Var.f9389) == null) ? null : Message.obtain(message) : Message.obtain(message2);
            if (obtain != null) {
                obtain.sendToTarget();
            }
            m5Var.f9395.obtainMessage(1, m5Var.f9372).sendToTarget();
            return;
        }
        if (i2 == 2) {
            bs bsVar = (bs) obj;
            int color = bsVar.f3397.getColor();
            int i3 = bsVar.f3391;
            if (color == i3) {
                bsVar.f3389.onColorSelected(bsVar.f3387, i3);
                bsVar.dismiss();
                return;
            }
            return;
        }
        if (i2 == 3) {
            FloatingActionsMenu floatingActionsMenu = (FloatingActionsMenu) obj;
            boolean z = floatingActionsMenu.f18714;
            if (z) {
                floatingActionsMenu.m11201(false);
                return;
            }
            if (z) {
                return;
            }
            floatingActionsMenu.f18714 = true;
            floatingActionsMenu.f18702.f4599 = true;
            floatingActionsMenu.f18706.mo3347();
            floatingActionsMenu.f18708.mo3346();
            rl0 rl0Var = floatingActionsMenu.f18705;
            if (rl0Var != null) {
                ((hd1) rl0Var).f6590.f17903.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 == 4) {
            try {
                ((HostsSourceManagement) obj).finish();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i2 != 5) {
            TrackSelectionView trackSelectionView = (TrackSelectionView) obj;
            HashMap hashMap = trackSelectionView.f1392;
            if (view == trackSelectionView.f1390) {
                trackSelectionView.f1394 = true;
            } else {
                CheckedTextView checkedTextView = trackSelectionView.f1391;
                trackSelectionView.f1394 = false;
                if (view != checkedTextView) {
                    view.getTag().getClass();
                    mw.m7332();
                    return;
                }
            }
            hashMap.clear();
            trackSelectionView.m2388();
            return;
        }
        yl2 yl2Var = (yl2) obj;
        Rect rect = yl2Var.O;
        ed1 ed1Var = yl2Var.f16874;
        if (ed1Var == null || yl2Var.f16863 == null || !yl2Var.f16835) {
            return;
        }
        boolean z2 = yl2.m10151(rect.centerX(), rect.centerY(), (int) yl2Var.f16881, (int) yl2Var.f16882) <= ((double) yl2Var.f16854);
        int[] iArr = yl2Var.f16863;
        boolean z3 = yl2.m10151(iArr[0], iArr[1], (int) yl2Var.f16881, (int) yl2Var.f16882) <= ((double) yl2Var.f16859);
        if (z2) {
            yl2Var.f16835 = false;
            ed1Var.m5110(yl2Var);
            return;
        }
        if (z3) {
            if (!((vl2) ed1Var.f4996).f15313) {
                return;
            }
        } else if (!yl2Var.f16870) {
            return;
        } else {
            yl2Var.f16835 = false;
        }
        ed1Var.m5112(yl2Var);
    }
}
