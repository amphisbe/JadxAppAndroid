package Aa;

import Fb.z;
import Gb.y;
import J9.A;
import J9.AbstractC0492a;
import J9.C0493b;
import M.InterfaceC0583p0;
import Za.B;
import androidx.appcompat.widget.ActionBarContextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements InterfaceC0583p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f274c;

    public e(Fb.h configuration, y lexer) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.f274c = lexer;
        this.f272a = configuration.f3103c;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(Aa.e r12, J9.C0493b r13, P9.a r14) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Aa.e.d(Aa.e, J9.b, P9.a):java.lang.Object");
    }

    @Override // M.InterfaceC0583p0
    public void a() {
        this.f272a = true;
    }

    @Override // M.InterfaceC0583p0
    public void b() {
        super/*android.view.View*/.setVisibility(0);
        this.f272a = false;
    }

    @Override // M.InterfaceC0583p0
    public void c() {
        if (this.f272a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f274c;
        actionBarContextView.f9247f = null;
        super/*android.view.View*/.setVisibility(this.f273b);
    }

    public Fb.j e() {
        Fb.j wVar;
        Object obj;
        Object objInvoke;
        Object eVar;
        y yVar = (y) this.f274c;
        byte bX = yVar.x();
        if (bX == 1) {
            return g(true);
        }
        if (bX == 0) {
            return g(false);
        }
        if (bX != 6) {
            if (bX == 8) {
                return f();
            }
            y.s(yVar, AbstractC3879d.k(bX, "Cannot begin reading element, unexpected token: "), 0, null, 6);
            throw null;
        }
        int i7 = this.f273b + 1;
        this.f273b = i7;
        if (i7 == 200) {
            Gb.t block = new Gb.t(this, null);
            Intrinsics.checkNotNullParameter(block, "block");
            J9.w wVar2 = new J9.w();
            A a3 = A.f4453a;
            O9.a aVar = AbstractC0492a.f4456a;
            Intrinsics.checkNotNullParameter(wVar2, "<this>");
            Intrinsics.checkNotNullParameter(block, "block");
            C0493b c0493b = new C0493b();
            c0493b.f4457a = block;
            c0493b.f4458b = a3;
            Intrinsics.checkNotNull(c0493b, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            c0493b.f4459c = c0493b;
            O9.a aVar2 = AbstractC0492a.f4456a;
            c0493b.f4460d = aVar2;
            while (true) {
                obj = c0493b.f4460d;
                N9.d completion = c0493b.f4459c;
                if (completion == null) {
                    break;
                }
                if (Intrinsics.areEqual(aVar2, obj)) {
                    try {
                        Gb.t tVar = c0493b.f4457a;
                        A a7 = c0493b.f4458b;
                        if (tVar == null) {
                            Intrinsics.checkNotNullParameter(tVar, "<this>");
                            Intrinsics.checkNotNullParameter(completion, "completion");
                            Intrinsics.checkNotNullParameter(completion, "completion");
                            N9.i context = completion.getContext();
                            if (context == N9.j.f5971a) {
                                Intrinsics.checkNotNull(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
                                eVar = new O9.d(completion);
                            } else {
                                Intrinsics.checkNotNull(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
                                eVar = new O9.e(completion, context);
                            }
                            objInvoke = ((W9.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(tVar, 3)).invoke(c0493b, a7, eVar);
                        } else {
                            objInvoke = ((W9.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(tVar, 3)).invoke(c0493b, a7, completion);
                        }
                        if (objInvoke != O9.a.f6161a) {
                            completion.resumeWith(objInvoke);
                        }
                    } catch (Throwable th) {
                        completion.resumeWith(I4.d.e(th));
                    }
                } else {
                    c0493b.f4460d = aVar2;
                    completion.resumeWith(obj);
                }
            }
            I4.d.u(obj);
            wVar = (Fb.j) obj;
        } else {
            byte bK = yVar.k((byte) 6);
            if (yVar.x() == 4) {
                y.s(yVar, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!yVar.e()) {
                    break;
                }
                String strO = this.f272a ? yVar.o() : yVar.n();
                yVar.k((byte) 5);
                linkedHashMap.put(strO, e());
                bK = yVar.j();
                if (bK != 4) {
                    if (bK != 7) {
                        y.s(yVar, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (bK == 6) {
                yVar.k((byte) 7);
            } else if (bK == 4) {
                y.s(yVar, "Unexpected trailing comma", 0, null, 6);
                throw null;
            }
            wVar = new Fb.w(linkedHashMap);
        }
        this.f273b--;
        return wVar;
    }

    public Fb.c f() {
        y yVar = (y) this.f274c;
        byte bJ = yVar.j();
        if (yVar.x() == 4) {
            y.s(yVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (yVar.e()) {
            arrayList.add(e());
            bJ = yVar.j();
            if (bJ != 4) {
                boolean z3 = bJ == 9;
                int i7 = yVar.f3480d;
                if (!z3) {
                    y.s(yVar, "Expected end of the array or comma", i7, null, 4);
                    throw null;
                }
            }
        }
        if (bJ == 8) {
            yVar.k((byte) 9);
        } else if (bJ == 4) {
            y.s(yVar, "Unexpected trailing comma", 0, null, 6);
            throw null;
        }
        return new Fb.c(arrayList);
    }

    public z g(boolean z3) {
        y yVar = (y) this.f274c;
        String strO = (this.f272a || !z3) ? yVar.o() : yVar.n();
        return (z3 || !Intrinsics.areEqual(strO, "null")) ? new Fb.q(strO, z3) : Fb.u.f3127a;
    }

    public e(int i7, B b8, boolean z3) {
        this.f274c = b8;
        this.f273b = i7;
        this.f272a = z3;
    }

    public e(ActionBarContextView actionBarContextView) {
        this.f274c = actionBarContextView;
        this.f272a = false;
    }
}
