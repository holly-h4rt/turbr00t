package i;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tc3 extends we0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ WorkDatabase_Impl f13969;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc3(WorkDatabase_Impl workDatabase_Impl) {
        super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        this.f13969 = workDatabase_Impl;
    }

    @Override // i.we0
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo9300(n72 n72Var) {
        n72Var.getClass();
    }

    @Override // i.we0
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void mo9301(n72 n72Var) {
        n72Var.getClass();
        da1 m8490 = qe3.m8490();
        p72 mo6558 = n72Var.mo6558("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (mo6558.mo6376()) {
            try {
                m8490.add(mo6558.getText(0));
            } finally {
            }
        }
        y21.m9972(mo6558, null);
        ListIterator listIterator = qe3.m8497(m8490).listIterator(0);
        while (true) {
            ba1 ba1Var = (ba1) listIterator;
            if (!ba1Var.hasNext()) {
                return;
            }
            String str = (String) ba1Var.next();
            if (jj2.m6307(str, "room_fts_content_sync_", false)) {
                uv2.m9558(n72Var, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    @Override // i.we0
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo9302(n72 n72Var) {
        n72Var.getClass();
        uv2.m9558(n72Var, "PRAGMA foreign_keys = ON");
        e31 m3365 = this.f13969.m3365();
        bu2 bu2Var = m3365.f4827;
        bu2Var.getClass();
        p72 mo6558 = n72Var.mo6558("PRAGMA query_only");
        try {
            mo6558.mo6376();
            boolean z = mo6558.getLong(0) != 0;
            y21.m9972(mo6558, null);
            if (!z) {
                uv2.m9558(n72Var, "PRAGMA temp_store = MEMORY");
                uv2.m9558(n72Var, "PRAGMA recursive_triggers = 1");
                uv2.m9558(n72Var, "DROP TABLE IF EXISTS room_table_modification_log");
                uv2.m9558(n72Var, bu2Var.f3429 ? "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)" : jj2.m6308("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                qm qmVar = bu2Var.f3433;
                ReentrantLock reentrantLock = (ReentrantLock) qmVar.f12394;
                reentrantLock.lock();
                try {
                    qmVar.f12392 = true;
                } finally {
                    reentrantLock.unlock();
                }
            }
            synchronized (m3365.f4826) {
            }
        } finally {
        }
    }

    @Override // i.we0
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final rd0 mo9303(n72 n72Var) {
        n72Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("work_spec_id", new nl2("work_spec_id", "TEXT", true, 1, null, 1));
        linkedHashMap.put("prerequisite_id", new nl2("prerequisite_id", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new ol2("WorkSpec", "CASCADE", "CASCADE", qe3.m8502("work_spec_id"), qe3.m8502("id")));
        linkedHashSet.add(new ol2("WorkSpec", "CASCADE", "CASCADE", qe3.m8502("prerequisite_id"), qe3.m8502("id")));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new pl2(qe3.m8502("work_spec_id"), qe3.m8502("ASC"), "index_Dependency_work_spec_id", false));
        linkedHashSet2.add(new pl2(qe3.m8502("prerequisite_id"), qe3.m8502("ASC"), "index_Dependency_prerequisite_id", false));
        ql2 ql2Var = new ql2("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
        ql2 m5042 = e10.m5042(n72Var, "Dependency");
        if (!ql2Var.equals(m5042)) {
            return new rd0((Object) ("Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + ql2Var + "\n Found:\n" + m5042), false);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new nl2("id", "TEXT", true, 1, null, 1));
        linkedHashMap2.put("state", new nl2("state", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("worker_class_name", new nl2("worker_class_name", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("input_merger_class_name", new nl2("input_merger_class_name", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("input", new nl2("input", "BLOB", true, 0, null, 1));
        linkedHashMap2.put("output", new nl2("output", "BLOB", true, 0, null, 1));
        linkedHashMap2.put("initial_delay", new nl2("initial_delay", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("interval_duration", new nl2("interval_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("flex_duration", new nl2("flex_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("run_attempt_count", new nl2("run_attempt_count", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("backoff_policy", new nl2("backoff_policy", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("backoff_delay_duration", new nl2("backoff_delay_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("last_enqueue_time", new nl2("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
        linkedHashMap2.put("minimum_retention_duration", new nl2("minimum_retention_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("schedule_requested_at", new nl2("schedule_requested_at", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("run_in_foreground", new nl2("run_in_foreground", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("out_of_quota_policy", new nl2("out_of_quota_policy", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("period_count", new nl2("period_count", "INTEGER", true, 0, "0", 1));
        linkedHashMap2.put("generation", new nl2("generation", "INTEGER", true, 0, "0", 1));
        linkedHashMap2.put("next_schedule_time_override", new nl2("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
        linkedHashMap2.put("next_schedule_time_override_generation", new nl2("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
        linkedHashMap2.put("stop_reason", new nl2("stop_reason", "INTEGER", true, 0, "-256", 1));
        linkedHashMap2.put("trace_tag", new nl2("trace_tag", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("backoff_on_system_interruptions", new nl2("backoff_on_system_interruptions", "INTEGER", false, 0, null, 1));
        linkedHashMap2.put("required_network_type", new nl2("required_network_type", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("required_network_request", new nl2("required_network_request", "BLOB", true, 0, "x''", 1));
        linkedHashMap2.put("requires_charging", new nl2("requires_charging", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("requires_device_idle", new nl2("requires_device_idle", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("requires_battery_not_low", new nl2("requires_battery_not_low", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("requires_storage_not_low", new nl2("requires_storage_not_low", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("trigger_content_update_delay", new nl2("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("trigger_max_content_delay", new nl2("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("content_uri_triggers", new nl2("content_uri_triggers", "BLOB", true, 0, null, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new pl2(qe3.m8502("schedule_requested_at"), qe3.m8502("ASC"), "index_WorkSpec_schedule_requested_at", false));
        linkedHashSet4.add(new pl2(qe3.m8502("last_enqueue_time"), qe3.m8502("ASC"), "index_WorkSpec_last_enqueue_time", false));
        ql2 ql2Var2 = new ql2("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        ql2 m50422 = e10.m5042(n72Var, "WorkSpec");
        if (!ql2Var2.equals(m50422)) {
            return new rd0((Object) ("WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + ql2Var2 + "\n Found:\n" + m50422), false);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("tag", new nl2("tag", "TEXT", true, 1, null, 1));
        linkedHashMap3.put("work_spec_id", new nl2("work_spec_id", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new ol2("WorkSpec", "CASCADE", "CASCADE", qe3.m8502("work_spec_id"), qe3.m8502("id")));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new pl2(qe3.m8502("work_spec_id"), qe3.m8502("ASC"), "index_WorkTag_work_spec_id", false));
        ql2 ql2Var3 = new ql2("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
        ql2 m50423 = e10.m5042(n72Var, "WorkTag");
        if (!ql2Var3.equals(m50423)) {
            return new rd0((Object) ("WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + ql2Var3 + "\n Found:\n" + m50423), false);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("work_spec_id", new nl2("work_spec_id", "TEXT", true, 1, null, 1));
        linkedHashMap4.put("generation", new nl2("generation", "INTEGER", true, 2, "0", 1));
        linkedHashMap4.put("system_id", new nl2("system_id", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new ol2("WorkSpec", "CASCADE", "CASCADE", qe3.m8502("work_spec_id"), qe3.m8502("id")));
        ql2 ql2Var4 = new ql2("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
        ql2 m50424 = e10.m5042(n72Var, "SystemIdInfo");
        if (!ql2Var4.equals(m50424)) {
            return new rd0((Object) ("SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + ql2Var4 + "\n Found:\n" + m50424), false);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("name", new nl2("name", "TEXT", true, 1, null, 1));
        linkedHashMap5.put("work_spec_id", new nl2("work_spec_id", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new ol2("WorkSpec", "CASCADE", "CASCADE", qe3.m8502("work_spec_id"), qe3.m8502("id")));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        linkedHashSet9.add(new pl2(qe3.m8502("work_spec_id"), qe3.m8502("ASC"), "index_WorkName_work_spec_id", false));
        ql2 ql2Var5 = new ql2("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
        ql2 m50425 = e10.m5042(n72Var, "WorkName");
        if (!ql2Var5.equals(m50425)) {
            return new rd0((Object) ("WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + ql2Var5 + "\n Found:\n" + m50425), false);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("work_spec_id", new nl2("work_spec_id", "TEXT", true, 1, null, 1));
        linkedHashMap6.put("progress", new nl2("progress", "BLOB", true, 0, null, 1));
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        linkedHashSet10.add(new ol2("WorkSpec", "CASCADE", "CASCADE", qe3.m8502("work_spec_id"), qe3.m8502("id")));
        ql2 ql2Var6 = new ql2("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
        ql2 m50426 = e10.m5042(n72Var, "WorkProgress");
        if (!ql2Var6.equals(m50426)) {
            return new rd0((Object) ("WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + ql2Var6 + "\n Found:\n" + m50426), false);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("key", new nl2("key", "TEXT", true, 1, null, 1));
        linkedHashMap7.put("long_value", new nl2("long_value", "INTEGER", false, 0, null, 1));
        ql2 ql2Var7 = new ql2("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
        ql2 m50427 = e10.m5042(n72Var, "Preference");
        if (ql2Var7.equals(m50427)) {
            return new rd0((Object) null, true);
        }
        return new rd0((Object) ("Preference(androidx.work.impl.model.Preference).\n Expected:\n" + ql2Var7 + "\n Found:\n" + m50427), false);
    }

    @Override // i.we0
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo9304(n72 n72Var) {
        n72Var.getClass();
        uv2.m9558(n72Var, "DROP TABLE IF EXISTS `Dependency`");
        uv2.m9558(n72Var, "DROP TABLE IF EXISTS `WorkSpec`");
        uv2.m9558(n72Var, "DROP TABLE IF EXISTS `WorkTag`");
        uv2.m9558(n72Var, "DROP TABLE IF EXISTS `SystemIdInfo`");
        uv2.m9558(n72Var, "DROP TABLE IF EXISTS `WorkName`");
        uv2.m9558(n72Var, "DROP TABLE IF EXISTS `WorkProgress`");
        uv2.m9558(n72Var, "DROP TABLE IF EXISTS `Preference`");
    }

    @Override // i.we0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo9305(n72 n72Var) {
        n72Var.getClass();
        uv2.m9558(n72Var, "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        uv2.m9558(n72Var, "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        uv2.m9558(n72Var, "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        uv2.m9558(n72Var, "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        uv2.m9558(n72Var, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        uv2.m9558(n72Var, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        uv2.m9558(n72Var, "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        uv2.m9558(n72Var, "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        uv2.m9558(n72Var, "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        uv2.m9558(n72Var, "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        uv2.m9558(n72Var, "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        uv2.m9558(n72Var, "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        uv2.m9558(n72Var, "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        uv2.m9558(n72Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        uv2.m9558(n72Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')");
    }

    @Override // i.we0
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo9306(n72 n72Var) {
        n72Var.getClass();
    }
}
