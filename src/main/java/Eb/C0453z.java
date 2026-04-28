package Eb;

import B.RunnableC0324a;
import a0.C0692e;
import a0.RunnableC0689b;
import android.content.Context;
import android.util.Log;
import c0.C1023e;
import c0.RunnableC1020b;
import c0.RunnableC1022d;
import java.io.File;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import m0.C3903b;

/* JADX INFO: renamed from: Eb.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0453z extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2568g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0453z(int i7, Object obj, Object obj2) {
        super(0);
        this.f2566e = i7;
        this.f2567f = obj;
        this.f2568g = obj2;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f2566e) {
            case 0:
                A a3 = (A) this.f2567f;
                a3.getClass();
                Enum[] enumArr = a3.f2428a;
                C0452y c0452y = new C0452y((String) this.f2568g, enumArr.length);
                for (Enum r02 : enumArr) {
                    c0452y.j(r02.name(), false);
                }
                return c0452y;
            case 1:
                Log.i("PlayServicesImpl", "During clear credential, signed out successfully!");
                ((Executor) this.f2567f).execute(new RunnableC0324a((T.f) this.f2568g, 9));
                return J9.A.f4453a;
            case 2:
                C0692e c0692e = (C0692e) this.f2567f;
                c0692e.g().execute(new A0.p(23, c0692e, (T.m) this.f2568g));
                return J9.A.f4453a;
            case 3:
                C0692e c0692e2 = (C0692e) this.f2567f;
                c0692e2.g().execute(new RunnableC0689b(c0692e2, (U.b) this.f2568g, 1));
                return J9.A.f4453a;
            case 4:
                C0692e c0692e3 = (C0692e) this.f2567f;
                c0692e3.g().execute(new A0.p(25, c0692e3, (U.a) this.f2568g));
                return J9.A.f4453a;
            case 5:
                C1023e c1023e = (C1023e) this.f2567f;
                c1023e.h().execute(new A0.p(27, c1023e, (T.m) this.f2568g));
                return J9.A.f4453a;
            case 6:
                C1023e c1023e2 = (C1023e) this.f2567f;
                c1023e2.h().execute(new RunnableC1020b(c1023e2, (U.b) this.f2568g, 1));
                return J9.A.f4453a;
            case 7:
                C1023e c1023e3 = (C1023e) this.f2567f;
                c1023e3.h().execute(new A0.p(29, c1023e3, (U.a) this.f2568g));
                return J9.A.f4453a;
            case 8:
                C1023e c1023e4 = (C1023e) this.f2567f;
                c1023e4.h().execute(new RunnableC1022d(0, c1023e4, (U.c) this.f2568g));
                return J9.A.f4453a;
            default:
                Context applicationContext = (Context) this.f2567f;
                Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                String name = ((C3903b) this.f2568g).f34442a;
                Intrinsics.checkNotNullParameter(applicationContext, "<this>");
                Intrinsics.checkNotNullParameter(name, "name");
                String fileName = Intrinsics.stringPlus(name, ".preferences_pb");
                Intrinsics.checkNotNullParameter(applicationContext, "<this>");
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                return new File(applicationContext.getApplicationContext().getFilesDir(), Intrinsics.stringPlus("datastore/", fileName));
        }
    }
}
