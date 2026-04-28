package com.bumptech.glide;

import F0.C0455b;
import Ja.G;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j extends T2.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f16590A = true;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f16591B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f16592C;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Context f16593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k f16594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Class f16595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final f f16596u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a f16597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f16598w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList f16599x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public j f16600y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public j f16601z;

    static {
    }

    public j(b bVar, k kVar, Class cls, Context context) {
        T2.e eVar;
        this.f16594s = kVar;
        this.f16595t = cls;
        this.f16593r = context;
        r.e eVar2 = kVar.f16602a.f16565c.f16579f;
        a aVar = (a) eVar2.getOrDefault(cls, null);
        if (aVar == null) {
            for (Map.Entry entry : (G) eVar2.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    aVar = (a) entry.getValue();
                }
            }
        }
        this.f16597v = aVar == null ? f.k : aVar;
        this.f16596u = bVar.f16565c;
        Iterator it = kVar.f16610i.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            r();
        }
        synchronized (kVar) {
            eVar = kVar.j;
        }
        a(eVar);
    }

    public final j r() {
        if (this.f7450o) {
            return clone().r();
        }
        k();
        return this;
    }

    @Override // T2.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final j a(T2.a aVar) {
        X2.g.b(aVar);
        return (j) super.a(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0145  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T2.c t(java.lang.Object r25, U2.c r26, T2.d r27, com.bumptech.glide.a r28, com.bumptech.glide.g r29, int r30, int r31, T2.a r32) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.j.t(java.lang.Object, U2.c, T2.d, com.bumptech.glide.a, com.bumptech.glide.g, int, int, T2.a):T2.c");
    }

    @Override // T2.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final j clone() {
        j jVar = (j) super.clone();
        jVar.f16597v = jVar.f16597v.clone();
        if (jVar.f16599x != null) {
            jVar.f16599x = new ArrayList(jVar.f16599x);
        }
        j jVar2 = jVar.f16600y;
        if (jVar2 != null) {
            jVar.f16600y = jVar2.clone();
        }
        j jVar3 = jVar.f16601z;
        if (jVar3 != null) {
            jVar.f16601z = jVar3.clone();
        }
        return jVar;
    }

    public final void v(U2.c cVar, T2.a aVar) {
        X2.g.b(cVar);
        if (!this.f16591B) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        T2.c cVarT = t(new Object(), cVar, null, this.f16597v, aVar.f7440c, aVar.f7444g, aVar.f7443f, aVar);
        T2.c cVarC = cVar.c();
        if (cVarT.f(cVarC) && (aVar.f7442e || !cVarC.g())) {
            X2.g.c(cVarC, "Argument must not be null");
            if (cVarC.isRunning()) {
                return;
            }
            cVarC.j();
            return;
        }
        this.f16594s.i(cVar);
        cVar.e(cVarT);
        k kVar = this.f16594s;
        synchronized (kVar) {
            kVar.f16607f.f6682a.add(cVar);
            C0455b c0455b = kVar.f16605d;
            ((Set) c0455b.f2750c).add(cVarT);
            if (c0455b.f2749b) {
                cVarT.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                ((ArrayList) c0455b.f2751d).add(cVarT);
            } else {
                cVarT.j();
            }
        }
    }

    public final j w(Object obj) {
        if (this.f7450o) {
            return clone().w(obj);
        }
        this.f16598w = obj;
        this.f16591B = true;
        k();
        return this;
    }
}
