package acr.browser.lightning.view;

import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class HideElementLongPressCapture {
    private boolean closed;
    private long deadlineUptime;
    private String pendingToken;
    private String readyDocument;
    private boolean requiresMetadata;
    private long touchDownTime;
    final String nonce = UUID.randomUUID().toString();
    private int readyGeneration = -1;

    public synchronized boolean arm(String str, int i2, boolean z, long j, long j2) {
        if (!isReady(i2)) {
            return false;
        }
        this.pendingToken = str;
        this.requiresMetadata = z;
        this.touchDownTime = j;
        this.deadlineUptime = j2;
        this.closed = false;
        return true;
    }

    public synchronized String claim(String str, String str2, boolean z, boolean z2, ElementHitPoint elementHitPoint, long j) {
        String str3;
        String str4;
        String str5;
        if (!this.nonce.equals(str) || this.pendingToken == null || (str4 = this.readyDocument) == null || ((z && !str4.equals(str2)) || (this.requiresMetadata && !z2))) {
            str3 = null;
        } else if (this.closed || j >= this.deadlineUptime || elementHitPoint == null || elementHitPoint.mainFrame != z || (str5 = elementHitPoint.document) == null || !str5.equals(str2) || !elementHitPoint.isLongPress(this.touchDownTime, j)) {
            str3 = "";
        } else {
            this.closed = true;
            str3 = this.pendingToken;
        }
        return str3;
    }

    public synchronized void clear(String str) {
        if (str.equals(this.pendingToken)) {
            this.closed = true;
        }
    }

    public synchronized boolean isCurrentDocument(ElementHitPoint elementHitPoint) {
        boolean z;
        String str = this.readyDocument;
        if (str != null) {
            z = str.equals(elementHitPoint.document);
        }
        return z;
    }

    public synchronized boolean isReady(int i2) {
        boolean z;
        if (this.readyDocument != null) {
            z = this.readyGeneration == i2;
        }
        return z;
    }

    public synchronized void ready(int i2, String str) {
        this.readyGeneration = i2;
        this.readyDocument = str;
    }

    public synchronized void reset() {
        this.readyGeneration = -1;
        this.readyDocument = null;
        this.pendingToken = null;
    }
}
