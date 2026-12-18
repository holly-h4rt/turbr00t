package acr.browser.lightning.view;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.turbr00t.idm.R;
import i.d43;
import i.h3;
import i.qy0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SnackView extends LinearLayout {
    private TextView action;
    private final Set<View> additionalViews;
    private volatile boolean initialized;
    private final Handler mHandler;
    private TextView title;
    private VisibilityCallback visibilityCallback;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface VisibilityCallback {
        void onVisibility(SnackView snackView, int i2);
    }

    public SnackView(Context context) {
        super(context);
        this.initialized = false;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.additionalViews = new HashSet();
    }

    public SnackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.initialized = false;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.additionalViews = new HashSet();
    }

    public SnackView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.initialized = false;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.additionalViews = new HashSet();
    }

    public SnackView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.initialized = false;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.additionalViews = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$0(int i2, Runnable runnable, View view) {
        this.mHandler.removeCallbacksAndMessages(null);
        setVisibility(this, i2);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$1(int i2) {
        setVisibility(this, i2);
    }

    private boolean setVisibility(View view, int i2) {
        if (view == null || view.getVisibility() == i2) {
            return false;
        }
        view.setVisibility(i2);
        Iterator<View> it = this.additionalViews.iterator();
        while (it.hasNext()) {
            it.next().setVisibility(i2);
        }
        return true;
    }

    private void setupSnackView() {
        try {
            if (this.initialized) {
                return;
            }
            this.title = (TextView) findViewById(R.id.title);
            this.action = (TextView) findViewById(R.id.action);
            this.initialized = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void addAdditionalView(View view) {
        if (view != null) {
            this.additionalViews.add(view);
        }
    }

    public void destroy() {
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public void hide() {
        hide(4);
    }

    public void hide(int i2) {
        this.mHandler.removeCallbacksAndMessages(null);
        setVisibility(this, i2);
    }

    public boolean isShowing() {
        return getVisibility() == 0;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setupSnackView();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        VisibilityCallback visibilityCallback = this.visibilityCallback;
        if (visibilityCallback != null) {
            visibilityCallback.onVisibility(this, i2);
        }
    }

    public void setVisibilityCallback(VisibilityCallback visibilityCallback) {
        this.visibilityCallback = visibilityCallback;
    }

    public void show(CharSequence charSequence, CharSequence charSequence2, Runnable runnable, int i2) {
        show(charSequence, charSequence2, runnable, i2, 4);
    }

    public void show(CharSequence charSequence, CharSequence charSequence2, Runnable runnable, int i2, int i3) {
        show(charSequence, charSequence2, runnable, i2, i3, getContext().getResources().getColor(R.color.snackview_bg_color));
    }

    public void show(CharSequence charSequence, CharSequence charSequence2, Runnable runnable, int i2, int i3, int i4) {
        setupSnackView();
        try {
            if (getBackground() != null) {
                getBackground().setColorFilter(i4, PorterDuff.Mode.SRC_IN);
            }
        } catch (Throwable unused) {
        }
        this.title.setText(charSequence);
        if (TextUtils.isEmpty(charSequence2) || runnable == null) {
            this.title.setGravity(17);
            this.action.setText((CharSequence) null);
            this.action.setOnClickListener(null);
        } else {
            this.title.setGravity(0);
            this.action.setText(charSequence2);
            this.action.setOnClickListener(new qy0(this, i3, runnable, 2));
        }
        this.mHandler.removeCallbacksAndMessages(null);
        setVisibility(this, 0);
        this.mHandler.postDelayed(new h3(i3, 8, this), Math.max(i2, 1000));
    }

    public void showFailure(CharSequence charSequence, int i2) {
        show(charSequence, null, null, i2, 4, d43.m4483(getContext()));
    }

    public void showSuccess(CharSequence charSequence, int i2) {
        show(charSequence, null, null, i2, 4, d43.m4485(getContext()));
    }
}
