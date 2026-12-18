package idm.internet.download.manager.backup;

import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BackupScheduleConfig {
    private String backupPassword;
    private transient String cachedDecryptedPassword;
    private transient boolean decryptionDone;
    private Integer[] selectedDataCategories;
    private boolean unencryptedBrowserPasswordsConfirmed;
    private boolean enabled = false;
    private int intervalHours = 6;
    private int providerType = 0;
    private boolean wifiOnly = false;
    private int maxBackupsToKeep = 0;
    private int appAction = 0;

    public int getAppAction() {
        return this.appAction;
    }

    public String getDecryptedBackupPassword() {
        if (!this.decryptionDone) {
            String str = this.backupPassword;
            this.cachedDecryptedPassword = str != null ? d43.m4413(str) : null;
            this.decryptionDone = true;
        }
        return this.cachedDecryptedPassword;
    }

    public int getIntervalHours() {
        return this.intervalHours;
    }

    public int getMaxBackupsToKeep() {
        return this.maxBackupsToKeep;
    }

    public int getProviderType() {
        return this.providerType;
    }

    public Integer[] getSelectedDataCategories() {
        return this.selectedDataCategories;
    }

    public boolean hasSelectedDataCategory(int i2) {
        Integer[] numArr = this.selectedDataCategories;
        if (numArr == null) {
            return false;
        }
        for (Integer num : numArr) {
            if (num != null && num.intValue() == i2) {
                return true;
            }
        }
        return false;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isUnencryptedBrowserPasswordsConfirmed() {
        return this.unencryptedBrowserPasswordsConfirmed;
    }

    public boolean isWifiOnly() {
        return this.wifiOnly;
    }

    public void setAppAction(int i2) {
        this.appAction = i2;
    }

    public void setBackupPassword(String str) {
        this.backupPassword = str;
        getDecryptedBackupPassword();
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setIntervalHours(int i2) {
        this.intervalHours = i2;
    }

    public void setMaxBackupsToKeep(int i2) {
        this.maxBackupsToKeep = i2;
    }

    public void setProviderType(int i2) {
        this.providerType = i2;
    }

    public void setSelectedDataCategories(Integer[] numArr) {
        this.selectedDataCategories = numArr;
    }

    public void setUnencryptedBrowserPasswordsConfirmed(boolean z) {
        this.unencryptedBrowserPasswordsConfirmed = z;
    }

    public void setWifiOnly(boolean z) {
        this.wifiOnly = z;
    }
}
