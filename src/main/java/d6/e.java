package D6;

import C1.z;
import Fa.h;
import H1.k;
import Va.D;
import Va.j;
import a.AbstractC0687a;
import a2.C0697b;
import android.database.Cursor;
import android.util.Log;
import androidx.work.i;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import n6.C4034b;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f1496i;

    public e(WorkDatabase_Impl database) {
        this.f1488a = database;
        Intrinsics.checkNotNullParameter(database, "database");
        this.f1489b = new C0697b(database, 5);
        this.f1490c = new a2.e(database, 3);
        this.f1491d = new a2.e(database, 4);
        this.f1492e = new a2.e(database, 5);
        this.f1493f = new a2.e(database, 6);
        this.f1494g = new a2.e(database, 7);
        this.f1495h = new a2.e(database, 8);
        this.f1496i = new a2.e(database, 9);
        new a2.e(database, 10);
    }

    public static void m(String str, JSONObject jSONObject) {
        StringBuilder sbB = AbstractC4428f.b(str);
        sbB.append(jSONObject.toString());
        String string = sbB.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", string, null);
        }
    }

    public e a(InterfaceC3817l descriptor, List typeParameterProtos, Fa.f nameResolver, Fa.g typeTable, h versionRequirementTable, Fa.a version) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(typeParameterProtos, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(version, "metadataVersion");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(version, "version");
        int i7 = version.f3030b;
        return new e((j) this.f1488a, nameResolver, descriptor, typeTable, ((i7 != 1 || version.f3031c < 4) && i7 <= 1) ? (h) this.f1492e : versionRequirementTable, version, (Ba.h) this.f1494g, (D) this.f1495h, typeParameterProtos);
    }

    public ArrayList c() throws Throwable {
        z zVar;
        z zVarA = z.a(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?");
        zVarA.E(1, 200);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            int iM = com.bumptech.glide.c.m(cursorS0, "required_network_type");
            int iM2 = com.bumptech.glide.c.m(cursorS0, "requires_charging");
            int iM3 = com.bumptech.glide.c.m(cursorS0, "requires_device_idle");
            int iM4 = com.bumptech.glide.c.m(cursorS0, "requires_battery_not_low");
            int iM5 = com.bumptech.glide.c.m(cursorS0, "requires_storage_not_low");
            int iM6 = com.bumptech.glide.c.m(cursorS0, "trigger_content_update_delay");
            int iM7 = com.bumptech.glide.c.m(cursorS0, "trigger_max_content_delay");
            int iM8 = com.bumptech.glide.c.m(cursorS0, "content_uri_triggers");
            int iM9 = com.bumptech.glide.c.m(cursorS0, "id");
            int iM10 = com.bumptech.glide.c.m(cursorS0, "state");
            int iM11 = com.bumptech.glide.c.m(cursorS0, "worker_class_name");
            int iM12 = com.bumptech.glide.c.m(cursorS0, "input_merger_class_name");
            int iM13 = com.bumptech.glide.c.m(cursorS0, "input");
            int iM14 = com.bumptech.glide.c.m(cursorS0, "output");
            zVar = zVarA;
            try {
                int iM15 = com.bumptech.glide.c.m(cursorS0, "initial_delay");
                int iM16 = com.bumptech.glide.c.m(cursorS0, "interval_duration");
                int iM17 = com.bumptech.glide.c.m(cursorS0, "flex_duration");
                int iM18 = com.bumptech.glide.c.m(cursorS0, "run_attempt_count");
                int iM19 = com.bumptech.glide.c.m(cursorS0, "backoff_policy");
                int iM20 = com.bumptech.glide.c.m(cursorS0, "backoff_delay_duration");
                int iM21 = com.bumptech.glide.c.m(cursorS0, "period_start_time");
                int iM22 = com.bumptech.glide.c.m(cursorS0, "minimum_retention_duration");
                int iM23 = com.bumptech.glide.c.m(cursorS0, "schedule_requested_at");
                int iM24 = com.bumptech.glide.c.m(cursorS0, "run_in_foreground");
                int iM25 = com.bumptech.glide.c.m(cursorS0, "out_of_quota_policy");
                int i7 = iM14;
                ArrayList arrayList = new ArrayList(cursorS0.getCount());
                while (cursorS0.moveToNext()) {
                    String string = cursorS0.getString(iM9);
                    int i9 = iM9;
                    String string2 = cursorS0.getString(iM11);
                    int i10 = iM11;
                    androidx.work.c cVar = new androidx.work.c();
                    int i11 = iM;
                    cVar.f10366a = AbstractC0687a.n(cursorS0.getInt(iM));
                    cVar.f10367b = cursorS0.getInt(iM2) != 0;
                    cVar.f10368c = cursorS0.getInt(iM3) != 0;
                    cVar.f10369d = cursorS0.getInt(iM4) != 0;
                    cVar.f10370e = cursorS0.getInt(iM5) != 0;
                    int i12 = iM2;
                    int i13 = iM3;
                    cVar.f10371f = cursorS0.getLong(iM6);
                    cVar.f10372g = cursorS0.getLong(iM7);
                    cVar.f10373h = AbstractC0687a.d(cursorS0.getBlob(iM8));
                    a2.j jVar = new a2.j(string, string2);
                    jVar.f9085b = AbstractC0687a.p(cursorS0.getInt(iM10));
                    jVar.f9087d = cursorS0.getString(iM12);
                    jVar.f9088e = i.a(cursorS0.getBlob(iM13));
                    int i14 = i7;
                    jVar.f9089f = i.a(cursorS0.getBlob(i14));
                    int i15 = iM13;
                    int i16 = iM15;
                    jVar.f9090g = cursorS0.getLong(i16);
                    int i17 = iM4;
                    int i18 = iM16;
                    jVar.f9091h = cursorS0.getLong(i18);
                    int i19 = iM17;
                    jVar.f9092i = cursorS0.getLong(i19);
                    int i20 = iM18;
                    jVar.k = cursorS0.getInt(i20);
                    int i21 = iM19;
                    jVar.f9093l = AbstractC0687a.m(cursorS0.getInt(i21));
                    int i22 = iM20;
                    jVar.f9094m = cursorS0.getLong(i22);
                    int i23 = iM21;
                    jVar.f9095n = cursorS0.getLong(i23);
                    int i24 = iM22;
                    jVar.f9096o = cursorS0.getLong(i24);
                    int i25 = iM23;
                    jVar.f9097p = cursorS0.getLong(i25);
                    int i26 = iM24;
                    jVar.f9098q = cursorS0.getInt(i26) != 0;
                    int i27 = iM25;
                    jVar.f9099r = AbstractC0687a.o(cursorS0.getInt(i27));
                    jVar.j = cVar;
                    arrayList.add(jVar);
                    i7 = i14;
                    iM2 = i12;
                    iM15 = i16;
                    iM16 = i18;
                    iM20 = i22;
                    iM21 = i23;
                    iM24 = i26;
                    iM11 = i10;
                    iM = i11;
                    iM25 = i27;
                    iM23 = i25;
                    iM13 = i15;
                    iM9 = i9;
                    iM3 = i13;
                    iM22 = i24;
                    iM4 = i17;
                    iM17 = i19;
                    iM18 = i20;
                    iM19 = i21;
                }
                cursorS0.close();
                zVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorS0.close();
                zVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            zVar = zVarA;
        }
    }

    public c d(int i7) {
        c cVar = null;
        try {
            if (!AbstractC4428f.a(2, i7)) {
                JSONObject jSONObjectA = ((a) this.f1492e).a();
                if (jSONObjectA != null) {
                    c cVarT = ((A4.i) this.f1490c).t(jSONObjectA);
                    m("Loaded cached settings: ", jSONObjectA);
                    ((C4034b) this.f1491d).getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (AbstractC4428f.a(3, i7) || cVarT.f1482c >= jCurrentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            cVar = cVarT;
                        } catch (Exception e2) {
                            e = e2;
                            cVar = cVarT;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                        }
                    } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
        } catch (Exception e10) {
            e = e10;
        }
        return cVar;
    }

    public ArrayList e(int i7) throws Throwable {
        z zVar;
        z zVarA = z.a(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        zVarA.E(1, i7);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            int iM = com.bumptech.glide.c.m(cursorS0, "required_network_type");
            int iM2 = com.bumptech.glide.c.m(cursorS0, "requires_charging");
            int iM3 = com.bumptech.glide.c.m(cursorS0, "requires_device_idle");
            int iM4 = com.bumptech.glide.c.m(cursorS0, "requires_battery_not_low");
            int iM5 = com.bumptech.glide.c.m(cursorS0, "requires_storage_not_low");
            int iM6 = com.bumptech.glide.c.m(cursorS0, "trigger_content_update_delay");
            int iM7 = com.bumptech.glide.c.m(cursorS0, "trigger_max_content_delay");
            int iM8 = com.bumptech.glide.c.m(cursorS0, "content_uri_triggers");
            int iM9 = com.bumptech.glide.c.m(cursorS0, "id");
            int iM10 = com.bumptech.glide.c.m(cursorS0, "state");
            int iM11 = com.bumptech.glide.c.m(cursorS0, "worker_class_name");
            int iM12 = com.bumptech.glide.c.m(cursorS0, "input_merger_class_name");
            int iM13 = com.bumptech.glide.c.m(cursorS0, "input");
            int iM14 = com.bumptech.glide.c.m(cursorS0, "output");
            zVar = zVarA;
            try {
                int iM15 = com.bumptech.glide.c.m(cursorS0, "initial_delay");
                int iM16 = com.bumptech.glide.c.m(cursorS0, "interval_duration");
                int iM17 = com.bumptech.glide.c.m(cursorS0, "flex_duration");
                int iM18 = com.bumptech.glide.c.m(cursorS0, "run_attempt_count");
                int iM19 = com.bumptech.glide.c.m(cursorS0, "backoff_policy");
                int iM20 = com.bumptech.glide.c.m(cursorS0, "backoff_delay_duration");
                int iM21 = com.bumptech.glide.c.m(cursorS0, "period_start_time");
                int iM22 = com.bumptech.glide.c.m(cursorS0, "minimum_retention_duration");
                int iM23 = com.bumptech.glide.c.m(cursorS0, "schedule_requested_at");
                int iM24 = com.bumptech.glide.c.m(cursorS0, "run_in_foreground");
                int iM25 = com.bumptech.glide.c.m(cursorS0, "out_of_quota_policy");
                int i9 = iM14;
                ArrayList arrayList = new ArrayList(cursorS0.getCount());
                while (cursorS0.moveToNext()) {
                    String string = cursorS0.getString(iM9);
                    int i10 = iM9;
                    String string2 = cursorS0.getString(iM11);
                    int i11 = iM11;
                    androidx.work.c cVar = new androidx.work.c();
                    int i12 = iM;
                    cVar.f10366a = AbstractC0687a.n(cursorS0.getInt(iM));
                    cVar.f10367b = cursorS0.getInt(iM2) != 0;
                    cVar.f10368c = cursorS0.getInt(iM3) != 0;
                    cVar.f10369d = cursorS0.getInt(iM4) != 0;
                    cVar.f10370e = cursorS0.getInt(iM5) != 0;
                    int i13 = iM2;
                    int i14 = iM3;
                    cVar.f10371f = cursorS0.getLong(iM6);
                    cVar.f10372g = cursorS0.getLong(iM7);
                    cVar.f10373h = AbstractC0687a.d(cursorS0.getBlob(iM8));
                    a2.j jVar = new a2.j(string, string2);
                    jVar.f9085b = AbstractC0687a.p(cursorS0.getInt(iM10));
                    jVar.f9087d = cursorS0.getString(iM12);
                    jVar.f9088e = i.a(cursorS0.getBlob(iM13));
                    int i15 = i9;
                    jVar.f9089f = i.a(cursorS0.getBlob(i15));
                    int i16 = iM15;
                    int i17 = iM13;
                    jVar.f9090g = cursorS0.getLong(i16);
                    int i18 = iM4;
                    int i19 = iM16;
                    jVar.f9091h = cursorS0.getLong(i19);
                    int i20 = iM17;
                    jVar.f9092i = cursorS0.getLong(i20);
                    int i21 = iM18;
                    jVar.k = cursorS0.getInt(i21);
                    int i22 = iM19;
                    jVar.f9093l = AbstractC0687a.m(cursorS0.getInt(i22));
                    int i23 = iM20;
                    jVar.f9094m = cursorS0.getLong(i23);
                    int i24 = iM21;
                    jVar.f9095n = cursorS0.getLong(i24);
                    int i25 = iM22;
                    jVar.f9096o = cursorS0.getLong(i25);
                    int i26 = iM23;
                    jVar.f9097p = cursorS0.getLong(i26);
                    int i27 = iM24;
                    jVar.f9098q = cursorS0.getInt(i27) != 0;
                    int i28 = iM25;
                    jVar.f9099r = AbstractC0687a.o(cursorS0.getInt(i28));
                    jVar.j = cVar;
                    arrayList.add(jVar);
                    i9 = i15;
                    iM2 = i13;
                    iM24 = i27;
                    iM9 = i10;
                    iM11 = i11;
                    iM = i12;
                    iM25 = i28;
                    iM13 = i17;
                    iM15 = i16;
                    iM16 = i19;
                    iM20 = i23;
                    iM21 = i24;
                    iM23 = i26;
                    iM3 = i14;
                    iM22 = i25;
                    iM4 = i18;
                    iM17 = i20;
                    iM18 = i21;
                    iM19 = i22;
                }
                cursorS0.close();
                zVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorS0.close();
                zVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            zVar = zVarA;
        }
    }

    public ArrayList f() throws Throwable {
        z zVar;
        int iM;
        int iM2;
        int iM3;
        int iM4;
        int iM5;
        int iM6;
        int iM7;
        int iM8;
        int iM9;
        int iM10;
        int iM11;
        int iM12;
        int iM13;
        int iM14;
        z zVarA = z.a(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            iM = com.bumptech.glide.c.m(cursorS0, "required_network_type");
            iM2 = com.bumptech.glide.c.m(cursorS0, "requires_charging");
            iM3 = com.bumptech.glide.c.m(cursorS0, "requires_device_idle");
            iM4 = com.bumptech.glide.c.m(cursorS0, "requires_battery_not_low");
            iM5 = com.bumptech.glide.c.m(cursorS0, "requires_storage_not_low");
            iM6 = com.bumptech.glide.c.m(cursorS0, "trigger_content_update_delay");
            iM7 = com.bumptech.glide.c.m(cursorS0, "trigger_max_content_delay");
            iM8 = com.bumptech.glide.c.m(cursorS0, "content_uri_triggers");
            iM9 = com.bumptech.glide.c.m(cursorS0, "id");
            iM10 = com.bumptech.glide.c.m(cursorS0, "state");
            iM11 = com.bumptech.glide.c.m(cursorS0, "worker_class_name");
            iM12 = com.bumptech.glide.c.m(cursorS0, "input_merger_class_name");
            iM13 = com.bumptech.glide.c.m(cursorS0, "input");
            iM14 = com.bumptech.glide.c.m(cursorS0, "output");
            zVar = zVarA;
        } catch (Throwable th) {
            th = th;
            zVar = zVarA;
        }
        try {
            int iM15 = com.bumptech.glide.c.m(cursorS0, "initial_delay");
            int iM16 = com.bumptech.glide.c.m(cursorS0, "interval_duration");
            int iM17 = com.bumptech.glide.c.m(cursorS0, "flex_duration");
            int iM18 = com.bumptech.glide.c.m(cursorS0, "run_attempt_count");
            int iM19 = com.bumptech.glide.c.m(cursorS0, "backoff_policy");
            int iM20 = com.bumptech.glide.c.m(cursorS0, "backoff_delay_duration");
            int iM21 = com.bumptech.glide.c.m(cursorS0, "period_start_time");
            int iM22 = com.bumptech.glide.c.m(cursorS0, "minimum_retention_duration");
            int iM23 = com.bumptech.glide.c.m(cursorS0, "schedule_requested_at");
            int iM24 = com.bumptech.glide.c.m(cursorS0, "run_in_foreground");
            int iM25 = com.bumptech.glide.c.m(cursorS0, "out_of_quota_policy");
            int i7 = iM14;
            ArrayList arrayList = new ArrayList(cursorS0.getCount());
            while (cursorS0.moveToNext()) {
                String string = cursorS0.getString(iM9);
                int i9 = iM9;
                String string2 = cursorS0.getString(iM11);
                int i10 = iM11;
                androidx.work.c cVar = new androidx.work.c();
                int i11 = iM;
                cVar.f10366a = AbstractC0687a.n(cursorS0.getInt(iM));
                cVar.f10367b = cursorS0.getInt(iM2) != 0;
                cVar.f10368c = cursorS0.getInt(iM3) != 0;
                cVar.f10369d = cursorS0.getInt(iM4) != 0;
                cVar.f10370e = cursorS0.getInt(iM5) != 0;
                int i12 = iM2;
                int i13 = iM3;
                cVar.f10371f = cursorS0.getLong(iM6);
                cVar.f10372g = cursorS0.getLong(iM7);
                cVar.f10373h = AbstractC0687a.d(cursorS0.getBlob(iM8));
                a2.j jVar = new a2.j(string, string2);
                jVar.f9085b = AbstractC0687a.p(cursorS0.getInt(iM10));
                jVar.f9087d = cursorS0.getString(iM12);
                jVar.f9088e = i.a(cursorS0.getBlob(iM13));
                int i14 = i7;
                jVar.f9089f = i.a(cursorS0.getBlob(i14));
                int i15 = iM13;
                int i16 = iM15;
                jVar.f9090g = cursorS0.getLong(i16);
                int i17 = iM4;
                int i18 = iM16;
                jVar.f9091h = cursorS0.getLong(i18);
                int i19 = iM17;
                jVar.f9092i = cursorS0.getLong(i19);
                int i20 = iM18;
                jVar.k = cursorS0.getInt(i20);
                int i21 = iM19;
                jVar.f9093l = AbstractC0687a.m(cursorS0.getInt(i21));
                int i22 = iM20;
                jVar.f9094m = cursorS0.getLong(i22);
                int i23 = iM21;
                jVar.f9095n = cursorS0.getLong(i23);
                int i24 = iM22;
                jVar.f9096o = cursorS0.getLong(i24);
                int i25 = iM23;
                jVar.f9097p = cursorS0.getLong(i25);
                int i26 = iM24;
                jVar.f9098q = cursorS0.getInt(i26) != 0;
                int i27 = iM25;
                jVar.f9099r = AbstractC0687a.o(cursorS0.getInt(i27));
                jVar.j = cVar;
                arrayList.add(jVar);
                i7 = i14;
                iM2 = i12;
                iM15 = i16;
                iM16 = i18;
                iM20 = i22;
                iM21 = i23;
                iM24 = i26;
                iM11 = i10;
                iM = i11;
                iM25 = i27;
                iM23 = i25;
                iM13 = i15;
                iM9 = i9;
                iM3 = i13;
                iM22 = i24;
                iM4 = i17;
                iM17 = i19;
                iM18 = i20;
                iM19 = i21;
            }
            cursorS0.close();
            zVar.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorS0.close();
            zVar.release();
            throw th;
        }
    }

    public ArrayList g() {
        z zVar;
        int iM;
        int iM2;
        int iM3;
        int iM4;
        int iM5;
        int iM6;
        int iM7;
        int iM8;
        int iM9;
        int iM10;
        int iM11;
        int iM12;
        int iM13;
        int iM14;
        z zVarA = z.a(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            iM = com.bumptech.glide.c.m(cursorS0, "required_network_type");
            iM2 = com.bumptech.glide.c.m(cursorS0, "requires_charging");
            iM3 = com.bumptech.glide.c.m(cursorS0, "requires_device_idle");
            iM4 = com.bumptech.glide.c.m(cursorS0, "requires_battery_not_low");
            iM5 = com.bumptech.glide.c.m(cursorS0, "requires_storage_not_low");
            iM6 = com.bumptech.glide.c.m(cursorS0, "trigger_content_update_delay");
            iM7 = com.bumptech.glide.c.m(cursorS0, "trigger_max_content_delay");
            iM8 = com.bumptech.glide.c.m(cursorS0, "content_uri_triggers");
            iM9 = com.bumptech.glide.c.m(cursorS0, "id");
            iM10 = com.bumptech.glide.c.m(cursorS0, "state");
            iM11 = com.bumptech.glide.c.m(cursorS0, "worker_class_name");
            iM12 = com.bumptech.glide.c.m(cursorS0, "input_merger_class_name");
            iM13 = com.bumptech.glide.c.m(cursorS0, "input");
            iM14 = com.bumptech.glide.c.m(cursorS0, "output");
            zVar = zVarA;
        } catch (Throwable th) {
            th = th;
            zVar = zVarA;
        }
        try {
            int iM15 = com.bumptech.glide.c.m(cursorS0, "initial_delay");
            int iM16 = com.bumptech.glide.c.m(cursorS0, "interval_duration");
            int iM17 = com.bumptech.glide.c.m(cursorS0, "flex_duration");
            int iM18 = com.bumptech.glide.c.m(cursorS0, "run_attempt_count");
            int iM19 = com.bumptech.glide.c.m(cursorS0, "backoff_policy");
            int iM20 = com.bumptech.glide.c.m(cursorS0, "backoff_delay_duration");
            int iM21 = com.bumptech.glide.c.m(cursorS0, "period_start_time");
            int iM22 = com.bumptech.glide.c.m(cursorS0, "minimum_retention_duration");
            int iM23 = com.bumptech.glide.c.m(cursorS0, "schedule_requested_at");
            int iM24 = com.bumptech.glide.c.m(cursorS0, "run_in_foreground");
            int iM25 = com.bumptech.glide.c.m(cursorS0, "out_of_quota_policy");
            int i7 = iM14;
            ArrayList arrayList = new ArrayList(cursorS0.getCount());
            while (cursorS0.moveToNext()) {
                String string = cursorS0.getString(iM9);
                int i9 = iM9;
                String string2 = cursorS0.getString(iM11);
                int i10 = iM11;
                androidx.work.c cVar = new androidx.work.c();
                int i11 = iM;
                cVar.f10366a = AbstractC0687a.n(cursorS0.getInt(iM));
                cVar.f10367b = cursorS0.getInt(iM2) != 0;
                cVar.f10368c = cursorS0.getInt(iM3) != 0;
                cVar.f10369d = cursorS0.getInt(iM4) != 0;
                cVar.f10370e = cursorS0.getInt(iM5) != 0;
                int i12 = iM2;
                int i13 = iM3;
                cVar.f10371f = cursorS0.getLong(iM6);
                cVar.f10372g = cursorS0.getLong(iM7);
                cVar.f10373h = AbstractC0687a.d(cursorS0.getBlob(iM8));
                a2.j jVar = new a2.j(string, string2);
                jVar.f9085b = AbstractC0687a.p(cursorS0.getInt(iM10));
                jVar.f9087d = cursorS0.getString(iM12);
                jVar.f9088e = i.a(cursorS0.getBlob(iM13));
                int i14 = i7;
                jVar.f9089f = i.a(cursorS0.getBlob(i14));
                int i15 = iM13;
                int i16 = iM15;
                jVar.f9090g = cursorS0.getLong(i16);
                int i17 = iM4;
                int i18 = iM16;
                jVar.f9091h = cursorS0.getLong(i18);
                int i19 = iM17;
                jVar.f9092i = cursorS0.getLong(i19);
                int i20 = iM18;
                jVar.k = cursorS0.getInt(i20);
                int i21 = iM19;
                jVar.f9093l = AbstractC0687a.m(cursorS0.getInt(i21));
                int i22 = iM20;
                jVar.f9094m = cursorS0.getLong(i22);
                int i23 = iM21;
                jVar.f9095n = cursorS0.getLong(i23);
                int i24 = iM22;
                jVar.f9096o = cursorS0.getLong(i24);
                int i25 = iM23;
                jVar.f9097p = cursorS0.getLong(i25);
                int i26 = iM24;
                jVar.f9098q = cursorS0.getInt(i26) != 0;
                int i27 = iM25;
                jVar.f9099r = AbstractC0687a.o(cursorS0.getInt(i27));
                jVar.j = cVar;
                arrayList.add(jVar);
                i7 = i14;
                iM2 = i12;
                iM15 = i16;
                iM16 = i18;
                iM20 = i22;
                iM21 = i23;
                iM24 = i26;
                iM11 = i10;
                iM = i11;
                iM25 = i27;
                iM23 = i25;
                iM13 = i15;
                iM9 = i9;
                iM3 = i13;
                iM22 = i24;
                iM4 = i17;
                iM17 = i19;
                iM18 = i20;
                iM19 = i21;
            }
            cursorS0.close();
            zVar.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorS0.close();
            zVar.release();
            throw th;
        }
    }

    public c h() {
        return (c) ((AtomicReference) this.f1495h).get();
    }

    public int i(String str) {
        z zVarA = z.a(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            zVarA.O(1);
        } else {
            zVarA.g(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            return cursorS0.moveToFirst() ? AbstractC0687a.p(cursorS0.getInt(0)) : 0;
        } finally {
            cursorS0.close();
            zVarA.release();
        }
    }

    public ArrayList j() {
        z zVarA = z.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        zVarA.O(1);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            ArrayList arrayList = new ArrayList(cursorS0.getCount());
            while (cursorS0.moveToNext()) {
                arrayList.add(cursorS0.getString(0));
            }
            return arrayList;
        } finally {
            cursorS0.close();
            zVarA.release();
        }
    }

    public ArrayList k() {
        z zVarA = z.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        zVarA.g(1, "offline_ping_sender_work");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            ArrayList arrayList = new ArrayList(cursorS0.getCount());
            while (cursorS0.moveToNext()) {
                arrayList.add(cursorS0.getString(0));
            }
            return arrayList;
        } finally {
            cursorS0.close();
            zVarA.release();
        }
    }

    public a2.j l(String str) {
        z zVar;
        a2.j jVar;
        z zVarA = z.a(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?");
        if (str == null) {
            zVarA.O(1);
        } else {
            zVarA.g(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            int iM = com.bumptech.glide.c.m(cursorS0, "required_network_type");
            int iM2 = com.bumptech.glide.c.m(cursorS0, "requires_charging");
            int iM3 = com.bumptech.glide.c.m(cursorS0, "requires_device_idle");
            int iM4 = com.bumptech.glide.c.m(cursorS0, "requires_battery_not_low");
            int iM5 = com.bumptech.glide.c.m(cursorS0, "requires_storage_not_low");
            int iM6 = com.bumptech.glide.c.m(cursorS0, "trigger_content_update_delay");
            int iM7 = com.bumptech.glide.c.m(cursorS0, "trigger_max_content_delay");
            int iM8 = com.bumptech.glide.c.m(cursorS0, "content_uri_triggers");
            int iM9 = com.bumptech.glide.c.m(cursorS0, "id");
            int iM10 = com.bumptech.glide.c.m(cursorS0, "state");
            int iM11 = com.bumptech.glide.c.m(cursorS0, "worker_class_name");
            int iM12 = com.bumptech.glide.c.m(cursorS0, "input_merger_class_name");
            int iM13 = com.bumptech.glide.c.m(cursorS0, "input");
            int iM14 = com.bumptech.glide.c.m(cursorS0, "output");
            zVar = zVarA;
            try {
                int iM15 = com.bumptech.glide.c.m(cursorS0, "initial_delay");
                int iM16 = com.bumptech.glide.c.m(cursorS0, "interval_duration");
                int iM17 = com.bumptech.glide.c.m(cursorS0, "flex_duration");
                int iM18 = com.bumptech.glide.c.m(cursorS0, "run_attempt_count");
                int iM19 = com.bumptech.glide.c.m(cursorS0, "backoff_policy");
                int iM20 = com.bumptech.glide.c.m(cursorS0, "backoff_delay_duration");
                int iM21 = com.bumptech.glide.c.m(cursorS0, "period_start_time");
                int iM22 = com.bumptech.glide.c.m(cursorS0, "minimum_retention_duration");
                int iM23 = com.bumptech.glide.c.m(cursorS0, "schedule_requested_at");
                int iM24 = com.bumptech.glide.c.m(cursorS0, "run_in_foreground");
                int iM25 = com.bumptech.glide.c.m(cursorS0, "out_of_quota_policy");
                if (cursorS0.moveToFirst()) {
                    String string = cursorS0.getString(iM9);
                    String string2 = cursorS0.getString(iM11);
                    androidx.work.c cVar = new androidx.work.c();
                    cVar.f10366a = AbstractC0687a.n(cursorS0.getInt(iM));
                    cVar.f10367b = cursorS0.getInt(iM2) != 0;
                    cVar.f10368c = cursorS0.getInt(iM3) != 0;
                    cVar.f10369d = cursorS0.getInt(iM4) != 0;
                    cVar.f10370e = cursorS0.getInt(iM5) != 0;
                    cVar.f10371f = cursorS0.getLong(iM6);
                    cVar.f10372g = cursorS0.getLong(iM7);
                    cVar.f10373h = AbstractC0687a.d(cursorS0.getBlob(iM8));
                    jVar = new a2.j(string, string2);
                    jVar.f9085b = AbstractC0687a.p(cursorS0.getInt(iM10));
                    jVar.f9087d = cursorS0.getString(iM12);
                    jVar.f9088e = i.a(cursorS0.getBlob(iM13));
                    jVar.f9089f = i.a(cursorS0.getBlob(iM14));
                    jVar.f9090g = cursorS0.getLong(iM15);
                    jVar.f9091h = cursorS0.getLong(iM16);
                    jVar.f9092i = cursorS0.getLong(iM17);
                    jVar.k = cursorS0.getInt(iM18);
                    jVar.f9093l = AbstractC0687a.m(cursorS0.getInt(iM19));
                    jVar.f9094m = cursorS0.getLong(iM20);
                    jVar.f9095n = cursorS0.getLong(iM21);
                    jVar.f9096o = cursorS0.getLong(iM22);
                    jVar.f9097p = cursorS0.getLong(iM23);
                    jVar.f9098q = cursorS0.getInt(iM24) != 0;
                    jVar.f9099r = AbstractC0687a.o(cursorS0.getInt(iM25));
                    jVar.j = cVar;
                } else {
                    jVar = null;
                }
                cursorS0.close();
                zVar.release();
                return jVar;
            } catch (Throwable th) {
                th = th;
                cursorS0.close();
                zVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            zVar = zVarA;
        }
    }

    public void n(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        a2.e eVar = (a2.e) this.f1495h;
        k kVarA = eVar.a();
        kVarA.E(1, j);
        if (str == null) {
            kVarA.O(2);
        } else {
            kVarA.g(2, str);
        }
        workDatabase_Impl.c();
        try {
            kVarA.d();
            workDatabase_Impl.n();
        } finally {
            workDatabase_Impl.j();
            eVar.d(kVarA);
        }
    }

    public void o(String str, i iVar) throws Throwable {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        a2.e eVar = (a2.e) this.f1491d;
        k kVarA = eVar.a();
        byte[] bArrC = i.c(iVar);
        if (bArrC == null) {
            kVarA.O(1);
        } else {
            kVarA.H(1, bArrC);
        }
        if (str == null) {
            kVarA.O(2);
        } else {
            kVarA.g(2, str);
        }
        workDatabase_Impl.c();
        try {
            kVarA.d();
            workDatabase_Impl.n();
        } finally {
            workDatabase_Impl.j();
            eVar.d(kVarA);
        }
    }

    public void p(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        a2.e eVar = (a2.e) this.f1492e;
        k kVarA = eVar.a();
        kVarA.E(1, j);
        if (str == null) {
            kVarA.O(2);
        } else {
            kVarA.g(2, str);
        }
        workDatabase_Impl.c();
        try {
            kVarA.d();
            workDatabase_Impl.n();
        } finally {
            workDatabase_Impl.j();
            eVar.d(kVarA);
        }
    }

    public void q(int i7, String... strArr) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1488a;
        workDatabase_Impl.b();
        StringBuilder builder = new StringBuilder();
        builder.append("UPDATE workspec SET state=? WHERE id IN (");
        int length = strArr.length;
        Intrinsics.checkNotNullParameter(builder, "builder");
        for (int i9 = 0; i9 < length; i9++) {
            builder.append("?");
            if (i9 < length - 1) {
                builder.append(",");
            }
        }
        builder.append(")");
        String sql = builder.toString();
        Intrinsics.checkNotNullParameter(sql, "sql");
        workDatabase_Impl.a();
        workDatabase_Impl.b();
        k kVarI = workDatabase_Impl.g().getWritableDatabase().i(sql);
        kVarI.E(1, AbstractC0687a.w(i7));
        int i10 = 2;
        for (String str : strArr) {
            if (str == null) {
                kVarI.O(i10);
            } else {
                kVarI.g(i10, str);
            }
            i10++;
        }
        workDatabase_Impl.c();
        try {
            kVarI.d();
            workDatabase_Impl.n();
        } finally {
            workDatabase_Impl.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e(Va.j r2, Fa.f r3, ka.InterfaceC3817l r4, Fa.g r5, Fa.h r6, Fa.a r7, Ba.h r8, Va.D r9, java.util.List r10) {
        /*
            r1 = this;
            java.lang.String r0 = "components"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "versionRequirementTable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "metadataVersion"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "typeParameters"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r1.<init>()
            r1.f1488a = r2
            r1.f1489b = r3
            r1.f1490c = r4
            r1.f1491d = r5
            r1.f1492e = r6
            r1.f1493f = r7
            r1.f1494g = r8
            Va.D r0 = new Va.D
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Deserializer for \""
            r2.<init>(r3)
            Ia.f r3 = r4.getName()
            r2.append(r3)
            r3 = 34
            r2.append(r3)
            java.lang.String r6 = r2.toString()
            if (r8 == 0) goto L73
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Class '"
            r2.<init>(r3)
            Ia.b r3 = r8.b()
            Ia.c r3 = r3.a()
            java.lang.String r3 = r3.b()
            r2.append(r3)
            r3 = 39
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            if (r2 != 0) goto L71
            goto L73
        L71:
            r7 = r2
            goto L76
        L73:
            java.lang.String r2 = "[container not found]"
            goto L71
        L76:
            r2 = r0
            r3 = r1
            r4 = r9
            r5 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r1.f1495h = r0
            Va.t r2 = new Va.t
            r2.<init>(r1)
            r1.f1496i = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D6.e.<init>(Va.j, Fa.f, ka.l, Fa.g, Fa.h, Fa.a, Ba.h, Va.D, java.util.List):void");
    }
}
