package com.dropbox.core.v2.teamlog;

import acr.browser.lightning.view.Barcode;
import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.google.android.material.card.MaterialCardViewHelper;
import i.cu1;
import i.d61;
import i.f61;
import i.m31;
import i.o61;
import i.w51;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public enum EventTypeArg {
    ADMIN_ALERTING_ALERT_STATE_CHANGED,
    ADMIN_ALERTING_CHANGED_ALERT_CONFIG,
    ADMIN_ALERTING_TRIGGERED_ALERT,
    RANSOMWARE_RESTORE_PROCESS_COMPLETED,
    RANSOMWARE_RESTORE_PROCESS_STARTED,
    APP_BLOCKED_BY_PERMISSIONS,
    APP_LINK_TEAM,
    APP_LINK_USER,
    APP_UNLINK_TEAM,
    APP_UNLINK_USER,
    INTEGRATION_CONNECTED,
    INTEGRATION_DISCONNECTED,
    FILE_ADD_COMMENT,
    FILE_CHANGE_COMMENT_SUBSCRIPTION,
    FILE_DELETE_COMMENT,
    FILE_EDIT_COMMENT,
    FILE_LIKE_COMMENT,
    FILE_RESOLVE_COMMENT,
    FILE_UNLIKE_COMMENT,
    FILE_UNRESOLVE_COMMENT,
    GOVERNANCE_POLICY_ADD_FOLDERS,
    GOVERNANCE_POLICY_ADD_FOLDER_FAILED,
    GOVERNANCE_POLICY_CONTENT_DISPOSED,
    GOVERNANCE_POLICY_CREATE,
    GOVERNANCE_POLICY_DELETE,
    GOVERNANCE_POLICY_EDIT_DETAILS,
    GOVERNANCE_POLICY_EDIT_DURATION,
    GOVERNANCE_POLICY_EXPORT_CREATED,
    GOVERNANCE_POLICY_EXPORT_REMOVED,
    GOVERNANCE_POLICY_REMOVE_FOLDERS,
    GOVERNANCE_POLICY_REPORT_CREATED,
    GOVERNANCE_POLICY_ZIP_PART_DOWNLOADED,
    LEGAL_HOLDS_ACTIVATE_A_HOLD,
    LEGAL_HOLDS_ADD_MEMBERS,
    LEGAL_HOLDS_CHANGE_HOLD_DETAILS,
    LEGAL_HOLDS_CHANGE_HOLD_NAME,
    LEGAL_HOLDS_EXPORT_A_HOLD,
    LEGAL_HOLDS_EXPORT_CANCELLED,
    LEGAL_HOLDS_EXPORT_DOWNLOADED,
    LEGAL_HOLDS_EXPORT_REMOVED,
    LEGAL_HOLDS_RELEASE_A_HOLD,
    LEGAL_HOLDS_REMOVE_MEMBERS,
    LEGAL_HOLDS_REPORT_A_HOLD,
    DEVICE_CHANGE_IP_DESKTOP,
    DEVICE_CHANGE_IP_MOBILE,
    DEVICE_CHANGE_IP_WEB,
    DEVICE_DELETE_ON_UNLINK_FAIL,
    DEVICE_DELETE_ON_UNLINK_SUCCESS,
    DEVICE_LINK_FAIL,
    DEVICE_LINK_SUCCESS,
    DEVICE_MANAGEMENT_DISABLED,
    DEVICE_MANAGEMENT_ENABLED,
    DEVICE_SYNC_BACKUP_STATUS_CHANGED,
    DEVICE_UNLINK,
    DROPBOX_PASSWORDS_EXPORTED,
    DROPBOX_PASSWORDS_NEW_DEVICE_ENROLLED,
    EMM_REFRESH_AUTH_TOKEN,
    EXTERNAL_DRIVE_BACKUP_ELIGIBILITY_STATUS_CHECKED,
    EXTERNAL_DRIVE_BACKUP_STATUS_CHANGED,
    ACCOUNT_CAPTURE_CHANGE_AVAILABILITY,
    ACCOUNT_CAPTURE_MIGRATE_ACCOUNT,
    ACCOUNT_CAPTURE_NOTIFICATION_EMAILS_SENT,
    ACCOUNT_CAPTURE_RELINQUISH_ACCOUNT,
    DISABLED_DOMAIN_INVITES,
    DOMAIN_INVITES_APPROVE_REQUEST_TO_JOIN_TEAM,
    DOMAIN_INVITES_DECLINE_REQUEST_TO_JOIN_TEAM,
    DOMAIN_INVITES_EMAIL_EXISTING_USERS,
    DOMAIN_INVITES_REQUEST_TO_JOIN_TEAM,
    DOMAIN_INVITES_SET_INVITE_NEW_USER_PREF_TO_NO,
    DOMAIN_INVITES_SET_INVITE_NEW_USER_PREF_TO_YES,
    DOMAIN_VERIFICATION_ADD_DOMAIN_FAIL,
    DOMAIN_VERIFICATION_ADD_DOMAIN_SUCCESS,
    DOMAIN_VERIFICATION_REMOVE_DOMAIN,
    ENABLED_DOMAIN_INVITES,
    TEAM_ENCRYPTION_KEY_CANCEL_KEY_DELETION,
    TEAM_ENCRYPTION_KEY_CREATE_KEY,
    TEAM_ENCRYPTION_KEY_DELETE_KEY,
    TEAM_ENCRYPTION_KEY_DISABLE_KEY,
    TEAM_ENCRYPTION_KEY_ENABLE_KEY,
    TEAM_ENCRYPTION_KEY_ROTATE_KEY,
    TEAM_ENCRYPTION_KEY_SCHEDULE_KEY_DELETION,
    APPLY_NAMING_CONVENTION,
    CREATE_FOLDER,
    FILE_ADD,
    FILE_ADD_FROM_AUTOMATION,
    FILE_COPY,
    FILE_DELETE,
    FILE_DOWNLOAD,
    FILE_EDIT,
    FILE_GET_COPY_REFERENCE,
    FILE_LOCKING_LOCK_STATUS_CHANGED,
    FILE_MOVE,
    FILE_PERMANENTLY_DELETE,
    FILE_PREVIEW,
    FILE_RENAME,
    FILE_RESTORE,
    FILE_REVERT,
    FILE_ROLLBACK_CHANGES,
    FILE_SAVE_COPY_REFERENCE,
    FOLDER_OVERVIEW_DESCRIPTION_CHANGED,
    FOLDER_OVERVIEW_ITEM_PINNED,
    FOLDER_OVERVIEW_ITEM_UNPINNED,
    OBJECT_LABEL_ADDED,
    OBJECT_LABEL_REMOVED,
    OBJECT_LABEL_UPDATED_VALUE,
    ORGANIZE_FOLDER_WITH_TIDY,
    REPLAY_FILE_DELETE,
    REWIND_FOLDER,
    UNDO_NAMING_CONVENTION,
    UNDO_ORGANIZE_FOLDER_WITH_TIDY,
    USER_TAGS_ADDED,
    USER_TAGS_REMOVED,
    EMAIL_INGEST_RECEIVE_FILE,
    FILE_REQUEST_CHANGE,
    FILE_REQUEST_CLOSE,
    FILE_REQUEST_CREATE,
    FILE_REQUEST_DELETE,
    FILE_REQUEST_RECEIVE_FILE,
    GROUP_ADD_EXTERNAL_ID,
    GROUP_ADD_MEMBER,
    GROUP_CHANGE_EXTERNAL_ID,
    GROUP_CHANGE_MANAGEMENT_TYPE,
    GROUP_CHANGE_MEMBER_ROLE,
    GROUP_CREATE,
    GROUP_DELETE,
    GROUP_DESCRIPTION_UPDATED,
    GROUP_JOIN_POLICY_UPDATED,
    GROUP_MOVED,
    GROUP_REMOVE_EXTERNAL_ID,
    GROUP_REMOVE_MEMBER,
    GROUP_RENAME,
    ACCOUNT_LOCK_OR_UNLOCKED,
    EMM_ERROR,
    GUEST_ADMIN_SIGNED_IN_VIA_TRUSTED_TEAMS,
    GUEST_ADMIN_SIGNED_OUT_VIA_TRUSTED_TEAMS,
    LOGIN_FAIL,
    LOGIN_SUCCESS,
    LOGOUT,
    RESELLER_SUPPORT_SESSION_END,
    RESELLER_SUPPORT_SESSION_START,
    SIGN_IN_AS_SESSION_END,
    SIGN_IN_AS_SESSION_START,
    SSO_ERROR,
    BACKUP_ADMIN_INVITATION_SENT,
    BACKUP_INVITATION_OPENED,
    CREATE_TEAM_INVITE_LINK,
    DELETE_TEAM_INVITE_LINK,
    MEMBER_ADD_EXTERNAL_ID,
    MEMBER_ADD_NAME,
    MEMBER_CHANGE_ADMIN_ROLE,
    MEMBER_CHANGE_EMAIL,
    MEMBER_CHANGE_EXTERNAL_ID,
    MEMBER_CHANGE_MEMBERSHIP_TYPE,
    MEMBER_CHANGE_NAME,
    MEMBER_CHANGE_RESELLER_ROLE,
    MEMBER_CHANGE_STATUS,
    MEMBER_DELETE_MANUAL_CONTACTS,
    MEMBER_DELETE_PROFILE_PHOTO,
    MEMBER_PERMANENTLY_DELETE_ACCOUNT_CONTENTS,
    MEMBER_REMOVE_EXTERNAL_ID,
    MEMBER_SET_PROFILE_PHOTO,
    MEMBER_SPACE_LIMITS_ADD_CUSTOM_QUOTA,
    MEMBER_SPACE_LIMITS_CHANGE_CUSTOM_QUOTA,
    MEMBER_SPACE_LIMITS_CHANGE_STATUS,
    MEMBER_SPACE_LIMITS_REMOVE_CUSTOM_QUOTA,
    MEMBER_SUGGEST,
    MEMBER_TRANSFER_ACCOUNT_CONTENTS,
    PENDING_SECONDARY_EMAIL_ADDED,
    SECONDARY_EMAIL_DELETED,
    SECONDARY_EMAIL_VERIFIED,
    SECONDARY_MAILS_POLICY_CHANGED,
    BINDER_ADD_PAGE,
    BINDER_ADD_SECTION,
    BINDER_REMOVE_PAGE,
    BINDER_REMOVE_SECTION,
    BINDER_RENAME_PAGE,
    BINDER_RENAME_SECTION,
    BINDER_REORDER_PAGE,
    BINDER_REORDER_SECTION,
    PAPER_CONTENT_ADD_MEMBER,
    PAPER_CONTENT_ADD_TO_FOLDER,
    PAPER_CONTENT_ARCHIVE,
    PAPER_CONTENT_CREATE,
    PAPER_CONTENT_PERMANENTLY_DELETE,
    PAPER_CONTENT_REMOVE_FROM_FOLDER,
    PAPER_CONTENT_REMOVE_MEMBER,
    PAPER_CONTENT_RENAME,
    PAPER_CONTENT_RESTORE,
    PAPER_DOC_ADD_COMMENT,
    PAPER_DOC_CHANGE_MEMBER_ROLE,
    PAPER_DOC_CHANGE_SHARING_POLICY,
    PAPER_DOC_CHANGE_SUBSCRIPTION,
    PAPER_DOC_DELETED,
    PAPER_DOC_DELETE_COMMENT,
    PAPER_DOC_DOWNLOAD,
    PAPER_DOC_EDIT,
    PAPER_DOC_EDIT_COMMENT,
    PAPER_DOC_FOLLOWED,
    PAPER_DOC_MENTION,
    PAPER_DOC_OWNERSHIP_CHANGED,
    PAPER_DOC_REQUEST_ACCESS,
    PAPER_DOC_RESOLVE_COMMENT,
    PAPER_DOC_REVERT,
    PAPER_DOC_SLACK_SHARE,
    PAPER_DOC_TEAM_INVITE,
    PAPER_DOC_TRASHED,
    PAPER_DOC_UNRESOLVE_COMMENT,
    PAPER_DOC_UNTRASHED,
    PAPER_DOC_VIEW,
    PAPER_EXTERNAL_VIEW_ALLOW,
    PAPER_EXTERNAL_VIEW_DEFAULT_TEAM,
    PAPER_EXTERNAL_VIEW_FORBID,
    PAPER_FOLDER_CHANGE_SUBSCRIPTION,
    PAPER_FOLDER_DELETED,
    PAPER_FOLDER_FOLLOWED,
    PAPER_FOLDER_TEAM_INVITE,
    PAPER_PUBLISHED_LINK_CHANGE_PERMISSION,
    PAPER_PUBLISHED_LINK_CREATE,
    PAPER_PUBLISHED_LINK_DISABLED,
    PAPER_PUBLISHED_LINK_VIEW,
    PASSWORD_CHANGE,
    PASSWORD_RESET,
    PASSWORD_RESET_ALL,
    CLASSIFICATION_CREATE_REPORT,
    CLASSIFICATION_CREATE_REPORT_FAIL,
    EMM_CREATE_EXCEPTIONS_REPORT,
    EMM_CREATE_USAGE_REPORT,
    EXPORT_MEMBERS_REPORT,
    EXPORT_MEMBERS_REPORT_FAIL,
    EXTERNAL_SHARING_CREATE_REPORT,
    EXTERNAL_SHARING_REPORT_FAILED,
    NO_EXPIRATION_LINK_GEN_CREATE_REPORT,
    NO_EXPIRATION_LINK_GEN_REPORT_FAILED,
    NO_PASSWORD_LINK_GEN_CREATE_REPORT,
    NO_PASSWORD_LINK_GEN_REPORT_FAILED,
    NO_PASSWORD_LINK_VIEW_CREATE_REPORT,
    NO_PASSWORD_LINK_VIEW_REPORT_FAILED,
    OUTDATED_LINK_VIEW_CREATE_REPORT,
    OUTDATED_LINK_VIEW_REPORT_FAILED,
    PAPER_ADMIN_EXPORT_START,
    RANSOMWARE_ALERT_CREATE_REPORT,
    RANSOMWARE_ALERT_CREATE_REPORT_FAILED,
    SMART_SYNC_CREATE_ADMIN_PRIVILEGE_REPORT,
    TEAM_ACTIVITY_CREATE_REPORT,
    TEAM_ACTIVITY_CREATE_REPORT_FAIL,
    COLLECTION_SHARE,
    FILE_TRANSFERS_FILE_ADD,
    FILE_TRANSFERS_TRANSFER_DELETE,
    FILE_TRANSFERS_TRANSFER_DOWNLOAD,
    FILE_TRANSFERS_TRANSFER_SEND,
    FILE_TRANSFERS_TRANSFER_VIEW,
    NOTE_ACL_INVITE_ONLY,
    NOTE_ACL_LINK,
    NOTE_ACL_TEAM_LINK,
    NOTE_SHARED,
    NOTE_SHARE_RECEIVE,
    OPEN_NOTE_SHARED,
    REPLAY_FILE_SHARED_LINK_CREATED,
    REPLAY_FILE_SHARED_LINK_MODIFIED,
    REPLAY_PROJECT_TEAM_ADD,
    REPLAY_PROJECT_TEAM_DELETE,
    SF_ADD_GROUP,
    SF_ALLOW_NON_MEMBERS_TO_VIEW_SHARED_LINKS,
    SF_EXTERNAL_INVITE_WARN,
    SF_FB_INVITE,
    SF_FB_INVITE_CHANGE_ROLE,
    SF_FB_UNINVITE,
    SF_INVITE_GROUP,
    SF_TEAM_GRANT_ACCESS,
    SF_TEAM_INVITE,
    SF_TEAM_INVITE_CHANGE_ROLE,
    SF_TEAM_JOIN,
    SF_TEAM_JOIN_FROM_OOB_LINK,
    SF_TEAM_UNINVITE,
    SHARED_CONTENT_ADD_INVITEES,
    SHARED_CONTENT_ADD_LINK_EXPIRY,
    SHARED_CONTENT_ADD_LINK_PASSWORD,
    SHARED_CONTENT_ADD_MEMBER,
    SHARED_CONTENT_CHANGE_DOWNLOADS_POLICY,
    SHARED_CONTENT_CHANGE_INVITEE_ROLE,
    SHARED_CONTENT_CHANGE_LINK_AUDIENCE,
    SHARED_CONTENT_CHANGE_LINK_EXPIRY,
    SHARED_CONTENT_CHANGE_LINK_PASSWORD,
    SHARED_CONTENT_CHANGE_MEMBER_ROLE,
    SHARED_CONTENT_CHANGE_VIEWER_INFO_POLICY,
    SHARED_CONTENT_CLAIM_INVITATION,
    SHARED_CONTENT_COPY,
    SHARED_CONTENT_DOWNLOAD,
    SHARED_CONTENT_RELINQUISH_MEMBERSHIP,
    SHARED_CONTENT_REMOVE_INVITEES,
    SHARED_CONTENT_REMOVE_LINK_EXPIRY,
    SHARED_CONTENT_REMOVE_LINK_PASSWORD,
    SHARED_CONTENT_REMOVE_MEMBER,
    SHARED_CONTENT_REQUEST_ACCESS,
    SHARED_CONTENT_RESTORE_INVITEES,
    SHARED_CONTENT_RESTORE_MEMBER,
    SHARED_CONTENT_UNSHARE,
    SHARED_CONTENT_VIEW,
    SHARED_FOLDER_CHANGE_LINK_POLICY,
    SHARED_FOLDER_CHANGE_MEMBERS_INHERITANCE_POLICY,
    SHARED_FOLDER_CHANGE_MEMBERS_MANAGEMENT_POLICY,
    SHARED_FOLDER_CHANGE_MEMBERS_POLICY,
    SHARED_FOLDER_CREATE,
    SHARED_FOLDER_DECLINE_INVITATION,
    SHARED_FOLDER_MOUNT,
    SHARED_FOLDER_NEST,
    SHARED_FOLDER_TRANSFER_OWNERSHIP,
    SHARED_FOLDER_UNMOUNT,
    SHARED_LINK_ADD_EXPIRY,
    SHARED_LINK_CHANGE_EXPIRY,
    SHARED_LINK_CHANGE_VISIBILITY,
    SHARED_LINK_COPY,
    SHARED_LINK_CREATE,
    SHARED_LINK_DISABLE,
    SHARED_LINK_DOWNLOAD,
    SHARED_LINK_REMOVE_EXPIRY,
    SHARED_LINK_SETTINGS_ADD_EXPIRATION,
    SHARED_LINK_SETTINGS_ADD_PASSWORD,
    SHARED_LINK_SETTINGS_ALLOW_DOWNLOAD_DISABLED,
    SHARED_LINK_SETTINGS_ALLOW_DOWNLOAD_ENABLED,
    SHARED_LINK_SETTINGS_CHANGE_AUDIENCE,
    SHARED_LINK_SETTINGS_CHANGE_EXPIRATION,
    SHARED_LINK_SETTINGS_CHANGE_PASSWORD,
    SHARED_LINK_SETTINGS_REMOVE_EXPIRATION,
    SHARED_LINK_SETTINGS_REMOVE_PASSWORD,
    SHARED_LINK_SHARE,
    SHARED_LINK_VIEW,
    SHARED_NOTE_OPENED,
    SHMODEL_DISABLE_DOWNLOADS,
    SHMODEL_ENABLE_DOWNLOADS,
    SHMODEL_GROUP_SHARE,
    SHOWCASE_ACCESS_GRANTED,
    SHOWCASE_ADD_MEMBER,
    SHOWCASE_ARCHIVED,
    SHOWCASE_CREATED,
    SHOWCASE_DELETE_COMMENT,
    SHOWCASE_EDITED,
    SHOWCASE_EDIT_COMMENT,
    SHOWCASE_FILE_ADDED,
    SHOWCASE_FILE_DOWNLOAD,
    SHOWCASE_FILE_REMOVED,
    SHOWCASE_FILE_VIEW,
    SHOWCASE_PERMANENTLY_DELETED,
    SHOWCASE_POST_COMMENT,
    SHOWCASE_REMOVE_MEMBER,
    SHOWCASE_RENAMED,
    SHOWCASE_REQUEST_ACCESS,
    SHOWCASE_RESOLVE_COMMENT,
    SHOWCASE_RESTORED,
    SHOWCASE_TRASHED,
    SHOWCASE_TRASHED_DEPRECATED,
    SHOWCASE_UNRESOLVE_COMMENT,
    SHOWCASE_UNTRASHED,
    SHOWCASE_UNTRASHED_DEPRECATED,
    SHOWCASE_VIEW,
    SSO_ADD_CERT,
    SSO_ADD_LOGIN_URL,
    SSO_ADD_LOGOUT_URL,
    SSO_CHANGE_CERT,
    SSO_CHANGE_LOGIN_URL,
    SSO_CHANGE_LOGOUT_URL,
    SSO_CHANGE_SAML_IDENTITY_MODE,
    SSO_REMOVE_CERT,
    SSO_REMOVE_LOGIN_URL,
    SSO_REMOVE_LOGOUT_URL,
    TEAM_FOLDER_CHANGE_STATUS,
    TEAM_FOLDER_CREATE,
    TEAM_FOLDER_DOWNGRADE,
    TEAM_FOLDER_PERMANENTLY_DELETE,
    TEAM_FOLDER_RENAME,
    TEAM_SELECTIVE_SYNC_SETTINGS_CHANGED,
    ACCOUNT_CAPTURE_CHANGE_POLICY,
    ADMIN_EMAIL_REMINDERS_CHANGED,
    ALLOW_DOWNLOAD_DISABLED,
    ALLOW_DOWNLOAD_ENABLED,
    APP_PERMISSIONS_CHANGED,
    CAMERA_UPLOADS_POLICY_CHANGED,
    CAPTURE_TRANSCRIPT_POLICY_CHANGED,
    CLASSIFICATION_CHANGE_POLICY,
    COMPUTER_BACKUP_POLICY_CHANGED,
    CONTENT_ADMINISTRATION_POLICY_CHANGED,
    DATA_PLACEMENT_RESTRICTION_CHANGE_POLICY,
    DATA_PLACEMENT_RESTRICTION_SATISFY_POLICY,
    DEVICE_APPROVALS_ADD_EXCEPTION,
    DEVICE_APPROVALS_CHANGE_DESKTOP_POLICY,
    DEVICE_APPROVALS_CHANGE_MOBILE_POLICY,
    DEVICE_APPROVALS_CHANGE_OVERAGE_ACTION,
    DEVICE_APPROVALS_CHANGE_UNLINK_ACTION,
    DEVICE_APPROVALS_REMOVE_EXCEPTION,
    DIRECTORY_RESTRICTIONS_ADD_MEMBERS,
    DIRECTORY_RESTRICTIONS_REMOVE_MEMBERS,
    DROPBOX_PASSWORDS_POLICY_CHANGED,
    EMAIL_INGEST_POLICY_CHANGED,
    EMM_ADD_EXCEPTION,
    EMM_CHANGE_POLICY,
    EMM_REMOVE_EXCEPTION,
    EXTENDED_VERSION_HISTORY_CHANGE_POLICY,
    EXTERNAL_DRIVE_BACKUP_POLICY_CHANGED,
    FILE_COMMENTS_CHANGE_POLICY,
    FILE_LOCKING_POLICY_CHANGED,
    FILE_PROVIDER_MIGRATION_POLICY_CHANGED,
    FILE_REQUESTS_CHANGE_POLICY,
    FILE_REQUESTS_EMAILS_ENABLED,
    FILE_REQUESTS_EMAILS_RESTRICTED_TO_TEAM_ONLY,
    FILE_TRANSFERS_POLICY_CHANGED,
    FOLDER_LINK_RESTRICTION_POLICY_CHANGED,
    GOOGLE_SSO_CHANGE_POLICY,
    GROUP_USER_MANAGEMENT_CHANGE_POLICY,
    INTEGRATION_POLICY_CHANGED,
    INVITE_ACCEPTANCE_EMAIL_POLICY_CHANGED,
    MEMBER_REQUESTS_CHANGE_POLICY,
    MEMBER_SEND_INVITE_POLICY_CHANGED,
    MEMBER_SPACE_LIMITS_ADD_EXCEPTION,
    MEMBER_SPACE_LIMITS_CHANGE_CAPS_TYPE_POLICY,
    MEMBER_SPACE_LIMITS_CHANGE_POLICY,
    MEMBER_SPACE_LIMITS_REMOVE_EXCEPTION,
    MEMBER_SUGGESTIONS_CHANGE_POLICY,
    MICROSOFT_OFFICE_ADDIN_CHANGE_POLICY,
    NETWORK_CONTROL_CHANGE_POLICY,
    PAPER_CHANGE_DEPLOYMENT_POLICY,
    PAPER_CHANGE_MEMBER_LINK_POLICY,
    PAPER_CHANGE_MEMBER_POLICY,
    PAPER_CHANGE_POLICY,
    PAPER_DEFAULT_FOLDER_POLICY_CHANGED,
    PAPER_DESKTOP_POLICY_CHANGED,
    PAPER_ENABLED_USERS_GROUP_ADDITION,
    PAPER_ENABLED_USERS_GROUP_REMOVAL,
    PASSWORD_STRENGTH_REQUIREMENTS_CHANGE_POLICY,
    PERMANENT_DELETE_CHANGE_POLICY,
    RESELLER_SUPPORT_CHANGE_POLICY,
    REWIND_POLICY_CHANGED,
    SEND_FOR_SIGNATURE_POLICY_CHANGED,
    SHARING_CHANGE_FOLDER_JOIN_POLICY,
    SHARING_CHANGE_LINK_ALLOW_CHANGE_EXPIRATION_POLICY,
    SHARING_CHANGE_LINK_DEFAULT_EXPIRATION_POLICY,
    SHARING_CHANGE_LINK_ENFORCE_PASSWORD_POLICY,
    SHARING_CHANGE_LINK_POLICY,
    SHARING_CHANGE_MEMBER_POLICY,
    SHOWCASE_CHANGE_DOWNLOAD_POLICY,
    SHOWCASE_CHANGE_ENABLED_POLICY,
    SHOWCASE_CHANGE_EXTERNAL_SHARING_POLICY,
    SMARTER_SMART_SYNC_POLICY_CHANGED,
    SMART_SYNC_CHANGE_POLICY,
    SMART_SYNC_NOT_OPT_OUT,
    SMART_SYNC_OPT_OUT,
    SSO_CHANGE_POLICY,
    TEAM_BRANDING_POLICY_CHANGED,
    TEAM_EXTENSIONS_POLICY_CHANGED,
    TEAM_SELECTIVE_SYNC_POLICY_CHANGED,
    TEAM_SHARING_WHITELIST_SUBJECTS_CHANGED,
    TFA_ADD_EXCEPTION,
    TFA_CHANGE_POLICY,
    TFA_REMOVE_EXCEPTION,
    TWO_ACCOUNT_CHANGE_POLICY,
    VIEWER_INFO_POLICY_CHANGED,
    WATERMARKING_POLICY_CHANGED,
    WEB_SESSIONS_CHANGE_ACTIVE_SESSION_LIMIT,
    WEB_SESSIONS_CHANGE_FIXED_LENGTH_POLICY,
    WEB_SESSIONS_CHANGE_IDLE_LENGTH_POLICY,
    DATA_RESIDENCY_MIGRATION_REQUEST_SUCCESSFUL,
    DATA_RESIDENCY_MIGRATION_REQUEST_UNSUCCESSFUL,
    TEAM_MERGE_FROM,
    TEAM_MERGE_TO,
    TEAM_PROFILE_ADD_BACKGROUND,
    TEAM_PROFILE_ADD_LOGO,
    TEAM_PROFILE_CHANGE_BACKGROUND,
    TEAM_PROFILE_CHANGE_DEFAULT_LANGUAGE,
    TEAM_PROFILE_CHANGE_LOGO,
    TEAM_PROFILE_CHANGE_NAME,
    TEAM_PROFILE_REMOVE_BACKGROUND,
    TEAM_PROFILE_REMOVE_LOGO,
    TFA_ADD_BACKUP_PHONE,
    TFA_ADD_SECURITY_KEY,
    TFA_CHANGE_BACKUP_PHONE,
    TFA_CHANGE_STATUS,
    TFA_REMOVE_BACKUP_PHONE,
    TFA_REMOVE_SECURITY_KEY,
    TFA_RESET,
    CHANGED_ENTERPRISE_ADMIN_ROLE,
    CHANGED_ENTERPRISE_CONNECTED_TEAM_STATUS,
    ENDED_ENTERPRISE_ADMIN_SESSION,
    ENDED_ENTERPRISE_ADMIN_SESSION_DEPRECATED,
    ENTERPRISE_SETTINGS_LOCKING,
    GUEST_ADMIN_CHANGE_STATUS,
    STARTED_ENTERPRISE_ADMIN_SESSION,
    TEAM_MERGE_REQUEST_ACCEPTED,
    TEAM_MERGE_REQUEST_ACCEPTED_SHOWN_TO_PRIMARY_TEAM,
    TEAM_MERGE_REQUEST_ACCEPTED_SHOWN_TO_SECONDARY_TEAM,
    TEAM_MERGE_REQUEST_AUTO_CANCELED,
    TEAM_MERGE_REQUEST_CANCELED,
    TEAM_MERGE_REQUEST_CANCELED_SHOWN_TO_PRIMARY_TEAM,
    TEAM_MERGE_REQUEST_CANCELED_SHOWN_TO_SECONDARY_TEAM,
    TEAM_MERGE_REQUEST_EXPIRED,
    TEAM_MERGE_REQUEST_EXPIRED_SHOWN_TO_PRIMARY_TEAM,
    TEAM_MERGE_REQUEST_EXPIRED_SHOWN_TO_SECONDARY_TEAM,
    TEAM_MERGE_REQUEST_REJECTED_SHOWN_TO_PRIMARY_TEAM,
    TEAM_MERGE_REQUEST_REJECTED_SHOWN_TO_SECONDARY_TEAM,
    TEAM_MERGE_REQUEST_REMINDER,
    TEAM_MERGE_REQUEST_REMINDER_SHOWN_TO_PRIMARY_TEAM,
    TEAM_MERGE_REQUEST_REMINDER_SHOWN_TO_SECONDARY_TEAM,
    TEAM_MERGE_REQUEST_REVOKED,
    TEAM_MERGE_REQUEST_SENT_SHOWN_TO_PRIMARY_TEAM,
    TEAM_MERGE_REQUEST_SENT_SHOWN_TO_SECONDARY_TEAM,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.EventTypeArg$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg;

        static {
            int[] iArr = new int[EventTypeArg.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg = iArr;
            try {
                iArr[EventTypeArg.ADMIN_ALERTING_ALERT_STATE_CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ADMIN_ALERTING_CHANGED_ALERT_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ADMIN_ALERTING_TRIGGERED_ALERT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.RANSOMWARE_RESTORE_PROCESS_COMPLETED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.RANSOMWARE_RESTORE_PROCESS_STARTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.APP_BLOCKED_BY_PERMISSIONS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.APP_LINK_TEAM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.APP_LINK_USER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.APP_UNLINK_TEAM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.APP_UNLINK_USER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.INTEGRATION_CONNECTED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.INTEGRATION_DISCONNECTED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_ADD_COMMENT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_CHANGE_COMMENT_SUBSCRIPTION.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_DELETE_COMMENT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_EDIT_COMMENT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_LIKE_COMMENT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_RESOLVE_COMMENT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_UNLIKE_COMMENT.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_UNRESOLVE_COMMENT.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_ADD_FOLDERS.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_ADD_FOLDER_FAILED.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_CONTENT_DISPOSED.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_CREATE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_DELETE.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_EDIT_DETAILS.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_EDIT_DURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_EXPORT_CREATED.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_EXPORT_REMOVED.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_REMOVE_FOLDERS.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_REPORT_CREATED.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOVERNANCE_POLICY_ZIP_PART_DOWNLOADED.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_ACTIVATE_A_HOLD.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_ADD_MEMBERS.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_CHANGE_HOLD_DETAILS.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_CHANGE_HOLD_NAME.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_EXPORT_A_HOLD.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_EXPORT_CANCELLED.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_EXPORT_DOWNLOADED.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_EXPORT_REMOVED.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_RELEASE_A_HOLD.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_REMOVE_MEMBERS.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LEGAL_HOLDS_REPORT_A_HOLD.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_CHANGE_IP_DESKTOP.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_CHANGE_IP_MOBILE.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_CHANGE_IP_WEB.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_DELETE_ON_UNLINK_FAIL.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_DELETE_ON_UNLINK_SUCCESS.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_LINK_FAIL.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_LINK_SUCCESS.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_MANAGEMENT_DISABLED.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_MANAGEMENT_ENABLED.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_SYNC_BACKUP_STATUS_CHANGED.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_UNLINK.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DROPBOX_PASSWORDS_EXPORTED.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DROPBOX_PASSWORDS_NEW_DEVICE_ENROLLED.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EMM_REFRESH_AUTH_TOKEN.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EXTERNAL_DRIVE_BACKUP_ELIGIBILITY_STATUS_CHECKED.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EXTERNAL_DRIVE_BACKUP_STATUS_CHANGED.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ACCOUNT_CAPTURE_CHANGE_AVAILABILITY.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ACCOUNT_CAPTURE_MIGRATE_ACCOUNT.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ACCOUNT_CAPTURE_NOTIFICATION_EMAILS_SENT.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ACCOUNT_CAPTURE_RELINQUISH_ACCOUNT.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DISABLED_DOMAIN_INVITES.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DOMAIN_INVITES_APPROVE_REQUEST_TO_JOIN_TEAM.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DOMAIN_INVITES_DECLINE_REQUEST_TO_JOIN_TEAM.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DOMAIN_INVITES_EMAIL_EXISTING_USERS.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DOMAIN_INVITES_REQUEST_TO_JOIN_TEAM.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DOMAIN_INVITES_SET_INVITE_NEW_USER_PREF_TO_NO.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DOMAIN_INVITES_SET_INVITE_NEW_USER_PREF_TO_YES.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DOMAIN_VERIFICATION_ADD_DOMAIN_FAIL.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DOMAIN_VERIFICATION_ADD_DOMAIN_SUCCESS.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DOMAIN_VERIFICATION_REMOVE_DOMAIN.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ENABLED_DOMAIN_INVITES.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_ENCRYPTION_KEY_CANCEL_KEY_DELETION.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_ENCRYPTION_KEY_CREATE_KEY.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_ENCRYPTION_KEY_DELETE_KEY.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_ENCRYPTION_KEY_DISABLE_KEY.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_ENCRYPTION_KEY_ENABLE_KEY.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_ENCRYPTION_KEY_ROTATE_KEY.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_ENCRYPTION_KEY_SCHEDULE_KEY_DELETION.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.APPLY_NAMING_CONVENTION.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CREATE_FOLDER.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_ADD.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_ADD_FROM_AUTOMATION.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_COPY.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_DELETE.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_DOWNLOAD.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_EDIT.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_GET_COPY_REFERENCE.ordinal()] = 90;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_LOCKING_LOCK_STATUS_CHANGED.ordinal()] = 91;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_MOVE.ordinal()] = 92;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_PERMANENTLY_DELETE.ordinal()] = 93;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_PREVIEW.ordinal()] = 94;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_RENAME.ordinal()] = 95;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_RESTORE.ordinal()] = 96;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_REVERT.ordinal()] = 97;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_ROLLBACK_CHANGES.ordinal()] = 98;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_SAVE_COPY_REFERENCE.ordinal()] = 99;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FOLDER_OVERVIEW_DESCRIPTION_CHANGED.ordinal()] = 100;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FOLDER_OVERVIEW_ITEM_PINNED.ordinal()] = 101;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FOLDER_OVERVIEW_ITEM_UNPINNED.ordinal()] = 102;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.OBJECT_LABEL_ADDED.ordinal()] = 103;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.OBJECT_LABEL_REMOVED.ordinal()] = 104;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.OBJECT_LABEL_UPDATED_VALUE.ordinal()] = 105;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ORGANIZE_FOLDER_WITH_TIDY.ordinal()] = 106;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.REPLAY_FILE_DELETE.ordinal()] = 107;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.REWIND_FOLDER.ordinal()] = 108;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.UNDO_NAMING_CONVENTION.ordinal()] = 109;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.UNDO_ORGANIZE_FOLDER_WITH_TIDY.ordinal()] = 110;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.USER_TAGS_ADDED.ordinal()] = 111;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.USER_TAGS_REMOVED.ordinal()] = 112;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EMAIL_INGEST_RECEIVE_FILE.ordinal()] = 113;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_REQUEST_CHANGE.ordinal()] = 114;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_REQUEST_CLOSE.ordinal()] = 115;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_REQUEST_CREATE.ordinal()] = 116;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_REQUEST_DELETE.ordinal()] = 117;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_REQUEST_RECEIVE_FILE.ordinal()] = 118;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_ADD_EXTERNAL_ID.ordinal()] = 119;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_ADD_MEMBER.ordinal()] = 120;
            } catch (NoSuchFieldError unused120) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_CHANGE_EXTERNAL_ID.ordinal()] = 121;
            } catch (NoSuchFieldError unused121) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_CHANGE_MANAGEMENT_TYPE.ordinal()] = 122;
            } catch (NoSuchFieldError unused122) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_CHANGE_MEMBER_ROLE.ordinal()] = 123;
            } catch (NoSuchFieldError unused123) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_CREATE.ordinal()] = 124;
            } catch (NoSuchFieldError unused124) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_DELETE.ordinal()] = 125;
            } catch (NoSuchFieldError unused125) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_DESCRIPTION_UPDATED.ordinal()] = 126;
            } catch (NoSuchFieldError unused126) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_JOIN_POLICY_UPDATED.ordinal()] = 127;
            } catch (NoSuchFieldError unused127) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_MOVED.ordinal()] = 128;
            } catch (NoSuchFieldError unused128) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_REMOVE_EXTERNAL_ID.ordinal()] = 129;
            } catch (NoSuchFieldError unused129) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_REMOVE_MEMBER.ordinal()] = 130;
            } catch (NoSuchFieldError unused130) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_RENAME.ordinal()] = 131;
            } catch (NoSuchFieldError unused131) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ACCOUNT_LOCK_OR_UNLOCKED.ordinal()] = 132;
            } catch (NoSuchFieldError unused132) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EMM_ERROR.ordinal()] = 133;
            } catch (NoSuchFieldError unused133) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GUEST_ADMIN_SIGNED_IN_VIA_TRUSTED_TEAMS.ordinal()] = 134;
            } catch (NoSuchFieldError unused134) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GUEST_ADMIN_SIGNED_OUT_VIA_TRUSTED_TEAMS.ordinal()] = 135;
            } catch (NoSuchFieldError unused135) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LOGIN_FAIL.ordinal()] = 136;
            } catch (NoSuchFieldError unused136) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LOGIN_SUCCESS.ordinal()] = 137;
            } catch (NoSuchFieldError unused137) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.LOGOUT.ordinal()] = 138;
            } catch (NoSuchFieldError unused138) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.RESELLER_SUPPORT_SESSION_END.ordinal()] = 139;
            } catch (NoSuchFieldError unused139) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.RESELLER_SUPPORT_SESSION_START.ordinal()] = 140;
            } catch (NoSuchFieldError unused140) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SIGN_IN_AS_SESSION_END.ordinal()] = 141;
            } catch (NoSuchFieldError unused141) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SIGN_IN_AS_SESSION_START.ordinal()] = 142;
            } catch (NoSuchFieldError unused142) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_ERROR.ordinal()] = 143;
            } catch (NoSuchFieldError unused143) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BACKUP_ADMIN_INVITATION_SENT.ordinal()] = 144;
            } catch (NoSuchFieldError unused144) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BACKUP_INVITATION_OPENED.ordinal()] = 145;
            } catch (NoSuchFieldError unused145) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CREATE_TEAM_INVITE_LINK.ordinal()] = 146;
            } catch (NoSuchFieldError unused146) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DELETE_TEAM_INVITE_LINK.ordinal()] = 147;
            } catch (NoSuchFieldError unused147) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_ADD_EXTERNAL_ID.ordinal()] = 148;
            } catch (NoSuchFieldError unused148) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_ADD_NAME.ordinal()] = 149;
            } catch (NoSuchFieldError unused149) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_CHANGE_ADMIN_ROLE.ordinal()] = 150;
            } catch (NoSuchFieldError unused150) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_CHANGE_EMAIL.ordinal()] = 151;
            } catch (NoSuchFieldError unused151) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_CHANGE_EXTERNAL_ID.ordinal()] = 152;
            } catch (NoSuchFieldError unused152) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_CHANGE_MEMBERSHIP_TYPE.ordinal()] = 153;
            } catch (NoSuchFieldError unused153) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_CHANGE_NAME.ordinal()] = 154;
            } catch (NoSuchFieldError unused154) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_CHANGE_RESELLER_ROLE.ordinal()] = 155;
            } catch (NoSuchFieldError unused155) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_CHANGE_STATUS.ordinal()] = 156;
            } catch (NoSuchFieldError unused156) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_DELETE_MANUAL_CONTACTS.ordinal()] = 157;
            } catch (NoSuchFieldError unused157) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_DELETE_PROFILE_PHOTO.ordinal()] = 158;
            } catch (NoSuchFieldError unused158) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_PERMANENTLY_DELETE_ACCOUNT_CONTENTS.ordinal()] = 159;
            } catch (NoSuchFieldError unused159) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_REMOVE_EXTERNAL_ID.ordinal()] = 160;
            } catch (NoSuchFieldError unused160) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SET_PROFILE_PHOTO.ordinal()] = 161;
            } catch (NoSuchFieldError unused161) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SPACE_LIMITS_ADD_CUSTOM_QUOTA.ordinal()] = 162;
            } catch (NoSuchFieldError unused162) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SPACE_LIMITS_CHANGE_CUSTOM_QUOTA.ordinal()] = 163;
            } catch (NoSuchFieldError unused163) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SPACE_LIMITS_CHANGE_STATUS.ordinal()] = 164;
            } catch (NoSuchFieldError unused164) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SPACE_LIMITS_REMOVE_CUSTOM_QUOTA.ordinal()] = 165;
            } catch (NoSuchFieldError unused165) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SUGGEST.ordinal()] = 166;
            } catch (NoSuchFieldError unused166) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_TRANSFER_ACCOUNT_CONTENTS.ordinal()] = 167;
            } catch (NoSuchFieldError unused167) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PENDING_SECONDARY_EMAIL_ADDED.ordinal()] = 168;
            } catch (NoSuchFieldError unused168) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SECONDARY_EMAIL_DELETED.ordinal()] = 169;
            } catch (NoSuchFieldError unused169) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SECONDARY_EMAIL_VERIFIED.ordinal()] = 170;
            } catch (NoSuchFieldError unused170) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SECONDARY_MAILS_POLICY_CHANGED.ordinal()] = 171;
            } catch (NoSuchFieldError unused171) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BINDER_ADD_PAGE.ordinal()] = 172;
            } catch (NoSuchFieldError unused172) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BINDER_ADD_SECTION.ordinal()] = 173;
            } catch (NoSuchFieldError unused173) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BINDER_REMOVE_PAGE.ordinal()] = 174;
            } catch (NoSuchFieldError unused174) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BINDER_REMOVE_SECTION.ordinal()] = 175;
            } catch (NoSuchFieldError unused175) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BINDER_RENAME_PAGE.ordinal()] = 176;
            } catch (NoSuchFieldError unused176) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BINDER_RENAME_SECTION.ordinal()] = 177;
            } catch (NoSuchFieldError unused177) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BINDER_REORDER_PAGE.ordinal()] = 178;
            } catch (NoSuchFieldError unused178) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.BINDER_REORDER_SECTION.ordinal()] = 179;
            } catch (NoSuchFieldError unused179) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CONTENT_ADD_MEMBER.ordinal()] = 180;
            } catch (NoSuchFieldError unused180) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CONTENT_ADD_TO_FOLDER.ordinal()] = 181;
            } catch (NoSuchFieldError unused181) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CONTENT_ARCHIVE.ordinal()] = 182;
            } catch (NoSuchFieldError unused182) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CONTENT_CREATE.ordinal()] = 183;
            } catch (NoSuchFieldError unused183) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CONTENT_PERMANENTLY_DELETE.ordinal()] = 184;
            } catch (NoSuchFieldError unused184) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CONTENT_REMOVE_FROM_FOLDER.ordinal()] = 185;
            } catch (NoSuchFieldError unused185) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CONTENT_REMOVE_MEMBER.ordinal()] = 186;
            } catch (NoSuchFieldError unused186) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CONTENT_RENAME.ordinal()] = 187;
            } catch (NoSuchFieldError unused187) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CONTENT_RESTORE.ordinal()] = 188;
            } catch (NoSuchFieldError unused188) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_ADD_COMMENT.ordinal()] = 189;
            } catch (NoSuchFieldError unused189) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_CHANGE_MEMBER_ROLE.ordinal()] = 190;
            } catch (NoSuchFieldError unused190) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_CHANGE_SHARING_POLICY.ordinal()] = 191;
            } catch (NoSuchFieldError unused191) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_CHANGE_SUBSCRIPTION.ordinal()] = 192;
            } catch (NoSuchFieldError unused192) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_DELETED.ordinal()] = 193;
            } catch (NoSuchFieldError unused193) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_DELETE_COMMENT.ordinal()] = 194;
            } catch (NoSuchFieldError unused194) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_DOWNLOAD.ordinal()] = 195;
            } catch (NoSuchFieldError unused195) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_EDIT.ordinal()] = 196;
            } catch (NoSuchFieldError unused196) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_EDIT_COMMENT.ordinal()] = 197;
            } catch (NoSuchFieldError unused197) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_FOLLOWED.ordinal()] = 198;
            } catch (NoSuchFieldError unused198) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_MENTION.ordinal()] = 199;
            } catch (NoSuchFieldError unused199) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_OWNERSHIP_CHANGED.ordinal()] = 200;
            } catch (NoSuchFieldError unused200) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_REQUEST_ACCESS.ordinal()] = 201;
            } catch (NoSuchFieldError unused201) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_RESOLVE_COMMENT.ordinal()] = 202;
            } catch (NoSuchFieldError unused202) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_REVERT.ordinal()] = 203;
            } catch (NoSuchFieldError unused203) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_SLACK_SHARE.ordinal()] = 204;
            } catch (NoSuchFieldError unused204) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_TEAM_INVITE.ordinal()] = 205;
            } catch (NoSuchFieldError unused205) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_TRASHED.ordinal()] = 206;
            } catch (NoSuchFieldError unused206) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_UNRESOLVE_COMMENT.ordinal()] = 207;
            } catch (NoSuchFieldError unused207) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_UNTRASHED.ordinal()] = 208;
            } catch (NoSuchFieldError unused208) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DOC_VIEW.ordinal()] = 209;
            } catch (NoSuchFieldError unused209) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_EXTERNAL_VIEW_ALLOW.ordinal()] = 210;
            } catch (NoSuchFieldError unused210) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_EXTERNAL_VIEW_DEFAULT_TEAM.ordinal()] = 211;
            } catch (NoSuchFieldError unused211) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_EXTERNAL_VIEW_FORBID.ordinal()] = 212;
            } catch (NoSuchFieldError unused212) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_FOLDER_CHANGE_SUBSCRIPTION.ordinal()] = 213;
            } catch (NoSuchFieldError unused213) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_FOLDER_DELETED.ordinal()] = 214;
            } catch (NoSuchFieldError unused214) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_FOLDER_FOLLOWED.ordinal()] = 215;
            } catch (NoSuchFieldError unused215) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_FOLDER_TEAM_INVITE.ordinal()] = 216;
            } catch (NoSuchFieldError unused216) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_PUBLISHED_LINK_CHANGE_PERMISSION.ordinal()] = 217;
            } catch (NoSuchFieldError unused217) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_PUBLISHED_LINK_CREATE.ordinal()] = 218;
            } catch (NoSuchFieldError unused218) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_PUBLISHED_LINK_DISABLED.ordinal()] = 219;
            } catch (NoSuchFieldError unused219) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_PUBLISHED_LINK_VIEW.ordinal()] = 220;
            } catch (NoSuchFieldError unused220) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PASSWORD_CHANGE.ordinal()] = 221;
            } catch (NoSuchFieldError unused221) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PASSWORD_RESET.ordinal()] = 222;
            } catch (NoSuchFieldError unused222) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PASSWORD_RESET_ALL.ordinal()] = 223;
            } catch (NoSuchFieldError unused223) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CLASSIFICATION_CREATE_REPORT.ordinal()] = 224;
            } catch (NoSuchFieldError unused224) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CLASSIFICATION_CREATE_REPORT_FAIL.ordinal()] = 225;
            } catch (NoSuchFieldError unused225) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EMM_CREATE_EXCEPTIONS_REPORT.ordinal()] = 226;
            } catch (NoSuchFieldError unused226) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EMM_CREATE_USAGE_REPORT.ordinal()] = 227;
            } catch (NoSuchFieldError unused227) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EXPORT_MEMBERS_REPORT.ordinal()] = 228;
            } catch (NoSuchFieldError unused228) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EXPORT_MEMBERS_REPORT_FAIL.ordinal()] = 229;
            } catch (NoSuchFieldError unused229) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EXTERNAL_SHARING_CREATE_REPORT.ordinal()] = 230;
            } catch (NoSuchFieldError unused230) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EXTERNAL_SHARING_REPORT_FAILED.ordinal()] = 231;
            } catch (NoSuchFieldError unused231) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NO_EXPIRATION_LINK_GEN_CREATE_REPORT.ordinal()] = 232;
            } catch (NoSuchFieldError unused232) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NO_EXPIRATION_LINK_GEN_REPORT_FAILED.ordinal()] = 233;
            } catch (NoSuchFieldError unused233) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NO_PASSWORD_LINK_GEN_CREATE_REPORT.ordinal()] = 234;
            } catch (NoSuchFieldError unused234) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NO_PASSWORD_LINK_GEN_REPORT_FAILED.ordinal()] = 235;
            } catch (NoSuchFieldError unused235) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NO_PASSWORD_LINK_VIEW_CREATE_REPORT.ordinal()] = 236;
            } catch (NoSuchFieldError unused236) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NO_PASSWORD_LINK_VIEW_REPORT_FAILED.ordinal()] = 237;
            } catch (NoSuchFieldError unused237) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.OUTDATED_LINK_VIEW_CREATE_REPORT.ordinal()] = 238;
            } catch (NoSuchFieldError unused238) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.OUTDATED_LINK_VIEW_REPORT_FAILED.ordinal()] = 239;
            } catch (NoSuchFieldError unused239) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_ADMIN_EXPORT_START.ordinal()] = 240;
            } catch (NoSuchFieldError unused240) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.RANSOMWARE_ALERT_CREATE_REPORT.ordinal()] = 241;
            } catch (NoSuchFieldError unused241) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.RANSOMWARE_ALERT_CREATE_REPORT_FAILED.ordinal()] = 242;
            } catch (NoSuchFieldError unused242) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SMART_SYNC_CREATE_ADMIN_PRIVILEGE_REPORT.ordinal()] = 243;
            } catch (NoSuchFieldError unused243) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_ACTIVITY_CREATE_REPORT.ordinal()] = 244;
            } catch (NoSuchFieldError unused244) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_ACTIVITY_CREATE_REPORT_FAIL.ordinal()] = 245;
            } catch (NoSuchFieldError unused245) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.COLLECTION_SHARE.ordinal()] = 246;
            } catch (NoSuchFieldError unused246) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_TRANSFERS_FILE_ADD.ordinal()] = 247;
            } catch (NoSuchFieldError unused247) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_TRANSFERS_TRANSFER_DELETE.ordinal()] = 248;
            } catch (NoSuchFieldError unused248) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_TRANSFERS_TRANSFER_DOWNLOAD.ordinal()] = 249;
            } catch (NoSuchFieldError unused249) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_TRANSFERS_TRANSFER_SEND.ordinal()] = 250;
            } catch (NoSuchFieldError unused250) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_TRANSFERS_TRANSFER_VIEW.ordinal()] = 251;
            } catch (NoSuchFieldError unused251) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NOTE_ACL_INVITE_ONLY.ordinal()] = 252;
            } catch (NoSuchFieldError unused252) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NOTE_ACL_LINK.ordinal()] = 253;
            } catch (NoSuchFieldError unused253) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NOTE_ACL_TEAM_LINK.ordinal()] = 254;
            } catch (NoSuchFieldError unused254) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NOTE_SHARED.ordinal()] = 255;
            } catch (NoSuchFieldError unused255) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NOTE_SHARE_RECEIVE.ordinal()] = 256;
            } catch (NoSuchFieldError unused256) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.OPEN_NOTE_SHARED.ordinal()] = 257;
            } catch (NoSuchFieldError unused257) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.REPLAY_FILE_SHARED_LINK_CREATED.ordinal()] = 258;
            } catch (NoSuchFieldError unused258) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.REPLAY_FILE_SHARED_LINK_MODIFIED.ordinal()] = 259;
            } catch (NoSuchFieldError unused259) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.REPLAY_PROJECT_TEAM_ADD.ordinal()] = 260;
            } catch (NoSuchFieldError unused260) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.REPLAY_PROJECT_TEAM_DELETE.ordinal()] = 261;
            } catch (NoSuchFieldError unused261) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_ADD_GROUP.ordinal()] = 262;
            } catch (NoSuchFieldError unused262) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_ALLOW_NON_MEMBERS_TO_VIEW_SHARED_LINKS.ordinal()] = 263;
            } catch (NoSuchFieldError unused263) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_EXTERNAL_INVITE_WARN.ordinal()] = 264;
            } catch (NoSuchFieldError unused264) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_FB_INVITE.ordinal()] = 265;
            } catch (NoSuchFieldError unused265) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_FB_INVITE_CHANGE_ROLE.ordinal()] = 266;
            } catch (NoSuchFieldError unused266) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_FB_UNINVITE.ordinal()] = 267;
            } catch (NoSuchFieldError unused267) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_INVITE_GROUP.ordinal()] = 268;
            } catch (NoSuchFieldError unused268) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_TEAM_GRANT_ACCESS.ordinal()] = 269;
            } catch (NoSuchFieldError unused269) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_TEAM_INVITE.ordinal()] = 270;
            } catch (NoSuchFieldError unused270) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_TEAM_INVITE_CHANGE_ROLE.ordinal()] = 271;
            } catch (NoSuchFieldError unused271) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_TEAM_JOIN.ordinal()] = 272;
            } catch (NoSuchFieldError unused272) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_TEAM_JOIN_FROM_OOB_LINK.ordinal()] = 273;
            } catch (NoSuchFieldError unused273) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SF_TEAM_UNINVITE.ordinal()] = 274;
            } catch (NoSuchFieldError unused274) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_ADD_INVITEES.ordinal()] = 275;
            } catch (NoSuchFieldError unused275) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_ADD_LINK_EXPIRY.ordinal()] = 276;
            } catch (NoSuchFieldError unused276) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_ADD_LINK_PASSWORD.ordinal()] = 277;
            } catch (NoSuchFieldError unused277) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_ADD_MEMBER.ordinal()] = 278;
            } catch (NoSuchFieldError unused278) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_CHANGE_DOWNLOADS_POLICY.ordinal()] = 279;
            } catch (NoSuchFieldError unused279) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_CHANGE_INVITEE_ROLE.ordinal()] = 280;
            } catch (NoSuchFieldError unused280) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_CHANGE_LINK_AUDIENCE.ordinal()] = 281;
            } catch (NoSuchFieldError unused281) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_CHANGE_LINK_EXPIRY.ordinal()] = 282;
            } catch (NoSuchFieldError unused282) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_CHANGE_LINK_PASSWORD.ordinal()] = 283;
            } catch (NoSuchFieldError unused283) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_CHANGE_MEMBER_ROLE.ordinal()] = 284;
            } catch (NoSuchFieldError unused284) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_CHANGE_VIEWER_INFO_POLICY.ordinal()] = 285;
            } catch (NoSuchFieldError unused285) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_CLAIM_INVITATION.ordinal()] = 286;
            } catch (NoSuchFieldError unused286) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_COPY.ordinal()] = 287;
            } catch (NoSuchFieldError unused287) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_DOWNLOAD.ordinal()] = 288;
            } catch (NoSuchFieldError unused288) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_RELINQUISH_MEMBERSHIP.ordinal()] = 289;
            } catch (NoSuchFieldError unused289) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_REMOVE_INVITEES.ordinal()] = 290;
            } catch (NoSuchFieldError unused290) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_REMOVE_LINK_EXPIRY.ordinal()] = 291;
            } catch (NoSuchFieldError unused291) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_REMOVE_LINK_PASSWORD.ordinal()] = 292;
            } catch (NoSuchFieldError unused292) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_REMOVE_MEMBER.ordinal()] = 293;
            } catch (NoSuchFieldError unused293) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_REQUEST_ACCESS.ordinal()] = 294;
            } catch (NoSuchFieldError unused294) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_RESTORE_INVITEES.ordinal()] = 295;
            } catch (NoSuchFieldError unused295) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_RESTORE_MEMBER.ordinal()] = 296;
            } catch (NoSuchFieldError unused296) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_UNSHARE.ordinal()] = 297;
            } catch (NoSuchFieldError unused297) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_CONTENT_VIEW.ordinal()] = 298;
            } catch (NoSuchFieldError unused298) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_CHANGE_LINK_POLICY.ordinal()] = 299;
            } catch (NoSuchFieldError unused299) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_CHANGE_MEMBERS_INHERITANCE_POLICY.ordinal()] = 300;
            } catch (NoSuchFieldError unused300) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_CHANGE_MEMBERS_MANAGEMENT_POLICY.ordinal()] = 301;
            } catch (NoSuchFieldError unused301) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_CHANGE_MEMBERS_POLICY.ordinal()] = 302;
            } catch (NoSuchFieldError unused302) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_CREATE.ordinal()] = 303;
            } catch (NoSuchFieldError unused303) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_DECLINE_INVITATION.ordinal()] = 304;
            } catch (NoSuchFieldError unused304) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_MOUNT.ordinal()] = 305;
            } catch (NoSuchFieldError unused305) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_NEST.ordinal()] = 306;
            } catch (NoSuchFieldError unused306) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_TRANSFER_OWNERSHIP.ordinal()] = 307;
            } catch (NoSuchFieldError unused307) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_FOLDER_UNMOUNT.ordinal()] = 308;
            } catch (NoSuchFieldError unused308) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_ADD_EXPIRY.ordinal()] = 309;
            } catch (NoSuchFieldError unused309) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_CHANGE_EXPIRY.ordinal()] = 310;
            } catch (NoSuchFieldError unused310) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_CHANGE_VISIBILITY.ordinal()] = 311;
            } catch (NoSuchFieldError unused311) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_COPY.ordinal()] = 312;
            } catch (NoSuchFieldError unused312) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_CREATE.ordinal()] = 313;
            } catch (NoSuchFieldError unused313) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_DISABLE.ordinal()] = 314;
            } catch (NoSuchFieldError unused314) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_DOWNLOAD.ordinal()] = 315;
            } catch (NoSuchFieldError unused315) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_REMOVE_EXPIRY.ordinal()] = 316;
            } catch (NoSuchFieldError unused316) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SETTINGS_ADD_EXPIRATION.ordinal()] = 317;
            } catch (NoSuchFieldError unused317) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SETTINGS_ADD_PASSWORD.ordinal()] = 318;
            } catch (NoSuchFieldError unused318) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SETTINGS_ALLOW_DOWNLOAD_DISABLED.ordinal()] = 319;
            } catch (NoSuchFieldError unused319) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SETTINGS_ALLOW_DOWNLOAD_ENABLED.ordinal()] = 320;
            } catch (NoSuchFieldError unused320) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SETTINGS_CHANGE_AUDIENCE.ordinal()] = 321;
            } catch (NoSuchFieldError unused321) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SETTINGS_CHANGE_EXPIRATION.ordinal()] = 322;
            } catch (NoSuchFieldError unused322) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SETTINGS_CHANGE_PASSWORD.ordinal()] = 323;
            } catch (NoSuchFieldError unused323) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SETTINGS_REMOVE_EXPIRATION.ordinal()] = 324;
            } catch (NoSuchFieldError unused324) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SETTINGS_REMOVE_PASSWORD.ordinal()] = 325;
            } catch (NoSuchFieldError unused325) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_SHARE.ordinal()] = 326;
            } catch (NoSuchFieldError unused326) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_LINK_VIEW.ordinal()] = 327;
            } catch (NoSuchFieldError unused327) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARED_NOTE_OPENED.ordinal()] = 328;
            } catch (NoSuchFieldError unused328) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHMODEL_DISABLE_DOWNLOADS.ordinal()] = 329;
            } catch (NoSuchFieldError unused329) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHMODEL_ENABLE_DOWNLOADS.ordinal()] = 330;
            } catch (NoSuchFieldError unused330) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHMODEL_GROUP_SHARE.ordinal()] = 331;
            } catch (NoSuchFieldError unused331) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_ACCESS_GRANTED.ordinal()] = 332;
            } catch (NoSuchFieldError unused332) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_ADD_MEMBER.ordinal()] = 333;
            } catch (NoSuchFieldError unused333) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_ARCHIVED.ordinal()] = 334;
            } catch (NoSuchFieldError unused334) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_CREATED.ordinal()] = 335;
            } catch (NoSuchFieldError unused335) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_DELETE_COMMENT.ordinal()] = 336;
            } catch (NoSuchFieldError unused336) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_EDITED.ordinal()] = 337;
            } catch (NoSuchFieldError unused337) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_EDIT_COMMENT.ordinal()] = 338;
            } catch (NoSuchFieldError unused338) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_FILE_ADDED.ordinal()] = 339;
            } catch (NoSuchFieldError unused339) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_FILE_DOWNLOAD.ordinal()] = 340;
            } catch (NoSuchFieldError unused340) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_FILE_REMOVED.ordinal()] = 341;
            } catch (NoSuchFieldError unused341) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_FILE_VIEW.ordinal()] = 342;
            } catch (NoSuchFieldError unused342) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_PERMANENTLY_DELETED.ordinal()] = 343;
            } catch (NoSuchFieldError unused343) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_POST_COMMENT.ordinal()] = 344;
            } catch (NoSuchFieldError unused344) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_REMOVE_MEMBER.ordinal()] = 345;
            } catch (NoSuchFieldError unused345) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_RENAMED.ordinal()] = 346;
            } catch (NoSuchFieldError unused346) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_REQUEST_ACCESS.ordinal()] = 347;
            } catch (NoSuchFieldError unused347) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_RESOLVE_COMMENT.ordinal()] = 348;
            } catch (NoSuchFieldError unused348) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_RESTORED.ordinal()] = 349;
            } catch (NoSuchFieldError unused349) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_TRASHED.ordinal()] = 350;
            } catch (NoSuchFieldError unused350) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_TRASHED_DEPRECATED.ordinal()] = 351;
            } catch (NoSuchFieldError unused351) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_UNRESOLVE_COMMENT.ordinal()] = 352;
            } catch (NoSuchFieldError unused352) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_UNTRASHED.ordinal()] = 353;
            } catch (NoSuchFieldError unused353) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_UNTRASHED_DEPRECATED.ordinal()] = 354;
            } catch (NoSuchFieldError unused354) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_VIEW.ordinal()] = 355;
            } catch (NoSuchFieldError unused355) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_ADD_CERT.ordinal()] = 356;
            } catch (NoSuchFieldError unused356) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_ADD_LOGIN_URL.ordinal()] = 357;
            } catch (NoSuchFieldError unused357) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_ADD_LOGOUT_URL.ordinal()] = 358;
            } catch (NoSuchFieldError unused358) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_CHANGE_CERT.ordinal()] = 359;
            } catch (NoSuchFieldError unused359) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_CHANGE_LOGIN_URL.ordinal()] = 360;
            } catch (NoSuchFieldError unused360) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_CHANGE_LOGOUT_URL.ordinal()] = 361;
            } catch (NoSuchFieldError unused361) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_CHANGE_SAML_IDENTITY_MODE.ordinal()] = 362;
            } catch (NoSuchFieldError unused362) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_REMOVE_CERT.ordinal()] = 363;
            } catch (NoSuchFieldError unused363) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_REMOVE_LOGIN_URL.ordinal()] = 364;
            } catch (NoSuchFieldError unused364) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_REMOVE_LOGOUT_URL.ordinal()] = 365;
            } catch (NoSuchFieldError unused365) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_FOLDER_CHANGE_STATUS.ordinal()] = 366;
            } catch (NoSuchFieldError unused366) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_FOLDER_CREATE.ordinal()] = 367;
            } catch (NoSuchFieldError unused367) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_FOLDER_DOWNGRADE.ordinal()] = 368;
            } catch (NoSuchFieldError unused368) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_FOLDER_PERMANENTLY_DELETE.ordinal()] = 369;
            } catch (NoSuchFieldError unused369) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_FOLDER_RENAME.ordinal()] = 370;
            } catch (NoSuchFieldError unused370) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_SELECTIVE_SYNC_SETTINGS_CHANGED.ordinal()] = 371;
            } catch (NoSuchFieldError unused371) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ACCOUNT_CAPTURE_CHANGE_POLICY.ordinal()] = 372;
            } catch (NoSuchFieldError unused372) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ADMIN_EMAIL_REMINDERS_CHANGED.ordinal()] = 373;
            } catch (NoSuchFieldError unused373) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ALLOW_DOWNLOAD_DISABLED.ordinal()] = 374;
            } catch (NoSuchFieldError unused374) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ALLOW_DOWNLOAD_ENABLED.ordinal()] = 375;
            } catch (NoSuchFieldError unused375) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.APP_PERMISSIONS_CHANGED.ordinal()] = 376;
            } catch (NoSuchFieldError unused376) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CAMERA_UPLOADS_POLICY_CHANGED.ordinal()] = 377;
            } catch (NoSuchFieldError unused377) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CAPTURE_TRANSCRIPT_POLICY_CHANGED.ordinal()] = 378;
            } catch (NoSuchFieldError unused378) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CLASSIFICATION_CHANGE_POLICY.ordinal()] = 379;
            } catch (NoSuchFieldError unused379) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.COMPUTER_BACKUP_POLICY_CHANGED.ordinal()] = 380;
            } catch (NoSuchFieldError unused380) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CONTENT_ADMINISTRATION_POLICY_CHANGED.ordinal()] = 381;
            } catch (NoSuchFieldError unused381) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DATA_PLACEMENT_RESTRICTION_CHANGE_POLICY.ordinal()] = 382;
            } catch (NoSuchFieldError unused382) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DATA_PLACEMENT_RESTRICTION_SATISFY_POLICY.ordinal()] = 383;
            } catch (NoSuchFieldError unused383) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_APPROVALS_ADD_EXCEPTION.ordinal()] = 384;
            } catch (NoSuchFieldError unused384) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_APPROVALS_CHANGE_DESKTOP_POLICY.ordinal()] = 385;
            } catch (NoSuchFieldError unused385) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_APPROVALS_CHANGE_MOBILE_POLICY.ordinal()] = 386;
            } catch (NoSuchFieldError unused386) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_APPROVALS_CHANGE_OVERAGE_ACTION.ordinal()] = 387;
            } catch (NoSuchFieldError unused387) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_APPROVALS_CHANGE_UNLINK_ACTION.ordinal()] = 388;
            } catch (NoSuchFieldError unused388) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DEVICE_APPROVALS_REMOVE_EXCEPTION.ordinal()] = 389;
            } catch (NoSuchFieldError unused389) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DIRECTORY_RESTRICTIONS_ADD_MEMBERS.ordinal()] = 390;
            } catch (NoSuchFieldError unused390) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DIRECTORY_RESTRICTIONS_REMOVE_MEMBERS.ordinal()] = 391;
            } catch (NoSuchFieldError unused391) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DROPBOX_PASSWORDS_POLICY_CHANGED.ordinal()] = 392;
            } catch (NoSuchFieldError unused392) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EMAIL_INGEST_POLICY_CHANGED.ordinal()] = 393;
            } catch (NoSuchFieldError unused393) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EMM_ADD_EXCEPTION.ordinal()] = 394;
            } catch (NoSuchFieldError unused394) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EMM_CHANGE_POLICY.ordinal()] = 395;
            } catch (NoSuchFieldError unused395) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EMM_REMOVE_EXCEPTION.ordinal()] = 396;
            } catch (NoSuchFieldError unused396) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EXTENDED_VERSION_HISTORY_CHANGE_POLICY.ordinal()] = 397;
            } catch (NoSuchFieldError unused397) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.EXTERNAL_DRIVE_BACKUP_POLICY_CHANGED.ordinal()] = 398;
            } catch (NoSuchFieldError unused398) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_COMMENTS_CHANGE_POLICY.ordinal()] = 399;
            } catch (NoSuchFieldError unused399) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_LOCKING_POLICY_CHANGED.ordinal()] = 400;
            } catch (NoSuchFieldError unused400) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_PROVIDER_MIGRATION_POLICY_CHANGED.ordinal()] = 401;
            } catch (NoSuchFieldError unused401) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_REQUESTS_CHANGE_POLICY.ordinal()] = 402;
            } catch (NoSuchFieldError unused402) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_REQUESTS_EMAILS_ENABLED.ordinal()] = 403;
            } catch (NoSuchFieldError unused403) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_REQUESTS_EMAILS_RESTRICTED_TO_TEAM_ONLY.ordinal()] = 404;
            } catch (NoSuchFieldError unused404) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FILE_TRANSFERS_POLICY_CHANGED.ordinal()] = 405;
            } catch (NoSuchFieldError unused405) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.FOLDER_LINK_RESTRICTION_POLICY_CHANGED.ordinal()] = 406;
            } catch (NoSuchFieldError unused406) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GOOGLE_SSO_CHANGE_POLICY.ordinal()] = 407;
            } catch (NoSuchFieldError unused407) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GROUP_USER_MANAGEMENT_CHANGE_POLICY.ordinal()] = 408;
            } catch (NoSuchFieldError unused408) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.INTEGRATION_POLICY_CHANGED.ordinal()] = 409;
            } catch (NoSuchFieldError unused409) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.INVITE_ACCEPTANCE_EMAIL_POLICY_CHANGED.ordinal()] = 410;
            } catch (NoSuchFieldError unused410) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_REQUESTS_CHANGE_POLICY.ordinal()] = 411;
            } catch (NoSuchFieldError unused411) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SEND_INVITE_POLICY_CHANGED.ordinal()] = 412;
            } catch (NoSuchFieldError unused412) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SPACE_LIMITS_ADD_EXCEPTION.ordinal()] = 413;
            } catch (NoSuchFieldError unused413) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SPACE_LIMITS_CHANGE_CAPS_TYPE_POLICY.ordinal()] = 414;
            } catch (NoSuchFieldError unused414) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SPACE_LIMITS_CHANGE_POLICY.ordinal()] = 415;
            } catch (NoSuchFieldError unused415) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SPACE_LIMITS_REMOVE_EXCEPTION.ordinal()] = 416;
            } catch (NoSuchFieldError unused416) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MEMBER_SUGGESTIONS_CHANGE_POLICY.ordinal()] = 417;
            } catch (NoSuchFieldError unused417) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.MICROSOFT_OFFICE_ADDIN_CHANGE_POLICY.ordinal()] = 418;
            } catch (NoSuchFieldError unused418) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.NETWORK_CONTROL_CHANGE_POLICY.ordinal()] = 419;
            } catch (NoSuchFieldError unused419) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CHANGE_DEPLOYMENT_POLICY.ordinal()] = 420;
            } catch (NoSuchFieldError unused420) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CHANGE_MEMBER_LINK_POLICY.ordinal()] = 421;
            } catch (NoSuchFieldError unused421) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CHANGE_MEMBER_POLICY.ordinal()] = 422;
            } catch (NoSuchFieldError unused422) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_CHANGE_POLICY.ordinal()] = 423;
            } catch (NoSuchFieldError unused423) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DEFAULT_FOLDER_POLICY_CHANGED.ordinal()] = 424;
            } catch (NoSuchFieldError unused424) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_DESKTOP_POLICY_CHANGED.ordinal()] = 425;
            } catch (NoSuchFieldError unused425) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_ENABLED_USERS_GROUP_ADDITION.ordinal()] = 426;
            } catch (NoSuchFieldError unused426) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PAPER_ENABLED_USERS_GROUP_REMOVAL.ordinal()] = 427;
            } catch (NoSuchFieldError unused427) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PASSWORD_STRENGTH_REQUIREMENTS_CHANGE_POLICY.ordinal()] = 428;
            } catch (NoSuchFieldError unused428) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.PERMANENT_DELETE_CHANGE_POLICY.ordinal()] = 429;
            } catch (NoSuchFieldError unused429) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.RESELLER_SUPPORT_CHANGE_POLICY.ordinal()] = 430;
            } catch (NoSuchFieldError unused430) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.REWIND_POLICY_CHANGED.ordinal()] = 431;
            } catch (NoSuchFieldError unused431) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SEND_FOR_SIGNATURE_POLICY_CHANGED.ordinal()] = 432;
            } catch (NoSuchFieldError unused432) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARING_CHANGE_FOLDER_JOIN_POLICY.ordinal()] = 433;
            } catch (NoSuchFieldError unused433) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARING_CHANGE_LINK_ALLOW_CHANGE_EXPIRATION_POLICY.ordinal()] = 434;
            } catch (NoSuchFieldError unused434) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARING_CHANGE_LINK_DEFAULT_EXPIRATION_POLICY.ordinal()] = 435;
            } catch (NoSuchFieldError unused435) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARING_CHANGE_LINK_ENFORCE_PASSWORD_POLICY.ordinal()] = 436;
            } catch (NoSuchFieldError unused436) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARING_CHANGE_LINK_POLICY.ordinal()] = 437;
            } catch (NoSuchFieldError unused437) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHARING_CHANGE_MEMBER_POLICY.ordinal()] = 438;
            } catch (NoSuchFieldError unused438) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_CHANGE_DOWNLOAD_POLICY.ordinal()] = 439;
            } catch (NoSuchFieldError unused439) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_CHANGE_ENABLED_POLICY.ordinal()] = 440;
            } catch (NoSuchFieldError unused440) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SHOWCASE_CHANGE_EXTERNAL_SHARING_POLICY.ordinal()] = 441;
            } catch (NoSuchFieldError unused441) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SMARTER_SMART_SYNC_POLICY_CHANGED.ordinal()] = 442;
            } catch (NoSuchFieldError unused442) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SMART_SYNC_CHANGE_POLICY.ordinal()] = 443;
            } catch (NoSuchFieldError unused443) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SMART_SYNC_NOT_OPT_OUT.ordinal()] = 444;
            } catch (NoSuchFieldError unused444) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SMART_SYNC_OPT_OUT.ordinal()] = 445;
            } catch (NoSuchFieldError unused445) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.SSO_CHANGE_POLICY.ordinal()] = 446;
            } catch (NoSuchFieldError unused446) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_BRANDING_POLICY_CHANGED.ordinal()] = 447;
            } catch (NoSuchFieldError unused447) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_EXTENSIONS_POLICY_CHANGED.ordinal()] = 448;
            } catch (NoSuchFieldError unused448) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_SELECTIVE_SYNC_POLICY_CHANGED.ordinal()] = 449;
            } catch (NoSuchFieldError unused449) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_SHARING_WHITELIST_SUBJECTS_CHANGED.ordinal()] = 450;
            } catch (NoSuchFieldError unused450) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_ADD_EXCEPTION.ordinal()] = 451;
            } catch (NoSuchFieldError unused451) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_CHANGE_POLICY.ordinal()] = 452;
            } catch (NoSuchFieldError unused452) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_REMOVE_EXCEPTION.ordinal()] = 453;
            } catch (NoSuchFieldError unused453) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TWO_ACCOUNT_CHANGE_POLICY.ordinal()] = 454;
            } catch (NoSuchFieldError unused454) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.VIEWER_INFO_POLICY_CHANGED.ordinal()] = 455;
            } catch (NoSuchFieldError unused455) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.WATERMARKING_POLICY_CHANGED.ordinal()] = 456;
            } catch (NoSuchFieldError unused456) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.WEB_SESSIONS_CHANGE_ACTIVE_SESSION_LIMIT.ordinal()] = 457;
            } catch (NoSuchFieldError unused457) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.WEB_SESSIONS_CHANGE_FIXED_LENGTH_POLICY.ordinal()] = 458;
            } catch (NoSuchFieldError unused458) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.WEB_SESSIONS_CHANGE_IDLE_LENGTH_POLICY.ordinal()] = 459;
            } catch (NoSuchFieldError unused459) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DATA_RESIDENCY_MIGRATION_REQUEST_SUCCESSFUL.ordinal()] = 460;
            } catch (NoSuchFieldError unused460) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.DATA_RESIDENCY_MIGRATION_REQUEST_UNSUCCESSFUL.ordinal()] = 461;
            } catch (NoSuchFieldError unused461) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_FROM.ordinal()] = 462;
            } catch (NoSuchFieldError unused462) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_TO.ordinal()] = 463;
            } catch (NoSuchFieldError unused463) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_PROFILE_ADD_BACKGROUND.ordinal()] = 464;
            } catch (NoSuchFieldError unused464) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_PROFILE_ADD_LOGO.ordinal()] = 465;
            } catch (NoSuchFieldError unused465) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_PROFILE_CHANGE_BACKGROUND.ordinal()] = 466;
            } catch (NoSuchFieldError unused466) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_PROFILE_CHANGE_DEFAULT_LANGUAGE.ordinal()] = 467;
            } catch (NoSuchFieldError unused467) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_PROFILE_CHANGE_LOGO.ordinal()] = 468;
            } catch (NoSuchFieldError unused468) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_PROFILE_CHANGE_NAME.ordinal()] = 469;
            } catch (NoSuchFieldError unused469) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_PROFILE_REMOVE_BACKGROUND.ordinal()] = 470;
            } catch (NoSuchFieldError unused470) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_PROFILE_REMOVE_LOGO.ordinal()] = 471;
            } catch (NoSuchFieldError unused471) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_ADD_BACKUP_PHONE.ordinal()] = 472;
            } catch (NoSuchFieldError unused472) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_ADD_SECURITY_KEY.ordinal()] = 473;
            } catch (NoSuchFieldError unused473) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_CHANGE_BACKUP_PHONE.ordinal()] = 474;
            } catch (NoSuchFieldError unused474) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_CHANGE_STATUS.ordinal()] = 475;
            } catch (NoSuchFieldError unused475) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_REMOVE_BACKUP_PHONE.ordinal()] = 476;
            } catch (NoSuchFieldError unused476) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_REMOVE_SECURITY_KEY.ordinal()] = 477;
            } catch (NoSuchFieldError unused477) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TFA_RESET.ordinal()] = 478;
            } catch (NoSuchFieldError unused478) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CHANGED_ENTERPRISE_ADMIN_ROLE.ordinal()] = 479;
            } catch (NoSuchFieldError unused479) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.CHANGED_ENTERPRISE_CONNECTED_TEAM_STATUS.ordinal()] = 480;
            } catch (NoSuchFieldError unused480) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ENDED_ENTERPRISE_ADMIN_SESSION.ordinal()] = 481;
            } catch (NoSuchFieldError unused481) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ENDED_ENTERPRISE_ADMIN_SESSION_DEPRECATED.ordinal()] = 482;
            } catch (NoSuchFieldError unused482) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.ENTERPRISE_SETTINGS_LOCKING.ordinal()] = 483;
            } catch (NoSuchFieldError unused483) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.GUEST_ADMIN_CHANGE_STATUS.ordinal()] = 484;
            } catch (NoSuchFieldError unused484) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.STARTED_ENTERPRISE_ADMIN_SESSION.ordinal()] = 485;
            } catch (NoSuchFieldError unused485) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_ACCEPTED.ordinal()] = 486;
            } catch (NoSuchFieldError unused486) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_ACCEPTED_SHOWN_TO_PRIMARY_TEAM.ordinal()] = 487;
            } catch (NoSuchFieldError unused487) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_ACCEPTED_SHOWN_TO_SECONDARY_TEAM.ordinal()] = 488;
            } catch (NoSuchFieldError unused488) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_AUTO_CANCELED.ordinal()] = 489;
            } catch (NoSuchFieldError unused489) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_CANCELED.ordinal()] = 490;
            } catch (NoSuchFieldError unused490) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_CANCELED_SHOWN_TO_PRIMARY_TEAM.ordinal()] = 491;
            } catch (NoSuchFieldError unused491) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_CANCELED_SHOWN_TO_SECONDARY_TEAM.ordinal()] = 492;
            } catch (NoSuchFieldError unused492) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_EXPIRED.ordinal()] = 493;
            } catch (NoSuchFieldError unused493) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_EXPIRED_SHOWN_TO_PRIMARY_TEAM.ordinal()] = 494;
            } catch (NoSuchFieldError unused494) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_EXPIRED_SHOWN_TO_SECONDARY_TEAM.ordinal()] = 495;
            } catch (NoSuchFieldError unused495) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_REJECTED_SHOWN_TO_PRIMARY_TEAM.ordinal()] = 496;
            } catch (NoSuchFieldError unused496) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_REJECTED_SHOWN_TO_SECONDARY_TEAM.ordinal()] = 497;
            } catch (NoSuchFieldError unused497) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_REMINDER.ordinal()] = 498;
            } catch (NoSuchFieldError unused498) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_REMINDER_SHOWN_TO_PRIMARY_TEAM.ordinal()] = 499;
            } catch (NoSuchFieldError unused499) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_REMINDER_SHOWN_TO_SECONDARY_TEAM.ordinal()] = 500;
            } catch (NoSuchFieldError unused500) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_REVOKED.ordinal()] = 501;
            } catch (NoSuchFieldError unused501) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_SENT_SHOWN_TO_PRIMARY_TEAM.ordinal()] = 502;
            } catch (NoSuchFieldError unused502) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[EventTypeArg.TEAM_MERGE_REQUEST_SENT_SHOWN_TO_SECONDARY_TEAM.ordinal()] = 503;
            } catch (NoSuchFieldError unused503) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<EventTypeArg> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public EventTypeArg deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                throw new d61(f61Var);
            }
            EventTypeArg eventTypeArg = "admin_alerting_alert_state_changed".equals(readTag) ? EventTypeArg.ADMIN_ALERTING_ALERT_STATE_CHANGED : "admin_alerting_changed_alert_config".equals(readTag) ? EventTypeArg.ADMIN_ALERTING_CHANGED_ALERT_CONFIG : "admin_alerting_triggered_alert".equals(readTag) ? EventTypeArg.ADMIN_ALERTING_TRIGGERED_ALERT : "ransomware_restore_process_completed".equals(readTag) ? EventTypeArg.RANSOMWARE_RESTORE_PROCESS_COMPLETED : "ransomware_restore_process_started".equals(readTag) ? EventTypeArg.RANSOMWARE_RESTORE_PROCESS_STARTED : "app_blocked_by_permissions".equals(readTag) ? EventTypeArg.APP_BLOCKED_BY_PERMISSIONS : "app_link_team".equals(readTag) ? EventTypeArg.APP_LINK_TEAM : "app_link_user".equals(readTag) ? EventTypeArg.APP_LINK_USER : "app_unlink_team".equals(readTag) ? EventTypeArg.APP_UNLINK_TEAM : "app_unlink_user".equals(readTag) ? EventTypeArg.APP_UNLINK_USER : "integration_connected".equals(readTag) ? EventTypeArg.INTEGRATION_CONNECTED : "integration_disconnected".equals(readTag) ? EventTypeArg.INTEGRATION_DISCONNECTED : "file_add_comment".equals(readTag) ? EventTypeArg.FILE_ADD_COMMENT : "file_change_comment_subscription".equals(readTag) ? EventTypeArg.FILE_CHANGE_COMMENT_SUBSCRIPTION : "file_delete_comment".equals(readTag) ? EventTypeArg.FILE_DELETE_COMMENT : "file_edit_comment".equals(readTag) ? EventTypeArg.FILE_EDIT_COMMENT : "file_like_comment".equals(readTag) ? EventTypeArg.FILE_LIKE_COMMENT : "file_resolve_comment".equals(readTag) ? EventTypeArg.FILE_RESOLVE_COMMENT : "file_unlike_comment".equals(readTag) ? EventTypeArg.FILE_UNLIKE_COMMENT : "file_unresolve_comment".equals(readTag) ? EventTypeArg.FILE_UNRESOLVE_COMMENT : "governance_policy_add_folders".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_ADD_FOLDERS : "governance_policy_add_folder_failed".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_ADD_FOLDER_FAILED : "governance_policy_content_disposed".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_CONTENT_DISPOSED : "governance_policy_create".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_CREATE : "governance_policy_delete".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_DELETE : "governance_policy_edit_details".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_EDIT_DETAILS : "governance_policy_edit_duration".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_EDIT_DURATION : "governance_policy_export_created".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_EXPORT_CREATED : "governance_policy_export_removed".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_EXPORT_REMOVED : "governance_policy_remove_folders".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_REMOVE_FOLDERS : "governance_policy_report_created".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_REPORT_CREATED : "governance_policy_zip_part_downloaded".equals(readTag) ? EventTypeArg.GOVERNANCE_POLICY_ZIP_PART_DOWNLOADED : "legal_holds_activate_a_hold".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_ACTIVATE_A_HOLD : "legal_holds_add_members".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_ADD_MEMBERS : "legal_holds_change_hold_details".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_CHANGE_HOLD_DETAILS : "legal_holds_change_hold_name".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_CHANGE_HOLD_NAME : "legal_holds_export_a_hold".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_EXPORT_A_HOLD : "legal_holds_export_cancelled".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_EXPORT_CANCELLED : "legal_holds_export_downloaded".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_EXPORT_DOWNLOADED : "legal_holds_export_removed".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_EXPORT_REMOVED : "legal_holds_release_a_hold".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_RELEASE_A_HOLD : "legal_holds_remove_members".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_REMOVE_MEMBERS : "legal_holds_report_a_hold".equals(readTag) ? EventTypeArg.LEGAL_HOLDS_REPORT_A_HOLD : "device_change_ip_desktop".equals(readTag) ? EventTypeArg.DEVICE_CHANGE_IP_DESKTOP : "device_change_ip_mobile".equals(readTag) ? EventTypeArg.DEVICE_CHANGE_IP_MOBILE : "device_change_ip_web".equals(readTag) ? EventTypeArg.DEVICE_CHANGE_IP_WEB : "device_delete_on_unlink_fail".equals(readTag) ? EventTypeArg.DEVICE_DELETE_ON_UNLINK_FAIL : "device_delete_on_unlink_success".equals(readTag) ? EventTypeArg.DEVICE_DELETE_ON_UNLINK_SUCCESS : "device_link_fail".equals(readTag) ? EventTypeArg.DEVICE_LINK_FAIL : "device_link_success".equals(readTag) ? EventTypeArg.DEVICE_LINK_SUCCESS : "device_management_disabled".equals(readTag) ? EventTypeArg.DEVICE_MANAGEMENT_DISABLED : "device_management_enabled".equals(readTag) ? EventTypeArg.DEVICE_MANAGEMENT_ENABLED : "device_sync_backup_status_changed".equals(readTag) ? EventTypeArg.DEVICE_SYNC_BACKUP_STATUS_CHANGED : "device_unlink".equals(readTag) ? EventTypeArg.DEVICE_UNLINK : "dropbox_passwords_exported".equals(readTag) ? EventTypeArg.DROPBOX_PASSWORDS_EXPORTED : "dropbox_passwords_new_device_enrolled".equals(readTag) ? EventTypeArg.DROPBOX_PASSWORDS_NEW_DEVICE_ENROLLED : "emm_refresh_auth_token".equals(readTag) ? EventTypeArg.EMM_REFRESH_AUTH_TOKEN : "external_drive_backup_eligibility_status_checked".equals(readTag) ? EventTypeArg.EXTERNAL_DRIVE_BACKUP_ELIGIBILITY_STATUS_CHECKED : "external_drive_backup_status_changed".equals(readTag) ? EventTypeArg.EXTERNAL_DRIVE_BACKUP_STATUS_CHANGED : "account_capture_change_availability".equals(readTag) ? EventTypeArg.ACCOUNT_CAPTURE_CHANGE_AVAILABILITY : "account_capture_migrate_account".equals(readTag) ? EventTypeArg.ACCOUNT_CAPTURE_MIGRATE_ACCOUNT : "account_capture_notification_emails_sent".equals(readTag) ? EventTypeArg.ACCOUNT_CAPTURE_NOTIFICATION_EMAILS_SENT : "account_capture_relinquish_account".equals(readTag) ? EventTypeArg.ACCOUNT_CAPTURE_RELINQUISH_ACCOUNT : "disabled_domain_invites".equals(readTag) ? EventTypeArg.DISABLED_DOMAIN_INVITES : "domain_invites_approve_request_to_join_team".equals(readTag) ? EventTypeArg.DOMAIN_INVITES_APPROVE_REQUEST_TO_JOIN_TEAM : "domain_invites_decline_request_to_join_team".equals(readTag) ? EventTypeArg.DOMAIN_INVITES_DECLINE_REQUEST_TO_JOIN_TEAM : "domain_invites_email_existing_users".equals(readTag) ? EventTypeArg.DOMAIN_INVITES_EMAIL_EXISTING_USERS : "domain_invites_request_to_join_team".equals(readTag) ? EventTypeArg.DOMAIN_INVITES_REQUEST_TO_JOIN_TEAM : "domain_invites_set_invite_new_user_pref_to_no".equals(readTag) ? EventTypeArg.DOMAIN_INVITES_SET_INVITE_NEW_USER_PREF_TO_NO : "domain_invites_set_invite_new_user_pref_to_yes".equals(readTag) ? EventTypeArg.DOMAIN_INVITES_SET_INVITE_NEW_USER_PREF_TO_YES : "domain_verification_add_domain_fail".equals(readTag) ? EventTypeArg.DOMAIN_VERIFICATION_ADD_DOMAIN_FAIL : "domain_verification_add_domain_success".equals(readTag) ? EventTypeArg.DOMAIN_VERIFICATION_ADD_DOMAIN_SUCCESS : "domain_verification_remove_domain".equals(readTag) ? EventTypeArg.DOMAIN_VERIFICATION_REMOVE_DOMAIN : "enabled_domain_invites".equals(readTag) ? EventTypeArg.ENABLED_DOMAIN_INVITES : "team_encryption_key_cancel_key_deletion".equals(readTag) ? EventTypeArg.TEAM_ENCRYPTION_KEY_CANCEL_KEY_DELETION : "team_encryption_key_create_key".equals(readTag) ? EventTypeArg.TEAM_ENCRYPTION_KEY_CREATE_KEY : "team_encryption_key_delete_key".equals(readTag) ? EventTypeArg.TEAM_ENCRYPTION_KEY_DELETE_KEY : "team_encryption_key_disable_key".equals(readTag) ? EventTypeArg.TEAM_ENCRYPTION_KEY_DISABLE_KEY : "team_encryption_key_enable_key".equals(readTag) ? EventTypeArg.TEAM_ENCRYPTION_KEY_ENABLE_KEY : "team_encryption_key_rotate_key".equals(readTag) ? EventTypeArg.TEAM_ENCRYPTION_KEY_ROTATE_KEY : "team_encryption_key_schedule_key_deletion".equals(readTag) ? EventTypeArg.TEAM_ENCRYPTION_KEY_SCHEDULE_KEY_DELETION : "apply_naming_convention".equals(readTag) ? EventTypeArg.APPLY_NAMING_CONVENTION : "create_folder".equals(readTag) ? EventTypeArg.CREATE_FOLDER : "file_add".equals(readTag) ? EventTypeArg.FILE_ADD : "file_add_from_automation".equals(readTag) ? EventTypeArg.FILE_ADD_FROM_AUTOMATION : "file_copy".equals(readTag) ? EventTypeArg.FILE_COPY : "file_delete".equals(readTag) ? EventTypeArg.FILE_DELETE : "file_download".equals(readTag) ? EventTypeArg.FILE_DOWNLOAD : "file_edit".equals(readTag) ? EventTypeArg.FILE_EDIT : "file_get_copy_reference".equals(readTag) ? EventTypeArg.FILE_GET_COPY_REFERENCE : "file_locking_lock_status_changed".equals(readTag) ? EventTypeArg.FILE_LOCKING_LOCK_STATUS_CHANGED : "file_move".equals(readTag) ? EventTypeArg.FILE_MOVE : "file_permanently_delete".equals(readTag) ? EventTypeArg.FILE_PERMANENTLY_DELETE : "file_preview".equals(readTag) ? EventTypeArg.FILE_PREVIEW : "file_rename".equals(readTag) ? EventTypeArg.FILE_RENAME : "file_restore".equals(readTag) ? EventTypeArg.FILE_RESTORE : "file_revert".equals(readTag) ? EventTypeArg.FILE_REVERT : "file_rollback_changes".equals(readTag) ? EventTypeArg.FILE_ROLLBACK_CHANGES : "file_save_copy_reference".equals(readTag) ? EventTypeArg.FILE_SAVE_COPY_REFERENCE : "folder_overview_description_changed".equals(readTag) ? EventTypeArg.FOLDER_OVERVIEW_DESCRIPTION_CHANGED : "folder_overview_item_pinned".equals(readTag) ? EventTypeArg.FOLDER_OVERVIEW_ITEM_PINNED : "folder_overview_item_unpinned".equals(readTag) ? EventTypeArg.FOLDER_OVERVIEW_ITEM_UNPINNED : "object_label_added".equals(readTag) ? EventTypeArg.OBJECT_LABEL_ADDED : "object_label_removed".equals(readTag) ? EventTypeArg.OBJECT_LABEL_REMOVED : "object_label_updated_value".equals(readTag) ? EventTypeArg.OBJECT_LABEL_UPDATED_VALUE : "organize_folder_with_tidy".equals(readTag) ? EventTypeArg.ORGANIZE_FOLDER_WITH_TIDY : "replay_file_delete".equals(readTag) ? EventTypeArg.REPLAY_FILE_DELETE : "rewind_folder".equals(readTag) ? EventTypeArg.REWIND_FOLDER : "undo_naming_convention".equals(readTag) ? EventTypeArg.UNDO_NAMING_CONVENTION : "undo_organize_folder_with_tidy".equals(readTag) ? EventTypeArg.UNDO_ORGANIZE_FOLDER_WITH_TIDY : "user_tags_added".equals(readTag) ? EventTypeArg.USER_TAGS_ADDED : "user_tags_removed".equals(readTag) ? EventTypeArg.USER_TAGS_REMOVED : "email_ingest_receive_file".equals(readTag) ? EventTypeArg.EMAIL_INGEST_RECEIVE_FILE : "file_request_change".equals(readTag) ? EventTypeArg.FILE_REQUEST_CHANGE : "file_request_close".equals(readTag) ? EventTypeArg.FILE_REQUEST_CLOSE : "file_request_create".equals(readTag) ? EventTypeArg.FILE_REQUEST_CREATE : "file_request_delete".equals(readTag) ? EventTypeArg.FILE_REQUEST_DELETE : "file_request_receive_file".equals(readTag) ? EventTypeArg.FILE_REQUEST_RECEIVE_FILE : "group_add_external_id".equals(readTag) ? EventTypeArg.GROUP_ADD_EXTERNAL_ID : "group_add_member".equals(readTag) ? EventTypeArg.GROUP_ADD_MEMBER : "group_change_external_id".equals(readTag) ? EventTypeArg.GROUP_CHANGE_EXTERNAL_ID : "group_change_management_type".equals(readTag) ? EventTypeArg.GROUP_CHANGE_MANAGEMENT_TYPE : "group_change_member_role".equals(readTag) ? EventTypeArg.GROUP_CHANGE_MEMBER_ROLE : "group_create".equals(readTag) ? EventTypeArg.GROUP_CREATE : "group_delete".equals(readTag) ? EventTypeArg.GROUP_DELETE : "group_description_updated".equals(readTag) ? EventTypeArg.GROUP_DESCRIPTION_UPDATED : "group_join_policy_updated".equals(readTag) ? EventTypeArg.GROUP_JOIN_POLICY_UPDATED : "group_moved".equals(readTag) ? EventTypeArg.GROUP_MOVED : "group_remove_external_id".equals(readTag) ? EventTypeArg.GROUP_REMOVE_EXTERNAL_ID : "group_remove_member".equals(readTag) ? EventTypeArg.GROUP_REMOVE_MEMBER : "group_rename".equals(readTag) ? EventTypeArg.GROUP_RENAME : "account_lock_or_unlocked".equals(readTag) ? EventTypeArg.ACCOUNT_LOCK_OR_UNLOCKED : "emm_error".equals(readTag) ? EventTypeArg.EMM_ERROR : "guest_admin_signed_in_via_trusted_teams".equals(readTag) ? EventTypeArg.GUEST_ADMIN_SIGNED_IN_VIA_TRUSTED_TEAMS : "guest_admin_signed_out_via_trusted_teams".equals(readTag) ? EventTypeArg.GUEST_ADMIN_SIGNED_OUT_VIA_TRUSTED_TEAMS : "login_fail".equals(readTag) ? EventTypeArg.LOGIN_FAIL : "login_success".equals(readTag) ? EventTypeArg.LOGIN_SUCCESS : "logout".equals(readTag) ? EventTypeArg.LOGOUT : "reseller_support_session_end".equals(readTag) ? EventTypeArg.RESELLER_SUPPORT_SESSION_END : "reseller_support_session_start".equals(readTag) ? EventTypeArg.RESELLER_SUPPORT_SESSION_START : "sign_in_as_session_end".equals(readTag) ? EventTypeArg.SIGN_IN_AS_SESSION_END : "sign_in_as_session_start".equals(readTag) ? EventTypeArg.SIGN_IN_AS_SESSION_START : "sso_error".equals(readTag) ? EventTypeArg.SSO_ERROR : "backup_admin_invitation_sent".equals(readTag) ? EventTypeArg.BACKUP_ADMIN_INVITATION_SENT : "backup_invitation_opened".equals(readTag) ? EventTypeArg.BACKUP_INVITATION_OPENED : "create_team_invite_link".equals(readTag) ? EventTypeArg.CREATE_TEAM_INVITE_LINK : "delete_team_invite_link".equals(readTag) ? EventTypeArg.DELETE_TEAM_INVITE_LINK : "member_add_external_id".equals(readTag) ? EventTypeArg.MEMBER_ADD_EXTERNAL_ID : "member_add_name".equals(readTag) ? EventTypeArg.MEMBER_ADD_NAME : "member_change_admin_role".equals(readTag) ? EventTypeArg.MEMBER_CHANGE_ADMIN_ROLE : "member_change_email".equals(readTag) ? EventTypeArg.MEMBER_CHANGE_EMAIL : "member_change_external_id".equals(readTag) ? EventTypeArg.MEMBER_CHANGE_EXTERNAL_ID : "member_change_membership_type".equals(readTag) ? EventTypeArg.MEMBER_CHANGE_MEMBERSHIP_TYPE : "member_change_name".equals(readTag) ? EventTypeArg.MEMBER_CHANGE_NAME : "member_change_reseller_role".equals(readTag) ? EventTypeArg.MEMBER_CHANGE_RESELLER_ROLE : "member_change_status".equals(readTag) ? EventTypeArg.MEMBER_CHANGE_STATUS : "member_delete_manual_contacts".equals(readTag) ? EventTypeArg.MEMBER_DELETE_MANUAL_CONTACTS : "member_delete_profile_photo".equals(readTag) ? EventTypeArg.MEMBER_DELETE_PROFILE_PHOTO : "member_permanently_delete_account_contents".equals(readTag) ? EventTypeArg.MEMBER_PERMANENTLY_DELETE_ACCOUNT_CONTENTS : "member_remove_external_id".equals(readTag) ? EventTypeArg.MEMBER_REMOVE_EXTERNAL_ID : "member_set_profile_photo".equals(readTag) ? EventTypeArg.MEMBER_SET_PROFILE_PHOTO : "member_space_limits_add_custom_quota".equals(readTag) ? EventTypeArg.MEMBER_SPACE_LIMITS_ADD_CUSTOM_QUOTA : "member_space_limits_change_custom_quota".equals(readTag) ? EventTypeArg.MEMBER_SPACE_LIMITS_CHANGE_CUSTOM_QUOTA : "member_space_limits_change_status".equals(readTag) ? EventTypeArg.MEMBER_SPACE_LIMITS_CHANGE_STATUS : "member_space_limits_remove_custom_quota".equals(readTag) ? EventTypeArg.MEMBER_SPACE_LIMITS_REMOVE_CUSTOM_QUOTA : "member_suggest".equals(readTag) ? EventTypeArg.MEMBER_SUGGEST : "member_transfer_account_contents".equals(readTag) ? EventTypeArg.MEMBER_TRANSFER_ACCOUNT_CONTENTS : "pending_secondary_email_added".equals(readTag) ? EventTypeArg.PENDING_SECONDARY_EMAIL_ADDED : "secondary_email_deleted".equals(readTag) ? EventTypeArg.SECONDARY_EMAIL_DELETED : "secondary_email_verified".equals(readTag) ? EventTypeArg.SECONDARY_EMAIL_VERIFIED : "secondary_mails_policy_changed".equals(readTag) ? EventTypeArg.SECONDARY_MAILS_POLICY_CHANGED : "binder_add_page".equals(readTag) ? EventTypeArg.BINDER_ADD_PAGE : "binder_add_section".equals(readTag) ? EventTypeArg.BINDER_ADD_SECTION : "binder_remove_page".equals(readTag) ? EventTypeArg.BINDER_REMOVE_PAGE : "binder_remove_section".equals(readTag) ? EventTypeArg.BINDER_REMOVE_SECTION : "binder_rename_page".equals(readTag) ? EventTypeArg.BINDER_RENAME_PAGE : "binder_rename_section".equals(readTag) ? EventTypeArg.BINDER_RENAME_SECTION : "binder_reorder_page".equals(readTag) ? EventTypeArg.BINDER_REORDER_PAGE : "binder_reorder_section".equals(readTag) ? EventTypeArg.BINDER_REORDER_SECTION : "paper_content_add_member".equals(readTag) ? EventTypeArg.PAPER_CONTENT_ADD_MEMBER : "paper_content_add_to_folder".equals(readTag) ? EventTypeArg.PAPER_CONTENT_ADD_TO_FOLDER : "paper_content_archive".equals(readTag) ? EventTypeArg.PAPER_CONTENT_ARCHIVE : "paper_content_create".equals(readTag) ? EventTypeArg.PAPER_CONTENT_CREATE : "paper_content_permanently_delete".equals(readTag) ? EventTypeArg.PAPER_CONTENT_PERMANENTLY_DELETE : "paper_content_remove_from_folder".equals(readTag) ? EventTypeArg.PAPER_CONTENT_REMOVE_FROM_FOLDER : "paper_content_remove_member".equals(readTag) ? EventTypeArg.PAPER_CONTENT_REMOVE_MEMBER : "paper_content_rename".equals(readTag) ? EventTypeArg.PAPER_CONTENT_RENAME : "paper_content_restore".equals(readTag) ? EventTypeArg.PAPER_CONTENT_RESTORE : "paper_doc_add_comment".equals(readTag) ? EventTypeArg.PAPER_DOC_ADD_COMMENT : "paper_doc_change_member_role".equals(readTag) ? EventTypeArg.PAPER_DOC_CHANGE_MEMBER_ROLE : "paper_doc_change_sharing_policy".equals(readTag) ? EventTypeArg.PAPER_DOC_CHANGE_SHARING_POLICY : "paper_doc_change_subscription".equals(readTag) ? EventTypeArg.PAPER_DOC_CHANGE_SUBSCRIPTION : "paper_doc_deleted".equals(readTag) ? EventTypeArg.PAPER_DOC_DELETED : "paper_doc_delete_comment".equals(readTag) ? EventTypeArg.PAPER_DOC_DELETE_COMMENT : "paper_doc_download".equals(readTag) ? EventTypeArg.PAPER_DOC_DOWNLOAD : "paper_doc_edit".equals(readTag) ? EventTypeArg.PAPER_DOC_EDIT : "paper_doc_edit_comment".equals(readTag) ? EventTypeArg.PAPER_DOC_EDIT_COMMENT : "paper_doc_followed".equals(readTag) ? EventTypeArg.PAPER_DOC_FOLLOWED : "paper_doc_mention".equals(readTag) ? EventTypeArg.PAPER_DOC_MENTION : "paper_doc_ownership_changed".equals(readTag) ? EventTypeArg.PAPER_DOC_OWNERSHIP_CHANGED : "paper_doc_request_access".equals(readTag) ? EventTypeArg.PAPER_DOC_REQUEST_ACCESS : "paper_doc_resolve_comment".equals(readTag) ? EventTypeArg.PAPER_DOC_RESOLVE_COMMENT : "paper_doc_revert".equals(readTag) ? EventTypeArg.PAPER_DOC_REVERT : "paper_doc_slack_share".equals(readTag) ? EventTypeArg.PAPER_DOC_SLACK_SHARE : "paper_doc_team_invite".equals(readTag) ? EventTypeArg.PAPER_DOC_TEAM_INVITE : "paper_doc_trashed".equals(readTag) ? EventTypeArg.PAPER_DOC_TRASHED : "paper_doc_unresolve_comment".equals(readTag) ? EventTypeArg.PAPER_DOC_UNRESOLVE_COMMENT : "paper_doc_untrashed".equals(readTag) ? EventTypeArg.PAPER_DOC_UNTRASHED : "paper_doc_view".equals(readTag) ? EventTypeArg.PAPER_DOC_VIEW : "paper_external_view_allow".equals(readTag) ? EventTypeArg.PAPER_EXTERNAL_VIEW_ALLOW : "paper_external_view_default_team".equals(readTag) ? EventTypeArg.PAPER_EXTERNAL_VIEW_DEFAULT_TEAM : "paper_external_view_forbid".equals(readTag) ? EventTypeArg.PAPER_EXTERNAL_VIEW_FORBID : "paper_folder_change_subscription".equals(readTag) ? EventTypeArg.PAPER_FOLDER_CHANGE_SUBSCRIPTION : "paper_folder_deleted".equals(readTag) ? EventTypeArg.PAPER_FOLDER_DELETED : "paper_folder_followed".equals(readTag) ? EventTypeArg.PAPER_FOLDER_FOLLOWED : "paper_folder_team_invite".equals(readTag) ? EventTypeArg.PAPER_FOLDER_TEAM_INVITE : "paper_published_link_change_permission".equals(readTag) ? EventTypeArg.PAPER_PUBLISHED_LINK_CHANGE_PERMISSION : "paper_published_link_create".equals(readTag) ? EventTypeArg.PAPER_PUBLISHED_LINK_CREATE : "paper_published_link_disabled".equals(readTag) ? EventTypeArg.PAPER_PUBLISHED_LINK_DISABLED : "paper_published_link_view".equals(readTag) ? EventTypeArg.PAPER_PUBLISHED_LINK_VIEW : "password_change".equals(readTag) ? EventTypeArg.PASSWORD_CHANGE : "password_reset".equals(readTag) ? EventTypeArg.PASSWORD_RESET : "password_reset_all".equals(readTag) ? EventTypeArg.PASSWORD_RESET_ALL : "classification_create_report".equals(readTag) ? EventTypeArg.CLASSIFICATION_CREATE_REPORT : "classification_create_report_fail".equals(readTag) ? EventTypeArg.CLASSIFICATION_CREATE_REPORT_FAIL : "emm_create_exceptions_report".equals(readTag) ? EventTypeArg.EMM_CREATE_EXCEPTIONS_REPORT : "emm_create_usage_report".equals(readTag) ? EventTypeArg.EMM_CREATE_USAGE_REPORT : "export_members_report".equals(readTag) ? EventTypeArg.EXPORT_MEMBERS_REPORT : "export_members_report_fail".equals(readTag) ? EventTypeArg.EXPORT_MEMBERS_REPORT_FAIL : "external_sharing_create_report".equals(readTag) ? EventTypeArg.EXTERNAL_SHARING_CREATE_REPORT : "external_sharing_report_failed".equals(readTag) ? EventTypeArg.EXTERNAL_SHARING_REPORT_FAILED : "no_expiration_link_gen_create_report".equals(readTag) ? EventTypeArg.NO_EXPIRATION_LINK_GEN_CREATE_REPORT : "no_expiration_link_gen_report_failed".equals(readTag) ? EventTypeArg.NO_EXPIRATION_LINK_GEN_REPORT_FAILED : "no_password_link_gen_create_report".equals(readTag) ? EventTypeArg.NO_PASSWORD_LINK_GEN_CREATE_REPORT : "no_password_link_gen_report_failed".equals(readTag) ? EventTypeArg.NO_PASSWORD_LINK_GEN_REPORT_FAILED : "no_password_link_view_create_report".equals(readTag) ? EventTypeArg.NO_PASSWORD_LINK_VIEW_CREATE_REPORT : "no_password_link_view_report_failed".equals(readTag) ? EventTypeArg.NO_PASSWORD_LINK_VIEW_REPORT_FAILED : "outdated_link_view_create_report".equals(readTag) ? EventTypeArg.OUTDATED_LINK_VIEW_CREATE_REPORT : "outdated_link_view_report_failed".equals(readTag) ? EventTypeArg.OUTDATED_LINK_VIEW_REPORT_FAILED : "paper_admin_export_start".equals(readTag) ? EventTypeArg.PAPER_ADMIN_EXPORT_START : "ransomware_alert_create_report".equals(readTag) ? EventTypeArg.RANSOMWARE_ALERT_CREATE_REPORT : "ransomware_alert_create_report_failed".equals(readTag) ? EventTypeArg.RANSOMWARE_ALERT_CREATE_REPORT_FAILED : "smart_sync_create_admin_privilege_report".equals(readTag) ? EventTypeArg.SMART_SYNC_CREATE_ADMIN_PRIVILEGE_REPORT : "team_activity_create_report".equals(readTag) ? EventTypeArg.TEAM_ACTIVITY_CREATE_REPORT : "team_activity_create_report_fail".equals(readTag) ? EventTypeArg.TEAM_ACTIVITY_CREATE_REPORT_FAIL : "collection_share".equals(readTag) ? EventTypeArg.COLLECTION_SHARE : "file_transfers_file_add".equals(readTag) ? EventTypeArg.FILE_TRANSFERS_FILE_ADD : "file_transfers_transfer_delete".equals(readTag) ? EventTypeArg.FILE_TRANSFERS_TRANSFER_DELETE : "file_transfers_transfer_download".equals(readTag) ? EventTypeArg.FILE_TRANSFERS_TRANSFER_DOWNLOAD : "file_transfers_transfer_send".equals(readTag) ? EventTypeArg.FILE_TRANSFERS_TRANSFER_SEND : "file_transfers_transfer_view".equals(readTag) ? EventTypeArg.FILE_TRANSFERS_TRANSFER_VIEW : "note_acl_invite_only".equals(readTag) ? EventTypeArg.NOTE_ACL_INVITE_ONLY : "note_acl_link".equals(readTag) ? EventTypeArg.NOTE_ACL_LINK : "note_acl_team_link".equals(readTag) ? EventTypeArg.NOTE_ACL_TEAM_LINK : "note_shared".equals(readTag) ? EventTypeArg.NOTE_SHARED : "note_share_receive".equals(readTag) ? EventTypeArg.NOTE_SHARE_RECEIVE : "open_note_shared".equals(readTag) ? EventTypeArg.OPEN_NOTE_SHARED : "replay_file_shared_link_created".equals(readTag) ? EventTypeArg.REPLAY_FILE_SHARED_LINK_CREATED : "replay_file_shared_link_modified".equals(readTag) ? EventTypeArg.REPLAY_FILE_SHARED_LINK_MODIFIED : "replay_project_team_add".equals(readTag) ? EventTypeArg.REPLAY_PROJECT_TEAM_ADD : "replay_project_team_delete".equals(readTag) ? EventTypeArg.REPLAY_PROJECT_TEAM_DELETE : "sf_add_group".equals(readTag) ? EventTypeArg.SF_ADD_GROUP : "sf_allow_non_members_to_view_shared_links".equals(readTag) ? EventTypeArg.SF_ALLOW_NON_MEMBERS_TO_VIEW_SHARED_LINKS : "sf_external_invite_warn".equals(readTag) ? EventTypeArg.SF_EXTERNAL_INVITE_WARN : "sf_fb_invite".equals(readTag) ? EventTypeArg.SF_FB_INVITE : "sf_fb_invite_change_role".equals(readTag) ? EventTypeArg.SF_FB_INVITE_CHANGE_ROLE : "sf_fb_uninvite".equals(readTag) ? EventTypeArg.SF_FB_UNINVITE : "sf_invite_group".equals(readTag) ? EventTypeArg.SF_INVITE_GROUP : "sf_team_grant_access".equals(readTag) ? EventTypeArg.SF_TEAM_GRANT_ACCESS : "sf_team_invite".equals(readTag) ? EventTypeArg.SF_TEAM_INVITE : "sf_team_invite_change_role".equals(readTag) ? EventTypeArg.SF_TEAM_INVITE_CHANGE_ROLE : "sf_team_join".equals(readTag) ? EventTypeArg.SF_TEAM_JOIN : "sf_team_join_from_oob_link".equals(readTag) ? EventTypeArg.SF_TEAM_JOIN_FROM_OOB_LINK : "sf_team_uninvite".equals(readTag) ? EventTypeArg.SF_TEAM_UNINVITE : "shared_content_add_invitees".equals(readTag) ? EventTypeArg.SHARED_CONTENT_ADD_INVITEES : "shared_content_add_link_expiry".equals(readTag) ? EventTypeArg.SHARED_CONTENT_ADD_LINK_EXPIRY : "shared_content_add_link_password".equals(readTag) ? EventTypeArg.SHARED_CONTENT_ADD_LINK_PASSWORD : "shared_content_add_member".equals(readTag) ? EventTypeArg.SHARED_CONTENT_ADD_MEMBER : "shared_content_change_downloads_policy".equals(readTag) ? EventTypeArg.SHARED_CONTENT_CHANGE_DOWNLOADS_POLICY : "shared_content_change_invitee_role".equals(readTag) ? EventTypeArg.SHARED_CONTENT_CHANGE_INVITEE_ROLE : "shared_content_change_link_audience".equals(readTag) ? EventTypeArg.SHARED_CONTENT_CHANGE_LINK_AUDIENCE : "shared_content_change_link_expiry".equals(readTag) ? EventTypeArg.SHARED_CONTENT_CHANGE_LINK_EXPIRY : "shared_content_change_link_password".equals(readTag) ? EventTypeArg.SHARED_CONTENT_CHANGE_LINK_PASSWORD : "shared_content_change_member_role".equals(readTag) ? EventTypeArg.SHARED_CONTENT_CHANGE_MEMBER_ROLE : "shared_content_change_viewer_info_policy".equals(readTag) ? EventTypeArg.SHARED_CONTENT_CHANGE_VIEWER_INFO_POLICY : "shared_content_claim_invitation".equals(readTag) ? EventTypeArg.SHARED_CONTENT_CLAIM_INVITATION : "shared_content_copy".equals(readTag) ? EventTypeArg.SHARED_CONTENT_COPY : "shared_content_download".equals(readTag) ? EventTypeArg.SHARED_CONTENT_DOWNLOAD : "shared_content_relinquish_membership".equals(readTag) ? EventTypeArg.SHARED_CONTENT_RELINQUISH_MEMBERSHIP : "shared_content_remove_invitees".equals(readTag) ? EventTypeArg.SHARED_CONTENT_REMOVE_INVITEES : "shared_content_remove_link_expiry".equals(readTag) ? EventTypeArg.SHARED_CONTENT_REMOVE_LINK_EXPIRY : "shared_content_remove_link_password".equals(readTag) ? EventTypeArg.SHARED_CONTENT_REMOVE_LINK_PASSWORD : "shared_content_remove_member".equals(readTag) ? EventTypeArg.SHARED_CONTENT_REMOVE_MEMBER : "shared_content_request_access".equals(readTag) ? EventTypeArg.SHARED_CONTENT_REQUEST_ACCESS : "shared_content_restore_invitees".equals(readTag) ? EventTypeArg.SHARED_CONTENT_RESTORE_INVITEES : "shared_content_restore_member".equals(readTag) ? EventTypeArg.SHARED_CONTENT_RESTORE_MEMBER : "shared_content_unshare".equals(readTag) ? EventTypeArg.SHARED_CONTENT_UNSHARE : "shared_content_view".equals(readTag) ? EventTypeArg.SHARED_CONTENT_VIEW : "shared_folder_change_link_policy".equals(readTag) ? EventTypeArg.SHARED_FOLDER_CHANGE_LINK_POLICY : "shared_folder_change_members_inheritance_policy".equals(readTag) ? EventTypeArg.SHARED_FOLDER_CHANGE_MEMBERS_INHERITANCE_POLICY : "shared_folder_change_members_management_policy".equals(readTag) ? EventTypeArg.SHARED_FOLDER_CHANGE_MEMBERS_MANAGEMENT_POLICY : "shared_folder_change_members_policy".equals(readTag) ? EventTypeArg.SHARED_FOLDER_CHANGE_MEMBERS_POLICY : "shared_folder_create".equals(readTag) ? EventTypeArg.SHARED_FOLDER_CREATE : "shared_folder_decline_invitation".equals(readTag) ? EventTypeArg.SHARED_FOLDER_DECLINE_INVITATION : "shared_folder_mount".equals(readTag) ? EventTypeArg.SHARED_FOLDER_MOUNT : "shared_folder_nest".equals(readTag) ? EventTypeArg.SHARED_FOLDER_NEST : "shared_folder_transfer_ownership".equals(readTag) ? EventTypeArg.SHARED_FOLDER_TRANSFER_OWNERSHIP : "shared_folder_unmount".equals(readTag) ? EventTypeArg.SHARED_FOLDER_UNMOUNT : "shared_link_add_expiry".equals(readTag) ? EventTypeArg.SHARED_LINK_ADD_EXPIRY : "shared_link_change_expiry".equals(readTag) ? EventTypeArg.SHARED_LINK_CHANGE_EXPIRY : "shared_link_change_visibility".equals(readTag) ? EventTypeArg.SHARED_LINK_CHANGE_VISIBILITY : "shared_link_copy".equals(readTag) ? EventTypeArg.SHARED_LINK_COPY : "shared_link_create".equals(readTag) ? EventTypeArg.SHARED_LINK_CREATE : "shared_link_disable".equals(readTag) ? EventTypeArg.SHARED_LINK_DISABLE : "shared_link_download".equals(readTag) ? EventTypeArg.SHARED_LINK_DOWNLOAD : "shared_link_remove_expiry".equals(readTag) ? EventTypeArg.SHARED_LINK_REMOVE_EXPIRY : "shared_link_settings_add_expiration".equals(readTag) ? EventTypeArg.SHARED_LINK_SETTINGS_ADD_EXPIRATION : "shared_link_settings_add_password".equals(readTag) ? EventTypeArg.SHARED_LINK_SETTINGS_ADD_PASSWORD : "shared_link_settings_allow_download_disabled".equals(readTag) ? EventTypeArg.SHARED_LINK_SETTINGS_ALLOW_DOWNLOAD_DISABLED : "shared_link_settings_allow_download_enabled".equals(readTag) ? EventTypeArg.SHARED_LINK_SETTINGS_ALLOW_DOWNLOAD_ENABLED : "shared_link_settings_change_audience".equals(readTag) ? EventTypeArg.SHARED_LINK_SETTINGS_CHANGE_AUDIENCE : "shared_link_settings_change_expiration".equals(readTag) ? EventTypeArg.SHARED_LINK_SETTINGS_CHANGE_EXPIRATION : "shared_link_settings_change_password".equals(readTag) ? EventTypeArg.SHARED_LINK_SETTINGS_CHANGE_PASSWORD : "shared_link_settings_remove_expiration".equals(readTag) ? EventTypeArg.SHARED_LINK_SETTINGS_REMOVE_EXPIRATION : "shared_link_settings_remove_password".equals(readTag) ? EventTypeArg.SHARED_LINK_SETTINGS_REMOVE_PASSWORD : "shared_link_share".equals(readTag) ? EventTypeArg.SHARED_LINK_SHARE : "shared_link_view".equals(readTag) ? EventTypeArg.SHARED_LINK_VIEW : "shared_note_opened".equals(readTag) ? EventTypeArg.SHARED_NOTE_OPENED : "shmodel_disable_downloads".equals(readTag) ? EventTypeArg.SHMODEL_DISABLE_DOWNLOADS : "shmodel_enable_downloads".equals(readTag) ? EventTypeArg.SHMODEL_ENABLE_DOWNLOADS : "shmodel_group_share".equals(readTag) ? EventTypeArg.SHMODEL_GROUP_SHARE : "showcase_access_granted".equals(readTag) ? EventTypeArg.SHOWCASE_ACCESS_GRANTED : "showcase_add_member".equals(readTag) ? EventTypeArg.SHOWCASE_ADD_MEMBER : "showcase_archived".equals(readTag) ? EventTypeArg.SHOWCASE_ARCHIVED : "showcase_created".equals(readTag) ? EventTypeArg.SHOWCASE_CREATED : "showcase_delete_comment".equals(readTag) ? EventTypeArg.SHOWCASE_DELETE_COMMENT : "showcase_edited".equals(readTag) ? EventTypeArg.SHOWCASE_EDITED : "showcase_edit_comment".equals(readTag) ? EventTypeArg.SHOWCASE_EDIT_COMMENT : "showcase_file_added".equals(readTag) ? EventTypeArg.SHOWCASE_FILE_ADDED : "showcase_file_download".equals(readTag) ? EventTypeArg.SHOWCASE_FILE_DOWNLOAD : "showcase_file_removed".equals(readTag) ? EventTypeArg.SHOWCASE_FILE_REMOVED : "showcase_file_view".equals(readTag) ? EventTypeArg.SHOWCASE_FILE_VIEW : "showcase_permanently_deleted".equals(readTag) ? EventTypeArg.SHOWCASE_PERMANENTLY_DELETED : "showcase_post_comment".equals(readTag) ? EventTypeArg.SHOWCASE_POST_COMMENT : "showcase_remove_member".equals(readTag) ? EventTypeArg.SHOWCASE_REMOVE_MEMBER : "showcase_renamed".equals(readTag) ? EventTypeArg.SHOWCASE_RENAMED : "showcase_request_access".equals(readTag) ? EventTypeArg.SHOWCASE_REQUEST_ACCESS : "showcase_resolve_comment".equals(readTag) ? EventTypeArg.SHOWCASE_RESOLVE_COMMENT : "showcase_restored".equals(readTag) ? EventTypeArg.SHOWCASE_RESTORED : "showcase_trashed".equals(readTag) ? EventTypeArg.SHOWCASE_TRASHED : "showcase_trashed_deprecated".equals(readTag) ? EventTypeArg.SHOWCASE_TRASHED_DEPRECATED : "showcase_unresolve_comment".equals(readTag) ? EventTypeArg.SHOWCASE_UNRESOLVE_COMMENT : "showcase_untrashed".equals(readTag) ? EventTypeArg.SHOWCASE_UNTRASHED : "showcase_untrashed_deprecated".equals(readTag) ? EventTypeArg.SHOWCASE_UNTRASHED_DEPRECATED : "showcase_view".equals(readTag) ? EventTypeArg.SHOWCASE_VIEW : "sso_add_cert".equals(readTag) ? EventTypeArg.SSO_ADD_CERT : "sso_add_login_url".equals(readTag) ? EventTypeArg.SSO_ADD_LOGIN_URL : "sso_add_logout_url".equals(readTag) ? EventTypeArg.SSO_ADD_LOGOUT_URL : "sso_change_cert".equals(readTag) ? EventTypeArg.SSO_CHANGE_CERT : "sso_change_login_url".equals(readTag) ? EventTypeArg.SSO_CHANGE_LOGIN_URL : "sso_change_logout_url".equals(readTag) ? EventTypeArg.SSO_CHANGE_LOGOUT_URL : "sso_change_saml_identity_mode".equals(readTag) ? EventTypeArg.SSO_CHANGE_SAML_IDENTITY_MODE : "sso_remove_cert".equals(readTag) ? EventTypeArg.SSO_REMOVE_CERT : "sso_remove_login_url".equals(readTag) ? EventTypeArg.SSO_REMOVE_LOGIN_URL : "sso_remove_logout_url".equals(readTag) ? EventTypeArg.SSO_REMOVE_LOGOUT_URL : "team_folder_change_status".equals(readTag) ? EventTypeArg.TEAM_FOLDER_CHANGE_STATUS : "team_folder_create".equals(readTag) ? EventTypeArg.TEAM_FOLDER_CREATE : "team_folder_downgrade".equals(readTag) ? EventTypeArg.TEAM_FOLDER_DOWNGRADE : "team_folder_permanently_delete".equals(readTag) ? EventTypeArg.TEAM_FOLDER_PERMANENTLY_DELETE : "team_folder_rename".equals(readTag) ? EventTypeArg.TEAM_FOLDER_RENAME : "team_selective_sync_settings_changed".equals(readTag) ? EventTypeArg.TEAM_SELECTIVE_SYNC_SETTINGS_CHANGED : "account_capture_change_policy".equals(readTag) ? EventTypeArg.ACCOUNT_CAPTURE_CHANGE_POLICY : "admin_email_reminders_changed".equals(readTag) ? EventTypeArg.ADMIN_EMAIL_REMINDERS_CHANGED : "allow_download_disabled".equals(readTag) ? EventTypeArg.ALLOW_DOWNLOAD_DISABLED : "allow_download_enabled".equals(readTag) ? EventTypeArg.ALLOW_DOWNLOAD_ENABLED : "app_permissions_changed".equals(readTag) ? EventTypeArg.APP_PERMISSIONS_CHANGED : "camera_uploads_policy_changed".equals(readTag) ? EventTypeArg.CAMERA_UPLOADS_POLICY_CHANGED : "capture_transcript_policy_changed".equals(readTag) ? EventTypeArg.CAPTURE_TRANSCRIPT_POLICY_CHANGED : "classification_change_policy".equals(readTag) ? EventTypeArg.CLASSIFICATION_CHANGE_POLICY : "computer_backup_policy_changed".equals(readTag) ? EventTypeArg.COMPUTER_BACKUP_POLICY_CHANGED : "content_administration_policy_changed".equals(readTag) ? EventTypeArg.CONTENT_ADMINISTRATION_POLICY_CHANGED : "data_placement_restriction_change_policy".equals(readTag) ? EventTypeArg.DATA_PLACEMENT_RESTRICTION_CHANGE_POLICY : "data_placement_restriction_satisfy_policy".equals(readTag) ? EventTypeArg.DATA_PLACEMENT_RESTRICTION_SATISFY_POLICY : "device_approvals_add_exception".equals(readTag) ? EventTypeArg.DEVICE_APPROVALS_ADD_EXCEPTION : "device_approvals_change_desktop_policy".equals(readTag) ? EventTypeArg.DEVICE_APPROVALS_CHANGE_DESKTOP_POLICY : "device_approvals_change_mobile_policy".equals(readTag) ? EventTypeArg.DEVICE_APPROVALS_CHANGE_MOBILE_POLICY : "device_approvals_change_overage_action".equals(readTag) ? EventTypeArg.DEVICE_APPROVALS_CHANGE_OVERAGE_ACTION : "device_approvals_change_unlink_action".equals(readTag) ? EventTypeArg.DEVICE_APPROVALS_CHANGE_UNLINK_ACTION : "device_approvals_remove_exception".equals(readTag) ? EventTypeArg.DEVICE_APPROVALS_REMOVE_EXCEPTION : "directory_restrictions_add_members".equals(readTag) ? EventTypeArg.DIRECTORY_RESTRICTIONS_ADD_MEMBERS : "directory_restrictions_remove_members".equals(readTag) ? EventTypeArg.DIRECTORY_RESTRICTIONS_REMOVE_MEMBERS : "dropbox_passwords_policy_changed".equals(readTag) ? EventTypeArg.DROPBOX_PASSWORDS_POLICY_CHANGED : "email_ingest_policy_changed".equals(readTag) ? EventTypeArg.EMAIL_INGEST_POLICY_CHANGED : "emm_add_exception".equals(readTag) ? EventTypeArg.EMM_ADD_EXCEPTION : "emm_change_policy".equals(readTag) ? EventTypeArg.EMM_CHANGE_POLICY : "emm_remove_exception".equals(readTag) ? EventTypeArg.EMM_REMOVE_EXCEPTION : "extended_version_history_change_policy".equals(readTag) ? EventTypeArg.EXTENDED_VERSION_HISTORY_CHANGE_POLICY : "external_drive_backup_policy_changed".equals(readTag) ? EventTypeArg.EXTERNAL_DRIVE_BACKUP_POLICY_CHANGED : "file_comments_change_policy".equals(readTag) ? EventTypeArg.FILE_COMMENTS_CHANGE_POLICY : "file_locking_policy_changed".equals(readTag) ? EventTypeArg.FILE_LOCKING_POLICY_CHANGED : "file_provider_migration_policy_changed".equals(readTag) ? EventTypeArg.FILE_PROVIDER_MIGRATION_POLICY_CHANGED : "file_requests_change_policy".equals(readTag) ? EventTypeArg.FILE_REQUESTS_CHANGE_POLICY : "file_requests_emails_enabled".equals(readTag) ? EventTypeArg.FILE_REQUESTS_EMAILS_ENABLED : "file_requests_emails_restricted_to_team_only".equals(readTag) ? EventTypeArg.FILE_REQUESTS_EMAILS_RESTRICTED_TO_TEAM_ONLY : "file_transfers_policy_changed".equals(readTag) ? EventTypeArg.FILE_TRANSFERS_POLICY_CHANGED : "folder_link_restriction_policy_changed".equals(readTag) ? EventTypeArg.FOLDER_LINK_RESTRICTION_POLICY_CHANGED : "google_sso_change_policy".equals(readTag) ? EventTypeArg.GOOGLE_SSO_CHANGE_POLICY : "group_user_management_change_policy".equals(readTag) ? EventTypeArg.GROUP_USER_MANAGEMENT_CHANGE_POLICY : "integration_policy_changed".equals(readTag) ? EventTypeArg.INTEGRATION_POLICY_CHANGED : "invite_acceptance_email_policy_changed".equals(readTag) ? EventTypeArg.INVITE_ACCEPTANCE_EMAIL_POLICY_CHANGED : "member_requests_change_policy".equals(readTag) ? EventTypeArg.MEMBER_REQUESTS_CHANGE_POLICY : "member_send_invite_policy_changed".equals(readTag) ? EventTypeArg.MEMBER_SEND_INVITE_POLICY_CHANGED : "member_space_limits_add_exception".equals(readTag) ? EventTypeArg.MEMBER_SPACE_LIMITS_ADD_EXCEPTION : "member_space_limits_change_caps_type_policy".equals(readTag) ? EventTypeArg.MEMBER_SPACE_LIMITS_CHANGE_CAPS_TYPE_POLICY : "member_space_limits_change_policy".equals(readTag) ? EventTypeArg.MEMBER_SPACE_LIMITS_CHANGE_POLICY : "member_space_limits_remove_exception".equals(readTag) ? EventTypeArg.MEMBER_SPACE_LIMITS_REMOVE_EXCEPTION : "member_suggestions_change_policy".equals(readTag) ? EventTypeArg.MEMBER_SUGGESTIONS_CHANGE_POLICY : "microsoft_office_addin_change_policy".equals(readTag) ? EventTypeArg.MICROSOFT_OFFICE_ADDIN_CHANGE_POLICY : "network_control_change_policy".equals(readTag) ? EventTypeArg.NETWORK_CONTROL_CHANGE_POLICY : "paper_change_deployment_policy".equals(readTag) ? EventTypeArg.PAPER_CHANGE_DEPLOYMENT_POLICY : "paper_change_member_link_policy".equals(readTag) ? EventTypeArg.PAPER_CHANGE_MEMBER_LINK_POLICY : "paper_change_member_policy".equals(readTag) ? EventTypeArg.PAPER_CHANGE_MEMBER_POLICY : "paper_change_policy".equals(readTag) ? EventTypeArg.PAPER_CHANGE_POLICY : "paper_default_folder_policy_changed".equals(readTag) ? EventTypeArg.PAPER_DEFAULT_FOLDER_POLICY_CHANGED : "paper_desktop_policy_changed".equals(readTag) ? EventTypeArg.PAPER_DESKTOP_POLICY_CHANGED : "paper_enabled_users_group_addition".equals(readTag) ? EventTypeArg.PAPER_ENABLED_USERS_GROUP_ADDITION : "paper_enabled_users_group_removal".equals(readTag) ? EventTypeArg.PAPER_ENABLED_USERS_GROUP_REMOVAL : "password_strength_requirements_change_policy".equals(readTag) ? EventTypeArg.PASSWORD_STRENGTH_REQUIREMENTS_CHANGE_POLICY : "permanent_delete_change_policy".equals(readTag) ? EventTypeArg.PERMANENT_DELETE_CHANGE_POLICY : "reseller_support_change_policy".equals(readTag) ? EventTypeArg.RESELLER_SUPPORT_CHANGE_POLICY : "rewind_policy_changed".equals(readTag) ? EventTypeArg.REWIND_POLICY_CHANGED : "send_for_signature_policy_changed".equals(readTag) ? EventTypeArg.SEND_FOR_SIGNATURE_POLICY_CHANGED : "sharing_change_folder_join_policy".equals(readTag) ? EventTypeArg.SHARING_CHANGE_FOLDER_JOIN_POLICY : "sharing_change_link_allow_change_expiration_policy".equals(readTag) ? EventTypeArg.SHARING_CHANGE_LINK_ALLOW_CHANGE_EXPIRATION_POLICY : "sharing_change_link_default_expiration_policy".equals(readTag) ? EventTypeArg.SHARING_CHANGE_LINK_DEFAULT_EXPIRATION_POLICY : "sharing_change_link_enforce_password_policy".equals(readTag) ? EventTypeArg.SHARING_CHANGE_LINK_ENFORCE_PASSWORD_POLICY : "sharing_change_link_policy".equals(readTag) ? EventTypeArg.SHARING_CHANGE_LINK_POLICY : "sharing_change_member_policy".equals(readTag) ? EventTypeArg.SHARING_CHANGE_MEMBER_POLICY : "showcase_change_download_policy".equals(readTag) ? EventTypeArg.SHOWCASE_CHANGE_DOWNLOAD_POLICY : "showcase_change_enabled_policy".equals(readTag) ? EventTypeArg.SHOWCASE_CHANGE_ENABLED_POLICY : "showcase_change_external_sharing_policy".equals(readTag) ? EventTypeArg.SHOWCASE_CHANGE_EXTERNAL_SHARING_POLICY : "smarter_smart_sync_policy_changed".equals(readTag) ? EventTypeArg.SMARTER_SMART_SYNC_POLICY_CHANGED : "smart_sync_change_policy".equals(readTag) ? EventTypeArg.SMART_SYNC_CHANGE_POLICY : "smart_sync_not_opt_out".equals(readTag) ? EventTypeArg.SMART_SYNC_NOT_OPT_OUT : "smart_sync_opt_out".equals(readTag) ? EventTypeArg.SMART_SYNC_OPT_OUT : "sso_change_policy".equals(readTag) ? EventTypeArg.SSO_CHANGE_POLICY : "team_branding_policy_changed".equals(readTag) ? EventTypeArg.TEAM_BRANDING_POLICY_CHANGED : "team_extensions_policy_changed".equals(readTag) ? EventTypeArg.TEAM_EXTENSIONS_POLICY_CHANGED : "team_selective_sync_policy_changed".equals(readTag) ? EventTypeArg.TEAM_SELECTIVE_SYNC_POLICY_CHANGED : "team_sharing_whitelist_subjects_changed".equals(readTag) ? EventTypeArg.TEAM_SHARING_WHITELIST_SUBJECTS_CHANGED : "tfa_add_exception".equals(readTag) ? EventTypeArg.TFA_ADD_EXCEPTION : "tfa_change_policy".equals(readTag) ? EventTypeArg.TFA_CHANGE_POLICY : "tfa_remove_exception".equals(readTag) ? EventTypeArg.TFA_REMOVE_EXCEPTION : "two_account_change_policy".equals(readTag) ? EventTypeArg.TWO_ACCOUNT_CHANGE_POLICY : "viewer_info_policy_changed".equals(readTag) ? EventTypeArg.VIEWER_INFO_POLICY_CHANGED : "watermarking_policy_changed".equals(readTag) ? EventTypeArg.WATERMARKING_POLICY_CHANGED : "web_sessions_change_active_session_limit".equals(readTag) ? EventTypeArg.WEB_SESSIONS_CHANGE_ACTIVE_SESSION_LIMIT : "web_sessions_change_fixed_length_policy".equals(readTag) ? EventTypeArg.WEB_SESSIONS_CHANGE_FIXED_LENGTH_POLICY : "web_sessions_change_idle_length_policy".equals(readTag) ? EventTypeArg.WEB_SESSIONS_CHANGE_IDLE_LENGTH_POLICY : "data_residency_migration_request_successful".equals(readTag) ? EventTypeArg.DATA_RESIDENCY_MIGRATION_REQUEST_SUCCESSFUL : "data_residency_migration_request_unsuccessful".equals(readTag) ? EventTypeArg.DATA_RESIDENCY_MIGRATION_REQUEST_UNSUCCESSFUL : "team_merge_from".equals(readTag) ? EventTypeArg.TEAM_MERGE_FROM : "team_merge_to".equals(readTag) ? EventTypeArg.TEAM_MERGE_TO : "team_profile_add_background".equals(readTag) ? EventTypeArg.TEAM_PROFILE_ADD_BACKGROUND : "team_profile_add_logo".equals(readTag) ? EventTypeArg.TEAM_PROFILE_ADD_LOGO : "team_profile_change_background".equals(readTag) ? EventTypeArg.TEAM_PROFILE_CHANGE_BACKGROUND : "team_profile_change_default_language".equals(readTag) ? EventTypeArg.TEAM_PROFILE_CHANGE_DEFAULT_LANGUAGE : "team_profile_change_logo".equals(readTag) ? EventTypeArg.TEAM_PROFILE_CHANGE_LOGO : "team_profile_change_name".equals(readTag) ? EventTypeArg.TEAM_PROFILE_CHANGE_NAME : "team_profile_remove_background".equals(readTag) ? EventTypeArg.TEAM_PROFILE_REMOVE_BACKGROUND : "team_profile_remove_logo".equals(readTag) ? EventTypeArg.TEAM_PROFILE_REMOVE_LOGO : "tfa_add_backup_phone".equals(readTag) ? EventTypeArg.TFA_ADD_BACKUP_PHONE : "tfa_add_security_key".equals(readTag) ? EventTypeArg.TFA_ADD_SECURITY_KEY : "tfa_change_backup_phone".equals(readTag) ? EventTypeArg.TFA_CHANGE_BACKUP_PHONE : "tfa_change_status".equals(readTag) ? EventTypeArg.TFA_CHANGE_STATUS : "tfa_remove_backup_phone".equals(readTag) ? EventTypeArg.TFA_REMOVE_BACKUP_PHONE : "tfa_remove_security_key".equals(readTag) ? EventTypeArg.TFA_REMOVE_SECURITY_KEY : "tfa_reset".equals(readTag) ? EventTypeArg.TFA_RESET : "changed_enterprise_admin_role".equals(readTag) ? EventTypeArg.CHANGED_ENTERPRISE_ADMIN_ROLE : "changed_enterprise_connected_team_status".equals(readTag) ? EventTypeArg.CHANGED_ENTERPRISE_CONNECTED_TEAM_STATUS : "ended_enterprise_admin_session".equals(readTag) ? EventTypeArg.ENDED_ENTERPRISE_ADMIN_SESSION : "ended_enterprise_admin_session_deprecated".equals(readTag) ? EventTypeArg.ENDED_ENTERPRISE_ADMIN_SESSION_DEPRECATED : "enterprise_settings_locking".equals(readTag) ? EventTypeArg.ENTERPRISE_SETTINGS_LOCKING : "guest_admin_change_status".equals(readTag) ? EventTypeArg.GUEST_ADMIN_CHANGE_STATUS : "started_enterprise_admin_session".equals(readTag) ? EventTypeArg.STARTED_ENTERPRISE_ADMIN_SESSION : "team_merge_request_accepted".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_ACCEPTED : "team_merge_request_accepted_shown_to_primary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_ACCEPTED_SHOWN_TO_PRIMARY_TEAM : "team_merge_request_accepted_shown_to_secondary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_ACCEPTED_SHOWN_TO_SECONDARY_TEAM : "team_merge_request_auto_canceled".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_AUTO_CANCELED : "team_merge_request_canceled".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_CANCELED : "team_merge_request_canceled_shown_to_primary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_CANCELED_SHOWN_TO_PRIMARY_TEAM : "team_merge_request_canceled_shown_to_secondary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_CANCELED_SHOWN_TO_SECONDARY_TEAM : "team_merge_request_expired".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_EXPIRED : "team_merge_request_expired_shown_to_primary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_EXPIRED_SHOWN_TO_PRIMARY_TEAM : "team_merge_request_expired_shown_to_secondary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_EXPIRED_SHOWN_TO_SECONDARY_TEAM : "team_merge_request_rejected_shown_to_primary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_REJECTED_SHOWN_TO_PRIMARY_TEAM : "team_merge_request_rejected_shown_to_secondary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_REJECTED_SHOWN_TO_SECONDARY_TEAM : "team_merge_request_reminder".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_REMINDER : "team_merge_request_reminder_shown_to_primary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_REMINDER_SHOWN_TO_PRIMARY_TEAM : "team_merge_request_reminder_shown_to_secondary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_REMINDER_SHOWN_TO_SECONDARY_TEAM : "team_merge_request_revoked".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_REVOKED : "team_merge_request_sent_shown_to_primary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_SENT_SHOWN_TO_PRIMARY_TEAM : "team_merge_request_sent_shown_to_secondary_team".equals(readTag) ? EventTypeArg.TEAM_MERGE_REQUEST_SENT_SHOWN_TO_SECONDARY_TEAM : EventTypeArg.OTHER;
            if (!z) {
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
            }
            return eventTypeArg;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(EventTypeArg eventTypeArg, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$EventTypeArg[eventTypeArg.ordinal()]) {
                case 1:
                    str = "admin_alerting_alert_state_changed";
                    break;
                case 2:
                    str = "admin_alerting_changed_alert_config";
                    break;
                case 3:
                    str = "admin_alerting_triggered_alert";
                    break;
                case 4:
                    str = "ransomware_restore_process_completed";
                    break;
                case 5:
                    str = "ransomware_restore_process_started";
                    break;
                case 6:
                    str = "app_blocked_by_permissions";
                    break;
                case 7:
                    str = "app_link_team";
                    break;
                case 8:
                    str = "app_link_user";
                    break;
                case 9:
                    str = "app_unlink_team";
                    break;
                case 10:
                    str = "app_unlink_user";
                    break;
                case 11:
                    str = "integration_connected";
                    break;
                case 12:
                    str = "integration_disconnected";
                    break;
                case 13:
                    str = "file_add_comment";
                    break;
                case 14:
                    str = "file_change_comment_subscription";
                    break;
                case 15:
                    str = "file_delete_comment";
                    break;
                case 16:
                    str = "file_edit_comment";
                    break;
                case 17:
                    str = "file_like_comment";
                    break;
                case 18:
                    str = "file_resolve_comment";
                    break;
                case 19:
                    str = "file_unlike_comment";
                    break;
                case 20:
                    str = "file_unresolve_comment";
                    break;
                case 21:
                    str = "governance_policy_add_folders";
                    break;
                case 22:
                    str = "governance_policy_add_folder_failed";
                    break;
                case 23:
                    str = "governance_policy_content_disposed";
                    break;
                case 24:
                    str = "governance_policy_create";
                    break;
                case 25:
                    str = "governance_policy_delete";
                    break;
                case 26:
                    str = "governance_policy_edit_details";
                    break;
                case 27:
                    str = "governance_policy_edit_duration";
                    break;
                case 28:
                    str = "governance_policy_export_created";
                    break;
                case 29:
                    str = "governance_policy_export_removed";
                    break;
                case 30:
                    str = "governance_policy_remove_folders";
                    break;
                case 31:
                    str = "governance_policy_report_created";
                    break;
                case 32:
                    str = "governance_policy_zip_part_downloaded";
                    break;
                case 33:
                    str = "legal_holds_activate_a_hold";
                    break;
                case 34:
                    str = "legal_holds_add_members";
                    break;
                case 35:
                    str = "legal_holds_change_hold_details";
                    break;
                case 36:
                    str = "legal_holds_change_hold_name";
                    break;
                case 37:
                    str = "legal_holds_export_a_hold";
                    break;
                case 38:
                    str = "legal_holds_export_cancelled";
                    break;
                case 39:
                    str = "legal_holds_export_downloaded";
                    break;
                case 40:
                    str = "legal_holds_export_removed";
                    break;
                case 41:
                    str = "legal_holds_release_a_hold";
                    break;
                case 42:
                    str = "legal_holds_remove_members";
                    break;
                case 43:
                    str = "legal_holds_report_a_hold";
                    break;
                case 44:
                    str = "device_change_ip_desktop";
                    break;
                case 45:
                    str = "device_change_ip_mobile";
                    break;
                case 46:
                    str = "device_change_ip_web";
                    break;
                case 47:
                    str = "device_delete_on_unlink_fail";
                    break;
                case 48:
                    str = "device_delete_on_unlink_success";
                    break;
                case 49:
                    str = "device_link_fail";
                    break;
                case 50:
                    str = "device_link_success";
                    break;
                case 51:
                    str = "device_management_disabled";
                    break;
                case 52:
                    str = "device_management_enabled";
                    break;
                case 53:
                    str = "device_sync_backup_status_changed";
                    break;
                case 54:
                    str = "device_unlink";
                    break;
                case 55:
                    str = "dropbox_passwords_exported";
                    break;
                case 56:
                    str = "dropbox_passwords_new_device_enrolled";
                    break;
                case 57:
                    str = "emm_refresh_auth_token";
                    break;
                case 58:
                    str = "external_drive_backup_eligibility_status_checked";
                    break;
                case 59:
                    str = "external_drive_backup_status_changed";
                    break;
                case 60:
                    str = "account_capture_change_availability";
                    break;
                case 61:
                    str = "account_capture_migrate_account";
                    break;
                case 62:
                    str = "account_capture_notification_emails_sent";
                    break;
                case 63:
                    str = "account_capture_relinquish_account";
                    break;
                case 64:
                    str = "disabled_domain_invites";
                    break;
                case 65:
                    str = "domain_invites_approve_request_to_join_team";
                    break;
                case 66:
                    str = "domain_invites_decline_request_to_join_team";
                    break;
                case 67:
                    str = "domain_invites_email_existing_users";
                    break;
                case 68:
                    str = "domain_invites_request_to_join_team";
                    break;
                case 69:
                    str = "domain_invites_set_invite_new_user_pref_to_no";
                    break;
                case 70:
                    str = "domain_invites_set_invite_new_user_pref_to_yes";
                    break;
                case 71:
                    str = "domain_verification_add_domain_fail";
                    break;
                case 72:
                    str = "domain_verification_add_domain_success";
                    break;
                case 73:
                    str = "domain_verification_remove_domain";
                    break;
                case 74:
                    str = "enabled_domain_invites";
                    break;
                case 75:
                    str = "team_encryption_key_cancel_key_deletion";
                    break;
                case 76:
                    str = "team_encryption_key_create_key";
                    break;
                case 77:
                    str = "team_encryption_key_delete_key";
                    break;
                case 78:
                    str = "team_encryption_key_disable_key";
                    break;
                case 79:
                    str = "team_encryption_key_enable_key";
                    break;
                case 80:
                    str = "team_encryption_key_rotate_key";
                    break;
                case 81:
                    str = "team_encryption_key_schedule_key_deletion";
                    break;
                case 82:
                    str = "apply_naming_convention";
                    break;
                case 83:
                    str = "create_folder";
                    break;
                case 84:
                    str = "file_add";
                    break;
                case 85:
                    str = "file_add_from_automation";
                    break;
                case 86:
                    str = "file_copy";
                    break;
                case 87:
                    str = "file_delete";
                    break;
                case 88:
                    str = "file_download";
                    break;
                case 89:
                    str = "file_edit";
                    break;
                case 90:
                    str = "file_get_copy_reference";
                    break;
                case 91:
                    str = "file_locking_lock_status_changed";
                    break;
                case 92:
                    str = "file_move";
                    break;
                case 93:
                    str = "file_permanently_delete";
                    break;
                case 94:
                    str = "file_preview";
                    break;
                case 95:
                    str = "file_rename";
                    break;
                case 96:
                    str = "file_restore";
                    break;
                case 97:
                    str = "file_revert";
                    break;
                case 98:
                    str = "file_rollback_changes";
                    break;
                case 99:
                    str = "file_save_copy_reference";
                    break;
                case 100:
                    str = "folder_overview_description_changed";
                    break;
                case 101:
                    str = "folder_overview_item_pinned";
                    break;
                case 102:
                    str = "folder_overview_item_unpinned";
                    break;
                case 103:
                    str = "object_label_added";
                    break;
                case 104:
                    str = "object_label_removed";
                    break;
                case 105:
                    str = "object_label_updated_value";
                    break;
                case 106:
                    str = "organize_folder_with_tidy";
                    break;
                case 107:
                    str = "replay_file_delete";
                    break;
                case R.styleable.AppCompatTheme_textAppearanceSearchResultTitle /* 108 */:
                    str = "rewind_folder";
                    break;
                case R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu /* 109 */:
                    str = "undo_naming_convention";
                    break;
                case R.styleable.AppCompatTheme_textColorAlertDialogListItem /* 110 */:
                    str = "undo_organize_folder_with_tidy";
                    break;
                case R.styleable.AppCompatTheme_textColorSearchUrl /* 111 */:
                    str = "user_tags_added";
                    break;
                case R.styleable.AppCompatTheme_toolbarNavigationButtonStyle /* 112 */:
                    str = "user_tags_removed";
                    break;
                case R.styleable.AppCompatTheme_toolbarStyle /* 113 */:
                    str = "email_ingest_receive_file";
                    break;
                case R.styleable.AppCompatTheme_tooltipForegroundColor /* 114 */:
                    str = "file_request_change";
                    break;
                case R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                    str = "file_request_close";
                    break;
                case R.styleable.AppCompatTheme_viewInflaterClass /* 116 */:
                    str = "file_request_create";
                    break;
                case R.styleable.AppCompatTheme_windowActionBar /* 117 */:
                    str = "file_request_delete";
                    break;
                case R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                    str = "file_request_receive_file";
                    break;
                case R.styleable.AppCompatTheme_windowActionModeOverlay /* 119 */:
                    str = "group_add_external_id";
                    break;
                case R.styleable.AppCompatTheme_windowFixedHeightMajor /* 120 */:
                    str = "group_add_member";
                    break;
                case R.styleable.AppCompatTheme_windowFixedHeightMinor /* 121 */:
                    str = "group_change_external_id";
                    break;
                case R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                    str = "group_change_management_type";
                    break;
                case R.styleable.AppCompatTheme_windowFixedWidthMinor /* 123 */:
                    str = "group_change_member_role";
                    break;
                case R.styleable.AppCompatTheme_windowMinWidthMajor /* 124 */:
                    str = "group_create";
                    break;
                case R.styleable.AppCompatTheme_windowMinWidthMinor /* 125 */:
                    str = "group_delete";
                    break;
                case R.styleable.AppCompatTheme_windowNoTitle /* 126 */:
                    str = "group_description_updated";
                    break;
                case 127:
                    str = "group_join_policy_updated";
                    break;
                case 128:
                    str = "group_moved";
                    break;
                case 129:
                    str = "group_remove_external_id";
                    break;
                case 130:
                    str = "group_remove_member";
                    break;
                case 131:
                    str = "group_rename";
                    break;
                case 132:
                    str = "account_lock_or_unlocked";
                    break;
                case 133:
                    str = "emm_error";
                    break;
                case 134:
                    str = "guest_admin_signed_in_via_trusted_teams";
                    break;
                case 135:
                    str = "guest_admin_signed_out_via_trusted_teams";
                    break;
                case 136:
                    str = "login_fail";
                    break;
                case 137:
                    str = "login_success";
                    break;
                case 138:
                    str = "logout";
                    break;
                case 139:
                    str = "reseller_support_session_end";
                    break;
                case 140:
                    str = "reseller_support_session_start";
                    break;
                case 141:
                    str = "sign_in_as_session_end";
                    break;
                case 142:
                    str = "sign_in_as_session_start";
                    break;
                case 143:
                    str = "sso_error";
                    break;
                case 144:
                    str = "backup_admin_invitation_sent";
                    break;
                case 145:
                    str = "backup_invitation_opened";
                    break;
                case 146:
                    str = "create_team_invite_link";
                    break;
                case 147:
                    str = "delete_team_invite_link";
                    break;
                case 148:
                    str = "member_add_external_id";
                    break;
                case 149:
                    str = "member_add_name";
                    break;
                case 150:
                    str = "member_change_admin_role";
                    break;
                case 151:
                    str = "member_change_email";
                    break;
                case 152:
                    str = "member_change_external_id";
                    break;
                case 153:
                    str = "member_change_membership_type";
                    break;
                case 154:
                    str = "member_change_name";
                    break;
                case 155:
                    str = "member_change_reseller_role";
                    break;
                case 156:
                    str = "member_change_status";
                    break;
                case 157:
                    str = "member_delete_manual_contacts";
                    break;
                case 158:
                    str = "member_delete_profile_photo";
                    break;
                case 159:
                    str = "member_permanently_delete_account_contents";
                    break;
                case 160:
                    str = "member_remove_external_id";
                    break;
                case 161:
                    str = "member_set_profile_photo";
                    break;
                case 162:
                    str = "member_space_limits_add_custom_quota";
                    break;
                case 163:
                    str = "member_space_limits_change_custom_quota";
                    break;
                case 164:
                    str = "member_space_limits_change_status";
                    break;
                case 165:
                    str = "member_space_limits_remove_custom_quota";
                    break;
                case 166:
                    str = "member_suggest";
                    break;
                case 167:
                    str = "member_transfer_account_contents";
                    break;
                case 168:
                    str = "pending_secondary_email_added";
                    break;
                case 169:
                    str = "secondary_email_deleted";
                    break;
                case 170:
                    str = "secondary_email_verified";
                    break;
                case 171:
                    str = "secondary_mails_policy_changed";
                    break;
                case 172:
                    str = "binder_add_page";
                    break;
                case 173:
                    str = "binder_add_section";
                    break;
                case 174:
                    str = "binder_remove_page";
                    break;
                case 175:
                    str = "binder_remove_section";
                    break;
                case 176:
                    str = "binder_rename_page";
                    break;
                case 177:
                    str = "binder_rename_section";
                    break;
                case 178:
                    str = "binder_reorder_page";
                    break;
                case 179:
                    str = "binder_reorder_section";
                    break;
                case 180:
                    str = "paper_content_add_member";
                    break;
                case 181:
                    str = "paper_content_add_to_folder";
                    break;
                case 182:
                    str = "paper_content_archive";
                    break;
                case 183:
                    str = "paper_content_create";
                    break;
                case 184:
                    str = "paper_content_permanently_delete";
                    break;
                case 185:
                    str = "paper_content_remove_from_folder";
                    break;
                case 186:
                    str = "paper_content_remove_member";
                    break;
                case 187:
                    str = "paper_content_rename";
                    break;
                case 188:
                    str = "paper_content_restore";
                    break;
                case 189:
                    str = "paper_doc_add_comment";
                    break;
                case 190:
                    str = "paper_doc_change_member_role";
                    break;
                case 191:
                    str = "paper_doc_change_sharing_policy";
                    break;
                case 192:
                    str = "paper_doc_change_subscription";
                    break;
                case 193:
                    str = "paper_doc_deleted";
                    break;
                case 194:
                    str = "paper_doc_delete_comment";
                    break;
                case 195:
                    str = "paper_doc_download";
                    break;
                case 196:
                    str = "paper_doc_edit";
                    break;
                case 197:
                    str = "paper_doc_edit_comment";
                    break;
                case 198:
                    str = "paper_doc_followed";
                    break;
                case 199:
                    str = "paper_doc_mention";
                    break;
                case m31.DEFAULT_DRAG_ANIMATION_DURATION /* 200 */:
                    str = "paper_doc_ownership_changed";
                    break;
                case 201:
                    str = "paper_doc_request_access";
                    break;
                case 202:
                    str = "paper_doc_resolve_comment";
                    break;
                case 203:
                    str = "paper_doc_revert";
                    break;
                case 204:
                    str = "paper_doc_slack_share";
                    break;
                case 205:
                    str = "paper_doc_team_invite";
                    break;
                case 206:
                    str = "paper_doc_trashed";
                    break;
                case 207:
                    str = "paper_doc_unresolve_comment";
                    break;
                case 208:
                    str = "paper_doc_untrashed";
                    break;
                case 209:
                    str = "paper_doc_view";
                    break;
                case 210:
                    str = "paper_external_view_allow";
                    break;
                case 211:
                    str = "paper_external_view_default_team";
                    break;
                case 212:
                    str = "paper_external_view_forbid";
                    break;
                case 213:
                    str = "paper_folder_change_subscription";
                    break;
                case 214:
                    str = "paper_folder_deleted";
                    break;
                case 215:
                    str = "paper_folder_followed";
                    break;
                case 216:
                    str = "paper_folder_team_invite";
                    break;
                case 217:
                    str = "paper_published_link_change_permission";
                    break;
                case 218:
                    str = "paper_published_link_create";
                    break;
                case 219:
                    str = "paper_published_link_disabled";
                    break;
                case 220:
                    str = "paper_published_link_view";
                    break;
                case 221:
                    str = "password_change";
                    break;
                case 222:
                    str = "password_reset";
                    break;
                case 223:
                    str = "password_reset_all";
                    break;
                case 224:
                    str = "classification_create_report";
                    break;
                case 225:
                    str = "classification_create_report_fail";
                    break;
                case 226:
                    str = "emm_create_exceptions_report";
                    break;
                case 227:
                    str = "emm_create_usage_report";
                    break;
                case 228:
                    str = "export_members_report";
                    break;
                case 229:
                    str = "export_members_report_fail";
                    break;
                case 230:
                    str = "external_sharing_create_report";
                    break;
                case 231:
                    str = "external_sharing_report_failed";
                    break;
                case 232:
                    str = "no_expiration_link_gen_create_report";
                    break;
                case 233:
                    str = "no_expiration_link_gen_report_failed";
                    break;
                case 234:
                    str = "no_password_link_gen_create_report";
                    break;
                case 235:
                    str = "no_password_link_gen_report_failed";
                    break;
                case 236:
                    str = "no_password_link_view_create_report";
                    break;
                case 237:
                    str = "no_password_link_view_report_failed";
                    break;
                case 238:
                    str = "outdated_link_view_create_report";
                    break;
                case 239:
                    str = "outdated_link_view_report_failed";
                    break;
                case 240:
                    str = "paper_admin_export_start";
                    break;
                case 241:
                    str = "ransomware_alert_create_report";
                    break;
                case 242:
                    str = "ransomware_alert_create_report_failed";
                    break;
                case 243:
                    str = "smart_sync_create_admin_privilege_report";
                    break;
                case 244:
                    str = "team_activity_create_report";
                    break;
                case 245:
                    str = "team_activity_create_report_fail";
                    break;
                case 246:
                    str = "collection_share";
                    break;
                case 247:
                    str = "file_transfers_file_add";
                    break;
                case 248:
                    str = "file_transfers_transfer_delete";
                    break;
                case 249:
                    str = "file_transfers_transfer_download";
                    break;
                case m31.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                    str = "file_transfers_transfer_send";
                    break;
                case 251:
                    str = "file_transfers_transfer_view";
                    break;
                case 252:
                    str = "note_acl_invite_only";
                    break;
                case 253:
                    str = "note_acl_link";
                    break;
                case 254:
                    str = "note_acl_team_link";
                    break;
                case 255:
                    str = "note_shared";
                    break;
                case Barcode.QR_CODE /* 256 */:
                    str = "note_share_receive";
                    break;
                case 257:
                    str = "open_note_shared";
                    break;
                case 258:
                    str = "replay_file_shared_link_created";
                    break;
                case 259:
                    str = "replay_file_shared_link_modified";
                    break;
                case 260:
                    str = "replay_project_team_add";
                    break;
                case 261:
                    str = "replay_project_team_delete";
                    break;
                case 262:
                    str = "sf_add_group";
                    break;
                case 263:
                    str = "sf_allow_non_members_to_view_shared_links";
                    break;
                case 264:
                    str = "sf_external_invite_warn";
                    break;
                case 265:
                    str = "sf_fb_invite";
                    break;
                case 266:
                    str = "sf_fb_invite_change_role";
                    break;
                case 267:
                    str = "sf_fb_uninvite";
                    break;
                case 268:
                    str = "sf_invite_group";
                    break;
                case 269:
                    str = "sf_team_grant_access";
                    break;
                case 270:
                    str = "sf_team_invite";
                    break;
                case 271:
                    str = "sf_team_invite_change_role";
                    break;
                case 272:
                    str = "sf_team_join";
                    break;
                case 273:
                    str = "sf_team_join_from_oob_link";
                    break;
                case 274:
                    str = "sf_team_uninvite";
                    break;
                case 275:
                    str = "shared_content_add_invitees";
                    break;
                case 276:
                    str = "shared_content_add_link_expiry";
                    break;
                case 277:
                    str = "shared_content_add_link_password";
                    break;
                case 278:
                    str = "shared_content_add_member";
                    break;
                case 279:
                    str = "shared_content_change_downloads_policy";
                    break;
                case 280:
                    str = "shared_content_change_invitee_role";
                    break;
                case 281:
                    str = "shared_content_change_link_audience";
                    break;
                case 282:
                    str = "shared_content_change_link_expiry";
                    break;
                case 283:
                    str = "shared_content_change_link_password";
                    break;
                case 284:
                    str = "shared_content_change_member_role";
                    break;
                case 285:
                    str = "shared_content_change_viewer_info_policy";
                    break;
                case 286:
                    str = "shared_content_claim_invitation";
                    break;
                case 287:
                    str = "shared_content_copy";
                    break;
                case 288:
                    str = "shared_content_download";
                    break;
                case 289:
                    str = "shared_content_relinquish_membership";
                    break;
                case 290:
                    str = "shared_content_remove_invitees";
                    break;
                case 291:
                    str = "shared_content_remove_link_expiry";
                    break;
                case 292:
                    str = "shared_content_remove_link_password";
                    break;
                case 293:
                    str = "shared_content_remove_member";
                    break;
                case 294:
                    str = "shared_content_request_access";
                    break;
                case 295:
                    str = "shared_content_restore_invitees";
                    break;
                case 296:
                    str = "shared_content_restore_member";
                    break;
                case 297:
                    str = "shared_content_unshare";
                    break;
                case 298:
                    str = "shared_content_view";
                    break;
                case 299:
                    str = "shared_folder_change_link_policy";
                    break;
                case MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION /* 300 */:
                    str = "shared_folder_change_members_inheritance_policy";
                    break;
                case 301:
                    str = "shared_folder_change_members_management_policy";
                    break;
                case 302:
                    str = "shared_folder_change_members_policy";
                    break;
                case 303:
                    str = "shared_folder_create";
                    break;
                case 304:
                    str = "shared_folder_decline_invitation";
                    break;
                case 305:
                    str = "shared_folder_mount";
                    break;
                case 306:
                    str = "shared_folder_nest";
                    break;
                case 307:
                    str = "shared_folder_transfer_ownership";
                    break;
                case 308:
                    str = "shared_folder_unmount";
                    break;
                case 309:
                    str = "shared_link_add_expiry";
                    break;
                case 310:
                    str = "shared_link_change_expiry";
                    break;
                case 311:
                    str = "shared_link_change_visibility";
                    break;
                case 312:
                    str = "shared_link_copy";
                    break;
                case 313:
                    str = "shared_link_create";
                    break;
                case 314:
                    str = "shared_link_disable";
                    break;
                case 315:
                    str = "shared_link_download";
                    break;
                case 316:
                    str = "shared_link_remove_expiry";
                    break;
                case 317:
                    str = "shared_link_settings_add_expiration";
                    break;
                case 318:
                    str = "shared_link_settings_add_password";
                    break;
                case 319:
                    str = "shared_link_settings_allow_download_disabled";
                    break;
                case 320:
                    str = "shared_link_settings_allow_download_enabled";
                    break;
                case 321:
                    str = "shared_link_settings_change_audience";
                    break;
                case 322:
                    str = "shared_link_settings_change_expiration";
                    break;
                case 323:
                    str = "shared_link_settings_change_password";
                    break;
                case 324:
                    str = "shared_link_settings_remove_expiration";
                    break;
                case 325:
                    str = "shared_link_settings_remove_password";
                    break;
                case 326:
                    str = "shared_link_share";
                    break;
                case 327:
                    str = "shared_link_view";
                    break;
                case 328:
                    str = "shared_note_opened";
                    break;
                case 329:
                    str = "shmodel_disable_downloads";
                    break;
                case 330:
                    str = "shmodel_enable_downloads";
                    break;
                case 331:
                    str = "shmodel_group_share";
                    break;
                case 332:
                    str = "showcase_access_granted";
                    break;
                case 333:
                    str = "showcase_add_member";
                    break;
                case 334:
                    str = "showcase_archived";
                    break;
                case 335:
                    str = "showcase_created";
                    break;
                case 336:
                    str = "showcase_delete_comment";
                    break;
                case 337:
                    str = "showcase_edited";
                    break;
                case 338:
                    str = "showcase_edit_comment";
                    break;
                case 339:
                    str = "showcase_file_added";
                    break;
                case 340:
                    str = "showcase_file_download";
                    break;
                case 341:
                    str = "showcase_file_removed";
                    break;
                case 342:
                    str = "showcase_file_view";
                    break;
                case 343:
                    str = "showcase_permanently_deleted";
                    break;
                case 344:
                    str = "showcase_post_comment";
                    break;
                case 345:
                    str = "showcase_remove_member";
                    break;
                case 346:
                    str = "showcase_renamed";
                    break;
                case 347:
                    str = "showcase_request_access";
                    break;
                case 348:
                    str = "showcase_resolve_comment";
                    break;
                case 349:
                    str = "showcase_restored";
                    break;
                case 350:
                    str = "showcase_trashed";
                    break;
                case 351:
                    str = "showcase_trashed_deprecated";
                    break;
                case 352:
                    str = "showcase_unresolve_comment";
                    break;
                case 353:
                    str = "showcase_untrashed";
                    break;
                case 354:
                    str = "showcase_untrashed_deprecated";
                    break;
                case 355:
                    str = "showcase_view";
                    break;
                case 356:
                    str = "sso_add_cert";
                    break;
                case 357:
                    str = "sso_add_login_url";
                    break;
                case 358:
                    str = "sso_add_logout_url";
                    break;
                case 359:
                    str = "sso_change_cert";
                    break;
                case 360:
                    str = "sso_change_login_url";
                    break;
                case 361:
                    str = "sso_change_logout_url";
                    break;
                case 362:
                    str = "sso_change_saml_identity_mode";
                    break;
                case 363:
                    str = "sso_remove_cert";
                    break;
                case 364:
                    str = "sso_remove_login_url";
                    break;
                case 365:
                    str = "sso_remove_logout_url";
                    break;
                case 366:
                    str = "team_folder_change_status";
                    break;
                case 367:
                    str = "team_folder_create";
                    break;
                case 368:
                    str = "team_folder_downgrade";
                    break;
                case 369:
                    str = "team_folder_permanently_delete";
                    break;
                case 370:
                    str = "team_folder_rename";
                    break;
                case 371:
                    str = "team_selective_sync_settings_changed";
                    break;
                case 372:
                    str = "account_capture_change_policy";
                    break;
                case 373:
                    str = "admin_email_reminders_changed";
                    break;
                case 374:
                    str = "allow_download_disabled";
                    break;
                case 375:
                    str = "allow_download_enabled";
                    break;
                case 376:
                    str = "app_permissions_changed";
                    break;
                case 377:
                    str = "camera_uploads_policy_changed";
                    break;
                case 378:
                    str = "capture_transcript_policy_changed";
                    break;
                case 379:
                    str = "classification_change_policy";
                    break;
                case 380:
                    str = "computer_backup_policy_changed";
                    break;
                case 381:
                    str = "content_administration_policy_changed";
                    break;
                case 382:
                    str = "data_placement_restriction_change_policy";
                    break;
                case 383:
                    str = "data_placement_restriction_satisfy_policy";
                    break;
                case 384:
                    str = "device_approvals_add_exception";
                    break;
                case 385:
                    str = "device_approvals_change_desktop_policy";
                    break;
                case 386:
                    str = "device_approvals_change_mobile_policy";
                    break;
                case 387:
                    str = "device_approvals_change_overage_action";
                    break;
                case 388:
                    str = "device_approvals_change_unlink_action";
                    break;
                case 389:
                    str = "device_approvals_remove_exception";
                    break;
                case 390:
                    str = "directory_restrictions_add_members";
                    break;
                case 391:
                    str = "directory_restrictions_remove_members";
                    break;
                case 392:
                    str = "dropbox_passwords_policy_changed";
                    break;
                case 393:
                    str = "email_ingest_policy_changed";
                    break;
                case 394:
                    str = "emm_add_exception";
                    break;
                case 395:
                    str = "emm_change_policy";
                    break;
                case 396:
                    str = "emm_remove_exception";
                    break;
                case 397:
                    str = "extended_version_history_change_policy";
                    break;
                case 398:
                    str = "external_drive_backup_policy_changed";
                    break;
                case 399:
                    str = "file_comments_change_policy";
                    break;
                case 400:
                    str = "file_locking_policy_changed";
                    break;
                case 401:
                    str = "file_provider_migration_policy_changed";
                    break;
                case 402:
                    str = "file_requests_change_policy";
                    break;
                case 403:
                    str = "file_requests_emails_enabled";
                    break;
                case 404:
                    str = "file_requests_emails_restricted_to_team_only";
                    break;
                case 405:
                    str = "file_transfers_policy_changed";
                    break;
                case 406:
                    str = "folder_link_restriction_policy_changed";
                    break;
                case 407:
                    str = "google_sso_change_policy";
                    break;
                case 408:
                    str = "group_user_management_change_policy";
                    break;
                case 409:
                    str = "integration_policy_changed";
                    break;
                case 410:
                    str = "invite_acceptance_email_policy_changed";
                    break;
                case 411:
                    str = "member_requests_change_policy";
                    break;
                case 412:
                    str = "member_send_invite_policy_changed";
                    break;
                case 413:
                    str = "member_space_limits_add_exception";
                    break;
                case 414:
                    str = "member_space_limits_change_caps_type_policy";
                    break;
                case 415:
                    str = "member_space_limits_change_policy";
                    break;
                case 416:
                    str = "member_space_limits_remove_exception";
                    break;
                case 417:
                    str = "member_suggestions_change_policy";
                    break;
                case 418:
                    str = "microsoft_office_addin_change_policy";
                    break;
                case 419:
                    str = "network_control_change_policy";
                    break;
                case 420:
                    str = "paper_change_deployment_policy";
                    break;
                case 421:
                    str = "paper_change_member_link_policy";
                    break;
                case 422:
                    str = "paper_change_member_policy";
                    break;
                case 423:
                    str = "paper_change_policy";
                    break;
                case 424:
                    str = "paper_default_folder_policy_changed";
                    break;
                case 425:
                    str = "paper_desktop_policy_changed";
                    break;
                case 426:
                    str = "paper_enabled_users_group_addition";
                    break;
                case 427:
                    str = "paper_enabled_users_group_removal";
                    break;
                case 428:
                    str = "password_strength_requirements_change_policy";
                    break;
                case 429:
                    str = "permanent_delete_change_policy";
                    break;
                case 430:
                    str = "reseller_support_change_policy";
                    break;
                case 431:
                    str = "rewind_policy_changed";
                    break;
                case 432:
                    str = "send_for_signature_policy_changed";
                    break;
                case 433:
                    str = "sharing_change_folder_join_policy";
                    break;
                case 434:
                    str = "sharing_change_link_allow_change_expiration_policy";
                    break;
                case 435:
                    str = "sharing_change_link_default_expiration_policy";
                    break;
                case 436:
                    str = "sharing_change_link_enforce_password_policy";
                    break;
                case 437:
                    str = "sharing_change_link_policy";
                    break;
                case 438:
                    str = "sharing_change_member_policy";
                    break;
                case 439:
                    str = "showcase_change_download_policy";
                    break;
                case 440:
                    str = "showcase_change_enabled_policy";
                    break;
                case 441:
                    str = "showcase_change_external_sharing_policy";
                    break;
                case 442:
                    str = "smarter_smart_sync_policy_changed";
                    break;
                case 443:
                    str = "smart_sync_change_policy";
                    break;
                case 444:
                    str = "smart_sync_not_opt_out";
                    break;
                case 445:
                    str = "smart_sync_opt_out";
                    break;
                case 446:
                    str = "sso_change_policy";
                    break;
                case 447:
                    str = "team_branding_policy_changed";
                    break;
                case 448:
                    str = "team_extensions_policy_changed";
                    break;
                case 449:
                    str = "team_selective_sync_policy_changed";
                    break;
                case 450:
                    str = "team_sharing_whitelist_subjects_changed";
                    break;
                case 451:
                    str = "tfa_add_exception";
                    break;
                case 452:
                    str = "tfa_change_policy";
                    break;
                case 453:
                    str = "tfa_remove_exception";
                    break;
                case 454:
                    str = "two_account_change_policy";
                    break;
                case 455:
                    str = "viewer_info_policy_changed";
                    break;
                case 456:
                    str = "watermarking_policy_changed";
                    break;
                case 457:
                    str = "web_sessions_change_active_session_limit";
                    break;
                case 458:
                    str = "web_sessions_change_fixed_length_policy";
                    break;
                case 459:
                    str = "web_sessions_change_idle_length_policy";
                    break;
                case 460:
                    str = "data_residency_migration_request_successful";
                    break;
                case 461:
                    str = "data_residency_migration_request_unsuccessful";
                    break;
                case 462:
                    str = "team_merge_from";
                    break;
                case 463:
                    str = "team_merge_to";
                    break;
                case 464:
                    str = "team_profile_add_background";
                    break;
                case 465:
                    str = "team_profile_add_logo";
                    break;
                case 466:
                    str = "team_profile_change_background";
                    break;
                case 467:
                    str = "team_profile_change_default_language";
                    break;
                case 468:
                    str = "team_profile_change_logo";
                    break;
                case 469:
                    str = "team_profile_change_name";
                    break;
                case 470:
                    str = "team_profile_remove_background";
                    break;
                case 471:
                    str = "team_profile_remove_logo";
                    break;
                case 472:
                    str = "tfa_add_backup_phone";
                    break;
                case 473:
                    str = "tfa_add_security_key";
                    break;
                case 474:
                    str = "tfa_change_backup_phone";
                    break;
                case 475:
                    str = "tfa_change_status";
                    break;
                case 476:
                    str = "tfa_remove_backup_phone";
                    break;
                case 477:
                    str = "tfa_remove_security_key";
                    break;
                case 478:
                    str = "tfa_reset";
                    break;
                case 479:
                    str = "changed_enterprise_admin_role";
                    break;
                case 480:
                    str = "changed_enterprise_connected_team_status";
                    break;
                case 481:
                    str = "ended_enterprise_admin_session";
                    break;
                case 482:
                    str = "ended_enterprise_admin_session_deprecated";
                    break;
                case 483:
                    str = "enterprise_settings_locking";
                    break;
                case 484:
                    str = "guest_admin_change_status";
                    break;
                case 485:
                    str = "started_enterprise_admin_session";
                    break;
                case 486:
                    str = "team_merge_request_accepted";
                    break;
                case 487:
                    str = "team_merge_request_accepted_shown_to_primary_team";
                    break;
                case 488:
                    str = "team_merge_request_accepted_shown_to_secondary_team";
                    break;
                case 489:
                    str = "team_merge_request_auto_canceled";
                    break;
                case 490:
                    str = "team_merge_request_canceled";
                    break;
                case 491:
                    str = "team_merge_request_canceled_shown_to_primary_team";
                    break;
                case 492:
                    str = "team_merge_request_canceled_shown_to_secondary_team";
                    break;
                case 493:
                    str = "team_merge_request_expired";
                    break;
                case 494:
                    str = "team_merge_request_expired_shown_to_primary_team";
                    break;
                case 495:
                    str = "team_merge_request_expired_shown_to_secondary_team";
                    break;
                case 496:
                    str = "team_merge_request_rejected_shown_to_primary_team";
                    break;
                case 497:
                    str = "team_merge_request_rejected_shown_to_secondary_team";
                    break;
                case 498:
                    str = "team_merge_request_reminder";
                    break;
                case 499:
                    str = "team_merge_request_reminder_shown_to_primary_team";
                    break;
                case 500:
                    str = "team_merge_request_reminder_shown_to_secondary_team";
                    break;
                case 501:
                    str = "team_merge_request_revoked";
                    break;
                case 502:
                    str = "team_merge_request_sent_shown_to_primary_team";
                    break;
                case 503:
                    str = "team_merge_request_sent_shown_to_secondary_team";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
