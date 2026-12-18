package acr.browser.lightning.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class EllipsizingTextView extends ETextView {
    private final Pattern DEFAULT_END_PUNCTUATION;
    private CharSequence ELLIPSIS_TEXT_LESS;
    private CharSequence ELLIPSIS_TEXT_MORE;
    private final ConcurrentHashMap<String, EllipsizeListener> ellipsizeListeners;
    private boolean ellipsizeNeeded;
    private boolean enableLess;
    private Pattern endPunctuationPattern;
    private CharSequence fullText;
    private boolean isEllipsized;
    private boolean isStale;
    private float lineAdditionalVerticalPadding;
    private float lineSpacingMultiplier;
    private int maxLines;
    private int maxLinesInternal;
    private boolean programmaticChange;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface EllipsizeListener {
        void ellipsizeStateChanged(EllipsizingTextView ellipsizingTextView, String str, boolean z, boolean z2);
    }

    public EllipsizingTextView(Context context) {
        super(context);
        this.DEFAULT_END_PUNCTUATION = Pattern.compile("[.,…;:\\s]*$", 32);
        this.ellipsizeListeners = new ConcurrentHashMap<>();
        this.lineSpacingMultiplier = 1.0f;
        this.lineAdditionalVerticalPadding = 0.0f;
        this.maxLinesInternal = Integer.MAX_VALUE;
        this.enableLess = false;
        this.ellipsizeNeeded = true;
        init(context, null);
    }

    public EllipsizingTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.DEFAULT_END_PUNCTUATION = Pattern.compile("[.,…;:\\s]*$", 32);
        this.ellipsizeListeners = new ConcurrentHashMap<>();
        this.lineSpacingMultiplier = 1.0f;
        this.lineAdditionalVerticalPadding = 0.0f;
        this.maxLinesInternal = Integer.MAX_VALUE;
        this.enableLess = false;
        this.ellipsizeNeeded = true;
        init(context, attributeSet);
    }

    public EllipsizingTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.DEFAULT_END_PUNCTUATION = Pattern.compile("[.,…;:\\s]*$", 32);
        this.ellipsizeListeners = new ConcurrentHashMap<>();
        this.lineSpacingMultiplier = 1.0f;
        this.lineAdditionalVerticalPadding = 0.0f;
        this.maxLinesInternal = Integer.MAX_VALUE;
        this.enableLess = false;
        this.ellipsizeNeeded = true;
        init(context, attributeSet);
    }

    private Layout createWorkingLayout(CharSequence charSequence) {
        return new StaticLayout(charSequence, getPaint(), (getWidth() - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, this.lineSpacingMultiplier, this.lineAdditionalVerticalPadding, false);
    }

    private CharSequence getEllipsisStringLess() {
        CharSequence charSequence = this.ELLIPSIS_TEXT_LESS;
        if (charSequence != null) {
            return charSequence;
        }
        SpannableString spannableString = new SpannableString(getEllipsizedTextLess());
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.ellipsistextcolor)), 0, getEllipsizedTextLess().length(), 33);
        CharSequence concat = TextUtils.concat("…", spannableString);
        this.ELLIPSIS_TEXT_LESS = concat;
        return concat;
    }

    private CharSequence getEllipsisStringMore() {
        CharSequence charSequence = this.ELLIPSIS_TEXT_MORE;
        if (charSequence != null) {
            return charSequence;
        }
        SpannableString spannableString = new SpannableString(getEllipsizedTextMore());
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.ellipsistextcolor)), 0, getEllipsizedTextMore().length(), 33);
        CharSequence concat = TextUtils.concat("…", spannableString);
        this.ELLIPSIS_TEXT_MORE = concat;
        return concat;
    }

    private String getEllipsizedTextLess() {
        return getContext().getString(R.string.less).toLowerCase(getResources().getConfiguration().locale);
    }

    private String getEllipsizedTextMore() {
        return getContext().getString(R.string.more).toLowerCase(getResources().getConfiguration().locale);
    }

    private int getFullyVisibleLinesCount() {
        return (int) Math.ceil(((getHeight() - getPaddingTop()) - getPaddingBottom()) / createWorkingLayout("").getLineBottom(0));
    }

    private int getLinesCount() {
        if (!ellipsizingLastFullyVisibleLine()) {
            return this.maxLines;
        }
        int fullyVisibleLinesCount = getFullyVisibleLinesCount();
        if (fullyVisibleLinesCount == -1) {
            return 1;
        }
        return fullyVisibleLinesCount;
    }

    private void init(Context context, AttributeSet attributeSet) {
        super.setEllipsize(null);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.maxLines});
        int i2 = obtainStyledAttributes.getInt(0, Integer.MAX_VALUE);
        this.maxLinesInternal = i2;
        setMaxLines(i2);
        obtainStyledAttributes.recycle();
        setEndPunctuationPattern(this.DEFAULT_END_PUNCTUATION);
    }

    private void resetText() {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        int lastIndexOf;
        this.ellipsizeNeeded = true;
        CharSequence charSequence3 = this.fullText;
        Layout createWorkingLayout = createWorkingLayout(charSequence3);
        int linesCount = getLinesCount();
        if (ellipsizingLastFullyVisibleLine() || createWorkingLayout.getLineCount() <= linesCount) {
            if (!this.enableLess || createWorkingLayout.getLineCount() <= this.maxLinesInternal) {
                this.ellipsizeNeeded = false;
            } else if (charSequence3 instanceof Spanned) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence3);
                Matcher matcher = this.endPunctuationPattern.matcher(charSequence3);
                if (matcher.find()) {
                    spannableStringBuilder.replace(matcher.start(), charSequence3.length(), getEllipsisStringLess());
                }
                charSequence3 = spannableStringBuilder;
            } else {
                charSequence3 = TextUtils.concat(this.endPunctuationPattern.matcher(charSequence3).replaceFirst(""), getEllipsisStringLess());
            }
            charSequence = charSequence3;
            z = false;
        } else {
            CharSequence subSequence = this.fullText.subSequence(0, createWorkingLayout.getLineEnd(linesCount - 1));
            while (createWorkingLayout(TextUtils.concat(subSequence, getEllipsisStringMore())).getLineCount() > linesCount && (lastIndexOf = subSequence.toString().lastIndexOf(32)) != -1) {
                subSequence = subSequence.subSequence(0, lastIndexOf);
            }
            if (subSequence instanceof Spanned) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(subSequence);
                Matcher matcher2 = this.endPunctuationPattern.matcher(subSequence);
                charSequence2 = spannableStringBuilder2;
                if (matcher2.find()) {
                    spannableStringBuilder2.replace(matcher2.start(), subSequence.length(), getEllipsisStringMore());
                    charSequence2 = spannableStringBuilder2;
                }
            } else {
                charSequence2 = TextUtils.concat(this.endPunctuationPattern.matcher(subSequence).replaceFirst(""), getEllipsisStringMore());
            }
            z = true;
            charSequence = charSequence2;
        }
        if (!charSequence.equals(getText())) {
            this.programmaticChange = true;
            try {
                setText(charSequence);
            } finally {
                this.programmaticChange = false;
            }
        }
        this.isStale = false;
        if (z != this.isEllipsized) {
            this.isEllipsized = z;
        }
        for (Map.Entry<String, EllipsizeListener> entry : this.ellipsizeListeners.entrySet()) {
            entry.getValue().ellipsizeStateChanged(this, entry.getKey(), this.ellipsizeNeeded, z);
        }
    }

    public void addEllipsizeListener(String str, EllipsizeListener ellipsizeListener) {
        if (TextUtils.isEmpty(str) || ellipsizeListener == null) {
            throw null;
        }
        this.ellipsizeListeners.put(str, ellipsizeListener);
    }

    public boolean ellipsizingLastFullyVisibleLine() {
        return this.maxLines == Integer.MAX_VALUE;
    }

    @Override // android.widget.TextView
    public int getMaxLines() {
        return this.maxLines;
    }

    public boolean isEllipsizeNeeded() {
        return this.ellipsizeNeeded;
    }

    public boolean isEnableLess() {
        return this.enableLess;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.isStale) {
            resetText();
        }
        super.onDraw(canvas);
    }

    @Override // com.rengwuxian.materialedittext.ETextView, android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (ellipsizingLastFullyVisibleLine()) {
            this.isStale = true;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        if (this.programmaticChange) {
            return;
        }
        this.fullText = charSequence;
        this.isStale = true;
    }

    public void removeEllipsizeListener(String str) {
        this.ellipsizeListeners.remove(str);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
    }

    public void setEnableLess(boolean z) {
        this.enableLess = z;
    }

    public void setEndPunctuationPattern(Pattern pattern) {
        this.endPunctuationPattern = pattern;
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        this.lineAdditionalVerticalPadding = f;
        this.lineSpacingMultiplier = f2;
        super.setLineSpacing(f, f2);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i2) {
        super.setMaxLines(i2);
        this.maxLines = i2;
        this.isStale = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
        if (ellipsizingLastFullyVisibleLine()) {
            this.isStale = true;
        }
    }
}
