package o7;

import Za.J;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.fragment.app.N;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.modules.point.PointRaceActivity;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import d4.C3303a;
import h6.l0;
import java.util.EnumMap;
import k0.x;
import k7.C3783b;
import kotlin.jvm.internal.Intrinsics;
import m6.C3924b;
import m6.InterfaceC3923a;
import mb.u;
import n6.AbstractC4033a;
import qa.n;
import r0.C4305g;
import rb.InterfaceC4368e;
import rb.InterfaceC4369f;
import rb.P;
import rb.c0;
import t6.InterfaceC4444a;
import ta.m;
import v5.j;
import v6.l;
import y4.s;
import y6.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements h7.d, OnTitleBarListener, InterfaceC4368e, InterfaceC4444a, q5.b, SuccessContinuation, N3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f35541b;

    public /* synthetic */ h(Object obj, int i7) {
        this.f35540a = i7;
        this.f35541b = obj;
    }

    public n a(m request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Ia.b bVar = request.f37580a;
        String strB = bVar.f4103b.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        String strZ = u.Z(strB, '.', '$');
        Ia.c cVar = bVar.f4102a;
        if (!cVar.d()) {
            strZ = cVar.b() + '.' + strZ;
        }
        Class clsM = u0.M((ClassLoader) this.f35541b, strZ);
        if (clsM != null) {
            return new n(clsM);
        }
        return null;
    }

    @Override // t6.InterfaceC4444a
    public void c(Bundle bundle) {
        C3924b c3924b = (C3924b) ((InterfaceC3923a) this.f35541b);
        c3924b.getClass();
        if (AbstractC4033a.f35009c.contains("clx")) {
            return;
        }
        boolean z3 = false;
        if (!AbstractC4033a.f35008b.contains("_ae")) {
            l0 l0Var = AbstractC4033a.f35010d;
            int size = l0Var.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    z3 = true;
                    break;
                }
                Object obj = l0Var.get(i7);
                i7++;
                if (bundle.containsKey((String) obj)) {
                    break;
                }
            }
        }
        if (z3) {
            bundle.putLong("_r", 1L);
            c3924b.f34515a.logEvent("clx", "_ae", bundle);
        }
    }

    @Override // rb.InterfaceC4368e
    public Object collect(InterfaceC4369f interfaceC4369f, N9.d dVar) {
        ((c0) ((P) this.f35541b)).collect(new x(interfaceC4369f, 1), dVar);
        return O9.a.f6161a;
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.n0(adInfoModel);
    }

    @Override // I9.a
    public Object get() {
        return new j((Context) ((C3303a) this.f35541b).f31009b, "com.google.android.datatransport.events", Integer.valueOf(j.f38204d).intValue());
    }

    @Override // h7.d
    public C3783b i(String str, int i7, EnumMap enumMap) {
        if (i7 != 15) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
        }
        return ((f) this.f35541b).i("0".concat(String.valueOf(str)), 8, enumMap);
    }

    @Override // N3.a
    public void o(AdInfoModel ad, boolean z3) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ((s) this.f35541b).v();
    }

    @Override // com.hjq.bar.OnTitleBarListener
    public void onLeftClick(TitleBar titleBar) {
        switch (this.f35540a) {
            case 2:
                N activity = ((q4.m) this.f35541b).getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            default:
                ((PointRaceActivity) this.f35541b).finish();
                break;
        }
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String str) {
        com.bumptech.glide.d.k0(adInfoModel, str);
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    @Override // N3.a
    public void t(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.h0(adInfoModel);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        if (((D6.c) obj) == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        J j = (J) this.f35541b;
        l.a((l) j.f8937c);
        l lVar = (l) j.f8937c;
        lVar.f38249m.I(lVar.f38243e.f38555a, null);
        lVar.f38253q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.m0(adInfoModel);
    }

    @Override // N3.a
    public void w(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.g0(adInfoModel);
    }

    public h(ClassLoader classLoader) {
        this.f35540a = 1;
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f35541b = classLoader;
    }

    public h(int i7) {
        this.f35540a = i7;
        switch (i7) {
            case 11:
                break;
            default:
                this.f35541b = new f(0);
                break;
        }
    }

    public h(TextView textView) {
        this.f35540a = 4;
        this.f35541b = new C4305g(textView);
    }
}
