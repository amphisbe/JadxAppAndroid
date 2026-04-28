package Z1;

import S1.l;
import a2.f;
import a2.j;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.k;
import androidx.work.r;
import b2.RunnableC0845j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements W1.b, S1.a {
    public static final String k = r.e("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f8737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f8738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8739d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f8741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f8742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashSet f8743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final W1.c f8744i;
    public SystemForegroundService j;

    public b(Context context) {
        this.f8736a = context;
        l lVarB = l.b(context);
        this.f8737b = lVarB;
        f fVar = lVarB.f7216d;
        this.f8738c = fVar;
        this.f8740e = null;
        this.f8741f = new LinkedHashMap();
        this.f8743h = new HashSet();
        this.f8742g = new HashMap();
        this.f8744i = new W1.c(context, fVar, this);
        lVarB.f7218f.a(this);
    }

    public static Intent a(Context context, String str, k kVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", kVar.f10421a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", kVar.f10422b);
        intent.putExtra("KEY_NOTIFICATION", kVar.f10423c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, k kVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", kVar.f10421a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", kVar.f10422b);
        intent.putExtra("KEY_NOTIFICATION", kVar.f10423c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // W1.b
    public final void b(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            r.c().a(k, a.l("Constraints unmet for WorkSpec ", str), new Throwable[0]);
            l lVar = this.f8737b;
            lVar.f7216d.p(new RunnableC0845j(lVar, str, true));
        }
    }

    public final void d(Intent intent) {
        int i7 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        r.c().a(k, AbstractC3879d.p(a.p(intExtra, "Notifying with (id: ", ", workSpecId: ", stringExtra, ", notificationType: "), intExtra2, ")"), new Throwable[0]);
        if (notification == null || this.j == null) {
            return;
        }
        k kVar = new k(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f8741f;
        linkedHashMap.put(stringExtra, kVar);
        if (TextUtils.isEmpty(this.f8740e)) {
            this.f8740e = stringExtra;
            SystemForegroundService systemForegroundService = this.j;
            systemForegroundService.f10407a.post(new c(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = this.j;
        systemForegroundService2.f10407a.post(new I5.a(systemForegroundService2, intExtra, notification, 2));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i7 |= ((k) ((Map.Entry) it.next()).getValue()).f10422b;
        }
        k kVar2 = (k) linkedHashMap.get(this.f8740e);
        if (kVar2 != null) {
            SystemForegroundService systemForegroundService3 = this.j;
            systemForegroundService3.f10407a.post(new c(systemForegroundService3, kVar2.f10421a, kVar2.f10423c, i7));
        }
    }

    @Override // S1.a
    public final void e(String str, boolean z3) {
        Map.Entry entry;
        synchronized (this.f8739d) {
            try {
                j jVar = (j) this.f8742g.remove(str);
                if (jVar != null ? this.f8743h.remove(jVar) : false) {
                    this.f8744i.b(this.f8743h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        k kVar = (k) this.f8741f.remove(str);
        if (str.equals(this.f8740e) && this.f8741f.size() > 0) {
            Iterator it = this.f8741f.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f8740e = (String) entry.getKey();
            if (this.j != null) {
                k kVar2 = (k) entry.getValue();
                SystemForegroundService systemForegroundService = this.j;
                systemForegroundService.f10407a.post(new c(systemForegroundService, kVar2.f10421a, kVar2.f10423c, kVar2.f10422b));
                SystemForegroundService systemForegroundService2 = this.j;
                systemForegroundService2.f10407a.post(new J.a(kVar2.f10421a, 2, systemForegroundService2));
            }
        }
        SystemForegroundService systemForegroundService3 = this.j;
        if (kVar == null || systemForegroundService3 == null) {
            return;
        }
        r.c().a(k, AbstractC3879d.p(a.p(kVar.f10421a, "Removing Notification (id: ", ", workSpecId: ", str, " ,notificationType: "), kVar.f10422b, ")"), new Throwable[0]);
        systemForegroundService3.f10407a.post(new J.a(kVar.f10421a, 2, systemForegroundService3));
    }

    @Override // W1.b
    public final void f(List list) {
    }

    public final void g() {
        this.j = null;
        synchronized (this.f8739d) {
            this.f8744i.c();
        }
        this.f8737b.f7218f.d(this);
    }
}
