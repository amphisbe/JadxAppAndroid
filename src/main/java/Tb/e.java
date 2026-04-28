package Tb;

import Pb.AbstractC0616y;
import Pb.Q;
import Pb.V;
import Pb.W;
import Pb.X;
import Pb.Z;
import Wb.C0634a;
import Wb.D;
import Wb.EnumC0635b;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f7627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0616y f7628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f7629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ub.e f7630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f7633g;

    public e(j call, AbstractC0616y eventListener, f finder, Ub.e codec) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.f7627a = call;
        this.f7628b = eventListener;
        this.f7629c = finder;
        this.f7630d = codec;
        this.f7633g = codec.b();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final IOException a(long j, boolean z3, boolean z7, IOException iOException) {
        if (iOException != null) {
            e(iOException);
        }
        AbstractC0616y abstractC0616y = this.f7628b;
        j jVar = this.f7627a;
        if (z7) {
            if (iOException != null) {
                abstractC0616y.requestFailed(jVar, iOException);
            } else {
                abstractC0616y.requestBodyEnd(jVar, j);
            }
        }
        if (z3) {
            if (iOException != null) {
                abstractC0616y.responseFailed(jVar, iOException);
            } else {
                abstractC0616y.responseBodyEnd(jVar, j);
            }
        }
        return jVar.h(this, z7, z3, iOException);
    }

    public final c b(Q request, boolean z3) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f7631e = z3;
        V v10 = request.f6507d;
        Intrinsics.checkNotNull(v10);
        long jContentLength = v10.contentLength();
        this.f7628b.requestBodyStart(this.f7627a);
        return new c(this, this.f7630d.h(request, jContentLength), jContentLength);
    }

    public final Z c(X response) throws IOException {
        Ub.e eVar = this.f7630d;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            String strF = X.f(response, CommonGatewayClient.HEADER_CONTENT_TYPE);
            long jD = eVar.d(response);
            return new Z(strF, jD, U8.b.d(new d(this, eVar.e(response), jD)));
        } catch (IOException e2) {
            this.f7628b.responseFailed(this.f7627a, e2);
            e(e2);
            throw e2;
        }
    }

    public final W d(boolean z3) throws IOException {
        try {
            W wF = this.f7630d.f(z3);
            if (wF != null) {
                Intrinsics.checkNotNullParameter(this, "deferredTrailers");
                wF.f6527m = this;
            }
            return wF;
        } catch (IOException e2) {
            this.f7628b.responseFailed(this.f7627a, e2);
            e(e2);
            throw e2;
        }
    }

    public final void e(IOException iOException) {
        this.f7632f = true;
        this.f7629c.c(iOException);
        l lVarB = this.f7630d.b();
        j call = this.f7627a;
        synchronized (lVarB) {
            try {
                Intrinsics.checkNotNullParameter(call, "call");
                if (!(iOException instanceof D)) {
                    if (!(lVarB.f7669g != null) || (iOException instanceof C0634a)) {
                        lVarB.j = true;
                        if (lVarB.f7673m == 0) {
                            l.d(call.f7648a, lVarB.f7664b, iOException);
                            lVarB.f7672l++;
                        }
                    }
                } else if (((D) iOException).f8142a == EnumC0635b.REFUSED_STREAM) {
                    int i7 = lVarB.f7674n + 1;
                    lVarB.f7674n = i7;
                    if (i7 > 1) {
                        lVarB.j = true;
                        lVarB.f7672l++;
                    }
                } else if (((D) iOException).f8142a != EnumC0635b.CANCEL || !call.f7660o) {
                    lVarB.j = true;
                    lVarB.f7672l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
