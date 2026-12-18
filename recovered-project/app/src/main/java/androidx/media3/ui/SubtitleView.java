package androidx.media3.ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import i.ab2;
import i.ak2;
import i.b23;
import i.qy;
import i.ry;
import i.wn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class SubtitleView extends FrameLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f1378;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f1379;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f1380;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public List f1381;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public wn f1382;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f1383;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f1384;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public ak2 f1385;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public View f1386;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1381 = Collections.EMPTY_LIST;
        this.f1382 = wn.f15838;
        this.f1384 = 0.0533f;
        this.f1383 = 0.08f;
        this.f1378 = true;
        this.f1379 = true;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, null);
        this.f1385 = canvasSubtitleOutput;
        this.f1386 = canvasSubtitleOutput;
        addView(canvasSubtitleOutput);
        this.f1380 = 1;
    }

    private List<ry> getCuesWithStylingPreferencesApplied() {
        if (this.f1378 && this.f1379) {
            return this.f1381;
        }
        ArrayList arrayList = new ArrayList(this.f1381.size());
        for (int i2 = 0; i2 < this.f1381.size(); i2++) {
            qy m8930 = ((ry) this.f1381.get(i2)).m8930();
            if (!this.f1378) {
                CharSequence charSequence = m8930.f12592;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        m8930.f12592 = SpannableString.valueOf(charSequence);
                        m8930.f12591 = null;
                    }
                    CharSequence charSequence2 = m8930.f12592;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        spannable.removeSpan(obj);
                    }
                }
            } else if (this.f1379) {
                arrayList.add(m8930.m8742());
            }
            b23.m3637(m8930);
            arrayList.add(m8930.m8742());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private wn getUserCaptionStyle() {
        CaptioningManager captioningManager;
        boolean isInEditMode = isInEditMode();
        wn wnVar = wn.f15838;
        if (isInEditMode || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return wnVar;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        return new wn(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
    }

    private <T extends View & ak2> void setView(T t) {
        removeView(this.f1386);
        View view = this.f1386;
        if (view instanceof WebViewSubtitleOutput) {
            ((WebViewSubtitleOutput) view).f1398.destroy();
        }
        this.f1386 = t;
        this.f1385 = t;
        addView(t);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f1379 = z;
        m2386();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f1378 = z;
        m2386();
    }

    public void setBottomPaddingFraction(float f) {
        this.f1383 = f;
        m2386();
    }

    public void setCues(List<ry> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f1381 = list;
        m2386();
    }

    public void setFractionalTextSize(float f) {
        this.f1384 = f;
        m2386();
    }

    public void setStyle(wn wnVar) {
        this.f1382 = wnVar;
        m2386();
    }

    public void setViewType(int i2) {
        KeyEvent.Callback canvasSubtitleOutput;
        if (this.f1380 != i2) {
            if (i2 == 1) {
                canvasSubtitleOutput = new CanvasSubtitleOutput(getContext(), null);
            } else {
                if (i2 != 2) {
                    ab2.m3402();
                    return;
                }
                canvasSubtitleOutput = new WebViewSubtitleOutput(getContext(), null);
            }
            setView(canvasSubtitleOutput);
            this.f1380 = i2;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2384() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2385() {
        setStyle(getUserCaptionStyle());
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2386() {
        this.f1385.mo2349(getCuesWithStylingPreferencesApplied(), this.f1382, this.f1384, this.f1383);
    }
}
