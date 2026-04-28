package Yb;

import Eb.b0;
import F0.C0470q;
import Fb.o;
import K9.p;
import K9.r;
import K9.t;
import M.AbstractC0561e0;
import M.C0575l0;
import M.S;
import Pb.C;
import Pb.D;
import a.AbstractC0687a;
import android.app.UiModeManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.view.View;
import android.view.ViewParent;
import com.example.shortsky.ad.model.AdInfoModel;
import com.facebook.B;
import com.facebook.C1135a;
import com.facebook.G;
import com.facebook.internal.O;
import com.formal.shortsky.R;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import e0.C3345a;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import ka.C3824s;
import ka.C3825t;
import ka.InterfaceC3787B;
import ka.InterfaceC3797L;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mb.u;
import na.C4084v;
import ob.AbstractC4133C;
import p6.C4212a;
import p6.C4213b;
import p6.C4220i;
import q2.C4244a;
import qb.InterfaceC4288A;
import qb.q;
import qb.s;
import sa.EnumC4419c;
import t.AbstractC4428f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l implements Db.d, Db.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static UiModeManager f8712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static AdInfoModel f8713b;

    public static final Fb.i G(Db.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Fb.i iVar = cVar instanceof Fb.i ? (Fb.i) cVar : null;
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + Reflection.getOrCreateKotlinClass(cVar.getClass()));
    }

    public static final o H(Db.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        o oVar = dVar instanceof o ? (o) dVar : null;
        if (oVar != null) {
            return oVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + Reflection.getOrCreateKotlinClass(dVar.getClass()));
    }

    public static L9.c I(L9.c builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.k();
        builder.f5375c = true;
        return builder.f5374b > 0 ? builder : L9.c.f5372d;
    }

    public static final void J(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        C0575l0 block = new C0575l0(view, null);
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(block, "block");
        lb.j jVar = new lb.j();
        jVar.f34250d = fc.a.i(jVar, jVar, block);
        while (jVar.hasNext()) {
            View view2 = (View) jVar.next();
            C3345a c3345a = (C3345a) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (c3345a == null) {
                c3345a = new C3345a();
                view2.setTag(R.id.pooling_container_listener_holder_tag, c3345a);
            }
            ArrayList arrayList = c3345a.f31288a;
            int iE0 = p.e0(arrayList);
            if (-1 < iE0) {
                AbstractC4549a.o(arrayList.get(iE0));
                throw null;
            }
        }
    }

    public static D K(D d9, D d10) {
        C c5 = new C(0);
        int size = d9.size();
        for (int i7 = 0; i7 < size; i7++) {
            String strG = d9.g(i7);
            String strJ = d9.j(i7);
            if ((!"Warning".equalsIgnoreCase(strG) || !u.g0(strJ, "1", false)) && ("Content-Length".equalsIgnoreCase(strG) || "Content-Encoding".equalsIgnoreCase(strG) || CommonGatewayClient.HEADER_CONTENT_TYPE.equalsIgnoreCase(strG) || !V(strG) || d10.b(strG) == null)) {
                c5.a(strG, strJ);
            }
        }
        int size2 = d10.size();
        for (int i9 = 0; i9 < size2; i9++) {
            String strG2 = d10.g(i9);
            if (!"Content-Length".equalsIgnoreCase(strG2) && !"Content-Encoding".equalsIgnoreCase(strG2) && !CommonGatewayClient.HEADER_CONTENT_TYPE.equalsIgnoreCase(strG2) && V(strG2)) {
                c5.a(strG2, d10.j(i9));
            }
        }
        return c5.e();
    }

    public static Sa.o L(String debugName, Iterable scopes) {
        Sa.n nVar;
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        jb.g scopes2 = new jb.g();
        Iterator it = scopes.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            nVar = Sa.n.f7370b;
            if (!zHasNext) {
                break;
            }
            Sa.o oVar = (Sa.o) it.next();
            if (oVar != nVar) {
                if (oVar instanceof Sa.a) {
                    r.p0(scopes2, ((Sa.a) oVar).f7331c);
                } else {
                    scopes2.add(oVar);
                }
            }
        }
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(scopes2, "scopes");
        int i7 = scopes2.f33519a;
        return i7 != 0 ? i7 != 1 ? new Sa.a(debugName, (Sa.o[]) scopes2.toArray(new Sa.o[0])) : (Sa.o) scopes2.get(0) : nVar;
    }

    public static C4213b M(String str, String str2) {
        V6.a aVar = new V6.a(str, str2);
        C4212a c4212aA = C4213b.a(V6.a.class);
        c4212aA.f36041e = 1;
        c4212aA.f36042f = new com.ss.ttvideoengine.strategy.f(aVar, 9);
        return c4212aA.b();
    }

    public static d N(int i7) {
        if (i7 != 0 && i7 == 1) {
            return new Z5.d();
        }
        return new Z5.i();
    }

    public static L9.c O() {
        return new L9.c(10);
    }

    public static final InterfaceC3811f R(InterfaceC3787B interfaceC3787B, Ia.b classId) {
        Intrinsics.checkNotNullParameter(interfaceC3787B, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        InterfaceC3814i interfaceC3814iS = S(interfaceC3787B, classId);
        if (interfaceC3814iS instanceof InterfaceC3811f) {
            return (InterfaceC3811f) interfaceC3814iS;
        }
        return null;
    }

    public static final InterfaceC3814i S(InterfaceC3787B interfaceC3787B, Ia.b classId) {
        Intrinsics.checkNotNullParameter(interfaceC3787B, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        D6.b bVar = La.o.f5434a;
        Intrinsics.checkNotNullParameter(interfaceC3787B, "<this>");
        if (interfaceC3787B.n0(La.o.f5434a) != null) {
            throw new ClassCastException();
        }
        InterfaceC3797L interfaceC3797LD0 = interfaceC3787B.d0(classId.f4102a);
        List listE = classId.f4103b.f4106a.e();
        Intrinsics.checkNotNullExpressionValue(listE, "pathSegments(...)");
        Sa.k kVar = ((C4084v) interfaceC3797LD0).f35187g;
        Object objC0 = t.C0(listE);
        Intrinsics.checkNotNullExpressionValue(objC0, "first(...)");
        InterfaceC3814i interfaceC3814iG = kVar.g((Ia.f) objC0, EnumC4419c.f37293g);
        if (interfaceC3814iG == null) {
            return null;
        }
        for (Ia.f fVar : listE.subList(1, listE.size())) {
            if (!(interfaceC3814iG instanceof InterfaceC3811f)) {
                return null;
            }
            Sa.o oVarH = ((InterfaceC3811f) interfaceC3814iG).H();
            Intrinsics.checkNotNull(fVar);
            InterfaceC3814i interfaceC3814iG2 = oVarH.g(fVar, EnumC4419c.f37293g);
            interfaceC3814iG = interfaceC3814iG2 instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iG2 : null;
            if (interfaceC3814iG == null) {
                return null;
            }
        }
        return interfaceC3814iG;
    }

    public static final InterfaceC3811f T(InterfaceC3787B interfaceC3787B, Ia.b classId, Y1.h notFoundClasses) {
        Intrinsics.checkNotNullParameter(interfaceC3787B, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        InterfaceC3811f interfaceC3811fR = R(interfaceC3787B, classId);
        return interfaceC3811fR != null ? interfaceC3811fR : notFoundClasses.t(classId, lb.k.Z(lb.k.V(lb.k.T(C3825t.f34037a, classId), C3824s.f34031b)));
    }

    public static C4213b U(String str, com.facebook.appevents.l lVar) {
        C4212a c4212aA = C4213b.a(V6.a.class);
        c4212aA.f36041e = 1;
        c4212aA.a(C4220i.a(Context.class));
        c4212aA.f36042f = new C0470q(12, str, lVar);
        return c4212aA.b();
    }

    public static boolean V(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static boolean W(String str) {
        R1.b bVar = R1.u.f6944a;
        Set<R1.l> setUnmodifiableSet = Collections.unmodifiableSet(R1.c.f6930c);
        HashSet hashSet = new HashSet();
        for (R1.l lVar : setUnmodifiableSet) {
            if (((R1.c) lVar).f6931a.equals(str)) {
                hashSet.add(lVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            R1.c cVar = (R1.c) ((R1.l) it.next());
            if (cVar.a() || cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public static List X(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        Intrinsics.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static g6.i Y(g6.i iVar) {
        if ((iVar instanceof g6.k) || (iVar instanceof g6.j)) {
            return iVar;
        }
        if (iVar instanceof Serializable) {
            return new g6.j(iVar);
        }
        g6.k kVar = new g6.k();
        kVar.f32345a = iVar;
        return kVar;
    }

    public static final com.facebook.C Z(C1135a c1135a, Uri imageUri, O o9) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        String path = imageUri.getPath();
        boolean zEqualsIgnoreCase = "file".equalsIgnoreCase(imageUri.getScheme());
        G g10 = G.f19421b;
        if (zEqualsIgnoreCase && path != null) {
            B b8 = new B(ParcelFileDescriptor.open(new File(path), com.ss.ttm.player.C.ENCODING_PCM_MU_LAW));
            Bundle bundle = new Bundle(1);
            bundle.putParcelable("file", b8);
            return new com.facebook.C(c1135a, "me/staging_resources", bundle, g10, o9);
        }
        if (!"content".equalsIgnoreCase(imageUri.getScheme())) {
            throw new com.facebook.p("The image Uri must be either a file:// or content:// Uri");
        }
        B b10 = new B(imageUri);
        Bundle bundle2 = new Bundle(1);
        bundle2.putParcelable("file", b10);
        return new com.facebook.C(c1135a, "me/staging_resources", bundle2, g10, o9);
    }

    public static void a0(View view, Z5.g gVar) {
        Q5.a aVar = gVar.f8783a.f8769b;
        if (aVar == null || !aVar.f6704a) {
            return;
        }
        float fI = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            fI += S.i((View) parent);
        }
        Z5.f fVar = gVar.f8783a;
        if (fVar.f8777l != fI) {
            fVar.f8777l = fI;
            gVar.n();
        }
    }

    public static final int b0(I4.d dVar, int i7) {
        if (dVar instanceof C4244a) {
            return ((C4244a) dVar).f36167b;
        }
        int iD = AbstractC4428f.d(i7);
        if (iD == 0) {
            return Integer.MIN_VALUE;
        }
        if (iD == 1) {
            return Integer.MAX_VALUE;
        }
        throw new A0.f();
    }

    public static final void c0(InterfaceC4288A interfaceC4288A, VolumeSettingsChange volumeSettingsChange) {
        Object objF = interfaceC4288A.f(volumeSettingsChange);
        if (!(objF instanceof qb.p)) {
        } else {
            Object obj = ((q) AbstractC4133C.A(N9.j.f5971a, new s(interfaceC4288A, volumeSettingsChange, null))).f36511a;
        }
    }

    @Override // Db.b
    public void A(Cb.g descriptor, int i7, String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        P(descriptor, i7);
        F(value);
    }

    @Override // Db.d
    public void B(char c5) {
        Q(Character.valueOf(c5));
    }

    @Override // Db.d
    public Db.b C(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return b(descriptor);
    }

    @Override // Db.d
    public abstract void D(int i7);

    @Override // Db.d
    public void F(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Q(value);
    }

    public void P(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    public void Q(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new Ab.i("Non-serializable " + Reflection.getOrCreateKotlinClass(value.getClass()) + " is not supported by " + Reflection.getOrCreateKotlinClass(getClass()) + " encoder");
    }

    @Override // Db.d
    public Db.b b(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    public void c(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // Db.b
    public void e(Cb.g descriptor, int i7, long j) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        P(descriptor, i7);
        q(j);
    }

    @Override // Db.d
    public void f(double d9) {
        Q(Double.valueOf(d9));
    }

    @Override // Db.d
    public abstract void g(byte b8);

    @Override // Db.b
    public void h(b0 descriptor, int i7, char c5) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        P(descriptor, i7);
        B(c5);
    }

    public void i(Cb.g descriptor, int i7, Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        P(descriptor, i7);
        AbstractC0687a.h(this, serializer, obj);
    }

    @Override // Db.b
    public void j(b0 descriptor, int i7, byte b8) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        P(descriptor, i7);
        g(b8);
    }

    @Override // Db.b
    public void k(Cb.g descriptor, int i7, float f5) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        P(descriptor, i7);
        y(f5);
    }

    @Override // Db.b
    public void l(Cb.g descriptor, int i7, boolean z3) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        P(descriptor, i7);
        w(z3);
    }

    @Override // Db.b
    public void m(Cb.g descriptor, int i7, Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        P(descriptor, i7);
        v(serializer, obj);
    }

    @Override // Db.b
    public void n(b0 descriptor, int i7, short s3) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        P(descriptor, i7);
        u(s3);
    }

    public boolean o(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return true;
    }

    @Override // Db.d
    public Db.d p(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // Db.d
    public abstract void q(long j);

    @Override // Db.b
    public Db.d r(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        P(descriptor, i7);
        return p(descriptor.g(i7));
    }

    @Override // Db.d
    public void s() {
        throw new Ab.i("'null' is not supported by default");
    }

    @Override // Db.b
    public void t(b0 descriptor, int i7, double d9) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        P(descriptor, i7);
        f(d9);
    }

    @Override // Db.d
    public abstract void u(short s3);

    @Override // Db.d
    public void v(Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        serializer.serialize(this, obj);
    }

    @Override // Db.d
    public void w(boolean z3) {
        Q(Boolean.valueOf(z3));
    }

    @Override // Db.d
    public void x(Cb.g enumDescriptor, int i7) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        Q(Integer.valueOf(i7));
    }

    @Override // Db.d
    public void y(float f5) {
        Q(Float.valueOf(f5));
    }

    @Override // Db.b
    public void z(int i7, int i9, Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        P(descriptor, i7);
        D(i9);
    }
}
