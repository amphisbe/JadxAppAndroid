package i4;

import C4.k;
import E4.N;
import J9.A;
import c4.C1042G;
import com.example.shortsky.modules.main.MainActivity;
import com.example.shortsky.modules.point.PointTaskActivity;
import com.google.gson.o;
import com.google.gson.p;
import com.hjq.toast.Toaster;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import n4.C4019d;
import n7.C4039a;
import n7.C4040b;
import n7.C4041c;
import o3.l;
import ob.AbstractC4133C;
import p4.C4201B;
import p4.v;
import q3.I;
import q4.m;
import q4.s;
import v4.C4520D;
import v4.x;
import y4.u;

/* JADX INFO: renamed from: i4.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3677h implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33224a;

    public /* synthetic */ C3677h(int i7) {
        this.f33224a = i7;
    }

    @Override // W9.a
    public final Object invoke() {
        A a3 = A.f4453a;
        switch (this.f33224a) {
            case 0:
                new k().q();
                return a3;
            case 2:
                new C1042G(null, 2).q();
                Intrinsics.checkNotNullParameter("invite_reward", "taskKey");
                AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new N("invite_reward", null), 3);
            case 1:
                return a3;
            case 3:
                p pVar = new p();
                pVar.j = false;
                com.google.gson.j jVar = com.google.gson.j.f20645e;
                Objects.requireNonNull(jVar);
                pVar.k = jVar;
                return pVar.a();
            case 4:
                Object value = l.f35396a.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                o oVar = (o) value;
                oVar.getClass();
                p pVar2 = new p(oVar);
                pVar2.f20681g = true;
                return pVar2.a();
            case 5:
                C4040b c4040b = v.f36013K;
                return new x();
            case 6:
                C4040b c4040b2 = v.f36013K;
                return new C4520D();
            case 7:
                return new I();
            case 8:
                return new I();
            case 9:
                C4039a c4039a = m.f36293I;
                new C1042G(null, 2).q();
                Intrinsics.checkNotNullParameter("invite_reward", "taskKey");
                AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new N("invite_reward", null), 3);
                return a3;
            case 10:
                C4040b c4040b3 = s.f36305I;
                new C1042G(null, 2).q();
                Intrinsics.checkNotNullParameter("invite_reward", "taskKey");
                AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new N("invite_reward", null), 3);
                return a3;
            case 11:
                lc.a aVar = jc.f.f33539g.f33544e;
                if (aVar != null) {
                    return aVar;
                }
                throw new IllegalArgumentException("Call 'setCache(File,long)' method to set the cache directory and size before using the cache");
            case 12:
                C4041c c4041c = MainActivity.f19344f;
                return new p4.m();
            case 13:
                C4041c c4041c2 = MainActivity.f19344f;
                return new C4201B();
            case 14:
                C4041c c4041c3 = MainActivity.f19344f;
                u.f39388J.getClass();
                return C4041c.l(0, false);
            case 15:
                C4041c c4041c4 = MainActivity.f19344f;
                return new v();
            case 16:
                C4041c c4041c5 = MainActivity.f19344f;
                return new v4.k();
            case 17:
                C1042G c1042g = new C1042G(null, 3);
                c1042g.q();
                return c1042g;
            case 18:
                int i7 = u4.e.f37792F;
                return a3;
            case 19:
                new C1042G(null, 3).q();
                return a3;
            case 20:
                C4019d c4019d = PointTaskActivity.f19362g;
                return a3;
            case 21:
                Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("task_login_tips"));
                return a3;
            case 22:
                C4041c c4041c6 = u.f39388J;
                return new q4.x();
            default:
                C4041c c4041c7 = u.f39388J;
                return new y4.s();
        }
    }
}
