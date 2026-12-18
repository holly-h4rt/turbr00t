package i;

import acr.browser.lightning.view.BookmarksWriter;
import android.R;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.reflect.KClass;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class bd3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String[] f3194 = {"ISO-8859-1", "UTF-8", "GBK", "Big5", "ISO-2022-JP", "SHIFT_JS", "EUC-JP", "EUC-KR", "ISO-8859-9", "Cp1254"};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String[] f3193 = {"base", "basefont", "bgsound", "command", "link"};

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final String[] f3195 = {"noframes", "style"};

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final String[] f3188 = {"body", "br", "html"};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final String[] f3186 = {"body", "br", "html"};

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final String[] f3187 = {"body", "br", "head", "html"};

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final String[] f3191 = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "template", BookmarksWriter.TITLE};

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final String[] f3192 = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final String[] f3189 = {"h1", "h2", "h3", "h4", "h5", "h6"};

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final String[] f3190 = {"address", "div", "p"};

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final String[] f3182 = {"dd", "dt"};

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final String[] f3183 = {"applet", "marquee", "object"};

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final String[] f3180 = {"param", Constants.ScionAnalytics.PARAM_SOURCE, "track"};

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final String[] f3181 = {"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final String[] f3185 = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final String[] f3184 = {"body", "dd", "dt", "html", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String[] f3177 = {"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", "tt", "u"};

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final String[] f3178 = {"tbody", "tfoot", "thead"};

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final String[] f3179 = {"td", "th", "tr"};

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final String[] f3212 = {"script", "style", "template"};

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final String[] f3213 = {"td", "th"};

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final String[] f3207 = {"body", "caption", "col", "colgroup", "html"};

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final String[] f3205 = {"table", "tbody", "tfoot", "thead", "tr"};

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final String[] f3206 = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final String[] f3210 = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final String[] f3211 = {"table", "tbody", "tfoot", "thead", "tr"};

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final String[] f3208 = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
    public static final String[] O = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static final String[] f3209 = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final String[] f3201 = {"body", "caption", "col", "colgroup", "html", "td", "th"};

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final String[] f3202 = {"input", "keygen", "textarea"};

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final String[] f3199 = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static final String[] f3200 = {"tbody", "tfoot", "thead"};

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static final String[] f3203 = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final String[] f3204 = {"base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "template", BookmarksWriter.TITLE};

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final String[] f3197 = {"caption", "colgroup", "tbody", "tfoot", "thead"};

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static final String[] f3198 = {"b", "big", "blockquote", "body", "br", "center", "code", "dd", "div", "dl", "dt", "em", "embed", "h1", "h2", "h3", "h4", "h5", "h6", "head", "hr", "i", "img", "li", "listing", "menu", "meta", "nobr", "ol", "p", "pre", "ruby", "s", "small", "span", "strike", "strong", "sub", "sup", "table", "tt", "u", "ul", "var"};

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static final boolean[] f3196 = new boolean[3];

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static final int[] f3222 = {R.attr.interpolator, R.attr.duration, R.attr.startDelay, R.attr.matchOrder};

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static final int[] f3221 = {R.attr.resizeClip};

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static final int[] f3216 = {R.attr.transitionVisibilityMode};

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static final int[] f3217 = {R.attr.fadingMode};

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static final int[] f3215 = {R.attr.reparent, R.attr.reparentWithOverlay};

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static final int[] f3220 = {R.attr.slideEdge};

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static final int[] f3218 = {R.attr.transitionOrdering};

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static final int[] f3219 = {R.attr.minimumHorizontalAngle, R.attr.minimumVerticalAngle, R.attr.maximumAngle};

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static final int[] f3214 = {R.attr.patternPathData};

    public bd3() {
        new ConcurrentHashMap();
    }

    public static float O(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return pe0.m8179(edgeEffect);
        }
        return 0.0f;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final void m3738(int i2) {
        if (i2 < 1) {
            jk.m6317(f30.m5276(i2, "Expected positive parallelism level, but got "));
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m3739(q62 q62Var) {
        q62Var.m8359();
        int i2 = q62Var.f12060;
        try {
            m3742(q62Var);
        } catch (p62 unused) {
            try {
                try {
                    q62Var.m8364();
                    if (!m3760(q62Var)) {
                        q62Var.m8365(",");
                    }
                    q62Var.f12060 = i2;
                    q62Var.f12058 = i2;
                } finally {
                    q62Var.f12060 = i2;
                    q62Var.f12058 = i2;
                }
            } catch (p62 unused2) {
                q62Var.f12060 = i2;
                q62Var.f12058 = i2;
                q62Var.m8364();
                if (q62Var.m8360().length() == 0) {
                    throw new p62("Expected whitespace", q62Var);
                }
                String str = q62Var.f12059;
                int i3 = q62Var.f12060;
                while (i3 < str.length()) {
                    char charAt = str.charAt(i3);
                    boolean[] zArr = q62.f12054;
                    if (charAt >= 127 || !zArr[charAt]) {
                        break;
                    } else {
                        i3++;
                    }
                }
                while (i3 < str.length() && str.charAt(i3) == '=') {
                    i3++;
                }
                int i4 = q62Var.f12060;
                if (i4 == i3) {
                    throw new p62("Expected token68", q62Var);
                }
                q62Var.f12058 = i4;
                q62Var.f12060 = i3;
                if (m3760(q62Var)) {
                    return;
                }
                q62Var.m8365(",");
            }
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m3740(ew ewVar, r91 r91Var, dw dwVar) {
        dwVar.f4639 = -1;
        dv dvVar = dwVar.f4684;
        dv dvVar2 = dwVar.f4685;
        dv dvVar3 = dwVar.f4652;
        dv dvVar4 = dwVar.f4650;
        dv dvVar5 = dwVar.f4651;
        dwVar.f4638 = -1;
        cw cwVar = ewVar.f4674[0];
        cw cwVar2 = cw.f3900;
        cw cwVar3 = cw.f3899;
        if (cwVar != cwVar3 && dwVar.f4674[0] == cwVar2) {
            int i2 = dvVar5.f4624;
            int m4940 = ewVar.m4940() - dvVar4.f4624;
            dvVar5.f4623 = r91Var.m8779(dvVar5);
            dvVar4.f4623 = r91Var.m8779(dvVar4);
            r91Var.m8785(dvVar5.f4623, i2);
            r91Var.m8785(dvVar4.f4623, m4940);
            dwVar.f4639 = 2;
            dwVar.f4670 = i2;
            int i3 = m4940 - i2;
            dwVar.f4673 = i3;
            int i4 = dwVar.f4669;
            if (i3 < i4) {
                dwVar.f4673 = i4;
            }
        }
        if (ewVar.f4674[1] == cwVar3 || dwVar.f4674[1] != cwVar2) {
            return;
        }
        int i5 = dvVar3.f4624;
        int m4945 = ewVar.m4945() - dvVar2.f4624;
        dvVar3.f4623 = r91Var.m8779(dvVar3);
        dvVar2.f4623 = r91Var.m8779(dvVar2);
        r91Var.m8785(dvVar3.f4623, i5);
        r91Var.m8785(dvVar2.f4623, m4945);
        if (dwVar.f4668 > 0 || dwVar.f4695 == 8) {
            eg2 m8779 = r91Var.m8779(dvVar);
            dvVar.f4623 = m8779;
            r91Var.m8785(m8779, dwVar.f4668 + i5);
        }
        dwVar.f4638 = 2;
        dwVar.f4671 = i5;
        int i6 = m4945 - i5;
        dwVar.f4676 = i6;
        int i7 = dwVar.f4700;
        if (i6 < i7) {
            dwVar.f4676 = i7;
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m3741(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i2);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m3742(q62 q62Var) {
        q62Var.m8364();
        q62Var.m8359();
        q62Var.m8364();
        q62Var.m8365("=");
        q62Var.m8364();
        q62Var.m8361();
        while (q62Var.m8362()) {
            int i2 = q62Var.f12060;
            q62Var.m8364();
            if (q62Var.m8362()) {
                q62Var.m8365(",");
                q62Var.m8364();
                try {
                    q62Var.m8364();
                    q62Var.m8359();
                    q62Var.m8364();
                    q62Var.m8365("=");
                    q62Var.m8364();
                    q62Var.m8361();
                } catch (p62 unused) {
                }
            }
            q62Var.f12060 = i2;
            q62Var.f12058 = i2;
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[ORIG_RETURN, RETURN] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m3743(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        jk.m6316("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        if (rect2.bottom < rect.top || rect2.top > rect.bottom) {
            return false;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static td2 m3744(td2 td2Var) {
        td2Var.f14032.m4843();
        return td2Var.size() <= 0 ? td2.f14031 : td2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r9.bottom <= r11.top) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x006a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if (r8 == 17) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r8 == 66) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        r10 = m3754(r8, r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (r8 == 17) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r8 == 33) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r8 == 66) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r8 != 130) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        r8 = r11.bottom;
        r9 = r9.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r10 >= java.lang.Math.max(1, r8 - r9)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        r8 = r11.right;
        r9 = r9.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        r8 = r9.top;
        r9 = r11.top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        r8 = r9.left;
        r9 = r11.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0029, code lost:
    
        if (r9.right <= r11.left) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0030, code lost:
    
        if (r9.top >= r11.bottom) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0037, code lost:
    
        if (r9.left >= r11.right) goto L21;
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m3745(int i2, Rect rect, Rect rect2, Rect rect3) {
        boolean m3743 = m3743(i2, rect, rect2);
        if (m3743(i2, rect, rect3) || !m3743) {
            return false;
        }
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 == 130) {
                    }
                    jk.m6316("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    return false;
                }
            }
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static n22 m3747(Context context, String str, String str2, xw0 xw0Var) {
        try {
            String m9554 = uv2.m9554(context.getApplicationContext(), "(function(f,m){function c(s){try{new Function(s);return ''}catch(e){return String(e&&e.message||e)||'SyntaxError'}}var a=c(f);return [a,a?c(m):'']})(" + JSONObject.quote(str) + "," + JSONObject.quote(str2) + ")", xw0Var);
            if (m9554 != null && !m9554.isEmpty() && !"null".equals(m9554)) {
                JSONArray jSONArray = new JSONArray(m9554);
                return new n22(jSONArray.optString(0, ""), jSONArray.optString(1, ""));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final void m3748(kx kxVar, CancellationException cancellationException) {
        a51 a51Var = (a51) kxVar.mo5993(p12.f11460);
        if (a51Var != null) {
            a51Var.mo3328(cancellationException);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007f -> B:13:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0082 -> B:13:0x0061). Please report as a decompilation issue!!! */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3749(List list, sz szVar, cx cxVar) {
        nz nzVar;
        int i2;
        List list2;
        Iterator it;
        z32 z32Var;
        Throwable th;
        if (cxVar instanceof nz) {
            nz nzVar2 = (nz) cxVar;
            int i3 = nzVar2.f10460;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nzVar2.f10460 = i3 - Integer.MIN_VALUE;
                nzVar = nzVar2;
                Object obj = nzVar.f10461;
                i2 = nzVar.f10460;
                Object obj2 = ux.f14912;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    ArrayList arrayList = new ArrayList();
                    uv uvVar = new uv(list, arrayList, null);
                    nzVar.f10458 = arrayList;
                    nzVar.f10460 = 1;
                    if (szVar.m9208(uvVar, nzVar) == obj2) {
                        return obj2;
                    }
                    list2 = arrayList;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it = nzVar.f10459;
                        z32Var = (z32) nzVar.f10458;
                        try {
                            qk0.m8597(obj);
                            z32Var = z32Var;
                        } catch (Throwable th2) {
                            Object obj3 = z32Var.f17119;
                            if (obj3 == null) {
                                z32Var.f17119 = th2;
                                z32Var = z32Var;
                            } else {
                                uv2.m9561((Throwable) obj3, th2);
                                z32Var = z32Var;
                            }
                        }
                        while (it.hasNext()) {
                            mq0 mq0Var = (mq0) it.next();
                            nzVar.f10458 = z32Var;
                            nzVar.f10459 = it;
                            nzVar.f10460 = 2;
                            if (mq0Var.invoke(nzVar) == obj2) {
                                return obj2;
                            }
                        }
                        th = (Throwable) z32Var.f17119;
                        if (th == null) {
                            return zw2.f17509;
                        }
                        throw th;
                    }
                    list2 = (List) nzVar.f10458;
                    qk0.m8597(obj);
                }
                Object obj4 = new Object();
                it = list2.iterator();
                z32Var = obj4;
                while (it.hasNext()) {
                }
                th = (Throwable) z32Var.f17119;
                if (th == null) {
                }
            }
        }
        nzVar = new cx(cxVar);
        Object obj5 = nzVar.f10461;
        i2 = nzVar.f10460;
        Object obj22 = ux.f14912;
        if (i2 != 0) {
        }
        Object obj42 = new Object();
        it = list2.iterator();
        z32Var = obj42;
        while (it.hasNext()) {
        }
        th = (Throwable) z32Var.f17119;
        if (th == null) {
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static c51 m3750() {
        return new c51(null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|7|(1:(4:10|11|12|14)(3:16|17|18))(2:19|(5:21|22|(1:24)|12|14)(3:25|17|18))|26|27|28))|29|6|7|(0)(0)|26|27|28|(1:(0))) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3751(qy1 qy1Var, lq0 lq0Var, cx cxVar) {
        oy1 oy1Var;
        int i2;
        String str;
        if (cxVar instanceof oy1) {
            oy1 oy1Var2 = (oy1) cxVar;
            int i3 = oy1Var2.f11404;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                oy1Var2.f11404 = i3 - Integer.MIN_VALUE;
                oy1Var = oy1Var2;
                Object obj = oy1Var.f11403;
                i2 = oy1Var.f11404;
                if (i2 == 0) {
                    if (i2 != 1) {
                        str = "call to 'resume' before 'invoke' with coroutine";
                        jk.m6318(str);
                        return null;
                    }
                    lq0Var = oy1Var.f11402;
                    qk0.m8597(obj);
                    lq0Var.invoke();
                    return zw2.f17509;
                }
                qk0.m8597(obj);
                if (oy1Var.getContext().mo5993(p12.f11460) != qy1Var) {
                    str = "awaitClose() can only be invoked from the producer context";
                    jk.m6318(str);
                    return null;
                }
                oy1Var.f11402 = lq0Var;
                oy1Var.f11404 = 1;
                qn qnVar = new qn(1, y21.m9996(oy1Var));
                qnVar.m8683();
                qy1Var.f12598.m5670(new py1(qnVar));
                Object m8664 = qnVar.m8664();
                ux uxVar = ux.f14912;
                if (m8664 == uxVar) {
                    return uxVar;
                }
                lq0Var.invoke();
                return zw2.f17509;
                lq0Var.invoke();
                throw th;
            }
        }
        oy1Var = new cx(cxVar);
        Object obj2 = oy1Var.f11403;
        i2 = oy1Var.f11404;
        if (i2 == 0) {
        }
        lq0Var.invoke();
        throw th;
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static int m3752(int i2, Rect rect, Rect rect2) {
        int height;
        int i3;
        int height2;
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        jk.m6316("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            height = (rect.width() / 2) + rect.left;
            i3 = rect2.left;
            height2 = rect2.width();
            return Math.abs(height - ((height2 / 2) + i3));
        }
        height = (rect.height() / 2) + rect.top;
        i3 = rect2.top;
        height2 = rect2.height();
        return Math.abs(height - ((height2 / 2) + i3));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [i.n52, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [i.wa1, i.rn1] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, i.fn] */
    /* JADX WARN: Type inference failed for: r8v2, types: [i.us1, java.lang.Object] */
    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final us1 m3753(hq hqVar, String str, Executor executor, lq0 lq0Var) {
        zw2 zw2Var = zw2.f17509;
        hqVar.getClass();
        executor.getClass();
        ?? wa1Var = new wa1(0);
        ?? obj = new Object();
        obj.f5678 = new Object();
        in inVar = new in(obj);
        obj.f5676 = inVar;
        obj.f5677 = vs1.class;
        try {
            executor.execute(new l1(hqVar, str, lq0Var, (rn1) wa1Var, (fn) obj));
            obj.f5677 = zw2Var;
        } catch (Exception e) {
            inVar.f7343.setException(e);
        }
        return new Object();
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static int m3754(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                jk.m6316("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return 0;
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final x70 m3755(a51 a51Var, boolean z, d51 d51Var) {
        if (a51Var instanceof i51) {
            return ((i51) a51Var).m6002(z, d51Var);
        }
        return a51Var.mo3330(d51Var.mo4050(), z, new d31(1, d51Var, d51.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 1));
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static boolean m3756(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            if ((i3 <= i4 && rect.left < i4) || rect.left <= rect2.left) {
                return false;
            }
        } else if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if ((i5 <= i6 && rect.top < i6) || rect.top <= rect2.top) {
                return false;
            }
        } else if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 >= i8 && rect.right > i8) || rect.right >= rect2.right) {
                return false;
            }
        } else {
            if (i2 != 130) {
                jk.m6316("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 >= i10 && rect.bottom > i10) || rect.bottom >= rect2.bottom) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final int m3757(n72 n72Var) {
        n72Var.getClass();
        p72 mo6558 = n72Var.mo6558("SELECT changes()");
        try {
            mo6558.mo6376();
            int i2 = (int) mo6558.getLong(0);
            y21.m9972(mo6558, null);
            return i2;
        } finally {
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final void m3758(kx kxVar, Throwable th) {
        if (th instanceof o70) {
            th = ((o70) th).f10596;
        }
        try {
            x5 x5Var = (x5) kxVar.mo5993(p12.f11451);
            if (x5Var != null) {
                x5Var.m9877(th);
                return;
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                uv2.m9561(runtimeException, th);
                th = runtimeException;
            }
        }
        uv2.m9583(kxVar, th);
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static boolean m3759(String str) {
        fa3 fa3Var = ga3.f6045;
        Set<m7> unmodifiableSet = Collections.unmodifiableSet(m7.f9452);
        HashSet hashSet = new HashSet();
        for (m7 m7Var : unmodifiableSet) {
            if (m7Var.f9454.equals(str)) {
                hashSet.add(m7Var);
            }
        }
        if (hashSet.isEmpty()) {
            jw0.m6363("Unknown feature ".concat(str));
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            m7 m7Var2 = (m7) it.next();
            if (m7Var2.mo5106() || m7Var2.mo5105()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static boolean m3760(q62 q62Var) {
        boolean z;
        int i2 = q62Var.f12060;
        try {
            q62Var.m8364();
            if (q62Var.m8362()) {
                if (!q62Var.m8363(",")) {
                    z = false;
                    return z;
                }
            }
            z = true;
            return z;
        } finally {
            q62Var.f12060 = i2;
            q62Var.f12058 = i2;
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static String m3761(yl ylVar) {
        String str;
        StringBuilder sb = new StringBuilder(ylVar.size());
        for (int i2 = 0; i2 < ylVar.size(); i2++) {
            int mo9497 = ylVar.mo9497(i2);
            if (mo9497 == 34) {
                str = "\\\"";
            } else if (mo9497 == 39) {
                str = "\\'";
            } else if (mo9497 != 92) {
                switch (mo9497) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (mo9497 < 32 || mo9497 > 126) {
                            sb.append('\\');
                            sb.append((char) (((mo9497 >>> 6) & 3) + 48));
                            sb.append((char) (((mo9497 >>> 3) & 7) + 48));
                            mo9497 = (mo9497 & 7) + 48;
                        }
                        sb.append((char) mo9497);
                        continue;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static ArrayList m3762(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            q62 q62Var = new q62((String) it.next());
            while (q62Var.m8362()) {
                try {
                    int i2 = q62Var.f12060;
                    m3739(q62Var);
                    arrayList.add(q62Var.f12059.substring(i2, q62Var.f12060));
                    q62Var.m8364();
                    if (q62Var.m8362()) {
                        q62Var.m8365(",");
                        q62Var.m8364();
                    }
                } catch (p62 e) {
                    throw new IOException(e);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final void m3763(kx kxVar) {
        a51 a51Var = (a51) kxVar.mo5993(p12.f11460);
        if (a51Var != null && !a51Var.isActive()) {
            throw a51Var.mo3329();
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final nx m3764(Executor executor) {
        nx nxVar;
        t70 t70Var = executor instanceof t70 ? (t70) executor : null;
        return (t70Var == null || (nxVar = t70Var.f13843) == null) ? new th0(executor) : nxVar;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static final qn m3765(bx bxVar) {
        if (!(bxVar instanceof p70)) {
            return new qn(1, bxVar);
        }
        qn m8126 = ((p70) bxVar).m8126();
        if (m8126 != null) {
            if (!m8126.m8680()) {
                m8126 = null;
            }
            if (m8126 != null) {
                return m8126;
            }
        }
        return new qn(2, bxVar);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static xn0 m3766(xn0[] xn0VarArr, int i2) {
        int i3 = (i2 & 1) == 0 ? 400 : 700;
        boolean z = (i2 & 2) != 0;
        xn0 xn0Var = null;
        int i4 = Integer.MAX_VALUE;
        for (xn0 xn0Var2 : xn0VarArr) {
            int abs = (Math.abs(xn0Var2.f16346 - i3) << 1) + (xn0Var2.f16343 == z ? 0 : 1);
            if (xn0Var == null || i4 > abs) {
                xn0Var = xn0Var2;
                i4 = abs;
            }
        }
        return xn0Var;
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v25, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v26, types: [i.zj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [i.zj2, java.lang.Object] */
    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static zj2 m3767(String str) {
        if (str != null) {
            String m5397 = fj0.m5397(str);
            if (!"application/x-subrip".equals(m5397) && !"text/vtt".equals(m5397) && !"text/x-ssa".equals(m5397) && !"application/ttml+xml".equals(m5397) && !"application/ttml+xml".equals(m5397) && !"application/x-microdvd".equals(m5397) && !"application/x-subviewer".equals(m5397) && !"application/x-mpl2".equals(m5397) && !"application/x-sami".equals(m5397) && !"application/x-realtext".equals(m5397) && !"application/x-jacosub".equals(m5397) && !"application/x-stl".equals(m5397) && !"application/x-pjs".equals(m5397) && !"application/x-vplayer".equals(m5397)) {
                if ("application/x-hdmv-text-subtitle".equals(m5397)) {
                    return new hq(28);
                }
                int i2 = 0;
                if ("application/x-arib-caption".equals(m5397)) {
                    return new r9(i2);
                }
                if ("application/x-dvb-teletext".equals(m5397)) {
                    return new rd0();
                }
                if ("application/x-ivtv-vbi".equals(m5397)) {
                    return new fq(3);
                }
                int i3 = 1;
                if ("application/x-quicktime-tx3g".equals(m5397)) {
                    return new r9(i3);
                }
                if ("application/pgs".equals(m5397)) {
                    return new hv1(i2);
                }
                if ("application/vobsub".equals(m5397)) {
                    return new Object();
                }
                if ("application/x-xsub".equals(m5397)) {
                    return new hv1(i3);
                }
                if ("application/dvbsubs".equals(m5397)) {
                    return new qd0();
                }
            }
            return new Object();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x02d2, code lost:
    
        i.jk.m6316("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:?, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0378 A[LOOP:6: B:116:0x034d->B:128:0x0378, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0388 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04be  */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final zc3 m3768(Context context, gu guVar) {
        zc3 zc3Var;
        String str;
        y62 y62Var;
        Executor executor;
        String str2;
        we0 we0Var;
        nk2 nk2Var;
        x62 x62Var;
        nk2 nk2Var2;
        rr rrVar;
        boolean z;
        context.getClass();
        rr rrVar2 = new rr(guVar.f6319);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        id2 id2Var = (id2) rrVar2.f13004;
        id2Var.getClass();
        fc2 fc2Var = guVar.f6312;
        boolean z2 = context.getResources().getBoolean(com.turbr00t.idm.R.bool.workmanager_test_configuration);
        fc2Var.getClass();
        if (z2) {
            y62Var = new y62(applicationContext, null);
            y62Var.f16605 = true;
        } else {
            if (cj2.m3980("androidx.work.workdb")) {
                zc3Var = null;
                str = "Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder";
                jk.m6316(str);
                return zc3Var;
            }
            y62 y62Var2 = new y62(applicationContext, "androidx.work.workdb");
            y62Var2.f16608 = new le1(applicationContext, 26);
            y62Var = y62Var2;
        }
        y62Var.f16603 = id2Var;
        xq xqVar = new xq(fc2Var);
        ArrayList arrayList = y62Var.f16604;
        arrayList.add(xqVar);
        y62Var.m10051(zl1.f17404);
        y62Var.m10051(new l52(applicationContext, 2, 3));
        y62Var.m10051(zl1.f17401);
        y62Var.m10051(zl1.f17402);
        y62Var.m10051(new l52(applicationContext, 5, 6));
        y62Var.m10051(zl1.f17396);
        y62Var.m10051(zl1.f17397);
        y62Var.m10051(zl1.f17395);
        y62Var.m10051(new l52(applicationContext));
        y62Var.m10051(new l52(applicationContext, 10, 11));
        y62Var.m10051(zl1.f17400);
        y62Var.m10051(zl1.f17398);
        y62Var.m10051(zl1.f17399);
        y62Var.m10051(zl1.f17403);
        y62Var.m10051(new l52(applicationContext, 21, 22));
        y62Var.f16600 = false;
        y62Var.f16593 = true;
        y62Var.f16594 = true;
        Executor executor2 = y62Var.f16603;
        Executor executor3 = y62Var.f16607;
        if (executor2 == null) {
            if (executor3 == null) {
                x8 x8Var = y8.f16626;
                y62Var.f16607 = x8Var;
                y62Var.f16603 = x8Var;
            } else {
                y62Var.f16603 = executor3;
            }
        } else if (executor3 == null) {
            y62Var.f16607 = executor2;
        }
        LinkedHashSet linkedHashSet = y62Var.f16597;
        linkedHashSet.getClass();
        LinkedHashSet linkedHashSet2 = y62Var.f16596;
        linkedHashSet2.getClass();
        if (!linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (linkedHashSet2.contains(Integer.valueOf(intValue))) {
                    jk.m6317(f30.m5276(intValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                    return null;
                }
            }
        }
        mk2 mk2Var = y62Var.f16608;
        if (mk2Var == null) {
            mk2Var = new hq(27);
        }
        mk2 mk2Var2 = mk2Var;
        if (y62Var.f16598 <= 0) {
            boolean z3 = y62Var.f16605;
            z62 z62Var = y62Var.f16606;
            z62Var.getClass();
            Context context2 = y62Var.f16609;
            context2.getClass();
            if (z62Var == z62.f17162) {
                Object systemService = context2.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                z62Var = (activityManager == null || activityManager.isLowRamDevice()) ? z62.f17163 : z62.f17165;
            }
            z62 z62Var2 = z62Var;
            Executor executor4 = y62Var.f16603;
            if (executor4 != null && (executor = y62Var.f16607) != null) {
                x00 x00Var = new x00(context2, y62Var.f16611, mk2Var2, y62Var.f16599, arrayList, z3, z62Var2, executor4, executor, null, y62Var.f16600, y62Var.f16593, linkedHashSet2, null, null, null, y62Var.f16602, y62Var.f16601, y62Var.f16594, null, null);
                x00Var.f15966 = y62Var.f16595;
                Class m5602 = gi.m5602(y62Var.f16610);
                Package r5 = m5602.getPackage();
                if (r5 == null || (str2 = r5.getName()) == null) {
                    str2 = "";
                }
                String canonicalName = m5602.getCanonicalName();
                canonicalName.getClass();
                if (str2.length() != 0) {
                    canonicalName = canonicalName.substring(str2.length() + 1);
                }
                String replace = canonicalName.replace('.', '_');
                replace.getClass();
                String concat = replace.concat("_Impl");
                try {
                    Class<?> cls = Class.forName(str2.length() == 0 ? concat : str2 + '.' + concat, true, m5602.getClassLoader());
                    cls.getClass();
                    a72 a72Var = (a72) cls.getDeclaredConstructor(null).newInstance(null);
                    a72Var.getClass();
                    a72Var.f2589 = x00Var.f15966;
                    try {
                        we0Var = a72Var.mo2608();
                        we0Var.getClass();
                    } catch (dq1 unused) {
                        we0Var = null;
                    }
                    if (we0Var == null) {
                        new x62(x00Var, new lx(a72Var, 4));
                        throw null;
                    }
                    a72Var.f2587 = new x62(x00Var, we0Var);
                    a72Var.f2585 = a72Var.mo2609();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Set mo2611 = a72Var.mo2611();
                    int size = mo2611.size();
                    boolean[] zArr = new boolean[size];
                    Iterator it2 = mo2611.iterator();
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        List list = x00Var.f15968;
                        int i2 = -1;
                        if (hasNext) {
                            KClass kClass = (KClass) it2.next();
                            int size2 = list.size() - 1;
                            if (size2 >= 0) {
                                while (true) {
                                    int i3 = size2 - 1;
                                    if (kClass.isInstance(list.get(size2))) {
                                        zArr[size2] = true;
                                        i2 = size2;
                                        break;
                                    }
                                    if (i3 < 0) {
                                        break;
                                    }
                                    size2 = i3;
                                }
                            }
                            if (i2 < 0) {
                                c53.m3923(kClass.getQualifiedName(), "A required auto migration spec (", ") is missing in the database configuration.");
                                return null;
                            }
                            linkedHashMap.put(kClass, list.get(i2));
                        } else {
                            int size3 = list.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i4 = size3 - 1;
                                    if (size3 >= size || !zArr[size3]) {
                                        break;
                                    }
                                    if (i4 < 0) {
                                        break;
                                    }
                                    size3 = i4;
                                }
                            }
                            for (yl1 yl1Var : a72Var.mo2612(linkedHashMap)) {
                                int i5 = yl1Var.f16827;
                                int i6 = yl1Var.f16826;
                                jz jzVar = x00Var.f15975;
                                LinkedHashMap linkedHashMap2 = jzVar.f8051;
                                if (linkedHashMap2.containsKey(Integer.valueOf(i5))) {
                                    Map map = (Map) linkedHashMap2.get(Integer.valueOf(i5));
                                    if (map == null) {
                                        map = yf0.f16742;
                                    }
                                    z = map.containsKey(Integer.valueOf(i6));
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    jzVar.m6381(yl1Var);
                                }
                            }
                            LinkedHashMap mo2610 = a72Var.mo2610();
                            boolean[] zArr2 = new boolean[mo2610.size()];
                            Iterator it3 = mo2610.entrySet().iterator();
                            while (true) {
                                boolean hasNext2 = it3.hasNext();
                                List list2 = x00Var.f15967;
                                if (hasNext2) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    KClass kClass2 = (KClass) entry.getKey();
                                    for (KClass kClass3 : (List) entry.getValue()) {
                                        int size4 = list2.size() - 1;
                                        if (size4 >= 0) {
                                            while (true) {
                                                int i7 = size4 - 1;
                                                if (kClass3.isInstance(list2.get(size4))) {
                                                    zArr2[size4] = true;
                                                    break;
                                                }
                                                if (i7 < 0) {
                                                    break;
                                                }
                                                size4 = i7;
                                            }
                                            if (size4 >= 0) {
                                                throw new IllegalArgumentException(("A required type converter (" + kClass3.getQualifiedName() + ") for " + kClass2.getQualifiedName() + " is missing in the database configuration.").toString());
                                            }
                                            Object obj = list2.get(size4);
                                            kClass3.getClass();
                                            obj.getClass();
                                            a72Var.f2588.put(kClass3, obj);
                                        }
                                        size4 = -1;
                                        if (size4 >= 0) {
                                        }
                                    }
                                } else {
                                    int size5 = list2.size() - 1;
                                    if (size5 >= 0) {
                                        while (true) {
                                            int i8 = size5 - 1;
                                            if (!zArr2[size5]) {
                                                jw0.m6366(list2.get(size5), "Unexpected type converter ", ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                                return null;
                                            }
                                            if (i8 < 0) {
                                                break;
                                            }
                                            size5 = i8;
                                        }
                                    }
                                    a72Var.f2592 = x00Var.f15979;
                                    a72Var.f2594 = new z7(x00Var.f15976);
                                    Executor executor5 = a72Var.f2592;
                                    if (executor5 == null) {
                                        y21.m10008("internalQueryExecutor");
                                        throw null;
                                    }
                                    zw m8500 = qe3.m8500(y21.m10019(m3764(executor5), gi.m5588()));
                                    a72Var.f2593 = m8500;
                                    kx kxVar = m8500.f17500;
                                    z7 z7Var = a72Var.f2594;
                                    if (z7Var == null) {
                                        y21.m10008("internalTransactionExecutor");
                                        throw null;
                                    }
                                    kxVar.mo5989(m3764(z7Var));
                                    a72Var.f2590 = x00Var.f15974;
                                    x62 x62Var2 = a72Var.f2587;
                                    if (x62Var2 == null) {
                                        y21.m10008("connectionManager");
                                        throw null;
                                    }
                                    nk2 m9894 = x62Var2.m9894();
                                    if (m9894 != null) {
                                        nk2Var = m9894;
                                        while (!(nk2Var instanceof cx1)) {
                                            if (nk2Var instanceof t20) {
                                                nk2Var = ((t20) nk2Var).getDelegate();
                                            }
                                        }
                                        x62Var = a72Var.f2587;
                                        if (x62Var != null) {
                                            y21.m10008("connectionManager");
                                            throw null;
                                        }
                                        nk2 m98942 = x62Var.m9894();
                                        if (m98942 != null) {
                                            while (!(m98942 instanceof cc)) {
                                                if (m98942 instanceof t20) {
                                                    m98942 = ((t20) m98942).getDelegate();
                                                }
                                            }
                                            nk2Var2 = m98942;
                                            WorkDatabase workDatabase = (WorkDatabase) a72Var;
                                            Context applicationContext2 = context.getApplicationContext();
                                            applicationContext2.getClass();
                                            rr rrVar3 = new rr(applicationContext2, rrVar2);
                                            my1 my1Var = new my1(context.getApplicationContext(), guVar, rrVar2, workDatabase);
                                            int i9 = ad3.f2676;
                                            da1 m8490 = qe3.m8490();
                                            int i10 = wb2.f15696;
                                            jl2 jl2Var = new jl2(context, workDatabase, guVar);
                                            HashMap hashMap = ft1.f5771;
                                            PackageManager packageManager = context.getPackageManager();
                                            packageManager.getClass();
                                            ft1.m5444(packageManager, new ComponentName(context, (Class<?>) SystemJobService.class), true, et1.f5206);
                                            qb1.m8390().getClass();
                                            m8490.add(jl2Var);
                                            if (guVar.f6307) {
                                                rrVar = rrVar3;
                                            } else {
                                                js0 js0Var = new js0(context, guVar, rrVar3, my1Var, new fd1(my1Var, rrVar2), rrVar2);
                                                rrVar = rrVar3;
                                                rrVar2 = rrVar2;
                                                m8490.add(js0Var);
                                            }
                                            return new zc3(context.getApplicationContext(), guVar, rrVar2, workDatabase, qe3.m8497(m8490), my1Var, rrVar);
                                        }
                                        nk2Var2 = null;
                                        WorkDatabase workDatabase2 = (WorkDatabase) a72Var;
                                        Context applicationContext22 = context.getApplicationContext();
                                        applicationContext22.getClass();
                                        rr rrVar32 = new rr(applicationContext22, rrVar2);
                                        my1 my1Var2 = new my1(context.getApplicationContext(), guVar, rrVar2, workDatabase2);
                                        int i92 = ad3.f2676;
                                        da1 m84902 = qe3.m8490();
                                        int i102 = wb2.f15696;
                                        jl2 jl2Var2 = new jl2(context, workDatabase2, guVar);
                                        HashMap hashMap2 = ft1.f5771;
                                        PackageManager packageManager2 = context.getPackageManager();
                                        packageManager2.getClass();
                                        ft1.m5444(packageManager2, new ComponentName(context, (Class<?>) SystemJobService.class), true, et1.f5206);
                                        qb1.m8390().getClass();
                                        m84902.add(jl2Var2);
                                        if (guVar.f6307) {
                                        }
                                        return new zc3(context.getApplicationContext(), guVar, rrVar2, workDatabase2, qe3.m8497(m84902), my1Var2, rrVar);
                                    }
                                    nk2Var = null;
                                    x62Var = a72Var.f2587;
                                    if (x62Var != null) {
                                    }
                                }
                            }
                        }
                    }
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException("Cannot find implementation for " + m5602.getCanonicalName() + ". " + concat + " does not exist. Is Room annotation processor correctly configured?", e);
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException("Cannot access the constructor " + m5602.getCanonicalName(), e2);
                } catch (InstantiationException e3) {
                    throw new RuntimeException("Failed to create an instance of " + m5602.getCanonicalName(), e3);
                }
            }
        } else if (y62Var.f16611 == null) {
            str = "Cannot create auto-closing database for an in-memory database.";
            zc3Var = null;
            jk.m6316(str);
            return zc3Var;
        }
        zc3Var = null;
        str = "Required value was null.";
        jk.m6316(str);
        return zc3Var;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final boolean m3769(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static Set m3770(Object obj) {
        Set singleton = Collections.singleton(obj);
        singleton.getClass();
        return singleton;
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static BigDecimal m3771(char[] cArr, int i2, int i3, int i4, int i5) {
        if (i3 <= i5) {
            return i3 == 0 ? BigDecimal.ZERO : new BigDecimal(cArr, i2, i3).scaleByPowerOfTen(i4);
        }
        int i6 = i3 / 2;
        return m3771(cArr, i2, i6, (i4 + i3) - i6, i5).add(m3771(cArr, i2 + i6, i3 - i6, i4, i5));
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static LinkedHashSet m3772(Set set, Collection collection) {
        set.getClass();
        collection.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(kh1.m6547(set.size() + collection.size()));
        linkedHashSet.addAll(set);
        lr.m6826(collection, linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static boolean m3773(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static LinkedHashSet m3774(Set set, Object obj) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(kh1.m6547(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static void m3775(Context context, ArrayList arrayList) {
        if (arrayList.size() != 0) {
            MediaScannerConnection.scanFile(context, (String[]) arrayList.toArray(new String[0]), null, null);
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static boolean m3776(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static BigDecimal m3777(char[] cArr, int i2, int i3) {
        int i4;
        BigDecimal m3771;
        int i5 = i2;
        int i6 = -1;
        int i7 = -1;
        int i8 = 0;
        boolean z = false;
        boolean z2 = false;
        int i9 = 0;
        boolean z3 = false;
        for (int i10 = 0; i10 < i5; i10++) {
            char c = cArr[i10];
            if (c != '+') {
                if (c == 'E' || c == 'e') {
                    if (i6 >= 0) {
                        throw new NumberFormatException("Multiple exponent markers");
                    }
                    i6 = i10;
                } else if (c != '-') {
                    if (c == '.') {
                        if (i7 >= 0) {
                            throw new NumberFormatException("Multiple decimal points");
                        }
                        i7 = i10;
                    } else if (i7 >= 0 && i6 == -1) {
                        i8++;
                    }
                } else if (i6 >= 0) {
                    if (z2) {
                        throw new NumberFormatException("Multiple signs in exponent");
                    }
                    z2 = true;
                } else {
                    if (z) {
                        throw new NumberFormatException("Multiple signs in number");
                    }
                    i9 = i10 + 1;
                    z = true;
                    z3 = true;
                }
            } else if (i6 >= 0) {
                if (z2) {
                    throw new NumberFormatException("Multiple signs in exponent");
                }
                z2 = true;
            } else {
                if (z) {
                    throw new NumberFormatException("Multiple signs in number");
                }
                i9 = i10 + 1;
                z = true;
            }
        }
        if (i6 >= 0) {
            i4 = Integer.parseInt(new String(cArr, i6 + 1, (i5 - i6) - 1));
            long j = i4;
            long j2 = i8 - j;
            if (j2 > 2147483647L || j2 < -2147483648L) {
                throw new NumberFormatException("Scale out of range: " + j2 + " while adjusting scale " + i8 + " to exponent " + j);
            }
            i8 = (int) j2;
            i5 = i6;
        } else {
            i4 = 0;
        }
        if (i7 >= 0) {
            int i11 = (i5 - i7) - 1;
            m3771 = m3771(cArr, i9, i7 - i9, i4, i3).add(m3771(cArr, i7 + 1, i11, i4 - i11, i3));
        } else {
            m3771 = m3771(cArr, i9, i5 - i9, i4, i3);
        }
        if (i8 != 0) {
            m3771 = m3771.setScale(i8);
        }
        return z3 ? m3771.negate() : m3771;
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static float m3778(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return pe0.m8181(edgeEffect, f, f2);
        }
        oe0.m7653(edgeEffect, f, f2);
        return f;
    }

    /* renamed from: ۥۡ۬ۗ */
    public abstract Typeface mo3555(Context context, xn0[] xn0VarArr, int i2);

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Typeface mo3779(Context context, List list, int i2) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Typeface mo3780(Context context, Resources resources, int i2, String str, int i3) {
        File m8508 = qe3.m8508(context);
        Typeface typeface = null;
        if (m8508 != null) {
            try {
                if (qe3.m8487(m8508, resources, i2)) {
                    typeface = Typeface.createFromFile(m8508.getPath());
                }
            } catch (RuntimeException unused) {
            } catch (Throwable th) {
                m8508.delete();
                throw th;
            }
            m8508.delete();
        }
        return typeface;
    }

    /* renamed from: ۦۖۜ */
    public abstract Typeface mo3556(Context context, un0 un0Var, Resources resources, int i2);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean mo3781() {
        return false;
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public abstract void mo3782();

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public abstract void mo3783();

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public void mo3784() {
    }
}
