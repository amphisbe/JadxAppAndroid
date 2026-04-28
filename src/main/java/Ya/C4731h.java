package ya;

import J9.j;
import K9.q;
import K9.t;
import Ka.i;
import Sa.o;
import Yb.l;
import Za.AbstractC0680t;
import Za.AbstractC0685y;
import Za.B;
import Za.K;
import Za.U;
import Za.e0;
import ab.C0716f;
import ab.InterfaceC0714d;
import java.util.ArrayList;
import java.util.List;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: renamed from: ya.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4731h extends AbstractC0680t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4731h(B lowerBound, B upperBound) {
        super(lowerBound, upperBound);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        InterfaceC0714d.f9136a.b(lowerBound, upperBound);
    }

    public static final ArrayList A0(i iVar, AbstractC0685y abstractC0685y) {
        List<U> listB0 = abstractC0685y.b0();
        ArrayList arrayList = new ArrayList(q.k0(listB0, 10));
        for (U typeProjection : listB0) {
            Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
            StringBuilder sb2 = new StringBuilder();
            t.H0(l.X(typeProjection), sb2, ", ", (112 & 4) != 0 ? "" : null, (112 & 8) != 0 ? "" : null, -1, "...", (112 & 64) != 0 ? null : new Ka.h(iVar, 0));
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
        }
        return arrayList;
    }

    public static final String B0(String str, String str2) {
        if (!u.G(str, '<')) {
            return str;
        }
        return u.m0(str, '<') + '<' + str2 + '>' + u.k0('>', str, str);
    }

    @Override // Za.e0
    public final e0 u0(boolean z3) {
        return new C4731h(this.f9011b.u0(z3), this.f9012c.u0(z3));
    }

    @Override // Za.AbstractC0680t, Za.AbstractC0685y
    public final o v() {
        InterfaceC3814i interfaceC3814iD = h0().d();
        InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
        if (interfaceC3811f != null) {
            o oVarP = interfaceC3811f.P(new C4729f());
            Intrinsics.checkNotNullExpressionValue(oVarP, "getMemberScope(...)");
            return oVarP;
        }
        throw new IllegalStateException(("Incorrect classifier: " + h0().d()).toString());
    }

    @Override // Za.e0
    public final e0 w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C4731h(this.f9011b.w0(newAttributes), this.f9012c.w0(newAttributes));
    }

    @Override // Za.AbstractC0680t
    public final B x0() {
        return this.f9011b;
    }

    @Override // Za.AbstractC0680t
    public final String y0(i renderer, i options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        B b8 = this.f9011b;
        String strY = renderer.Y(b8);
        B b10 = this.f9012c;
        String strY2 = renderer.Y(b10);
        if (options.f4917d.n()) {
            return "raw (" + strY + ".." + strY2 + ')';
        }
        if (b10.b0().isEmpty()) {
            return renderer.E(strY, strY2, com.bumptech.glide.e.n(this));
        }
        ArrayList arrayListA0 = A0(renderer, b8);
        ArrayList arrayListA02 = A0(renderer, b10);
        String strJ0 = t.J0(arrayListA0, ", ", null, null, C4730g.f39826a, 30);
        ArrayList<j> arrayListI1 = t.i1(arrayListA0, arrayListA02);
        if (arrayListI1.isEmpty()) {
            strY2 = B0(strY2, strJ0);
        } else {
            for (j jVar : arrayListI1) {
                String str = (String) jVar.f4471a;
                String str2 = (String) jVar.f4472b;
                if (!Intrinsics.areEqual(str, u.X(str2, "out ")) && !Intrinsics.areEqual(str2, "*")) {
                    break;
                }
            }
            strY2 = B0(strY2, strJ0);
        }
        String strB0 = B0(strY, strJ0);
        return Intrinsics.areEqual(strB0, strY2) ? strB0 : renderer.E(strB0, strY2, com.bumptech.glide.e.n(this));
    }

    @Override // Za.e0
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public final AbstractC0680t v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.getClass();
        B type = this.f9011b;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        B type2 = this.f9012c;
        Intrinsics.checkNotNullParameter(type2, "type");
        Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C4731h(type, type2);
    }
}
