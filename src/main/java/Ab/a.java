package Ab;

import Eb.V;
import Eb.Z;
import Eb.l0;
import Eb.n0;
import Gb.o;
import J9.A;
import K9.t;
import K9.w;
import M.AbstractC0561e0;
import M.S;
import a0.C0692e;
import a0.RunnableC0689b;
import android.os.CancellationSignal;
import android.view.View;
import c0.C1023e;
import c0.RunnableC1020b;
import com.drake.statelayout.StateLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h2.C3592f;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import k0.C3745k;
import k0.K;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import rb.c0;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Lambda implements W9.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f324f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, int i7) {
        super(1);
        this.f323e = i7;
        this.f324f = obj;
    }

    /* JADX WARN: Type inference failed for: r5v25, types: [Fb.j, T, java.lang.Object] */
    @Override // W9.l
    public final Object invoke(Object obj) {
        int i7 = 0;
        switch (this.f323e) {
            case 0:
                Cb.a buildSerialDescriptor = (Cb.a) obj;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                ((b) this.f324f).getClass();
                w wVar = w.f4882a;
                buildSerialDescriptor.getClass();
                Intrinsics.checkNotNullParameter(wVar, "<set-?>");
                buildSerialDescriptor.f1059a = wVar;
                return A.f4453a;
            case 1:
                Cb.a buildSerialDescriptor2 = (Cb.a) obj;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor2, "$this$buildSerialDescriptor");
                AbstractC4550a.z(StringCompanionObject.INSTANCE);
                Cb.a.a(buildSerialDescriptor2, "type", l0.f2515b);
                Cb.a.a(buildSerialDescriptor2, AppMeasurementSdk.ConditionalUserProperty.VALUE, T8.a.f("kotlinx.serialization.Polymorphic<" + ((g) this.f324f).f331a.getSimpleName() + '>', Cb.l.f1093c, new Cb.g[0], Cb.k.f1092e));
                w wVar2 = w.f4882a;
                Intrinsics.checkNotNullParameter(wVar2, "<set-?>");
                buildSerialDescriptor2.f1059a = wVar2;
                return A.f4453a;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                Cb.h hVar = (Cb.h) this.f324f;
                sb2.append(hVar.f1082f[iIntValue]);
                sb2.append(": ");
                sb2.append(hVar.f1083g[iIntValue].h());
                return sb2.toString();
            case 3:
                View throttleClick = (View) obj;
                Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
                StateLayout stateLayout = (StateLayout) this.f324f;
                D3.g gVar = (D3.g) stateLayout.f19192a.get(D3.f.f1414a);
                StateLayout.j(stateLayout, gVar != null ? gVar.f1420b : null, false, false, 6);
                return A.f4453a;
            case 4:
                Cb.a buildSerialDescriptor3 = (Cb.a) obj;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor3, "$this$buildSerialDescriptor");
                ((V) this.f324f).getClass();
                w wVar3 = w.f4882a;
                buildSerialDescriptor3.getClass();
                Intrinsics.checkNotNullParameter(wVar3, "<set-?>");
                buildSerialDescriptor3.f1059a = wVar3;
                return A.f4453a;
            case 5:
                int iIntValue2 = ((Number) obj).intValue();
                StringBuilder sb3 = new StringBuilder();
                Z z3 = (Z) this.f324f;
                sb3.append(z3.f2479e[iIntValue2]);
                sb3.append(": ");
                sb3.append(z3.g(iIntValue2).h());
                return sb3.toString();
            case 6:
                Cb.a buildClassSerialDescriptor = (Cb.a) obj;
                Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                n0 n0Var = (n0) this.f324f;
                Cb.a.a(buildClassSerialDescriptor, "first", n0Var.f2523a.getDescriptor());
                Cb.a.a(buildClassSerialDescriptor, "second", n0Var.f2524b.getDescriptor());
                Cb.a.a(buildClassSerialDescriptor, "third", n0Var.f2525c.getDescriptor());
                return A.f4453a;
            case 7:
                Fb.j node = (Fb.j) obj;
                Intrinsics.checkNotNullParameter(node, "node");
                o oVar = (o) this.f324f;
                oVar.N(node, (String) t.L0(oVar.f3434a));
                return A.f4453a;
            case 8:
                ?? it = (Fb.j) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                ((Ref.ObjectRef) this.f324f).element = it;
                return A.f4453a;
            case 9:
                Intrinsics.checkNotNullParameter((IOException) obj, "it");
                byte[] bArr = Qb.c.f6778a;
                ((Rb.h) this.f324f).f7118l = true;
                return A.f4453a;
            case 10:
                ((CancellationSignal) this.f324f).cancel();
                return A.f4453a;
            case 11:
                U.b e2 = (U.b) obj;
                Intrinsics.checkNotNullParameter(e2, "e");
                C0692e c0692e = (C0692e) this.f324f;
                c0692e.g().execute(new RunnableC0689b(c0692e, e2, i7));
                return A.f4453a;
            case 12:
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(entry, "entry");
                Collection collection = (Collection) this.f324f;
                View view = (View) entry.getValue();
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                return Boolean.valueOf(t.v0(collection, S.k(view)));
            case 13:
                Throwable th = (Throwable) obj;
                androidx.work.m mVar = (androidx.work.m) this.f324f;
                if (th == null) {
                    if (!mVar.f10425a.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                } else if (th instanceof CancellationException) {
                    mVar.f10425a.cancel(true);
                } else {
                    c2.k kVar = mVar.f10425a;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    kVar.j(th);
                }
                return A.f4453a;
            case 14:
                U.b e10 = (U.b) obj;
                Intrinsics.checkNotNullParameter(e10, "e");
                C1023e c1023e = (C1023e) this.f324f;
                c1023e.h().execute(new RunnableC1020b(c1023e, e10, i7));
                return A.f4453a;
            case 15:
                ((C3592f) this.f324f).k = true;
                return A.f4453a;
            default:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    c0 c0Var = ((K) this.f324f).f33607g;
                    C3745k c3745k = new C3745k(th2);
                    c0Var.getClass();
                    c0Var.h(null, c3745k);
                }
                Object obj2 = K.k;
                K k = (K) this.f324f;
                synchronized (obj2) {
                    K.j.remove(k.c().getAbsolutePath());
                }
                return A.f4453a;
        }
    }
}
