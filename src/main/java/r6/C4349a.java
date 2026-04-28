package r6;

import android.os.Bundle;
import android.util.Log;
import d4.C3303a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import m6.C3924b;
import m6.InterfaceC3923a;
import o7.h;
import p0.C4176e;
import t6.InterfaceC4444a;
import u6.InterfaceC4503a;
import v6.n;

/* JADX INFO: renamed from: r6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4349a implements InterfaceC4503a, InterfaceC4444a, O6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4176e f36972a;

    public /* synthetic */ C4349a(C4176e c4176e) {
        this.f36972a = c4176e;
    }

    @Override // t6.InterfaceC4444a
    public void c(Bundle bundle) {
        ((InterfaceC4444a) this.f36972a.f35767a).c(bundle);
    }

    @Override // O6.a
    public void e(O6.b bVar) {
        C4176e c4176e = this.f36972a;
        c4176e.getClass();
        s6.b bVar2 = s6.b.f37253a;
        bVar2.c("AnalyticsConnector now available.");
        InterfaceC3923a interfaceC3923a = (InterfaceC3923a) bVar.get();
        h hVar = new h(interfaceC3923a, 7);
        androidx.viewpager.widget.b bVar3 = new androidx.viewpager.widget.b(16);
        C3924b c3924b = (C3924b) interfaceC3923a;
        B8.c cVarA = c3924b.a("clx", bVar3);
        if (cVarA == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register AnalyticsConnectorListener with Crashlytics origin.", null);
            }
            B8.c cVarA2 = c3924b.a("crash", bVar3);
            if (cVarA2 != null) {
                Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
            }
            cVarA = cVarA2;
        }
        if (cVarA == null) {
            bVar2.g("Could not register Firebase Analytics listener; a listener is already registered.", null);
            return;
        }
        bVar2.c("Registered Firebase Analytics listener.");
        C3303a c3303a = new C3303a(24);
        Y1.h hVar2 = new Y1.h(hVar, TimeUnit.MILLISECONDS);
        synchronized (c4176e) {
            try {
                Iterator it = ((ArrayList) c4176e.f35769c).iterator();
                while (it.hasNext()) {
                    c3303a.f((n) it.next());
                }
                bVar3.f10327c = c3303a;
                bVar3.f10326b = hVar2;
                c4176e.f35768b = c3303a;
                c4176e.f35767a = hVar2;
            } finally {
            }
        }
    }

    @Override // u6.InterfaceC4503a
    public void f(n nVar) {
        C4176e c4176e = this.f36972a;
        synchronized (c4176e) {
            if (((InterfaceC4503a) c4176e.f35768b) instanceof u6.b) {
                ((ArrayList) c4176e.f35769c).add(nVar);
            }
            ((InterfaceC4503a) c4176e.f35768b).f(nVar);
        }
    }
}
