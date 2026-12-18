package i;

import android.content.Context;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q80 extends Exception {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f12081;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f12082;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f12083;

    public q80(int i2, String str) {
        super(str);
        this.f12082 = i2;
        this.f12081 = str;
    }

    public q80(int i2, String str, Throwable th) {
        super(str, th);
        this.f12082 = i2;
        this.f12081 = str;
    }

    public q80(int i2, Throwable th) {
        super(th);
        this.f12082 = i2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m8369() {
        return this.f12081;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m8370() {
        return this.f12082;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02ff, code lost:
    
        if (r25.isMega() != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ed, code lost:
    
        if (r25.isMega() != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0249, code lost:
    
        if (r25.isMega() != false) goto L107;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0041. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0044. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x004a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x004d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m8371(Context context, boolean z, long j, DownloadInfo downloadInfo) {
        int i2;
        int i3;
        CharSequence concat;
        StringBuilder sb;
        StringBuilder sb2;
        String string;
        String str = this.f12081;
        int i4 = this.f12082;
        if (i4 == 110) {
            i2 = R.string.invalid_login_credentials_missing_browser_cookies;
        } else {
            if (i4 == 132) {
                if (j >= 2147483648L && !d43.m4271(context, downloadInfo.getDir())) {
                    return context.getString(R.string.err_use_phone_storage, "<b>" + context.getString(R.string.phone_storage) + "</b>");
                }
                boolean m4670 = d43.m4670(j, downloadInfo.getDir());
                i3 = R.string.error_creating_file;
                if (!m4670) {
                    concat = TextUtils.concat(context.getString(R.string.error_creating_file), ". ", context.getString(R.string.not_enough_space));
                    return concat.toString();
                }
                return context.getString(i3);
            }
            if (i4 != 138) {
                if (i4 == 159) {
                    concat = TextUtils.concat(context.getString(R.string.error_moving_file, downloadInfo.getFile()), "\n", context.getString(R.string.error_message), ": ", d43.m4429(str, getMessage(), q80.class.getName()));
                } else {
                    if (i4 == 171) {
                        boolean m46702 = d43.m4670(j, downloadInfo.getDir());
                        i3 = R.string.error_decrypting_file;
                        if (!m46702) {
                            concat = TextUtils.concat(context.getString(R.string.error_decrypting_file), ". ", context.getString(R.string.not_enough_space));
                        }
                        return context.getString(i3);
                    }
                    if (i4 != 172) {
                        switch (i4) {
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBar /* 117 */:
                                i2 = R.string.url_returned_webpage;
                                if (!z) {
                                    if (!d43.m4750(downloadInfo.getReferer(), downloadInfo.getRefererOriginal())) {
                                        break;
                                    } else {
                                        sb = new StringBuilder();
                                        sb.append(d43.m4519(context.getString(R.string.url_returned_webpage).trim(), ".").trim());
                                        sb.append(". ");
                                        sb.append(context.getString(R.string.login_drive_account, context.getString(R.string.app_name_browser)));
                                    }
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(d43.m4519(context.getString(R.string.url_returned_webpage).trim(), ".").trim());
                                    sb.append(" (");
                                    sb.append(context.getString(R.string.tap_open_browser));
                                    sb.append(")");
                                }
                                return sb.toString();
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                                return context.getString(R.string.not_enough_space);
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay /* 119 */:
                                sb2 = new StringBuilder();
                                sb2.append(d43.m4519(context.getString(R.string.write_permission_denied).trim(), ".").trim());
                                sb2.append(" (");
                                sb2.append(context.getString(R.string.tap_give_permission));
                                sb2.append(")");
                                return sb2.toString();
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor /* 120 */:
                                i2 = R.string.err_location_not_found;
                                break;
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor /* 121 */:
                                i2 = R.string.file_not_found_server;
                                break;
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                                boolean m4750 = d43.m4750(downloadInfo.getReferer(), downloadInfo.getRefererOriginal());
                                i3 = R.string.access_forbidden;
                                if (!m4750) {
                                    break;
                                } else {
                                    sb2 = new StringBuilder();
                                    sb2.append(d43.m4519(context.getString(R.string.access_forbidden).trim(), ".").trim());
                                    sb2.append(". ");
                                    string = context.getString(R.string.login_drive_account, context.getString(R.string.app_name_browser));
                                    sb2.append(string);
                                    return sb2.toString();
                                }
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor /* 123 */:
                                i2 = R.string.location_mounted_ro;
                                break;
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMajor /* 124 */:
                                i2 = R.string.err_connect_proxy;
                                break;
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor /* 125 */:
                                i2 = R.string.proxy_requires_auth;
                                break;
                            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowNoTitle /* 126 */:
                                i2 = R.string.invalid_login_credentials_proxy;
                                break;
                            case 127:
                                boolean m47502 = d43.m4750(downloadInfo.getReferer(), downloadInfo.getRefererOriginal());
                                i3 = R.string.download_link_expired;
                                if (!m47502) {
                                    break;
                                } else {
                                    sb2 = new StringBuilder();
                                    sb2.append(d43.m4519(context.getString(R.string.download_link_expired).trim(), ".").trim());
                                    sb2.append(". ");
                                    string = context.getString(R.string.login_drive_account, context.getString(R.string.app_name_browser));
                                    sb2.append(string);
                                    return sb2.toString();
                                }
                            case 128:
                                i2 = R.string.wifi_not_connected;
                                break;
                            case 129:
                                i2 = R.string.no_network_connection;
                                break;
                            default:
                                switch (i4) {
                                    case 140:
                                        i2 = R.string.torrent_already_downloading;
                                        break;
                                    case 141:
                                        i2 = R.string.torrent_already_finished;
                                        break;
                                    case 142:
                                        i2 = R.string.torrent_file_invalid;
                                        break;
                                    default:
                                        switch (i4) {
                                            case 145:
                                                if (j >= 2147483648L && !d43.m4271(context, downloadInfo.getDir())) {
                                                    concat = TextUtils.concat(context.getString(R.string.error_merging_file), ". ", context.getString(R.string.please_use_x_option_from_menu_item, context.getString(R.string.merge_file_on_x, context.getString(R.string.phone_storage))));
                                                    break;
                                                } else {
                                                    if (!d43.m4670(j, downloadInfo.getDir())) {
                                                        concat = TextUtils.concat(context.getString(R.string.error_merging_file), ". ", context.getString(R.string.not_enough_space));
                                                        break;
                                                    }
                                                    return context.getString(R.string.error_merging_file);
                                                }
                                            case 146:
                                                i2 = R.string.invalid_filename;
                                                break;
                                            case 147:
                                                i2 = R.string.invalid_filetype_from_server;
                                                break;
                                            case 148:
                                                return context.getString(R.string.download_stopped_battery_level_below_x, Integer.valueOf(d43.m4567(context).f11160));
                                            default:
                                                switch (i4) {
                                                    case 154:
                                                    case 156:
                                                        if (!d43.m4670(j, downloadInfo.getDir())) {
                                                            concat = TextUtils.concat(context.getString(R.string.error_merging_file), ". ", context.getString(R.string.not_enough_space));
                                                            break;
                                                        }
                                                        return context.getString(R.string.error_merging_file);
                                                    case 155:
                                                        break;
                                                    case 157:
                                                        i2 = R.string.access_denied_resume_later;
                                                        break;
                                                    default:
                                                        switch (i4) {
                                                            case 161:
                                                                return d43.m4429(str, getMessage(), context.getString(R.string.server_error));
                                                            case 162:
                                                                i2 = R.string.data_usage_exceeded_current_session_disable_limit_reset_session_or_increase_limit;
                                                                break;
                                                            case 163:
                                                                i2 = R.string.decryption_key_required_16_byte_base64_format;
                                                                break;
                                                            case 164:
                                                                i2 = R.string.decryption_key_not_found;
                                                                break;
                                                            case 165:
                                                                i2 = R.string.decryption_key_invalid;
                                                                break;
                                                            case 166:
                                                                return context.getString(R.string.x_token_expired_login_try_again, downloadInfo.isMega() ? "Mega" : d43.m4508(downloadInfo.getUri()));
                                                            case 167:
                                                                return context.getString(R.string.x_account_suspended_login_new_try_again, downloadInfo.isMega() ? "Mega" : d43.m4508(downloadInfo.getUri()));
                                                            case 168:
                                                                return context.getString(R.string.bandwidth_transfer_quota_exceeded_upgrade_or_login_new_try_again, downloadInfo.isMega() ? "Mega" : d43.m4750(downloadInfo.getReferer(), downloadInfo.getRefererOriginal()) ? "Google" : d43.m4508(downloadInfo.getUri()));
                                                            case 169:
                                                                i2 = R.string.unknown_error_try_later;
                                                                break;
                                                            default:
                                                                return d43.m4749(str) ? getMessage() : str;
                                                        }
                                                }
                                        }
                                }
                        }
                    } else {
                        i2 = R.string.file_deleted_resuming_will_corrupt;
                    }
                }
                return concat.toString();
            }
            i2 = R.string.torrent_file_missing;
        }
        return context.getString(i2);
    }
}
