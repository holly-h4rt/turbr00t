package acr.browser.lightning.view;

import acr.browser.lightning.database.BookMarkItem;
import android.content.Context;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import i.d43;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BookmarkSort {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class CustomOrder implements Comparator<BookMarkItem> {
        private CustomOrder() {
        }

        public /* synthetic */ CustomOrder(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(BookMarkItem bookMarkItem, BookMarkItem bookMarkItem2) {
            if (bookMarkItem == null || bookMarkItem2 == null) {
                return 0;
            }
            if (bookMarkItem.getOrderId() == bookMarkItem2.getOrderId() || (bookMarkItem.getOrderId() < 0 && bookMarkItem2.getOrderId() < 0)) {
                return Long.compare(bookMarkItem2.getModifiedDate(), bookMarkItem.getModifiedDate());
            }
            if (bookMarkItem.getOrderId() < 0) {
                return 1;
            }
            if (bookMarkItem2.getOrderId() < 0) {
                return -1;
            }
            return Long.compare(bookMarkItem.getOrderId(), bookMarkItem2.getOrderId());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SortDateAsc implements Comparator<BookMarkItem> {
        private SortDateAsc() {
        }

        public /* synthetic */ SortDateAsc(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(BookMarkItem bookMarkItem, BookMarkItem bookMarkItem2) {
            if (bookMarkItem == null || bookMarkItem2 == null) {
                return 0;
            }
            return bookMarkItem.isFolder() == bookMarkItem2.isFolder() ? Long.compare(bookMarkItem.getModifiedDate(), bookMarkItem2.getModifiedDate()) : (!bookMarkItem.isFolder() ? d43.m4567(d43.f4112).f10950 : !d43.m4567(d43.f4112).f10950) ? -1 : 1;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SortDateDesc implements Comparator<BookMarkItem> {
        private SortDateDesc() {
        }

        public /* synthetic */ SortDateDesc(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(BookMarkItem bookMarkItem, BookMarkItem bookMarkItem2) {
            if (bookMarkItem == null || bookMarkItem2 == null) {
                return 0;
            }
            return bookMarkItem.isFolder() == bookMarkItem2.isFolder() ? Long.compare(bookMarkItem2.getModifiedDate(), bookMarkItem.getModifiedDate()) : (!bookMarkItem.isFolder() ? d43.m4567(d43.f4112).f10950 : !d43.m4567(d43.f4112).f10950) ? -1 : 1;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SortIgnoreCaseAsc implements Comparator<BookMarkItem> {
        final AlphanumComparator alphanumComparator;

        private SortIgnoreCaseAsc() {
            this.alphanumComparator = new AlphanumComparator();
        }

        public /* synthetic */ SortIgnoreCaseAsc(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(BookMarkItem bookMarkItem, BookMarkItem bookMarkItem2) {
            if (bookMarkItem == null || bookMarkItem2 == null) {
                return 0;
            }
            return bookMarkItem.isFolder() == bookMarkItem2.isFolder() ? this.alphanumComparator.compare(bookMarkItem.getTitle(), bookMarkItem2.getTitle()) : (!bookMarkItem.isFolder() ? d43.m4567(d43.f4112).f10950 : !d43.m4567(d43.f4112).f10950) ? -1 : 1;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SortIgnoreCaseDesc implements Comparator<BookMarkItem> {
        final AlphanumComparator alphanumComparator;

        private SortIgnoreCaseDesc() {
            this.alphanumComparator = new AlphanumComparator();
        }

        public /* synthetic */ SortIgnoreCaseDesc(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(BookMarkItem bookMarkItem, BookMarkItem bookMarkItem2) {
            if (bookMarkItem == null || bookMarkItem2 == null) {
                return 0;
            }
            return bookMarkItem.isFolder() == bookMarkItem2.isFolder() ? this.alphanumComparator.compare(bookMarkItem2.getTitle(), bookMarkItem.getTitle()) : (!bookMarkItem.isFolder() ? d43.m4567(d43.f4112).f10950 : !d43.m4567(d43.f4112).f10950) ? -1 : 1;
        }
    }

    public static void sort(Context context, List<BookMarkItem> list) {
        sort(context, list, d43.m4566(context).m7600(0, "bookmark_sort_index"));
    }

    public static void sort(Context context, List<BookMarkItem> list, int i2) {
        int i3 = 0;
        Collections.sort(list, i2 == 4 ? new CustomOrder(i3) : i2 == 3 ? new SortDateAsc(i3) : i2 == 2 ? new SortDateDesc(i3) : i2 == 1 ? new SortIgnoreCaseDesc(i3) : new SortIgnoreCaseAsc(i3));
    }
}
