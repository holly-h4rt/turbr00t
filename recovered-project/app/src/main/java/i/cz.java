package i;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cz extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("PRAGMA synchronous = FULL");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table downloads(_id integer primary key autoincrement, tag text unique not null, uri text, path text, name text, threadnum integer, state integer, user text, pass text, type integer, resume integer, addedon text, completedon text, scannable integer, speedlimit integer, wifionly integer, proxy integer, retry integer, useragent text, usesaf integer, referer text, contenttype text, maxretries integer, length long, hidden integer, m3u8threadnum integer, ordernum integer, is_torrent integer default 0, is_sequential integer default 0, file_priorities text, file_progress text, new_trackers text, torrent_down_limit integer default 0, torrent_up_limit integer default 0, torrent_seeders integer default 0, torrent_leechers integer default 0, torrent_finished long default 0, new_torrent integer default 1, info_hash text, use_referer integer default 0, referer_orig text, use_db_resume integer default 0, scheduled integer default 1, cookies text, thread_count_user integer default 0, original_name text, old_parts_type integer default 0, old_m3u8_type integer default 0, has_no_audio integer default 0, advance_download_method integer default 1, link_type integer default 0, special_type integer default 0, conversion_needed integer default 0, runtime double default 0, use_uuid4_parts integer default 1, content_encoding text, move_file integer default 0, active_time long default 0, audio_uri text, is_m3u8 integer default 0, is_m3u8_encrypted integer default 0, is_split_type integer default 0, part_count integer default 0, m3u8_percent_completeion integer default 0, thread_percents text, version integer default 0, ffmpeg_concat_required integer default 0, identifier text, ffmpeg_concat_required_audio integer default 0, ffmpeg_concat_required_video integer default 0, additional_headers text, m3u8_key_req integer default 0, initial_url text, secure_uri integer default 0, additional_fields text, moved integer default 0, dir_is_folder integer default 0, script_id text, script_download_id text, system_download integer default 0, system_download_id integer not null default -1, flags integer not null default 0)");
        sQLiteDatabase.execSQL("create table threads(_id integer primary key autoincrement, id integer, tag text, start long, end long, finished long, length long, uri text, uri_resoluted text, position long, m3u8key text, m3u8iv text, split_file_type integer default 0, has_byte_range integer default 0, content_encoding text, m3u8_thread_type integer default 0, m3u8_raw_url text, unique (id, tag))");
        sQLiteDatabase.execSQL("create table credentials(_id integer primary key autoincrement, domain text not null unique, username text, password text, use_for_subdomain integer default 0)");
        sQLiteDatabase.execSQL("create table app_version(_id integer primary key autoincrement, version integer, day integer)");
        sQLiteDatabase.execSQL("create table website_download_limit(_id integer primary key autoincrement, domain text not null unique, download_limit integer, download_link integer, referer_link integer)");
        sQLiteDatabase.execSQL("create table hosts_files(_id integer primary key autoincrement, name text not null, file_name text unique not null, added long)");
        sQLiteDatabase.execSQL("create table saved_pages(_id integer primary key autoincrement, saved long, url text not null, title text, path text not null, icon_path text, uuid text)");
        sQLiteDatabase.execSQL("create table recent_folders(_id integer primary key autoincrement, path text unique not null)");
        sQLiteDatabase.execSQL("create table domain_whitelist(_id integer primary key autoincrement, domain text unique not null)");
        sQLiteDatabase.execSQL("create table host_sources(_id integer primary key autoincrement, host text unique not null, selected int default 1)");
        sQLiteDatabase.execSQL("create table host_whitelist(_id integer primary key autoincrement, host text unique not null, selected int default 1)");
        sQLiteDatabase.execSQL("create table protected_content_consent(_id integer primary key autoincrement, host text unique not null, selected int default 1)");
        sQLiteDatabase.execSQL("create table domain_disable_context_menu(_id integer primary key autoincrement, domain text unique not null)");
        sQLiteDatabase.execSQL("create table browser_tab_urls(tab_id integer primary key, url text not null, title text, d_mode integer default 0, order_id integer)");
        sQLiteDatabase.execSQL("create table banner_details(id integer primary key, shown_counter long default 0, icon text, title text, action_text text, bg_color text, a_bg_color text, t_text_color text, a_text_color text, ref_interval integer, disable integer default 0, url text, package_name text, tracking text, ignore_installed integer default 0, countries text, no_countries text, showIfPackagesInstalled text, showIfPackagesNotInstalled text, o_package_name text, deep_link text, strict_country integer default 0, version integer default 0, is_ad integer default 0, start_time_epoch long default 0, end_time_epoch long default 0)");
        sQLiteDatabase.execSQL("create table domain_part_limit(_id integer primary key autoincrement, domain text not null unique, part_limit integer default 0, use_for_subdomain integer default 0)");
        sQLiteDatabase.execSQL("create table site_settings(_id integer primary key autoincrement, domain text not null unique, features long default 0, one_bit_store long default 0, four_bit_store long default 0, four_bit_store1 long default 0, features1 long default 0, one_bit_store1 long default 0, four_bit_store2 long default 0, useragent text, additional_extensions text, additional_contenttypes text)");
        sQLiteDatabase.execSQL("create table browser_shortcut_menu_strip(_id integer primary key autoincrement, action_id integer, label text, data text, data2 integer default 0, apply_icon_color integer default 0)");
        sQLiteDatabase.execSQL("create table browser_download_button_injection(script_id integer, url text, domain text, match_condition text, disable_def_av_capture integer default 1, script text)");
        sQLiteDatabase.execSQL("create table adblocker_filter_source_details(uuid text primary key, enabled integer, name text, source_type integer, source_url text, source_size long default 0, source_last_modified long default 0, local_path text, local_size long default 0, local_last_updated long default 0, total_filter_count integer default 0, last_status_text text, order_id integer, trusted integer not null default 0)");
        sQLiteDatabase.execSQL("create table incognito_browser_tab_urls(tab_id integer primary key, url text not null, title text, d_mode integer default 0, order_id integer)");
        sQLiteDatabase.execSQL("create table url_app_mapping_details(_id integer primary key autoincrement, domain text unique not null, mapping text not null)");
        sQLiteDatabase.execSQL("create table dns_resolution(_id integer primary key autoincrement, domain text not null, ip text not null, unique (domain, ip))");
        sQLiteDatabase.execSQL("create table start_page_news_filters(type text not null, value text not null, primary key(type, value))");
        sQLiteDatabase.execSQL("CREATE TABLE download_service_work (sequence INTEGER PRIMARY KEY AUTOINCREMENT, tag TEXT NOT NULL UNIQUE, operation INTEGER NOT NULL, flags INTEGER NOT NULL, queued INTEGER NOT NULL, scheduler_until INTEGER NOT NULL, accepted_at INTEGER NOT NULL, token INTEGER NOT NULL DEFAULT 0, generation INTEGER NOT NULL DEFAULT 0)");
        om2.m7699(sQLiteDatabase);
        om2.m7697(sQLiteDatabase, false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (i2 < 2) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN length long");
        }
        if (i2 < 3) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS credentials");
            sQLiteDatabase.execSQL("create table credentials(_id integer primary key autoincrement, domain text not null unique, username text, password text, use_for_subdomain integer default 0)");
        }
        if (i2 < 7) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN hidden integer");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN m3u8threadnum integer");
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN uri text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN position long");
        }
        if (i2 < 8) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS app_version");
            sQLiteDatabase.execSQL("create table app_version(_id integer primary key autoincrement, version integer, day integer)");
        }
        if (i2 < 9) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN ordernum integer");
        }
        if (i2 < 10) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN is_torrent integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN is_sequential integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN file_priorities text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN file_progress text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN new_trackers text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN torrent_down_limit integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN torrent_up_limit integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN torrent_seeders integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN torrent_leechers integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN torrent_finished long default 0");
        }
        if (i2 < 11) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN info_hash text");
        }
        if (i2 < 12) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN use_referer integer default 0");
        }
        if (i2 < 13) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN referer_orig text");
        }
        if (i2 < 14) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN use_db_resume integer default 0");
        }
        if (i2 < 15) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS website_download_limit");
            sQLiteDatabase.execSQL("create table website_download_limit(_id integer primary key autoincrement, domain text not null unique, download_limit integer, download_link integer, referer_link integer)");
        }
        if (i2 < 16) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS hosts_files");
            sQLiteDatabase.execSQL("create table hosts_files(_id integer primary key autoincrement, name text not null, file_name text unique not null, added long)");
        }
        if (i2 < 17) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN scheduled integer default 1");
        }
        if (i2 < 18) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN m3u8key text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN m3u8iv text");
        }
        if (i2 < 19) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN cookies text");
        }
        if (i2 < 20) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS saved_pages");
            sQLiteDatabase.execSQL("create table saved_pages(_id integer primary key autoincrement, saved long, url text not null, title text, path text not null, icon_path text, uuid text)");
        }
        if (i2 < 21) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN thread_count_user integer default 0");
        }
        if (i2 < 22) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS recent_folders");
            sQLiteDatabase.execSQL("create table recent_folders(_id integer primary key autoincrement, path text unique not null)");
        }
        if (i2 < 24) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS domain_whitelist");
            sQLiteDatabase.execSQL("create table domain_whitelist(_id integer primary key autoincrement, domain text unique not null)");
        }
        if (i2 < 25) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN original_name text");
        }
        if (i2 < 26) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS host_sources");
            sQLiteDatabase.execSQL("create table host_sources(_id integer primary key autoincrement, host text unique not null, selected int default 1)");
        }
        if (i2 < 27) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS host_whitelist");
            sQLiteDatabase.execSQL("create table host_whitelist(_id integer primary key autoincrement, host text unique not null, selected int default 1)");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS protected_content_consent");
            sQLiteDatabase.execSQL("create table protected_content_consent(_id integer primary key autoincrement, host text unique not null, selected int default 1)");
        }
        if (i2 < 28) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN old_parts_type integer default 0");
            try {
                sQLiteDatabase.execSQL("update downloads set old_parts_type = 1");
            } catch (Throwable unused) {
            }
        }
        if (i2 < 29) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN split_file_type integer default 0");
        }
        if (i2 < 30) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN old_m3u8_type integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN has_no_audio integer default 0");
            try {
                sQLiteDatabase.execSQL("update downloads set old_m3u8_type = 1");
            } catch (Throwable unused2) {
            }
        }
        if (i2 < 31) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN advance_download_method integer default 1");
        }
        if (i2 < 32) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN link_type integer default 0");
        }
        if (i2 < 33) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE credentials ADD COLUMN use_for_subdomain integer default 0");
        }
        if (i2 < 34) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN special_type integer default 0");
        }
        if (i2 < 35) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN uri_resoluted text");
        }
        if (i2 < 36) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN new_torrent integer default 1");
        }
        if (i2 < 37) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN conversion_needed integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN runtime double default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN use_uuid4_parts integer default 1");
        }
        if (i2 < 38) {
            try {
                sQLiteDatabase.execSQL("insert into host_sources(host) values(?)", new Object[]{"https://hostsfile.org/Downloads/hosts.txt"});
            } catch (Throwable unused3) {
            }
        }
        if (i2 < 39) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN has_byte_range integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN content_encoding text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN content_encoding text");
        }
        if (i2 < 40) {
            try {
                sQLiteDatabase.execSQL("delete from host_sources where host = ?", new Object[]{"https://raw.githubusercontent.com/EnergizedProtection/block/master/unified/formats/domains.txt"});
            } catch (Throwable unused4) {
            }
        }
        if (i2 < 41) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN move_file integer default 0");
        }
        if (i2 < 42) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS domain_disable_context_menu");
            sQLiteDatabase.execSQL("create table domain_disable_context_menu(_id integer primary key autoincrement, domain text unique not null)");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN active_time long default 0");
        }
        if (i2 < 43) {
            try {
                sQLiteDatabase.execSQL("delete from host_sources where host = ?", new Object[]{"https://hosts-file.net/ad_servers.txt"});
            } catch (Throwable unused5) {
            }
        }
        if (i2 < 44) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS browser_tab_urls");
            sQLiteDatabase.execSQL("create table browser_tab_urls(tab_id integer primary key, url text not null, title text, d_mode integer default 0, order_id integer)");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS banner_details");
            sQLiteDatabase.execSQL("create table banner_details(id integer primary key, shown_counter long default 0, icon text, title text, action_text text, bg_color text, a_bg_color text, t_text_color text, a_text_color text, ref_interval integer, disable integer default 0, url text, package_name text, tracking text, ignore_installed integer default 0, countries text, no_countries text, showIfPackagesInstalled text, showIfPackagesNotInstalled text, o_package_name text, deep_link text, strict_country integer default 0, version integer default 0, is_ad integer default 0, start_time_epoch long default 0, end_time_epoch long default 0)");
        }
        if (i2 < 45) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN audio_uri text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN is_m3u8 integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN is_m3u8_encrypted integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN is_split_type integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN part_count integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN m3u8_percent_completeion integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN thread_percents text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN version integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN o_package_name text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN deep_link text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN strict_country integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN version integer default 0");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS domain_part_limit");
            sQLiteDatabase.execSQL("create table domain_part_limit(_id integer primary key autoincrement, domain text not null unique, part_limit integer default 0, use_for_subdomain integer default 0)");
        }
        if (i2 < 46) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN ffmpeg_concat_required integer default 0");
        }
        if (i2 < 47) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE browser_tab_urls ADD COLUMN d_mode integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN identifier text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN ffmpeg_concat_required_audio integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN ffmpeg_concat_required_video integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN additional_headers text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN m3u8_key_req integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN m3u8_thread_type integer default 0");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS site_settings");
            sQLiteDatabase.execSQL("create table site_settings(_id integer primary key autoincrement, domain text not null unique, features long default 0, one_bit_store long default 0, four_bit_store long default 0, four_bit_store1 long default 0, features1 long default 0, one_bit_store1 long default 0, four_bit_store2 long default 0, useragent text, additional_extensions text, additional_contenttypes text)");
        }
        if (i2 < 48) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN initial_url text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN secure_uri integer default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE threads ADD COLUMN m3u8_raw_url text");
        }
        if (i2 < 49) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS browser_shortcut_menu_strip");
            sQLiteDatabase.execSQL("create table browser_shortcut_menu_strip(_id integer primary key autoincrement, action_id integer, label text, data text, data2 integer default 0, apply_icon_color integer default 0)");
        }
        if (i2 < 50) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS browser_download_button_injection");
            sQLiteDatabase.execSQL("create table browser_download_button_injection(script_id integer, url text, domain text, match_condition text, disable_def_av_capture integer default 1, script text)");
        }
        if (i2 < 51) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS adblocker_filter_source_details");
            sQLiteDatabase.execSQL("create table adblocker_filter_source_details(uuid text primary key, enabled integer, name text, source_type integer, source_url text, source_size long default 0, source_last_modified long default 0, local_path text, local_size long default 0, local_last_updated long default 0, total_filter_count integer default 0, last_status_text text, order_id integer, trusted integer not null default 0)");
            om2.m7699(sQLiteDatabase);
        }
        if (i2 < 52) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE browser_shortcut_menu_strip ADD COLUMN apply_icon_color integer default 0");
        }
        if (i2 < 53) {
            om2.m7702(sQLiteDatabase, false);
        }
        if (i2 < 54) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN additional_fields text");
        }
        if (i2 < 56) {
            try {
                sQLiteDatabase.execSQL("update adblocker_filter_source_details set enabled = 1 where uuid in('UUID10', 'UUID20', 'UUID21', 'UUID22', 'UUID23', 'UUID24', 'UUID25')");
                d43.m4566(d43.f4112).m7609("abf_auto_download_last_run_new");
            } catch (Throwable th) {
                th.printStackTrace();
            }
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN is_ad integer default 0");
        }
        if (i2 < 57) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE saved_pages ADD COLUMN uuid text");
        }
        if (i2 < 58) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE browser_tab_urls ADD COLUMN order_id integer");
            try {
                sQLiteDatabase.execSQL("update browser_tab_urls set order_id = tab_id");
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        if (i2 < 59) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS incognito_browser_tab_urls");
            sQLiteDatabase.execSQL("create table incognito_browser_tab_urls(tab_id integer primary key, url text not null, title text, d_mode integer default 0, order_id integer)");
        }
        if (i2 < 60) {
            try {
                sQLiteDatabase.execSQL("update adblocker_filter_source_details set enabled = 1 where uuid in('UUID13', 'UUID15', 'UUID16', 'UUID17')");
                d43.m4566(d43.f4112).m7609("abf_auto_download_last_run_new");
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        if (i2 < 61) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE site_settings ADD COLUMN four_bit_store1 long default 0");
            try {
                AtomicInteger atomicInteger = new AtomicInteger(0);
                Iterator it = om2.m7690(sQLiteDatabase, false, atomicInteger).iterator();
                boolean z = false;
                boolean z2 = false;
                while (it.hasNext()) {
                    AdblockerListSource adblockerListSource = (AdblockerListSource) it.next();
                    String sourceUrl = adblockerListSource.getSourceUrl();
                    HashMap hashMap = d43.O;
                    if (sourceUrl == null) {
                        sourceUrl = "";
                    } else {
                        try {
                            sourceUrl = sourceUrl.replaceFirst("^(?i)(http://|https://)?(www\\.)?", "");
                        } catch (Throwable unused6) {
                        }
                    }
                    String m4519 = d43.m4519(sourceUrl, "/");
                    if ("UUID26".equalsIgnoreCase(adblockerListSource.getUuid()) || "abp.oisd.nl".equalsIgnoreCase(m4519)) {
                        z = true;
                    } else if ("UUID27".equalsIgnoreCase(adblockerListSource.getUuid()) || "raw.githubusercontent.com/bogachenko/fuckfuckadblock/master/fuckfuckadblock.txt".equalsIgnoreCase(m4519)) {
                        z2 = true;
                    }
                }
                if (!z) {
                    try {
                        HashMap hashMap2 = v4.f14974;
                        sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID26", 1, "OISD Abp Full", 2, "https://abp.oisd.nl", d43.m4567(d43.f4112).m7846("UUID26"), Integer.valueOf(atomicInteger.incrementAndGet())});
                    } catch (Throwable unused7) {
                    }
                }
                if (!z2) {
                    try {
                        HashMap hashMap3 = v4.f14974;
                        sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID26", 1, "FFAdblock (Anti-Adblock Killer)", 2, "https://raw.githubusercontent.com/bogachenko/fuckfuckadblock/master/fuckfuckadblock.txt", d43.m4567(d43.f4112).m7846("UUID26"), Integer.valueOf(atomicInteger.incrementAndGet())});
                    } catch (Throwable unused8) {
                    }
                }
                if (!z || !z2) {
                    d43.m4566(d43.f4112).m7609("abf_auto_download_last_run_new");
                }
            } catch (Throwable unused9) {
            }
        }
        if (i2 < 62) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS url_app_mapping_details");
            sQLiteDatabase.execSQL("create table url_app_mapping_details(_id integer primary key autoincrement, domain text unique not null, mapping text not null)");
        }
        if (i2 < 63) {
            om2.m7697(sQLiteDatabase, true);
        }
        if (i2 < 64) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE browser_shortcut_menu_strip ADD COLUMN data2 integer default 0");
        }
        if (i2 < 65) {
            sQLiteDatabase.execSQL("update adblocker_filter_source_details set source_url = ? where source_url = ?", new String[]{"https://malware-filter.gitlab.io/malware-filter/urlhaus-filter-online.txt", "https://curben.gitlab.io/malware-filter/urlhaus-filter-online.txt"});
            sQLiteDatabase.execSQL("update adblocker_filter_source_details set name = ?, source_url = ? where source_url = ?", new String[]{"1Hosts (Lite)", "https://badmojr.github.io/1Hosts/Lite/hosts.txt", "https://block.energized.pro/basic/formats/domains.txt"});
        }
        if (i2 < 66) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN no_countries text");
        }
        if (i2 < 67) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN moved integer default 0");
        }
        if (i2 < 68) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN showIfPackagesInstalled text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN showIfPackagesNotInstalled text");
        }
        if (i2 < 69) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN start_time_epoch long default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE banner_details ADD COLUMN end_time_epoch long default 0");
        }
        if (i2 < 70) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN dir_is_folder integer default 0");
        }
        if (i2 < 71) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS dns_resolution");
            sQLiteDatabase.execSQL("create table dns_resolution(_id integer primary key autoincrement, domain text not null, ip text not null, unique (domain, ip))");
        }
        if (i2 < 72) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN script_id text");
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN script_download_id text");
        }
        if (i2 < 73) {
            om2.m7701(sQLiteDatabase, false);
        }
        if (i2 < 74) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE site_settings ADD COLUMN features1 long default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE site_settings ADD COLUMN one_bit_store1 long default 0");
            om2.m7694(sQLiteDatabase, "ALTER TABLE site_settings ADD COLUMN four_bit_store2 long default 0");
        }
        if (i2 < 75) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE adblocker_filter_source_details ADD COLUMN trusted integer not null default 0");
            sQLiteDatabase.execSQL("update adblocker_filter_source_details set source_url = ? where source_url = ?", new String[]{"https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/annoyances-others.txt", "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/annoyances.txt"});
            om2.m7700(sQLiteDatabase);
        }
        if (i2 < 76) {
            om2.m7694(sQLiteDatabase, "ALTER TABLE downloads ADD COLUMN system_download integer default 0");
        }
        if (i2 < 77) {
            sQLiteDatabase.execSQL("ALTER TABLE downloads ADD COLUMN system_download_id integer not null default -1");
        }
        if (i2 < 78) {
            sQLiteDatabase.execSQL("create table start_page_news_filters(type text not null, value text not null, primary key(type, value))");
        }
        if (i2 < 79) {
            sQLiteDatabase.execSQL("CREATE TABLE download_service_work (sequence INTEGER PRIMARY KEY AUTOINCREMENT, tag TEXT NOT NULL UNIQUE, operation INTEGER NOT NULL, flags INTEGER NOT NULL, queued INTEGER NOT NULL, scheduler_until INTEGER NOT NULL, accepted_at INTEGER NOT NULL, token INTEGER NOT NULL DEFAULT 0, generation INTEGER NOT NULL DEFAULT 0)");
        }
        if (i2 < 80) {
            HashSet hashSet = new HashSet();
            Cursor rawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(download_service_work)", null);
            while (rawQuery.moveToNext()) {
                try {
                    hashSet.add(rawQuery.getString(1));
                } finally {
                }
            }
            rawQuery.close();
            if (!hashSet.contains("token")) {
                sQLiteDatabase.execSQL("ALTER TABLE download_service_work ADD COLUMN token INTEGER NOT NULL DEFAULT 0");
            }
            if (!hashSet.contains("generation")) {
                sQLiteDatabase.execSQL("ALTER TABLE download_service_work ADD COLUMN generation INTEGER NOT NULL DEFAULT 0");
            }
        }
        if (i2 < 81) {
            sQLiteDatabase.execSQL("ALTER TABLE downloads ADD COLUMN flags integer not null default 0");
        }
    }
}
