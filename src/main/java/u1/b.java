package U1;

import S1.l;
import a2.C0699d;
import a2.j;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements S1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f7724d = r.e("CommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f7726b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7727c = new Object();

    public b(Context context) {
        this.f7725a = context;
    }

    public static Intent a(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public final void c(Intent intent, int i7, g gVar) {
        int i9 = 1;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            r.c().a(f7724d, String.format("Handling constraints changed %s", intent), new Throwable[0]);
            d dVar = new d(this.f7725a, i7, gVar);
            ArrayList<j> arrayListG = gVar.f7748e.f7215c.u().g();
            String str = c.f7728a;
            Iterator it = arrayListG.iterator();
            boolean z3 = false;
            boolean z7 = false;
            boolean z10 = false;
            boolean z11 = false;
            while (it.hasNext()) {
                androidx.work.c cVar = ((j) it.next()).j;
                z3 |= cVar.f10369d;
                z7 |= cVar.f10367b;
                z10 |= cVar.f10370e;
                z11 |= cVar.f10366a != 1;
                if (z3 && z7 && z10 && z11) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f10397a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = dVar.f7730a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z7).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z11);
            context.sendBroadcast(intent2);
            W1.c cVar2 = dVar.f7732c;
            cVar2.b(arrayListG);
            ArrayList arrayList = new ArrayList(arrayListG.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (j jVar : arrayListG) {
                String str3 = jVar.f9084a;
                if (jCurrentTimeMillis >= jVar.a() && (!jVar.b() || cVar2.a(str3))) {
                    arrayList.add(jVar);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str4 = ((j) it2.next()).f9084a;
                Intent intentA = a(context, str4);
                r.c().a(d.f7729d, AbstractC4549a.g("Creating a delay_met command for workSpec with id (", str4, ")"), new Throwable[0]);
                gVar.d(new I5.a(gVar, dVar.f7731b, i9, intentA));
            }
            cVar2.c();
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            r.c().a(f7724d, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i7)), new Throwable[0]);
            gVar.f7748e.e();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            r.c().b(f7724d, AbstractC4549a.g("Invalid request for ", action, ", requires KEY_WORKSPEC_ID."), new Throwable[0]);
            return;
        }
        if (!"ACTION_SCHEDULE_WORK".equals(action)) {
            if ("ACTION_DELAY_MET".equals(action)) {
                Bundle extras2 = intent.getExtras();
                synchronized (this.f7727c) {
                    try {
                        String string = extras2.getString("KEY_WORKSPEC_ID");
                        r rVarC = r.c();
                        String str5 = f7724d;
                        rVarC.a(str5, "Handing delay met for " + string, new Throwable[0]);
                        if (this.f7726b.containsKey(string)) {
                            r.c().a(str5, "WorkSpec " + string + " is already being handled for ACTION_DELAY_MET", new Throwable[0]);
                        } else {
                            e eVar = new e(this.f7725a, i7, string, gVar);
                            this.f7726b.put(string, eVar);
                            eVar.c();
                        }
                    } finally {
                    }
                }
                return;
            }
            if (!"ACTION_STOP_WORK".equals(action)) {
                if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                    r.c().f(f7724d, String.format("Ignoring intent %s", intent), new Throwable[0]);
                    return;
                }
                Bundle extras3 = intent.getExtras();
                String string2 = extras3.getString("KEY_WORKSPEC_ID");
                boolean z12 = extras3.getBoolean("KEY_NEEDS_RESCHEDULE");
                r.c().a(f7724d, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i7)), new Throwable[0]);
                e(string2, z12);
                return;
            }
            String string3 = intent.getExtras().getString("KEY_WORKSPEC_ID");
            r.c().a(f7724d, Z1.a.l("Handing stopWork work for ", string3), new Throwable[0]);
            gVar.f7748e.g(string3);
            String str6 = a.f7723a;
            a2.f fVarR = gVar.f7748e.f7215c.r();
            C0699d c0699dV = fVarR.v(string3);
            if (c0699dV != null) {
                a.a(this.f7725a, c0699dV.f9072b, string3);
                r.c().a(a.f7723a, AbstractC4549a.g("Removing SystemIdInfo for workSpecId (", string3, ")"), new Throwable[0]);
                fVarR.C(string3);
            }
            gVar.e(string3, false);
            return;
        }
        String string4 = intent.getExtras().getString("KEY_WORKSPEC_ID");
        String str7 = f7724d;
        r.c().a(str7, Z1.a.l("Handling schedule work for ", string4), new Throwable[0]);
        WorkDatabase workDatabase = gVar.f7748e.f7215c;
        workDatabase.c();
        try {
            j jVarL = workDatabase.u().l(string4);
            if (jVarL == null) {
                r.c().f(str7, "Skipping scheduling " + string4 + " because it's no longer in the DB", new Throwable[0]);
            } else if (Z1.a.a(jVarL.f9085b)) {
                r.c().f(str7, "Skipping scheduling " + string4 + "because it is finished.", new Throwable[0]);
            } else {
                long jA = jVarL.a();
                boolean zB = jVarL.b();
                Context context2 = this.f7725a;
                l lVar = gVar.f7748e;
                if (zB) {
                    r.c().a(str7, "Opportunistically setting an alarm for " + string4 + " at " + jA, new Throwable[0]);
                    a.b(context2, lVar, string4, jA);
                    Intent intent3 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent3.setAction("ACTION_CONSTRAINTS_CHANGED");
                    gVar.d(new I5.a(gVar, i7, i9, intent3));
                } else {
                    r.c().a(str7, "Setting up Alarms for " + string4 + " at " + jA, new Throwable[0]);
                    a.b(context2, lVar, string4, jA);
                }
                workDatabase.n();
            }
        } finally {
            workDatabase.j();
        }
    }

    @Override // S1.a
    public final void e(String str, boolean z3) {
        synchronized (this.f7727c) {
            try {
                S1.a aVar = (S1.a) this.f7726b.remove(str);
                if (aVar != null) {
                    aVar.e(str, z3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
