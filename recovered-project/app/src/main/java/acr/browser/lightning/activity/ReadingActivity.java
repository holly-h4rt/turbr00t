package acr.browser.lightning.activity;

import acr.browser.lightning.activity.ReadingActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.reading.HtmlFetcher;
import acr.browser.lightning.reading.JResult;
import acr.browser.lightning.utils.DataHolder;
import acr.browser.lightning.utils.ThemeUtils;
import acr.browser.lightning.view.SearchActionView;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.turbr00t.idm.R;
import i.as;
import i.ay2;
import i.bs;
import i.cs;
import i.d43;
import i.e10;
import i.ei1;
import i.f90;
import i.hr1;
import i.ir1;
import i.kr0;
import i.le1;
import i.li1;
import i.lx0;
import i.m30;
import i.mi1;
import i.n2;
import i.ns1;
import i.ox0;
import i.rz0;
import i.uj2;
import i.vb2;
import i.vj2;
import i.vs1;
import i.x12;
import i.z1;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.MyToolbar;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ReadingActivity extends MyAppCompatActivity implements cs, TextToSpeech.OnInitListener, SearchActionView.Callback {
    private static final float LARGE = 22.0f;
    private static final float MEDIUM = 18.0f;
    private static final float SMALL = 14.0f;
    private static final String TAG = "ReadingActivity";
    private static final int TTS_CHARACTER_LIMIT = 3800;
    private static final float XLARGE = 26.0f;
    private static final float XSMALL = 10.0f;
    private static final float XXLARGE = 30.0f;
    private String htmlUuid;

    @BindView(R.id.textViewBody)
    TextView mBody;
    private int mDefaultTextColor;
    private mi1 mMaterialDialog;
    private vj2 mPageLoaderSubscription;
    private int mTextColor;
    private int mTextSize;
    private TextToSpeech mTextToSpeech;

    @BindView(R.id.scrollView)
    NestedScrollView scrollView;

    @BindView(R.id.search_actionview)
    SearchActionView searchActionView;
    private String titleString;

    @BindView(R.id.toolbar)
    MyToolbar toolbar;
    private Drawable ttsPlaying;
    private Drawable ttsStopped;
    private String mUrl = null;
    private final StringBuilder mBackupHtml = new StringBuilder();
    private final Set<String> utterenceIds = new HashSet();
    private final QueryTextListener mQueryTextListener = new QueryTextListener(this, 0);

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ReadingActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends ns1 {
        public AnonymousClass1() {
        }

        @Override // i.ns1
        public void onComplete() {
            if (ReadingActivity.this.mMaterialDialog == null || !ReadingActivity.this.mMaterialDialog.isShowing()) {
                return;
            }
            ReadingActivity.this.mMaterialDialog.dismiss();
            ReadingActivity.this.mMaterialDialog = null;
        }

        @Override // i.ns1
        public void onError(Throwable th) {
            ReadingActivity readingActivity = ReadingActivity.this;
            readingActivity.setText(readingActivity.getString(R.string.untitled), ReadingActivity.this.getString(R.string.loading_failed));
            if (ReadingActivity.this.mMaterialDialog == null || !ReadingActivity.this.mMaterialDialog.isShowing()) {
                return;
            }
            ReadingActivity.this.mMaterialDialog.dismiss();
            ReadingActivity.this.mMaterialDialog = null;
        }

        @Override // i.ns1
        public void onNext(ReaderInfo readerInfo) {
            if (readerInfo != null && !readerInfo.getTitle().isEmpty() && !readerInfo.getBody().isEmpty()) {
                ReadingActivity.this.setText(readerInfo.getTitle(), readerInfo.getBody());
            } else {
                ReadingActivity readingActivity = ReadingActivity.this;
                readingActivity.setText(readingActivity.getString(R.string.untitled), ReadingActivity.this.getString(R.string.loading_failed));
            }
        }

        @Override // i.ns1
        public void onStart() {
            ReadingActivity readingActivity = ReadingActivity.this;
            readingActivity.mMaterialDialog = new ei1(readingActivity).autoDismiss(false).cancelable(false).progress(true, 0).content(ReadingActivity.this.getString(R.string.loading)).show();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ReadingActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements SeekBar.OnSeekBarChangeListener {
        public AnonymousClass2() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            ReadingActivity.this.mBody.setTextSize(ReadingActivity.getTextSize(i2));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ReadingActivity$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends kr0 {
        lx0 dest;
        String error;
        final /* synthetic */ String val$result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Activity activity, String str) {
            super(activity);
            this.val$result = str;
            this.error = ReadingActivity.this.getString(R.string.some_error_occurred_try_again);
        }

        public void lambda$onPostExecute$0(mi1 mi1Var, m30 m30Var) {
            try {
                d43.m4304(ReadingActivity.this, this.dest.f9191.getAbsolutePath());
            } catch (Throwable th) {
                d43.m4315(ReadingActivity.this.getApplicationContext(), th.getMessage(), 1);
            }
        }

        public void lambda$onPostExecute$1(mi1 mi1Var, m30 m30Var) {
            try {
                ReadingActivity readingActivity = ReadingActivity.this;
                d43.m4236(readingActivity, readingActivity.getString(R.string.action_share), null, this.dest.f9191.getAbsolutePath());
            } catch (Throwable th) {
                d43.m4315(ReadingActivity.this.getApplicationContext(), th.getMessage(), 1);
            }
        }

        @Override // i.xg0
        public Void doInBackground() {
            Throwable th;
            FileOutputStream fileOutputStream;
            String message;
            try {
                lx0 lx0Var = new lx0(this.val$result, ReadingActivity.this.getFileName());
                this.dest = lx0Var;
                fileOutputStream = lx0Var.m7025(null);
                try {
                    fileOutputStream.write(ReadingActivity.this.mBody.getText().toString().getBytes());
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    this.error = null;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (d43.m4749(th.getMessage())) {
                            lx0 lx0Var2 = this.dest;
                            ReadingActivity readingActivity = ReadingActivity.this;
                            message = lx0Var2 != null ? readingActivity.getString(R.string.unable_to_save_file) : readingActivity.getString(R.string.some_error_occurred_try_again);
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
        public void onPostExecute(Void r6) {
            super.onPostExecute(r6);
            boolean m4749 = d43.m4749(this.error);
            ReadingActivity readingActivity = ReadingActivity.this;
            final int i2 = 1;
            if (!m4749) {
                d43.m4315(readingActivity.getApplicationContext(), this.error, 1);
                return;
            }
            ei1 title = new ei1(readingActivity).title(R.string.information);
            final int i3 = 0;
            title.canceledOnTouchOutside(false).content(ReadingActivity.this.getBoldString(R.string.file_saved_at_x, this.dest.f9191.getAbsolutePath())).positiveText(R.string.action_share).neutralText(R.string.close).negativeText(R.string.action_open).onNegative(new li1(this) { // from class: acr.browser.lightning.activity.x0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ReadingActivity.AnonymousClass3 f220;

                {
                    this.f220 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i3;
                    ReadingActivity.AnonymousClass3 anonymousClass3 = this.f220;
                    if (i4 != 0) {
                        anonymousClass3.lambda$onPostExecute$1(mi1Var, m30Var);
                    } else {
                        anonymousClass3.lambda$onPostExecute$0(mi1Var, m30Var);
                    }
                }
            }).onPositive(new li1(this) { // from class: acr.browser.lightning.activity.x0

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ReadingActivity.AnonymousClass3 f220;

                {
                    this.f220 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i2;
                    ReadingActivity.AnonymousClass3 anonymousClass3 = this.f220;
                    if (i4 != 0) {
                        anonymousClass3.lambda$onPostExecute$1(mi1Var, m30Var);
                    } else {
                        anonymousClass3.lambda$onPostExecute$0(mi1Var, m30Var);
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

        private QueryTextListener() {
            this.backgroundColorSpan = new BackgroundColorSpan(-256);
            this.foregroundColorSpan = new ForegroundColorSpan(-16777216);
            this.found = false;
            this.totalFoundIndex = new ArrayList();
            this.currentPosition = 0;
        }

        public /* synthetic */ QueryTextListener(ReadingActivity readingActivity, int i2) {
            this();
        }

        public /* synthetic */ void lambda$onQueryTextChange$0(int i2) {
            ReadingActivity.this.scrollView.scrollTo(0, i2 - (this.height / 3));
        }

        public /* synthetic */ void lambda$onQueryTextNext$1(int i2) {
            ReadingActivity.this.scrollView.scrollTo(0, i2 - (this.height / 3));
        }

        public /* synthetic */ void lambda$onQueryTextPrevious$2(int i2) {
            ReadingActivity.this.scrollView.scrollTo(0, i2 - (this.height / 3));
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
                SpannableString spannableString = (SpannableString) ReadingActivity.this.mBody.getText();
                this.editable = spannableString;
                spannableString.removeSpan(this.backgroundColorSpan);
                this.editable.removeSpan(this.foregroundColorSpan);
            } catch (Throwable unused) {
            }
        }

        public boolean onQueryTextChange(String str, SearchActionView searchActionView) {
            List<Integer> list;
            this.height = ReadingActivity.this.scrollView.getHeight();
            this.editable = (SpannableString) ReadingActivity.this.mBody.getText();
            String charSequence = ReadingActivity.this.mBody.getText().toString();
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
                    if (ReadingActivity.this.mBody.getLayout() == null) {
                        return false;
                    }
                    ReadingActivity.this.scrollView.postDelayed(new y0(this, ReadingActivity.this.mBody.getLayout().getLineBaseline(ReadingActivity.this.mBody.getLayout().getLineForOffset(start)), 1), 50L);
                    this.editable.setSpan(this.backgroundColorSpan, this.matcher.start(), this.matcher.end(), 33);
                    this.editable.setSpan(this.foregroundColorSpan, this.matcher.start(), this.matcher.end(), 33);
                } else {
                    clearHighlight();
                    searchActionView.setCounterText(d43.m4384(ContextCompat.getColor(ReadingActivity.this, R.color.failureColor), "0/0"));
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
                ReadingActivity.this.scrollView.postDelayed(new y0(this, ReadingActivity.this.mBody.getLayout().getLineBaseline(ReadingActivity.this.mBody.getLayout().getLineForOffset(start)), 0), 50L);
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
                m4384 = d43.m4384(ContextCompat.getColor(ReadingActivity.this, R.color.failureColor), "0/0");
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
                ReadingActivity.this.scrollView.postDelayed(new y0(this, ReadingActivity.this.mBody.getLayout().getLineBaseline(ReadingActivity.this.mBody.getLayout().getLineForOffset(start)), 2), 50L);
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
                m4384 = d43.m4384(ContextCompat.getColor(ReadingActivity.this, R.color.failureColor), "0/0");
            }
            searchActionView.setCounterText(m4384);
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class ReaderInfo {
        private final String mBodyText;
        private final String mTitleText;

        public ReaderInfo(String str, String str2) {
            this.mTitleText = str;
            this.mBodyText = str2;
        }

        public String getBody() {
            return this.mBodyText;
        }

        public String getTitle() {
            return this.mTitleText;
        }
    }

    public String getFileName() {
        String m4354 = d43.m4354(d43.m4345(this.titleString));
        if (!d43.m4749(m4354)) {
            return vs1.m9737(m4354, ".txt");
        }
        return "Page_reading_mode_" + System.currentTimeMillis() + ".txt";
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

    public static void lambda$loadPage$3(String str, boolean z, String str2, StringBuilder sb, uj2 uj2Var) {
        Throwable th;
        Throwable th2;
        JResult jResult;
        HtmlFetcher htmlFetcher = new HtmlFetcher();
        try {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            TreeSet treeSet = ay2.f2905;
            String str3 = null;
            try {
                jResult = lowerCase != null && lowerCase.startsWith("file://") ? htmlFetcher.extract(d43.m4582(new lx0(Uri.parse(str).getPath()))) : htmlFetcher.fetchAndExtract(str, 30000, true, z);
                th2 = null;
            } catch (Throwable th3) {
                th2 = th3;
                jResult = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                str3 = (String) DataHolder.getInstance().retrieve(str2);
                if (!TextUtils.isEmpty(str3)) {
                    sb.setLength(0);
                    sb.append(str3);
                }
            }
            if ((jResult == null || TextUtils.isEmpty(jResult.getTitle()) || TextUtils.isEmpty(jResult.getText())) && !TextUtils.isEmpty(str3)) {
                jResult = htmlFetcher.extract(str3);
            }
        } catch (OutOfMemoryError unused) {
            System.gc();
            th = new Throwable("Out of memory");
            ((hr1) uj2Var).m5922(th);
            ((hr1) uj2Var).m5923();
        } catch (Throwable unused2) {
            th = new Throwable("Encountered exception");
            ((hr1) uj2Var).m5922(th);
            ((hr1) uj2Var).m5923();
        }
        if (jResult == null && th2 != null) {
            throw th2;
        }
        ((hr1) uj2Var).m5924(new ReaderInfo(jResult.getTitle(), jResult.getText()));
        ((hr1) uj2Var).m5923();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        try {
            finish();
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ void lambda$onCreate$1(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.utterenceIds.remove(str);
        }
        if (this.utterenceIds.size() == 0) {
            toggleTTSIcon(false, true);
        }
    }

    public void lambda$onOptionsItemSelected$4(SeekBar seekBar, mi1 mi1Var, m30 m30Var) {
        int progress = seekBar.getProgress();
        this.mTextSize = progress;
        this.mBody.setTextSize(getTextSize(progress));
        ox0 m4567 = d43.m4567(getApplicationContext());
        m4567.f11234 = seekBar.getProgress();
        d43.m4566(d43.f4112).m7594(m4567.f11234, "readingTextSize");
    }

    public void lambda$onOptionsItemSelected$5(mi1 mi1Var, m30 m30Var) {
        d43.m4567(getApplicationContext()).f11235 = 0;
        d43.m4566(d43.f4112).m7609("readingTextColor");
        d43.m4567(getApplicationContext()).f11234 = 2;
        d43.m4566(d43.f4112).m7609("readingTextSize");
        this.mTextColor = 0;
        this.mTextSize = d43.m4567(getApplicationContext()).f11234;
        this.mBody.setTextColor(this.mDefaultTextColor);
        this.mBody.setTextSize(getTextSize(this.mTextSize));
    }

    public /* synthetic */ void lambda$toggleTTSIcon$2(boolean z, boolean z2) {
        try {
            MenuItem findItem = this.toolbar.getMenu().findItem(R.id.tts_item);
            if (findItem != null) {
                if (findItem.getIcon() != (z ? this.ttsPlaying : this.ttsStopped)) {
                    findItem.setIcon(z ? this.ttsPlaying : this.ttsStopped);
                    if (z2) {
                        invalidateOptionsMenu();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static ir1 loadPage(final String str, final String str2, final boolean z, final StringBuilder sb) {
        return new ir1(new z1() { // from class: i.v12
            @Override // i.z1
            public final void onSubscribe(uj2 uj2Var) {
                ReadingActivity.lambda$loadPage$3(str, z, str2, sb, (hr1) uj2Var);
            }
        });
    }

    private boolean loadPage(Intent intent) {
        if (intent != null) {
            this.mUrl = intent.getStringExtra("ReadingUrl");
            this.htmlUuid = intent.getStringExtra("extra_data_holder_uuid");
            if (this.mUrl != null) {
                if (getSupportActionBar() != null) {
                    getSupportActionBar().mo3427(d43.m4508(this.mUrl));
                }
                ir1 loadPage = loadPage(this.mUrl, this.htmlUuid, d43.m4567(getApplicationContext()).f11258, this.mBackupHtml);
                vb2 vb2Var = e10.f4795;
                if (vb2Var == null) {
                    vb2Var = new vb2(1);
                    e10.f4795 = vb2Var;
                }
                loadPage.f7405 = vb2Var;
                loadPage.f7407 = e10.m5045();
                this.mPageLoaderSubscription = loadPage.m6151(new ns1() { // from class: acr.browser.lightning.activity.ReadingActivity.1
                    public AnonymousClass1() {
                    }

                    @Override // i.ns1
                    public void onComplete() {
                        if (ReadingActivity.this.mMaterialDialog == null || !ReadingActivity.this.mMaterialDialog.isShowing()) {
                            return;
                        }
                        ReadingActivity.this.mMaterialDialog.dismiss();
                        ReadingActivity.this.mMaterialDialog = null;
                    }

                    @Override // i.ns1
                    public void onError(Throwable th) {
                        ReadingActivity readingActivity = ReadingActivity.this;
                        readingActivity.setText(readingActivity.getString(R.string.untitled), ReadingActivity.this.getString(R.string.loading_failed));
                        if (ReadingActivity.this.mMaterialDialog == null || !ReadingActivity.this.mMaterialDialog.isShowing()) {
                            return;
                        }
                        ReadingActivity.this.mMaterialDialog.dismiss();
                        ReadingActivity.this.mMaterialDialog = null;
                    }

                    @Override // i.ns1
                    public void onNext(ReaderInfo readerInfo) {
                        if (readerInfo != null && !readerInfo.getTitle().isEmpty() && !readerInfo.getBody().isEmpty()) {
                            ReadingActivity.this.setText(readerInfo.getTitle(), readerInfo.getBody());
                        } else {
                            ReadingActivity readingActivity = ReadingActivity.this;
                            readingActivity.setText(readingActivity.getString(R.string.untitled), ReadingActivity.this.getString(R.string.loading_failed));
                        }
                    }

                    @Override // i.ns1
                    public void onStart() {
                        ReadingActivity readingActivity = ReadingActivity.this;
                        readingActivity.mMaterialDialog = new ei1(readingActivity).autoDismiss(false).cancelable(false).progress(true, 0).content(ReadingActivity.this.getString(R.string.loading)).show();
                    }
                });
                return true;
            }
        }
        return false;
    }

    private void setNavigationIcon() {
        this.toolbar.setNavigationIcon((d43.m4567(getApplicationContext()).m7873(null) != null || d43.m4567(getApplicationContext()).f11238) ? R.drawable.ic_action_back_arrow : R.drawable.ic_action_arrow_back_light);
    }

    public void setText(String str, String str2) {
        if (this.mBody != null) {
            if (TextUtils.isEmpty(str)) {
                str = getString(R.string.untitled);
            }
            if (!getString(R.string.untitled).equals(str)) {
                this.titleString = str;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = getString(R.string.loading_failed);
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new RelativeSizeSpan(1.1f), 0, spannableString.length(), 0);
            spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 0);
            spannableString.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_CENTER), 0, spannableString.length(), 0);
            this.mBody.setText(TextUtils.concat(spannableString, "\n\n", str2));
        }
    }

    private void setTextColor() {
        try {
            int i2 = this.mTextColor;
            TextView textView = this.mBody;
            if (i2 != 0) {
                textView.setTextColor(i2);
            } else {
                textView.setTextColor(this.mDefaultTextColor);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private boolean speak(String str) {
        this.utterenceIds.clear();
        if (str.length() < TTS_CHARACTER_LIMIT) {
            String uuid = UUID.randomUUID().toString();
            TextToSpeech textToSpeech = this.mTextToSpeech;
            HashMap hashMap = d43.O;
            HashMap<String, String> hashMap2 = new HashMap<>(1);
            hashMap2.put("utteranceId", uuid);
            if (textToSpeech.speak(str, 0, hashMap2) != 0) {
                return false;
            }
            this.utterenceIds.add(uuid);
            return true;
        }
        int length = str.length();
        int i2 = (length / TTS_CHARACTER_LIMIT) + (length % TTS_CHARACTER_LIMIT == 0 ? 0 : 1);
        int indexOf = str.indexOf(" ", TTS_CHARACTER_LIMIT);
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        int i4 = 0;
        while (i3 <= i2) {
            arrayList.add(str.substring(i4, indexOf));
            int i5 = indexOf + TTS_CHARACTER_LIMIT;
            i3++;
            int indexOf2 = i5 < length ? str.indexOf(" ", i5) : length;
            i4 = indexOf;
            indexOf = indexOf2;
        }
        int i6 = 0;
        boolean z = false;
        while (i6 < arrayList.size()) {
            String uuid2 = UUID.randomUUID().toString();
            TextToSpeech textToSpeech2 = this.mTextToSpeech;
            String str2 = (String) arrayList.get(i6);
            int i7 = i6 == 0 ? 0 : 1;
            HashMap hashMap3 = d43.O;
            HashMap<String, String> hashMap4 = new HashMap<>(1);
            hashMap4.put("utteranceId", uuid2);
            if (textToSpeech2.speak(str2, i7, hashMap4) == 0) {
                this.utterenceIds.add(uuid2);
                z = true;
            }
            i6++;
        }
        return z;
    }

    private void toggleTTSIcon(boolean z, boolean z2) {
        runOnUiThread(new f90(this, z, z2, 3));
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

    @Override // acr.browser.lightning.activity.MyAppCompatActivity
    public int getActivityTheme(Context context) {
        return isDarkTheme() ? R.style.Theme_SettingsTheme_Dark : R.style.Theme_SettingsTheme;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.c01, i.o01
    public boolean isDarkTheme() {
        return d43.m4567(getApplicationContext()).f11238 != super.isDarkTheme();
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public boolean isToolbarBackgroundWhite() {
        return !d43.m4567(getApplicationContext()).f11238 && d43.m4567(getApplicationContext()).m7872(null) == null;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 123 && i3 == -1) {
            String stringExtra = intent.getStringExtra("result");
            if (d43.m4749(stringExtra)) {
                return;
            }
            new AnonymousClass3(this, stringExtra).execute();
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

    @Override // i.cs
    public void onColorSelected(int i2, int i3) {
        if (this.mTextColor != i3) {
            this.mTextColor = i3;
            ox0 m4567 = d43.m4567(getApplicationContext());
            m4567.f11235 = this.mTextColor;
            d43.m4566(d43.f4112).m7594(m4567.f11235, "readingTextColor");
            setTextColor();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        Window window;
        ColorDrawable colorDrawable;
        rz0.m9050();
        BrowserApp.initApp(getApplication(), getApplicationContext());
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        if (d43.m4567(getApplicationContext()).f11238) {
            int primaryColorDark = ThemeUtils.getPrimaryColorDark(this);
            window = getWindow();
            colorDrawable = new ColorDrawable(primaryColorDark);
        } else {
            int primaryColor = ThemeUtils.getPrimaryColor(this);
            window = getWindow();
            colorDrawable = new ColorDrawable(primaryColor);
        }
        window.setBackgroundDrawable(colorDrawable);
        setContentView(R.layout.reading_view);
        ButterKnife.bind(this);
        setSupportActionBar(this.toolbar);
        setNavigationIcon();
        this.toolbar.setNavigationOnClickListener(new n2(this, 18));
        this.searchActionView.setCallback(this);
        this.mTextToSpeech = new TextToSpeech(this, this);
        try {
            this.ttsStopped = ContextCompat.getDrawable(this, R.drawable.ic_action_speak_dark).mutate();
            this.ttsPlaying = ContextCompat.getDrawable(this, R.drawable.ic_action_ic_action_tts_playing).mutate();
            Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
            if (m7873 == null) {
                m7873 = Integer.valueOf(d43.m4567(getApplicationContext()).f11238 ? ThemeUtils.getIconDarkThemeColor(this) : ThemeUtils.getIconLightThemeColor(this));
            }
            Drawable drawable = this.ttsStopped;
            int intValue = m7873.intValue();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(intValue, mode);
            this.ttsPlaying.setColorFilter(m7873.intValue(), mode);
        } catch (Throwable unused) {
        }
        this.mTextToSpeech.setOnUtteranceCompletedListener(new TextToSpeech.OnUtteranceCompletedListener() { // from class: i.w12
            @Override // android.speech.tts.TextToSpeech.OnUtteranceCompletedListener
            public final void onUtteranceCompleted(String str) {
                ReadingActivity.this.lambda$onCreate$1(str);
            }
        });
        this.mDefaultTextColor = this.mBody.getCurrentTextColor();
        this.mTextColor = d43.m4567(getApplicationContext()).f11235;
        int i2 = d43.m4567(getApplicationContext()).f11234;
        this.mTextSize = i2;
        this.mBody.setTextSize(getTextSize(i2));
        if (this.mTextColor != 0) {
            setTextColor();
        }
        SpannableString spannableString = new SpannableString(getString(R.string.loading));
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 0);
        spannableString.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_CENTER), 0, spannableString.length(), 0);
        this.mBody.setText(spannableString);
        if (loadPage(getIntent())) {
            return;
        }
        setText(getString(R.string.untitled), getString(R.string.loading_failed));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.reading, menu);
        MenuItem findItem = menu.findItem(R.id.action_search);
        MenuItem findItem2 = menu.findItem(R.id.invert_item);
        MenuItem findItem3 = menu.findItem(R.id.text_size_item);
        TextToSpeech textToSpeech = this.mTextToSpeech;
        toggleTTSIcon(textToSpeech != null && textToSpeech.isSpeaking(), false);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        if (m7873 == null) {
            m7873 = Integer.valueOf(d43.m4567(getApplicationContext()).f11238 ? ThemeUtils.getIconDarkThemeColor(this) : ThemeUtils.getIconLightThemeColor(this));
        }
        rz0.m9062(findItem, m7873.intValue());
        rz0.m9062(findItem2, m7873.intValue());
        rz0.m9062(findItem3, m7873.intValue());
        this.toolbar.setOverflowIconColor(m7873.intValue());
        return super.onCreateOptionsMenu(menu);
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        vj2 vj2Var = this.mPageLoaderSubscription;
        if (vj2Var != null) {
            ((hr1) vj2Var).f6824 = null;
        }
        try {
            mi1 mi1Var = this.mMaterialDialog;
            if (mi1Var != null && mi1Var.isShowing()) {
                this.mMaterialDialog.dismiss();
                this.mMaterialDialog = null;
            }
        } catch (Throwable unused) {
        }
        if (this.htmlUuid != null) {
            DataHolder.getInstance().retrieve(this.htmlUuid);
        }
        this.mBackupHtml.setLength(0);
        try {
            TextToSpeech textToSpeech = this.mTextToSpeech;
            if (textToSpeech != null) {
                textToSpeech.shutdown();
            }
        } catch (Throwable unused2) {
        }
        super.onDestroy();
    }

    @Override // i.cs
    public void onDialogCancelClicked(int i2) {
    }

    @Override // i.cs
    public void onDialogDismissed(int i2) {
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onExpand(SearchActionView searchActionView) {
        toggleToolbarSearchLayout(true);
        this.mQueryTextListener.clearHighlight();
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int i2) {
        if (i2 == -1) {
            d43.m4315(this, getString(R.string.some_error_occurred_try_again), 1);
        }
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public void onNext(SearchActionView searchActionView, String str) {
        this.mQueryTextListener.onQueryTextNext(str, searchActionView);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        ei1 onPositive;
        switch (menuItem.getItemId()) {
            case R.id.action_search /* 2131362055 */:
                this.searchActionView.show();
                break;
            case R.id.invert_item /* 2131362835 */:
                ox0 m4567 = d43.m4567(getApplicationContext());
                m4567.f11238 = !d43.m4567(getApplicationContext()).f11238;
                d43.m4566(d43.f4112).m7591("invertColors", m4567.f11238);
                Intent intent = new Intent(this, (Class<?>) ReadingActivity.class);
                intent.putExtra("ReadingUrl", this.mUrl);
                if (this.mBackupHtml.length() > 0) {
                    intent.putExtra("extra_data_holder_uuid", DataHolder.getInstance().save(UUID.randomUUID().toString(), this.mBackupHtml.toString()));
                }
                startActivity(intent);
                finish();
                break;
            case R.id.save_item /* 2131363265 */:
                startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
                break;
            case R.id.text_color_item /* 2131363591 */:
                as m3822 = bs.m3822();
                m3822.f2822 = 1;
                m3822.f2823 = true;
                int i2 = this.mTextColor;
                if (i2 == 0) {
                    i2 = this.mDefaultTextColor | (-16777216);
                }
                m3822.f2824 = i2;
                m3822.m3546().show(getFragmentManager(), "color-picker-dialog");
                break;
            case R.id.text_reset_item /* 2131363598 */:
                onPositive = new ei1(this).title(R.string.confirm).content(R.string.q_reset_text_color_size).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new le1(this, 10));
                onPositive.show();
                break;
            case R.id.text_size_item /* 2131363600 */:
                onPositive = new ei1(this).cancelable(false);
                View inflate = getLayoutInflater().inflate(R.layout.seek_layout, (ViewGroup) null);
                SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.text_size_seekbar);
                seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.activity.ReadingActivity.2
                    public AnonymousClass2() {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar2, int i22, boolean z) {
                        ReadingActivity.this.mBody.setTextSize(ReadingActivity.getTextSize(i22));
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar2) {
                    }
                });
                seekBar.setMax(5);
                seekBar.setProgress(this.mTextSize);
                onPositive.customView(inflate, false);
                onPositive.title(getString(R.string.size));
                onPositive.positiveText(getString(R.string.action_ok));
                onPositive.onPositive(new x12(0, this, seekBar));
                onPositive.show();
                break;
            case R.id.tts_item /* 2131363688 */:
                try {
                    if (this.mTextToSpeech.isSpeaking()) {
                        this.mTextToSpeech.stop();
                    } else if (speak(this.mBody.getText().toString())) {
                        toggleTTSIcon(true, true);
                    } else {
                        d43.m4315(this, getString(R.string.some_error_occurred_try_again), 1);
                    }
                    break;
                } catch (Throwable th) {
                    d43.m4315(this, th.getMessage(), 1);
                    break;
                }
        }
        return super.onOptionsItemSelected(menuItem);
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
