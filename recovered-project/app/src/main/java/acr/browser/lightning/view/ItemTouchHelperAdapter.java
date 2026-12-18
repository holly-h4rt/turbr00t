package acr.browser.lightning.view;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface ItemTouchHelperAdapter {
    boolean isItemViewSwipeEnabled();

    boolean isLongPressDragEnabled();

    boolean isMovable(int i2);

    default void onItemClear(int i2) {
    }

    void onItemDismiss(int i2);

    default void onItemDragMoved(int i2, float f, float f2) {
    }

    default void onItemDragStarted(int i2) {
    }

    void onItemIdle();

    boolean onItemMove(int i2, int i3);
}
