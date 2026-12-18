package i;

import acr.browser.lightning.constant.StartPageNewsStore;
import acr.browser.lightning.dialog.BrowserDialog;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import i.ab2;
import idm.internet.download.manager.CheckAppVersion;
import idm.internet.download.manager.ColorSelection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.regex.Pattern;
import org.xml.sax.SAXException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class jk implements li1, hi1, kj0, ComponentRegistrarProcessor, ar1 {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f7856;

    public /* synthetic */ jk(int i2) {
        this.f7856 = i2;
    }

    /* renamed from: ۦۖۚ */
    public static /* synthetic */ void m6313(String str) {
        throw new NullPointerException(str);
    }

    /* renamed from: ۦۖۛ */
    public static /* synthetic */ void m6314(String str) {
        throw new SAXException(str);
    }

    /* renamed from: ۦۖ۠ */
    public static /* synthetic */ void m6315(Object obj) {
        throw new AssertionError(obj);
    }

    /* renamed from: ۦۖۡ */
    public static /* synthetic */ void m6316(String str) {
        throw new IllegalArgumentException(str);
    }

    /* renamed from: ۦۖۤ */
    public static /* synthetic */ void m6317(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    /* renamed from: ۦۖۥ */
    public static /* synthetic */ void m6318(String str) {
        throw new IllegalStateException(str);
    }

    /* renamed from: ۦۖۦ */
    public static /* synthetic */ void m6319(String str, Object obj, Throwable th) {
        throw new RuntimeException(ab2.AnonymousClass0.m(str, obj), th);
    }

    /* renamed from: ۦۖۧ */
    public static /* synthetic */ void m6320(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۨ */
    public static /* synthetic */ void m6321(int i2, Object obj, Object obj2, Object obj3, String str) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i2));
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ void m6322(int i2, int i3, Object obj) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append(obj);
        sb.append(i3);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f7856;
        if (i2 == 0) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 19) {
            int i3 = ColorSelection.f17589;
        } else if (i2 == 2) {
            mi1Var.dismiss();
            return;
        } else if (i2 == 3) {
            mi1Var.dismiss();
            return;
        } else if (i2 == 4) {
            mi1Var.dismiss();
            return;
        }
        mi1Var.dismiss();
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        BrowserDialog.lambda$showEditText$2(mi1Var, charSequence);
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public List processRegistrar(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // i.ar1
    /* renamed from: ۦۖۢ */
    public Object mo3545() {
        switch (this.f7856) {
            case 23:
                return new ArrayList();
            case 24:
                return new ConcurrentHashMap();
            case 25:
                return new ConcurrentSkipListMap();
            case 26:
                return new LinkedHashSet();
            case 27:
                return new TreeSet();
            case 28:
                return new ArrayDeque();
            default:
                return new aa1(true);
        }
    }

    @Override // i.kj0
    /* renamed from: ۦۖ۬ */
    public boolean mo3795(lx0 lx0Var) {
        switch (this.f7856) {
            case 15:
                Pattern pattern = CheckAppVersion.f17577;
                return lx0Var.f9191.getName().endsWith(".sgg");
            case 16:
                Pattern pattern2 = CheckAppVersion.f17577;
                return lx0Var.f9191.getName().startsWith(StartPageNewsStore.FEED_CACHE_PREFIX);
            case 17:
                return CheckAppVersion.f17577.matcher(lx0Var.f9191.getName()).matches();
            default:
                Pattern pattern3 = CheckAppVersion.f17577;
                return lx0Var.f9191.getName().startsWith("torrent") && lx0Var.f9191.getName().endsWith(".tmp");
        }
    }
}
