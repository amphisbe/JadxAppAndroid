package U1;

import a2.j;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.r;
import b2.AbstractC0846k;
import b2.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class e implements W1.b, S1.a, s {
    public static final String j = r.e("DelayMetCommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f7736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W1.c f7737e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PowerManager.WakeLock f7740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7741i = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7739g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f7738f = new Object();

    public e(Context context, int i7, String str, g gVar) {
        this.f7733a = context;
        this.f7734b = i7;
        this.f7736d = gVar;
        this.f7735c = str;
        this.f7737e = new W1.c(context, gVar.f7745b, this);
    }

    public final void a() {
        synchronized (this.f7738f) {
            try {
                this.f7737e.c();
                this.f7736d.f7746c.b(this.f7735c);
                PowerManager.WakeLock wakeLock = this.f7740h;
                if (wakeLock != null && wakeLock.isHeld()) {
                    r.c().a(j, "Releasing wakelock " + this.f7740h + " for WorkSpec " + this.f7735c, new Throwable[0]);
                    this.f7740h.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // W1.b
    public final void b(ArrayList arrayList) {
        d();
    }

    public final void c() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f7735c;
        sb2.append(str);
        sb2.append(" (");
        this.f7740h = AbstractC0846k.a(this.f7733a, AbstractC3879d.p(sb2, this.f7734b, ")"));
        r rVarC = r.c();
        PowerManager.WakeLock wakeLock = this.f7740h;
        String str2 = j;
        rVarC.a(str2, "Acquiring wakelock " + wakeLock + " for WorkSpec " + str, new Throwable[0]);
        this.f7740h.acquire();
        j jVarL = this.f7736d.f7748e.f7215c.u().l(str);
        if (jVarL == null) {
            d();
            return;
        }
        boolean zB = jVarL.b();
        this.f7741i = zB;
        if (zB) {
            this.f7737e.b(Collections.singletonList(jVarL));
        } else {
            r.c().a(str2, Z1.a.l("No constraints for ", str), new Throwable[0]);
            f(Collections.singletonList(str));
        }
    }

    public final void d() {
        synchronized (this.f7738f) {
            try {
                if (this.f7739g < 2) {
                    this.f7739g = 2;
                    r rVarC = r.c();
                    String str = j;
                    rVarC.a(str, "Stopping work for WorkSpec " + this.f7735c, new Throwable[0]);
                    Context context = this.f7733a;
                    String str2 = this.f7735c;
                    Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
                    intent.setAction("ACTION_STOP_WORK");
                    intent.putExtra("KEY_WORKSPEC_ID", str2);
                    g gVar = this.f7736d;
                    gVar.d(new I5.a(gVar, this.f7734b, 1, intent));
                    if (this.f7736d.f7747d.c(this.f7735c)) {
                        r.c().a(str, "WorkSpec " + this.f7735c + " needs to be rescheduled", new Throwable[0]);
                        Intent intentB = b.b(this.f7733a, this.f7735c);
                        g gVar2 = this.f7736d;
                        gVar2.d(new I5.a(gVar2, this.f7734b, 1, intentB));
                    } else {
                        r.c().a(str, "Processor does not have WorkSpec " + this.f7735c + ". No need to reschedule ", new Throwable[0]);
                    }
                } else {
                    r.c().a(j, "Already stopped work for " + this.f7735c, new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // S1.a
    public final void e(String str, boolean z3) {
        r.c().a(j, "onExecuted " + str + ", " + z3, new Throwable[0]);
        a();
        int i7 = this.f7734b;
        g gVar = this.f7736d;
        Context context = this.f7733a;
        if (z3) {
            gVar.d(new I5.a(gVar, i7, 1, b.b(context, this.f7735c)));
        }
        if (this.f7741i) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_CONSTRAINTS_CHANGED");
            gVar.d(new I5.a(gVar, i7, 1, intent));
        }
    }

    @Override // W1.b
    public final void f(List list) {
        if (list.contains(this.f7735c)) {
            synchronized (this.f7738f) {
                try {
                    if (this.f7739g == 0) {
                        this.f7739g = 1;
                        r.c().a(j, "onAllConstraintsMet for " + this.f7735c, new Throwable[0]);
                        if (this.f7736d.f7747d.g(this.f7735c, null)) {
                            this.f7736d.f7746c.a(this.f7735c, this);
                        } else {
                            a();
                        }
                    } else {
                        r.c().a(j, "Already started work for " + this.f7735c, new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
