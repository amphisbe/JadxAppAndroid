package S1;

import C1.v;
import C1.w;
import C1.x;
import androidx.core.app.NotificationCompat;
import androidx.work.impl.WorkDatabase_Impl;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase_Impl;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7210c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f7211d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ChuckerDatabase_Impl chuckerDatabase_Impl) {
        super(9, 0);
        this.f7211d = chuckerDatabase_Impl;
    }

    @Override // C1.w
    public final void b(H1.c cVar) {
        switch (this.f7210c) {
            case 0:
                cVar.l("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.l("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
                cVar.l("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
                cVar.l("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
                cVar.l("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                cVar.l("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
                cVar.l("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.l("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
                cVar.l("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.l("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.l("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
                cVar.l("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.l("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                cVar.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                cVar.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
                break;
            default:
                cVar.l("CREATE TABLE IF NOT EXISTS `transactions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `requestDate` INTEGER, `responseDate` INTEGER, `tookMs` INTEGER, `protocol` TEXT, `method` TEXT, `url` TEXT, `host` TEXT, `path` TEXT, `scheme` TEXT, `responseTlsVersion` TEXT, `responseCipherSuite` TEXT, `requestPayloadSize` INTEGER, `requestContentType` TEXT, `requestHeaders` TEXT, `requestHeadersSize` INTEGER, `requestBody` TEXT, `isRequestBodyEncoded` INTEGER NOT NULL, `responseCode` INTEGER, `responseMessage` TEXT, `error` TEXT, `responsePayloadSize` INTEGER, `responseContentType` TEXT, `responseHeaders` TEXT, `responseHeadersSize` INTEGER, `responseBody` TEXT, `isResponseBodyEncoded` INTEGER NOT NULL, `responseImageData` BLOB, `graphQlDetected` INTEGER NOT NULL, `graphQlOperationName` TEXT)");
                cVar.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                cVar.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ac72c06b37efb89e6417a7707016d4f5')");
                break;
        }
    }

    @Override // C1.w
    public final void d(H1.c db2) {
        v vVar = this.f7211d;
        switch (this.f7210c) {
            case 0:
                db2.l("DROP TABLE IF EXISTS `Dependency`");
                db2.l("DROP TABLE IF EXISTS `WorkSpec`");
                db2.l("DROP TABLE IF EXISTS `WorkTag`");
                db2.l("DROP TABLE IF EXISTS `SystemIdInfo`");
                db2.l("DROP TABLE IF EXISTS `WorkName`");
                db2.l("DROP TABLE IF EXISTS `WorkProgress`");
                db2.l("DROP TABLE IF EXISTS `Preference`");
                int i7 = WorkDatabase_Impl.f10389v;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) vVar;
                ArrayList arrayList = workDatabase_Impl.f822g;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        ((f) workDatabase_Impl.f822g.get(i9)).getClass();
                        Intrinsics.checkNotNullParameter(db2, "db");
                    }
                }
                break;
            default:
                db2.l("DROP TABLE IF EXISTS `transactions`");
                ArrayList arrayList2 = ((ChuckerDatabase_Impl) vVar).f822g;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((f) it.next()).getClass();
                        Intrinsics.checkNotNullParameter(db2, "db");
                    }
                }
                break;
        }
    }

    @Override // C1.w
    public final void h(H1.c db2) {
        v vVar = this.f7211d;
        switch (this.f7210c) {
            case 0:
                int i7 = WorkDatabase_Impl.f10389v;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) vVar;
                ArrayList arrayList = workDatabase_Impl.f822g;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        ((f) workDatabase_Impl.f822g.get(i9)).getClass();
                        Intrinsics.checkNotNullParameter(db2, "db");
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((ChuckerDatabase_Impl) vVar).f822g;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((f) it.next()).getClass();
                        Intrinsics.checkNotNullParameter(db2, "db");
                    }
                }
                break;
        }
    }

    @Override // C1.w
    public final void j(H1.c cVar) {
        switch (this.f7210c) {
            case 0:
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f7211d;
                int i7 = WorkDatabase_Impl.f10389v;
                workDatabase_Impl.f816a = cVar;
                cVar.l("PRAGMA foreign_keys = ON");
                ((WorkDatabase_Impl) this.f7211d).k(cVar);
                ArrayList arrayList = ((WorkDatabase_Impl) this.f7211d).f822g;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        ((f) ((WorkDatabase_Impl) this.f7211d).f822g.get(i9)).getClass();
                        f.a(cVar);
                    }
                }
                break;
            default:
                ((ChuckerDatabase_Impl) this.f7211d).f816a = cVar;
                ((ChuckerDatabase_Impl) this.f7211d).k(cVar);
                ArrayList arrayList2 = ((ChuckerDatabase_Impl) this.f7211d).f822g;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((f) it.next()).getClass();
                        f.a(cVar);
                    }
                }
                break;
        }
    }

    @Override // C1.w
    public final void k(H1.c cVar) {
        switch (this.f7210c) {
            case 0:
                com.bumptech.glide.d.u(cVar);
                break;
            default:
                com.bumptech.glide.d.u(cVar);
                break;
        }
    }

    @Override // C1.w
    public final x m(H1.c cVar) {
        switch (this.f7210c) {
            case 0:
                HashMap map = new HashMap(2);
                map.put("work_spec_id", new E1.b(1, "work_spec_id", "TEXT", null, true, 1));
                map.put("prerequisite_id", new E1.b(2, "prerequisite_id", "TEXT", null, true, 1));
                HashSet hashSet = new HashSet(2);
                hashSet.add(new E1.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                hashSet.add(new E1.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new E1.e("index_Dependency_work_spec_id", Arrays.asList("work_spec_id")));
                hashSet2.add(new E1.e("index_Dependency_prerequisite_id", Arrays.asList("prerequisite_id")));
                E1.f fVar = new E1.f("Dependency", map, hashSet, hashSet2);
                E1.f fVarA = E1.f.a(cVar, "Dependency");
                if (fVar.equals(fVarA)) {
                    HashMap map2 = new HashMap(25);
                    map2.put("id", new E1.b(1, "id", "TEXT", null, true, 1));
                    map2.put("state", new E1.b(0, "state", "INTEGER", null, true, 1));
                    map2.put("worker_class_name", new E1.b(0, "worker_class_name", "TEXT", null, true, 1));
                    map2.put("input_merger_class_name", new E1.b(0, "input_merger_class_name", "TEXT", null, false, 1));
                    map2.put("input", new E1.b(0, "input", "BLOB", null, true, 1));
                    map2.put("output", new E1.b(0, "output", "BLOB", null, true, 1));
                    map2.put("initial_delay", new E1.b(0, "initial_delay", "INTEGER", null, true, 1));
                    map2.put("interval_duration", new E1.b(0, "interval_duration", "INTEGER", null, true, 1));
                    map2.put("flex_duration", new E1.b(0, "flex_duration", "INTEGER", null, true, 1));
                    map2.put("run_attempt_count", new E1.b(0, "run_attempt_count", "INTEGER", null, true, 1));
                    map2.put("backoff_policy", new E1.b(0, "backoff_policy", "INTEGER", null, true, 1));
                    map2.put("backoff_delay_duration", new E1.b(0, "backoff_delay_duration", "INTEGER", null, true, 1));
                    map2.put("period_start_time", new E1.b(0, "period_start_time", "INTEGER", null, true, 1));
                    map2.put("minimum_retention_duration", new E1.b(0, "minimum_retention_duration", "INTEGER", null, true, 1));
                    map2.put("schedule_requested_at", new E1.b(0, "schedule_requested_at", "INTEGER", null, true, 1));
                    map2.put("run_in_foreground", new E1.b(0, "run_in_foreground", "INTEGER", null, true, 1));
                    map2.put("out_of_quota_policy", new E1.b(0, "out_of_quota_policy", "INTEGER", null, true, 1));
                    map2.put("required_network_type", new E1.b(0, "required_network_type", "INTEGER", null, false, 1));
                    map2.put("requires_charging", new E1.b(0, "requires_charging", "INTEGER", null, true, 1));
                    map2.put("requires_device_idle", new E1.b(0, "requires_device_idle", "INTEGER", null, true, 1));
                    map2.put("requires_battery_not_low", new E1.b(0, "requires_battery_not_low", "INTEGER", null, true, 1));
                    map2.put("requires_storage_not_low", new E1.b(0, "requires_storage_not_low", "INTEGER", null, true, 1));
                    map2.put("trigger_content_update_delay", new E1.b(0, "trigger_content_update_delay", "INTEGER", null, true, 1));
                    map2.put("trigger_max_content_delay", new E1.b(0, "trigger_max_content_delay", "INTEGER", null, true, 1));
                    map2.put("content_uri_triggers", new E1.b(0, "content_uri_triggers", "BLOB", null, false, 1));
                    HashSet hashSet3 = new HashSet(0);
                    HashSet hashSet4 = new HashSet(2);
                    hashSet4.add(new E1.e("index_WorkSpec_schedule_requested_at", Arrays.asList("schedule_requested_at")));
                    hashSet4.add(new E1.e("index_WorkSpec_period_start_time", Arrays.asList("period_start_time")));
                    E1.f fVar2 = new E1.f("WorkSpec", map2, hashSet3, hashSet4);
                    E1.f fVarA2 = E1.f.a(cVar, "WorkSpec");
                    if (fVar2.equals(fVarA2)) {
                        HashMap map3 = new HashMap(2);
                        map3.put(ITTVideoEngineEventSource.KEY_TAG, new E1.b(1, ITTVideoEngineEventSource.KEY_TAG, "TEXT", null, true, 1));
                        map3.put("work_spec_id", new E1.b(2, "work_spec_id", "TEXT", null, true, 1));
                        HashSet hashSet5 = new HashSet(1);
                        hashSet5.add(new E1.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                        HashSet hashSet6 = new HashSet(1);
                        hashSet6.add(new E1.e("index_WorkTag_work_spec_id", Arrays.asList("work_spec_id")));
                        E1.f fVar3 = new E1.f("WorkTag", map3, hashSet5, hashSet6);
                        E1.f fVarA3 = E1.f.a(cVar, "WorkTag");
                        if (fVar3.equals(fVarA3)) {
                            HashMap map4 = new HashMap(2);
                            map4.put("work_spec_id", new E1.b(1, "work_spec_id", "TEXT", null, true, 1));
                            map4.put("system_id", new E1.b(0, "system_id", "INTEGER", null, true, 1));
                            HashSet hashSet7 = new HashSet(1);
                            hashSet7.add(new E1.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                            E1.f fVar4 = new E1.f("SystemIdInfo", map4, hashSet7, new HashSet(0));
                            E1.f fVarA4 = E1.f.a(cVar, "SystemIdInfo");
                            if (fVar4.equals(fVarA4)) {
                                HashMap map5 = new HashMap(2);
                                map5.put("name", new E1.b(1, "name", "TEXT", null, true, 1));
                                map5.put("work_spec_id", new E1.b(2, "work_spec_id", "TEXT", null, true, 1));
                                HashSet hashSet8 = new HashSet(1);
                                hashSet8.add(new E1.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                                HashSet hashSet9 = new HashSet(1);
                                hashSet9.add(new E1.e("index_WorkName_work_spec_id", Arrays.asList("work_spec_id")));
                                E1.f fVar5 = new E1.f("WorkName", map5, hashSet8, hashSet9);
                                E1.f fVarA5 = E1.f.a(cVar, "WorkName");
                                if (fVar5.equals(fVarA5)) {
                                    HashMap map6 = new HashMap(2);
                                    map6.put("work_spec_id", new E1.b(1, "work_spec_id", "TEXT", null, true, 1));
                                    map6.put(NotificationCompat.CATEGORY_PROGRESS, new E1.b(0, NotificationCompat.CATEGORY_PROGRESS, "BLOB", null, true, 1));
                                    HashSet hashSet10 = new HashSet(1);
                                    hashSet10.add(new E1.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                                    E1.f fVar6 = new E1.f("WorkProgress", map6, hashSet10, new HashSet(0));
                                    E1.f fVarA6 = E1.f.a(cVar, "WorkProgress");
                                    if (fVar6.equals(fVarA6)) {
                                        HashMap map7 = new HashMap(2);
                                        map7.put("key", new E1.b(1, "key", "TEXT", null, true, 1));
                                        map7.put("long_value", new E1.b(0, "long_value", "INTEGER", null, false, 1));
                                        E1.f fVar7 = new E1.f("Preference", map7, new HashSet(0), new HashSet(0));
                                        E1.f fVarA7 = E1.f.a(cVar, "Preference");
                                        if (!fVar7.equals(fVarA7)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            default:
                HashMap map8 = new HashMap(30);
                map8.put("id", new E1.b(1, "id", "INTEGER", null, true, 1));
                map8.put("requestDate", new E1.b(0, "requestDate", "INTEGER", null, false, 1));
                map8.put("responseDate", new E1.b(0, "responseDate", "INTEGER", null, false, 1));
                map8.put("tookMs", new E1.b(0, "tookMs", "INTEGER", null, false, 1));
                map8.put("protocol", new E1.b(0, "protocol", "TEXT", null, false, 1));
                map8.put("method", new E1.b(0, "method", "TEXT", null, false, 1));
                map8.put("url", new E1.b(0, "url", "TEXT", null, false, 1));
                map8.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, new E1.b(0, TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, "TEXT", null, false, 1));
                map8.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, new E1.b(0, MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "TEXT", null, false, 1));
                map8.put("scheme", new E1.b(0, "scheme", "TEXT", null, false, 1));
                map8.put("responseTlsVersion", new E1.b(0, "responseTlsVersion", "TEXT", null, false, 1));
                map8.put("responseCipherSuite", new E1.b(0, "responseCipherSuite", "TEXT", null, false, 1));
                map8.put("requestPayloadSize", new E1.b(0, "requestPayloadSize", "INTEGER", null, false, 1));
                map8.put("requestContentType", new E1.b(0, "requestContentType", "TEXT", null, false, 1));
                map8.put("requestHeaders", new E1.b(0, "requestHeaders", "TEXT", null, false, 1));
                map8.put("requestHeadersSize", new E1.b(0, "requestHeadersSize", "INTEGER", null, false, 1));
                map8.put("requestBody", new E1.b(0, "requestBody", "TEXT", null, false, 1));
                map8.put("isRequestBodyEncoded", new E1.b(0, "isRequestBodyEncoded", "INTEGER", null, true, 1));
                map8.put("responseCode", new E1.b(0, "responseCode", "INTEGER", null, false, 1));
                map8.put("responseMessage", new E1.b(0, "responseMessage", "TEXT", null, false, 1));
                map8.put("error", new E1.b(0, "error", "TEXT", null, false, 1));
                map8.put("responsePayloadSize", new E1.b(0, "responsePayloadSize", "INTEGER", null, false, 1));
                map8.put("responseContentType", new E1.b(0, "responseContentType", "TEXT", null, false, 1));
                map8.put("responseHeaders", new E1.b(0, "responseHeaders", "TEXT", null, false, 1));
                map8.put("responseHeadersSize", new E1.b(0, "responseHeadersSize", "INTEGER", null, false, 1));
                map8.put("responseBody", new E1.b(0, "responseBody", "TEXT", null, false, 1));
                map8.put("isResponseBodyEncoded", new E1.b(0, "isResponseBodyEncoded", "INTEGER", null, true, 1));
                map8.put("responseImageData", new E1.b(0, "responseImageData", "BLOB", null, false, 1));
                map8.put("graphQlDetected", new E1.b(0, "graphQlDetected", "INTEGER", null, true, 1));
                map8.put("graphQlOperationName", new E1.b(0, "graphQlOperationName", "TEXT", null, false, 1));
                E1.f fVar8 = new E1.f("transactions", map8, new HashSet(0), new HashSet(0));
                E1.f fVarA8 = E1.f.a(cVar, "transactions");
                if (!fVar8.equals(fVarA8)) {
                }
                break;
        }
        return new x(true, (String) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(WorkDatabase_Impl workDatabase_Impl) {
        super(12, 0);
        this.f7211d = workDatabase_Impl;
    }
}
