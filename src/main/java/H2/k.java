package H2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import d4.C3303a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import n4.C4019d;
import q5.C4271a;

/* JADX INFO: loaded from: classes.dex */
public final class k implements r, G1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f3757b;

    public /* synthetic */ k() {
        this.f3756a = 4;
    }

    public o5.j a() {
        Context context = this.f3757b;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        o5.j jVar = new o5.j();
        jVar.f35506a = C4271a.a(o5.l.f35514a);
        C3303a c3303a = new C3303a(context, 20);
        jVar.f35507b = c3303a;
        jVar.f35508c = C4271a.a(new androidx.viewpager.widget.b(11, c3303a, new p5.e(c3303a, 0)));
        C3303a c3303a2 = jVar.f35507b;
        jVar.f35509d = new o7.h(c3303a2, 8);
        I9.a aVarA = C4271a.a(new androidx.viewpager.widget.b(22, jVar.f35509d, C4271a.a(new p5.e(c3303a2, 1))));
        jVar.f35510e = aVarA;
        C4019d c4019d = new C4019d();
        C3303a c3303a3 = jVar.f35507b;
        a2.f fVar = new a2.f(25, c3303a3, aVarA, c4019d);
        I9.a aVar = jVar.f35506a;
        I9.a aVar2 = jVar.f35508c;
        jVar.f35511f = C4271a.a(new a2.f(16, new A5.e(aVar, aVar2, fVar, aVarA, aVarA, 10), new B6.e(c3303a3, aVar2, aVarA, fVar, aVar, aVarA, aVarA), new Y1.h(26, aVar, aVarA, fVar, aVarA)));
        return jVar;
    }

    public T.g b() throws PackageManager.NameNotFoundException {
        String string;
        Context context = this.f3757b;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            Intrinsics.checkNotNullExpressionValue(serviceInfoArr, "packageInfo.services");
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List listC1 = K9.t.c1(arrayList);
        if (listC1.isEmpty()) {
            return null;
        }
        Iterator it = listC1.iterator();
        T.g gVar = null;
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type androidx.credentials.CredentialProvider");
                T.g gVar2 = (T.g) objNewInstance;
                if (!gVar2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (gVar != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    gVar = gVar2;
                }
            } catch (Throwable unused) {
            }
        }
        return gVar;
    }

    @Override // G1.c
    public G1.d j(G1.b bVar) {
        Context context = this.f3757b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        C1.w callback = (C1.w) bVar.f3230e;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (callback == null) {
            throw new IllegalArgumentException("Must set a callback to create the configuration.");
        }
        String str = (String) bVar.f3229d;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        G1.b configuration = new G1.b(context, str, callback, true);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new H1.i((Context) configuration.f3228c, (String) configuration.f3229d, (C1.w) configuration.f3230e, configuration.f3227b);
    }

    @Override // H2.r
    public q q0(w wVar) {
        switch (this.f3756a) {
            case 0:
                return new m(this.f3757b, 0);
            default:
                return new m(this.f3757b, 2);
        }
    }

    public /* synthetic */ k(Context context, int i7) {
        this.f3756a = i7;
        this.f3757b = context;
    }

    public k(Context context) {
        this.f3756a = 3;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3757b = context;
    }
}
