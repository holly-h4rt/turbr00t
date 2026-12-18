package com.aspsine.multithreaddownload.util;

import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Scheduler {
    private boolean alarmClock;
    private int downLimit;
    private boolean enabled;
    private boolean notificationDisabled;
    private int retryCount;
    private String ringtone;
    private boolean sound;
    private boolean speedLimitEnabled;
    private int start;
    private int stop;
    private boolean vibration;
    private boolean wifi;
    private boolean wifiOff;
    private boolean wifiOn;

    public Scheduler() {
        this.enabled = false;
        this.alarmClock = false;
        this.wifi = true;
        this.wifiOn = false;
        this.wifiOff = false;
        this.notificationDisabled = false;
        this.vibration = false;
        this.sound = false;
        this.start = -1;
        this.stop = -1;
        this.ringtone = "";
        this.retryCount = -1;
        this.speedLimitEnabled = false;
        this.downLimit = 10240;
    }

    public Scheduler(boolean z, int i2, int i3, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str, int i4, boolean z9, int i5) {
        this.enabled = z;
        this.start = i2;
        this.stop = i3;
        this.alarmClock = z2;
        this.wifi = z3;
        this.wifiOn = z4;
        this.wifiOff = z5;
        this.notificationDisabled = z6;
        this.vibration = z7;
        this.sound = z8;
        this.ringtone = str;
        this.retryCount = i4;
        this.speedLimitEnabled = z9;
        this.downLimit = i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Scheduler scheduler = (Scheduler) obj;
            if (this.enabled == scheduler.enabled && this.start == scheduler.start && this.stop == scheduler.stop && this.alarmClock == scheduler.alarmClock && this.wifi == scheduler.wifi && this.wifiOn == scheduler.wifiOn && this.wifiOff == scheduler.wifiOff && this.notificationDisabled == scheduler.notificationDisabled && this.sound == scheduler.sound && d43.m4441(this.ringtone, scheduler.ringtone) && this.retryCount == scheduler.retryCount && this.speedLimitEnabled == scheduler.speedLimitEnabled && this.downLimit == scheduler.downLimit && this.vibration == scheduler.vibration) {
                return true;
            }
        }
        return false;
    }

    public int getDownLimit(boolean z) {
        if (!z || this.speedLimitEnabled) {
            return this.downLimit;
        }
        return -1;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public String getRingtone() {
        return this.ringtone;
    }

    public int getStart() {
        return this.start;
    }

    public int getStop() {
        return this.stop;
    }

    public boolean isAlarmClock() {
        return this.alarmClock;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isNotificationDisabled() {
        return this.notificationDisabled;
    }

    public boolean isSound() {
        return this.sound;
    }

    public boolean isSpeedLimitEnabled() {
        return this.speedLimitEnabled;
    }

    public boolean isValid() {
        int i2;
        return this.enabled && (i2 = this.start) >= 0 && i2 <= 1440;
    }

    public boolean isVibration() {
        return this.vibration;
    }

    public boolean isWifi() {
        return this.wifi;
    }

    public boolean isWifiOff() {
        return this.wifiOff;
    }

    public boolean isWifiOn() {
        return this.wifiOn;
    }

    public void setAlarmClock(boolean z) {
        this.alarmClock = z;
    }

    public void setDownLimit(int i2) {
        this.downLimit = i2;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setNotificationDisabled(boolean z) {
        this.notificationDisabled = z;
    }

    public void setRetryCount(int i2) {
        this.retryCount = i2;
    }

    public void setRingtone(String str) {
        this.ringtone = str;
    }

    public void setSound(boolean z) {
        this.sound = z;
    }

    public void setSpeedLimitEnabled(boolean z) {
        this.speedLimitEnabled = z;
    }

    public void setStart(int i2) {
        this.start = i2;
    }

    public void setStop(int i2) {
        this.stop = i2;
    }

    public void setVibration(boolean z) {
        this.vibration = z;
    }

    public void setWifi(boolean z) {
        this.wifi = z;
    }

    public void setWifiOff(boolean z) {
        this.wifiOff = z;
    }

    public void setWifiOn(boolean z) {
        this.wifiOn = z;
    }
}
