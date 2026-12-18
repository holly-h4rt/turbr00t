package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import com.turbr00t.idm.R;
import i.aa;
import i.bt1;
import i.f30;
import i.i00;
import i.i63;
import i.jk;
import i.m63;
import i.u53;
import i.v9;
import i.y21;
import i.z53;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f1154;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f1155;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f1156;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ViewGroup f1157;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f1158;

    public f(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.f1157 = viewGroup;
        this.f1156 = new ArrayList();
        this.f1158 = new ArrayList();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m2298(aa aaVar, View view) {
        u53 u53Var = i63.f7043;
        String m10322 = z53.m10322(view);
        if (m10322 != null) {
            aaVar.put(m10322, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    m2298(aaVar, childAt);
                }
            }
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m2299(aa aaVar, Collection collection) {
        Set entrySet = aaVar.entrySet();
        i00 i00Var = new i00(collection, 1);
        Iterator it = ((v9) entrySet).iterator();
        while (it.hasNext()) {
            if (!((Boolean) i00Var.invoke(it.next())).booleanValue()) {
                it.remove();
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final f m2300(ViewGroup viewGroup, FragmentManager fragmentManager) {
        viewGroup.getClass();
        fragmentManager.getClass();
        fragmentManager.getSpecialEffectsControllerFactory().getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof f) {
            return (f) tag;
        }
        f fVar = new f(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, fVar);
        return fVar;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m2301(View view, ArrayList arrayList) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int i2 = m63.f9451;
            if (!viewGroup.isTransitionGroup()) {
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    if (childAt.getVisibility() == 0) {
                        m2301(childAt, arrayList);
                    }
                }
                return;
            }
            if (arrayList.contains(view)) {
                return;
            }
        } else if (arrayList.contains(view)) {
            return;
        }
        arrayList.add(view);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m2302() {
        Iterator it = this.f1156.iterator();
        while (it.hasNext()) {
            z zVar = (z) it.next();
            int i2 = 2;
            if (zVar.f1202 == 2) {
                View requireView = zVar.f1204.requireView();
                requireView.getClass();
                int visibility = requireView.getVisibility();
                if (visibility != 0) {
                    i2 = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            jk.m6316(f30.m5276(visibility, "Unknown visibility "));
                            return;
                        }
                        i2 = 3;
                    }
                }
                zVar.m2348(i2, 1);
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final z m2303(Fragment fragment) {
        Object obj;
        Iterator it = this.f1156.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            z zVar = (z) obj;
            if (y21.m9980(zVar.f1204, fragment) && !zVar.f1198) {
                break;
            }
        }
        return (z) obj;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2304() {
        if (this.f1154) {
            return;
        }
        ViewGroup viewGroup = this.f1157;
        u53 u53Var = i63.f7043;
        if (!viewGroup.isAttachedToWindow()) {
            m2306();
            this.f1155 = false;
            return;
        }
        synchronized (this.f1156) {
            if (!this.f1156.isEmpty()) {
                ArrayList arrayList = this.f1158;
                arrayList.getClass();
                ArrayList arrayList2 = new ArrayList(arrayList);
                this.f1158.clear();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    z zVar = (z) it.next();
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString(zVar);
                    }
                    zVar.m2347();
                    if (!zVar.f1200) {
                        this.f1158.add(zVar);
                    }
                }
                m2302();
                ArrayList arrayList3 = this.f1156;
                arrayList3.getClass();
                ArrayList arrayList4 = new ArrayList(arrayList3);
                this.f1156.clear();
                this.f1158.addAll(arrayList4);
                FragmentManager.isLoggingEnabled(2);
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    ((z) it2.next()).m2345();
                }
                m2308(arrayList4, this.f1155);
                this.f1155 = false;
                FragmentManager.isLoggingEnabled(2);
            }
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2305() {
        Object obj;
        synchronized (this.f1156) {
            m2302();
            ArrayList arrayList = this.f1156;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                z zVar = (z) obj;
                View view = zVar.f1204.mView;
                view.getClass();
                char c = 4;
                if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                    int visibility = view.getVisibility();
                    if (visibility == 0) {
                        c = 2;
                    } else if (visibility != 4) {
                        if (visibility != 8) {
                            throw new IllegalArgumentException("Unknown visibility " + visibility);
                        }
                        c = 3;
                    }
                }
                if (zVar.f1203 == 2 && c != 2) {
                    break;
                }
            }
            z zVar2 = (z) obj;
            Fragment fragment = zVar2 != null ? zVar2.f1204 : null;
            this.f1154 = fragment != null ? fragment.isPostponed() : false;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2306() {
        FragmentManager.isLoggingEnabled(2);
        ViewGroup viewGroup = this.f1157;
        u53 u53Var = i63.f7043;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f1156) {
            m2302();
            Iterator it = this.f1156.iterator();
            while (it.hasNext()) {
                ((z) it.next()).m2345();
            }
            ArrayList arrayList = this.f1158;
            arrayList.getClass();
            Iterator it2 = new ArrayList(arrayList).iterator();
            while (it2.hasNext()) {
                z zVar = (z) it2.next();
                if (FragmentManager.isLoggingEnabled(2)) {
                    if (!isAttachedToWindow) {
                        Objects.toString(this.f1157);
                    }
                    Objects.toString(zVar);
                }
                zVar.m2347();
            }
            ArrayList arrayList2 = this.f1156;
            arrayList2.getClass();
            Iterator it3 = new ArrayList(arrayList2).iterator();
            while (it3.hasNext()) {
                z zVar2 = (z) it3.next();
                if (FragmentManager.isLoggingEnabled(2)) {
                    if (!isAttachedToWindow) {
                        Objects.toString(this.f1157);
                    }
                    Objects.toString(zVar2);
                }
                zVar2.m2347();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [i.sn, java.lang.Object] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2307(int i2, int i3, v vVar) {
        synchronized (this.f1156) {
            ?? obj = new Object();
            Fragment fragment = vVar.f1186;
            fragment.getClass();
            z m2303 = m2303(fragment);
            if (m2303 != null) {
                m2303.m2348(i2, i3);
            } else {
                z zVar = new z(i2, i3, vVar, obj);
                this.f1156.add(zVar);
                zVar.f1199.add(new c(this, zVar));
                zVar.f1199.add(new bt1(10, this, zVar));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0697, code lost:
    
        if (r0 != null) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0699, code lost:
    
        r13.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x06fd, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x069d, code lost:
    
        r4 = r5.f1153;
        r1 = r4.f1204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x06ab, code lost:
    
        if (i.y21.m9980(r9.get(r4), java.lang.Boolean.TRUE) == false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x06b3, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x06b5, code lost:
    
        java.util.Objects.toString(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x06bc, code lost:
    
        if (r4.f1203 != 3) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x06be, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x06c1, code lost:
    
        r15 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x06c3, code lost:
    
        if (r3 == false) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x06c5, code lost:
    
        r15.remove(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x06c8, code lost:
    
        r2 = r1.mView;
        r12.startViewTransition(r2);
        r0.addListener(new i.j20(r33, r2, r3, r4, r5));
        r0.setTarget(r2);
        r0.start();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x06e5, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x06e7, code lost:
    
        r4.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x06ea, code lost:
    
        r5.f1152.m9180(new i.s4(12, r0, r4));
        r31 = r15;
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x06c0, code lost:
    
        r3 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x06fa, code lost:
    
        r5.m2297();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0700, code lost:
    
        r1 = r33;
        r9 = r13.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x070a, code lost:
    
        if (r9.hasNext() == false) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x070c, code lost:
    
        r3 = (androidx.fragment.app.d) r9.next();
        r4 = r3.f1153;
        r0 = r4.f1204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0719, code lost:
    
        if (r7 == false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x071f, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x072d, code lost:
    
        r3.m2297();
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x077b, code lost:
    
        r1 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x072a, code lost:
    
        java.util.Objects.toString(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0722, code lost:
    
        if (r15 == false) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0728, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0731, code lost:
    
        r0 = r0.mView;
        r8.getClass();
        r2 = r3.m2295(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x073a, code lost:
    
        if (r2 == null) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x073c, code lost:
    
        r2 = (android.view.animation.Animation) r2.f17017;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0740, code lost:
    
        if (r2 == null) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0745, code lost:
    
        if (r4.f1203 == 1) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0747, code lost:
    
        r0.startAnimation(r2);
        r3.m2297();
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x076c, code lost:
    
        r3.f1152.m9180(new i.g4(r0, r33, r3, r4, 8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x074e, code lost:
    
        r12.startViewTransition(r0);
        r5 = new i.lo0(r2, r12, r0);
        r5.setAnimationListener(new i.k20(r4, r1, r0, r3));
        r0.startAnimation(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0767, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0769, code lost:
    
        r4.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x077e, code lost:
    
        i.jk.m6318("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0784, code lost:
    
        r0 = r31.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x078c, code lost:
    
        if (r0.hasNext() == false) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x078e, code lost:
    
        r1 = (androidx.fragment.app.z) r0.next();
        r2 = r1.f1204.mView;
        r1 = r1.f1203;
        r2.getClass();
        i.zw1.m10450(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        r11 = (androidx.fragment.app.z) r4;
        r3 = r34.listIterator(r34.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x07a1, code lost:
    
        r31.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x07aa, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x07ac, code lost:
    
        java.util.Objects.toString(r11);
        java.util.Objects.toString(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x07b2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01d8, code lost:
    
        r15 = new android.view.View(r12.getContext());
        r5 = new android.graphics.Rect();
        r26 = 2;
        r6 = new java.util.ArrayList();
        r0 = new java.util.ArrayList();
        r7 = new i.df2(0);
        r21 = r4.iterator();
        r17 = false;
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01ff, code lost:
    
        r28 = r16;
        r22 = r17;
        r29 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0209, code lost:
    
        if (r21.hasNext() == false) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x020b, code lost:
    
        r13 = ((i.i20) r21.next()).f6972;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0215, code lost:
    
        if (r13 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0217, code lost:
    
        if (r11 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0219, code lost:
    
        r1 = r11.f1204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x021b, code lost:
    
        if (r8 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x021d, code lost:
    
        r30 = r3;
        r3 = r8.f1204;
        r13 = r14.mo8868(r14.mo8876(r13));
        r23 = r4;
        r4 = r3.getSharedElementSourceNames();
        r4.getClass();
        r31 = r9;
        r9 = r1.getSharedElementSourceNames();
        r9.getClass();
        r32 = r10;
        r10 = r1.getSharedElementTargetNames();
        r10.getClass();
        r16 = r15;
        r15 = r10.size();
        r19 = r0;
        r24 = r5;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x024f, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0250, code lost:
    
        if (r5 >= r15) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0252, code lost:
    
        r17 = r15;
        r15 = r4.indexOf(r10.get(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x025c, code lost:
    
        if (r15 == (-1)) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x025e, code lost:
    
        r4.set(r15, r9.get(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        if (r3.hasPrevious() == false) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0265, code lost:
    
        r5 = r5 + 1;
        r15 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x026a, code lost:
    
        r5 = r3.getSharedElementTargetNames();
        r5.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0271, code lost:
    
        if (r35 != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0273, code lost:
    
        r1.getExitTransitionCallback();
        r3.getEnterTransitionCallback();
        r9 = new i.ut1(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x028e, code lost:
    
        if (r9.f14851 != null) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        r4 = r3.previous();
        r12 = (androidx.fragment.app.z) r4;
        r13 = r12.f1204.mView;
        r13.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0292, code lost:
    
        if (r9.f14852 != null) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0294, code lost:
    
        r9 = r4.size();
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0299, code lost:
    
        if (r10 >= r9) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x029b, code lost:
    
        r7.put(r4.get(r10), r5.get(r10));
        r10 = r10 + 1;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02b3, code lost:
    
        r18 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02b9, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x02bb, code lost:
    
        r0 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x02c3, code lost:
    
        if (r0.hasNext() == false) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (r13.getAlpha() != 0.0f) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x02c5, code lost:
    
        r9 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x02cc, code lost:
    
        r0 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x02d4, code lost:
    
        if (r0.hasNext() == false) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x02d6, code lost:
    
        r9 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x02dd, code lost:
    
        r0 = new i.df2(0);
        r10 = r1.mView;
        r10.getClass();
        m2298(r0, r10);
        r0.m3385(r4);
        r7.m3385(r0.keySet());
        r10 = new i.df2(0);
        r9 = r3.mView;
        r9.getClass();
        m2298(r10, r9);
        r10.m3385(r5);
        r10.m3385(r7.values());
        r9 = i.mp0.f9741;
        r9 = r7.f4431 - 1;
        r15 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0314, code lost:
    
        if (r15 >= r9) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0322, code lost:
    
        if (r10.containsKey((java.lang.String) r7.m4825(r9)) != false) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0324, code lost:
    
        r7.m4826(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0327, code lost:
    
        r9 = r9 - 1;
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x032b, code lost:
    
        m2299(r0, r7.keySet());
        m2299(r10, r7.values());
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x033d, code lost:
    
        if (r7.isEmpty() == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0359, code lost:
    
        if (r35 == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x035b, code lost:
    
        r1.getEnterTransitionCallback();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        if (r13.getVisibility() == 0) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0362, code lost:
    
        i.ps1.m8245(r12, new i.j(r8, r11, r35, (i.aa) r10));
        r6.addAll(r0.values());
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0376, code lost:
    
        if (r4.isEmpty() != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0378, code lost:
    
        r0 = (android.view.View) r0.get(r4.get(0));
        r14.mo8869(r0, r13);
        r28 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0389, code lost:
    
        r1 = r19;
        r1.addAll(r10.values());
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0396, code lost:
    
        if (r5.isEmpty() != false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0398, code lost:
    
        r0 = (android.view.View) r10.get(r5.get(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x03a4, code lost:
    
        if (r0 == null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x03a6, code lost:
    
        r4 = r24;
        i.ps1.m8245(r12, new i.z4(r14, r0, r4));
        r22 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03b5, code lost:
    
        r0 = r16;
        r14.mo8873(r13, r0, r6);
        r14.mo8872(r13, null, null, r13, r1);
        r3 = java.lang.Boolean.TRUE;
        r9 = r32;
        r9.put(r11, r3);
        r9.put(r8, r3);
        r29 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x03e1, code lost:
    
        r15 = r0;
        r0 = r1;
        r5 = r4;
        r10 = r9;
        r4 = r23;
        r3 = r30;
        r9 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x03b3, code lost:
    
        r4 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x035f, code lost:
    
        r3.getEnterTransitionCallback();
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x033f, code lost:
    
        r6.clear();
        r19.clear();
        r15 = r16;
        r0 = r19;
        r17 = r22;
        r4 = r23;
        r5 = r24;
        r16 = r28;
        r3 = r30;
        r9 = r31;
        r10 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x03d3, code lost:
    
        i.mw.m7332();
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x03d6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0280, code lost:
    
        r1.getEnterTransitionCallback();
        r3.getExitTransitionCallback();
        r9 = new i.ut1(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x03d7, code lost:
    
        r1 = r0;
        r30 = r3;
        r23 = r4;
        r4 = r5;
        r31 = r9;
        r9 = r10;
        r0 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x03ed, code lost:
    
        r1 = r0;
        r30 = r3;
        r23 = r4;
        r4 = r5;
        r31 = r9;
        r9 = r10;
        r0 = r15;
        r2 = new java.util.ArrayList();
        r3 = r23.iterator();
        r5 = null;
        r10 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0406, code lost:
    
        if (r3.hasNext() == false) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0408, code lost:
    
        r13 = (i.i20) r3.next();
        r15 = r13.m2296();
        r35 = r3;
        r3 = r13.f1153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0416, code lost:
    
        if (r15 == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0418, code lost:
    
        r9.put(r3, java.lang.Boolean.FALSE);
        r13.m2297();
        r21 = r7;
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0446, code lost:
    
        r16 = r0;
        r25 = r1;
        r24 = r6;
        r29 = r8;
        r0 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
    
        if (r12.f1203 == 2) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x04df, code lost:
    
        r3 = r35;
        r28 = r0;
        r0 = r16;
        r6 = r24;
        r1 = r25;
        r8 = r29;
        r26 = 2;
        r29 = r7;
        r7 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0425, code lost:
    
        r15 = r14.mo8876(r13.f6974);
        r21 = r7;
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x042f, code lost:
    
        if (r7 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0431, code lost:
    
        if (r3 == r11) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0433, code lost:
    
        if (r3 != r8) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0435, code lost:
    
        r16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x043a, code lost:
    
        if (r15 != null) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x043c, code lost:
    
        if (r16 != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x043e, code lost:
    
        r9.put(r3, java.lang.Boolean.FALSE);
        r13.m2297();
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0452, code lost:
    
        r24 = r6;
        r6 = new java.util.ArrayList();
        r25 = r1;
        r1 = r3.f1204;
        r29 = r8;
        r8 = r1.mView;
        r8.getClass();
        m2301(r8, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0467, code lost:
    
        if (r16 == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0469, code lost:
    
        if (r3 != r11) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x046b, code lost:
    
        r8 = i.lr.m6850(r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0474, code lost:
    
        r6.removeAll(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0470, code lost:
    
        r8 = i.lr.m6850(r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x047b, code lost:
    
        if (r6.isEmpty() == false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x047d, code lost:
    
        r14.mo8880(r0, r15);
        r16 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x04b9, code lost:
    
        if (r3.f1203 != r26) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x04bb, code lost:
    
        r2.addAll(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x04be, code lost:
    
        if (r22 == false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x04c0, code lost:
    
        r14.mo8870(r15, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x04c3, code lost:
    
        r0 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x04cb, code lost:
    
        r9.put(r3, java.lang.Boolean.TRUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x04d2, code lost:
    
        if (r13.f6973 == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x04d4, code lost:
    
        r5 = r14.mo8878(r5, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x04da, code lost:
    
        r10 = r14.mo8878(r10, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x04c6, code lost:
    
        r0 = r28;
        r14.mo8869(r0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0483, code lost:
    
        r14.mo8879(r15, r6);
        r14.mo8872(r15, r15, r6, null, null);
        r16 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0496, code lost:
    
        if (r3.f1203 != 3) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0498, code lost:
    
        r31.remove(r3);
        r0 = new java.util.ArrayList(r6);
        r0.remove(r1.mView);
        r14.mo8871(r15, r1.mView, r0);
        i.ps1.m8245(r12, new i.h20(0, r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0438, code lost:
    
        r16 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x04f3, code lost:
    
        r25 = r1;
        r24 = r6;
        r21 = r7;
        r7 = r29;
        r29 = r8;
        r0 = r14.mo8877(r5, r10, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0501, code lost:
    
        if (r0 != null) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0503, code lost:
    
        r6 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0096, code lost:
    
        java.util.Objects.toString(r11);
        java.util.Objects.toString(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0507, code lost:
    
        r1 = new java.util.ArrayList();
        r3 = r23.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0514, code lost:
    
        if (r3.hasNext() == false) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0516, code lost:
    
        r4 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0521, code lost:
    
        if (((i.i20) r4).m2296() != false) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0523, code lost:
    
        r1.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009c, code lost:
    
        r3 = new java.util.ArrayList();
        r4 = new java.util.ArrayList();
        r9 = new java.util.ArrayList(r34);
        r10 = ((androidx.fragment.app.z) i.lr.m6846(r34)).f1204;
        r12 = r34.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0527, code lost:
    
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x052f, code lost:
    
        if (r1.hasNext() == false) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0531, code lost:
    
        r3 = (i.i20) r1.next();
        r4 = r3.f6974;
        r5 = r3.f1153;
        r6 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x053d, code lost:
    
        if (r7 == null) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x053f, code lost:
    
        if (r5 == r11) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0541, code lost:
    
        if (r5 != r6) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0543, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0546, code lost:
    
        if (r4 != null) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0548, code lost:
    
        if (r8 == false) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0570, code lost:
    
        r29 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x054a, code lost:
    
        r4 = i.i63.f7043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0550, code lost:
    
        if (r12.isLaidOut() != false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0558, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x055a, code lost:
    
        java.util.Objects.toString(r12);
        java.util.Objects.toString(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0560, code lost:
    
        r3.m2297();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r12.hasNext() == false) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0564, code lost:
    
        r14.mo8874(r0, r3.f1152, new i.z4(19, r3, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0545, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0573, code lost:
    
        r6 = r29;
        r1 = i.i63.f7043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x057b, code lost:
    
        if (r12.isLaidOut() != false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0580, code lost:
    
        i.mp0.m7309(4, r2);
        r1 = new java.util.ArrayList();
        r3 = r25.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0590, code lost:
    
        if (r4 >= r3) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0592, code lost:
    
        r8 = (android.view.View) r25.get(r4);
        r10 = i.i63.f7043;
        r1.add(i.z53.m10322(r8));
        i.z53.m10316(r8, null);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bd, code lost:
    
        r13 = ((androidx.fragment.app.z) r12.next()).f1204.mAnimationInfo;
        r14 = r10.mAnimationInfo;
        r13.f7373 = r14.f7373;
        r13.f7375 = r14.f7375;
        r13.f7368 = r14.f7368;
        r13.f7366 = r14.f7366;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x05ae, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) == false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x05b0, code lost:
    
        r3 = r24.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x05b8, code lost:
    
        if (r3.hasNext() == false) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x05ba, code lost:
    
        r4 = r3.next();
        r4.getClass();
        r4 = (android.view.View) r4;
        r4.toString();
        i.z53.m10322(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x05ca, code lost:
    
        r3 = r25.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x05d2, code lost:
    
        if (r3.hasNext() == false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x05d4, code lost:
    
        r4 = r3.next();
        r4.getClass();
        r4 = (android.view.View) r4;
        r4.toString();
        i.z53.m10322(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x05e4, code lost:
    
        r14.mo8881(r12, r0);
        r0 = r25.size();
        r3 = new java.util.ArrayList();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x05f1, code lost:
    
        if (r4 >= r0) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x05f3, code lost:
    
        r8 = r24;
        r10 = (android.view.View) r8.get(r4);
        r13 = i.i63.f7043;
        r13 = i.z53.m10322(r10);
        r3.add(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0604, code lost:
    
        if (r13 != null) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0606, code lost:
    
        r25 = r3;
        r10 = r21;
        r21 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x063b, code lost:
    
        r4 = r4 + 1;
        r24 = r8;
        r0 = r21;
        r3 = r25;
        r21 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        r0 = r34.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x060d, code lost:
    
        i.z53.m10316(r10, null);
        r10 = r21;
        r15 = (java.lang.String) r10.get(r13);
        r25 = r3;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x061e, code lost:
    
        r21 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0620, code lost:
    
        if (r3 >= r0) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x062a, code lost:
    
        if (r15.equals(r1.get(r3)) == false) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0636, code lost:
    
        r3 = r3 + 1;
        r0 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x062c, code lost:
    
        i.z53.m10316((android.view.View) r25.get(r3), r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00de, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0646, code lost:
    
        i.ps1.m8245(r12, new i.sp0(r0, r25, r1, r24, r3));
        r10 = false;
        i.mp0.m7309(0, r2);
        r14.mo8867(r7, r24, r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0075, code lost:
    
        r13 = r13.getVisibility();
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0079, code lost:
    
        if (r13 == 0) goto L328;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x007b, code lost:
    
        if (r13 == 4) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x007d, code lost:
    
        if (r13 == 8) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e3, code lost:
    
        if (r0.hasNext() == false) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x007f, code lost:
    
        r0 = i.f30.m5276(r13, "Unknown visibility ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x008c, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e5, code lost:
    
        r10 = (androidx.fragment.app.z) r0.next();
        r14 = new java.lang.Object();
        r10.m2345();
        r15 = r10.f1197;
        r15.add(r14);
        r3.add(new androidx.fragment.app.d(r10, r14, r35));
        r12 = new java.lang.Object();
        r10.m2345();
        r15.add(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010d, code lost:
    
        if (r35 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010f, code lost:
    
        if (r10 != r11) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0114, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0115, code lost:
    
        r4.add(new i.i20(r10, r12, r35, r13));
        r10.f1199.add(new androidx.fragment.app.c(r9, r10, r33));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0112, code lost:
    
        if (r10 != r8) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0126, code lost:
    
        r10 = new java.util.LinkedHashMap();
        r0 = new java.util.ArrayList();
        r12 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0138, code lost:
    
        if (r12.hasNext() == false) goto L335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x013a, code lost:
    
        r14 = r12.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0145, code lost:
    
        if (((i.i20) r14).m2296() != false) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0147, code lost:
    
        r0.add(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x014b, code lost:
    
        r12 = new java.util.ArrayList();
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0158, code lost:
    
        if (r0.hasNext() == false) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015a, code lost:
    
        r14 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0165, code lost:
    
        if (((i.i20) r14).m5978() == null) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0167, code lost:
    
        r12.add(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016b, code lost:
    
        r0 = r12.iterator();
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0174, code lost:
    
        if (r0.hasNext() == false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0176, code lost:
    
        r12 = (i.i20) r0.next();
        r15 = r12.m5978();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0180, code lost:
    
        if (r14 == null) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0182, code lost:
    
        if (r15 == r14) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0184, code lost:
    
        r0 = new java.lang.StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
        r0.append(r12.f1153.f1204);
        r1 = r12.f6974;
        r0.append(" returned Transition ");
        r0.append(r1);
        r0.append(" which uses a different Transition type than other Fragments.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ae, code lost:
    
        throw new java.lang.IllegalArgumentException(r0.toString().toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01af, code lost:
    
        r14 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b1, code lost:
    
        r12 = r33.f1157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b3, code lost:
    
        if (r14 != null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01b5, code lost:
    
        r2 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01bd, code lost:
    
        if (r2.hasNext() == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01bf, code lost:
    
        r4 = (i.i20) r2.next();
        r10.put(r4.f1153, java.lang.Boolean.FALSE);
        r4.m2297();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d0, code lost:
    
        r30 = r3;
        r6 = r8;
        r31 = r9;
        r9 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x057d, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0663, code lost:
    
        r7 = r9.containsValue(java.lang.Boolean.TRUE);
        r8 = r12.getContext();
        r13 = new java.util.ArrayList();
        r14 = r30.iterator();
        r15 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x067b, code lost:
    
        if (r14.hasNext() == false) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x067d, code lost:
    
        r5 = (androidx.fragment.app.d) r14.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0688, code lost:
    
        if (r5.m2296() != false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x068a, code lost:
    
        r8.getClass();
        r0 = r5.m2295(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0691, code lost:
    
        if (r0 == null) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0693, code lost:
    
        r0 = (android.animation.Animator) r0.f17018;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [i.df2, i.aa] */
    /* JADX WARN: Type inference failed for: r10v30, types: [i.df2, i.aa] */
    /* JADX WARN: Type inference failed for: r12v8, types: [i.sn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v8, types: [i.sn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r7v0, types: [i.df2, i.aa] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2308(ArrayList arrayList, boolean z) {
        Object obj;
        String str;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            z zVar = (z) obj;
            View view = zVar.f1204.mView;
            view.getClass();
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    if (zVar.f1203 != 2) {
                        break;
                    }
                } else if (visibility != 4 && visibility != 8) {
                    str = f30.m5276(visibility, "Unknown visibility ");
                    break;
                }
            }
        }
        jk.m6316(str);
    }
}
