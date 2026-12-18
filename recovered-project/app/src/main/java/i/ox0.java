package i;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.aspsine.multithreaddownload.GoogleDriveOAuthTokenInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.aspsine.multithreaddownload.core.GrabberFilterInfo;
import com.aspsine.multithreaddownload.core.SnifferFilterInfo;
import com.aspsine.multithreaddownload.util.AdblockerSettingsInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.turbr00t.idm.R;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ox0 {

    /* renamed from: ۦۨ, reason: contains not printable characters */
    public static final int[] f10925 = {5, 10, 30};

    /* renamed from: ۦ۫, reason: contains not printable characters */
    public static final List f10926 = Arrays.asList("overlay_btn_subtitle", "overlay_btn_speed", "overlay_btn_scale", "overlay_btn_rotate", "overlay_btn_download", "overlay_btn_pip", "overlay_btn_bgplay", "overlay_btn_minimize", "overlay_btn_mute", "overlay_btn_loop", "overlay_btn_equalizer", "overlay_btn_visual_boost", "overlay_btn_progress_duration_seekbar", "overlay_btn_info", "overlay_persist_settings", "overlay_btn_report_issue", "overlay_btn_drag", "overlay_btn_collapse", "overlay_btn_lock");

    /* renamed from: ۥ, reason: contains not printable characters */
    public String f10927;

    /* renamed from: ۥۡۧۗ, reason: contains not printable characters */
    public String f10951;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f10952;

    /* renamed from: ۥۢۗۗ, reason: contains not printable characters */
    public String f10955;

    /* renamed from: ۥۢۤۗ, reason: contains not printable characters */
    public String f10957;

    /* renamed from: ۥۢ۬ۗ, reason: contains not printable characters */
    public HashSet f10959;

    /* renamed from: ۦ, reason: contains not printable characters */
    public String f10995;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public long f10997;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public long f10999;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f11002;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f11006;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f11007;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f11010;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public int f11022;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public boolean f11024;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int f11026;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public boolean f11027;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f11030;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean f11031;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public boolean f11032;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public boolean f11033;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f11034;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public String f11035;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public String f11036;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f11038;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f11039;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public String f11041;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f11043;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public long f11044;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public long f11045;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public boolean f11055;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public int f11056;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public boolean f11057;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public String f11061;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public String f11062;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public int f11064;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public int f11065;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public int f11066;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public String f11068;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int f11069;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f11070;

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public j01 f11073;

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public boolean f11077;

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public boolean f11080;

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public boolean f11084;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public String f11091;

    /* renamed from: ۦۙۧۗ, reason: contains not printable characters */
    public ArrayList f11092;

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public int f11098;

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public int f11100;

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public boolean f11102;

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public String f11103;

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public int f11105;

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public int f11106;

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public boolean f11107;

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public boolean f11108;

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public int f11109;

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public int f11110;

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public int f11111;

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public boolean f11112;

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public boolean f11113;

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public boolean f11114;

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public boolean f11115;

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public boolean f11116;

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public boolean f11117;

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public int f11118;

    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    public int f11120;

    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    public int f11121;

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public int f11122;

    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    public int f11123;

    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    public int f11124;

    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    public int f11125;

    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    public int f11126;

    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    public boolean f11127;

    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public boolean f11128;

    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    public ArrayList f11129;

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public int f11130;

    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    public boolean f11131;

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public int f11133;

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public String f11134;

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public boolean f11136;

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public boolean f11137;

    /* renamed from: ۦۜۚ, reason: contains not printable characters */
    public String[] f11143;

    /* renamed from: ۦۜۛ, reason: contains not printable characters */
    public String[] f11144;

    /* renamed from: ۦۜۨ, reason: contains not printable characters */
    public int f11154;

    /* renamed from: ۦ۟ۖ, reason: contains not printable characters */
    public int f11158;

    /* renamed from: ۦ۟ۗ, reason: contains not printable characters */
    public String[] f11159;

    /* renamed from: ۦ۟ۡ, reason: contains not printable characters */
    public String f11167;

    /* renamed from: ۦ۟ۢ, reason: contains not printable characters */
    public String f11168;

    /* renamed from: ۦ۟ۤ, reason: contains not printable characters */
    public String f11169;

    /* renamed from: ۦ۟ۥ, reason: contains not printable characters */
    public String f11170;

    /* renamed from: ۦ۟ۦ, reason: contains not printable characters */
    public String f11171;

    /* renamed from: ۦ۟ۨ, reason: contains not printable characters */
    public long f11173;

    /* renamed from: ۦ۟۫, reason: contains not printable characters */
    public String f11174;

    /* renamed from: ۦ۟۬, reason: contains not printable characters */
    public String f11175;

    /* renamed from: ۦ۠ۢ, reason: contains not printable characters */
    public boolean f11187;

    /* renamed from: ۦ۠ۤ, reason: contains not printable characters */
    public String f11188;

    /* renamed from: ۦ۠ۥ, reason: contains not printable characters */
    public boolean f11189;

    /* renamed from: ۦۡۖ, reason: contains not printable characters */
    public String f11196;

    /* renamed from: ۦۡۙ, reason: contains not printable characters */
    public String f11199;

    /* renamed from: ۦۡۚ, reason: contains not printable characters */
    public String f11200;

    /* renamed from: ۦۢۜ, reason: contains not printable characters */
    public String f11221;

    /* renamed from: ۦۢ۫, reason: contains not printable characters */
    public String f11231;

    /* renamed from: ۦۢ۬, reason: contains not printable characters */
    public String f11232;

    /* renamed from: ۦۤۜ, reason: contains not printable characters */
    public String f11242;

    /* renamed from: ۦۤۤ, reason: contains not printable characters */
    public String f11247;

    /* renamed from: ۦۤ۬ۗ, reason: contains not printable characters */
    public String f11256;

    /* renamed from: ۦۥۗۗ, reason: contains not printable characters */
    public int f11261;

    /* renamed from: ۦۥۙۗ, reason: contains not printable characters */
    public String f11264;

    /* renamed from: ۦۥ۟, reason: contains not printable characters */
    public String f11268;

    /* renamed from: ۦۥ۠, reason: contains not printable characters */
    public String f11269;

    /* renamed from: ۦۥۡ, reason: contains not printable characters */
    public String f11270;

    /* renamed from: ۦۥۢ, reason: contains not printable characters */
    public String f11271;

    /* renamed from: ۦۥۤۗ, reason: contains not printable characters */
    public String f11273;

    /* renamed from: ۦۥۥ, reason: contains not printable characters */
    public String f11274;

    /* renamed from: ۦۥۧ, reason: contains not printable characters */
    public int f11276;

    /* renamed from: ۦۥۧۗ, reason: contains not printable characters */
    public String f11277;

    /* renamed from: ۦۥۨ, reason: contains not printable characters */
    public String f11278;

    /* renamed from: ۦۥ۫, reason: contains not printable characters */
    public String f11279;

    /* renamed from: ۦۥ۬, reason: contains not printable characters */
    public String f11280;

    /* renamed from: ۦۦ, reason: contains not printable characters */
    public int f11282;

    /* renamed from: ۦۦۗ, reason: contains not printable characters */
    public int f11285;

    /* renamed from: ۦۦۜ, reason: contains not printable characters */
    public Set f11292;

    /* renamed from: ۦۦ۟, reason: contains not printable characters */
    public String f11293;

    /* renamed from: ۦۦۤۗ, reason: contains not printable characters */
    public HashSet f11298;

    /* renamed from: ۦۦۦ, reason: contains not printable characters */
    public SnifferFilterInfo f11300;

    /* renamed from: ۦۦۧ, reason: contains not printable characters */
    public String f11301;

    /* renamed from: ۦۧ, reason: contains not printable characters */
    public int f11307;

    /* renamed from: ۦۧۘ, reason: contains not printable characters */
    public Integer[] f11312;

    /* renamed from: ۦۧۡ, reason: contains not printable characters */
    public String f11320;

    /* renamed from: ۦۧۥ, reason: contains not printable characters */
    public GrabberFilterInfo f11324;

    /* renamed from: ۦۧۦ, reason: contains not printable characters */
    public String f11325;

    /* renamed from: ۦۨۤۗ, reason: contains not printable characters */
    public String f11348;

    /* renamed from: ۦۨۦ, reason: contains not printable characters */
    public String f11350;

    /* renamed from: ۦۨۨ, reason: contains not printable characters */
    public String f11353;

    /* renamed from: ۦ۫ۖ, reason: contains not printable characters */
    public String f11357;

    /* renamed from: ۦ۫ۗۗ, reason: contains not printable characters */
    public transient GoogleDriveOAuthTokenInfo f11360;

    /* renamed from: ۦ۫ۘ, reason: contains not printable characters */
    public AdblockerSettingsInfo f11361;

    /* renamed from: ۦ۫ۧ, reason: contains not printable characters */
    public String f11375;

    /* renamed from: ۦ۬ۤ, reason: contains not printable characters */
    public String f11390;

    /* renamed from: ۦ۬ۧ, reason: contains not printable characters */
    public String f11394;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f11018 = 0;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f11017 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f11019 = 0;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f11008 = false;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f11009 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public HashSet f11014 = new HashSet();

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f11015 = false;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f11011 = false;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f11013 = true;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f11004 = false;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f11005 = true;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f11001 = false;
    public boolean O = true;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public boolean f11029 = false;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public boolean f11059 = true;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public boolean f11060 = true;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public boolean f11058 = true;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public boolean f11052 = false;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public boolean f11053 = false;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public boolean f11048 = true;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public boolean f11050 = false;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public boolean f11094 = true;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public boolean f11095 = false;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public boolean f11089 = false;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public boolean f11090 = false;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public int f11087 = -1;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public boolean f11093 = false;

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public String f11081 = "";

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public String f11082 = "";

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public String f11085 = "";

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public int f11086 = 0;

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public int f11083 = 0;

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final AtomicBoolean f11078 = new AtomicBoolean(false);

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public boolean f11075 = false;

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public HashMap f11135 = new HashMap();

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public HashMap f11132 = new HashMap();

    /* renamed from: ۦۜۦ, reason: contains not printable characters */
    public boolean f11152 = false;

    /* renamed from: ۦۜۧ, reason: contains not printable characters */
    public boolean f11153 = false;

    /* renamed from: ۦۜ۬, reason: contains not printable characters */
    public boolean f11156 = false;

    /* renamed from: ۦۜ۫, reason: contains not printable characters */
    public boolean f11155 = false;

    /* renamed from: ۦۜ۠, reason: contains not printable characters */
    public boolean f11147 = false;

    /* renamed from: ۦۜۡ, reason: contains not printable characters */
    public boolean f11148 = false;

    /* renamed from: ۦۜ۟, reason: contains not printable characters */
    public boolean f11146 = false;

    /* renamed from: ۦۜۤ, reason: contains not printable characters */
    public boolean f11150 = false;

    /* renamed from: ۦۜۥ, reason: contains not printable characters */
    public boolean f11151 = false;

    /* renamed from: ۦۜۢ, reason: contains not printable characters */
    public boolean f11149 = false;

    /* renamed from: ۦۜۘ, reason: contains not printable characters */
    public boolean f11141 = false;

    /* renamed from: ۦۜۙ, reason: contains not printable characters */
    public int f11142 = -1;

    /* renamed from: ۦۜۖ, reason: contains not printable characters */
    public boolean f11139 = true;

    /* renamed from: ۦۜۗ, reason: contains not printable characters */
    public int f11140 = -1;

    /* renamed from: ۦۜۜ, reason: contains not printable characters */
    public boolean f11145 = false;

    /* renamed from: ۦۥۖۗ, reason: contains not printable characters */
    public int f11259 = 0;

    /* renamed from: ۦ۟ۘ, reason: contains not printable characters */
    public int f11160 = 0;

    /* renamed from: ۥۡۤۗ, reason: contains not printable characters */
    public boolean f10950 = false;

    /* renamed from: ۦۤۧۗ, reason: contains not printable characters */
    public boolean f11252 = false;

    /* renamed from: ۦ۠ۘ, reason: contains not printable characters */
    public boolean f11179 = false;

    /* renamed from: ۦ۠ۙ, reason: contains not printable characters */
    public boolean f11180 = false;

    /* renamed from: ۦ۠ۖ, reason: contains not printable characters */
    public boolean f11177 = true;

    /* renamed from: ۦ۠ۗ, reason: contains not printable characters */
    public long f11178 = -1;

    /* renamed from: ۦ۟ۧ, reason: contains not printable characters */
    public boolean f11172 = false;

    /* renamed from: ۦ۟ۛ, reason: contains not printable characters */
    public boolean f11163 = false;

    /* renamed from: ۦ۟ۜ, reason: contains not printable characters */
    public boolean f11164 = false;

    /* renamed from: ۦ۟ۙ, reason: contains not printable characters */
    public boolean f11161 = false;

    /* renamed from: ۦ۟ۚ, reason: contains not printable characters */
    public boolean f11162 = false;

    /* renamed from: ۦ۟۟, reason: contains not printable characters */
    public boolean f11165 = true;

    /* renamed from: ۦ۟۠, reason: contains not printable characters */
    public boolean f11166 = true;

    /* renamed from: ۦۡۗ, reason: contains not printable characters */
    public boolean f11197 = false;

    /* renamed from: ۦۡۘ, reason: contains not printable characters */
    public boolean f11198 = false;

    /* renamed from: ۦ۠۬, reason: contains not printable characters */
    public boolean f11194 = true;

    /* renamed from: ۦ۠۫, reason: contains not printable characters */
    public boolean f11193 = true;

    /* renamed from: ۦ۠ۨ, reason: contains not printable characters */
    public boolean f11192 = true;

    /* renamed from: ۦ۠ۦ, reason: contains not printable characters */
    public boolean f11190 = false;

    /* renamed from: ۦ۠ۧ, reason: contains not printable characters */
    public boolean f11191 = true;

    /* renamed from: ۦ۠ۜ, reason: contains not printable characters */
    public boolean f11183 = true;

    /* renamed from: ۦ۠ۚ, reason: contains not printable characters */
    public boolean f11181 = false;

    /* renamed from: ۦ۠ۛ, reason: contains not printable characters */
    public int f11182 = 0;

    /* renamed from: ۦ۠۠, reason: contains not printable characters */
    public volatile int f11185 = 0;

    /* renamed from: ۦ۠ۡ, reason: contains not printable characters */
    public int f11186 = 0;

    /* renamed from: ۦ۠۟, reason: contains not printable characters */
    public boolean f11184 = false;

    /* renamed from: ۦۢۖ, reason: contains not printable characters */
    public boolean f11215 = true;

    /* renamed from: ۦۢۗ, reason: contains not printable characters */
    public boolean f11216 = true;

    /* renamed from: ۦۢۚ, reason: contains not printable characters */
    public boolean f11219 = false;

    /* renamed from: ۦۢۛ, reason: contains not printable characters */
    public boolean f11220 = true;

    /* renamed from: ۦۢۘ, reason: contains not printable characters */
    public boolean f11217 = true;

    /* renamed from: ۦۢۙ, reason: contains not printable characters */
    public boolean f11218 = false;

    /* renamed from: ۦۡ۫, reason: contains not printable characters */
    public boolean f11212 = false;

    /* renamed from: ۦۡ۬, reason: contains not printable characters */
    public boolean f11213 = true;

    /* renamed from: ۦۡۥ, reason: contains not printable characters */
    public int f11208 = 0;

    /* renamed from: ۦۡۦ, reason: contains not printable characters */
    public boolean f11209 = false;

    /* renamed from: ۦۡۤ, reason: contains not printable characters */
    public boolean f11207 = false;

    /* renamed from: ۦۡۧ, reason: contains not printable characters */
    public boolean f11210 = true;

    /* renamed from: ۦۡۨ, reason: contains not printable characters */
    public boolean f11211 = true;

    /* renamed from: ۦۡۛ, reason: contains not printable characters */
    public boolean f11201 = true;

    /* renamed from: ۦۡۜ, reason: contains not printable characters */
    public boolean f11202 = true;

    /* renamed from: ۦۡۡ, reason: contains not printable characters */
    public boolean f11205 = true;

    /* renamed from: ۦۡۢ, reason: contains not printable characters */
    public boolean f11206 = true;

    /* renamed from: ۦۡ۟, reason: contains not printable characters */
    public boolean f11203 = true;

    /* renamed from: ۦۡ۠, reason: contains not printable characters */
    public int f11204 = 1;

    /* renamed from: ۦۢۦ, reason: contains not printable characters */
    public boolean f11228 = false;

    /* renamed from: ۦۢۧ, reason: contains not printable characters */
    public int f11229 = 100;

    /* renamed from: ۦۢۤ, reason: contains not printable characters */
    public boolean f11226 = true;

    /* renamed from: ۦۢۥ, reason: contains not printable characters */
    public int f11227 = 1;

    /* renamed from: ۦۢۨ, reason: contains not printable characters */
    public boolean f11230 = false;

    /* renamed from: ۦۢ۟, reason: contains not printable characters */
    public boolean f11222 = false;

    /* renamed from: ۦۢۢ, reason: contains not printable characters */
    public int f11225 = 0;

    /* renamed from: ۦۢ۠, reason: contains not printable characters */
    public boolean f11223 = false;

    /* renamed from: ۦۢۡ, reason: contains not printable characters */
    public boolean f11224 = false;

    /* renamed from: ۦۤۘ, reason: contains not printable characters */
    public int f11237 = 1;

    /* renamed from: ۦۤۙ, reason: contains not printable characters */
    public boolean f11238 = false;

    /* renamed from: ۦۤۖ, reason: contains not printable characters */
    public int f11234 = 2;

    /* renamed from: ۦۤۗ, reason: contains not printable characters */
    public int f11235 = 0;

    /* renamed from: ۦۤۚ, reason: contains not printable characters */
    public int f11240 = 2;

    /* renamed from: ۦۤۛ, reason: contains not printable characters */
    public boolean f11241 = false;

    /* renamed from: ۦۥۙ, reason: contains not printable characters */
    public boolean f11263 = false;

    /* renamed from: ۦۥۚ, reason: contains not printable characters */
    public boolean f11265 = false;

    /* renamed from: ۦۥۗ, reason: contains not printable characters */
    public boolean f11260 = false;

    /* renamed from: ۦۥۘ, reason: contains not printable characters */
    public boolean f11262 = false;

    /* renamed from: ۦۥۛ, reason: contains not printable characters */
    public boolean f11266 = false;

    /* renamed from: ۦۥۜ, reason: contains not printable characters */
    public boolean f11267 = false;

    /* renamed from: ۦۥۖ, reason: contains not printable characters */
    public boolean f11258 = false;

    /* renamed from: ۦۤۨ, reason: contains not printable characters */
    public boolean f11253 = false;

    /* renamed from: ۦۤۦ, reason: contains not printable characters */
    public boolean f11250 = false;

    /* renamed from: ۦۤۧ, reason: contains not printable characters */
    public boolean f11251 = false;

    /* renamed from: ۦۤ۬, reason: contains not printable characters */
    public int f11255 = 20;

    /* renamed from: ۦۤ۫, reason: contains not printable characters */
    public boolean f11254 = true;

    /* renamed from: ۦۤ۠, reason: contains not printable characters */
    public final LinkedHashSet f11244 = new LinkedHashSet();

    /* renamed from: ۦۤۡ, reason: contains not printable characters */
    public final LinkedHashSet f11245 = new LinkedHashSet();

    /* renamed from: ۦۤ۟, reason: contains not printable characters */
    public boolean f11243 = false;

    /* renamed from: ۦۤۥ, reason: contains not printable characters */
    public boolean f11249 = false;

    /* renamed from: ۦۤۢ, reason: contains not printable characters */
    public boolean f11246 = false;

    /* renamed from: ۦۦۚ, reason: contains not printable characters */
    public boolean f11290 = false;

    /* renamed from: ۦۦۛ, reason: contains not printable characters */
    public boolean f11291 = true;

    /* renamed from: ۦۦۘ, reason: contains not printable characters */
    public String f11287 = "HevZCETZHf6ZHe6ZCf8ZCfGZCW8ZHsCZCfQZYeGZH08ZGeCZGQ5ZHsQZUQQZG0CZCQCZHfiZYsQZYEQ=";

    /* renamed from: ۦۦۙ, reason: contains not printable characters */
    public boolean f11288 = false;

    /* renamed from: ۦۦۖ, reason: contains not printable characters */
    public final LinkedHashSet f11283 = new LinkedHashSet();

    /* renamed from: ۦۥۦ, reason: contains not printable characters */
    public boolean f11275 = false;

    /* renamed from: ۦۥۤ, reason: contains not printable characters */
    public int f11272 = -1;

    /* renamed from: ۦۧۛ, reason: contains not printable characters */
    public int f11316 = -1;

    /* renamed from: ۦۧۜ, reason: contains not printable characters */
    public int f11317 = -1;

    /* renamed from: ۦۧۙ, reason: contains not printable characters */
    public int f11313 = -1;

    /* renamed from: ۦۧۚ, reason: contains not printable characters */
    public boolean f11315 = false;

    /* renamed from: ۦۧ۟, reason: contains not printable characters */
    public boolean f11318 = true;

    /* renamed from: ۦۧ۠, reason: contains not printable characters */
    public boolean f11319 = false;

    /* renamed from: ۦۧۗ, reason: contains not printable characters */
    public boolean f11310 = false;

    /* renamed from: ۦۧۖ, reason: contains not printable characters */
    public int f11308 = 0;

    /* renamed from: ۦۦ۫, reason: contains not printable characters */
    public int f11304 = 1;

    /* renamed from: ۦۦۨ, reason: contains not printable characters */
    public int f11303 = 0;

    /* renamed from: ۦۦ۬, reason: contains not printable characters */
    public int f11305 = 0;

    /* renamed from: ۦۦۢ, reason: contains not printable characters */
    public boolean f11296 = false;

    /* renamed from: ۦۦ۠, reason: contains not printable characters */
    public int f11294 = 3;

    /* renamed from: ۦۦۡ, reason: contains not printable characters */
    public int f11295 = 3;

    /* renamed from: ۦۦۤ, reason: contains not printable characters */
    public boolean f11297 = false;

    /* renamed from: ۦۦۥ, reason: contains not printable characters */
    public boolean f11299 = false;

    /* renamed from: ۦۨۜ, reason: contains not printable characters */
    public boolean f11342 = true;

    /* renamed from: ۦۨۚ, reason: contains not printable characters */
    public int f11340 = 0;

    /* renamed from: ۦۨۛ, reason: contains not printable characters */
    public boolean f11341 = true;

    /* renamed from: ۦۨ۠, reason: contains not printable characters */
    public int f11344 = 0;

    /* renamed from: ۦۨۡ, reason: contains not printable characters */
    public boolean f11345 = false;

    /* renamed from: ۦۨ۟, reason: contains not printable characters */
    public int f11343 = 4000;

    /* renamed from: ۦۨۘ, reason: contains not printable characters */
    public boolean f11337 = false;

    /* renamed from: ۦۨۙ, reason: contains not printable characters */
    public boolean f11338 = false;

    /* renamed from: ۦۨۖ, reason: contains not printable characters */
    public boolean f11333 = false;

    /* renamed from: ۦۨۗ, reason: contains not printable characters */
    public boolean f11335 = false;

    /* renamed from: ۦۧ۫, reason: contains not printable characters */
    public int f11330 = 0;

    /* renamed from: ۦۧ۬, reason: contains not printable characters */
    public int f11331 = 0;

    /* renamed from: ۦۧۤ, reason: contains not printable characters */
    public int f11322 = 0;

    /* renamed from: ۦۧۢ, reason: contains not printable characters */
    public boolean f11321 = false;

    /* renamed from: ۦۧۧ, reason: contains not printable characters */
    public boolean f11327 = false;

    /* renamed from: ۦۧۨ, reason: contains not printable characters */
    public boolean f11329 = false;

    /* renamed from: ۦۨ۬, reason: contains not printable characters */
    public boolean f11355 = true;

    /* renamed from: ۦۨ۫, reason: contains not printable characters */
    public boolean f11354 = true;

    /* renamed from: ۦۨۤ, reason: contains not printable characters */
    public boolean f11347 = false;

    /* renamed from: ۦۨۥ, reason: contains not printable characters */
    public boolean f11349 = true;

    /* renamed from: ۦۨۢ, reason: contains not printable characters */
    public boolean f11346 = false;

    /* renamed from: ۦۨۧ, reason: contains not printable characters */
    public boolean f11351 = false;

    /* renamed from: ۦۤۤۗ, reason: contains not printable characters */
    public int f11248 = 1;

    /* renamed from: ۦ۫۟, reason: contains not printable characters */
    public boolean f11367 = true;

    /* renamed from: ۦ۫۠, reason: contains not printable characters */
    public boolean f11368 = false;

    /* renamed from: ۦ۫ۤ, reason: contains not printable characters */
    public boolean f11371 = false;

    /* renamed from: ۦ۫ۡ, reason: contains not printable characters */
    public boolean f11369 = true;

    /* renamed from: ۦ۫ۢ, reason: contains not printable characters */
    public int f11370 = 0;

    /* renamed from: ۦ۫ۗ, reason: contains not printable characters */
    public boolean f11359 = false;

    /* renamed from: ۦ۫ۛ, reason: contains not printable characters */
    public boolean f11365 = true;

    /* renamed from: ۦ۫ۜ, reason: contains not printable characters */
    public boolean f11366 = false;

    /* renamed from: ۦ۫ۙ, reason: contains not printable characters */
    public boolean f11362 = true;

    /* renamed from: ۦ۫ۚ, reason: contains not printable characters */
    public boolean f11364 = true;

    /* renamed from: ۦ۬۠, reason: contains not printable characters */
    public int f11387 = -1;

    /* renamed from: ۦ۬ۡ, reason: contains not printable characters */
    public boolean f11388 = false;

    /* renamed from: ۦ۬۟, reason: contains not printable characters */
    public String f11386 = "dj0zaiZpPVU5MGlSOUZ4cHVLbCZzPWNvbnN1bWVyc2VjcmV0Jng9ZGQ-";

    /* renamed from: ۦ۬ۥ, reason: contains not printable characters */
    public String f11392 = "com.duckduckgo.mobile.android";

    /* renamed from: ۦ۬ۢ, reason: contains not printable characters */
    public boolean f11389 = true;

    /* renamed from: ۦ۬ۘ, reason: contains not printable characters */
    public boolean f11381 = false;

    /* renamed from: ۦ۬ۙ, reason: contains not printable characters */
    public boolean f11382 = false;

    /* renamed from: ۦ۬ۖ, reason: contains not printable characters */
    public boolean f11379 = true;

    /* renamed from: ۦ۬ۗ, reason: contains not printable characters */
    public int f11380 = 128;

    /* renamed from: ۦ۬ۜ, reason: contains not printable characters */
    public boolean f11385 = false;

    /* renamed from: ۦ۬ۚ, reason: contains not printable characters */
    public boolean f11383 = false;

    /* renamed from: ۦ۬ۛ, reason: contains not printable characters */
    public boolean f11384 = true;

    /* renamed from: ۦ۫ۨ, reason: contains not printable characters */
    public boolean f11376 = false;

    /* renamed from: ۦ۫ۥ, reason: contains not printable characters */
    public boolean f11373 = false;

    /* renamed from: ۦ۫ۦ, reason: contains not printable characters */
    public boolean f11374 = false;

    /* renamed from: ۦ۫۫, reason: contains not printable characters */
    public boolean f11377 = true;

    /* renamed from: ۦ۫۬, reason: contains not printable characters */
    public boolean f11378 = false;

    /* renamed from: ۦ۬ۨ, reason: contains not printable characters */
    public boolean f11395 = true;

    /* renamed from: ۦ۬ۦ, reason: contains not printable characters */
    public int f11393 = 1;

    /* renamed from: ۦ۬۬, reason: contains not printable characters */
    public int f11397 = 0;

    /* renamed from: ۦ۬۫, reason: contains not printable characters */
    public int f11396 = 22;

    /* renamed from: ۦۤۗۗ, reason: contains not printable characters */
    public int f11236 = 10;

    /* renamed from: ۥۡۗۗ, reason: contains not printable characters */
    public int f10948 = 3;

    /* renamed from: ۥۡۖۗ, reason: contains not printable characters */
    public int f10947 = 1;

    /* renamed from: ۦۤۙۗ, reason: contains not printable characters */
    public int f11239 = 2000;

    /* renamed from: ۥۡۙۗ, reason: contains not printable characters */
    public int f10949 = 3000;

    /* renamed from: ۦۦۗۗ, reason: contains not printable characters */
    public int f11286 = 20000;

    /* renamed from: ۦۦۖۗ, reason: contains not printable characters */
    public boolean f11284 = true;

    /* renamed from: ۦۦۙۗ, reason: contains not printable characters */
    public int f11289 = -1;

    /* renamed from: ۥۢۧۗ, reason: contains not printable characters */
    public boolean f10958 = false;

    /* renamed from: ۦۥ۬ۗ, reason: contains not printable characters */
    public boolean f11281 = true;

    /* renamed from: ۥۢۖۗ, reason: contains not printable characters */
    public int f10954 = -1;

    /* renamed from: ۥۢۙۗ, reason: contains not printable characters */
    public int f10956 = -1;

    /* renamed from: ۦۖۖۗ, reason: contains not printable characters */
    public int f10998 = -1;

    /* renamed from: ۦۧۗۗ, reason: contains not printable characters */
    public int f11311 = 0;

    /* renamed from: ۦۧۖۗ, reason: contains not printable characters */
    public int f11309 = 0;

    /* renamed from: ۥۤۗۗ, reason: contains not printable characters */
    public int f10962 = 0;

    /* renamed from: ۥۤۖۗ, reason: contains not printable characters */
    public boolean f10961 = false;

    /* renamed from: ۦۧۙۗ, reason: contains not printable characters */
    public boolean f11314 = false;

    /* renamed from: ۦۖۗۗ, reason: contains not printable characters */
    public boolean f11000 = false;

    /* renamed from: ۥۤۙۗ, reason: contains not printable characters */
    public int f10963 = 0;

    /* renamed from: ۦۖۙۗ, reason: contains not printable characters */
    public boolean f11003 = false;

    /* renamed from: ۦۦ۬ۗ, reason: contains not printable characters */
    public boolean f11306 = true;

    /* renamed from: ۦۦۧۗ, reason: contains not printable characters */
    public boolean f11302 = false;

    /* renamed from: ۦۗۖۗ, reason: contains not printable characters */
    public boolean f11023 = false;

    /* renamed from: ۦۨۗۗ, reason: contains not printable characters */
    public boolean f11336 = true;

    /* renamed from: ۦۨۖۗ, reason: contains not printable characters */
    public int f11334 = -1;

    /* renamed from: ۥۥۖۗ, reason: contains not printable characters */
    public int f10968 = -1;

    /* renamed from: ۦۨۙۗ, reason: contains not printable characters */
    public boolean f11339 = false;

    /* renamed from: ۦۗۗۗ, reason: contains not printable characters */
    public boolean f11025 = false;

    /* renamed from: ۥۥۙۗ, reason: contains not printable characters */
    public String f10970 = null;

    /* renamed from: ۦۗۙۗ, reason: contains not printable characters */
    public String f11028 = "\"downloadAddr\" *: *\"(https?:[^\"]*?)\"";

    /* renamed from: ۥۥۗۗ, reason: contains not printable characters */
    public String f10969 = null;

    /* renamed from: ۦۖ۬ۗ, reason: contains not printable characters */
    public String f11020 = "^just a moment...$";

    /* renamed from: ۥۤ۬ۗ, reason: contains not printable characters */
    public String f10966 = "(verifying you are human)|(ddos protection by )|(needs to review the security of your connection before)";

    /* renamed from: ۦۧۦۗ, reason: contains not printable characters */
    public String f11326 = "__cf_chl_jschl_tk__&__cf_chl_managed_tk__&__cf_chl_captcha_tk__&__cf_chl_tk&__cf_chl_rt_tk&__cf_chl_f_tk";

    /* renamed from: ۦۖۤۗ, reason: contains not printable characters */
    public String f11012 = "149";

    /* renamed from: ۦۧۧۗ, reason: contains not printable characters */
    public boolean f11328 = false;

    /* renamed from: ۥۤۤۗ, reason: contains not printable characters */
    public boolean f10964 = false;

    /* renamed from: ۥۤۧۗ, reason: contains not printable characters */
    public boolean f10965 = true;

    /* renamed from: ۦۖۧۗ, reason: contains not printable characters */
    public long f11016 = -1;

    /* renamed from: ۦۧ۬ۗ, reason: contains not printable characters */
    public int f11332 = -1;

    /* renamed from: ۦۧۤۗ, reason: contains not printable characters */
    public boolean f11323 = true;

    /* renamed from: ۥۦۖۗ, reason: contains not printable characters */
    public int f10975 = -1;

    /* renamed from: ۦۘۗۗ, reason: contains not printable characters */
    public String[][] f11051 = null;

    /* renamed from: ۥۦۙۗ, reason: contains not printable characters */
    public String[][] f10977 = null;

    /* renamed from: ۦۘۙۗ, reason: contains not printable characters */
    public String f11054 = null;

    /* renamed from: ۥۦۗۗ, reason: contains not printable characters */
    public String f10976 = null;

    /* renamed from: ۥۥ۬ۗ, reason: contains not printable characters */
    public boolean f10973 = true;

    /* renamed from: ۦۘۖۗ, reason: contains not printable characters */
    public boolean f11049 = false;

    /* renamed from: ۦۗۦۗ, reason: contains not printable characters */
    public boolean f11040 = true;

    /* renamed from: ۥۥۤۗ, reason: contains not printable characters */
    public String f10971 = null;

    /* renamed from: ۦۨۧۗ, reason: contains not printable characters */
    public boolean f11352 = true;

    /* renamed from: ۥۥۧۗ, reason: contains not printable characters */
    public String f10972 = "applovin,bidmachine";

    /* renamed from: ۦۗۧۗ, reason: contains not printable characters */
    public boolean f11042 = false;

    /* renamed from: ۦۨ۬ۗ, reason: contains not printable characters */
    public boolean f11356 = false;

    /* renamed from: ۦۗ۬ۗ, reason: contains not printable characters */
    public boolean f11046 = true;

    /* renamed from: ۦۗۤۗ, reason: contains not printable characters */
    public boolean f11037 = false;

    /* renamed from: ۥۖۗۗ, reason: contains not printable characters */
    public boolean f10930 = true;

    /* renamed from: ۦۙۙۗ, reason: contains not printable characters */
    public int f11079 = 30000;

    /* renamed from: ۥۖۖۗ, reason: contains not printable characters */
    public boolean f10929 = true;

    /* renamed from: ۥۧۗۗ, reason: contains not printable characters */
    public boolean f10983 = true;

    /* renamed from: ۥۖۙۗ, reason: contains not printable characters */
    public String f10931 = "http://os3pxnq.oneskyapp.com/collaboration/project/54276";

    /* renamed from: ۥۧۙۗ, reason: contains not printable characters */
    public int f10984 = -1;

    /* renamed from: ۦۙۖۗ, reason: contains not printable characters */
    public int f11074 = 0;

    /* renamed from: ۥۧۖۗ, reason: contains not printable characters */
    public String f10982 = null;

    /* renamed from: ۦۙۗۗ, reason: contains not printable characters */
    public String f11076 = null;

    /* renamed from: ۥۦۧۗ, reason: contains not printable characters */
    public String f10979 = null;

    /* renamed from: ۦۘۧۗ, reason: contains not printable characters */
    public String f11067 = null;

    /* renamed from: ۦۘ۬ۗ, reason: contains not printable characters */
    public boolean f11071 = false;

    /* renamed from: ۥۦ۬ۗ, reason: contains not printable characters */
    public String f10980 = null;

    /* renamed from: ۦۘۤۗ, reason: contains not printable characters */
    public String f11063 = "mobile";

    /* renamed from: ۥۦۤۗ, reason: contains not printable characters */
    public String f10978 = null;

    /* renamed from: ۥۗۙۗ, reason: contains not printable characters */
    public String f10938 = null;

    /* renamed from: ۥۨۙۗ, reason: contains not printable characters */
    public String f10992 = "AIzaSyBeo4NGA__U6Xxy-aBE6yFm19pgq8TY-TM";

    /* renamed from: ۦ۫ۤۗ, reason: contains not printable characters */
    public String f11372 = null;

    /* renamed from: ۦۚۖۗ, reason: contains not printable characters */
    public String f11099 = null;

    /* renamed from: ۦ۫ۖۗ, reason: contains not printable characters */
    public String f11358 = "https://www.apps2sd.info/php/oauth.php?client_id=%s&code=%s&refresh_token=%s";

    /* renamed from: ۥۨۖۗ, reason: contains not printable characters */
    public String f10990 = "192125172643-sduj0et58jsaob4nbsi41hgne64ec8eu.apps.googleusercontent.com";

    /* renamed from: ۦ۫ۙۗ, reason: contains not printable characters */
    public String f11363 = "https://www.apps2sd.info/oauth";

    /* renamed from: ۦۚۗۗ, reason: contains not printable characters */
    public String f11101 = "https://www.reddit.com/r/1DM/";

    /* renamed from: ۥۗۗۗ, reason: contains not printable characters */
    public String f10937 = null;

    /* renamed from: ۥۗۖۗ, reason: contains not printable characters */
    public String f10936 = null;

    /* renamed from: ۦۚۙۗ, reason: contains not printable characters */
    public String f11104 = null;

    /* renamed from: ۥۨۗۗ, reason: contains not printable characters */
    public boolean f10991 = false;

    /* renamed from: ۥۖۧۗ, reason: contains not printable characters */
    public boolean f10933 = true;

    /* renamed from: ۦۙ۬ۗ, reason: contains not printable characters */
    public GoogleDriveOAuthTokenInfo f11096 = null;

    /* renamed from: ۥۖ۬ۗ, reason: contains not printable characters */
    public CustomDNSInfo f10934 = null;

    /* renamed from: ۥۧ۬ۗ, reason: contains not printable characters */
    public int f10988 = -1;

    /* renamed from: ۦۙۤۗ, reason: contains not printable characters */
    public String f11088 = "https://www.apps2sd.info/idm/userscripts_help.html";

    /* renamed from: ۥۧۤۗ, reason: contains not printable characters */
    public String f10985 = "https://www.apps2sd.info/idm/adblock_help.html";

    /* renamed from: ۥۧۧۗ, reason: contains not printable characters */
    public String f10987 = "https://www.apps2sd.info/idm/userscripts_help.html#api:%s";

    /* renamed from: ۥۧۦۗ, reason: contains not printable characters */
    public String f10986 = "http://apps2sd.info/idm/backup_server_setup.html";

    /* renamed from: ۥۖۤۗ, reason: contains not printable characters */
    public String f10932 = "https://www.apps2sd.info/feedback/submit.php";

    /* renamed from: ۦ۬ۤۗ, reason: contains not printable characters */
    public String f11391 = "https://greasyfork.org/en/scripts~~~Greasy Fork```https://openuserjs.org~~~OpenUserJS```https://www.tampermonkey.net/scripts.php~~~Tampermonkey```https://github.com/awesome-scripts/awesome-userscripts~~~awesome-userscripts";

    /* renamed from: ۥۖ, reason: contains not printable characters */
    public boolean f10928 = false;

    /* renamed from: ۥۗ, reason: contains not printable characters */
    public String f10935 = null;

    /* renamed from: ۥۘ, reason: contains not printable characters */
    public int f10939 = 2;

    /* renamed from: ۥۙ, reason: contains not printable characters */
    public String f10940 = null;

    /* renamed from: ۥۚ, reason: contains not printable characters */
    public int f10941 = 0;

    /* renamed from: ۥۛ, reason: contains not printable characters */
    public boolean f10942 = false;

    /* renamed from: ۥۜ, reason: contains not printable characters */
    public boolean f10943 = false;

    /* renamed from: ۥ۟, reason: contains not printable characters */
    public boolean f10944 = true;

    /* renamed from: ۥ۠, reason: contains not printable characters */
    public int f10945 = 3;

    /* renamed from: ۥۡ, reason: contains not printable characters */
    public int f10946 = 10;

    /* renamed from: ۥۢ, reason: contains not printable characters */
    public int f10953 = 60;

    /* renamed from: ۥۤ, reason: contains not printable characters */
    public int f10960 = -1;

    /* renamed from: ۥۥ, reason: contains not printable characters */
    public int f10967 = -16777216;

    /* renamed from: ۥۦ, reason: contains not printable characters */
    public int f10974 = 100;

    /* renamed from: ۥۧ, reason: contains not printable characters */
    public int f10981 = 15;

    /* renamed from: ۥۨ, reason: contains not printable characters */
    public int f10989 = 5;

    /* renamed from: ۥ۫, reason: contains not printable characters */
    public int f10993 = 5;

    /* renamed from: ۥ۬, reason: contains not printable characters */
    public int f10994 = 0;

    /* renamed from: ۦۖ, reason: contains not printable characters */
    public int f10996 = 0;

    /* renamed from: ۦۗ, reason: contains not printable characters */
    public boolean f11021 = false;

    /* renamed from: ۦۘ, reason: contains not printable characters */
    public boolean f11047 = true;

    /* renamed from: ۦۙ, reason: contains not printable characters */
    public boolean f11072 = true;

    /* renamed from: ۦۚ, reason: contains not printable characters */
    public boolean f11097 = true;

    /* renamed from: ۦۛ, reason: contains not printable characters */
    public boolean f11119 = true;

    /* renamed from: ۦۜ, reason: contains not printable characters */
    public boolean f11138 = true;

    /* renamed from: ۦ۟, reason: contains not printable characters */
    public String f11157 = null;

    /* renamed from: ۦ۠, reason: contains not printable characters */
    public String f11176 = null;

    /* renamed from: ۦۡ, reason: contains not printable characters */
    public String f11195 = null;

    /* renamed from: ۦۢ, reason: contains not printable characters */
    public ko f11214 = null;

    /* renamed from: ۦۤ, reason: contains not printable characters */
    public ko f11233 = null;

    /* renamed from: ۦۥ, reason: contains not printable characters */
    public TreeSet f11257 = null;

    public ox0(Context context) {
        m7928(context);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static String[][] m7822(zf zfVar, String str, String str2, String str3, String str4) {
        String m10358;
        try {
            m10358 = zfVar.m10358(str, null);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(m10358)) {
            String m103582 = zfVar.m10358(str2, null);
            if (!TextUtils.isEmpty(m103582)) {
                return new String[][]{new String[]{m103582, str3, str4}};
            }
            return null;
        }
        String[] split = m10358.split("`");
        String[][] strArr = new String[split.length];
        for (int i2 = 0; i2 < split.length; i2++) {
            strArr[i2] = split[i2].split("<");
        }
        return strArr;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m7823() {
        d43.m4566(d43.f4112).m7609("mdusgo");
        d43.m4566(d43.f4112).m7609("mdusgd");
        d43.m4566(d43.f4112).m7609("wdusgo");
        d43.m4566(d43.f4112).m7609("wdusgd");
        d43.m4566(d43.f4112).m7609("wmdusgo");
        d43.m4566(d43.f4112).m7609("wmdusgd");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m7824(int i2) {
        return Math.min(Math.max(i2, 0), 100);
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static DataUsageInfo m7825(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return (DataUsageInfo) ((y92) p7.m8078().f11545).m10087(DataUsageInfo.class, str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public static DataUsageInfo m7826() {
        try {
            String m7603 = d43.m4566(d43.f4112).m7603("mdusgo", "");
            if (!TextUtils.isEmpty(m7603)) {
                DataUsageInfo dataUsageInfo = (DataUsageInfo) ((y92) p7.m8078().f11545).m10087(DataUsageInfo.class, m7603);
                dataUsageInfo.setSessionDataUsageFromJson(d43.m4566(d43.f4112).m7603("mdusgd", ""));
                return dataUsageInfo;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public static HashSet m7827(String str) {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return new HashSet(0);
                }
                String[] split = str.split(",");
                HashSet hashSet = new HashSet(split.length);
                for (String str2 : split) {
                    hashSet.add(Integer.valueOf(d43.m4499(0, str2.trim())));
                }
                return hashSet;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static int m7828(int i2, String str) {
        try {
            return !d43.m4749(str) ? Color.parseColor(str) : i2;
        } catch (Throwable unused) {
            return i2;
        }
    }

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public static DataUsageInfo m7829() {
        try {
            String m7603 = d43.m4566(d43.f4112).m7603("wdusgo", "");
            if (!TextUtils.isEmpty(m7603)) {
                DataUsageInfo dataUsageInfo = (DataUsageInfo) ((y92) p7.m8078().f11545).m10087(DataUsageInfo.class, m7603);
                dataUsageInfo.setSessionDataUsageFromJson(d43.m4566(d43.f4112).m7603("wdusgd", ""));
                return dataUsageInfo;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public static DataUsageInfo m7830() {
        try {
            String m7603 = d43.m4566(d43.f4112).m7603("wmdusgo", "");
            if (!TextUtils.isEmpty(m7603)) {
                DataUsageInfo dataUsageInfo = (DataUsageInfo) ((y92) p7.m8078().f11545).m10087(DataUsageInfo.class, m7603);
                dataUsageInfo.setSessionDataUsageFromJson(d43.m4566(d43.f4112).m7603("wmdusgd", ""));
                return dataUsageInfo;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    /* renamed from: ۦۜۗ, reason: contains not printable characters */
    public static int m7831(int i2) {
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return i2;
        }
        return 0;
    }

    /* renamed from: ۦۜۚ, reason: contains not printable characters */
    public static void m7832(DataUsageInfo dataUsageInfo, v00 v00Var) {
        v00 v00Var2 = v00.f14937;
        v00 v00Var3 = v00.f14940;
        if (v00Var == v00Var2 || v00Var == v00Var3) {
            d43.m4566(d43.f4112).m7590("mdusgo", ((y92) p7.m8078().f11545).m10100(dataUsageInfo));
        }
        if (v00Var == v00.f14938 || v00Var == v00Var3) {
            d43.m4566(d43.f4112).m7590("mdusgd", dataUsageInfo.getSessionDataUsageToJson());
        }
    }

    /* renamed from: ۦ۟ۗ, reason: contains not printable characters */
    public static void m7833(DataUsageInfo dataUsageInfo, v00 v00Var) {
        v00 v00Var2 = v00.f14937;
        v00 v00Var3 = v00.f14940;
        if (v00Var == v00Var2 || v00Var == v00Var3) {
            d43.m4566(d43.f4112).m7590("wdusgo", ((y92) p7.m8078().f11545).m10100(dataUsageInfo));
        }
        if (v00Var == v00.f14938 || v00Var == v00Var3) {
            d43.m4566(d43.f4112).m7590("wdusgd", dataUsageInfo.getSessionDataUsageToJson());
        }
    }

    /* renamed from: ۦ۟ۘ, reason: contains not printable characters */
    public static void m7834(DataUsageInfo dataUsageInfo, v00 v00Var) {
        v00 v00Var2 = v00.f14937;
        v00 v00Var3 = v00.f14940;
        if (v00Var == v00Var2 || v00Var == v00Var3) {
            d43.m4566(d43.f4112).m7590("wmdusgo", ((y92) p7.m8078().f11545).m10100(dataUsageInfo));
        }
        if (v00Var == v00.f14938 || v00Var == v00Var3) {
            d43.m4566(d43.f4112).m7590("wmdusgd", dataUsageInfo.getSessionDataUsageToJson());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer O(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_28");
        if (num2 == null) {
        }
    }

    /* renamed from: ۥۡۤۗ, reason: contains not printable characters */
    public final void m7835(String str) {
        this.f11350 = str;
        if (TextUtils.isEmpty(str)) {
            d43.m4566(d43.f4112).m7609("add_bar_shortcuts");
        } else {
            d43.m4566(d43.f4112).m7590("add_bar_shortcuts", str);
        }
    }

    /* renamed from: ۥۡۧۗ, reason: contains not printable characters */
    public final void m7836(GoogleDriveOAuthTokenInfo googleDriveOAuthTokenInfo) {
        p7 m8078 = p7.m8078();
        this.f11360 = googleDriveOAuthTokenInfo;
        this.f11099 = d43.m4437(((y92) m8078.f11545).m10100(googleDriveOAuthTokenInfo));
        d43.m4566(d43.f4112).m7590("gdbackupoauthinfo", this.f11099);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Integer m7837(ViewParent viewParent) {
        Integer m7864 = m7864(null);
        if (m7864 != null && viewParent != null) {
            while (viewParent != null && !(viewParent instanceof MDRootLayout)) {
                if (!(viewParent instanceof View) || ((View) viewParent).getId() != 16908290) {
                    viewParent = viewParent.getParent();
                }
            }
            return m7864;
        }
        return m7838(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7838(Integer num) {
        Integer num2;
        int intValue;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            if (num2 == null) {
                intValue = num2.intValue();
            } else {
                if (num == null) {
                    return num2;
                }
                intValue = num.intValue();
            }
            return Integer.valueOf(intValue | (-16777216));
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_3");
        if (num2 == null) {
        }
        return Integer.valueOf(intValue | (-16777216));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7839(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_35");
        if (num2 == null) {
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean m7840(String str, boolean z) {
        WebsiteSettingsInfo m4679;
        if (z && (m4679 = d43.m4679(str, true)) != null) {
            if (m4679.getBlockImages() == 1) {
                return true;
            }
            if (m4679.getBlockImages() == 0) {
                return false;
            }
        }
        return this.f11218;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean m7841() {
        return this.f11220;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final du2 m7842(Context context, int i2) {
        String str;
        try {
            str = m7843(i2, null);
        } catch (Throwable unused) {
            str = null;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (str.contains("`~>")) {
                str = str.split("\\Q`~>\\E")[0];
            }
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            return new du2(d43.m4429(packageManager.getApplicationLabel(applicationInfo)), str, d43.m4446(context, packageManager, applicationInfo));
        } catch (Throwable unused2) {
            return new du2(null, str, null);
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final String m7843(int i2, String str) {
        if (str == null) {
            str = "";
        }
        if (i2 == 3 || str.startsWith("audio/")) {
            return this.f10927;
        }
        if (i2 == 4 || str.startsWith("video/")) {
            return this.f11273;
        }
        if (i2 == 5 || str.startsWith("image/")) {
            return this.f10995;
        }
        if (i2 == 96 || str.equals("application/vnd.android.package-archive")) {
            return this.f10957;
        }
        if (i2 == 97 || str.equals("application/zip") || str.equals("application/x-gzip") || str.equals("application/x-tar") || str.equals("application/x-rar-compressed") || str.equals("application/x-7z-compressed")) {
            return this.f10955;
        }
        if (i2 == 98 || i2 == 9 || str.startsWith("text/")) {
            return this.f11277;
        }
        if (i2 == 99 || str.startsWith("folder/")) {
            return this.f11264;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7844(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_8");
        if (num2 == null) {
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m7845(String str, boolean z, AtomicBoolean atomicBoolean) {
        WebsiteSettingsInfo m4679;
        int captureResources;
        if (!z || (m4679 = d43.m4679(str, true)) == null || ((captureResources = m4679.getCaptureResources()) != 0 && captureResources != 1)) {
            return this.f11220;
        }
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        return captureResources == 1;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String m7846(String str) {
        CharSequence concat;
        String m7897 = m7897();
        if (TextUtils.isEmpty(m7897)) {
            return "";
        }
        String m4642 = d43.m4642(d43.f4112, true);
        if (TextUtils.isEmpty(m4642) || !d43.m4647(m7897, m4642)) {
            String m46422 = d43.m4642(d43.f4112, false);
            concat = (TextUtils.isEmpty(m46422) || !d43.m4647(m7897, m46422)) ? TextUtils.concat(m7897, "/", ".adblocker_1dm", "/", str, ".zip") : TextUtils.concat(m7897.replaceFirst(m46422, "{{external}}"), "/", ".adblocker_1dm", "/", str, ".zip");
        } else {
            concat = TextUtils.concat(m7897.replaceFirst(m4642, "{{internal}}"), "/", ".adblocker_1dm", "/", str, ".zip");
        }
        return concat.toString();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final AdblockerSettingsInfo m7847() {
        if (this.f11361 == null) {
            if (TextUtils.isEmpty(this.f11357)) {
                AdblockerSettingsInfo adblockerSettingsInfo = new AdblockerSettingsInfo();
                this.f11361 = adblockerSettingsInfo;
                adblockerSettingsInfo.setCacheIFrameUrls(this.f11354);
                this.f11361.setUseHostEntriesToBlockWebsites(this.f11355);
                if (this.f11259 > 0) {
                    this.f11361.setEnableAutoUpdate(true);
                    this.f11361.setFilterAutoUpdateIntervalInDays(this.f11259);
                }
            } else {
                p7 m8078 = p7.m8078();
                this.f11361 = (AdblockerSettingsInfo) ((y92) m8078.f11545).m10087(AdblockerSettingsInfo.class, this.f11357);
            }
        }
        return this.f11361;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m7848() {
        return this.f11217;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7849(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_37");
        if (num2 == null) {
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final CharSequence m7850(Activity activity, String str, String str2, String str3, String str4) {
        CharSequence m4327;
        LinkedHashSet<String> linkedHashSet;
        CharSequence m43272;
        if (this.f11243) {
            return activity.getString(R.string.state_disabled);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) ": ");
        LinkedHashSet<String> linkedHashSet2 = this.f11244;
        if (linkedHashSet2 == null || linkedHashSet2.size() <= 0) {
            m4327 = d43.m4327("N/A");
        } else {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (String str5 : linkedHashSet2) {
                if (str5.startsWith("!")) {
                    if (sb2.length() > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(str5.substring(1));
                } else {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(str5);
                }
            }
            if (sb2.length() != 0) {
                spannableStringBuilder.append((CharSequence) "\n    ").append((CharSequence) str3).append((CharSequence) ": ").append(sb2.length() > 0 ? d43.m4327(sb2) : d43.m4327("N/A"));
                spannableStringBuilder.append((CharSequence) "\n    ").append((CharSequence) str4).append((CharSequence) ": ").append(sb.length() > 0 ? d43.m4327(sb) : d43.m4327("N/A"));
                spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) str2).append((CharSequence) ": ");
                linkedHashSet = this.f11245;
                if (linkedHashSet != null || linkedHashSet.size() <= 0) {
                    m43272 = d43.m4327("N/A");
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder();
                    for (String str6 : linkedHashSet) {
                        if (str6.startsWith("!")) {
                            if (sb4.length() > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(str6.substring(1));
                        } else {
                            if (sb3.length() > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(str6);
                        }
                    }
                    if (sb4.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n    ").append((CharSequence) str3).append((CharSequence) ": ").append(sb4.length() > 0 ? d43.m4327(sb4) : d43.m4327("N/A"));
                        spannableStringBuilder.append((CharSequence) "\n    ").append((CharSequence) str4).append((CharSequence) ": ").append(sb3.length() > 0 ? d43.m4327(sb3) : d43.m4327("N/A"));
                        return spannableStringBuilder;
                    }
                    m43272 = d43.m4327(sb3);
                }
                spannableStringBuilder.append(m43272);
                return spannableStringBuilder;
            }
            m4327 = d43.m4327(sb);
        }
        spannableStringBuilder.append(m4327);
        spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) str2).append((CharSequence) ": ");
        linkedHashSet = this.f11245;
        if (linkedHashSet != null) {
        }
        m43272 = d43.m4327("N/A");
        spannableStringBuilder.append(m43272);
        return spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7851(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_36");
        if (num2 == null) {
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m7852(String str) {
        HashSet hashSet;
        try {
            if (!d43.m4749(str) && (hashSet = this.f11014) != null && hashSet.size() != 0) {
                return this.f11014.contains(str.toUpperCase(Locale.ROOT));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7853(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_34");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7854(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_6");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7855(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_7");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7856(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_4");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7857(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_30");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7858(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_14");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7859(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_24");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7860(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_5");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7861(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            if (num2 == null) {
                return num2;
            }
            Integer m7856 = m7856(null);
            if (num == null) {
                num = m7856;
            }
            return num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_39");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7862(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_21");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7863(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_17");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7864(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_40");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7865(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_27");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7866(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_33");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7867(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_25");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7868(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_26");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7869(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_38");
        if (num2 == null) {
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final CustomDNSInfo m7870() {
        CustomDNSInfo customDNSInfo;
        try {
            if (this.f10934 == null) {
                if (TextUtils.isEmpty(this.f10936)) {
                    customDNSInfo = CustomDNSInfo.getDefault();
                } else {
                    p7 m8078 = p7.m8078();
                    customDNSInfo = (CustomDNSInfo) ((y92) m8078.f11545).m10087(CustomDNSInfo.class, this.f10936);
                }
                this.f10934 = customDNSInfo;
            }
        } catch (Throwable unused) {
        }
        return this.f10934;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7871(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_15");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7872(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_1");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7873(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            if (num2 == null) {
                return num2;
            }
            Integer m7872 = m7872(null);
            if (m7872 == null || !d43.m4712(m7872.intValue(), true)) {
                return num;
            }
            return -1;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_2");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7874(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_18");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7875(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_19");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7876(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_23");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7877(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_22");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7878(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_20");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7879(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_16");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7880(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_12");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7881(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_32");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7882(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_9");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7883(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_29");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7884(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_13");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7885(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_10");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7886(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_31");
        if (num2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m7887(Integer num) {
        Integer num2;
        int i2;
        HashMap hashMap;
        try {
            i2 = this.f11018;
        } catch (Throwable unused) {
        }
        if (i2 != 2) {
            if (i2 == 3) {
                hashMap = this.f11135;
            }
            num2 = null;
            return num2 == null ? num2 : num;
        }
        hashMap = this.f11132;
        num2 = (Integer) hashMap.get("color_11");
        if (num2 == null) {
        }
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public final String m7888(boolean z) {
        if (z && !this.f11093) {
            boolean m4749 = d43.m4749(this.f11082);
            String str = this.f11082;
            if (m4749) {
                return str;
            }
            if (!str.endsWith("/1DMP")) {
                return (d43.m4729() && (this.f11082.equals("/storage/emulated/0") || this.f11082.equals(d43.m4642(d43.f4112, true)))) ? vs1.m9757(new StringBuilder(), this.f11082, "/Download/1DMP") : vs1.m9757(new StringBuilder(), this.f11082, "/1DMP");
            }
        }
        return this.f11082;
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public final String m7889() {
        boolean equals = "E".equals(this.f11390);
        String str = this.f11390;
        return !equals ? d43.m4413(str) : str;
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final boolean m7890(String str, boolean z) {
        WebsiteSettingsInfo m4679;
        if (z && (m4679 = d43.m4679(str, true)) != null) {
            if (m4679.getJavascript() == 1) {
                return true;
            }
            if (m4679.getJavascript() == 0) {
                return false;
            }
        }
        return this.f11211;
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public final String m7891() {
        String str = this.f11010;
        if (TextUtils.isEmpty(str) || "default".equalsIgnoreCase(str)) {
            Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
            if (locale == null) {
                return "";
            }
            if (TextUtils.isEmpty(locale.getCountry())) {
                str = locale.getLanguage();
            } else {
                str = locale.getLanguage() + "-" + locale.getCountry();
            }
        }
        return str.replace('_', '-').toLowerCase(Locale.ROOT);
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final GoogleDriveOAuthTokenInfo m7892() {
        try {
            if (this.f11096 == null && !TextUtils.isEmpty(this.f11372)) {
                p7 m8078 = p7.m8078();
                this.f11096 = (GoogleDriveOAuthTokenInfo) ((y92) m8078.f11545).m10087(GoogleDriveOAuthTokenInfo.class, d43.m4413(this.f11372));
            }
        } catch (Throwable unused) {
        }
        return this.f11096;
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final String m7893() {
        Context context = d43.f4112;
        String m4429 = d43.m4429(this.f10937, this.f11104);
        return HomeTabInfo.ALL_FRAG_POS.equals(m4429) ? d43.m4525(context) : HomeTabInfo.DOWNLOADING_FRAG_POS.equals(m4429) ? d43.m4573(context) : (TextUtils.isEmpty(m4429) || "0".equals(m4429)) ? d43.m4524(context, d43.m4573(context)) : m4429;
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final String m7894(boolean z) {
        int i2 = z ? this.f11397 : this.f11308;
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "https://lens.google.com/uploadbyurl?url=" : "https://tineye.com/search/?url=" : "https://pic.sogou.com/ris?flag=1&drag=0&query=" : "https://saucenao.com/search.php?url=" : "https://yandex.com/images/search?rpt=imageview&url=" : "https://www.bing.com/images/search?view=detailv2&iss=sbi&q=imgurl:";
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public final String m7895() {
        return d43.m4429(this.f11256, "about:home");
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final String m7896(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        "quiz".equalsIgnoreCase(str);
        "game".equalsIgnoreCase(str);
        for (String[] strArr : this.f11051) {
            if (strArr.length > 3 && strArr[2].equalsIgnoreCase(str) && !TextUtils.isEmpty(strArr[3])) {
                return strArr[3];
            }
        }
        for (String[] strArr2 : this.f10977) {
            if (strArr2.length > 3 && strArr2[2].equalsIgnoreCase(str) && !TextUtils.isEmpty(strArr2[3])) {
                return strArr2[3];
            }
        }
        return "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAAAXNSR0IArs4c6QAAAAtJREFUGFdjYAACAAAFAAGq1chRAAAAAElFTkSuQmCC";
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final String m7897() {
        StringBuilder sb;
        if (d43.m4749(this.f11081)) {
            return "";
        }
        if (!this.f11093) {
            String str = "/1DMP";
            if (!this.f11081.endsWith("/1DMP")) {
                if (d43.m4729() && (this.f11081.equals("/storage/emulated/0") || this.f11081.equals(d43.m4642(d43.f4112, true)))) {
                    sb = new StringBuilder();
                    str = "/Download/1DMP";
                } else {
                    sb = new StringBuilder();
                }
                return vs1.m9757(sb, this.f11081, str);
            }
        }
        return this.f11081;
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final boolean m7898(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getDoNotTrack() == 1) {
                return true;
            }
            if (m4679.getDoNotTrack() == 0) {
                return false;
            }
        }
        return this.f11263;
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final int m7899() {
        return this.f11065;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final String m7900() {
        boolean z = this.f11093;
        String str = this.f11085;
        if (z) {
            return str;
        }
        boolean m4749 = d43.m4749(str);
        String str2 = this.f11085;
        if (m4749) {
            return str2;
        }
        boolean endsWith = str2.endsWith("/1DMP");
        String str3 = this.f11085;
        return endsWith ? str3 : vs1.m9737(str3, "/1DMP");
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final GoogleDriveOAuthTokenInfo m7901() {
        try {
            if (this.f11360 == null && !TextUtils.isEmpty(this.f11099)) {
                p7 m8078 = p7.m8078();
                this.f11360 = (GoogleDriveOAuthTokenInfo) ((y92) m8078.f11545).m10087(GoogleDriveOAuthTokenInfo.class, d43.m4413(this.f11099));
            }
        } catch (Throwable unused) {
        }
        return this.f11360;
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final String[] m7902() {
        String[] strArr = this.f11159;
        if (strArr != null) {
            return strArr;
        }
        String[] strArr2 = this.f11143;
        String[] strArr3 = this.f11144;
        if (strArr2 == null) {
            this.f11159 = strArr3;
            return strArr3;
        }
        if (strArr3 == null) {
            this.f11159 = strArr2;
            return strArr2;
        }
        int length = strArr2.length;
        int length2 = strArr3.length;
        String[] strArr4 = new String[length + length2];
        System.arraycopy(strArr2, 0, strArr4, 0, length);
        System.arraycopy(strArr3, 0, strArr4, length, length2);
        this.f11159 = strArr4;
        return strArr4;
    }

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public final int m7903() {
        return this.f11066;
    }

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public final int m7904() {
        int i2 = this.f11056;
        if (i2 <= 0) {
            return 60000;
        }
        return i2;
    }

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public final String m7905(Context context, int i2) {
        return i2 == 1 ? d43.m4525(context) : i2 == 2 ? d43.m4573(context) : i2 == 3 ? this.f11091 : "";
    }

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public final int m7906(String str) {
        int useragent;
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        return (m4679 == null || (useragent = m4679.getUseragent()) == -1) ? this.f11227 : useragent + 1;
    }

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public final LinkedHashSet m7907() {
        if (this.f11214 == null) {
            this.f11214 = new ko();
            try {
                if (!TextUtils.isEmpty(this.f10940)) {
                    for (String str : this.f10940.split(",")) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f11214.add(str);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return this.f11214;
    }

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public final boolean m7908() {
        return this.f11258;
    }

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public final int m7909(boolean z) {
        return z ? this.f11307 : this.f11282;
    }

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public final int m7910(boolean z) {
        int i2 = z ? this.f11393 : this.f11204;
        if (i2 == 2) {
            return 1;
        }
        return i2;
    }

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public final SnifferFilterInfo m7911() {
        SnifferFilterInfo snifferFilterInfo = this.f11300;
        if (snifferFilterInfo == null) {
            if (TextUtils.isEmpty(this.f11301)) {
                snifferFilterInfo = null;
            } else {
                p7 m8078 = p7.m8078();
                snifferFilterInfo = (SnifferFilterInfo) ((y92) m8078.f11545).m10087(SnifferFilterInfo.class, this.f11301);
            }
            this.f11300 = snifferFilterInfo;
        }
        return snifferFilterInfo;
    }

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public final int m7912() {
        int i2 = this.f11229;
        if (i2 == 0) {
            return m31.DEFAULT_DRAG_ANIMATION_DURATION;
        }
        if (i2 == 1) {
            return 150;
        }
        if (i2 == 2) {
            return me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor;
        }
        if (i2 == 3) {
            return 100;
        }
        if (i2 == 4) {
            return 75;
        }
        if (i2 == 5) {
            return 50;
        }
        return i2;
    }

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public final String m7913(boolean z) {
        return d43.m4429(z ? this.f11394 : this.f11232, "https://www.google.com/search?client=ddg_android&ie=UTF-8&oe=UTF-8&q=");
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public final int m7914() {
        int i2;
        int i3 = this.f11121;
        if (i3 <= 0) {
            return i3;
        }
        int i4 = 1;
        if (this.f11148) {
            i2 = this.f11122;
        } else {
            ArrayList arrayList = this.f11129;
            int i5 = 0;
            if (arrayList != null) {
                if (arrayList.contains(0)) {
                    i2 = this.f11122;
                    i5 = 1;
                } else {
                    i2 = 0;
                }
                if (this.f11129.contains(1) || this.f11129.contains(2) || this.f11129.contains(3)) {
                    i2 += this.f11122;
                    i4 = i5 + 1;
                } else {
                    i4 = i5;
                }
            } else {
                i2 = 0;
                i4 = 0;
            }
        }
        return Math.max((i4 << 3) + i2, this.f11121);
    }

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public final int m7915(String str) {
        int popupHandling;
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        return (m4679 == null || (popupHandling = m4679.getPopupHandling()) == -1) ? this.f11133 : popupHandling;
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public final Set m7916() {
        List list = f10926;
        if (this.f11233 == null) {
            this.f11233 = new ko();
            try {
                if (TextUtils.isEmpty(this.f11157)) {
                    this.f11233.addAll(list);
                } else {
                    for (String str : this.f11157.split(",")) {
                        String trim = str.trim();
                        boolean startsWith = trim.startsWith("!");
                        if (startsWith) {
                            trim = trim.substring(1).trim();
                        }
                        if (!startsWith && !TextUtils.isEmpty(trim)) {
                            this.f11233.add(trim);
                        }
                    }
                }
            } catch (Throwable unused) {
                this.f11233.clear();
                this.f11233.addAll(list);
            }
        }
        return this.f11233;
    }

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public final int m7917() {
        int i2 = this.f11124;
        int i3 = i2 == 2 ? 16 : i2 == 1 ? 80 : 48;
        int i4 = this.f11123;
        if (i4 == 2) {
            return i3 | 1;
        }
        return i3 | (i4 == 1 ? 8388613 : 8388611);
    }

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public final boolean m7918(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getSaveData() == 1) {
                return true;
            }
            if (m4679.getSaveData() == 0) {
                return false;
            }
        }
        return this.f11262;
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public final int m7919() {
        return this.f11026;
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public final Set m7920() {
        if (this.f11257 == null) {
            this.f11257 = new TreeSet(new k1(9));
            try {
                if (!TextUtils.isEmpty(this.f11195)) {
                    for (String str : this.f11195.split(",")) {
                        String trim = str.trim();
                        if (!TextUtils.isEmpty(trim)) {
                            this.f11257.add(trim);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return this.f11257;
    }

    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    public final boolean m7921() {
        int i2 = this.f11018;
        return i2 == 1 || i2 == 3;
    }

    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    public final boolean m7922() {
        return this.f11094;
    }

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public final boolean m7923() {
        int i2 = this.f11018;
        return i2 == 2 || i2 == 3;
    }

    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    public final boolean m7924() {
        return this.f11113;
    }

    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    public final boolean m7925() {
        return (d43.m4749(this.f11085) || d43.m4749(this.f11082) || this.f11093) ? false : true;
    }

    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    public final boolean m7926(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getDisableAutomaticSubtitleCaptureInBrowser() == 1) {
                return true;
            }
            if (m4679.getDisableAutomaticSubtitleCaptureInBrowser() == 0) {
                return false;
            }
        }
        return this.f11050;
    }

    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    public final boolean m7927(boolean z) {
        int i2;
        return (z || this.f11070) && ((i2 = this.f11069) == 1 || i2 == 2 || i2 == 3) && this.f11141;
    }

    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    public final void m7928(Context context) {
        int i2;
        LinkedHashSet linkedHashSet;
        int i3;
        String[] split;
        boolean z = false;
        this.f11078.set(false);
        ArrayList m7606 = d43.m4566(context).m7606();
        HashMap hashMap = new HashMap(m7606.size());
        Iterator it = m7606.iterator();
        while (it.hasNext()) {
            ot2 ot2Var = (ot2) it.next();
            try {
                hashMap.put(ot2Var.f10878, ot2Var.f10876);
            } catch (Throwable unused) {
            }
        }
        zf zfVar = new zf(hashMap);
        m7977(zfVar);
        m7978(context, zfVar);
        this.f11010 = zfVar.m10358("idm_pref_language", "en");
        this.f11008 = zfVar.m10359("idm_pref_smart_download", false);
        this.f11009 = zfVar.m10359("idm_pref_smart_download_all", false);
        this.f11015 = zfVar.m10359("idm_pref_auto_open_webpage_browser", false);
        this.f11011 = zfVar.m10359("idm_pref_skip_editor", false);
        this.f11013 = zfVar.m10359("skip_editor_auto_start", true);
        this.f11004 = zfVar.m10359("idm_pref_disable_cataloguing", false);
        this.f11005 = zfVar.m10359("capture_page_title", true);
        this.f11081 = zfVar.m10357("download_folder_new");
        this.f11093 = zfVar.m10359("download_folder_strict", false);
        this.f11082 = zfVar.m10358("internal_card_path", d43.m4642(context, true));
        this.f11085 = zfVar.m10358("external_card_path", d43.m4642(context, false));
        this.f11001 = zfVar.m10359("idm_pref_wifi", this.f11001);
        this.f11002 = zfVar.m10355(0, "idm_pref_customize_progress_bar");
        zfVar.m10359("idm_pref_show_file_types_filter", true);
        zfVar.m10359("idm_pref_show_time_filter", false);
        this.f11007 = zfVar.m10359("idm_pref_show_multi_part", true);
        this.f11006 = zfVar.m10359("idm_pref_vibrate_options", false);
        this.f10997 = d43.m4247(zfVar.m10357("idm_pref_vibrate_start"), 0L) * 10;
        this.f10999 = d43.m4247(zfVar.m10358("idm_pref_vibrate_error", "30"), 0L) * 10;
        this.f11044 = d43.m4247(zfVar.m10358("idm_pref_vibrate_complete", "20"), 0L) * 10;
        this.f11045 = d43.m4247(zfVar.m10358("idm_pref_vibrate_complete_all", "20"), 0L) * 10;
        this.f10952 = zfVar.m10359("idm_pref_sound_options", false);
        this.f11036 = zfVar.m10357("idm_pref_sound_ringtone_start");
        this.f11034 = zfVar.m10358("idm_pref_sound_ringtone_error", "content://settings/system/notification_sound");
        this.f11035 = zfVar.m10358("idm_pref_sound_ringtone_complete", "content://settings/system/notification_sound");
        this.f11041 = zfVar.m10358("idm_pref_sound_ringtone_complete_all", "content://settings/system/notification_sound");
        boolean m10359 = zfVar.m10359("idm_pref_notifications", true);
        this.f11043 = m10359;
        this.f11039 = m10359 && zfVar.m10359("idm_pref_clear_notifications", false);
        this.f11030 = zfVar.m10359("idm_pref_disable_toast_download_added_started", false);
        this.f11031 = this.f11043 && zfVar.m10359("idm_pref_combine_notifications", false);
        this.f11038 = this.f11043 && zfVar.m10359("idm_pref_show_progressbar_notification", true);
        this.O = this.f11043 && zfVar.m10359("idm_pref_show_action_buttons_notification", this.O);
        this.f11027 = this.f11031 && zfVar.m10359("idm_pref_combine_notifications_show_detailed", true);
        this.f11029 = this.f11031 && zfVar.m10359("idm_pref_show_filename_in_title", this.f11029);
        this.f11032 = zfVar.m10359("idm_pref_show_toast_error", false);
        this.f11033 = zfVar.m10359("idm_pref_show_toast_complete", false);
        this.f11133 = zfVar.m10355(2, "popup_handling");
        this.f11136 = zfVar.m10359("allow_new_window", true);
        this.f11137 = zfVar.m10359("idm_pref_fetch_metadata", true);
        this.f11127 = zfVar.m10359("idm_pref_display_peerinfo", false);
        this.f11128 = zfVar.m10359("idm_pref_add_tracker_auto", false);
        this.f11024 = zfVar.m10359("idm_pref_retry", true);
        this.f11026 = d43.m4499(0, zfVar.m10358("idm_pref_retry_count", "999999"));
        this.f11022 = d43.m4499(0, zfVar.m10358("idm_pref_retry_interval", HomeTabInfo.UNFINISHED_FRAG_POS)) * 1000;
        this.f11070 = zfVar.m10359("idm_pref_proxy", false);
        this.f11069 = d43.m4499(0, zfVar.m10358("idm_pref_proxy_type", "0"));
        this.f11062 = zfVar.m10357("idm_pref_proxy_host");
        this.f11064 = d43.m4499(0, zfVar.m10358("idm_pref_proxy_port", "0"));
        this.f11061 = zfVar.m10357("idm_pref_proxy_user");
        this.f11068 = d43.m4413(zfVar.m10357("idm_pref_proxy_pass"));
        this.f11065 = zfVar.m10355(2, "idm_pref_download_count") + 1;
        this.f11066 = zfVar.m10355(7, "idm_pref_download_part") + 1;
        this.f11160 = zfVar.m10355(0, "idm_pref_battery_limit");
        this.f11158 = zfVar.m10355(-1, "browser_es_t_count");
        this.f10950 = zfVar.m10359("bookmark_show_folders_first", false);
        this.f11252 = zfVar.m10359("cas_shown", false);
        this.f11179 = zfVar.m10359("cdbs_shown", false);
        this.f11180 = zfVar.m10359("usd_shown", false);
        this.f11177 = zfVar.m10359("us_auto_update", true);
        this.f11178 = zfVar.m10354(-1L, "us_update_last_run");
        this.f11174 = zfVar.m10358("dropbox_credential_json", null);
        this.f11175 = zfVar.m10358("custom_rest_server_config", null);
        this.f10951 = zfVar.m10358("local_backup_path", null);
        this.f11169 = zfVar.m10357("backup_schedule_config");
        this.f11167 = zfVar.m10358("start_page_shortcuts", null);
        this.f11168 = zfVar.m10358("start_page_settings", null);
        this.f11172 = zfVar.m10359("use_simple_start_page", this.f11172);
        this.f11173 = d43.m4247(zfVar.m10358("last_backup_timestamp", "0"), 0L);
        this.f11170 = zfVar.m10357("last_backup_provider");
        zfVar.m10357("last_backup_error");
        this.f11171 = d43.m4413(zfVar.m10358("backup_password", null));
        this.f11163 = zfVar.m10359("backup_data_categories_expanded", this.f11163);
        this.f11164 = zfVar.m10359("cabs_shown_n", false);
        this.f11161 = zfVar.m10359("abau_shown", false);
        this.f11162 = zfVar.m10359("csmss_shown", false);
        if (zfVar.m10356("idmp_app_version") || zfVar.m10356("init_app_tut")) {
            this.f11165 = zfVar.m10359("init_app_tut", false);
        } else {
            this.f11165 = true;
            d43.m4566(context).m7591("init_app_tut", true);
        }
        this.f11166 = zfVar.m10359("idm_convert_ts_files_ffmpeg", true);
        this.f11057 = zfVar.m10359("idm_pref_speed_limiter", false);
        this.f11055 = zfVar.m10359("idm_pref_speed_limiter_cascade", false);
        this.f11056 = d43.m4499(60, zfVar.m10358("idm_pref_timeout", "60")) * 1000;
        this.f11086 = d43.m4617(this.f11057 ? zfVar.m10355(100, "idm_pref_speed_limit") : 100, false);
        this.f11083 = d43.m4617(this.f11057 ? zfVar.m10355(100, "idm_pref_up_speed_limit") : 100, true);
        this.f11059 = zfVar.m10359("idm_pref_wifi_lock", this.f11059);
        this.f11060 = zfVar.m10359("idm_pref_wake_lock", this.f11060);
        this.f11058 = zfVar.m10359("idm_pref_advance_download_method", zfVar.m10359("srv_adm", true));
        this.f11052 = zfVar.m10356("idm_pref_advance_download_method");
        this.f11053 = zfVar.m10359("idm_pref_use_phone_storage_for_multi_part_files", false);
        this.f11048 = zfVar.m10359("idm_pref_download_subtitles_videos_folder", true);
        this.f11050 = zfVar.m10359("idm_pref_disable_subtitle_capture", false);
        zfVar.m10359("disable_torrent", false);
        this.f11151 = true;
        d43.m4469(false);
        this.f11149 = zfVar.m10359("disable_default_hosts_file", this.f11149);
        this.f11141 = zfVar.m10359("idm_pref_proxy_disable_webrtc", false);
        this.f11094 = zfVar.m10359("idm_pref_create_empty_file", true);
        this.f11152 = zfVar.m10359("idm_pref_auto_restart_non_resumable_links", false);
        this.f11153 = zfVar.m10359("open_new_tabs_background", false);
        this.f11156 = zfVar.m10359("incognito_default", false);
        this.f11155 = zfVar.m10359("ask_new_tabs_open", false);
        this.f11147 = zfVar.m10359("download_link_capture_close_tab", false);
        this.f11146 = zfVar.m10359("idm_pref_show_persistent_notification", false);
        zfVar.m10359("idm_pref_hide_vpn_message", false);
        this.f11095 = true;
        this.f11089 = zfVar.m10359("idm_pref_hide_help_download_list", false);
        this.f11090 = zfVar.m10359("idm_pref_disable_pull_refresh_download_list", false);
        zfVar.m10359("app_rated_play_store", false);
        this.f11150 = true;
        this.f11091 = zfVar.m10357("idm_pref_user_agent");
        this.f11087 = zfVar.m10355(-1, "idm_pref_user_agent_index");
        this.f11142 = zfVar.m10355(-1, "idm_pref_delete_links_after_days");
        this.f11139 = zfVar.m10359("idm_pref_delete_links_after_days_only_finished", true);
        this.f11140 = d43.m4435(zfVar.m10355(-1, "idm_pref_download_progress_height"));
        this.f11145 = zfVar.m10359("idm_pref_disable_animations", false);
        this.f11189 = zfVar.m10359("enable_selection_copy_paste", zfVar.m10359("srv_enable_copy", true));
        this.f11187 = zfVar.m10359("webview_force_zoom", false);
        this.f11192 = zfVar.m10359("show_active_time_eta", true);
        this.f11190 = zfVar.m10359("save_tab_exit_tab_drawer", false);
        this.f11191 = zfVar.m10359("save_tab_exit_tab_drawer_show", true);
        this.f11183 = zfVar.m10359("capture_logcat_on_crash", this.f11183);
        this.f11181 = zfVar.m10359("download_diagnostics", this.f11181);
        this.f11251 = zfVar.m10359("ban_dis", this.f11251);
        this.f11255 = zfVar.m10355(this.f11255, "gb_num_thread");
        d43.m4207(zfVar.m10357("sn_file_ext"), this.f11244);
        d43.m4207(zfVar.m10357("sn_content_type"), this.f11245);
        this.f11243 = zfVar.m10359("disable_custom_sniffing", this.f11243);
        this.f11247 = zfVar.m10357("home_tab_selection");
        this.f11249 = zfVar.m10359("show_missing_files_tab", this.f11249);
        this.f11182 = zfVar.m10355(this.f11182, "add_browser_launcher");
        this.f11185 = zfVar.m10355(this.f11185, "app_icon");
        this.f11186 = zfVar.m10355(this.f11186, "cb_flash");
        this.f11184 = zfVar.m10359("disable_pull_refresh_download_list", this.f11184);
        this.f11215 = zfVar.m10359("play_video_landscape_mode", this.f11215);
        this.f11216 = zfVar.m10359("maintain_pip_aspect_ratio", this.f11216);
        this.f11219 = zfVar.m10359("skip_editor_download_click", this.f11219);
        this.f11220 = zfVar.m10359("capture_audio_video", this.f11220);
        this.f11217 = zfVar.m10359("AdBlockIDM", this.f11217);
        this.f11218 = zfVar.m10359("cb_images", this.f11218);
        this.f11212 = zfVar.m10359("clear_cache_exit", this.f11212);
        this.f11213 = zfVar.m10359("allow_cookies", this.f11213);
        this.f11208 = zfVar.m10355(this.f11208, "webview_dark_mode");
        this.f11209 = zfVar.m10359("fullscreen", this.f11209);
        this.f11207 = zfVar.m10359("fullScreenOption", this.f11207);
        this.f11256 = zfVar.m10358("home", this.f11256);
        this.f11210 = zfVar.m10359("incognito_cookies", this.f11210);
        this.f11211 = zfVar.m10359("cb_javascript", this.f11211);
        this.f11201 = zfVar.m10359("overViewMode", this.f11201);
        this.f11202 = zfVar.m10359("restore_tabs", this.f11202);
        this.f11205 = zfVar.m10359("password", this.f11205);
        this.f11206 = zfVar.m10359("password_manager_enabled", this.f11206);
        this.f11203 = zfVar.m10359("system_autofill_enabled", this.f11203);
        this.f11204 = zfVar.m10355(this.f11204, "search");
        this.f11232 = zfVar.m10358("searchurl", this.f11232);
        this.f11228 = zfVar.m10359("text_reflow", this.f11228);
        this.f11229 = zfVar.m10355(this.f11229, "text_size");
        this.f11226 = zfVar.m10359("wideViewPort", this.f11226);
        this.f11227 = zfVar.m10355(this.f11227, "agent");
        this.f11231 = zfVar.m10358("userAgentString", this.f11231);
        this.f11230 = zfVar.m10359("clear_history_exit", this.f11230);
        this.f11222 = zfVar.m10359("clear_cookies_exit", this.f11222);
        this.f11225 = zfVar.m10355(this.f11225, "rendering_mode");
        this.f11223 = zfVar.m10359("third_party", this.f11223);
        this.f11224 = zfVar.m10359("cb_colormode", this.f11224);
        this.f11237 = zfVar.m10355(this.f11237, "url_contents");
        this.f11238 = zfVar.m10359("invertColors", m7921());
        this.f11234 = zfVar.m10355(this.f11234, "readingTextSize");
        this.f11235 = zfVar.m10355(this.f11235, "readingTextColor");
        this.f11242 = zfVar.m10358("text_encoding", this.f11242);
        this.f11240 = zfVar.m10355(this.f11240, "drm_protected_video_handling");
        this.f11241 = zfVar.m10359("clear_webstorage_exit", this.f11241);
        this.f11263 = zfVar.m10359("do_not_track", this.f11263);
        this.f11265 = zfVar.m10359("remove_identifying_headers", this.f11265);
        this.f11260 = zfVar.m10359("block_webrtc_leak", this.f11260);
        this.f11262 = zfVar.m10359("save_data", this.f11262);
        this.f11266 = zfVar.m10359("issle", this.f11266);
        this.f11267 = zfVar.m10359("cb_swapdrawers", this.f11267);
        zfVar.m10359("idmp_sale", false);
        this.f11290 = false;
        this.f11291 = zfVar.m10359("idmp_show_icon_diag", this.f11291);
        this.f11287 = zfVar.m10358("safd_key", this.f11287);
        this.f11288 = zfVar.m10359("ref_saved", this.f11288);
        this.f11293 = zfVar.m10357("ref_l");
        String m10358 = zfVar.m10358("grabber_types", "0,1,2,3,4,5,6");
        if (m10358 == null) {
            linkedHashSet = new LinkedHashSet(0);
            i2 = 2;
        } else {
            String[] split2 = m10358.split(",");
            i2 = 2;
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(split2.length);
            Collections.addAll(linkedHashSet2, split2);
            linkedHashSet = linkedHashSet2;
        }
        this.f11292 = linkedHashSet;
        d43.m4207(zfVar.m10357("grabber_custom_types"), this.f11283);
        this.f11285 = zfVar.m10355(0, "br_his_sort");
        this.f11276 = zfVar.m10355(1000, "br_his_limit");
        this.f11278 = zfVar.m10358("tl_name", "");
        this.f11279 = zfVar.m10358("tl_author", "");
        this.f11280 = zfVar.m10358("tl_desc", "");
        this.f11270 = zfVar.m10358("tl_url", "");
        this.f11271 = zfVar.m10358("td_name", "");
        this.f11268 = zfVar.m10358("td_author", "");
        this.f11269 = zfVar.m10358("td_desc", "");
        this.f11274 = zfVar.m10358("td_url", "");
        this.f11275 = zfVar.m10359("show_full_name_progress_bar", this.f11275);
        this.f11272 = zfVar.m10353("tile_action_p");
        this.f11316 = zfVar.m10353("tile_action_s");
        this.f11317 = zfVar.m10353("tile_action_t");
        this.f11313 = zfVar.m10353("tile_action_q");
        this.f11315 = zfVar.m10359("fab_download_br", this.f11315);
        this.f11318 = zfVar.m10359("toolbar_download_br", true);
        this.f11319 = zfVar.m10359("fab_switch_idm", this.f11319);
        this.f11310 = zfVar.m10359("skip_editor_row_click", this.f11310);
        this.f11312 = d43.m4557(zfVar.m10357("br_cd_sel_n"), new Integer[]{1, Integer.valueOf(i2), 4});
        this.f11308 = zfVar.m10355(this.f11308, "rv_img_srch");
        this.f11304 = zfVar.m10355(this.f11304, "back_button_press");
        this.f11303 = zfVar.m10355(this.f11303, "back_button_long_press");
        this.f11305 = zfVar.m10355(this.f11305, "idm_pref_dvlc");
        this.f11296 = zfVar.m10359("folder_view_default", this.f11296);
        this.f11294 = zfVar.m10355(this.f11294, "folder_picker_sort_id");
        this.f11295 = zfVar.m10355(this.f11295, "file_picker_sort_id");
        this.f11297 = zfVar.m10359("cb_req_desktop_persist", this.f11297);
        this.f11299 = zfVar.m10359("req_desktop_mode", this.f11299);
        this.f11342 = zfVar.m10359("n_g_o_r_tb", this.f11342);
        this.f11340 = Math.min(Math.max(zfVar.m10355(this.f11340, "n_g_o_r_dp"), 0), m31.DEFAULT_DRAG_ANIMATION_DURATION);
        this.f11341 = zfVar.m10359("n_g_o_l_tb", this.f11341);
        this.f11344 = Math.min(Math.max(zfVar.m10355(this.f11344, "n_g_o_l_dp"), 0), m31.DEFAULT_DRAG_ANIMATION_DURATION);
        this.f11345 = zfVar.m10359("show_tab_closed", this.f11345);
        this.f11343 = Math.max(d43.m4499(this.f11343, zfVar.m10358("tab_closed_snackbar_duration_ms", String.valueOf(this.f11343))), 1000);
        this.f11337 = zfVar.m10359("fab_switch_idm_left_side", this.f11337);
        this.f11338 = zfVar.m10359("idm_pref_show_browser_fab", this.f11338);
        this.f11333 = zfVar.m10359("idm_pref_swap_fabs_home", this.f11333);
        this.f11359 = zfVar.m10359("hsbblpa", this.f11359);
        this.f11335 = zfVar.m10359("dont_sel_url_abc", this.f11335);
        this.f11330 = zfVar.m10355(this.f11330, "bm_item_width");
        this.f11331 = zfVar.m10355(this.f11331, "esabi");
        this.f11322 = zfVar.m10355(this.f11322, "hand_mode_height_percentage");
        this.f11320 = zfVar.m10358("subscriber_id", this.f11320);
        this.f11321 = zfVar.m10359("data_usage_for_entire_device", this.f11321);
        this.f11327 = zfVar.m10359("switch_off_wifi_all_downloads_finish", this.f11327);
        this.f11329 = zfVar.m10359("switch_off_wifi_all_downloads_finish_only", this.f11329);
        this.f11355 = zfVar.m10359("use_hosts_to_block_website", this.f11355);
        this.f11354 = zfVar.m10359("cifurls", this.f11354);
        this.f11347 = zfVar.m10359("exclude_bookmark_search_sug", this.f11347);
        this.f11349 = zfVar.m10359("allow_bookmarklet_search_sug", this.f11349);
        this.f11346 = zfVar.m10359("always_retry_download", this.f11346);
        this.f11353 = zfVar.m10357("sc_menu_strip");
        this.f11350 = zfVar.m10357("add_bar_shortcuts");
        this.f11351 = zfVar.m10359("bottom_address_bar", this.f11351);
        this.f11248 = zfVar.m10355(this.f11248, "idm_pref_adfa");
        this.f11369 = !zfVar.m10356("idm_pref_adfa");
        this.f11367 = zfVar.m10359("enable_lr_ges_ab_sw_tabs", this.f11367);
        this.f11368 = zfVar.m10359("enable_secure_incognito_mode", this.f11368);
        this.f11371 = zfVar.m10359("hide_dn_lock_sc", this.f11371);
        this.f11370 = zfVar.m10355(this.f11370, "idmp_app_version");
        try {
            String m103582 = zfVar.m10358("suggestions_choice", "SUGGESTION_GOOGLE");
            if (TextUtils.isEmpty(m103582)) {
                this.f11282 = 8;
            } else {
                this.f11282 = f30.m5283(m103582);
            }
        } catch (IllegalArgumentException unused2) {
            this.f11282 = 8;
        }
        try {
            String m103583 = zfVar.m10358("suggestions_choice_inc", "SUGGESTION_GOOGLE");
            if (TextUtils.isEmpty(m103583)) {
                this.f11307 = 8;
            } else {
                this.f11307 = f30.m5283(m103583);
            }
        } catch (IllegalArgumentException unused3) {
            this.f11307 = 8;
        }
        this.f11258 = zfVar.m10359("useProxy", this.f11258);
        this.f11253 = zfVar.m10359("checkForTor", this.f11253);
        this.f11250 = zfVar.m10359("checkForI2P", this.f11250);
        try {
            HashSet hashSet = this.f11014;
            if (hashSet == null) {
                this.f11014 = new HashSet();
            } else {
                hashSet.clear();
            }
            String m10357 = zfVar.m10357("idm_pref_smart_download_exclude_extensions");
            if (!d43.m4749(m10357) && (split = m10357.split("\\t|,|;|\\r|\\n|\\s")) != null && split.length > 0) {
                for (String str : split) {
                    String upperCase = d43.m4251(str.trim(), ".").trim().toUpperCase(Locale.ROOT);
                    if (!d43.m4749(upperCase)) {
                        this.f11014.add(upperCase);
                    }
                }
            }
        } catch (Throwable unused4) {
        }
        this.f11080 = zfVar.m10359("sequential_download", false);
        this.f11075 = zfVar.m10359("seed_finished_torrent", false);
        this.f11077 = zfVar.m10359("use_random_port", true);
        this.f11118 = d43.m4499(0, zfVar.m10358("custom_port_number", "0"));
        this.f11115 = zfVar.m10359("validate_https_trackers", false);
        this.f11114 = zfVar.m10359("enable_dht", true);
        this.f11112 = zfVar.m10359("enable_lsd", true);
        this.f11113 = zfVar.m10359("enable_pex", true);
        this.f11117 = zfVar.m10359("enable_utp", false);
        this.f11116 = zfVar.m10359("enable_upnp", true);
        this.f11108 = zfVar.m10359("enable_nat_pmp", true);
        this.f11107 = zfVar.m10359("torrent_disk_thread", true);
        this.f11111 = d43.m4499(4194304, zfVar.m10357("torrent_hash_piece_size"));
        this.f11109 = d43.m4499(1048576, zfVar.m10357("torrent_merge_buffer_size"));
        this.f11110 = d43.m4499(0, zfVar.m10358("encrypt_incoming_connection", "0"));
        this.f11098 = d43.m4499(0, zfVar.m10358("encrypt_outgoing_connection", "0"));
        this.f11100 = d43.m4499(0, zfVar.m10358("encrypt_level_connection", "0"));
        this.f11105 = d43.m4499(500, zfVar.m10357("max_connection"));
        this.f11106 = d43.m4499(500, zfVar.m10357("max_peers"));
        this.f11102 = zfVar.m10359("enable_ip_filtering", false);
        this.f11103 = zfVar.m10357("ip_filter_path");
        this.f11134 = zfVar.m10357("prev_ip_filter_path");
        this.f11259 = d43.m4499(0, zfVar.m10358("hosts_auto_download_period", "0"));
        this.f11196 = zfVar.m10358("idm_tg_link", "https://t.me/android_1dm");
        this.f11199 = zfVar.m10358("idm_tg_ws_ts_link", "https://t.me/android_1dm/119814");
        this.f11200 = zfVar.m10358("idm_tg_ab_ts_link", "https://t.me/android_1dm/276731");
        this.f11197 = zfVar.m10359("idm_pref_download_progress_bottom", false);
        this.f11198 = zfVar.m10359("idm_pref_move_files_download_finish", false);
        this.f11194 = zfVar.m10359("idm_pref_move_files_download_finish_non_torrent", true);
        this.f11193 = zfVar.m10359("idm_pref_move_files_download_finish_torrent", true);
        this.f11188 = zfVar.m10357("idm_pref_move_files_download_finish_path");
        this.f11254 = zfVar.m10359("idm_pref_schedule_new_links", this.f11254);
        this.f11246 = zfVar.m10359("crcd", this.f11246);
        String m103584 = zfVar.m10358("default_trackers", null);
        if (TextUtils.isEmpty(m103584)) {
            this.f11143 = null;
            i3 = -1;
        } else {
            i3 = -1;
            this.f11143 = m103584.split("(\r?\n|\t)", -1);
        }
        String m103585 = zfVar.m10358("dtfurl", null);
        if (TextUtils.isEmpty(m103585)) {
            this.f11144 = null;
        } else {
            this.f11144 = m103585.split("(\r?\n|\t)", i3);
        }
        try {
            String m103572 = zfVar.m10357("theme_custom_dark_colors");
            HashMap hashMap2 = this.f11135;
            if (hashMap2 == null) {
                this.f11135 = new HashMap();
            } else {
                hashMap2.clear();
            }
            if (!d43.m4749(m103572)) {
                String[] split3 = m103572.split(",");
                if (split3.length > 0) {
                    int length = split3.length;
                    int i4 = 0;
                    while (i4 < length) {
                        String str2 = split3[i4];
                        if (!d43.m4749(str2)) {
                            String[] split4 = str2.split(":");
                            if (split4.length == i2) {
                                try {
                                    this.f11135.put(split4[0], Integer.valueOf(d43.m4248(split4[1])));
                                } catch (Throwable unused5) {
                                }
                            }
                        }
                        i4++;
                        i2 = 2;
                    }
                }
            }
        } catch (Throwable unused6) {
        }
        try {
            String m103573 = zfVar.m10357("theme_custom_light_colors");
            HashMap hashMap3 = this.f11132;
            if (hashMap3 == null) {
                this.f11132 = new HashMap();
            } else {
                hashMap3.clear();
            }
            if (!d43.m4749(m103573)) {
                String[] split5 = m103573.split(",");
                if (split5.length > 0) {
                    for (String str3 : split5) {
                        if (!d43.m4749(str3)) {
                            String[] split6 = str3.split(":");
                            if (split6.length == 2) {
                                try {
                                    this.f11132.put(split6[0], Integer.valueOf(d43.m4248(split6[1])));
                                } catch (Throwable unused7) {
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused8) {
        }
        this.f11301 = zfVar.m10357("sniffer_filter");
        this.f11325 = zfVar.m10357("grabber_filter");
        this.f11357 = zfVar.m10357("abfs");
        this.f11365 = zfVar.m10359("stupm", this.f11365);
        this.f11366 = zfVar.m10359("sctnb", this.f11366);
        this.f11362 = zfVar.m10359("splt", this.f11362);
        this.f11364 = zfVar.m10359("scrn", this.f11364);
        this.f11387 = zfVar.m10355(this.f11387, "bsbm");
        this.f11388 = zfVar.m10359("htsm", this.f11388);
        this.f11042 = zfVar.m10359("hdssmsg", this.f11042);
        this.f11356 = zfVar.m10359("fptswn", this.f11356);
        this.f11046 = zfVar.m10359("acatracker", zfVar.m10359("acatracker_srv", this.f11046));
        this.f11037 = zfVar.m10359("dsettimeout", this.f11037);
        this.f10930 = zfVar.m10359("sasicf", this.f10930);
        this.f10982 = zfVar.m10358("smbnem", this.f10982);
        this.f11076 = zfVar.m10358("smfsem", this.f11076);
        this.f10979 = zfVar.m10358("vvbnem", this.f10979);
        this.f11067 = zfVar.m10358("vvfsem", this.f11067);
        this.f10980 = zfVar.m10358("dduagt", this.f10980);
        this.f11063 = zfVar.m10358("dduagt3p", this.f11063);
        this.f10938 = zfVar.m10358("bnadnd", this.f10938);
        this.f10978 = zfVar.m10358("fsadnd", this.f10978);
        this.f10992 = zfVar.m10358("gdapik", this.f10992);
        this.f11372 = zfVar.m10358("gdoauthinfo", this.f11372);
        this.f11099 = zfVar.m10358("gdbackupoauthinfo", this.f11099);
        this.f11358 = zfVar.m10358("gdoauthrequ", this.f11358);
        this.f10990 = zfVar.m10358("gdoauthci", this.f10990);
        this.f11363 = zfVar.m10358("gdoauthredu", this.f11363);
        this.f11101 = zfVar.m10358("redditUrl", this.f11101);
        this.f10937 = zfVar.m10358("goauthua", this.f10937);
        this.f10936 = zfVar.m10358("cusdnsi", this.f10936);
        this.f11104 = zfVar.m10358("goauthuas", this.f11104);
        this.f10991 = zfVar.m10359("hcfed", this.f10991);
        this.f10933 = zfVar.m10359("ftchore", this.f10933);
        this.f11348 = zfVar.m10358("dturl", this.f11348);
        this.f11386 = d43.m4429(zfVar.m10357("yjaid"), this.f11386);
        this.f11051 = m7822(zfVar, "faurls", "sqoptu", "quiz", "quiz");
        this.f10977 = m7822(zfVar, "saurls", "sgoptu", "game", "game");
        this.f11054 = zfVar.m10358("faurlshs", this.f11054);
        this.f10976 = zfVar.m10358("saurlshs", this.f10976);
        this.f11390 = zfVar.m10357("mgside");
        this.f11392 = zfVar.m10358("ihpn", this.f11392);
        this.f11389 = zfVar.m10359("wbsbe", this.f11389);
        this.f11381 = zfVar.m10359("webview_debugging_enabled", this.f11381);
        this.f11382 = zfVar.m10359("sptcl", this.f11382);
        this.f11379 = zfVar.m10359("rtbldbab", this.f11379);
        this.f11380 = zfVar.m10355(this.f11380, "tumnoc");
        this.f11385 = zfVar.m10359("uomlpab", this.f11385);
        this.f11383 = zfVar.m10359("ddmpd", this.f11383);
        this.f11384 = zfVar.m10359("etrbtd", this.f11384);
        this.f11375 = zfVar.m10358("wbpsf", this.f11375);
        this.f11376 = zfVar.m10359("eodpus", this.f11376);
        this.f11373 = zfVar.m10359("idm_pref_hide_bo_message", this.f11373);
        this.f11374 = zfVar.m10359("idm_pref_hide_samsung_sleeping_apps", this.f11374);
        this.f11377 = zfVar.m10359("sbscm", this.f11377);
        this.f11378 = zfVar.m10359("ddasetm", this.f11378);
        this.f11395 = zfVar.m10359("ufdfpd", this.f11395);
        this.f11393 = zfVar.m10355(this.f11393, "search_inc");
        this.f11394 = zfVar.m10358("searchurl_inc", this.f11394);
        this.f11397 = zfVar.m10355(this.f11397, "rv_img_srch_inc");
        this.f11396 = zfVar.m10355(this.f11396, "aps_ad_depth");
        this.f11236 = zfVar.m10355(this.f11236, "aps_bf_ad_depth");
        this.f10948 = zfVar.m10355(this.f10948, "aps_fs_ad_depth");
        this.f10947 = zfVar.m10355(this.f10947, "aps_fs_ad_depth_new");
        this.f11239 = zfVar.m10355(this.f11239, "aps_fetch_int_ms");
        this.f10949 = zfVar.m10355(this.f10949, "aps_fetch_int_ms_new");
        this.f11286 = zfVar.m10355(this.f11286, "aps_refresh_int_ms");
        this.f11079 = zfVar.m10355(this.f11079, "bnrims");
        this.f10929 = zfVar.m10359("unamgr", this.f10929);
        this.f10983 = zfVar.m10359("esmamob", this.f10983);
        this.f10931 = zfVar.m10358("trurl", this.f10931);
        this.f10984 = zfVar.m10355(this.f10984, "idm_sort_id");
        this.f11074 = zfVar.m10355(this.f11074, "torrent_files_sort_id");
        this.f11284 = zfVar.m10359("pv_o_a", this.f11284);
        this.f11289 = zfVar.m10355(this.f11289, "a_o_e_app");
        this.f10958 = zfVar.m10359("sdebdl", this.f10958);
        this.f11281 = zfVar.m10359("sdcwtn", this.f11281);
        this.f10959 = m7827(zfVar.m10358("smbpndetc", null));
        this.f11298 = m7827(zfVar.m10358("seactioncond", null));
        this.f11273 = zfVar.m10357("voapn");
        this.f10927 = zfVar.m10357("aoapn");
        this.f10995 = zfVar.m10357("ioapn");
        this.f10957 = zfVar.m10357("apkoapn");
        this.f11277 = zfVar.m10357("toapn");
        this.f10955 = zfVar.m10357("zoapn");
        this.f11264 = zfVar.m10357("foapn");
        this.f10954 = zfVar.m10355(this.f10954, "wbcmara");
        this.f10956 = zfVar.m10355(this.f10956, "wbmpara");
        this.f10998 = zfVar.m10355(this.f10998, "wbloara");
        this.f11311 = zfVar.m10355(this.f11311, "wbcmaraig");
        this.f11309 = zfVar.m10355(this.f11309, "wbmparaig");
        this.f10962 = zfVar.m10355(this.f10962, "wbloaraig");
        this.f10961 = zfVar.m10359("dsidpniso", this.f10961);
        this.f11314 = zfVar.m10359("sdrwiic", this.f11314);
        this.f11000 = zfVar.m10359("ksowiu", this.f11000);
        this.f10963 = zfVar.m10355(this.f10963, "bmhpct");
        this.f11003 = zfVar.m10359("sdusbps", this.f11003);
        this.f11306 = zfVar.m10359("dcmfnongr", this.f11306);
        this.f11302 = zfVar.m10359("sdedio", this.f11302);
        this.f11023 = zfVar.m10359("pdit1dmplus", this.f11023);
        this.f11336 = zfVar.m10359("idm_pref_use_real_okhttp_provider", this.f11336);
        this.f11334 = zfVar.m10355(this.f11334, "ad_consent_choice");
        this.f10968 = zfVar.m10355(this.f10968, "ad_consent_zone");
        this.f11339 = zfVar.m10359("ufnrfsfid", this.f11339);
        this.f11025 = zfVar.m10359("usstdmtf", d43.m4729());
        this.f10970 = zfVar.m10358("ptjeid", this.f10970);
        this.f11028 = zfVar.m10358("tdumpat", this.f11028);
        this.f10969 = zfVar.m10358("vpnprname", this.f10969);
        this.f11020 = zfVar.m10358("ddosctr", this.f11020);
        this.f10966 = zfVar.m10358("ddoscpr", this.f10966);
        this.f11326 = zfVar.m10358("ddoscqps", this.f11326);
        this.f11012 = zfVar.m10358("dcmv", this.f11012);
        this.f11328 = zfVar.m10359("adibh", this.f11328);
        this.f10964 = zfVar.m10359("dstodb", this.f10964);
        this.f10965 = zfVar.m10359("pjstoap", this.f10965);
        this.f11016 = zfVar.m10354(this.f11016, "abf_auto_download_last_run_new");
        this.f11332 = zfVar.m10355(this.f11332, "abfuiui");
        this.f11323 = zfVar.m10359("abfums", this.f11323);
        this.f10975 = zfVar.m10355(this.f10975, "dtamsi");
        this.f10988 = zfVar.m10355(this.f10988, "ussid");
        this.f11088 = zfVar.m10358("ushurl", this.f11088);
        this.f10985 = zfVar.m10358("abhurl", this.f10985);
        this.f10987 = zfVar.m10358("usrdcu", this.f10987);
        this.f10986 = zfVar.m10358("bckcsshu", this.f10986);
        this.f10932 = zfVar.m10358("fbsubu", this.f10932);
        this.f11391 = zfVar.m10358("usrcs", this.f11391);
        this.f10928 = zfVar.m10359("tr_en", this.f10928);
        this.f10935 = zfVar.m10358("tr_tl", this.f10935);
        this.f10939 = zfVar.m10355(this.f10939, "tr_mode");
        this.f10940 = zfVar.m10358("tr_never_langs", this.f10940);
        this.f11157 = zfVar.m10358("overlay_player_actions", this.f11157);
        this.f11176 = zfVar.m10358("overlay_player_selectors", this.f11176);
        this.f11195 = zfVar.m10358("overlay_persist_set", this.f11195);
        this.f10941 = zfVar.m10355(this.f10941, "mpbonmin");
        this.f10942 = zfVar.m10359("media_playback_on_screen_lock", this.f10942);
        this.f10943 = zfVar.m10359("match_video_refresh_rate", this.f10943);
        this.f10944 = zfVar.m10359("enovp", this.f10944);
        this.f10945 = Math.max(zfVar.m10355(this.f10945, "overlay_auto_hide_delay_seconds"), 1);
        m7963(zfVar.m10355(10, "overlay_seek_step_seconds"), false);
        this.f10953 = Math.min(Math.max(zfVar.m10355(this.f10953, "overlay_gesture_top_area_percentage"), 1), 100);
        this.f10960 = m7828(-1, zfVar.m10357("overlay_subtitle_text_color"));
        this.f10967 = m7828(-16777216, zfVar.m10357("overlay_subtitle_background_color"));
        this.f10974 = Math.min(Math.max(zfVar.m10355(this.f10974, "overlay_subtitle_text_size_percentage"), 10), 600);
        this.f10981 = Math.min(Math.max(zfVar.m10355(this.f10981, "overlay_subtitle_bottom_padding_percentage"), 0), 90);
        this.f10989 = m7824(zfVar.m10355(this.f10989, "overlay_subtitle_horizontal_padding_dp"));
        this.f10993 = m7824(zfVar.m10355(this.f10993, "overlay_subtitle_vertical_padding_dp"));
        this.f10994 = m7831(zfVar.m10355(this.f10994, "overlay_toolbar_position_portrait"));
        this.f10996 = m7831(zfVar.m10355(this.f10996, "overlay_toolbar_position_landscape"));
        this.f11021 = zfVar.m10359("overlay_toolbar_single_line_scroll_enabled", this.f11021);
        this.f11047 = zfVar.m10359("acntssm", this.f11047);
        this.f11072 = zfVar.m10359("bcntssm", this.f11072);
        this.f11097 = zfVar.m10359("overlay_toolbar_labels_enabled", this.f11097);
        this.f11119 = zfVar.m10359("overlay_buffering_indicator_enabled", this.f11119);
        this.f11138 = zfVar.m10359("overlay_long_press_seek_enabled", this.f11138);
        this.f10973 = zfVar.m10359("uwtaffsp", this.f10973);
        this.f11049 = zfVar.m10359("arfsdfeasd", this.f11049);
        this.f11040 = zfVar.m10359("mtdfafd", this.f11040);
        String m103586 = zfVar.m10358("sspkgn", this.f10971);
        this.f10971 = m103586;
        if (!TextUtils.isEmpty(m103586)) {
            try {
                if (d43.m4374(context, this.f11287)) {
                    z = "in".equalsIgnoreCase(d43.m4521(context));
                }
            } catch (Throwable unused9) {
            }
            if (!z || d43.m4655(context, this.f10971)) {
                this.f10971 = null;
            }
        }
        this.f11352 = zfVar.m10359("bncce", this.f11352);
        this.f10972 = zfVar.m10358("dbfsns", this.f10972);
        this.f11233 = null;
        this.f11257 = null;
        this.f11214 = null;
        this.f11073 = m7929();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i.j01, java.lang.Object] */
    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public final j01 m7929() {
        int i2 = this.f11069;
        if (i2 == 1) {
            return new j01(Proxy.Type.HTTP, 4, this.f11062, this.f11064, this.f11061, this.f11068);
        }
        if (i2 == 2) {
            return new j01(Proxy.Type.SOCKS, 2, this.f11062, this.f11064, this.f11061, this.f11068);
        }
        if (i2 == 3) {
            return new j01(Proxy.Type.SOCKS, 3, this.f11062, this.f11064, this.f11061, this.f11068);
        }
        ?? obj = new Object();
        obj.f7484 = Proxy.Type.DIRECT;
        obj.f7482 = 1;
        return obj;
    }

    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    public final boolean m7930(int i2) {
        return (!this.f11346 || i2 == 118 || i2 == 119 || i2 == 120 || i2 == 123 || i2 == 132 || i2 == 163 || i2 == 159 || i2 == 149 || i2 == 150 || i2 == 144 || i2 == 151 || i2 == 152 || i2 == 153 || i2 == 154 || i2 == 145 || i2 == 155 || i2 == 156 || i2 == 112 || i2 == 113 || i2 == 106 || i2 == 107 || i2 == 164 || i2 == 165 || i2 == 166 || i2 == 167 || i2 == 168 || i2 == 171) ? false : true;
    }

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public final boolean m7931(String str, boolean z) {
        WebsiteSettingsInfo m4679;
        if (z && (m4679 = d43.m4679(str, true)) != null) {
            if (m4679.getAskOpenTab() == 1) {
                return true;
            }
            if (m4679.getAskOpenTab() == 0) {
                return false;
            }
        }
        return this.f11155;
    }

    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    public final boolean m7932() {
        return this.f11058 && (this.f11052 || d43.m4288(d43.f4112));
    }

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public final List m7933() {
        ArrayList arrayList = this.f11092;
        if (arrayList == null || arrayList.isEmpty()) {
            if (this.f11092 == null) {
                this.f11092 = new ArrayList();
            }
            if (!TextUtils.isEmpty(this.f11391)) {
                for (String str : this.f11391.split("```", -1)) {
                    String[] split = str.split("~~~");
                    if (split.length >= 2) {
                        String trim = split[0].trim();
                        String trim2 = split[1].trim();
                        if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                            this.f11092.add(new yx2(trim, trim2));
                        }
                    }
                }
            }
        }
        return this.f11092;
    }

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public final long m7934() {
        if (this.f11006) {
            return this.f10997;
        }
        return 0L;
    }

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public final int m7935(boolean z, boolean z2) {
        int i2;
        int i3 = this.f11087;
        if ((i3 == 3 && d43.m4749(this.f11091)) || (i2 = this.f11087) < 0 || i2 > 3) {
            i3 = 0;
        }
        if (i3 != 0 || !z) {
            return i3;
        }
        String m4429 = d43.m4429(z2 ? this.f11063 : this.f10980);
        if ("mobile".equalsIgnoreCase(m4429)) {
            return 2;
        }
        if ("desktop".equalsIgnoreCase(m4429)) {
            return 1;
        }
        return i3;
    }

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public final String m7936(String str, String str2, boolean z) {
        WebsiteSettingsInfo m4679;
        return (!z || (m4679 = d43.m4679(str, true)) == null || TextUtils.isEmpty(m4679.getUseragentText())) ? d43.m4429(this.f11231, str2) : m4679.getUseragentText();
    }

    /* renamed from: ۦۜۖ, reason: contains not printable characters */
    public final boolean m7937() {
        return this.f11001;
    }

    /* renamed from: ۦۜۘ, reason: contains not printable characters */
    public final boolean m7938() {
        return this.f11060;
    }

    /* renamed from: ۦۜۙ, reason: contains not printable characters */
    public final boolean m7939() {
        return this.f11059;
    }

    /* renamed from: ۦۜۛ, reason: contains not printable characters */
    public final void m7940(int i2, int i3, boolean z, boolean z2) {
        this.f11341 = z;
        this.f11344 = Math.min(Math.max(i2, 0), m31.DEFAULT_DRAG_ANIMATION_DURATION);
        this.f11342 = z2;
        this.f11340 = Math.min(Math.max(i3, 0), m31.DEFAULT_DRAG_ANIMATION_DURATION);
        d43.m4566(d43.f4112).m7591("n_g_o_l_tb", this.f11341);
        d43.m4566(d43.f4112).m7594(this.f11344, "n_g_o_l_dp");
        d43.m4566(d43.f4112).m7591("n_g_o_r_tb", this.f11342);
        d43.m4566(d43.f4112).m7594(this.f11340, "n_g_o_r_dp");
    }

    /* renamed from: ۦۜۜ, reason: contains not printable characters */
    public final void m7941(j01 j01Var) {
        this.f11073 = j01Var;
        d43.m4697();
        d43.m4756();
    }

    /* renamed from: ۦۜ۟, reason: contains not printable characters */
    public final boolean m7942(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getDownloadButtonAtBottom() == 1) {
                return true;
            }
            if (m4679.getDownloadButtonAtBottom() == 0) {
                return false;
            }
        }
        return this.f11315;
    }

    /* renamed from: ۦۜ۠, reason: contains not printable characters */
    public final boolean m7943() {
        return this.f11024;
    }

    /* renamed from: ۦۜۡ, reason: contains not printable characters */
    public final boolean m7944() {
        return this.f11080;
    }

    /* renamed from: ۦۜۢ, reason: contains not printable characters */
    public final boolean m7945(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getWebsiteTitleAsFileName() == 1) {
                return true;
            }
            if (m4679.getWebsiteTitleAsFileName() == 0) {
                return false;
            }
        }
        return this.f11005;
    }

    /* renamed from: ۦۜۤ, reason: contains not printable characters */
    public final boolean m7946(int i2) {
        HashSet hashSet = this.f10959;
        return hashSet == null || hashSet.contains(Integer.valueOf(i2));
    }

    /* renamed from: ۦۜۥ, reason: contains not printable characters */
    public final boolean m7947() {
        return this.f11008;
    }

    /* renamed from: ۦۜۦ, reason: contains not printable characters */
    public final boolean m7948(boolean z) {
        boolean z2 = this.f11198 && !TextUtils.isEmpty(this.f11188);
        if (z) {
            if (!z2 || !this.f11193) {
                return false;
            }
        } else if (!z2 || !this.f11194) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if (r10.getAdditionalResourceSniffing() != 0) goto L31;
     */
    /* renamed from: ۦۜۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7949(String str, String str2, String str3, AtomicBoolean atomicBoolean) {
        int lastIndexOf;
        int lastIndexOf2;
        boolean z = this.f11243;
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getAdditionalResourceSniffing() == 2) {
                LinkedHashSet<String> additionalFileExtensionsInSniffer = m4679.getAdditionalFileExtensionsInSniffer();
                if (additionalFileExtensionsInSniffer != null && !TextUtils.isEmpty(str2) && (lastIndexOf2 = str2.lastIndexOf(46)) != -1) {
                    String lowerCase = str2.substring(lastIndexOf2 + 1).toLowerCase(Locale.ROOT);
                    if (lowerCase.length() > 0) {
                        if (!additionalFileExtensionsInSniffer.contains("!".concat(lowerCase))) {
                            if (additionalFileExtensionsInSniffer.contains(lowerCase)) {
                                return true;
                            }
                        }
                        atomicBoolean.set(true);
                        return false;
                    }
                }
                LinkedHashSet<String> additionalContentTypesInSniffer = m4679.getAdditionalContentTypesInSniffer();
                if (!TextUtils.isEmpty(str3) && additionalContentTypesInSniffer != null) {
                    StringBuilder sb = new StringBuilder("!");
                    Locale locale = Locale.ROOT;
                    sb.append(str3.toLowerCase(locale));
                    if (!additionalContentTypesInSniffer.contains(sb.toString())) {
                        if (additionalContentTypesInSniffer.contains(str3.toLowerCase(locale))) {
                            return true;
                        }
                    }
                    atomicBoolean.set(true);
                    return false;
                }
            } else if (m4679.getAdditionalResourceSniffing() == 1) {
                z = false;
            }
        }
        if (!z) {
            if (!TextUtils.isEmpty(str2) && (lastIndexOf = str2.lastIndexOf(46)) != -1) {
                String lowerCase2 = str2.substring(lastIndexOf + 1).toLowerCase(Locale.ROOT);
                if (lowerCase2.length() > 0) {
                    String concat = "!".concat(lowerCase2);
                    LinkedHashSet linkedHashSet = this.f11244;
                    if (!linkedHashSet.contains(concat)) {
                        if (linkedHashSet.contains(lowerCase2)) {
                            return true;
                        }
                    }
                    atomicBoolean.set(true);
                }
            }
            if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb2 = new StringBuilder("!");
                Locale locale2 = Locale.ROOT;
                sb2.append(str3.toLowerCase(locale2));
                String sb3 = sb2.toString();
                LinkedHashSet linkedHashSet2 = this.f11245;
                if (!linkedHashSet2.contains(sb3)) {
                    if (linkedHashSet2.contains(str3.toLowerCase(locale2))) {
                        return true;
                    }
                }
                atomicBoolean.set(true);
            }
        }
        return false;
    }

    /* renamed from: ۦۜۨ, reason: contains not printable characters */
    public final boolean m7950() {
        return this.f11137;
    }

    /* renamed from: ۦۜ۫, reason: contains not printable characters */
    public final boolean m7951(String str) {
        if (d43.m4749(str) || d43.m4749(this.f11085)) {
            return false;
        }
        if (!str.equals(this.f11085)) {
            if (!str.startsWith(this.f11085 + "/")) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۜ۬, reason: contains not printable characters */
    public final boolean m7952(String str) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            int overlayVideoPlayer = m4679.getOverlayVideoPlayer();
            if (overlayVideoPlayer == 1) {
                return true;
            }
            if (overlayVideoPlayer == 0) {
                return false;
            }
        }
        return this.f10944;
    }

    /* renamed from: ۦ۟ۖ, reason: contains not printable characters */
    public final void m7953(long j) {
        this.f11016 = j;
        d43.m4566(d43.f4112).m7598(this.f11016, "abf_auto_download_last_run_new");
    }

    /* renamed from: ۦ۟ۙ, reason: contains not printable characters */
    public final void m7954(SnifferFilterInfo snifferFilterInfo) {
        this.f11300 = snifferFilterInfo;
        this.f11301 = snifferFilterInfo == null ? null : ((y92) p7.m8078().f11545).m10100(snifferFilterInfo);
        if (snifferFilterInfo == null) {
            d43.m4566(d43.f4112).m7609("sniffer_filter");
        } else {
            d43.m4566(d43.f4112).m7590("sniffer_filter", this.f11301);
        }
    }

    /* renamed from: ۦ۟ۚ, reason: contains not printable characters */
    public final void m7955(String str) {
        this.f11167 = str;
        if (str == null) {
            d43.m4566(d43.f4112).m7609("start_page_shortcuts");
        } else {
            d43.m4566(d43.f4112).m7590("start_page_shortcuts", str);
        }
    }

    /* renamed from: ۦ۟ۛ, reason: contains not printable characters */
    public final void m7956(int i2, boolean z) {
        String str;
        if (z) {
            this.f11307 = i2;
        } else {
            this.f11282 = i2;
        }
        nx0 m4566 = d43.m4566(d43.f4112);
        String str2 = z ? "suggestions_choice_inc" : "suggestions_choice";
        switch (i2) {
            case 1:
                str = "SUGGESTION_GOOGLE";
                break;
            case 2:
                str = "SUGGESTION_DUCK";
                break;
            case 3:
                str = "SUGGESTION_BAIDU";
                break;
            case 4:
                str = "SUGGESTION_YAHOO";
                break;
            case 5:
                str = "SUGGESTION_YAHOO_JAPAN";
                break;
            case 6:
                str = "SUGGESTION_AOL";
                break;
            case 7:
                str = "SUGGESTION_BRAVE";
                break;
            case 8:
                str = "SUGGESTION_NONE";
                break;
            default:
                throw null;
        }
        m4566.m7590(str2, str);
    }

    /* renamed from: ۦ۟ۜ, reason: contains not printable characters */
    public final void m7957(boolean z) {
        this.f11008 = z;
    }

    /* renamed from: ۦ۟۟, reason: contains not printable characters */
    public final void m7958(String str) {
        this.f11320 = str;
        if (TextUtils.isEmpty(str)) {
            d43.m4566(d43.f4112).m7609("subscriber_id");
        } else {
            d43.m4566(d43.f4112).m7590("subscriber_id", str);
        }
    }

    /* renamed from: ۦ۟۠, reason: contains not printable characters */
    public final void m7959(String str, String str2, String str3, String str4, boolean z) {
        if (z) {
            this.f11278 = str;
            this.f11279 = str2;
            this.f11280 = str3;
            this.f11270 = str4;
        } else {
            this.f11271 = str;
            this.f11268 = str2;
            this.f11269 = str3;
            this.f11274 = str4;
        }
        d43.m4566(d43.f4112).m7590(z ? "td_name" : "tl_name", str);
        d43.m4566(d43.f4112).m7590(z ? "td_author" : "tl_author", str2);
        d43.m4566(d43.f4112).m7590(z ? "td_desc" : "tl_desc", str3);
        d43.m4566(d43.f4112).m7590(z ? "td_url" : "tl_url", str4);
    }

    /* renamed from: ۦ۟ۡ, reason: contains not printable characters */
    public final void m7960(Set set, Set set2) {
        this.f11292 = set;
        LinkedHashSet linkedHashSet = this.f11283;
        linkedHashSet.clear();
        linkedHashSet.addAll(set2);
        if (this.f11292.size() == 0) {
            d43.m4566(d43.f4112).m7590("grabber_types", "");
        } else {
            d43.m4566(d43.f4112).m7590("grabber_types", TextUtils.join(",", this.f11292));
        }
        if (linkedHashSet.size() == 0) {
            d43.m4566(d43.f4112).m7590("grabber_custom_types", "");
        } else {
            d43.m4566(d43.f4112).m7590("grabber_custom_types", TextUtils.join(",", linkedHashSet));
        }
    }

    /* renamed from: ۦ۟ۢ, reason: contains not printable characters */
    public final void m7961(String str) {
        this.f11256 = str;
        d43.m4566(d43.f4112).m7590("home", this.f11256);
    }

    /* renamed from: ۦ۟ۤ, reason: contains not printable characters */
    public final GoogleDriveOAuthTokenInfo m7962(GoogleDriveOAuthTokenInfo googleDriveOAuthTokenInfo) {
        p7 m8078 = p7.m8078();
        this.f11096 = googleDriveOAuthTokenInfo;
        this.f11372 = d43.m4437(((y92) m8078.f11545).m10100(googleDriveOAuthTokenInfo));
        d43.m4566(d43.f4112).m7590("gdoauthinfo", this.f11372);
        return this.f11096;
    }

    /* renamed from: ۦ۟ۥ, reason: contains not printable characters */
    public final void m7963(int i2, boolean z) {
        this.f10946 = 10;
        int i3 = 0;
        while (true) {
            if (i3 >= 3) {
                break;
            }
            int i4 = f10925[i3];
            if (i4 == i2) {
                this.f10946 = i4;
                break;
            }
            i3++;
        }
        if (z) {
            d43.m4566(d43.f4112).m7594(this.f10946, "overlay_seek_step_seconds");
        }
    }

    /* renamed from: ۦ۟ۦ, reason: contains not printable characters */
    public final void m7964(Context context) {
        this.f11150 = true;
        try {
            d43.m4566(context).m7591("app_rated_play_store", true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦ۟ۧ, reason: contains not printable characters */
    public final void m7965(String str) {
        nx0 m4566 = d43.m4566(d43.f4112);
        if (str == null) {
            str = "";
        }
        m4566.m7590("last_backup_error", str);
    }

    /* renamed from: ۦ۟ۨ, reason: contains not printable characters */
    public final void m7966(String str) {
        if (!"E".equals(str)) {
            str = d43.m4437(str);
        }
        this.f11390 = str;
        d43.m4566(d43.f4112).m7590("mgside", this.f11390);
        try {
            Intent intent = new Intent();
            intent.setAction("com.turbr00t.idm:ACTION_SET_MEGA_SID");
            intent.putExtra("extra_data", this.f11390);
            d43.f4112.sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦ۟۫, reason: contains not printable characters */
    public final void m7967(int i2, boolean z, boolean z2) {
        if (z) {
            this.f11295 = i2;
        } else {
            this.f11294 = i2;
        }
        if (z2) {
            d43.m4566(d43.f4112).m7594(i2, z ? "file_picker_sort_id" : "folder_picker_sort_id");
        }
    }

    /* renamed from: ۦ۟۬, reason: contains not printable characters */
    public final void m7968(int i2) {
        this.f11186 = i2;
        d43.m4566(d43.f4112).m7594(this.f11186, "cb_flash");
    }

    /* renamed from: ۦ۠ۖ, reason: contains not printable characters */
    public final void m7969(String[] strArr) {
        this.f11144 = strArr;
        this.f11159 = null;
        d43.m4566(d43.f4112).m7590("dtfurl", strArr != null ? TextUtils.join("\n", strArr) : null);
    }

    /* renamed from: ۦ۠ۗ, reason: contains not printable characters */
    public final void m7970(String str) {
        this.f11174 = str;
        nx0 m4566 = d43.m4566(d43.f4112);
        if (str == null) {
            str = "";
        }
        m4566.m7590("dropbox_credential_json", str);
    }

    /* renamed from: ۦ۠ۘ, reason: contains not printable characters */
    public final void m7971(int i2) {
        this.f11182 = i2;
        d43.m4566(d43.f4112).m7594(this.f11182, "add_browser_launcher");
    }

    /* renamed from: ۦ۠ۙ, reason: contains not printable characters */
    public final void m7972(String str, boolean z) {
        try {
            if (z) {
                HashMap hashMap = this.f11135;
                if (hashMap != null) {
                    hashMap.clear();
                } else {
                    this.f11135 = new HashMap();
                }
                if (d43.m4749(str)) {
                    return;
                }
                String[] split = str.split(",");
                if (split.length > 0) {
                    for (String str2 : split) {
                        if (!d43.m4749(str2)) {
                            String[] split2 = str2.split(":");
                            if (split2.length == 2) {
                                try {
                                    this.f11135.put(split2[0], Integer.valueOf(d43.m4499(0, split2[1])));
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            HashMap hashMap2 = this.f11132;
            if (hashMap2 != null) {
                hashMap2.clear();
            } else {
                this.f11132 = new HashMap();
            }
            if (d43.m4749(str)) {
                return;
            }
            String[] split3 = str.split(",");
            if (split3.length > 0) {
                for (String str3 : split3) {
                    if (!d43.m4749(str3)) {
                        String[] split4 = str3.split(":");
                        if (split4.length == 2) {
                            try {
                                this.f11132.put(split4[0], Integer.valueOf(d43.m4499(0, split4[1])));
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: ۦ۠۫, reason: contains not printable characters */
    public final boolean m7973() {
        if (!this.f11070) {
            return false;
        }
        int i2 = this.f11069;
        return i2 == 1 || i2 == 2 || i2 == 3;
    }

    /* renamed from: ۦ۠۬, reason: contains not printable characters */
    public final void m7974(HashMap hashMap) {
        m7977(new zf(hashMap));
    }

    /* renamed from: ۦۡۖ, reason: contains not printable characters */
    public final void m7975(boolean z) {
        this.f11258 = z;
        d43.m4566(d43.f4112).m7591("useProxy", this.f11258);
    }

    /* renamed from: ۦۡۗ, reason: contains not printable characters */
    public final void m7976(Context context, zf zfVar) {
        LinkedHashSet linkedHashSet;
        boolean z = false;
        this.f11078.set(false);
        m7977(zfVar);
        m7978(context, zfVar);
        this.f11010 = zfVar.m10358("idm_pref_language", "en");
        this.f11008 = zfVar.m10359("idm_pref_smart_download", false);
        this.f11009 = zfVar.m10359("idm_pref_smart_download_all", false);
        this.f11015 = zfVar.m10359("idm_pref_auto_open_webpage_browser", false);
        this.f11011 = zfVar.m10359("idm_pref_skip_editor", false);
        this.f11013 = zfVar.m10359("skip_editor_auto_start", true);
        this.f11004 = zfVar.m10359("idm_pref_disable_cataloguing", false);
        this.f11005 = zfVar.m10359("capture_page_title", true);
        this.f11081 = zfVar.m10357("download_folder_new");
        this.f11093 = zfVar.m10359("download_folder_strict", false);
        this.f11082 = zfVar.m10358("internal_card_path", d43.m4642(context, true));
        this.f11085 = zfVar.m10358("external_card_path", d43.m4642(context, false));
        this.f11001 = zfVar.m10359("idm_pref_wifi", this.f11001);
        this.f11002 = zfVar.m10355(0, "idm_pref_customize_progress_bar");
        zfVar.m10359("idm_pref_show_file_types_filter", true);
        zfVar.m10359("idm_pref_show_time_filter", false);
        this.f11007 = zfVar.m10359("idm_pref_show_multi_part", true);
        this.f11006 = zfVar.m10359("idm_pref_vibrate_options", false);
        this.f10997 = d43.m4247(zfVar.m10357("idm_pref_vibrate_start"), 0L) * 10;
        this.f10999 = d43.m4247(zfVar.m10358("idm_pref_vibrate_error", "30"), 0L) * 10;
        this.f11044 = d43.m4247(zfVar.m10358("idm_pref_vibrate_complete", "20"), 0L) * 10;
        this.f11045 = d43.m4247(zfVar.m10358("idm_pref_vibrate_complete_all", "20"), 0L) * 10;
        this.f10952 = zfVar.m10359("idm_pref_sound_options", false);
        this.f11036 = zfVar.m10357("idm_pref_sound_ringtone_start");
        this.f11034 = zfVar.m10358("idm_pref_sound_ringtone_error", "content://settings/system/notification_sound");
        this.f11035 = zfVar.m10358("idm_pref_sound_ringtone_complete", "content://settings/system/notification_sound");
        this.f11041 = zfVar.m10358("idm_pref_sound_ringtone_complete_all", "content://settings/system/notification_sound");
        boolean m10359 = zfVar.m10359("idm_pref_notifications", true);
        this.f11043 = m10359;
        this.f11039 = m10359 && zfVar.m10359("idm_pref_clear_notifications", false);
        this.f11030 = zfVar.m10359("idm_pref_disable_toast_download_added_started", false);
        this.f11031 = this.f11043 && zfVar.m10359("idm_pref_combine_notifications", false);
        this.f11038 = this.f11043 && zfVar.m10359("idm_pref_show_progressbar_notification", true);
        this.O = this.f11043 && zfVar.m10359("idm_pref_show_action_buttons_notification", this.O);
        this.f11027 = this.f11031 && zfVar.m10359("idm_pref_combine_notifications_show_detailed", true);
        this.f11029 = this.f11031 && zfVar.m10359("idm_pref_show_filename_in_title", this.f11029);
        this.f11032 = zfVar.m10359("idm_pref_show_toast_error", false);
        this.f11033 = zfVar.m10359("idm_pref_show_toast_complete", false);
        this.f11133 = zfVar.m10355(2, "popup_handling");
        this.f11136 = zfVar.m10359("allow_new_window", true);
        this.f11137 = zfVar.m10359("idm_pref_fetch_metadata", true);
        this.f11127 = zfVar.m10359("idm_pref_display_peerinfo", false);
        this.f11128 = zfVar.m10359("idm_pref_add_tracker_auto", false);
        this.f11024 = zfVar.m10359("idm_pref_retry", true);
        this.f11026 = d43.m4499(0, zfVar.m10358("idm_pref_retry_count", "999999"));
        this.f11022 = d43.m4499(0, zfVar.m10358("idm_pref_retry_interval", HomeTabInfo.UNFINISHED_FRAG_POS)) * 1000;
        this.f11070 = zfVar.m10359("idm_pref_proxy", false);
        this.f11069 = d43.m4499(0, zfVar.m10358("idm_pref_proxy_type", "0"));
        this.f11062 = zfVar.m10357("idm_pref_proxy_host");
        this.f11064 = d43.m4499(0, zfVar.m10358("idm_pref_proxy_port", "0"));
        this.f11061 = zfVar.m10357("idm_pref_proxy_user");
        this.f11068 = d43.m4413(zfVar.m10357("idm_pref_proxy_pass"));
        this.f11065 = zfVar.m10355(2, "idm_pref_download_count") + 1;
        this.f11066 = zfVar.m10355(7, "idm_pref_download_part") + 1;
        this.f11160 = zfVar.m10355(0, "idm_pref_battery_limit");
        this.f11158 = zfVar.m10355(-1, "browser_es_t_count");
        this.f10950 = zfVar.m10359("bookmark_show_folders_first", false);
        this.f11252 = zfVar.m10359("cas_shown", false);
        this.f11179 = zfVar.m10359("cdbs_shown", false);
        this.f11180 = zfVar.m10359("usd_shown", false);
        this.f11177 = zfVar.m10359("us_auto_update", true);
        this.f11178 = zfVar.m10354(-1L, "us_update_last_run");
        this.f11174 = zfVar.m10358("dropbox_credential_json", null);
        this.f11175 = zfVar.m10358("custom_rest_server_config", null);
        this.f10951 = zfVar.m10358("local_backup_path", null);
        this.f11169 = zfVar.m10357("backup_schedule_config");
        this.f11167 = zfVar.m10358("start_page_shortcuts", null);
        this.f11168 = zfVar.m10358("start_page_settings", null);
        this.f11172 = zfVar.m10359("use_simple_start_page", this.f11172);
        this.f11173 = d43.m4247(zfVar.m10358("last_backup_timestamp", "0"), 0L);
        this.f11170 = zfVar.m10357("last_backup_provider");
        zfVar.m10357("last_backup_error");
        this.f11171 = d43.m4413(zfVar.m10358("backup_password", null));
        this.f11163 = zfVar.m10359("backup_data_categories_expanded", this.f11163);
        this.f11164 = zfVar.m10359("cabs_shown_n", false);
        this.f11161 = zfVar.m10359("abau_shown", false);
        this.f11162 = zfVar.m10359("csmss_shown", false);
        this.f11165 = zfVar.m10359("init_app_tut", this.f11165);
        this.f11166 = zfVar.m10359("idm_convert_ts_files_ffmpeg", true);
        this.f11057 = zfVar.m10359("idm_pref_speed_limiter", false);
        this.f11055 = zfVar.m10359("idm_pref_speed_limiter_cascade", false);
        this.f11056 = d43.m4499(60, zfVar.m10358("idm_pref_timeout", "60")) * 1000;
        this.f11086 = d43.m4617(this.f11057 ? zfVar.m10355(100, "idm_pref_speed_limit") : 100, false);
        this.f11083 = d43.m4617(this.f11057 ? zfVar.m10355(100, "idm_pref_up_speed_limit") : 100, true);
        this.f11059 = zfVar.m10359("idm_pref_wifi_lock", this.f11059);
        this.f11060 = zfVar.m10359("idm_pref_wake_lock", this.f11060);
        this.f11058 = zfVar.m10359("idm_pref_advance_download_method", zfVar.m10359("srv_adm", true));
        this.f11052 = zfVar.m10356("idm_pref_advance_download_method");
        this.f11053 = zfVar.m10359("idm_pref_use_phone_storage_for_multi_part_files", false);
        this.f11048 = zfVar.m10359("idm_pref_download_subtitles_videos_folder", true);
        this.f11050 = zfVar.m10359("idm_pref_disable_subtitle_capture", false);
        zfVar.m10359("disable_torrent", false);
        this.f11151 = true;
        d43.m4469(false);
        this.f11149 = zfVar.m10359("disable_default_hosts_file", this.f11149);
        this.f11141 = zfVar.m10359("idm_pref_proxy_disable_webrtc", false);
        this.f11094 = zfVar.m10359("idm_pref_create_empty_file", true);
        this.f11152 = zfVar.m10359("idm_pref_auto_restart_non_resumable_links", false);
        this.f11153 = zfVar.m10359("open_new_tabs_background", false);
        this.f11156 = zfVar.m10359("incognito_default", false);
        this.f11155 = zfVar.m10359("ask_new_tabs_open", false);
        this.f11147 = zfVar.m10359("download_link_capture_close_tab", false);
        this.f11146 = zfVar.m10359("idm_pref_show_persistent_notification", false);
        zfVar.m10359("idm_pref_hide_vpn_message", false);
        this.f11095 = true;
        this.f11089 = zfVar.m10359("idm_pref_hide_help_download_list", false);
        this.f11090 = zfVar.m10359("idm_pref_disable_pull_refresh_download_list", false);
        zfVar.m10359("app_rated_play_store", false);
        this.f11150 = true;
        this.f11091 = zfVar.m10357("idm_pref_user_agent");
        this.f11087 = zfVar.m10355(-1, "idm_pref_user_agent_index");
        this.f11142 = zfVar.m10355(-1, "idm_pref_delete_links_after_days");
        this.f11139 = zfVar.m10359("idm_pref_delete_links_after_days_only_finished", true);
        this.f11140 = d43.m4435(zfVar.m10355(-1, "idm_pref_download_progress_height"));
        this.f11145 = zfVar.m10359("idm_pref_disable_animations", false);
        this.f11189 = zfVar.m10359("enable_selection_copy_paste", zfVar.m10359("srv_enable_copy", true));
        this.f11187 = zfVar.m10359("webview_force_zoom", false);
        this.f11192 = zfVar.m10359("show_active_time_eta", true);
        this.f11190 = zfVar.m10359("save_tab_exit_tab_drawer", false);
        this.f11191 = zfVar.m10359("save_tab_exit_tab_drawer_show", true);
        this.f11183 = zfVar.m10359("capture_logcat_on_crash", this.f11183);
        this.f11181 = zfVar.m10359("download_diagnostics", this.f11181);
        this.f11251 = zfVar.m10359("ban_dis", this.f11251);
        this.f11255 = zfVar.m10355(this.f11255, "gb_num_thread");
        d43.m4207(zfVar.m10357("sn_file_ext"), this.f11244);
        d43.m4207(zfVar.m10357("sn_content_type"), this.f11245);
        this.f11243 = zfVar.m10359("disable_custom_sniffing", this.f11243);
        this.f11247 = zfVar.m10357("home_tab_selection");
        this.f11249 = zfVar.m10359("show_missing_files_tab", this.f11249);
        this.f11182 = zfVar.m10355(this.f11182, "add_browser_launcher");
        this.f11185 = zfVar.m10355(this.f11185, "app_icon");
        this.f11186 = zfVar.m10355(this.f11186, "cb_flash");
        this.f11184 = zfVar.m10359("disable_pull_refresh_download_list", this.f11184);
        this.f11215 = zfVar.m10359("play_video_landscape_mode", this.f11215);
        this.f11216 = zfVar.m10359("maintain_pip_aspect_ratio", this.f11216);
        this.f11219 = zfVar.m10359("skip_editor_download_click", this.f11219);
        this.f11220 = zfVar.m10359("capture_audio_video", this.f11220);
        this.f11217 = zfVar.m10359("AdBlockIDM", this.f11217);
        this.f11218 = zfVar.m10359("cb_images", this.f11218);
        this.f11212 = zfVar.m10359("clear_cache_exit", this.f11212);
        this.f11213 = zfVar.m10359("allow_cookies", this.f11213);
        this.f11208 = zfVar.m10355(this.f11208, "webview_dark_mode");
        this.f11209 = zfVar.m10359("fullscreen", this.f11209);
        this.f11207 = zfVar.m10359("fullScreenOption", this.f11207);
        this.f11256 = zfVar.m10358("home", this.f11256);
        this.f11210 = zfVar.m10359("incognito_cookies", this.f11210);
        this.f11211 = zfVar.m10359("cb_javascript", this.f11211);
        this.f11201 = zfVar.m10359("overViewMode", this.f11201);
        this.f11202 = zfVar.m10359("restore_tabs", this.f11202);
        this.f11205 = zfVar.m10359("password", this.f11205);
        this.f11206 = zfVar.m10359("password_manager_enabled", this.f11206);
        this.f11203 = zfVar.m10359("system_autofill_enabled", this.f11203);
        this.f11204 = zfVar.m10355(this.f11204, "search");
        this.f11232 = zfVar.m10358("searchurl", this.f11232);
        this.f11228 = zfVar.m10359("text_reflow", this.f11228);
        this.f11229 = zfVar.m10355(this.f11229, "text_size");
        this.f11226 = zfVar.m10359("wideViewPort", this.f11226);
        this.f11227 = zfVar.m10355(this.f11227, "agent");
        this.f11231 = zfVar.m10358("userAgentString", this.f11231);
        this.f11230 = zfVar.m10359("clear_history_exit", this.f11230);
        this.f11222 = zfVar.m10359("clear_cookies_exit", this.f11222);
        this.f11225 = zfVar.m10355(this.f11225, "rendering_mode");
        this.f11223 = zfVar.m10359("third_party", this.f11223);
        this.f11224 = zfVar.m10359("cb_colormode", this.f11224);
        this.f11237 = zfVar.m10355(this.f11237, "url_contents");
        this.f11238 = zfVar.m10359("invertColors", m7921());
        this.f11234 = zfVar.m10355(this.f11234, "readingTextSize");
        this.f11235 = zfVar.m10355(this.f11235, "readingTextColor");
        this.f11242 = zfVar.m10358("text_encoding", this.f11242);
        this.f11240 = zfVar.m10355(this.f11240, "drm_protected_video_handling");
        this.f11241 = zfVar.m10359("clear_webstorage_exit", this.f11241);
        this.f11263 = zfVar.m10359("do_not_track", this.f11263);
        this.f11265 = zfVar.m10359("remove_identifying_headers", this.f11265);
        this.f11260 = zfVar.m10359("block_webrtc_leak", this.f11260);
        this.f11262 = zfVar.m10359("save_data", this.f11262);
        this.f11266 = zfVar.m10359("issle", this.f11266);
        this.f11267 = zfVar.m10359("cb_swapdrawers", this.f11267);
        zfVar.m10359("idmp_sale", false);
        this.f11290 = false;
        this.f11291 = zfVar.m10359("idmp_show_icon_diag", this.f11291);
        this.f11287 = zfVar.m10358("safd_key", this.f11287);
        this.f11288 = zfVar.m10359("ref_saved", this.f11288);
        this.f11293 = zfVar.m10357("ref_l");
        String m10358 = zfVar.m10358("grabber_types", "0,1,2,3,4,5,6");
        if (m10358 == null) {
            linkedHashSet = new LinkedHashSet(0);
        } else {
            String[] split = m10358.split(",");
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(split.length);
            Collections.addAll(linkedHashSet2, split);
            linkedHashSet = linkedHashSet2;
        }
        this.f11292 = linkedHashSet;
        d43.m4207(zfVar.m10357("grabber_custom_types"), this.f11283);
        this.f11285 = zfVar.m10355(0, "br_his_sort");
        this.f11276 = zfVar.m10355(1000, "br_his_limit");
        this.f11278 = zfVar.m10358("tl_name", "");
        this.f11279 = zfVar.m10358("tl_author", "");
        this.f11280 = zfVar.m10358("tl_desc", "");
        this.f11270 = zfVar.m10358("tl_url", "");
        this.f11271 = zfVar.m10358("td_name", "");
        this.f11268 = zfVar.m10358("td_author", "");
        this.f11269 = zfVar.m10358("td_desc", "");
        this.f11274 = zfVar.m10358("td_url", "");
        this.f11275 = zfVar.m10359("show_full_name_progress_bar", this.f11275);
        this.f11272 = zfVar.m10353("tile_action_p");
        this.f11316 = zfVar.m10353("tile_action_s");
        this.f11317 = zfVar.m10353("tile_action_t");
        this.f11313 = zfVar.m10353("tile_action_q");
        this.f11315 = zfVar.m10359("fab_download_br", this.f11315);
        this.f11318 = zfVar.m10359("toolbar_download_br", true);
        this.f11319 = zfVar.m10359("fab_switch_idm", this.f11319);
        this.f11310 = zfVar.m10359("skip_editor_row_click", this.f11310);
        this.f11312 = d43.m4557(zfVar.m10357("br_cd_sel_n"), new Integer[]{1, 2, 4});
        this.f11308 = zfVar.m10355(this.f11308, "rv_img_srch");
        this.f11304 = zfVar.m10355(this.f11304, "back_button_press");
        this.f11303 = zfVar.m10355(this.f11303, "back_button_long_press");
        this.f11305 = zfVar.m10355(this.f11305, "idm_pref_dvlc");
        this.f11296 = zfVar.m10359("folder_view_default", this.f11296);
        this.f11294 = zfVar.m10355(this.f11294, "folder_picker_sort_id");
        this.f11295 = zfVar.m10355(this.f11295, "file_picker_sort_id");
        this.f11297 = zfVar.m10359("cb_req_desktop_persist", this.f11297);
        this.f11299 = zfVar.m10359("req_desktop_mode", this.f11299);
        this.f11342 = zfVar.m10359("n_g_o_r_tb", this.f11342);
        this.f11340 = Math.min(Math.max(zfVar.m10355(this.f11340, "n_g_o_r_dp"), 0), m31.DEFAULT_DRAG_ANIMATION_DURATION);
        this.f11341 = zfVar.m10359("n_g_o_l_tb", this.f11341);
        this.f11344 = Math.min(Math.max(zfVar.m10355(this.f11344, "n_g_o_l_dp"), 0), m31.DEFAULT_DRAG_ANIMATION_DURATION);
        this.f11345 = zfVar.m10359("show_tab_closed", this.f11345);
        this.f11343 = Math.max(d43.m4499(this.f11343, zfVar.m10358("tab_closed_snackbar_duration_ms", String.valueOf(this.f11343))), 1000);
        this.f11337 = zfVar.m10359("fab_switch_idm_left_side", this.f11337);
        this.f11338 = zfVar.m10359("idm_pref_show_browser_fab", this.f11338);
        this.f11333 = zfVar.m10359("idm_pref_swap_fabs_home", this.f11333);
        this.f11359 = zfVar.m10359("hsbblpa", this.f11359);
        this.f11335 = zfVar.m10359("dont_sel_url_abc", this.f11335);
        this.f11330 = zfVar.m10355(this.f11330, "bm_item_width");
        this.f11331 = zfVar.m10355(this.f11331, "esabi");
        this.f11322 = zfVar.m10355(this.f11322, "hand_mode_height_percentage");
        this.f11320 = zfVar.m10358("subscriber_id", this.f11320);
        this.f11321 = zfVar.m10359("data_usage_for_entire_device", this.f11321);
        this.f11327 = zfVar.m10359("switch_off_wifi_all_downloads_finish", this.f11327);
        this.f11329 = zfVar.m10359("switch_off_wifi_all_downloads_finish_only", this.f11329);
        this.f11355 = zfVar.m10359("use_hosts_to_block_website", this.f11355);
        this.f11354 = zfVar.m10359("cifurls", this.f11354);
        this.f11347 = zfVar.m10359("exclude_bookmark_search_sug", this.f11347);
        this.f11349 = zfVar.m10359("allow_bookmarklet_search_sug", this.f11349);
        this.f11346 = zfVar.m10359("always_retry_download", this.f11346);
        this.f11353 = zfVar.m10357("sc_menu_strip");
        this.f11350 = zfVar.m10357("add_bar_shortcuts");
        this.f11351 = zfVar.m10359("bottom_address_bar", this.f11351);
        this.f11248 = zfVar.m10355(this.f11248, "idm_pref_adfa");
        this.f11369 = !zfVar.m10356("idm_pref_adfa");
        this.f11367 = zfVar.m10359("enable_lr_ges_ab_sw_tabs", this.f11367);
        this.f11368 = zfVar.m10359("enable_secure_incognito_mode", this.f11368);
        this.f11371 = zfVar.m10359("hide_dn_lock_sc", this.f11371);
        this.f11370 = zfVar.m10355(this.f11370, "idmp_app_version");
        try {
            String m103582 = zfVar.m10358("suggestions_choice", "SUGGESTION_GOOGLE");
            if (TextUtils.isEmpty(m103582)) {
                this.f11282 = 8;
            } else {
                this.f11282 = f30.m5283(m103582);
            }
        } catch (IllegalArgumentException unused) {
            this.f11282 = 8;
        }
        try {
            String m103583 = zfVar.m10358("suggestions_choice_inc", "SUGGESTION_GOOGLE");
            if (TextUtils.isEmpty(m103583)) {
                this.f11307 = 8;
            } else {
                this.f11307 = f30.m5283(m103583);
            }
        } catch (IllegalArgumentException unused2) {
            this.f11307 = 8;
        }
        this.f11258 = zfVar.m10359("useProxy", this.f11258);
        this.f11253 = zfVar.m10359("checkForTor", this.f11253);
        this.f11250 = zfVar.m10359("checkForI2P", this.f11250);
        try {
            HashSet hashSet = this.f11014;
            if (hashSet == null) {
                this.f11014 = new HashSet();
            } else {
                hashSet.clear();
            }
            String m10357 = zfVar.m10357("idm_pref_smart_download_exclude_extensions");
            if (!d43.m4749(m10357)) {
                String[] split2 = m10357.split("\\t|,|;|\\r|\\n|\\s");
                if (split2.length > 0) {
                    for (String str : split2) {
                        String upperCase = d43.m4251(str.trim(), ".").trim().toUpperCase(Locale.ROOT);
                        if (!d43.m4749(upperCase)) {
                            this.f11014.add(upperCase);
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
        }
        this.f11080 = zfVar.m10359("sequential_download", false);
        this.f11075 = zfVar.m10359("seed_finished_torrent", false);
        this.f11077 = zfVar.m10359("use_random_port", true);
        this.f11118 = d43.m4499(0, zfVar.m10358("custom_port_number", "0"));
        this.f11115 = zfVar.m10359("validate_https_trackers", false);
        this.f11114 = zfVar.m10359("enable_dht", true);
        this.f11112 = zfVar.m10359("enable_lsd", true);
        this.f11113 = zfVar.m10359("enable_pex", true);
        this.f11117 = zfVar.m10359("enable_utp", false);
        this.f11116 = zfVar.m10359("enable_upnp", true);
        this.f11108 = zfVar.m10359("enable_nat_pmp", true);
        this.f11107 = zfVar.m10359("torrent_disk_thread", true);
        this.f11111 = d43.m4499(4194304, zfVar.m10357("torrent_hash_piece_size"));
        this.f11109 = d43.m4499(1048576, zfVar.m10357("torrent_merge_buffer_size"));
        this.f11110 = d43.m4499(0, zfVar.m10358("encrypt_incoming_connection", "0"));
        this.f11098 = d43.m4499(0, zfVar.m10358("encrypt_outgoing_connection", "0"));
        this.f11100 = d43.m4499(0, zfVar.m10358("encrypt_level_connection", "0"));
        this.f11105 = d43.m4499(500, zfVar.m10357("max_connection"));
        this.f11106 = d43.m4499(500, zfVar.m10357("max_peers"));
        this.f11102 = zfVar.m10359("enable_ip_filtering", false);
        this.f11103 = zfVar.m10357("ip_filter_path");
        this.f11134 = zfVar.m10357("prev_ip_filter_path");
        this.f11259 = d43.m4499(0, zfVar.m10358("hosts_auto_download_period", "0"));
        this.f11196 = zfVar.m10358("idm_tg_link", "https://t.me/android_1dm");
        this.f11199 = zfVar.m10358("idm_tg_ws_ts_link", "https://t.me/android_1dm/119814");
        this.f11200 = zfVar.m10358("idm_tg_ab_ts_link", "https://t.me/android_1dm/276731");
        this.f11197 = zfVar.m10359("idm_pref_download_progress_bottom", false);
        this.f11198 = zfVar.m10359("idm_pref_move_files_download_finish", false);
        this.f11194 = zfVar.m10359("idm_pref_move_files_download_finish_non_torrent", true);
        this.f11193 = zfVar.m10359("idm_pref_move_files_download_finish_torrent", true);
        this.f11188 = zfVar.m10357("idm_pref_move_files_download_finish_path");
        this.f11254 = zfVar.m10359("idm_pref_schedule_new_links", this.f11254);
        this.f11246 = zfVar.m10359("crcd", this.f11246);
        String m103584 = zfVar.m10358("default_trackers", null);
        if (TextUtils.isEmpty(m103584)) {
            this.f11143 = null;
        } else {
            this.f11143 = m103584.split("(\r?\n|\t)", -1);
        }
        String m103585 = zfVar.m10358("dtfurl", null);
        if (TextUtils.isEmpty(m103585)) {
            this.f11144 = null;
        } else {
            this.f11144 = m103585.split("(\r?\n|\t)", -1);
        }
        try {
            String m103572 = zfVar.m10357("theme_custom_dark_colors");
            HashMap hashMap = this.f11135;
            if (hashMap == null) {
                this.f11135 = new HashMap();
            } else {
                hashMap.clear();
            }
            if (!d43.m4749(m103572)) {
                String[] split3 = m103572.split(",");
                if (split3.length > 0) {
                    for (String str2 : split3) {
                        if (!d43.m4749(str2)) {
                            String[] split4 = str2.split(":");
                            if (split4.length == 2) {
                                try {
                                    this.f11135.put(split4[0], Integer.valueOf(d43.m4248(split4[1])));
                                } catch (Throwable unused4) {
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused5) {
        }
        try {
            String m103573 = zfVar.m10357("theme_custom_light_colors");
            HashMap hashMap2 = this.f11132;
            if (hashMap2 == null) {
                this.f11132 = new HashMap();
            } else {
                hashMap2.clear();
            }
            if (!d43.m4749(m103573)) {
                String[] split5 = m103573.split(",");
                if (split5.length > 0) {
                    for (String str3 : split5) {
                        if (!d43.m4749(str3)) {
                            String[] split6 = str3.split(":");
                            if (split6.length == 2) {
                                try {
                                    this.f11132.put(split6[0], Integer.valueOf(d43.m4248(split6[1])));
                                } catch (Throwable unused6) {
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused7) {
        }
        this.f11301 = zfVar.m10357("sniffer_filter");
        this.f11325 = zfVar.m10357("grabber_filter");
        this.f11357 = zfVar.m10357("abfs");
        this.f11365 = zfVar.m10359("stupm", this.f11365);
        this.f11366 = zfVar.m10359("sctnb", this.f11366);
        this.f11362 = zfVar.m10359("splt", this.f11362);
        this.f11364 = zfVar.m10359("scrn", this.f11364);
        this.f11387 = zfVar.m10355(this.f11387, "bsbm");
        this.f11388 = zfVar.m10359("htsm", this.f11388);
        this.f11042 = zfVar.m10359("hdssmsg", this.f11042);
        this.f11356 = zfVar.m10359("fptswn", this.f11356);
        this.f11046 = zfVar.m10359("acatracker", zfVar.m10359("acatracker_srv", this.f11046));
        this.f11037 = zfVar.m10359("dsettimeout", this.f11037);
        this.f10930 = zfVar.m10359("sasicf", this.f10930);
        this.f10982 = zfVar.m10358("smbnem", this.f10982);
        this.f11076 = zfVar.m10358("smfsem", this.f11076);
        this.f10979 = zfVar.m10358("vvbnem", this.f10979);
        this.f11067 = zfVar.m10358("vvfsem", this.f11067);
        this.f10980 = zfVar.m10358("dduagt", this.f10980);
        this.f11063 = zfVar.m10358("dduagt3p", this.f11063);
        this.f10938 = zfVar.m10358("bnadnd", this.f10938);
        this.f10978 = zfVar.m10358("fsadnd", this.f10978);
        this.f10992 = zfVar.m10358("gdapik", this.f10992);
        this.f11372 = zfVar.m10358("gdoauthinfo", this.f11372);
        this.f11099 = zfVar.m10358("gdbackupoauthinfo", this.f11099);
        this.f11358 = zfVar.m10358("gdoauthrequ", this.f11358);
        this.f10990 = zfVar.m10358("gdoauthci", this.f10990);
        this.f11363 = zfVar.m10358("gdoauthredu", this.f11363);
        this.f11101 = zfVar.m10358("redditUrl", this.f11101);
        this.f10937 = zfVar.m10358("goauthua", this.f10937);
        this.f10936 = zfVar.m10358("cusdnsi", this.f10936);
        this.f11104 = zfVar.m10358("goauthuas", this.f11104);
        this.f10991 = zfVar.m10359("hcfed", this.f10991);
        this.f10933 = zfVar.m10359("ftchore", this.f10933);
        this.f11348 = zfVar.m10358("dturl", this.f11348);
        this.f11386 = d43.m4429(zfVar.m10357("yjaid"), this.f11386);
        this.f11051 = m7822(zfVar, "faurls", "sqoptu", "quiz", "quiz");
        this.f10977 = m7822(zfVar, "saurls", "sgoptu", "game", "game");
        this.f11054 = zfVar.m10358("faurlshs", this.f11054);
        this.f10976 = zfVar.m10358("saurlshs", this.f10976);
        this.f11390 = zfVar.m10357("mgside");
        this.f11392 = zfVar.m10358("ihpn", this.f11392);
        this.f11389 = zfVar.m10359("wbsbe", this.f11389);
        this.f11381 = zfVar.m10359("webview_debugging_enabled", this.f11381);
        this.f11382 = zfVar.m10359("sptcl", this.f11382);
        this.f11379 = zfVar.m10359("rtbldbab", this.f11379);
        this.f11380 = zfVar.m10355(this.f11380, "tumnoc");
        this.f11385 = zfVar.m10359("uomlpab", this.f11385);
        this.f11383 = zfVar.m10359("ddmpd", this.f11383);
        this.f11384 = zfVar.m10359("etrbtd", this.f11384);
        this.f11375 = zfVar.m10358("wbpsf", this.f11375);
        this.f11376 = zfVar.m10359("eodpus", this.f11376);
        this.f11373 = zfVar.m10359("idm_pref_hide_bo_message", this.f11373);
        this.f11374 = zfVar.m10359("idm_pref_hide_samsung_sleeping_apps", this.f11374);
        this.f11377 = zfVar.m10359("sbscm", this.f11377);
        this.f11378 = zfVar.m10359("ddasetm", this.f11378);
        this.f11395 = zfVar.m10359("ufdfpd", this.f11395);
        this.f11393 = zfVar.m10355(this.f11393, "search_inc");
        this.f11394 = zfVar.m10358("searchurl_inc", this.f11394);
        this.f11397 = zfVar.m10355(this.f11397, "rv_img_srch_inc");
        this.f11396 = zfVar.m10355(this.f11396, "aps_ad_depth");
        this.f11236 = zfVar.m10355(this.f11236, "aps_bf_ad_depth");
        this.f10948 = zfVar.m10355(this.f10948, "aps_fs_ad_depth");
        this.f10947 = zfVar.m10355(this.f10947, "aps_fs_ad_depth_new");
        this.f11239 = zfVar.m10355(this.f11239, "aps_fetch_int_ms");
        this.f10949 = zfVar.m10355(this.f10949, "aps_fetch_int_ms_new");
        this.f11286 = zfVar.m10355(this.f11286, "aps_refresh_int_ms");
        this.f11079 = zfVar.m10355(this.f11079, "bnrims");
        this.f10929 = zfVar.m10359("unamgr", this.f10929);
        this.f10983 = zfVar.m10359("esmamob", this.f10983);
        this.f10931 = zfVar.m10358("trurl", this.f10931);
        this.f10984 = zfVar.m10355(this.f10984, "idm_sort_id");
        this.f11074 = zfVar.m10355(this.f11074, "torrent_files_sort_id");
        this.f11284 = zfVar.m10359("pv_o_a", this.f11284);
        this.f11289 = zfVar.m10355(this.f11289, "a_o_e_app");
        this.f10958 = zfVar.m10359("sdebdl", this.f10958);
        this.f11281 = zfVar.m10359("sdcwtn", this.f11281);
        this.f10959 = m7827(zfVar.m10358("smbpndetc", null));
        this.f11298 = m7827(zfVar.m10358("seactioncond", null));
        this.f11273 = zfVar.m10357("voapn");
        this.f10927 = zfVar.m10357("aoapn");
        this.f10995 = zfVar.m10357("ioapn");
        this.f10957 = zfVar.m10357("apkoapn");
        this.f11277 = zfVar.m10357("toapn");
        this.f10955 = zfVar.m10357("zoapn");
        this.f11264 = zfVar.m10357("foapn");
        this.f10954 = zfVar.m10355(this.f10954, "wbcmara");
        this.f10956 = zfVar.m10355(this.f10956, "wbmpara");
        this.f10998 = zfVar.m10355(this.f10998, "wbloara");
        this.f11311 = zfVar.m10355(this.f11311, "wbcmaraig");
        this.f11309 = zfVar.m10355(this.f11309, "wbmparaig");
        this.f10962 = zfVar.m10355(this.f10962, "wbloaraig");
        this.f10961 = zfVar.m10359("dsidpniso", this.f10961);
        this.f11314 = zfVar.m10359("sdrwiic", this.f11314);
        this.f11000 = zfVar.m10359("ksowiu", this.f11000);
        this.f10963 = zfVar.m10355(this.f10963, "bmhpct");
        this.f11003 = zfVar.m10359("sdusbps", this.f11003);
        this.f11306 = zfVar.m10359("dcmfnongr", this.f11306);
        this.f11302 = zfVar.m10359("sdedio", this.f11302);
        this.f11023 = zfVar.m10359("pdit1dmplus", this.f11023);
        this.f11336 = zfVar.m10359("idm_pref_use_real_okhttp_provider", this.f11336);
        this.f11334 = zfVar.m10355(this.f11334, "ad_consent_choice");
        this.f10968 = zfVar.m10355(this.f10968, "ad_consent_zone");
        this.f11339 = zfVar.m10359("ufnrfsfid", this.f11339);
        this.f11025 = zfVar.m10359("usstdmtf", d43.m4729());
        this.f10970 = zfVar.m10358("ptjeid", this.f10970);
        this.f11028 = zfVar.m10358("tdumpat", this.f11028);
        this.f10969 = zfVar.m10358("vpnprname", this.f10969);
        this.f11020 = zfVar.m10358("ddosctr", this.f11020);
        this.f10966 = zfVar.m10358("ddoscpr", this.f10966);
        this.f11326 = zfVar.m10358("ddoscqps", this.f11326);
        this.f11012 = zfVar.m10358("dcmv", this.f11012);
        this.f11328 = zfVar.m10359("adibh", this.f11328);
        this.f10964 = zfVar.m10359("dstodb", this.f10964);
        this.f10965 = zfVar.m10359("pjstoap", this.f10965);
        this.f11016 = zfVar.m10354(this.f11016, "abf_auto_download_last_run_new");
        this.f11332 = zfVar.m10355(this.f11332, "abfuiui");
        this.f11323 = zfVar.m10359("abfums", this.f11323);
        this.f10975 = zfVar.m10355(this.f10975, "dtamsi");
        this.f10988 = zfVar.m10355(this.f10988, "ussid");
        this.f11088 = zfVar.m10358("ushurl", this.f11088);
        this.f10985 = zfVar.m10358("abhurl", this.f10985);
        this.f10987 = zfVar.m10358("usrdcu", this.f10987);
        this.f10986 = zfVar.m10358("bckcsshu", this.f10986);
        this.f10932 = zfVar.m10358("fbsubu", this.f10932);
        this.f11391 = zfVar.m10358("usrcs", this.f11391);
        this.f10928 = zfVar.m10359("tr_en", this.f10928);
        this.f10935 = zfVar.m10358("tr_tl", this.f10935);
        this.f10939 = zfVar.m10355(this.f10939, "tr_mode");
        this.f10940 = zfVar.m10358("tr_never_langs", this.f10940);
        this.f11157 = zfVar.m10358("overlay_player_actions", this.f11157);
        this.f11176 = zfVar.m10358("overlay_player_selectors", this.f11176);
        this.f11195 = zfVar.m10358("overlay_persist_set", this.f11195);
        this.f10941 = zfVar.m10355(this.f10941, "mpbonmin");
        this.f10942 = zfVar.m10359("media_playback_on_screen_lock", this.f10942);
        this.f10943 = zfVar.m10359("match_video_refresh_rate", this.f10943);
        this.f10944 = zfVar.m10359("enovp", this.f10944);
        this.f10945 = Math.max(zfVar.m10355(this.f10945, "overlay_auto_hide_delay_seconds"), 1);
        m7963(zfVar.m10355(10, "overlay_seek_step_seconds"), false);
        this.f10953 = Math.min(Math.max(zfVar.m10355(this.f10953, "overlay_gesture_top_area_percentage"), 1), 100);
        this.f10960 = m7828(-1, zfVar.m10357("overlay_subtitle_text_color"));
        this.f10967 = m7828(-16777216, zfVar.m10357("overlay_subtitle_background_color"));
        this.f10974 = Math.min(Math.max(zfVar.m10355(this.f10974, "overlay_subtitle_text_size_percentage"), 10), 600);
        this.f10981 = Math.min(Math.max(zfVar.m10355(this.f10981, "overlay_subtitle_bottom_padding_percentage"), 0), 90);
        this.f10989 = m7824(zfVar.m10355(this.f10989, "overlay_subtitle_horizontal_padding_dp"));
        this.f10993 = m7824(zfVar.m10355(this.f10993, "overlay_subtitle_vertical_padding_dp"));
        this.f10994 = m7831(zfVar.m10355(this.f10994, "overlay_toolbar_position_portrait"));
        this.f10996 = m7831(zfVar.m10355(this.f10996, "overlay_toolbar_position_landscape"));
        this.f11021 = zfVar.m10359("overlay_toolbar_single_line_scroll_enabled", this.f11021);
        this.f11047 = zfVar.m10359("acntssm", this.f11047);
        this.f11072 = zfVar.m10359("bcntssm", this.f11072);
        this.f11097 = zfVar.m10359("overlay_toolbar_labels_enabled", this.f11097);
        this.f11119 = zfVar.m10359("overlay_buffering_indicator_enabled", this.f11119);
        this.f11138 = zfVar.m10359("overlay_long_press_seek_enabled", this.f11138);
        this.f10973 = zfVar.m10359("uwtaffsp", this.f10973);
        this.f11049 = zfVar.m10359("arfsdfeasd", this.f11049);
        this.f11040 = zfVar.m10359("mtdfafd", this.f11040);
        String m103586 = zfVar.m10358("sspkgn", this.f10971);
        this.f10971 = m103586;
        if (!TextUtils.isEmpty(m103586)) {
            try {
                if (d43.m4374(context, this.f11287)) {
                    z = "in".equalsIgnoreCase(d43.m4521(context));
                }
            } catch (Throwable unused8) {
            }
            if (!z || d43.m4655(context, this.f10971)) {
                this.f10971 = null;
            }
        }
        this.f11352 = zfVar.m10359("bncce", this.f11352);
        this.f10972 = zfVar.m10358("dbfsns", this.f10972);
        this.f11233 = null;
        this.f11257 = null;
        this.f11214 = null;
        m7941(m7929());
        d43.m4211(zfVar);
    }

    /* renamed from: ۦۡۘ, reason: contains not printable characters */
    public final void m7977(zf zfVar) {
        Integer[] m4558;
        this.f11131 = zfVar.m10359("idm_pref_show_window_overlay", false);
        this.f11148 = zfVar.m10359("idm_pref_combine_notifications_overlay", false);
        this.f11130 = zfVar.m10355(75, "idm_pref_window_width_overlay") << 2;
        this.f11121 = zfVar.m10355(30, "idm_pref_window_height_overlay") << 2;
        this.f11122 = d43.m4435(zfVar.m10355(11, "idm_pref_text_size_overlay") + 1);
        this.f11120 = m7828(-1, zfVar.m10358("idm_pref_overlay_text_color", ""));
        this.f11125 = m7828(-856396746, zfVar.m10358("idm_pref_background_color_overlay", ""));
        this.f11126 = m7828(-863197640, zfVar.m10358("idm_pref_progressbar_color_overlay", ""));
        this.f11123 = d43.m4499(0, zfVar.m10358("idm_pref_horizontal_alignment_overlay", ""));
        this.f11124 = d43.m4499(0, zfVar.m10358("idm_pref_vertical_alignment_overlay", ""));
        this.f11261 = zfVar.m10355(0, "idm_pref_horizontal_offset_overlay") << 2;
        this.f11154 = zfVar.m10355(0, "idm_pref_vertical_offset_overlay") << 2;
        String m10358 = zfVar.m10358("idm_pref_information_shown_window_overlay", "0,1,2,3");
        ArrayList arrayList = this.f11129;
        if (arrayList == null) {
            this.f11129 = new ArrayList();
        } else {
            arrayList.clear();
        }
        if (d43.m4749(m10358) || (m4558 = d43.m4558(m10358)) == null) {
            return;
        }
        for (Integer num : m4558) {
            this.f11129.add(num);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:26:0x0037
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003d  */
    /* renamed from: ۦۡۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7978(android.content.Context r6, i.zf r7) {
        /*
            r5 = this;
            int r0 = r5.f11018
            java.lang.String r1 = "idm_pref_theme"
            java.lang.String r2 = "0"
            java.lang.String r1 = r7.m10358(r1, r2)
            r2 = 0
            int r1 = i.d43.m4499(r2, r1)
            r5.f11017 = r1
            java.lang.String r1 = "folsystm"
            boolean r3 = r5.f11071
            boolean r7 = r7.m10359(r1, r3)
            r5.f11071 = r7
            if (r7 == 0) goto L37
            android.content.res.Resources r6 = r6.getResources()     // Catch: java.lang.Throwable -> L37
            android.content.res.Configuration r6 = r6.getConfiguration()     // Catch: java.lang.Throwable -> L37
            int r6 = r6.uiMode     // Catch: java.lang.Throwable -> L37
            r6 = r6 & 48
            r7 = 32
            if (r6 != r7) goto L30
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L37
            goto L38
        L30:
            r7 = 16
            if (r6 != r7) goto L37
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L37
            goto L38
        L37:
            r6 = 0
        L38:
            int r7 = r5.f11017
            r1 = 1
            if (r6 == 0) goto L57
            r3 = 3
            r4 = 2
            if (r7 == r4) goto L45
            if (r7 == r3) goto L45
            r7 = r2
            goto L46
        L45:
            r7 = r1
        L46:
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L52
            if (r7 == 0) goto L50
            r7 = r3
            goto L57
        L50:
            r7 = r1
            goto L57
        L52:
            if (r7 == 0) goto L56
            r7 = r4
            goto L57
        L56:
            r7 = r2
        L57:
            r5.f11018 = r7
            r5.f11019 = r7
            if (r0 == r7) goto L5e
            r2 = r1
        L5e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i.ox0.m7978(android.content.Context, i.zf):boolean");
    }

    /* renamed from: ۦۡۚ, reason: contains not printable characters */
    public final boolean m7979(Context context) {
        try {
            if (this.f11131 && this.f11130 > 0 && this.f11121 > 0 && d43.m4357(context)) {
                if (!this.f11148) {
                    ArrayList arrayList = this.f11129;
                    if (arrayList != null) {
                        if (arrayList.size() > 0) {
                        }
                    }
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: ۦۤۧۗ, reason: contains not printable characters */
    public final void m7980(int i2, StringPair stringPair) {
        String str;
        nx0 m4566;
        String str2;
        String str3;
        if (stringPair == null || TextUtils.isEmpty(stringPair.getKey())) {
            str = "";
        } else if (TextUtils.isEmpty(stringPair.getVal())) {
            str = stringPair.getKey();
        } else {
            str = stringPair.getKey() + "`~>" + stringPair.getVal();
        }
        if (i2 == 3) {
            this.f10927 = str;
            m4566 = d43.m4566(d43.f4112);
            str2 = this.f10927;
            str3 = "aoapn";
        } else if (i2 == 4) {
            this.f11273 = str;
            m4566 = d43.m4566(d43.f4112);
            str2 = this.f11273;
            str3 = "voapn";
        } else if (i2 != 5) {
            switch (i2) {
                case 96:
                    this.f10957 = str;
                    m4566 = d43.m4566(d43.f4112);
                    str2 = this.f10957;
                    str3 = "apkoapn";
                    break;
                case 97:
                    this.f10955 = str;
                    m4566 = d43.m4566(d43.f4112);
                    str2 = this.f10955;
                    str3 = "zoapn";
                    break;
                case 98:
                    this.f11277 = str;
                    m4566 = d43.m4566(d43.f4112);
                    str2 = this.f11277;
                    str3 = "toapn";
                    break;
                case 99:
                    this.f11264 = str;
                    m4566 = d43.m4566(d43.f4112);
                    str2 = this.f11264;
                    str3 = "foapn";
                    break;
                default:
                    return;
            }
        } else {
            this.f10995 = str;
            m4566 = d43.m4566(d43.f4112);
            str2 = this.f10995;
            str3 = "ioapn";
        }
        m4566.m7590(str3, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0009, code lost:
    
        if (r0 != null) goto L8;
     */
    /* renamed from: ۦۥۖۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7981(boolean z) {
        HashMap hashMap;
        try {
            if (z) {
                hashMap = this.f11135;
                if (hashMap != null) {
                    hashMap.clear();
                }
                m7959("", "", "", "", z);
                return;
            }
            hashMap = this.f11132;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۥۗۗ, reason: contains not printable characters */
    public final boolean m7982(boolean z) {
        int i2 = this.f11305;
        if (i2 != 3) {
            if (z) {
                if (i2 != 2) {
                    return true;
                }
            } else if (i2 != 1) {
                return true;
            }
        }
        return false;
    }
}
