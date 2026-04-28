package androidx.work.impl.workers;

import C1.z;
import S1.l;
import Z1.a;
import Za.J;
import a.AbstractC0687a;
import a2.C0699d;
import a2.f;
import a2.j;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.i;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.q;
import androidx.work.r;
import com.bumptech.glide.d;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import qc.c;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10418a = r.e("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static String a(c cVar, J j, f fVar, ArrayList arrayList) {
        String str;
        StringBuilder sb2 = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            C0699d c0699dV = fVar.v(jVar.f9084a);
            Integer numValueOf = c0699dV != null ? Integer.valueOf(c0699dV.f9072b) : null;
            String str2 = jVar.f9084a;
            cVar.getClass();
            z zVarA = z.a(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str2 == null) {
                zVarA.O(1);
            } else {
                zVarA.g(1, str2);
            }
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) cVar.f36529b;
            workDatabase_Impl.b();
            Cursor cursorS0 = d.s0(workDatabase_Impl, zVarA);
            try {
                ArrayList arrayList2 = new ArrayList(cursorS0.getCount());
                while (cursorS0.moveToNext()) {
                    arrayList2.add(cursorS0.getString(0));
                }
                cursorS0.close();
                zVarA.release();
                ArrayList arrayListX = j.x(jVar.f9084a);
                String strJoin = TextUtils.join(",", arrayList2);
                String strJoin2 = TextUtils.join(",", arrayListX);
                String str3 = jVar.f9084a;
                String str4 = jVar.f9086c;
                switch (jVar.f9085b) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                StringBuilder sbQ = a.q("\n", str3, "\t ", str4, "\t ");
                sbQ.append(numValueOf);
                sbQ.append("\t ");
                sbQ.append(str);
                sbQ.append("\t ");
                sb2.append(e.j(sbQ, strJoin, "\t ", strJoin2, "\t"));
            } catch (Throwable th) {
                cursorS0.close();
                zVarA.release();
                throw th;
            }
        }
        return sb2.toString();
    }

    @Override // androidx.work.Worker
    public final q doWork() throws Throwable {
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
        ArrayList arrayList;
        f fVar;
        c cVar;
        J j;
        int i7;
        WorkDatabase workDatabase = l.b(getApplicationContext()).f7215c;
        D6.e eVarU = workDatabase.u();
        c cVarS = workDatabase.s();
        J jV = workDatabase.v();
        f fVarR = workDatabase.r();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        eVarU.getClass();
        z zVarA = z.a(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC");
        zVarA.E(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) eVarU.f1488a;
        workDatabase_Impl.b();
        Cursor cursorS0 = d.s0(workDatabase_Impl, zVarA);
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
            int i9 = iM14;
            ArrayList arrayList2 = new ArrayList(cursorS0.getCount());
            while (true) {
                arrayList = arrayList2;
                if (!cursorS0.moveToNext()) {
                    break;
                }
                String string = cursorS0.getString(iM9);
                String string2 = cursorS0.getString(iM11);
                int i10 = iM11;
                androidx.work.c cVar2 = new androidx.work.c();
                int i11 = iM;
                cVar2.f10366a = AbstractC0687a.n(cursorS0.getInt(iM));
                cVar2.f10367b = cursorS0.getInt(iM2) != 0;
                cVar2.f10368c = cursorS0.getInt(iM3) != 0;
                cVar2.f10369d = cursorS0.getInt(iM4) != 0;
                cVar2.f10370e = cursorS0.getInt(iM5) != 0;
                int i12 = iM2;
                int i13 = iM3;
                cVar2.f10371f = cursorS0.getLong(iM6);
                cVar2.f10372g = cursorS0.getLong(iM7);
                cVar2.f10373h = AbstractC0687a.d(cursorS0.getBlob(iM8));
                j jVar = new j(string, string2);
                jVar.f9085b = AbstractC0687a.p(cursorS0.getInt(iM10));
                jVar.f9087d = cursorS0.getString(iM12);
                jVar.f9088e = i.a(cursorS0.getBlob(iM13));
                int i14 = i9;
                jVar.f9089f = i.a(cursorS0.getBlob(i14));
                i9 = i14;
                int i15 = iM12;
                int i16 = iM15;
                jVar.f9090g = cursorS0.getLong(i16);
                int i17 = iM13;
                int i18 = iM16;
                jVar.f9091h = cursorS0.getLong(i18);
                int i19 = iM17;
                jVar.f9092i = cursorS0.getLong(i19);
                int i20 = iM18;
                jVar.k = cursorS0.getInt(i20);
                int i21 = iM19;
                jVar.f9093l = AbstractC0687a.m(cursorS0.getInt(i21));
                iM17 = i19;
                int i22 = iM20;
                jVar.f9094m = cursorS0.getLong(i22);
                int i23 = iM21;
                jVar.f9095n = cursorS0.getLong(i23);
                iM21 = i23;
                int i24 = iM22;
                jVar.f9096o = cursorS0.getLong(i24);
                int i25 = iM23;
                jVar.f9097p = cursorS0.getLong(i25);
                int i26 = iM24;
                jVar.f9098q = cursorS0.getInt(i26) != 0;
                int i27 = iM25;
                jVar.f9099r = AbstractC0687a.o(cursorS0.getInt(i27));
                jVar.j = cVar2;
                arrayList.add(jVar);
                iM25 = i27;
                iM13 = i17;
                iM15 = i16;
                iM16 = i18;
                iM2 = i12;
                iM19 = i21;
                iM18 = i20;
                iM23 = i25;
                iM24 = i26;
                iM22 = i24;
                iM20 = i22;
                iM12 = i15;
                iM3 = i13;
                iM = i11;
                arrayList2 = arrayList;
                iM11 = i10;
            }
            cursorS0.close();
            zVar.release();
            ArrayList arrayListF = eVarU.f();
            ArrayList arrayListC = eVarU.c();
            boolean zIsEmpty = arrayList.isEmpty();
            String str = f10418a;
            if (zIsEmpty) {
                fVar = fVarR;
                cVar = cVarS;
                j = jV;
                i7 = 0;
            } else {
                i7 = 0;
                r.c().d(str, "Recently completed work:\n\n", new Throwable[0]);
                fVar = fVarR;
                cVar = cVarS;
                j = jV;
                r.c().d(str, a(cVar, j, fVar, arrayList), new Throwable[0]);
            }
            if (!arrayListF.isEmpty()) {
                r.c().d(str, "Running work:\n\n", new Throwable[i7]);
                r.c().d(str, a(cVar, j, fVar, arrayListF), new Throwable[i7]);
            }
            if (!arrayListC.isEmpty()) {
                r.c().d(str, "Enqueued work:\n\n", new Throwable[i7]);
                r.c().d(str, a(cVar, j, fVar, arrayListC), new Throwable[i7]);
            }
            return q.a();
        } catch (Throwable th2) {
            th = th2;
            cursorS0.close();
            zVar.release();
            throw th;
        }
    }
}
