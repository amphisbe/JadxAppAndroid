package z1;

import I.g;
import J9.A;
import T.h;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: renamed from: z1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4739b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MeasurementManager f39879a;

    public C4739b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) h.h());
        Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…:class.java\n            )");
        MeasurementManager mMeasurementManager = h.b(systemService);
        Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
        this.f39879a = mMeasurementManager;
    }

    public Object a(AbstractC4738a abstractC4738a, N9.d dVar) {
        new C4155k(1, fc.a.t(dVar)).s();
        h.i();
        throw null;
    }

    public Object b(N9.d frame) {
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        this.f39879a.getMeasurementApiStatus(new T.c(0), new g(c4155k));
        Object objR = c4155k.r();
        if (objR == O9.a.f6161a) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    public Object c(Uri uri, InputEvent inputEvent, N9.d frame) {
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        this.f39879a.registerSource(uri, inputEvent, new T.c(0), new g(c4155k));
        Object objR = c4155k.r();
        O9.a aVar = O9.a.f6161a;
        if (objR == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == aVar ? objR : A.f4453a;
    }

    public Object d(Uri uri, N9.d frame) {
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        this.f39879a.registerTrigger(uri, new T.c(0), new g(c4155k));
        Object objR = c4155k.r();
        O9.a aVar = O9.a.f6161a;
        if (objR == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == aVar ? objR : A.f4453a;
    }

    public Object e(AbstractC4740c abstractC4740c, N9.d dVar) {
        new C4155k(1, fc.a.t(dVar)).s();
        h.t();
        throw null;
    }

    public Object f(d dVar, N9.d dVar2) {
        new C4155k(1, fc.a.t(dVar2)).s();
        h.v();
        throw null;
    }
}
