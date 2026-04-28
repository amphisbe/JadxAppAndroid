package fc;

import Ba.s;
import Ia.c;
import Ia.f;
import K9.A;
import K9.B;
import K9.q;
import K9.t;
import K9.w;
import N9.i;
import N9.j;
import O9.b;
import O9.e;
import W9.l;
import W9.p;
import Za.AbstractC0685y;
import Za.f0;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.K0;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.layoutmanager.HoverGridLayoutManager;
import com.drake.brv.layoutmanager.HoverLinearLayoutManager;
import com.facebook.appevents.n;
import com.hjq.shape.layout.ShapeRecyclerView;
import fa.InterfaceC3487g;
import ia.C3686c;
import ia.C3689f;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import k6.AbstractC3777b;
import ka.AbstractC3822q;
import ka.C3802Q;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3807b;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import la.C3859f;
import la.C3860g;
import m.AbstractC3879d;
import n4.C4019d;
import n6.C4034b;
import na.C4054J;
import na.C4061Q;
import na.C4082t;
import p6.C4213b;
import p6.C4218g;
import p6.C4219h;
import p6.C4220i;
import p6.C4221j;
import r3.d;
import r3.g;
import y0.F;
import y2.AbstractC4667b;
import y2.AbstractC4668c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public a(C4019d c4019d, C4034b c4034b) {
    }

    public static void A(final View view, final l block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        final long j = 500;
        view.setOnClickListener(new View.OnClickListener() { // from class: T3.A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                View this_setOnClick = view;
                Intrinsics.checkNotNullParameter(this_setOnClick, "$this_setOnClick");
                W9.l block2 = block;
                Intrinsics.checkNotNullParameter(block2, "$block");
                if (fc.a.u(this_setOnClick, j)) {
                    block2.invoke(this_setOnClick);
                } else {
                    y2.g.a("onClick: 拦截重复点击");
                }
            }
        });
    }

    public static final void B(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        viewGroup.setPadding(viewGroup.getPaddingLeft(), com.gyf.immersionbar.a.a(viewGroup.getContext(), "status_bar_height") + viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
        if (viewGroup.getMinimumHeight() > 0) {
            viewGroup.setMinimumHeight(com.gyf.immersionbar.a.a(viewGroup.getContext(), "status_bar_height") + viewGroup.getMinimumHeight());
        }
    }

    public static final d C(RecyclerView recyclerView, p block) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        d dVar = new d();
        block.invoke(dVar, recyclerView);
        recyclerView.setAdapter(dVar);
        return dVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void D(android.content.Context r2, java.lang.String r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "android.intent.action.SEND"
            r0.setAction(r1)
            java.lang.String r1 = "text/plain"
            r0.setType(r1)
            java.lang.String r1 = "android.intent.extra.TEXT"
            r0.putExtra(r1, r4)
            if (r3 == 0) goto L75
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L22
            goto L2e
        L22:
            android.content.pm.PackageManager r4 = r2.getPackageManager()     // Catch: java.lang.Exception -> L2e
            r1 = 0
            r4.getPackageInfo(r3, r1)     // Catch: java.lang.Exception -> L2e
            r0.setPackage(r3)
            goto L75
        L2e:
            int r2 = r3.hashCode()
            switch(r2) {
                case -1897170512: goto L5a;
                case -1547699361: goto L4e;
                case 10619783: goto L42;
                case 714499313: goto L36;
                default: goto L35;
            }
        L35:
            goto L62
        L36:
            java.lang.String r2 = "com.facebook.katana"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L3f
            goto L62
        L3f:
            java.lang.String r2 = "FaceBook"
            goto L67
        L42:
            java.lang.String r2 = "com.twitter.android"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L4b
            goto L62
        L4b:
            java.lang.String r2 = "Twitter"
            goto L67
        L4e:
            java.lang.String r2 = "com.whatsapp"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L57
            goto L62
        L57:
            java.lang.String r2 = "Whatsapp"
            goto L67
        L5a:
            java.lang.String r2 = "org.telegram.messenger"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L65
        L62:
            java.lang.String r2 = ""
            goto L67
        L65:
            java.lang.String r2 = "Telegram"
        L67:
            java.lang.String r3 = "share_error"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.String r2 = com.example.shortsky.common.language.e.b(r3, r2)
            com.hjq.toast.Toaster.show(r2)
            return
        L75:
            java.lang.String r3 = "Share to..."
            android.content.Intent r3 = android.content.Intent.createChooser(r0, r3)
            r2.startActivity(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fc.a.D(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public static Object E(p pVar, Object obj, N9.d completion) {
        Object eVar;
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        Intrinsics.checkNotNullParameter(completion, "completion");
        i context = completion.getContext();
        if (context == j.f5971a) {
            Intrinsics.checkNotNull(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            eVar = new O9.d(completion);
        } else {
            Intrinsics.checkNotNull(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            eVar = new e(completion, context);
        }
        return ((p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(obj, eVar);
    }

    public static String a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static final c b(c cVar, String str) {
        c cVarC = cVar.c(f.e(str));
        Intrinsics.checkNotNullExpressionValue(cVarC, "child(...)");
        return cVarC;
    }

    public static K0 c(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        float alpha = view.getAlpha();
        K0 k02 = K0.f9951d;
        if (alpha == 0.0f && view.getVisibility() == 0) {
            return k02;
        }
        int visibility = view.getVisibility();
        if (visibility == 0) {
            return K0.f9949b;
        }
        if (visibility == 4) {
            return k02;
        }
        if (visibility == 8) {
            return K0.f9950c;
        }
        throw new IllegalArgumentException(AbstractC3879d.k(visibility, "Unknown visibility "));
    }

    public static Object d(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static void e(InterfaceC3487g interfaceC3487g, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (AbstractC3777b.m(interfaceC3487g) == args.length) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Callable expects ");
        sb2.append(AbstractC3777b.m(interfaceC3487g));
        sb2.append(" arguments, but ");
        throw new IllegalArgumentException(AbstractC3879d.p(sb2, args.length, " were provided."));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String f(ka.InterfaceC3827v r4, int r5) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fc.a.f(ka.v, int):java.lang.String");
    }

    public static final String g(InterfaceC3807b interfaceC3807b) {
        Intrinsics.checkNotNullParameter(interfaceC3807b, "<this>");
        if (La.e.o(interfaceC3807b)) {
            return null;
        }
        InterfaceC3817l interfaceC3817lD = interfaceC3807b.d();
        InterfaceC3811f interfaceC3811f = interfaceC3817lD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3817lD : null;
        if (interfaceC3811f == null || interfaceC3811f.getName().f4116b) {
            return null;
        }
        InterfaceC3807b interfaceC3807bA = interfaceC3807b.a();
        C4054J c4054j = interfaceC3807bA instanceof C4054J ? (C4054J) interfaceC3807bA : null;
        if (c4054j == null) {
            return null;
        }
        return n.y(interfaceC3811f, f(c4054j, 3));
    }

    public static C3689f h(C3686c functionClass, boolean z3) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(functionClass, "functionClass");
        List list = functionClass.k;
        C3689f c3689f = new C3689f(functionClass, null, EnumC3808c.f33990a, z3);
        C4082t c4082tS0 = functionClass.s0();
        w wVar = w.f4882a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((W) obj).getVariance() != f0.f8985d) {
                break;
            }
            arrayList.add(obj);
        }
        Cb.j jVarH1 = t.h1(arrayList);
        ArrayList arrayList2 = new ArrayList(q.k0(jVarH1, 10));
        Iterator it = jVarH1.iterator();
        while (true) {
            B b8 = (B) it;
            if (!b8.f4857b.hasNext()) {
                w wVar2 = wVar;
                c3689f.K0(null, c4082tS0, wVar2, wVar2, arrayList2, ((W) t.L0(list)).f(), EnumC3786A.f33965e, AbstractC3822q.f34021e);
                c3689f.f35173w = true;
                return c3689f;
            }
            A a3 = (A) b8.next();
            int i7 = a3.f4854a;
            W w9 = (W) a3.f4855b;
            String strB = w9.getName().b();
            Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
            if (Intrinsics.areEqual(strB, "T")) {
                lowerCase = "instance";
            } else if (Intrinsics.areEqual(strB, ExifInterface.LONGITUDE_EAST)) {
                lowerCase = "receiver";
            } else {
                lowerCase = strB.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            C3859f c3859f = C3860g.f34179a;
            f fVarE = f.e(lowerCase);
            Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
            Za.B bF = w9.f();
            Intrinsics.checkNotNullExpressionValue(bF, "getDefaultType(...)");
            C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            w wVar3 = wVar;
            ArrayList arrayList3 = arrayList2;
            arrayList3.add(new C4061Q(c3689f, null, i7, c3859f, fVarE, bF, false, false, false, null, NO_SOURCE));
            arrayList2 = arrayList3;
            wVar = wVar3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static N9.d i(N9.d dVar, N9.d completion, p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (pVar instanceof P9.a) {
            return ((P9.a) pVar).create(dVar, completion);
        }
        i context = completion.getContext();
        return context == j.f5971a ? new b(completion, dVar, pVar) : new O9.c(completion, context, pVar, dVar);
    }

    public static void l(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i7 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (C4218g c4218g : (Set) it2.next()) {
                        for (C4220i c4220i : c4218g.f36060a.f36046c) {
                            if (c4220i.f36067c == 0) {
                                Set<C4218g> set = (Set) map.get(new C4219h(c4220i.f36065a, c4220i.f36066b == 2));
                                if (set != null) {
                                    for (C4218g c4218g2 : set) {
                                        c4218g.f36061b.add(c4218g2);
                                        c4218g2.f36062c.add(c4218g);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<C4218g> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (C4218g c4218g3 : hashSet) {
                    if (c4218g3.f36062c.isEmpty()) {
                        hashSet2.add(c4218g3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    C4218g c4218g4 = (C4218g) hashSet2.iterator().next();
                    hashSet2.remove(c4218g4);
                    i7++;
                    for (C4218g c4218g5 : c4218g4.f36061b) {
                        c4218g5.f36062c.remove(c4218g4);
                        if (c4218g5.f36062c.isEmpty()) {
                            hashSet2.add(c4218g5);
                        }
                    }
                }
                if (i7 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (C4218g c4218g6 : hashSet) {
                    if (!c4218g6.f36062c.isEmpty() && !c4218g6.f36061b.isEmpty()) {
                        arrayList2.add(c4218g6.f36060a);
                    }
                }
                throw new C4221j("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
            C4213b c4213b = (C4213b) it.next();
            C4218g c4218g7 = new C4218g(c4213b);
            for (p6.q qVar : c4213b.f36045b) {
                boolean z3 = c4213b.f36048e == 0;
                C4219h c4219h = new C4219h(qVar, !z3);
                if (!map.containsKey(c4219h)) {
                    map.put(c4219h, new HashSet());
                }
                Set set2 = (Set) map.get(c4219h);
                if (!set2.isEmpty() && z3) {
                    throw new IllegalArgumentException("Multiple components provide " + qVar + ".");
                }
                set2.add(c4218g7);
            }
        }
    }

    public static final void m(RecyclerView recyclerView, l block) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        g gVar = new g(context);
        block.invoke(gVar);
        recyclerView.addItemDecoration(gVar);
    }

    public static final d n(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        d dVar = adapter instanceof d ? (d) adapter : null;
        if (dVar != null) {
            return dVar;
        }
        throw new NullPointerException("RecyclerView without BindingAdapter");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        if (r2 == 1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a7, code lost:
    
        if (r2 != 3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b9, code lost:
    
        if (r2 == 2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00e6, code lost:
    
        if (r2 == 1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062 A[PHI: r2
  0x0062: PHI (r2v11 int) = (r2v4 int), (r2v15 int), (r2v19 int), (r2v23 int), (r2v30 int), (r2v28 int) binds: [B:75:0x00e2, B:65:0x00c2, B:58:0x00b0, B:51:0x00a0, B:44:0x008c, B:30:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.gyf.immersionbar.f o(android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fc.a.o(android.content.Context):com.gyf.immersionbar.f");
    }

    public static Nb.a p(int i7, ArrayList arrayList) {
        Nb.a aVar;
        if (i7 >= 0 && i7 <= arrayList.size() - 1) {
            return (Nb.a) arrayList.get(i7);
        }
        Nb.a aVar2 = new Nb.a();
        if (i7 < 0) {
            aVar = (Nb.a) arrayList.get(0);
        } else {
            i7 = (i7 - arrayList.size()) + 1;
            aVar = (Nb.a) AbstractC3879d.j(1, arrayList);
        }
        aVar2.f5991a = (aVar.a() * i7) + aVar.f5991a;
        aVar2.f5992b = aVar.f5992b;
        aVar2.f5993c = (aVar.a() * i7) + aVar.f5993c;
        aVar2.f5994d = (aVar.a() * i7) + aVar.f5994d;
        aVar2.f5995e = (aVar.a() * i7) + aVar.f5995e;
        return aVar2;
    }

    public static final List q(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        return n(recyclerView).f36885A;
    }

    public static final ArrayList r(ShapeRecyclerView shapeRecyclerView) {
        Intrinsics.checkNotNullParameter(shapeRecyclerView, "<this>");
        ArrayList arrayList = n(shapeRecyclerView).f36885A;
        if (arrayList == null) {
            arrayList = null;
        }
        if (arrayList != null) {
            return arrayList;
        }
        throw new NullPointerException("[BindingAdapter.models] is null, no data");
    }

    public static void s(RecyclerView recyclerView, int i7, int i9) {
        boolean z3 = (i9 & 8) != 0;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        HoverGridLayoutManager hoverGridLayoutManager = new HoverGridLayoutManager(recyclerView.getContext(), i7, 1, false);
        hoverGridLayoutManager.f19173h = z3;
        recyclerView.setLayoutManager(hoverGridLayoutManager);
    }

    public static N9.d t(N9.d dVar) {
        N9.d dVarIntercepted;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        P9.c cVar = dVar instanceof P9.c ? (P9.c) dVar : null;
        return (cVar == null || (dVarIntercepted = cVar.intercepted()) == null) ? dVar : dVarIntercepted;
    }

    public static final boolean u(View view, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ConcurrentHashMap concurrentHashMap = AbstractC4668c.f39253a;
        return AbstractC4668c.a(j, String.valueOf(view.hashCode()));
    }

    public static void v(RecyclerView recyclerView, int i7) {
        int i9 = (i7 & 1) != 0 ? 1 : 0;
        boolean z3 = (i7 & 4) != 0;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        HoverLinearLayoutManager hoverLinearLayoutManager = new HoverLinearLayoutManager(recyclerView.getContext(), i9, false);
        hoverLinearLayoutManager.f19181h = z3;
        hoverLinearLayoutManager.setStackFromEnd(false);
        recyclerView.setLayoutManager(hoverLinearLayoutManager);
    }

    public static final Ba.l w(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        return (Ba.l) com.bumptech.glide.e.z(abstractC0685y, s.k, jb.d.f33514a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean x(Za.AbstractC0685y r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            Za.P r1 = r3.h0()
            ka.i r1 = r1.d()
            if (r1 == 0) goto L34
            boolean r2 = La.i.b(r1)
            if (r2 == 0) goto L2d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = La.i.f(r1)
            if (r0 == 0) goto L2d
            ka.f r1 = (ka.InterfaceC3811f) r1
            Ia.c r0 = Pa.e.g(r1)
            Ia.c r1 = ha.p.f32922h
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L2d
            goto L51
        L2d:
            boolean r0 = La.i.h(r3)
            if (r0 == 0) goto L34
            goto L51
        L34:
            Za.P r3 = r3.h0()
            ka.i r3 = r3.d()
            boolean r0 = r3 instanceof ka.W
            if (r0 == 0) goto L43
            ka.W r3 = (ka.W) r3
            goto L44
        L43:
            r3 = 0
        L44:
            if (r3 != 0) goto L47
            goto L53
        L47:
            Za.y r3 = com.bumptech.glide.e.t(r3)
            boolean r3 = x(r3)
            if (r3 == 0) goto L53
        L51:
            r3 = 1
            goto L54
        L53:
            r3 = 0
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fc.a.x(Za.y):boolean");
    }

    public static final void y(View view) {
        int i7;
        int iA;
        Intrinsics.checkNotNullParameter(view, "<this>");
        WindowManager windowManager = (WindowManager) AbstractC4667b.d().getSystemService("window");
        if (windowManager == null) {
            i7 = -1;
        } else {
            Point point = new Point();
            windowManager.getDefaultDisplay().getRealSize(point);
            i7 = point.y;
        }
        int iA2 = i7 - com.gyf.immersionbar.a.a(view.getContext(), "status_bar_height");
        Context context = view.getContext();
        com.gyf.immersionbar.f fVarO = o(context);
        if (!fVarO.f20716a || fVarO.f20717b) {
            iA = com.gyf.immersionbar.a.a(context, context.getResources().getConfiguration().orientation == 1 ? "navigation_bar_height" : "navigation_bar_height_landscape");
        } else {
            iA = 0;
        }
        view.setMinimumHeight((iA2 - iA) - AbstractC4667b.p(44));
    }

    public static final void z(RecyclerView recyclerView, List list) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        n(recyclerView).q(list);
    }

    public F j(W0.a aVar) {
        ByteBuffer byteBuffer = aVar.f2059d;
        byteBuffer.getClass();
        A0.b.e(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (aVar.f(Integer.MIN_VALUE)) {
            return null;
        }
        return k(aVar, byteBuffer);
    }

    public abstract F k(W0.a aVar, ByteBuffer byteBuffer);
}
