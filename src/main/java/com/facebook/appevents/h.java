package com.facebook.appevents;

import B.RunnableC0324a;
import D2.y;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import c0.RunnableC1022d;
import com.adjust.sdk.Constants;
import com.facebook.C;
import com.facebook.C2987c;
import com.facebook.F;
import com.facebook.H;
import com.facebook.internal.A;
import com.facebook.internal.E;
import com.facebook.internal.L;
import com.facebook.internal.x;
import com.facebook.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import x0.C4584b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ScheduledFuture f19514c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile y f19512a = new y(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f19513b = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H4.a f19515d = new H4.a(14);

    public static final C a(b accessTokenAppId, s appEvents, boolean z3, A0.o flushState) {
        if (Y4.a.b(h.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Intrinsics.checkNotNullParameter(flushState, "flushState");
            String str = accessTokenAppId.f19497a;
            x xVarH = A.h(str, false);
            String str2 = C.j;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str3 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(format, *args)");
            C cL = Rb.c.L(null, str3, null, null);
            cL.f19394i = true;
            Bundle bundle = cL.f19389d;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("access_token", accessTokenAppId.f19498b);
            synchronized (k.c()) {
                Y4.a.b(k.class);
            }
            String strE = Rb.c.E();
            if (strE != null) {
                bundle.putString(Constants.INSTALL_REFERRER, strE);
            }
            Intrinsics.checkNotNullParameter(bundle, "<set-?>");
            cL.f19389d = bundle;
            int iC = appEvents.c(cL, v.a(), xVarH != null ? xVarH.f19752a : false, z3);
            if (iC == 0) {
                return null;
            }
            flushState.f52b += iC;
            cL.j(new C2987c(1, accessTokenAppId, cL, appEvents, flushState));
            return cL;
        } catch (Throwable th) {
            Y4.a.a(h.class, th);
            return null;
        }
    }

    public static final ArrayList b(y appEventCollection, A0.o flushResults) {
        if (Y4.a.b(h.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(appEventCollection, "appEventCollection");
            Intrinsics.checkNotNullParameter(flushResults, "flushResults");
            boolean zF = v.f(v.a());
            ArrayList arrayList = new ArrayList();
            for (b bVar : appEventCollection.e()) {
                s sVarB = appEventCollection.b(bVar);
                if (sVarB == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                C request = a(bVar, sVarB, zF, flushResults);
                if (request != null) {
                    arrayList.add(request);
                    if (I4.d.f3937a) {
                        HashSet hashSet = I4.l.f3956a;
                        Intrinsics.checkNotNullParameter(request, "request");
                        L.M(new RunnableC0324a(request, 4));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            Y4.a.a(h.class, th);
            return null;
        }
    }

    public static final void c(o reason) {
        if (Y4.a.b(h.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            f19513b.execute(new RunnableC0324a(reason, 24));
        } catch (Throwable th) {
            Y4.a.a(h.class, th);
        }
    }

    public static final void d(o reason) {
        if (Y4.a.b(h.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            f19512a.a(g.C());
            try {
                A0.o oVarF = f(reason, f19512a);
                if (oVarF != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", oVarF.f52b);
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", (p) oVarF.f53c);
                    C4584b.a(v.a()).c(intent);
                }
            } catch (Exception e2) {
                Log.w("com.facebook.appevents.h", "Caught unexpected exception while flushing app events: ", e2);
            }
        } catch (Throwable th) {
            Y4.a.a(h.class, th);
        }
    }

    public static final void e(b accessTokenAppId, C request, F response, s appEvents, A0.o flushState) {
        p pVar;
        if (Y4.a.b(h.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Intrinsics.checkNotNullParameter(flushState, "flushState");
            com.facebook.t tVar = response.f19417c;
            p pVar2 = p.f19539a;
            p pVar3 = p.f19541c;
            if (tVar == null) {
                pVar = pVar2;
            } else if (tVar.f19943b == -1) {
                pVar = pVar3;
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{response.toString(), tVar.toString()}, 2)), "java.lang.String.format(format, *args)");
                pVar = p.f19540b;
            }
            v vVar = v.f19952a;
            v.h(H.f19426d);
            boolean z3 = tVar != null;
            synchronized (appEvents) {
                if (!Y4.a.b(appEvents)) {
                    if (z3) {
                        try {
                            appEvents.f19547c.addAll(appEvents.f19548d);
                            appEvents.f19548d.clear();
                            appEvents.f19549e = 0;
                        } catch (Throwable th) {
                            Y4.a.a(appEvents, th);
                        }
                    } else {
                        appEvents.f19548d.clear();
                        appEvents.f19549e = 0;
                    }
                }
            }
            if (pVar == pVar3) {
                v.c().execute(new RunnableC1022d(13, accessTokenAppId, appEvents));
            }
            if (pVar == pVar2 || ((p) flushState.f53c) == pVar3) {
                return;
            }
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            flushState.f53c = pVar;
        } catch (Throwable th2) {
            Y4.a.a(h.class, th2);
        }
    }

    public static final A0.o f(o reason, y appEventCollection) {
        if (Y4.a.b(h.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(appEventCollection, "appEventCollection");
            A0.o oVar = new A0.o(9, false);
            oVar.f53c = p.f19539a;
            ArrayList arrayListB = b(appEventCollection, oVar);
            if (arrayListB.isEmpty()) {
                return null;
            }
            B8.c cVar = E.f19623c;
            H h9 = H.f19426d;
            Intrinsics.checkNotNullExpressionValue("com.facebook.appevents.h", "TAG");
            B8.c.p(h9, "com.facebook.appevents.h", "Flushing %d events due to %s.", Integer.valueOf(oVar.f52b), reason.toString());
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                ((C) it.next()).c();
            }
            return oVar;
        } catch (Throwable th) {
            Y4.a.a(h.class, th);
            return null;
        }
    }
}
