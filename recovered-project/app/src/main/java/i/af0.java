package i;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class af0 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static volatile af0 f2696;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final Object f2697 = new Object();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ve0 f2698;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ze0 f2699;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Handler f2700;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final o10 f2701;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final hq f2702;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f2703;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ca f2704;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ReentrantReadWriteLock f2705;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public volatile int f2706;

    public af0(on0 on0Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f2705 = reentrantReadWriteLock;
        this.f2706 = 3;
        ze0 ze0Var = (ze0) on0Var.f15735;
        this.f2699 = ze0Var;
        int i2 = on0Var.f15736;
        this.f2703 = i2;
        this.f2701 = (o10) on0Var.f15737;
        this.f2700 = new Handler(Looper.getMainLooper());
        this.f2704 = new ca(0);
        this.f2702 = new hq(16);
        ve0 ve0Var = new ve0(this);
        this.f2698 = ve0Var;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.f2706 = 0;
            } catch (Throwable th) {
                this.f2705.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m3470() == 0) {
            try {
                ze0Var.mo7554(new ue0(ve0Var));
            } catch (Throwable th2) {
                m3469(th2);
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static af0 m3466() {
        af0 af0Var;
        synchronized (f2697) {
            af0Var = f2696;
            if (!(af0Var != null)) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return af0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e1, code lost:
    
        if (r11 != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e9, code lost:
    
        ((i.hg2) r5).m5829();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e7, code lost:
    
        if (r11 == false) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094 A[Catch: all -> 0x00b2, TryCatch #1 {all -> 0x00b2, blocks: (B:76:0x0055, B:78:0x0059, B:80:0x005d, B:82:0x006a, B:29:0x0083, B:31:0x008d, B:33:0x0090, B:35:0x0094, B:37:0x00a4, B:38:0x00a7), top: B:75:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v1, types: [i.ex2, java.lang.Object] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence m3467(CharSequence charSequence, int i2, int i3) {
        String str;
        CharSequence charSequence2;
        Throwable th;
        int i4;
        int i5;
        gw2[] gw2VarArr;
        boolean z = false;
        ex2 ex2Var = null;
        ex2Var = null;
        if (m3470() == 1) {
            if (i2 < 0) {
                str = "start cannot be negative";
            } else if (i3 >= 0) {
                lt2.m6872(i2 <= i3, "start should be <= than end");
                if (charSequence != null) {
                    lt2.m6872(i2 <= charSequence.length(), "start should be < than charSequence length");
                    lt2.m6872(i3 <= charSequence.length(), "end should be < than charSequence length");
                    if (charSequence.length() == 0 || i2 == i3) {
                        return charSequence;
                    }
                    t80 t80Var = this.f2698.f15205;
                    t80Var.getClass();
                    boolean z2 = charSequence instanceof hg2;
                    if (z2) {
                        ((hg2) charSequence).m5830();
                    }
                    try {
                        if (!z2) {
                            try {
                                if (!(charSequence instanceof Spannable)) {
                                    if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i2 - 1, i3 + 1, gw2.class) <= i3) {
                                        ?? obj = new Object();
                                        obj.f5260 = false;
                                        obj.f5261 = new SpannableString(charSequence);
                                        ex2Var = obj;
                                    }
                                    if (ex2Var != null && (gw2VarArr = (gw2[]) ex2Var.f5261.getSpans(i2, i3, gw2.class)) != null && gw2VarArr.length > 0) {
                                        for (gw2 gw2Var : gw2VarArr) {
                                            int spanStart = ex2Var.f5261.getSpanStart(gw2Var);
                                            int spanEnd = ex2Var.f5261.getSpanEnd(gw2Var);
                                            if (spanStart != i3) {
                                                ex2Var.removeSpan(gw2Var);
                                            }
                                            i2 = Math.min(spanStart, i2);
                                            i3 = Math.max(spanEnd, i3);
                                        }
                                    }
                                    i4 = i2;
                                    i5 = i3;
                                    if (i4 != i5 || i4 >= charSequence.length()) {
                                        charSequence2 = charSequence;
                                    } else {
                                        charSequence2 = charSequence;
                                        try {
                                            ex2 ex2Var2 = (ex2) t80Var.m9265(charSequence2, i4, i5, Integer.MAX_VALUE, false, new yy(ex2Var, (hq) t80Var.f13863, z));
                                            if (ex2Var2 != null) {
                                                Spannable spannable = ex2Var2.f5261;
                                                if (!z2) {
                                                    return spannable;
                                                }
                                                ((hg2) charSequence2).m5829();
                                                return spannable;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            th = th;
                                            if (!z2) {
                                            }
                                        }
                                    }
                                    return charSequence2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                charSequence2 = charSequence;
                                if (!z2) {
                                }
                            }
                        }
                        ex2Var = new ex2((Spannable) charSequence);
                        if (ex2Var != null) {
                            while (r5 < r2) {
                            }
                        }
                        i4 = i2;
                        i5 = i3;
                        if (i4 != i5) {
                        }
                        charSequence2 = charSequence;
                    } catch (Throwable th4) {
                        th = th4;
                        charSequence2 = charSequence;
                        th = th;
                        if (!z2) {
                            throw th;
                        }
                        ((hg2) charSequence2).m5829();
                        throw th;
                    }
                }
            } else {
                str = "end cannot be negative";
            }
            jk.m6316(str);
        } else {
            jk.m6318("Not initialized yet");
        }
        return null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m3468(xe0 xe0Var) {
        lt2.m6865(xe0Var, "initCallback cannot be null");
        this.f2705.writeLock().lock();
        try {
            if (this.f2706 == 1 || this.f2706 == 2) {
                this.f2700.post(new ye0(Arrays.asList(xe0Var), this.f2706, (Throwable) null));
            } else {
                this.f2704.add(xe0Var);
            }
        } finally {
            this.f2705.writeLock().unlock();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m3469(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f2705.writeLock().lock();
        try {
            this.f2706 = 2;
            arrayList.addAll(this.f2704);
            this.f2704.clear();
            this.f2705.writeLock().unlock();
            this.f2700.post(new ye0(arrayList, this.f2706, th));
        } catch (Throwable th2) {
            this.f2705.writeLock().unlock();
            throw th2;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m3470() {
        this.f2705.readLock().lock();
        try {
            return this.f2706;
        } finally {
            this.f2705.readLock().unlock();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3471() {
        if (this.f2703 != 1) {
            jk.m6318("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (m3470() != 1) {
            this.f2705.writeLock().lock();
            try {
                if (this.f2706 == 0) {
                    return;
                }
                this.f2706 = 0;
                this.f2705.writeLock().unlock();
                ve0 ve0Var = this.f2698;
                af0 af0Var = ve0Var.f15206;
                try {
                    af0Var.f2699.mo7554(new ue0(ve0Var));
                } catch (Throwable th) {
                    af0Var.m3469(th);
                }
            } finally {
                this.f2705.writeLock().unlock();
            }
        }
    }
}
