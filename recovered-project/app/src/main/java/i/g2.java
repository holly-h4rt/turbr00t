package i;

import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ForwardingListener;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class g2 extends ForwardingListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ActionMenuItemView f5880;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f5880 = actionMenuItemView;
    }

    @Override // androidx.appcompat.widget.ForwardingListener
    public final ze2 getPopup() {
        h2 h2Var = this.f5880.f593;
        if (h2Var != null) {
            return h2Var.getPopup();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.ForwardingListener
    public final boolean onForwardingStarted() {
        ze2 popup;
        ActionMenuItemView actionMenuItemView = this.f5880;
        sk1 sk1Var = actionMenuItemView.f597;
        return sk1Var != null && sk1Var.invokeItem(actionMenuItemView.f595) && (popup = getPopup()) != null && popup.isShowing();
    }
}
