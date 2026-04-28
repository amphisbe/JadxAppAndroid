package pa;

import B.L;
import D2.F;
import J9.A;
import N9.i;
import Pb.W;
import Pb.X;
import Pb.b0;
import Yb.l;
import a.AbstractC0687a;
import a5.AbstractC0702b;
import android.app.UiModeManager;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.N;
import com.example.shortsky.modules.point.PointRuleActivity;
import com.google.android.gms.tasks.Task;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import h6.I;
import h6.M;
import h6.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import org.json.JSONException;
import org.json.JSONObject;
import q4.s;
import qb.EnumC4291a;
import r1.C4309A;
import r1.C4310B;
import r1.C4316b;
import r1.C4319e;
import r1.C4320f;
import r1.C4321g;
import r1.C4324j;
import r1.C4327m;
import r1.C4330p;
import r1.C4332r;
import r1.C4333s;
import r1.C4334t;
import r1.C4336v;
import r1.InterfaceC4314F;
import rb.C4376m;
import rb.InterfaceC4368e;
import rb.InterfaceC4369f;
import rb.O;
import rb.S;
import sb.n;
import sb.o;
import sb.p;
import t.AbstractC4428f;
import v6.j;
import v6.x;
import y0.C4654p;
import y0.C4655q;
import y6.u0;

/* JADX INFO: renamed from: pa.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4227c implements OnTitleBarListener, S, InterfaceC4368e, p, uc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36094b;

    public /* synthetic */ C4227c(Object obj, int i7) {
        this.f36093a = i7;
        this.f36094b = obj;
    }

    @Override // uc.a
    public Object D(X x3) {
        W wK = x3.k();
        b0 b0Var = x3.f6534g;
        wK.f6523g = new qc.a(b0Var.contentType(), b0Var.contentLength());
        X xA = wK.a();
        Object obj = null;
        if (!xA.h()) {
            try {
                Objects.requireNonNull(android.support.v4.media.session.a.f(b0Var), "body == null");
                if (xA.h()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                return new qc.c(0, xA, obj);
            } finally {
                b0Var.close();
            }
        }
        int i7 = xA.f6531d;
        if (i7 == 204 || i7 == 205) {
            b0Var.close();
            if (xA.h()) {
                return new qc.c(0, xA, obj);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        Object objD = ((L) this.f36094b).D(x3);
        if (xA.h()) {
            return new qc.c(0, xA, objD);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public JSONObject a(View view) {
        int currentModeType;
        JSONObject jSONObjectA = B7.b.a(0, 0, 0, 0);
        UiModeManager uiModeManager = l.f8712a;
        try {
            jSONObjectA.put("noOutputDevice", B7.a.f553a[AbstractC4428f.d((uiModeManager == null || (currentModeType = uiModeManager.getCurrentModeType()) == 1 || currentModeType != 4) ? 2 : AbstractC0702b.f9110a)] == 1);
        } catch (JSONException e2) {
            AbstractC0687a.b("Error with setting output device status", e2);
        }
        return jSONObjectA;
    }

    public void b(int i7, boolean z3) {
        F f5 = (F) this.f36094b;
        if (z3) {
            f5.c(i7);
        } else {
            f5.getClass();
        }
    }

    public InterfaceC4314F c(int i7, a2.f fVar) {
        if (i7 != 2) {
            String str = (String) fVar.f9076b;
            if (i7 == 3 || i7 == 4) {
                return new C4336v(new C4334t(str));
            }
            if (i7 == 21) {
                return new C4336v(new C4321g());
            }
            if (i7 == 27) {
                return new C4336v(new C4330p(new C4310B(f(fVar), 0), false, false));
            }
            if (i7 == 36) {
                return new C4336v(new C4332r(new C4310B(f(fVar), 0)));
            }
            if (i7 == 89) {
                return new C4336v(new C4321g((List) fVar.f9077c));
            }
            if (i7 == 138) {
                return new C4336v(new C4320f(str));
            }
            if (i7 == 172) {
                return new C4336v(new C4316b(str, 1));
            }
            if (i7 == 257) {
                return new C4309A(new a2.f("application/vnd.dvb.ait", 21));
            }
            if (i7 == 134) {
                return new C4309A(new a2.f(MimeTypes.APPLICATION_SCTE35, 21));
            }
            if (i7 != 135) {
                switch (i7) {
                    case 15:
                        return new C4336v(new C4319e(false, str));
                    case 16:
                        return new C4336v(new C4327m(new C4310B(f(fVar), 1)));
                    case 17:
                        return new C4336v(new C4333s(str));
                    default:
                        switch (i7) {
                            case 128:
                                break;
                            case 129:
                                break;
                            case 130:
                            default:
                                return null;
                        }
                        break;
                }
            }
            return new C4336v(new C4316b(str, 0));
        }
        return new C4336v(new C4324j(new C4310B(f(fVar), 1)));
    }

    @Override // rb.InterfaceC4368e
    public Object collect(InterfaceC4369f interfaceC4369f, N9.d frame) throws Throwable {
        switch (this.f36093a) {
            case 3:
                return ((O) this.f36094b).collect(interfaceC4369f, frame);
            default:
                o oVar = new o((C4376m) this.f36094b, interfaceC4369f, null);
                n nVar = new n(frame, frame.getContext());
                Object objQ = android.support.v4.media.session.a.Q(nVar, nVar, oVar);
                O9.a aVar = O9.a.f6161a;
                if (objQ == aVar) {
                    Intrinsics.checkNotNullParameter(frame, "frame");
                }
                return objQ == aVar ? objQ : A.f4453a;
        }
    }

    public V6.c d(Ia.b classId, Ha.f jvmMetadataVersion) {
        C4226b c4226bG;
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        String strB = classId.f4103b.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        String strZ = u.Z(strB, '.', '$');
        Ia.c cVar = classId.f4102a;
        if (!cVar.d()) {
            strZ = cVar + '.' + strZ;
        }
        Class clsM = u0.M((ClassLoader) this.f36094b, strZ);
        if (clsM == null || (c4226bG = C8.a.g(clsM)) == null) {
            return null;
        }
        return new V6.c(c4226bG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6 */
    public List f(a2.f fVar) {
        String str;
        int i7;
        A0.u uVar = new A0.u((byte[]) fVar.f9078d);
        ArrayList arrayList = (M) this.f36094b;
        while (uVar.a() > 0) {
            int iO = uVar.o();
            int iO2 = uVar.f68a + uVar.o();
            if (iO == 134) {
                arrayList = new ArrayList();
                int iO3 = uVar.o() & 31;
                for (int i9 = 0; i9 < iO3; i9++) {
                    String strM = uVar.m(3, g6.d.f32332c);
                    int iO4 = uVar.o();
                    boolean z3 = (iO4 & 128) != 0;
                    if (z3) {
                        i7 = iO4 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i7 = 1;
                    }
                    byte bO = (byte) uVar.o();
                    uVar.z(1);
                    List listSingletonList = z3 ? Collections.singletonList((bO & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    C4654p c4654p = new C4654p();
                    c4654p.k = str;
                    c4654p.f39140c = strM;
                    c4654p.f39136C = i7;
                    c4654p.f39148m = listSingletonList;
                    arrayList.add(new C4655q(c4654p));
                }
            }
            uVar.y(iO2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    public void g(D6.e eVar, Thread thread, Throwable th) {
        Task taskContinueWithTask;
        v6.l lVar = (v6.l) this.f36094b;
        synchronized (lVar) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            w6.b bVar = lVar.f38243e.f38555a;
            j jVar = new j(lVar, jCurrentTimeMillis, th, thread, eVar);
            synchronized (bVar.f38548b) {
                taskContinueWithTask = bVar.f38549c.continueWithTask(bVar.f38547a, new com.ss.ttvideoengine.strategy.f(jVar, 20));
                bVar.f38549c = taskContinueWithTask;
            }
            try {
                x.a(taskContinueWithTask);
            } catch (TimeoutException unused) {
                Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override // sb.p
    public InterfaceC4368e j(i iVar, int i7, EnumC4291a enumC4291a) {
        return rb.W.k(this, iVar, i7, enumC4291a);
    }

    @Override // com.hjq.bar.OnTitleBarListener
    public void onLeftClick(TitleBar titleBar) {
        switch (this.f36093a) {
            case 1:
                N activity = ((s) this.f36094b).getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            default:
                ((PointRuleActivity) this.f36094b).finish();
                break;
        }
    }

    public C4227c(ClassLoader classLoader) {
        this.f36093a = 0;
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f36094b = classLoader;
    }

    public C4227c(int i7) {
        this.f36093a = i7;
        switch (i7) {
            case 9:
                this.f36094b = new F(9);
                break;
            default:
                I i9 = M.f32673b;
                this.f36094b = l0.f32726e;
                break;
        }
    }
}
