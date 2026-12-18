package com.aspsine.multithreaddownload;

import android.text.TextUtils;
import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class GoogleDriveOAuthTokenInfo {

    @md2("a")
    @xh0
    private String accessToken;

    @md2("b")
    @xh0
    private long expiryEpoch;

    @md2("d")
    @xh0
    private String refreshToken;

    @md2("c")
    @xh0
    private long refreshTokenExpiryEpoch;

    public GoogleDriveOAuthTokenInfo() {
    }

    public GoogleDriveOAuthTokenInfo(String str, long j, long j2, String str2) {
        this.accessToken = str;
        this.expiryEpoch = j;
        this.refreshTokenExpiryEpoch = j2;
        this.refreshToken = str2;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public long getExpiryEpoch() {
        return this.expiryEpoch;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public long getRefreshTokenExpiryEpoch() {
        return this.refreshTokenExpiryEpoch;
    }

    public boolean isRefreshTokenExpired() {
        return !TextUtils.isEmpty(this.refreshToken) && this.refreshTokenExpiryEpoch > 0 && System.currentTimeMillis() > this.refreshTokenExpiryEpoch - 60000;
    }

    public boolean isTokenExpired() {
        return this.expiryEpoch > 0 && System.currentTimeMillis() > this.expiryEpoch - 60000;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setExpiryEpoch(long j) {
        this.expiryEpoch = j;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public void setRefreshTokenExpiryEpoch(long j) {
        this.refreshTokenExpiryEpoch = j;
    }
}
