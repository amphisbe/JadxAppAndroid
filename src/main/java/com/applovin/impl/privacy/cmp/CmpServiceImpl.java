package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.C1096g0;
import com.applovin.impl.a7;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinCmpService;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class CmpServiceImpl implements AppLovinCmpService, a.InterfaceC0028a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15224a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppLovinCmpError f15228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f15229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f15230g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f15226c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f15227d = d.NONE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.privacy.cmp.a f15225b = c();

    public class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AppLovinCmpService.OnCompletedListener f15231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f15232b;

        /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$a$a, reason: collision with other inner class name */
        public class C0027a implements f {
            public C0027a() {
            }

            @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.f
            public void a(AppLovinCmpError appLovinCmpError) {
                a.this.f15231a.onCompleted(appLovinCmpError);
            }
        }

        public a(AppLovinCmpService.OnCompletedListener onCompletedListener, Activity activity) {
            this.f15231a = onCompletedListener;
            this.f15232b = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.e
        public void a(AppLovinCmpError appLovinCmpError) {
            if (appLovinCmpError != null) {
                this.f15231a.onCompleted(appLovinCmpError);
            } else {
                CmpServiceImpl.this.showCmp(this.f15232b, new C0027a());
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f15235a;

        public b(Activity activity) {
            this.f15235a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            CmpServiceImpl.this.f15225b.b(this.f15235a, CmpServiceImpl.this.a(), CmpServiceImpl.this);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f15237a;

        public c(Activity activity) {
            this.f15237a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            CmpServiceImpl.this.f15225b.a(this.f15237a, CmpServiceImpl.this.a(), CmpServiceImpl.this);
        }
    }

    public enum d {
        NONE,
        LOADING,
        COMPLETED
    }

    public interface e {
        void a(AppLovinCmpError appLovinCmpError);
    }

    public interface f {
        void a(AppLovinCmpError appLovinCmpError);
    }

    public CmpServiceImpl(k kVar) {
        this.f15224a = kVar;
    }

    private com.applovin.impl.privacy.cmp.a c() {
        if (a7.a("com.google.android.ump.ConsentForm")) {
            return new com.applovin.impl.privacy.cmp.a(this.f15224a);
        }
        if (!this.f15224a.y().j()) {
            return null;
        }
        o.h("AppLovinSdk", "Could not load Google UMP. Please add the Google User Messaging Platform SDK into your application. Instructions can be found here: https://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow#enabling-google-ump");
        return null;
    }

    private void d() {
        if (hasSupportedCmp()) {
            this.f15225b.c();
        }
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public boolean hasSupportedCmp() {
        return this.f15225b != null;
    }

    public void loadCmp(Activity activity, e eVar) {
        a(activity, eVar);
    }

    @Override // com.applovin.impl.privacy.cmp.a.InterfaceC0028a
    public void onFlowHidden(Bundle bundle) {
        b((AppLovinCmpError) null);
        b();
    }

    @Override // com.applovin.impl.privacy.cmp.a.InterfaceC0028a
    public void onFlowLoadFailed(CmpErrorImpl cmpErrorImpl) {
        b();
        synchronized (this.f15226c) {
            try {
                if (this.f15229f == null) {
                    this.f15227d = d.COMPLETED;
                    this.f15228e = cmpErrorImpl;
                } else {
                    this.f15227d = d.NONE;
                    a(cmpErrorImpl);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.privacy.cmp.a.InterfaceC0028a
    public void onFlowLoaded(Bundle bundle) {
        synchronized (this.f15226c) {
            try {
                if (this.f15229f == null) {
                    this.f15227d = d.COMPLETED;
                } else {
                    this.f15227d = d.NONE;
                    a((AppLovinCmpError) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.privacy.cmp.a.InterfaceC0028a
    public void onFlowShowFailed(CmpErrorImpl cmpErrorImpl) {
        b(cmpErrorImpl);
        b();
    }

    public void preloadCmp(Activity activity) {
        a(activity, null);
    }

    public void showCmp(Activity activity, f fVar) {
        b bVar = new b(activity);
        this.f15230g = fVar;
        if (this.f15225b.e()) {
            AppLovinSdkUtils.runOnUiThread(bVar);
        } else {
            bVar.run();
        }
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public void showCmpForExistingUser(Activity activity, AppLovinCmpService.OnCompletedListener onCompletedListener) {
        this.f15224a.O();
        if (o.a()) {
            this.f15224a.O().a("AppLovinCmpService", "showCmpForExistingUser(activity=" + activity + ", completedListener=" + onCompletedListener + ")");
        }
        if (!hasSupportedCmp()) {
            onCompletedListener.onCompleted(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
        } else {
            d();
            loadCmp(activity, new a(onCompletedListener, activity));
        }
    }

    public String toString() {
        return "[CmpService]";
    }

    private void a(AppLovinCmpError appLovinCmpError) {
        e eVar = this.f15229f;
        if (eVar == null) {
            return;
        }
        eVar.a(appLovinCmpError);
        this.f15229f = null;
        this.f15228e = null;
    }

    private void b(AppLovinCmpError appLovinCmpError) {
        f fVar = this.f15230g;
        if (fVar == null) {
            return;
        }
        fVar.a(appLovinCmpError);
        this.f15230g = null;
    }

    private void b() {
        com.applovin.impl.privacy.cmp.a aVar = this.f15225b;
        if (aVar == null) {
            return;
        }
        aVar.a();
    }

    private void a(Activity activity, e eVar) {
        boolean z3;
        if (!hasSupportedCmp()) {
            if (eVar != null) {
                eVar.a(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
                return;
            }
            return;
        }
        synchronized (this.f15226c) {
            if (eVar != null) {
                try {
                    this.f15229f = eVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            d dVar = this.f15227d;
            d dVar2 = d.NONE;
            if (dVar == dVar2) {
                this.f15227d = d.LOADING;
                z3 = false;
            } else {
                if (dVar == d.LOADING) {
                    return;
                }
                this.f15227d = dVar2;
                z3 = true;
            }
            if (z3) {
                a(this.f15228e);
                return;
            }
            c cVar = new c(activity);
            if (this.f15225b.d()) {
                AppLovinSdkUtils.runOnUiThread(cVar);
            } else {
                cVar.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1096g0 a() {
        return new C1096g0(this.f15224a.y().d());
    }
}
