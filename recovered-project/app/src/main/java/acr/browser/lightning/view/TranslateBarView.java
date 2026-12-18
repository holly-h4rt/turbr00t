package acr.browser.lightning.view;

import acr.browser.lightning.view.TranslateBarView;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.turbr00t.idm.R;
import i.a1;
import i.ab2;
import i.c4;
import i.ht2;
import i.i63;
import i.os;
import i.u53;
import i.z53;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TranslateBarView extends LinearLayout {
    private TextView action;
    private final Runnable autoHide;
    private long autoHideMs;
    private boolean autoHidePaused;
    private ImageView close;
    private final Handler handler;
    private View languages;
    private Listener listener;
    private TextView message;
    private ImageView more;
    private View sourceTab;
    private TextView sourceText;
    private ProgressBar targetProgress;
    private View targetTab;
    private TextView targetText;
    private ImageView translateIcon;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Listener {
        void onDismissed();

        void onMessageActionClicked();

        void onMoreClicked(View view);

        void onShowOriginalClicked();

        void onTargetLongClicked();

        void onTranslateClicked();
    }

    public TranslateBarView(Context context) {
        super(context);
        this.handler = new Handler(Looper.getMainLooper());
        this.autoHide = new ht2(this, 0);
        init();
    }

    public TranslateBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.handler = new Handler(Looper.getMainLooper());
        this.autoHide = new ht2(this, 0);
        init();
    }

    public TranslateBarView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.handler = new Handler(Looper.getMainLooper());
        this.autoHide = new ht2(this, 0);
        init();
    }

    public void dismiss() {
        Listener listener;
        boolean isShowing = isShowing();
        hide();
        if (!isShowing || (listener = this.listener) == null) {
            return;
        }
        listener.onDismissed();
    }

    private void init() {
        final int i2 = 0;
        setOrientation(0);
        final int i3 = 1;
        LayoutInflater.from(getContext()).inflate(R.layout.translate_bar, (ViewGroup) this, true);
        this.translateIcon = (ImageView) findViewById(R.id.translate_bar_icon);
        this.languages = findViewById(R.id.translate_bar_languages);
        this.sourceTab = findViewById(R.id.translate_bar_source);
        this.sourceText = (TextView) findViewById(R.id.translate_bar_source_text);
        this.targetTab = findViewById(R.id.translate_bar_target);
        this.targetText = (TextView) findViewById(R.id.translate_bar_target_text);
        this.targetProgress = (ProgressBar) findViewById(R.id.translate_bar_progress);
        this.message = (TextView) findViewById(R.id.translate_bar_message);
        this.action = (TextView) findViewById(R.id.translate_bar_action);
        this.more = (ImageView) findViewById(R.id.translate_bar_more);
        this.close = (ImageView) findViewById(R.id.translate_bar_close);
        this.sourceTab.setOnClickListener(new View.OnClickListener(this) { // from class: i.it2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ TranslateBarView f7423;

            {
                this.f7423 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                TranslateBarView translateBarView = this.f7423;
                if (i4 == 0) {
                    translateBarView.lambda$init$0(view);
                    return;
                }
                if (i4 == 1) {
                    translateBarView.lambda$init$1(view);
                    return;
                }
                if (i4 == 2) {
                    translateBarView.lambda$init$4(view);
                } else if (i4 != 3) {
                    translateBarView.lambda$init$6(view);
                } else {
                    translateBarView.lambda$init$5(view);
                }
            }
        });
        this.targetTab.setOnClickListener(new View.OnClickListener(this) { // from class: i.it2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ TranslateBarView f7423;

            {
                this.f7423 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                TranslateBarView translateBarView = this.f7423;
                if (i4 == 0) {
                    translateBarView.lambda$init$0(view);
                    return;
                }
                if (i4 == 1) {
                    translateBarView.lambda$init$1(view);
                    return;
                }
                if (i4 == 2) {
                    translateBarView.lambda$init$4(view);
                } else if (i4 != 3) {
                    translateBarView.lambda$init$6(view);
                } else {
                    translateBarView.lambda$init$5(view);
                }
            }
        });
        this.targetTab.setOnLongClickListener(new c4(this, 13));
        i63.m6025(this.targetTab, a1.f2481, getContext().getString(R.string.translate_bar_choose_language), new ab2(19));
        final int i4 = 2;
        this.more.setOnClickListener(new View.OnClickListener(this) { // from class: i.it2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ TranslateBarView f7423;

            {
                this.f7423 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                TranslateBarView translateBarView = this.f7423;
                if (i42 == 0) {
                    translateBarView.lambda$init$0(view);
                    return;
                }
                if (i42 == 1) {
                    translateBarView.lambda$init$1(view);
                    return;
                }
                if (i42 == 2) {
                    translateBarView.lambda$init$4(view);
                } else if (i42 != 3) {
                    translateBarView.lambda$init$6(view);
                } else {
                    translateBarView.lambda$init$5(view);
                }
            }
        });
        final int i5 = 3;
        this.action.setOnClickListener(new View.OnClickListener(this) { // from class: i.it2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ TranslateBarView f7423;

            {
                this.f7423 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i5;
                TranslateBarView translateBarView = this.f7423;
                if (i42 == 0) {
                    translateBarView.lambda$init$0(view);
                    return;
                }
                if (i42 == 1) {
                    translateBarView.lambda$init$1(view);
                    return;
                }
                if (i42 == 2) {
                    translateBarView.lambda$init$4(view);
                } else if (i42 != 3) {
                    translateBarView.lambda$init$6(view);
                } else {
                    translateBarView.lambda$init$5(view);
                }
            }
        });
        final int i6 = 4;
        this.close.setOnClickListener(new View.OnClickListener(this) { // from class: i.it2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ TranslateBarView f7423;

            {
                this.f7423 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i6;
                TranslateBarView translateBarView = this.f7423;
                if (i42 == 0) {
                    translateBarView.lambda$init$0(view);
                    return;
                }
                if (i42 == 1) {
                    translateBarView.lambda$init$1(view);
                    return;
                }
                if (i42 == 2) {
                    translateBarView.lambda$init$4(view);
                } else if (i42 != 3) {
                    translateBarView.lambda$init$6(view);
                } else {
                    translateBarView.lambda$init$5(view);
                }
            }
        });
    }

    public /* synthetic */ void lambda$init$0(View view) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.onShowOriginalClicked();
        }
    }

    public /* synthetic */ void lambda$init$1(View view) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.onTranslateClicked();
        }
    }

    public /* synthetic */ boolean lambda$init$2(View view) {
        Listener listener = this.listener;
        if (listener == null) {
            return false;
        }
        listener.onTargetLongClicked();
        return true;
    }

    public /* synthetic */ void lambda$init$4(View view) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.onMoreClicked(view);
        }
    }

    public /* synthetic */ void lambda$init$5(View view) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.onMessageActionClicked();
        }
    }

    public /* synthetic */ void lambda$init$6(View view) {
        dismiss();
    }

    private void scheduleAutoHide() {
        this.handler.removeCallbacks(this.autoHide);
        if (this.autoHideMs <= 0 || this.autoHidePaused || !isShowing()) {
            return;
        }
        this.handler.postDelayed(this.autoHide, this.autoHideMs);
    }

    private static RippleDrawable setRippleColor(View view, ColorStateList colorStateList) {
        Drawable background = view.getBackground();
        if (!(background instanceof RippleDrawable)) {
            return null;
        }
        RippleDrawable rippleDrawable = (RippleDrawable) background.mutate();
        rippleDrawable.setColor(colorStateList);
        return rippleDrawable;
    }

    private static void setTabSelected(View view, TextView textView, boolean z) {
        view.setSelected(z);
        textView.setTypeface(Typeface.create(textView.getTypeface(), z ? 1 : 0));
        textView.setAlpha(z ? 1.0f : 0.78f);
    }

    private void show(long j) {
        this.autoHideMs = j;
        setVisibility(0);
        scheduleAutoHide();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.handler.removeCallbacks(this.autoHide);
        } else if (actionMasked == 1 || actionMasked == 3) {
            scheduleAutoHide();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void hide() {
        this.handler.removeCallbacks(this.autoHide);
        this.autoHidePaused = false;
        setVisibility(8);
    }

    public boolean isShowing() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.handler.removeCallbacks(this.autoHide);
        super.onDetachedFromWindow();
    }

    public void pauseAutoHide() {
        this.autoHidePaused = true;
        this.handler.removeCallbacks(this.autoHide);
    }

    public void resumeAutoHide() {
        this.autoHidePaused = false;
        scheduleAutoHide();
    }

    public void setColors(BrowserPanelColors browserPanelColors) {
        ColorStateList valueOf = ColorStateList.valueOf(browserPanelColors.background);
        u53 u53Var = i63.f7043;
        z53.m10325(this, valueOf);
        this.sourceText.setTextColor(browserPanelColors.title);
        this.targetText.setTextColor(browserPanelColors.title);
        this.message.setTextColor(browserPanelColors.content);
        this.action.setTextColor(browserPanelColors.button);
        this.targetProgress.setIndeterminateTintList(ColorStateList.valueOf(browserPanelColors.widget));
        ImageView[] imageViewArr = {this.translateIcon, this.more, this.close};
        for (int i2 = 0; i2 < 3; i2++) {
            imageViewArr[i2].setColorFilter(browserPanelColors.content);
        }
        ColorStateList valueOf2 = ColorStateList.valueOf(browserPanelColors.ripple);
        View[] viewArr = {this.action, this.more, this.close};
        for (int i3 = 0; i3 < 3; i3++) {
            setRippleColor(viewArr[i3], valueOf2);
        }
        View[] viewArr2 = {this.sourceTab, this.targetTab};
        for (int i4 = 0; i4 < 2; i4++) {
            RippleDrawable rippleColor = setRippleColor(viewArr2[i4], valueOf2);
            if (rippleColor != null && rippleColor.getNumberOfLayers() > 0) {
                rippleColor.getDrawable(0).setTint(os.m7749(browserPanelColors.widget, 255));
            }
        }
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    public void showLanguages(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2, long j) {
        this.languages.setVisibility(0);
        this.more.setVisibility(0);
        this.message.setVisibility(8);
        this.action.setVisibility(8);
        this.sourceText.setText(charSequence);
        this.targetText.setText(charSequence2);
        boolean z3 = z || z2;
        setTabSelected(this.sourceTab, this.sourceText, !z3);
        setTabSelected(this.targetTab, this.targetText, z3);
        this.targetProgress.setVisibility(z2 ? 0 : 8);
        this.sourceTab.setContentDescription(getContext().getString(R.string.show_original) + ", " + ((Object) charSequence));
        this.targetTab.setContentDescription(getContext().getString(R.string.translate_bar_translate_to, charSequence2));
        if (z2) {
            j = 0;
        }
        show(j);
    }

    public void showMessage(CharSequence charSequence, CharSequence charSequence2, boolean z, long j) {
        this.languages.setVisibility(8);
        this.more.setVisibility(z ? 0 : 8);
        this.message.setVisibility(0);
        this.action.setVisibility(0);
        this.message.setText(charSequence);
        this.action.setText(charSequence2);
        show(j);
    }

    public void stayOpen() {
        this.autoHideMs = 0L;
        this.handler.removeCallbacks(this.autoHide);
    }
}
