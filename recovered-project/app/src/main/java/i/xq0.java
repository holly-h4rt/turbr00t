package i;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.media3.ui.PlayerControlView;
import com.codetroopers.betterpickers.radialtimepicker.RadialPickerLayout;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MediaScannerService;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xq0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16364;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f16365;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f16366;

    public /* synthetic */ xq0(int i2, Object obj, Object obj2) {
        this.f16364 = i2;
        this.f16365 = obj;
        this.f16366 = obj2;
    }

    public /* synthetic */ xq0(Object obj, Object obj2, boolean z, int i2) {
        this.f16364 = i2;
        this.f16366 = obj;
        this.f16365 = obj2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m9938() {
        jd3 jd3Var;
        my1 my1Var = ((el2) this.f16366).f5085.f17245;
        String str = (String) this.f16365;
        synchronized (my1Var.f9920) {
            de3 m7340 = my1Var.m7340(str);
            jd3Var = m7340 != null ? m7340.f4412 : null;
        }
        if (jd3Var == null || y21.m9980(gw.f6351, jd3Var.f7712)) {
            return;
        }
        synchronized (((el2) this.f16366).f5088) {
            ((el2) this.f16366).f5083.put(lt2.m6892(jd3Var), jd3Var);
            el2 el2Var = (el2) this.f16366;
            ((el2) this.f16366).f5084.put(lt2.m6892(jd3Var), oc3.m7649(el2Var.f5089, jd3Var, (nx) el2Var.f5086.f13005, el2Var));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = 0;
        switch (this.f16364) {
            case 0:
                t80 t80Var = (t80) this.f16366;
                View view = (View) t80Var.f13863;
                try {
                    View view2 = (View) gi.m5597((la1) this.f16365);
                    ViewGroup viewGroup = (ViewGroup) t80Var.f13865;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        jk.m6318("The media route button placeholder missing layout params.");
                        return;
                    }
                    view2.setId(R.id.exo_media_route_button_placeholder);
                    view2.setLayoutParams(layoutParams);
                    int indexOfChild = viewGroup.indexOfChild(view);
                    viewGroup.removeView(view);
                    viewGroup.addView(view2, indexOfChild);
                    view2.setVisibility(0);
                    ((PlayerControlView) t80Var.f13864).f1308.m3864(view2, true);
                    return;
                } catch (ExecutionException e) {
                    e.getCause();
                    view.setVisibility(8);
                    return;
                } catch (Throwable unused) {
                    view.setVisibility(8);
                    return;
                }
            case 1:
                ((r2) this.f16365).f12672 = this.f16366;
                return;
            case 2:
                ((Application) this.f16365).unregisterActivityLifecycleCallbacks((r2) this.f16366);
                return;
            case 3:
                Object obj = this.f16366;
                Object obj2 = this.f16365;
                try {
                    Method method = s2.f13273;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                        return;
                    } else {
                        s2.f13271.invoke(obj2, obj, Boolean.FALSE);
                        return;
                    }
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 4:
                ed1 ed1Var = (ed1) this.f16365;
                Typeface typeface = (Typeface) this.f16366;
                s52 s52Var = (s52) ed1Var.f4996;
                if (s52Var != null) {
                    s52Var.onFontRetrieved(typeface);
                    return;
                }
                return;
            case 5:
                qb1 m8390 = qb1.m8390();
                int i3 = s20.f13278;
                jd3 jd3Var = (jd3) this.f16365;
                m8390.getClass();
                ((s20) this.f16366).f13281.mo6330(jd3Var);
                return;
            case 6:
                mi1 mi1Var = (mi1) this.f16365;
                mi1Var.f9660.requestFocus();
                InputMethodManager inputMethodManager = (InputMethodManager) ((ei1) this.f16366).getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(mi1Var.f9660, 1);
                    return;
                }
                return;
            case 7:
                break;
            case 8:
                MediaScannerService mediaScannerService = (MediaScannerService) this.f16366;
                try {
                    ArrayList arrayList = new ArrayList();
                    d43.m4422(new lx0((String) this.f16365), arrayList);
                    if (arrayList.size() > 0) {
                        bd3.m3775(mediaScannerService.getApplicationContext(), arrayList);
                    }
                } catch (Throwable unused3) {
                }
                try {
                    mediaScannerService.f17965.postDelayed(new ym0(mediaScannerService, 15), 3000L);
                    return;
                } catch (Throwable unused4) {
                    mediaScannerService.stopSelf();
                    return;
                }
            case 9:
                hr1 hr1Var = (hr1) this.f16365;
                try {
                    ((ir1) this.f16366).f7406.onSubscribe(hr1Var);
                    return;
                } catch (Exception e3) {
                    hr1Var.m5922(e3);
                    return;
                }
            case 10:
                ((ns1) this.f16365).onError((Throwable) this.f16366);
                return;
            case 11:
                ((ns1) this.f16365).onNext(this.f16366);
                return;
            case 12:
                RadialPickerLayout radialPickerLayout = (RadialPickerLayout) this.f16366;
                radialPickerLayout.f1985 = true;
                int m2696 = radialPickerLayout.m2696(radialPickerLayout.f1979, ((Boolean[]) this.f16365)[0].booleanValue(), false, true);
                radialPickerLayout.f1977 = m2696;
                ((d12) radialPickerLayout.f1971).m4183(radialPickerLayout.getCurrentItemShowing(), m2696, false);
                return;
            case 13:
                ((qn0) this.f16365).accept(this.f16366);
                return;
            case 14:
                ((qn) this.f16366).m8676((th0) this.f16365);
                return;
            case 15:
                try {
                    ((Runnable) this.f16366).run();
                    synchronized (((id2) this.f16365).f7223) {
                        ((id2) this.f16365).m6106();
                    }
                    return;
                } catch (Throwable th) {
                    synchronized (((id2) this.f16365).f7223) {
                        ((id2) this.f16365).m6106();
                        throw th;
                    }
                }
            case 16:
                m9938();
                return;
            default:
                int[] iArr = new int[2];
                p83 p83Var = (p83) this.f16366;
                p83Var.f11568.getLocationOnScreen(iArr);
                int i4 = iArr[0];
                int i5 = iArr[1];
                View view3 = p83Var.f11568;
                p83Var.f14172 = new Rect(i4, i5, view3.getWidth() + i4, view3.getHeight() + iArr[1]);
                if (p83Var.f14174 == null && view3.getWidth() > 0 && view3.getHeight() > 0) {
                    Bitmap createBitmap = Bitmap.createBitmap(view3.getWidth(), view3.getHeight(), Bitmap.Config.ARGB_8888);
                    view3.draw(new Canvas(createBitmap));
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(view3.getContext().getResources(), createBitmap);
                    p83Var.f14174 = bitmapDrawable;
                    bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), p83Var.f14174.getIntrinsicHeight());
                }
                ((zh1) this.f16365).run();
                return;
        }
        while (true) {
            try {
                ((Runnable) this.f16365).run();
            } catch (Throwable th2) {
                try {
                    bd3.m3758(vf0.f15229, th2);
                } catch (Throwable th3) {
                    o91 o91Var = (o91) this.f16366;
                    synchronized (o91Var.f10620) {
                        o91.f10617.decrementAndGet(o91Var);
                        throw th3;
                    }
                }
            }
            Runnable m7636 = ((o91) this.f16366).m7636();
            if (m7636 == null) {
                return;
            }
            this.f16365 = m7636;
            i2++;
            if (i2 >= 16) {
                o91 o91Var2 = (o91) this.f16366;
                if (ji.m6283(o91Var2.f10621, o91Var2)) {
                    o91 o91Var3 = (o91) this.f16366;
                    ji.m6286(o91Var3.f10621, o91Var3, this);
                    return;
                }
            }
        }
    }

    public String toString() {
        if (this.f16364 != 0) {
            return super.toString();
        }
        t80 t80Var = new t80("xq0");
        t80 t80Var2 = (t80) this.f16366;
        fd1 fd1Var = new fd1(7, false);
        ((fd1) t80Var.f13864).f5531 = fd1Var;
        t80Var.f13864 = fd1Var;
        fd1Var.f5530 = t80Var2;
        return t80Var.toString();
    }
}
