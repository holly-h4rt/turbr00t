package acr.browser.lightning.view;

import acr.browser.lightning.view.SearchActionView;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.ContextCompat;
import com.google.android.flexbox.FlexItem;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.rengwuxian.materialedittext.NonCustomColorImageView;
import com.rengwuxian.materialedittext.NonCustomColorTextView;
import com.turbr00t.idm.R;
import i.d43;
import i.fc3;
import i.i63;
import i.j3;
import i.rz0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchActionView extends LinearLayoutCompat {
    private Callback callback;
    private NonCustomColorTextView counter;
    private int disableColor;
    private volatile boolean initialized;
    private NonCustomColorImageView next;
    private NonCustomColorImageView previous;
    private MaterialEditText search;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Callback {
        boolean isToolbarBackgroundWhite();

        void onCollapse(SearchActionView searchActionView);

        void onExpand(SearchActionView searchActionView);

        void onNext(SearchActionView searchActionView, String str);

        void onPrevious(SearchActionView searchActionView, String str);

        void onQueryTextChange(SearchActionView searchActionView, String str);

        void onQueryTextSubmit(SearchActionView searchActionView, String str);
    }

    public SearchActionView(Context context) {
        super(context);
        this.initialized = false;
        this.disableColor = -7829368;
    }

    public SearchActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.initialized = false;
        this.disableColor = -7829368;
    }

    public SearchActionView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.initialized = false;
        this.disableColor = -7829368;
    }

    private void focusSearchAndShowKeyboard() {
        MaterialEditText materialEditText = this.search;
        if (materialEditText == null || !materialEditText.requestFocus()) {
            return;
        }
        showKeyboardWhenReady(materialEditText, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setupSearchView$0(TextView textView, int i2, KeyEvent keyEvent) {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onQueryTextSubmit(this, d43.m4429(this.search.getText()));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupSearchView$1(View view) {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onNext(this, d43.m4429(this.search.getText()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupSearchView$2(View view) {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onPrevious(this, d43.m4429(this.search.getText()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupSearchView$3(View view) {
        hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showKeyboardWhenReady$4(MaterialEditText materialEditText, int i2) {
        if (getVisibility() == 0 && materialEditText.isShown() && materialEditText.getWindowToken() != null && materialEditText.requestFocus()) {
            if (!materialEditText.hasWindowFocus()) {
                if (i2 < 4) {
                    showKeyboardWhenReady(materialEditText, i2 + 1);
                    return;
                }
                return;
            }
            fc3 m6037 = i63.m6037(materialEditText);
            if (m6037 != null) {
                m6037.f5523.mo3735(8);
            }
            InputMethodManager inputMethodManager = (InputMethodManager) ContextCompat.getSystemService(materialEditText.getContext(), InputMethodManager.class);
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(materialEditText, 1);
            }
        }
    }

    private void setupSearchView() {
        Callback callback;
        try {
            if (this.initialized) {
                return;
            }
            this.search = (MaterialEditText) findViewById(R.id.search);
            this.counter = (NonCustomColorTextView) findViewById(R.id.counter);
            View findViewById = findViewById(R.id.separator);
            this.previous = (NonCustomColorImageView) findViewById(R.id.previous);
            this.next = (NonCustomColorImageView) findViewById(R.id.next);
            NonCustomColorImageView nonCustomColorImageView = (NonCustomColorImageView) findViewById(R.id.close);
            Integer m7873 = d43.m4567(getContext()).m7873(null);
            if (m7873 == null && (callback = this.callback) != null && callback.isToolbarBackgroundWhite()) {
                m7873 = Integer.valueOf(ContextCompat.getColor(getContext(), R.color.icon_light_theme));
            }
            if (m7873 != null) {
                this.search.setBaseColor(m7873.intValue());
                this.counter.setTextColor(m7873.intValue());
                findViewById.setBackgroundColor(m7873.intValue());
                this.previous.setCustomColor(m7873.intValue());
                this.next.setCustomColor(m7873.intValue());
                nonCustomColorImageView.setCustomColor(m7873.intValue());
                this.disableColor = (m7873.intValue() & FlexItem.MAX_SIZE) | 1140850688;
            }
            this.search.addTextChangedListener(new TextWatcher() { // from class: acr.browser.lightning.view.SearchActionView.1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    if (SearchActionView.this.callback != null) {
                        SearchActionView.this.callback.onQueryTextChange(SearchActionView.this, editable.toString());
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }
            });
            this.search.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: i.ic2
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    boolean lambda$setupSearchView$0;
                    lambda$setupSearchView$0 = SearchActionView.this.lambda$setupSearchView$0(textView, i2, keyEvent);
                    return lambda$setupSearchView$0;
                }
            });
            final int i2 = 0;
            this.next.setOnClickListener(new View.OnClickListener(this) { // from class: i.jc2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ SearchActionView f7692;

                {
                    this.f7692 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    SearchActionView searchActionView = this.f7692;
                    if (i3 == 0) {
                        searchActionView.lambda$setupSearchView$1(view);
                    } else if (i3 != 1) {
                        searchActionView.lambda$setupSearchView$3(view);
                    } else {
                        searchActionView.lambda$setupSearchView$2(view);
                    }
                }
            });
            final int i3 = 1;
            this.previous.setOnClickListener(new View.OnClickListener(this) { // from class: i.jc2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ SearchActionView f7692;

                {
                    this.f7692 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i3;
                    SearchActionView searchActionView = this.f7692;
                    if (i32 == 0) {
                        searchActionView.lambda$setupSearchView$1(view);
                    } else if (i32 != 1) {
                        searchActionView.lambda$setupSearchView$3(view);
                    } else {
                        searchActionView.lambda$setupSearchView$2(view);
                    }
                }
            });
            final int i4 = 2;
            nonCustomColorImageView.setOnClickListener(new View.OnClickListener(this) { // from class: i.jc2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ SearchActionView f7692;

                {
                    this.f7692 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i4;
                    SearchActionView searchActionView = this.f7692;
                    if (i32 == 0) {
                        searchActionView.lambda$setupSearchView$1(view);
                    } else if (i32 != 1) {
                        searchActionView.lambda$setupSearchView$3(view);
                    } else {
                        searchActionView.lambda$setupSearchView$2(view);
                    }
                }
            });
            this.initialized = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void showKeyboardWhenReady(MaterialEditText materialEditText, int i2) {
        materialEditText.postDelayed(new j3(this, materialEditText, i2, 11), i2 == 0 ? 0L : 100L);
    }

    public void enableNextPrevious(boolean z) {
        this.previous.m3236(z, this.disableColor);
        this.next.m3236(z, this.disableColor);
    }

    public void hide() {
        if (getVisibility() != 8) {
            this.search.setText("");
            setVisibility(8);
            rz0.m9020(this.search);
            Callback callback = this.callback;
            if (callback != null) {
                callback.onCollapse(this);
            }
        }
    }

    public void setCallback(Callback callback) {
        this.callback = callback;
    }

    public void setCounterText(CharSequence charSequence) {
        this.counter.setText(charSequence);
    }

    public void show() {
        setupSearchView();
        if (getVisibility() != 0) {
            this.search.setText("");
            setVisibility(0);
            Callback callback = this.callback;
            if (callback != null) {
                callback.onExpand(this);
            }
            focusSearchAndShowKeyboard();
        }
    }
}
