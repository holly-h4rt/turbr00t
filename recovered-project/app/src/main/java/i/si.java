package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.view.LightningView;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.ImageView;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import java.io.BufferedOutputStream;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class si implements y2, li1, ig0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f13480;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f13481;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f13482;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13483 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f13484;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f13485;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f13486;

    public /* synthetic */ si(int i2, BrowserActivity browserActivity, LightningView lightningView, DialogInterface dialogInterface, ImageView imageView, AtomicReference atomicReference) {
        this.f13484 = browserActivity;
        this.f13486 = i2;
        this.f13485 = dialogInterface;
        this.f13480 = atomicReference;
        this.f13481 = imageView;
        this.f13482 = lightningView;
    }

    public /* synthetic */ si(int i2, ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter, DialogInterface dialogInterface, ImageView imageView, MenuStripInfo menuStripInfo, AtomicReference atomicReference) {
        this.f13484 = shortcutAdapter;
        this.f13485 = dialogInterface;
        this.f13486 = i2;
        this.f13482 = menuStripInfo;
        this.f13480 = atomicReference;
        this.f13481 = imageView;
    }

    public /* synthetic */ si(BrowserActivity browserActivity, MaterialBetterSpinner materialBetterSpinner, MaterialBetterSpinner materialBetterSpinner2, MaterialBetterSpinner materialBetterSpinner3, int i2, String str) {
        this.f13484 = browserActivity;
        this.f13485 = materialBetterSpinner;
        this.f13480 = materialBetterSpinner2;
        this.f13481 = materialBetterSpinner3;
        this.f13486 = i2;
        this.f13482 = str;
    }

    public /* synthetic */ si(mg0 mg0Var, RandomAccessFile randomAccessFile, hg0 hg0Var, int[][] iArr, int i2, BufferedOutputStream bufferedOutputStream, int[] iArr2) {
        this.f13484 = randomAccessFile;
        this.f13485 = hg0Var;
        this.f13480 = iArr;
        this.f13486 = i2;
        this.f13481 = bufferedOutputStream;
        this.f13482 = iArr2;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        boolean lambda$addPageToHomeScreen$123;
        boolean lambda$showSelectionDialog$17;
        int i4 = this.f13483;
        Object obj = this.f13481;
        Object obj2 = this.f13480;
        Object obj3 = this.f13482;
        Object obj4 = this.f13485;
        Object obj5 = this.f13484;
        if (i4 != 0) {
            lambda$showSelectionDialog$17 = ((ShortcutMenuStripSettingsActivity.ShortcutAdapter) obj5).lambda$showSelectionDialog$17((DialogInterface) obj4, this.f13486, (MenuStripInfo) obj3, (AtomicReference) obj2, (ImageView) obj, i2, i3, intent);
            return lambda$showSelectionDialog$17;
        }
        lambda$addPageToHomeScreen$123 = ((BrowserActivity) obj5).lambda$addPageToHomeScreen$123(this.f13486, (DialogInterface) obj4, (AtomicReference) obj2, (ImageView) obj, (LightningView) obj3, i2, i3, intent);
        return lambda$addPageToHomeScreen$123;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ((BrowserActivity) this.f13484).lambda$openSearchEngineDialog$84((MaterialBetterSpinner) this.f13485, (MaterialBetterSpinner) this.f13480, (MaterialBetterSpinner) this.f13481, this.f13486, (String) this.f13482, mi1Var, m30Var);
    }

    @Override // i.ig0
    /* renamed from: ۦۖ۬ */
    public void mo3962(cp1 cp1Var) {
        int[][] iArr;
        char c;
        int m6766;
        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f13484;
        hg0 hg0Var = (hg0) this.f13485;
        int[][] iArr2 = (int[][]) this.f13480;
        BufferedOutputStream bufferedOutputStream = (BufferedOutputStream) this.f13481;
        int[] iArr3 = (int[]) this.f13482;
        if (cp1Var.mo3575()) {
            return;
        }
        mg0.m7245(randomAccessFile, cp1Var.m4041(), new z80(cp1Var, 11));
        int[][] mo3577 = cp1Var.mo3577();
        int length = mo3577.length;
        int i2 = 0;
        while (i2 < length) {
            int[] iArr4 = mo3577[i2];
            int i3 = hg0Var.f6635 + 1;
            int length2 = iArr4.length;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i4 >= length2) {
                    iArr = mo3577;
                    c = 0;
                    break;
                }
                int i6 = iArr4[i4];
                c = 0;
                lg0 lg0Var = hg0Var.f6639;
                if (lg0Var == null) {
                    iArr = mo3577;
                    m6766 = 0;
                } else {
                    iArr = mo3577;
                    m6766 = lg0Var.m6766((i6 % hg0Var.f6638) + hg0Var.f6637);
                }
                if (m6766 < i3) {
                    if (m6766 == 1) {
                        i5 = i6;
                        break;
                    } else {
                        i3 = m6766;
                        i5 = i6;
                    }
                }
                i4++;
                mo3577 = iArr;
            }
            int[] iArr5 = iArr2[c];
            int i7 = this.f13486 & i5;
            iArr5[i7] = iArr5[i7] + 1;
            mg0.m7242(bufferedOutputStream, i5);
            mg0.m7242(bufferedOutputStream, iArr3[c]);
            i2++;
            mo3577 = iArr;
        }
        iArr3[0] = iArr3[0] + 1;
        cp1Var.f3819 = null;
    }
}
