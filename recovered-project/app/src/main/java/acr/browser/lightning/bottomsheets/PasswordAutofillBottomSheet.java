package acr.browser.lightning.bottomsheets;

import acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet;
import acr.browser.lightning.database.passwords.PasswordEntry;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.y;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.d43;
import i.du1;
import i.ei1;
import i.hi1;
import i.li1;
import i.m30;
import i.mi1;
import i.n2;
import i.ox0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordAutofillBottomSheet {
    private static final int SUGGESTION_ACTION_MAX_WIDTH_DP = 170;
    private static final int SUGGESTION_ACTION_MIN_WIDTH_DP = 116;
    private static final int SUGGESTION_CHIP_HEIGHT_DP = 48;
    private static final int SUGGESTION_CHIP_HORIZONTAL_PADDING_DP = 10;
    private static final int SUGGESTION_CREDENTIAL_MAX_WIDTH_DP = 190;
    private static final int SUGGESTION_CREDENTIAL_MIN_WIDTH_DP = 112;
    private static final int SUGGESTION_STRIP_HEIGHT_DP = 56;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements SuggestionClick {
        final /* synthetic */ Callback val$callback;

        public AnonymousClass1(Callback callback) {
            r2 = callback;
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.SuggestionClick
        public void onCredentialSelected(PasswordEntry passwordEntry) {
            r2.onCredentialSelected(passwordEntry);
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.SuggestionClick
        public void onGeneratePassword() {
            r2.onGeneratePassword();
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.SuggestionClick
        public void onSaveAsNew() {
            SaveUpdateAction saveUpdateAction = SaveUpdateAction.this;
            if (saveUpdateAction != null) {
                saveUpdateAction.onClick();
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Api30Impl {
        private Api30Impl() {
        }

        public static void setStateDescription(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Api31Impl {
        private Api31Impl() {
        }

        public static void setHideOverlayWindows(Activity activity, boolean z) {
            activity.getWindow().setHideOverlayWindows(z);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface AutofillPrompt {
        void dismiss();

        void dismissAfterRendererGone();

        boolean isShowing();

        void setOnDismissListener(Runnable runnable);

        boolean updateEntries(List<PasswordEntry> list);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Callback {
        void onCredentialSelected(PasswordEntry passwordEntry);

        void onGeneratePassword();

        void onOpenPasswordManager();
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Colors {
        final int accent;
        final int background;
        final int buttonText;
        final int card;
        final int chipPrimaryBg;
        final int chipPrimaryText;
        final int selectedCard;
        final int stroke;
        final int text;

        private Colors(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.background = i2;
            this.card = i3;
            this.selectedCard = i4;
            this.text = i5;
            this.accent = i6;
            this.buttonText = i7;
            this.chipPrimaryBg = i8;
            this.chipPrimaryText = i9;
            this.stroke = i10;
        }

        private static int blend(int i2, int i3, float f) {
            float max = Math.max(0.0f, Math.min(1.0f, f));
            float f2 = 1.0f - max;
            return Color.argb(Color.alpha(i2), Math.round((Color.red(i3) * max) + (Color.red(i2) * f2)), Math.round((Color.green(i3) * max) + (Color.green(i2) * f2)), Math.round((Color.blue(i3) * max) + (Color.blue(i2) * f2)));
        }

        private static int colorOn(int i2) {
            return d43.m4712(i2, false) ? -1 : -16777216;
        }

        public static Colors from(Activity activity) {
            boolean m4716 = d43.m4716(activity);
            ox0 m4567 = d43.m4567(activity);
            int color = ContextCompat.getColor(activity, m4716 ? R.color.background_dark : R.color.background);
            int color2 = ContextCompat.getColor(activity, m4716 ? R.color.white : R.color.black);
            int intValue = m4567.m7860(Integer.valueOf(color)).intValue();
            int intValue2 = m4567.m7854(Integer.valueOf(color2)).intValue();
            int intValue3 = m4567.m7844(Integer.valueOf(ContextCompat.getColor(activity, R.color.primary))).intValue();
            boolean m4712 = d43.m4712(intValue, false);
            int blend = blend(intValue, intValue2, m4712 ? 0.1f : 0.045f);
            int blend2 = blend(blend, intValue3, m4712 ? 0.24f : 0.14f);
            int blend3 = blend(intValue, intValue2, m4712 ? 0.32f : 0.18f);
            int blend4 = blend(intValue, intValue3, m4712 ? 0.34f : 0.18f);
            return new Colors(intValue, blend, blend2, intValue2, intValue3, colorOn(intValue3), blend4, colorOn(blend4), blend3);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class CredentialChipAdapter extends m {
        private static final long SAVE_AS_NEW_CHIP_ID = -9223372036854775807L;
        private static final long SUGGEST_CHIP_ID = Long.MIN_VALUE;
        private final Activity activity;
        private final SuggestionClick click;
        private final Colors colors;
        private final String generateLabel;
        private final String saveAsNewLabel;
        private int selected;
        private final boolean showGenerate;
        private final boolean showSaveAsNew;
        private final List<PasswordEntry> entries = new ArrayList();
        private final List<String> labels = new ArrayList();
        private final List<String> accessibilityLabels = new ArrayList();

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static final class Holder extends y {
            final GradientDrawable normalBackground;
            final GradientDrawable selectedBackground;
            final TextView text;

            public Holder(TextView textView, GradientDrawable gradientDrawable, GradientDrawable gradientDrawable2) {
                super(textView);
                this.text = textView;
                this.normalBackground = gradientDrawable;
                this.selectedBackground = gradientDrawable2;
            }
        }

        public CredentialChipAdapter(Activity activity, List<PasswordEntry> list, Colors colors, boolean z, boolean z2, long j, SuggestionClick suggestionClick) {
            this.selected = -1;
            this.activity = activity;
            this.colors = colors;
            this.showGenerate = z;
            this.showSaveAsNew = z2;
            this.click = suggestionClick;
            this.generateLabel = activity.getString(R.string.pm_suggest_strong_password_short);
            this.saveAsNewLabel = activity.getString(R.string.pm_save_as_new);
            replaceEntrySnapshot(list);
            this.selected = findUniqueCredentialPositionById(j);
            setHasStableIds(true);
        }

        private int credentialIndexForPosition(int i2) {
            return i2 - leadingActionCount();
        }

        private void ensureItemFullyVisibleAfterLayout(RecyclerView recyclerView, int i2) {
            recyclerView.post(new c(this, recyclerView, i2, 0));
        }

        /* renamed from: ensurePositionFullyVisible */
        public void lambda$ensureItemFullyVisibleAfterLayout$4(RecyclerView recyclerView, int i2) {
            View findViewByPosition;
            r layoutManager = recyclerView.getLayoutManager();
            if (!(layoutManager instanceof LinearLayoutManager) || (findViewByPosition = ((LinearLayoutManager) layoutManager).findViewByPosition(i2)) == null) {
                return;
            }
            int paddingLeft = recyclerView.getPaddingLeft();
            int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            int left = findViewByPosition.getLeft() < paddingLeft ? findViewByPosition.getLeft() - paddingLeft : findViewByPosition.getRight() > width ? findViewByPosition.getRight() - width : 0;
            if (left != 0) {
                recyclerView.scrollBy(left, 0);
            }
        }

        private int findPositionByItemId(long j) {
            if (j == -1) {
                return -1;
            }
            boolean z = this.showSaveAsNew;
            if (z && j == SAVE_AS_NEW_CHIP_ID) {
                return 0;
            }
            if (this.showGenerate && j == SUGGEST_CHIP_ID) {
                return z ? 1 : 0;
            }
            for (int i2 = 0; i2 < this.entries.size(); i2++) {
                if (this.entries.get(i2).getId() == j) {
                    return i2 + leadingActionCount();
                }
            }
            return -1;
        }

        private int findUniqueCredentialPositionById(long j) {
            if (j == -1 || j == SUGGEST_CHIP_ID || j == SAVE_AS_NEW_CHIP_ID) {
                return -1;
            }
            int i2 = -1;
            for (int i3 = 0; i3 < this.entries.size(); i3++) {
                if (this.entries.get(i3).getId() == j) {
                    if (i2 != -1) {
                        return -1;
                    }
                    i2 = leadingActionCount() + i3;
                }
            }
            return i2;
        }

        private boolean hasDeletedCredential(List<PasswordEntry> list) {
            HashSet hashSet = new HashSet(list.size());
            for (PasswordEntry passwordEntry : list) {
                if (passwordEntry != null) {
                    hashSet.add(Long.valueOf(passwordEntry.getId()));
                }
            }
            for (PasswordEntry passwordEntry2 : this.entries) {
                if (passwordEntry2 == null || !hashSet.contains(Long.valueOf(passwordEntry2.getId()))) {
                    return true;
                }
            }
            return false;
        }

        private boolean hasSameCredentialContent(List<PasswordEntry> list) {
            if (this.entries.size() != list.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.entries.size(); i2++) {
                PasswordEntry passwordEntry = this.entries.get(i2);
                PasswordEntry passwordEntry2 = list.get(i2);
                if (passwordEntry.getId() != passwordEntry2.getId() || !TextUtils.equals(passwordEntry.getDomain(), passwordEntry2.getDomain()) || !TextUtils.equals(passwordEntry.getUsername(), passwordEntry2.getUsername()) || passwordEntry.isHttpsOnly() != passwordEntry2.isHttpsOnly() || !TextUtils.equals(passwordEntry.getEncryptedPayload(), passwordEntry2.getEncryptedPayload())) {
                    return false;
                }
            }
            return true;
        }

        private boolean hasSameIdentityOrder(List<PasswordEntry> list) {
            if (this.entries.size() != list.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.entries.size(); i2++) {
                if (this.entries.get(i2).getId() != list.get(i2).getId()) {
                    return false;
                }
            }
            return true;
        }

        private boolean isGeneratePosition(int i2) {
            return this.showGenerate && i2 == this.showSaveAsNew;
        }

        private boolean isSaveAsNewPosition(int i2) {
            return this.showSaveAsNew && i2 == 0;
        }

        private boolean isScrolledToHorizontalEnd(RecyclerView recyclerView) {
            int computeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
            int computeHorizontalScrollExtent = recyclerView.computeHorizontalScrollExtent();
            return computeHorizontalScrollRange > computeHorizontalScrollExtent && recyclerView.computeHorizontalScrollOffset() + computeHorizontalScrollExtent >= computeHorizontalScrollRange - PasswordAutofillBottomSheet.dp(this.activity, 2);
        }

        public /* synthetic */ void lambda$onBindViewHolder$0(Holder holder, View view) {
            int adapterPosition = holder.getAdapterPosition();
            if (adapterPosition != -1) {
                select(adapterPosition);
                if (isSaveAsNewPosition(adapterPosition)) {
                    this.click.onSaveAsNew();
                } else if (isGeneratePosition(adapterPosition)) {
                    this.click.onGeneratePassword();
                }
            }
        }

        public /* synthetic */ void lambda$onBindViewHolder$1(Holder holder, View view) {
            int adapterPosition = holder.getAdapterPosition();
            if (adapterPosition != -1) {
                select(adapterPosition);
                int credentialIndexForPosition = credentialIndexForPosition(adapterPosition);
                if (credentialIndexForPosition < 0 || credentialIndexForPosition >= this.entries.size()) {
                    return;
                }
                this.click.onCredentialSelected(this.entries.get(credentialIndexForPosition));
            }
        }

        public /* synthetic */ void lambda$scrollItemFullyVisible$2(RecyclerView recyclerView, int i2) {
            scrollToHorizontalEnd(recyclerView);
            lambda$ensureItemFullyVisibleAfterLayout$4(recyclerView, i2);
        }

        public /* synthetic */ void lambda$scrollItemFullyVisible$3(RecyclerView recyclerView, int i2) {
            r layoutManager = recyclerView.getLayoutManager();
            if (!(layoutManager instanceof LinearLayoutManager)) {
                recyclerView.scrollToPosition(i2);
                return;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int i3 = 1;
            if (i2 == getItemCount() - 1) {
                recyclerView.scrollToPosition(i2);
                recyclerView.post(new c(this, recyclerView, i2, i3));
            } else {
                linearLayoutManager.scrollToPositionWithOffset(i2, 0);
                ensureItemFullyVisibleAfterLayout(recyclerView, i2);
            }
        }

        private int leadingActionCount() {
            return (this.showSaveAsNew ? 1 : 0) + (this.showGenerate ? 1 : 0);
        }

        private void replaceEntrySnapshot(List<PasswordEntry> list) {
            this.entries.clear();
            this.labels.clear();
            this.accessibilityLabels.clear();
            this.entries.addAll(list);
            for (PasswordEntry passwordEntry : list) {
                this.labels.add(PasswordAutofillBottomSheet.credentialLabel(this.activity, passwordEntry));
                this.accessibilityLabels.add(PasswordAutofillBottomSheet.credentialAccessibilityLabel(this.activity, passwordEntry));
            }
        }

        private void scrollItemFullyVisible(RecyclerView recyclerView, int i2, boolean z) {
            int itemCount = getItemCount();
            if (itemCount > 0) {
                int max = z ? 0 : Math.max(0, Math.min(i2, itemCount - 1));
                recyclerView.stopScroll();
                recyclerView.post(new c(this, recyclerView, max, 2));
            }
        }

        private void scrollToHorizontalEnd(RecyclerView recyclerView) {
            int computeHorizontalScrollRange = (recyclerView.computeHorizontalScrollRange() - recyclerView.computeHorizontalScrollExtent()) - recyclerView.computeHorizontalScrollOffset();
            if (computeHorizontalScrollRange > 0) {
                recyclerView.scrollBy(computeHorizontalScrollRange, 0);
            }
        }

        private void select(int i2) {
            if (i2 != -1) {
                int i3 = this.selected;
                this.selected = i2;
                if (i3 != i2) {
                    if (i3 != -1) {
                        notifyItemChanged(i3);
                    }
                    notifyItemChanged(this.selected);
                }
            }
        }

        private long visibleItemId(RecyclerView recyclerView) {
            r layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                if (findFirstCompletelyVisibleItemPosition == -1) {
                    findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                }
                if (findFirstCompletelyVisibleItemPosition != -1 && findFirstCompletelyVisibleItemPosition < getItemCount()) {
                    return getItemId(findFirstCompletelyVisibleItemPosition);
                }
            }
            return -1L;
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.entries.size() + leadingActionCount();
        }

        @Override // androidx.recyclerview.widget.m
        public long getItemId(int i2) {
            if (isSaveAsNewPosition(i2)) {
                return SAVE_AS_NEW_CHIP_ID;
            }
            if (isGeneratePosition(i2)) {
                return SUGGEST_CHIP_ID;
            }
            int credentialIndexForPosition = credentialIndexForPosition(i2);
            if (credentialIndexForPosition < 0 || credentialIndexForPosition >= this.entries.size()) {
                return -1L;
            }
            return this.entries.get(credentialIndexForPosition).getId();
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemViewType(int i2) {
            return (isSaveAsNewPosition(i2) || isGeneratePosition(i2)) ? 0 : 1;
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(Holder holder, int i2) {
            TextView textView;
            d dVar;
            boolean isSaveAsNewPosition = isSaveAsNewPosition(i2);
            int i3 = R.string.pm_not_selected;
            if (isSaveAsNewPosition || isGeneratePosition(i2)) {
                holder.text.setActivated(i2 == this.selected);
                holder.text.setSelected(i2 == this.selected);
                String str = isSaveAsNewPosition(i2) ? this.saveAsNewLabel : this.generateLabel;
                holder.text.setText(str);
                holder.text.setContentDescription(str);
                if (Build.VERSION.SDK_INT >= 30) {
                    TextView textView2 = holder.text;
                    Activity activity = this.activity;
                    if (i2 == this.selected) {
                        i3 = R.string.pm_selected;
                    }
                    Api30Impl.setStateDescription(textView2, activity.getString(i3));
                }
                textView = holder.text;
                dVar = new d(0, this, holder);
            } else {
                PasswordAutofillBottomSheet.applyCredentialChipStyle(holder.text, this.colors, holder.normalBackground, holder.selectedBackground, i2 == this.selected);
                int credentialIndexForPosition = credentialIndexForPosition(i2);
                holder.text.setText(this.labels.get(credentialIndexForPosition));
                holder.text.setContentDescription(this.accessibilityLabels.get(credentialIndexForPosition));
                if (Build.VERSION.SDK_INT >= 30) {
                    TextView textView3 = holder.text;
                    Activity activity2 = this.activity;
                    if (i2 == this.selected) {
                        i3 = R.string.pm_selected;
                    }
                    Api30Impl.setStateDescription(textView3, activity2.getString(i3));
                }
                textView = holder.text;
                dVar = new d(1, this, holder);
            }
            textView.setOnClickListener(dVar);
        }

        @Override // androidx.recyclerview.widget.m
        public Holder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            GradientDrawable rounded;
            GradientDrawable rounded2;
            Colors colors = this.colors;
            if (i2 == 0) {
                rounded = PasswordAutofillBottomSheet.rounded(colors.chipPrimaryBg, PasswordAutofillBottomSheet.dp(this.activity, 8), this.colors.stroke, PasswordAutofillBottomSheet.dp(this.activity, 1));
                rounded2 = rounded;
            } else {
                rounded = PasswordAutofillBottomSheet.rounded(colors.card, PasswordAutofillBottomSheet.dp(this.activity, 8), this.colors.stroke, PasswordAutofillBottomSheet.dp(this.activity, 1));
                rounded2 = PasswordAutofillBottomSheet.rounded(this.colors.selectedCard, PasswordAutofillBottomSheet.dp(this.activity, 8), this.colors.accent, PasswordAutofillBottomSheet.dp(this.activity, 2));
            }
            Activity activity = this.activity;
            Colors colors2 = this.colors;
            ETextView actionChip = i2 == 0 ? PasswordAutofillBottomSheet.actionChip(activity, "", colors2, rounded) : PasswordAutofillBottomSheet.credentialChip(activity, "", colors2, rounded);
            actionChip.setMinWidth(PasswordAutofillBottomSheet.dp(this.activity, i2 == 0 ? 116 : 112));
            actionChip.setMaxWidth(PasswordAutofillBottomSheet.dp(this.activity, i2 == 0 ? PasswordAutofillBottomSheet.SUGGESTION_ACTION_MAX_WIDTH_DP : PasswordAutofillBottomSheet.SUGGESTION_CREDENTIAL_MAX_WIDTH_DP));
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, PasswordAutofillBottomSheet.dp(this.activity, 48));
            layoutParams.setMarginEnd(PasswordAutofillBottomSheet.dp(this.activity, 6));
            actionChip.setLayoutParams(layoutParams);
            return new Holder(actionChip, rounded, rounded2);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x007a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void replaceEntriesKeepingVisibleItem(RecyclerView recyclerView, List<PasswordEntry> list) {
            boolean z;
            int i2 = this.selected;
            int i3 = 0;
            boolean z2 = (i2 == -1 || isSaveAsNewPosition(i2) || isGeneratePosition(this.selected)) ? false : true;
            int i4 = this.selected;
            long itemId = i4 == -1 ? -1L : getItemId(i4);
            long visibleItemId = visibleItemId(recyclerView);
            if (itemId != -1) {
                visibleItemId = itemId;
            }
            int findPositionByItemId = findPositionByItemId(visibleItemId);
            boolean isScrolledToHorizontalEnd = isScrolledToHorizontalEnd(recyclerView);
            boolean z3 = itemId != -1 && findPositionByItemId == getItemCount() - 1;
            boolean z4 = list.size() > this.entries.size();
            boolean hasSameIdentityOrder = hasSameIdentityOrder(list);
            if (hasSameIdentityOrder) {
                if (hasSameCredentialContent(list)) {
                    return;
                }
            } else if (hasDeletedCredential(list)) {
                z = true;
                replaceEntrySnapshot(list);
                this.selected = !z2 ? findUniqueCredentialPositionById(itemId) : findPositionByItemId(itemId);
                notifyDataSetChanged();
                if (!z) {
                    scrollItemFullyVisible(recyclerView, 0, true);
                    return;
                }
                if (hasSameIdentityOrder) {
                    return;
                }
                if (z4 && (isScrolledToHorizontalEnd || z3)) {
                    scrollItemFullyVisible(recyclerView, getItemCount() - 1, false);
                    return;
                }
                int findPositionByItemId2 = findPositionByItemId(visibleItemId);
                boolean z5 = visibleItemId != -1 && findPositionByItemId2 == -1;
                if (!z5 && findPositionByItemId2 != -1) {
                    i3 = findPositionByItemId2;
                }
                if (z5 || findPositionByItemId != i3 || i3 == getItemCount() - 1) {
                    scrollItemFullyVisible(recyclerView, i3, z5);
                    return;
                } else {
                    ensureItemFullyVisibleAfterLayout(recyclerView, i3);
                    return;
                }
            }
            z = false;
            replaceEntrySnapshot(list);
            this.selected = !z2 ? findUniqueCredentialPositionById(itemId) : findPositionByItemId(itemId);
            notifyDataSetChanged();
            if (!z) {
            }
        }

        public void revealInitialSelection(RecyclerView recyclerView) {
            int i2 = this.selected;
            if (i2 != -1) {
                scrollItemFullyVisible(recyclerView, i2, false);
            }
        }

        public boolean showsLeadingAction() {
            return this.showGenerate || this.showSaveAsNew;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface NewAccountAction {
        CharSequence onSave(String str);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class NewAccountDialogPrompt implements AutofillPrompt, hi1, DialogInterface.OnDismissListener {
        private NewAccountAction action;
        private Activity activity;
        private mi1 dialog;
        private boolean dismissed;
        private Runnable onDismiss;
        private boolean submitting;
        private MaterialEditText usernameInput;

        public NewAccountDialogPrompt(Activity activity, NewAccountAction newAccountAction) {
            this.activity = activity;
            this.action = newAccountAction;
        }

        public void bind(mi1 mi1Var) {
            this.dialog = mi1Var;
            this.usernameInput = mi1Var.f9660;
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public void dismiss() {
            mi1 mi1Var = this.dialog;
            if (this.dismissed || mi1Var == null) {
                return;
            }
            mi1Var.dismiss();
            if (mi1Var.isShowing() || this.dismissed) {
                return;
            }
            onDismiss(mi1Var);
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public void dismissAfterRendererGone() {
            dismiss();
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public boolean isShowing() {
            mi1 mi1Var = this.dialog;
            return (this.dismissed || mi1Var == null || !mi1Var.isShowing()) ? false : true;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (this.dismissed) {
                return;
            }
            this.dismissed = true;
            this.submitting = false;
            MaterialEditText materialEditText = this.usernameInput;
            if (materialEditText != null) {
                if (materialEditText.getText() != null) {
                    materialEditText.getText().clear();
                }
                materialEditText.setError(null);
            }
            this.usernameInput = null;
            this.action = null;
            this.dialog = null;
            Activity activity = this.activity;
            this.activity = null;
            if (activity != null) {
                PasswordAutofillBottomSheet.setHideOverlayWindows(activity, false);
            }
            Runnable runnable = this.onDismiss;
            this.onDismiss = null;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // i.hi1
        public void onInput(mi1 mi1Var, CharSequence charSequence) {
            NewAccountAction newAccountAction = this.action;
            if (this.dismissed || this.submitting || mi1Var != this.dialog || newAccountAction == null) {
                return;
            }
            this.submitting = true;
            MaterialEditText materialEditText = this.usernameInput;
            if (materialEditText != null) {
                try {
                    materialEditText.setError(null);
                } finally {
                    this.submitting = false;
                }
            }
            CharSequence onSave = newAccountAction.onSave(charSequence == null ? "" : charSequence.toString());
            if (!this.dismissed) {
                if (onSave == null) {
                    dismiss();
                } else if (materialEditText != null) {
                    materialEditText.setError(onSave);
                    materialEditText.requestFocus();
                }
            }
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public void setOnDismissListener(Runnable runnable) {
            this.onDismiss = runnable;
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public boolean updateEntries(List<PasswordEntry> list) {
            return false;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface SaveUpdateAction {
        void onClick();
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class StripPrompt implements AutofillPrompt {
        private final Activity activity;
        private CredentialChipAdapter adapter;
        private RecyclerView list;
        private Runnable onDismiss;
        private final FrameLayout parent;
        private boolean showing = true;
        private final View strip;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet$StripPrompt$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 implements View.OnAttachStateChangeListener {
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                StripPrompt.this.dismiss();
            }
        }

        private StripPrompt(FrameLayout frameLayout, View view, Activity activity) {
            this.parent = frameLayout;
            this.strip = view;
            this.activity = activity;
        }

        public static StripPrompt attach(Activity activity, FrameLayout frameLayout, View view, int i2) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i2, 80);
            PasswordAutofillBottomSheet.setHideOverlayWindows(activity, true);
            try {
                frameLayout.addView(view, layoutParams);
                StripPrompt stripPrompt = new StripPrompt(frameLayout, view, activity);
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.StripPrompt.1
                    public AnonymousClass1() {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view2) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view2) {
                        StripPrompt.this.dismiss();
                    }
                });
                frameLayout.setVisibility(0);
                return stripPrompt;
            } catch (RuntimeException e) {
                PasswordAutofillBottomSheet.setHideOverlayWindows(activity, false);
                throw e;
            }
        }

        public void attachList(RecyclerView recyclerView, CredentialChipAdapter credentialChipAdapter) {
            this.list = recyclerView;
            this.adapter = credentialChipAdapter;
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public void dismiss() {
            if (this.showing) {
                this.showing = false;
                try {
                    ViewParent parent = this.strip.getParent();
                    FrameLayout frameLayout = this.parent;
                    if (parent == frameLayout) {
                        frameLayout.removeView(this.strip);
                    }
                    Runnable runnable = this.onDismiss;
                    if (runnable != null) {
                        runnable.run();
                    }
                } finally {
                    if (this.parent.getChildCount() == 0) {
                        this.parent.setVisibility(8);
                    }
                    if (this.strip.getParent() != this.parent) {
                        PasswordAutofillBottomSheet.setHideOverlayWindows(this.activity, false);
                    }
                }
            }
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public void dismissAfterRendererGone() {
            dismiss();
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public boolean isShowing() {
            if (this.showing) {
                ViewParent parent = this.strip.getParent();
                FrameLayout frameLayout = this.parent;
                if (parent == frameLayout && frameLayout.getVisibility() == 0 && this.strip.getVisibility() == 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public void setOnDismissListener(Runnable runnable) {
            this.onDismiss = runnable;
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.AutofillPrompt
        public boolean updateEntries(List<PasswordEntry> list) {
            CredentialChipAdapter credentialChipAdapter;
            if (!isShowing() || this.list == null || (credentialChipAdapter = this.adapter) == null) {
                return false;
            }
            if (credentialChipAdapter.showsLeadingAction() || !list.isEmpty()) {
                this.adapter.replaceEntriesKeepingVisibleItem(this.list, list);
                return true;
            }
            dismiss();
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class StripRelayoutTapListener implements View.OnTouchListener {
        private float downRawX;
        private float downRawY;
        private View downStrip;
        private int downStripTop;
        private boolean tracking;

        private StripRelayoutTapListener() {
        }

        public /* synthetic */ StripRelayoutTapListener(int i2) {
            this();
        }

        private void clear() {
            this.tracking = false;
            this.downStrip = null;
        }

        private static View findStripRoot(View view) {
            while (view != null) {
                if (view.getId() == R.id.pm_suggestion_strip_root) {
                    return view;
                }
                if (!(view.getParent() instanceof View)) {
                    break;
                }
                view = (View) view.getParent();
            }
            return null;
        }

        private boolean movedBeyondTouchSlop(View view, MotionEvent motionEvent) {
            float rawX = motionEvent.getRawX() - this.downRawX;
            float rawY = motionEvent.getRawY() - this.downRawY;
            int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            return (rawY * rawY) + (rawX * rawX) > ((float) (scaledTouchSlop * scaledTouchSlop));
        }

        private boolean shouldRecoverClick(View view, MotionEvent motionEvent) {
            View findStripRoot;
            if (!this.tracking || movedBeyondTouchSlop(view, motionEvent) || !view.isAttachedToWindow() || !view.isShown() || !view.isEnabled() || !view.isClickable() || (findStripRoot = findStripRoot(view)) == null || findStripRoot != this.downStrip || !findStripRoot.isShown()) {
                return false;
            }
            int[] iArr = new int[2];
            findStripRoot.getLocationOnScreen(iArr);
            return iArr[1] != this.downStripTop;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (PasswordAutofillBottomSheet.isObscuredTouchFlags(motionEvent.getFlags())) {
                clear();
                view.setPressed(false);
                return true;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                View findStripRoot = findStripRoot(view);
                if (findStripRoot != null) {
                    int[] iArr = new int[2];
                    findStripRoot.getLocationOnScreen(iArr);
                    this.downStrip = findStripRoot;
                    this.downRawX = motionEvent.getRawX();
                    this.downRawY = motionEvent.getRawY();
                    this.downStripTop = iArr[1];
                    this.tracking = true;
                }
            } else if (actionMasked == 1) {
                boolean shouldRecoverClick = shouldRecoverClick(view, motionEvent);
                clear();
                if (shouldRecoverClick) {
                    view.setPressed(false);
                    return view.performClick();
                }
            } else if (actionMasked == 2 ? !(!this.tracking || !movedBeyondTouchSlop(view, motionEvent)) : !(actionMasked != 3 && actionMasked != 5)) {
                clear();
            }
            return false;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface SuggestionClick {
        void onCredentialSelected(PasswordEntry passwordEntry);

        void onGeneratePassword();

        void onSaveAsNew();
    }

    private PasswordAutofillBottomSheet() {
    }

    public static ETextView actionChip(Activity activity, String str, Colors colors, GradientDrawable gradientDrawable) {
        ETextView eTextView = (ETextView) activity.getLayoutInflater().inflate(R.layout.row_password_suggestion_chip, (ViewGroup) null, false);
        eTextView.setText(str);
        eTextView.setTextColor(colors.chipPrimaryText);
        eTextView.setTypeface(Typeface.DEFAULT, 1);
        eTextView.setClickable(true);
        eTextView.setFocusable(true);
        eTextView.setPadding(dp(activity, 10), 0, dp(activity, 10), 0);
        eTextView.setBackground(gradientDrawable);
        preserveTapAcrossStripRelayout(eTextView);
        return eTextView;
    }

    public static void applyCredentialChipStyle(TextView textView, Colors colors, GradientDrawable gradientDrawable, GradientDrawable gradientDrawable2, boolean z) {
        textView.setActivated(z);
        textView.setSelected(z);
        textView.setTextColor(colors.text);
        if (z) {
            gradientDrawable = gradientDrawable2;
        }
        textView.setBackground(gradientDrawable);
    }

    private static void configureManagerButton(Activity activity, ImageView imageView, Callback callback) {
        imageView.setContentDescription(activity.getString(R.string.pm_open_password_manager));
        imageView.setClickable(true);
        imageView.setFocusable(true);
        imageView.setOnClickListener(new n2(callback, 12));
        preserveTapAcrossStripRelayout(imageView);
    }

    public static String credentialAccessibilityLabel(Activity activity, PasswordEntry passwordEntry) {
        boolean isEmpty = TextUtils.isEmpty(passwordEntry.getUsername());
        boolean hasStoredPassword = passwordEntry.hasStoredPassword();
        return !isEmpty ? hasStoredPassword ? activity.getString(R.string.pm_credential_password_available, passwordEntry.getUsername()) : passwordEntry.getUsername() : hasStoredPassword ? activity.getString(R.string.pm_password_available) : passwordEntry.getDomain();
    }

    public static ETextView credentialChip(Activity activity, String str, Colors colors, GradientDrawable gradientDrawable) {
        ETextView eTextView = (ETextView) activity.getLayoutInflater().inflate(R.layout.row_password_credential_chip, (ViewGroup) null, false);
        eTextView.setText(str);
        eTextView.setTextColor(colors.text);
        eTextView.setClickable(true);
        eTextView.setFocusable(true);
        eTextView.setPadding(dp(activity, 10), 0, dp(activity, 10), 0);
        eTextView.setBackground(gradientDrawable);
        preserveTapAcrossStripRelayout(eTextView);
        return eTextView;
    }

    public static String credentialLabel(Activity activity, PasswordEntry passwordEntry) {
        boolean isEmpty = TextUtils.isEmpty(passwordEntry.getUsername());
        boolean hasStoredPassword = passwordEntry.hasStoredPassword();
        if (isEmpty) {
            return hasStoredPassword ? activity.getString(R.string.pm_masked_password) : passwordEntry.getDomain();
        }
        if (!hasStoredPassword) {
            return passwordEntry.getUsername();
        }
        return passwordEntry.getUsername() + "  " + activity.getString(R.string.pm_masked_password);
    }

    public static int dp(Activity activity, int i2) {
        return Math.round(i2 * activity.getResources().getDisplayMetrics().density);
    }

    public static boolean isObscuredTouchFlags(int i2) {
        return (i2 & 3) != 0;
    }

    public static /* synthetic */ boolean lambda$protectSensitiveAction$4(View view, MotionEvent motionEvent) {
        return isObscuredTouchFlags(motionEvent.getFlags());
    }

    public static /* synthetic */ void lambda$showSaveUpdateStrip$2(StripPrompt stripPrompt, SaveUpdateAction saveUpdateAction, View view) {
        stripPrompt.dismiss();
        saveUpdateAction.onClick();
    }

    private static int measureStripHeight(Activity activity, ViewGroup viewGroup, View view) {
        int width = viewGroup.getWidth();
        if (width <= 0) {
            width = activity.getResources().getDisplayMetrics().widthPixels;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), 0);
        return view.getMeasuredHeight();
    }

    private static void preserveTapAcrossStripRelayout(View view) {
        view.setOnTouchListener(new StripRelayoutTapListener(0));
    }

    private static void protectSensitiveAction(View view) {
        if (view != null) {
            view.setFilterTouchesWhenObscured(true);
            view.setOnTouchListener(new du1(0));
        }
    }

    public static GradientDrawable rounded(int i2, float f, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(f);
        if (i4 > 0) {
            gradientDrawable.setStroke(i4, i3);
        }
        return gradientDrawable;
    }

    public static void setHideOverlayWindows(Activity activity, boolean z) {
        if (Build.VERSION.SDK_INT >= 31) {
            Api31Impl.setHideOverlayWindows(activity, z);
        }
    }

    public static AutofillPrompt showNewAccountDialog(Activity activity, String str, NewAccountAction newAccountAction) {
        final NewAccountDialogPrompt newAccountDialogPrompt = new NewAccountDialogPrompt(activity, newAccountAction);
        mi1 build = new ei1(activity).title(R.string.pm_save_as_new).content(activity.getString(R.string.pm_save_as_new_message, str)).inputType(33).inputRange(0, 500).input((CharSequence) activity.getString(R.string.pm_username_optional), (CharSequence) null, true, (hi1) newAccountDialogPrompt).positiveText(R.string.action_save).negativeText(R.string.action_cancel).autoDismiss(false).onNegative(new li1() { // from class: acr.browser.lightning.bottomsheets.a
            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                PasswordAutofillBottomSheet.NewAccountDialogPrompt.this.dismiss();
            }
        }).dismissListener(newAccountDialogPrompt).build();
        newAccountDialogPrompt.bind(build);
        protectSensitiveAction(build.f9660);
        protectSensitiveAction(build.m7293(m30.f9336));
        protectSensitiveAction(build.m7293(m30.f9339));
        setHideOverlayWindows(activity, true);
        build.show();
        if (build.isShowing()) {
            return newAccountDialogPrompt;
        }
        newAccountDialogPrompt.onDismiss(build);
        return null;
    }

    public static AutofillPrompt showSaveUpdateStrip(Activity activity, WebView webView, CharSequence charSequence, CharSequence charSequence2, SaveUpdateAction saveUpdateAction) {
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.pm_strip_container);
        if (frameLayout == null || !(webView.getParent() instanceof FrameLayout)) {
            return null;
        }
        Colors from = Colors.from(activity);
        LinearLayout linearLayout = (LinearLayout) activity.getLayoutInflater().inflate(R.layout.strip_password_save_update, (ViewGroup) frameLayout, false);
        linearLayout.setBackgroundColor(from.background);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(false);
        linearLayout.setElevation(dp(activity, 8));
        TextView textView = (TextView) linearLayout.findViewById(R.id.pm_save_update_message);
        ImageView imageView = (ImageView) linearLayout.findViewById(R.id.pm_save_update_close);
        ETextView eTextView = (ETextView) linearLayout.findViewById(R.id.pm_save_update_action);
        textView.setText(charSequence);
        textView.setTextColor(from.text);
        eTextView.setText(charSequence2);
        eTextView.setTextColor(from.buttonText);
        eTextView.getBackground().mutate().setTint(from.accent);
        final StripPrompt attach = StripPrompt.attach(activity, frameLayout, linearLayout, measureStripHeight(activity, frameLayout, linearLayout));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: acr.browser.lightning.bottomsheets.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordAutofillBottomSheet.StripPrompt.this.dismiss();
            }
        });
        protectSensitiveAction(imageView);
        eTextView.setOnClickListener(new d(2, attach, saveUpdateAction));
        protectSensitiveAction(eTextView);
        return attach;
    }

    public static AutofillPrompt showSuggestionStrip(Activity activity, WebView webView, String str, List<PasswordEntry> list, boolean z, Callback callback) {
        return showSuggestionStrip(activity, webView, str, list, z, callback, null);
    }

    public static AutofillPrompt showSuggestionStrip(Activity activity, WebView webView, String str, List<PasswordEntry> list, boolean z, Callback callback, SaveUpdateAction saveUpdateAction) {
        return showSuggestionStrip(activity, webView, str, list, z, callback, saveUpdateAction, -1L);
    }

    public static AutofillPrompt showSuggestionStrip(Activity activity, WebView webView, String str, List<PasswordEntry> list, boolean z, Callback callback, SaveUpdateAction saveUpdateAction, long j) {
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.pm_strip_container);
        if (frameLayout == null || !(webView.getParent() instanceof FrameLayout)) {
            return null;
        }
        Colors from = Colors.from(activity);
        LinearLayout linearLayout = (LinearLayout) activity.getLayoutInflater().inflate(R.layout.strip_password_suggestions, (ViewGroup) frameLayout, false);
        linearLayout.setBackgroundColor(from.background);
        linearLayout.setElevation(dp(activity, 8));
        StripPrompt attach = StripPrompt.attach(activity, frameLayout, linearLayout, dp(activity, 56));
        CredentialChipAdapter credentialChipAdapter = new CredentialChipAdapter(activity, list, from, z, saveUpdateAction != null, j, new SuggestionClick() { // from class: acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.1
            final /* synthetic */ Callback val$callback;

            public AnonymousClass1(Callback callback2) {
                r2 = callback2;
            }

            @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.SuggestionClick
            public void onCredentialSelected(PasswordEntry passwordEntry) {
                r2.onCredentialSelected(passwordEntry);
            }

            @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.SuggestionClick
            public void onGeneratePassword() {
                r2.onGeneratePassword();
            }

            @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.SuggestionClick
            public void onSaveAsNew() {
                SaveUpdateAction saveUpdateAction2 = SaveUpdateAction.this;
                if (saveUpdateAction2 != null) {
                    saveUpdateAction2.onClick();
                }
            }
        });
        RecyclerView recyclerView = (RecyclerView) linearLayout.findViewById(R.id.pm_suggestion_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        recyclerView.setFocusable(false);
        recyclerView.setDescendantFocusability(262144);
        recyclerView.setHasFixedSize(true);
        recyclerView.setHorizontalScrollBarEnabled(false);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(credentialChipAdapter);
        recyclerView.setOverScrollMode(2);
        credentialChipAdapter.revealInitialSelection(recyclerView);
        attach.attachList(recyclerView, credentialChipAdapter);
        configureManagerButton(activity, (ImageView) linearLayout.findViewById(R.id.pm_suggestion_manager), callback2);
        return attach;
    }
}
