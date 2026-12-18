package acr.browser.lightning.activity;

import acr.browser.lightning.activity.TextViewerActivity;
import acr.browser.lightning.utils.DataHolder;
import acr.browser.lightning.view.SearchActionView;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import com.turbr00t.idm.R;
import i.d43;
import i.ei1;
import i.kr0;
import i.li1;
import i.lx0;
import i.m30;
import i.mi1;
import i.n2;
import i.rz0;
import i.vs1;
import idm.internet.download.manager.FolderPicker;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TextViewerActivity extends MyAppCompatActivity implements SearchActionView.Callback {
    private static final float LARGE = 22.0f;
    private static final float MEDIUM = 18.0f;
    private static final float SMALL = 14.0f;
    private static final float XLARGE = 26.0f;
    private static final float XSMALL = 10.0f;
    private static final float XXLARGE = 30.0f;
    private NestedScrollView scrollView;
    private HorizontalScrollView scrollViewHorizontal;
    private SearchActionView searchActionView;
    private TextView textView;
    private String title;
    private Toolbar toolbar;
    private boolean wrap = false;
    private int mTextSize = 1;
    private final QueryTextListener mQueryTextListener = new QueryTextListener(this, 0);

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.TextViewerActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements SeekBar.OnSeekBarChangeListener {
        public AnonymousClass1() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            TextViewerActivity.this.mTextSize = i2;
            TextViewerActivity.this.textView.setTextSize(TextViewerActivity.getTextSize(i2));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.TextViewerActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends kr0 {
        lx0 dest;
        String error;
        final /* synthetic */ String val$result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Activity activity, String str) {
            super(activity);
            this.val$result = str;
            this.error = TextViewerActivity.this.getString(R.string.some_error_occurred_try_again);
        }

        public void lambda$onPostExecute$0(mi1 mi1Var, m30 m30Var) {
            try {
                d43.m4304(TextViewerActivity.this, this.dest.f9191.getAbsolutePath());
            } catch (Throwable th) {
                d43.m4315(TextViewerActivity.this.getApplicationContext(), th.getMessage(), 1);
            }
        }

        public void lambda$onPostExecute$1(mi1 mi1Var, m30 m30Var) {
            try {
                TextViewerActivity textViewerActivity = TextViewerActivity.this;
                d43.m4236(textViewerActivity, textViewerActivity.getString(R.string.action_share), null, this.dest.f9191.getAbsolutePath());
            } catch (Throwable th) {
                d43.m4315(TextViewerActivity.this.getApplicationContext(), th.getMessage(), 1);
            }
        }

        @Override // i.xg0
        public Void doInBackground() {
            Throwable th;
            FileOutputStream fileOutputStream;
            String message;
            try {
                lx0 lx0Var = new lx0(this.val$result, TextViewerActivity.this.getFileName());
                this.dest = lx0Var;
                fileOutputStream = lx0Var.m7025(null);
                try {
                    fileOutputStream.write(TextViewerActivity.this.textView.getText().toString().getBytes());
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    this.error = null;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (d43.m4749(th.getMessage())) {
                            lx0 lx0Var2 = this.dest;
                            TextViewerActivity textViewerActivity = TextViewerActivity.this;
                            if (lx0Var2 != null) {
                                message = textViewerActivity.getString(R.string.err_save_source_code, "\"" + this.dest.f9191.getAbsolutePath() + "\"");
                            } else {
                                message = textViewerActivity.getString(R.string.some_error_occurred_try_again);
                            }
                        } else {
                            message = th.getMessage();
                        }
                        this.error = message;
                        return null;
                    } finally {
                        d43.m4387(fileOutputStream);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r7) {
            super.onPostExecute(r7);
            boolean m4749 = d43.m4749(this.error);
            TextViewerActivity textViewerActivity = TextViewerActivity.this;
            final int i2 = 1;
            if (!m4749) {
                d43.m4315(textViewerActivity.getApplicationContext(), this.error, 1);
                return;
            }
            ei1 title = new ei1(textViewerActivity).title(R.string.information);
            final int i3 = 0;
            title.canceledOnTouchOutside(false).content(TextViewerActivity.this.getBoldString(R.string.source_code_saved_at_location, "\"" + this.dest.f9191.getAbsolutePath() + "\"")).positiveText(R.string.action_share).neutralText(R.string.close).negativeText(R.string.action_open).onNegative(new li1(this) { // from class: acr.browser.lightning.activity.z0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ TextViewerActivity.AnonymousClass2 f245;

                {
                    this.f245 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i3;
                    TextViewerActivity.AnonymousClass2 anonymousClass2 = this.f245;
                    if (i4 != 0) {
                        anonymousClass2.lambda$onPostExecute$1(mi1Var, m30Var);
                    } else {
                        anonymousClass2.lambda$onPostExecute$0(mi1Var, m30Var);
                    }
                }
            }).onPositive(new li1(this) { // from class: acr.browser.lightning.activity.z0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ TextViewerActivity.AnonymousClass2 f245;

                {
                    this.f245 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i2;
                    TextViewerActivity.AnonymousClass2 anonymousClass2 = this.f245;
                    if (i4 != 0) {
                        anonymousClass2.lambda$onPostExecute$1(mi1Var, m30Var);
                    } else {
                        anonymousClass2.lambda$onPostExecute$0(mi1Var, m30Var);
                    }
                }
            }).show();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class QueryTextListener {
        private final BackgroundColorSpan backgroundColorSpan;
        private int currentPosition;
        private SpannableString editable;
        private final ForegroundColorSpan foregroundColorSpan;
        private boolean found;
        private int height;
        private Matcher matcher;
        private final List<Integer> totalFoundIndex;
        private int width;

        private QueryTextListener() {
            this.backgroundColorSpan = new BackgroundColorSpan(-256);
            this.foregroundColorSpan = new ForegroundColorSpan(-16777216);
            this.found = false;
            this.totalFoundIndex = new ArrayList();
            this.currentPosition = 0;
        }

        public /* synthetic */ QueryTextListener(TextViewerActivity textViewerActivity, int i2) {
            this();
        }

        public /* synthetic */ void lambda$onQueryTextChange$0(int i2) {
            TextViewerActivity.this.scrollView.scrollTo(0, i2 - (this.height / 3));
        }

        public /* synthetic */ void lambda$onQueryTextNext$1(int i2) {
            TextViewerActivity.this.scrollView.scrollTo(0, i2 - (this.height / 3));
        }

        public /* synthetic */ void lambda$onQueryTextPrevious$2(int i2) {
            TextViewerActivity.this.scrollView.scrollTo(0, i2 - (this.height / 3));
        }

        public void clearHighlight() {
            this.found = false;
            try {
                Matcher matcher = this.matcher;
                if (matcher != null) {
                    matcher.reset();
                    this.matcher = null;
                }
                this.totalFoundIndex.clear();
                this.currentPosition = 0;
                SpannableString spannableString = (SpannableString) TextViewerActivity.this.textView.getText();
                this.editable = spannableString;
                spannableString.removeSpan(this.backgroundColorSpan);
                this.editable.removeSpan(this.foregroundColorSpan);
            } catch (Throwable unused) {
            }
        }

        public boolean onQueryTextChange(String str, SearchActionView searchActionView) {
            List<Integer> list;
            this.height = TextViewerActivity.this.scrollView.getHeight();
            this.width = TextViewerActivity.this.scrollViewHorizontal != null ? TextViewerActivity.this.scrollViewHorizontal.getWidth() : 0;
            this.editable = (SpannableString) TextViewerActivity.this.textView.getText();
            String charSequence = TextViewerActivity.this.textView.getText().toString();
            clearHighlight();
            if (TextUtils.isEmpty(str)) {
                searchActionView.setCounterText(null);
                searchActionView.enableNextPrevious(false);
                return false;
            }
            try {
                this.matcher = Pattern.compile(str, 10).matcher(charSequence);
                this.totalFoundIndex.clear();
                this.currentPosition = 0;
                while (true) {
                    boolean find = this.matcher.find();
                    list = this.totalFoundIndex;
                    if (!find) {
                        break;
                    }
                    list.add(Integer.valueOf(this.matcher.start()));
                }
                searchActionView.enableNextPrevious(list.size() > 1);
                if (this.matcher.find(0)) {
                    this.found = true;
                    int i2 = this.currentPosition + 1;
                    this.currentPosition = i2;
                    searchActionView.setCounterText(TextUtils.concat(String.valueOf(i2), "/", String.valueOf(this.totalFoundIndex.size())));
                    int start = this.matcher.start();
                    if (TextViewerActivity.this.textView.getLayout() == null) {
                        return false;
                    }
                    int lineBaseline = TextViewerActivity.this.textView.getLayout().getLineBaseline(TextViewerActivity.this.textView.getLayout().getLineForOffset(start));
                    if (TextViewerActivity.this.scrollViewHorizontal != null) {
                        TextViewerActivity.this.scrollViewHorizontal.scrollTo(((int) TextViewerActivity.this.textView.getLayout().getPrimaryHorizontal(this.matcher.end())) - (this.width / 2), 0);
                    }
                    TextViewerActivity.this.scrollView.postDelayed(new a1(this, lineBaseline, 1), 50L);
                    this.editable.setSpan(this.backgroundColorSpan, this.matcher.start(), this.matcher.end(), 33);
                    this.editable.setSpan(this.foregroundColorSpan, this.matcher.start(), this.matcher.end(), 33);
                } else {
                    clearHighlight();
                    searchActionView.setCounterText(d43.m4384(ContextCompat.getColor(TextViewerActivity.this, R.color.failureColor), "0/0"));
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        public boolean onQueryTextNext(String str, SearchActionView searchActionView) {
            CharSequence m4384;
            if (TextUtils.isEmpty(str)) {
                clearHighlight();
                return false;
            }
            Matcher matcher = this.matcher;
            if (matcher != null && matcher.find()) {
                int start = this.matcher.start();
                int end = this.matcher.end();
                int lineBaseline = TextViewerActivity.this.textView.getLayout().getLineBaseline(TextViewerActivity.this.textView.getLayout().getLineForOffset(start));
                if (TextViewerActivity.this.scrollViewHorizontal != null) {
                    TextViewerActivity.this.scrollViewHorizontal.scrollTo(((int) TextViewerActivity.this.textView.getLayout().getPrimaryHorizontal(this.matcher.end())) - (this.width / 2), 0);
                }
                TextViewerActivity.this.scrollView.postDelayed(new a1(this, lineBaseline, 2), 50L);
                this.editable.setSpan(this.backgroundColorSpan, start, end, 33);
                this.editable.setSpan(this.foregroundColorSpan, start, end, 33);
                int i2 = this.currentPosition + 1;
                this.currentPosition = i2;
                m4384 = TextUtils.concat(String.valueOf(i2), "/", String.valueOf(this.totalFoundIndex.size()));
            } else {
                if (this.found) {
                    onQueryTextChange(str, searchActionView);
                    return true;
                }
                clearHighlight();
                m4384 = d43.m4384(ContextCompat.getColor(TextViewerActivity.this, R.color.failureColor), "0/0");
            }
            searchActionView.setCounterText(m4384);
            return true;
        }

        public boolean onQueryTextPrevious(String str, SearchActionView searchActionView) {
            Integer num;
            CharSequence m4384;
            if (TextUtils.isEmpty(str) || this.totalFoundIndex.size() == 0 || this.matcher == null) {
                clearHighlight();
                return false;
            }
            if (this.currentPosition > this.totalFoundIndex.size()) {
                List<Integer> list = this.totalFoundIndex;
                this.currentPosition = 0;
                num = list.get(0);
            } else {
                int i2 = this.currentPosition;
                List<Integer> list2 = this.totalFoundIndex;
                int size = i2 < 2 ? list2.size() - 1 : i2 - 2;
                this.currentPosition = size;
                num = list2.get(size);
            }
            if (this.matcher.find(Math.max(0, num.intValue() - 1))) {
                int start = this.matcher.start();
                int end = this.matcher.end();
                int lineBaseline = TextViewerActivity.this.textView.getLayout().getLineBaseline(TextViewerActivity.this.textView.getLayout().getLineForOffset(start));
                if (TextViewerActivity.this.scrollViewHorizontal != null) {
                    TextViewerActivity.this.scrollViewHorizontal.scrollTo(((int) TextViewerActivity.this.textView.getLayout().getPrimaryHorizontal(this.matcher.end())) - (this.width / 2), 0);
                }
                TextViewerActivity.this.scrollView.postDelayed(new a1(this, lineBaseline, 0), 50L);
                this.editable.setSpan(this.backgroundColorSpan, start, end, 33);
                this.editable.setSpan(this.foregroundColorSpan, start, end, 33);
                int i3 = this.currentPosition + 1;
                this.currentPosition = i3;
                m4384 = TextUtils.concat(String.valueOf(i3), "/", String.valueOf(this.totalFoundIndex.size()));
            } else {
                if (this.found) {
                    onQueryTextChange(str, searchActionView);
                    return true;
                }
                clearHighlight();
                m4384 = d43.m4384(ContextCompat.getColor(TextViewerActivity.this, R.color.failureColor), "0/0");
            }
            searchActionView.setCounterText(m4384);
            return true;
        }
    }

    public String getFileName() {
        String m4354 = d43.m4354(d43.m4345(this.title));
        if (!d43.m4749(m4354)) {
            return vs1.m9737(m4354, ".html");
        }
        return getString(R.string.page_source) + "_" + System.currentTimeMillis() + ".html";
    }

    public static float getTextSize(int i2) {
        if (i2 == 0) {
            return 10.0f;
        }
        if (i2 == 1) {
            return 14.0f;
        }
        if (i2 == 3) {
            return 22.0f;
        }
        if (i2 != 4) {
            return i2 != 5 ? 18.0f : 30.0f;
        }
        return 26.0f;
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        try {
            finish();
        } catch (Exception unused) {
        }
    }

    private void setNavigationIcon() {
        this.toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
    }

    private void toggleToolbarSearchLayout(boolean z) {
        if (z) {
            this.toolbar.setNavigationIcon((Drawable) null);
        } else {
            setNavigationIcon();
        }
        for (int i2 = 0; i2 < this.toolbar.getChildCount(); i2++) {
            View childAt = this.toolbar.getChildAt(i2);
            MyAppCompatActivity.setVisibility(childAt, (childAt.getId() != R.id.search_actionview ? z : !z) ? 8 : 0);
        }
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public boolean isToolbarBackgroundWhite() {
        return false;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 123 && i3 == -1) {
            String stringExtra = intent.getStringExtra("result");
            if (d43.m4749(stringExtra)) {
                return;
            }
            new AnonymousClass2(this, stringExtra).execute();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public void onBackPressed() {
        if (this.searchActionView.getVisibility() == 0) {
            this.searchActionView.hide();
        } else {
            super.onBackPressed();
        }
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onCollapse(SearchActionView searchActionView) {
        toggleToolbarSearchLayout(false);
        this.mQueryTextListener.clearHighlight();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Boolean bool = (Boolean) DataHolder.getInstance().retrieve("extra_wrap_flag");
        this.title = (String) DataHolder.getInstance().retrieve("extra_title");
        boolean z = bool != null && bool.booleanValue();
        this.wrap = z;
        setContentView(z ? R.layout.wrap : R.layout.non_wrap);
        this.toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.searchActionView = (SearchActionView) findViewById(R.id.search_actionview);
        this.textView = (TextView) findViewById(R.id.text);
        this.scrollView = (NestedScrollView) findViewById(R.id.vscroll);
        this.scrollViewHorizontal = (HorizontalScrollView) findViewById(R.id.hscroll);
        this.textView.setSaveEnabled(false);
        this.textView.setFreezesText(false);
        this.textView.setTextSize(getTextSize(this.mTextSize));
        this.toolbar.setTitle(d43.m4749(this.title) ? getString(R.string.page_source) : this.title);
        try {
            setSupportActionBar(this.toolbar);
        } catch (Exception unused) {
        }
        setNavigationIcon();
        this.toolbar.setNavigationOnClickListener(new n2(this, 27));
        this.searchActionView.setCallback(this);
        this.textView.setText((String) DataHolder.getInstance().retrieve("extra_html"), TextView.BufferType.SPANNABLE);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_text_viewer, menu);
        MenuItem findItem = menu.findItem(R.id.action_search);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        if (m7873 != null) {
            rz0.m9062(findItem, m7873.intValue());
        }
        MenuItem findItem2 = menu.findItem(R.id.wrap);
        if (findItem2 != null) {
            findItem2.setChecked(this.wrap);
        }
        return true;
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onExpand(SearchActionView searchActionView) {
        toggleToolbarSearchLayout(true);
        this.mQueryTextListener.clearHighlight();
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onNext(SearchActionView searchActionView, String str) {
        this.mQueryTextListener.onQueryTextNext(str, searchActionView);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_search) {
            this.searchActionView.show();
            return true;
        }
        if (menuItem.getItemId() == R.id.save) {
            startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
            return true;
        }
        if (menuItem.getItemId() == R.id.wrap) {
            menuItem.setChecked(!menuItem.isChecked());
            DataHolder.getInstance().save("extra_wrap_flag", Boolean.valueOf(menuItem.isChecked()));
            DataHolder.getInstance().save("extra_title", this.title);
            DataHolder.getInstance().save("extra_html", this.textView.getText().toString());
            recreate();
        } else if (menuItem.getItemId() == R.id.text_size) {
            ei1 cancelable = new ei1(this).cancelable(false);
            View inflate = getLayoutInflater().inflate(R.layout.seek_layout, (ViewGroup) null);
            SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.text_size_seekbar);
            seekBar.setMax(5);
            seekBar.setProgress(this.mTextSize);
            cancelable.customView(inflate, false);
            cancelable.title(getString(R.string.size));
            cancelable.positiveText(getString(R.string.action_ok));
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.activity.TextViewerActivity.1
                public AnonymousClass1() {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar2, int i2, boolean z) {
                    TextViewerActivity.this.mTextSize = i2;
                    TextViewerActivity.this.textView.setTextSize(TextViewerActivity.getTextSize(i2));
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar2) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar2) {
                }
            });
            cancelable.show();
        }
        return true;
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onPrevious(SearchActionView searchActionView, String str) {
        this.mQueryTextListener.onQueryTextPrevious(str, searchActionView);
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onQueryTextChange(SearchActionView searchActionView, String str) {
        this.mQueryTextListener.onQueryTextChange(str, searchActionView);
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onQueryTextSubmit(SearchActionView searchActionView, String str) {
        this.mQueryTextListener.onQueryTextNext(str, searchActionView);
    }
}
