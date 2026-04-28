package a2;

import A0.u;
import J9.A;
import K9.AbstractC0528l;
import R0.E;
import W9.q;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.J;
import Za.a0;
import aa.C0707c;
import aa.C0710f;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.widget.ImageView;
import androidx.work.OverwritingInputMerger;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.s;
import b2.ExecutorC0844i;
import com.example.shortsky.App;
import com.facebook.internal.K;
import com.facebook.internal.w;
import com.facebook.login.r;
import com.facebook.login.t;
import com.google.android.gms.common.Scopes;
import com.kuaishou.security.kste.logic.util.RomUtils;
import d2.InterfaceC3299a;
import d4.C3303a;
import h0.ChoreographerFrameCallbackC3570i;
import i.C3643E;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import ka.InterfaceC3815j;
import kotlin.jvm.internal.Intrinsics;
import n.C3990t;
import n.W;
import n4.C4019d;
import n7.C4039a;
import n7.C4040b;
import o2.InterfaceC4102e;
import o5.o;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C4190b;
import p2.C4192d;
import pa.C4227c;
import q1.C4237c;
import q2.C4245b;
import q2.C4249f;
import q8.C4276a;
import qa.AbstractC4279A;
import qa.C4282D;
import qa.p;
import qa.y;
import r1.C4313E;
import r1.z;
import r6.C4350b;
import rb.InterfaceC4368e;
import rb.InterfaceC4369f;
import rb.c0;
import sb.n;
import t5.InterfaceC4443b;
import u2.AbstractC4489a;
import u2.AbstractC4493e;
import u2.l;
import u5.C4496a;
import u5.C4498c;
import u5.C4501f;
import u5.C4502g;
import w2.AbstractC4550a;
import wa.C4568a;
import wa.InterfaceC4572e;
import y0.C4654p;
import y0.C4655q;
import y2.AbstractC4667b;
import ya.C4724a;
import ya.C4728e;
import ya.C4731h;
import ya.EnumC4725b;
import z0.C4737b;
import za.InterfaceC4751d;

/* JADX INFO: loaded from: classes.dex */
public final class f implements K, InterfaceC3299a, InterfaceC4102e, q5.b, i1.b, z, InterfaceC4368e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static f f9074e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f9078d;

    public /* synthetic */ f(int i7, Object obj, Object obj2, Object obj3) {
        this.f9075a = i7;
        this.f9076b = obj;
        this.f9077c = obj2;
        this.f9078d = obj3;
    }

    public static void d(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    public static final void f(f fVar, Network network, boolean z3) {
        A a3;
        boolean z7;
        Network[] allNetworks = ((ConnectivityManager) fVar.f9076b).getAllNetworks();
        int length = allNetworks.length;
        boolean z10 = false;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                break;
            }
            Network network2 = allNetworks[i7];
            if (Intrinsics.areEqual(network2, network)) {
                z7 = z3;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) fVar.f9076b).getNetworkCapabilities(network2);
                z7 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z7) {
                z10 = true;
                break;
            }
            i7++;
        }
        l lVar = (l) fVar.f9077c;
        if (((f2.k) lVar.f37778b.get()) != null) {
            lVar.f37780d = z10;
            a3 = A.f4453a;
        } else {
            a3 = null;
        }
        if (a3 == null) {
            lVar.a();
        }
    }

    public static C4192d o(p2.h hVar, Throwable th) {
        Drawable drawableB;
        if (th instanceof p2.k) {
            C4190b c4190b = hVar.f35889x;
            drawableB = c4190b.f35836l;
            C4190b c4190b2 = AbstractC4493e.f37760a;
            if (drawableB == null) {
                drawableB = AbstractC4493e.b(hVar, hVar.f35887v, c4190b.k);
            }
        } else {
            drawableB = AbstractC4493e.b(hVar, hVar.f35887v, hVar.f35889x.k);
        }
        return new C4192d(drawableB, hVar, th);
    }

    public static boolean x(p2.h hVar, Bitmap.Config config) {
        if (!(config == Bitmap.Config.HARDWARE)) {
            return true;
        }
        if (!hVar.k) {
            return false;
        }
        r2.b bVar = hVar.f35870c;
        if (bVar instanceof r2.a) {
            ImageView imageView = ((r2.a) bVar).f36874b;
            if (imageView.isAttachedToWindow() && !imageView.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    public static f z(Context context, AttributeSet attributeSet, int[] iArr, int i7) {
        return new f(context, context.obtainStyledAttributes(attributeSet, iArr, i7, 0));
    }

    public p2.l A(p2.h hVar, C4249f c4249f) {
        Bitmap.Config config;
        Bitmap.Config config2 = ((hVar.f35873f.isEmpty() || AbstractC0528l.q0(u2.g.f37762a, hVar.f35872e)) && ((config = hVar.f35872e) != Bitmap.Config.HARDWARE || (x(hVar, config) && ((u2.i) this.f9078d).a(c4249f)))) ? hVar.f35872e : Bitmap.Config.ARGB_8888;
        int i7 = ((l) this.f9077c).f37780d ? hVar.f35866B : 4;
        I4.d dVar = c4249f.f36173a;
        C4245b c4245b = C4245b.f36168b;
        return new p2.l(hVar.f35868a, config2, null, c4249f, (Intrinsics.areEqual(dVar, c4245b) || Intrinsics.areEqual(c4249f.f36174b, c4245b)) ? 2 : hVar.f35867C, AbstractC4493e.a(hVar), hVar.f35877l && hVar.f35873f.isEmpty() && config2 != Bitmap.Config.ALPHA_8, hVar.f35878m, null, hVar.f35875h, hVar.f35876i, hVar.f35885t, hVar.f35891z, hVar.f35865A, i7);
    }

    public void B() {
        ((TypedArray) this.f9077c).recycle();
    }

    public void C(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f9076b;
        workDatabase_Impl.b();
        e eVar = (e) this.f9078d;
        H1.k kVarA = eVar.a();
        if (str == null) {
            kVarA.O(1);
        } else {
            kVarA.g(1, str);
        }
        workDatabase_Impl.c();
        try {
            kVarA.d();
            workDatabase_Impl.n();
        } finally {
            workDatabase_Impl.j();
            eVar.d(kVarA);
        }
    }

    public void D(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f9076b = str;
    }

    public void E(v.e eVar, int i7, int i9, int i10) {
        eVar.getClass();
        int i11 = eVar.f37950b0;
        int i12 = eVar.f37952c0;
        eVar.f37950b0 = 0;
        eVar.f37952c0 = 0;
        eVar.O(i9);
        eVar.L(i10);
        if (i11 < 0) {
            eVar.f37950b0 = 0;
        } else {
            eVar.f37950b0 = i11;
        }
        if (i12 < 0) {
            eVar.f37952c0 = 0;
        } else {
            eVar.f37952c0 = i12;
        }
        v.e eVar2 = (v.e) this.f9078d;
        eVar2.f38001t0 = i7;
        eVar2.U();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Za.e0 F(qa.h r8, ya.C4724a r9, boolean r10) {
        /*
            r7 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = "arrayType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            java.lang.String r2 = "attr"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r2)
            qa.A r2 = r8.f36420b
            boolean r3 = r2 instanceof qa.y
            r4 = 0
            if (r3 == 0) goto L17
            r3 = r2
            qa.y r3 = (qa.y) r3
            goto L18
        L17:
            r3 = r4
        L18:
            if (r3 == 0) goto L32
            java.lang.Class r5 = java.lang.Void.TYPE
            java.lang.Class r3 = r3.f36437a
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r5 == 0) goto L25
            goto L32
        L25:
            java.lang.String r3 = r3.getName()
            Qa.c r3 = Qa.c.b(r3)
            ha.k r3 = r3.d()
            goto L33
        L32:
            r3 = r4
        L33:
            wa.c r5 = new wa.c
            java.lang.Object r6 = r7.f9076b
            A5.e r6 = (A5.e) r6
            r5.<init>(r6, r8, r1)
            boolean r8 = r9.f39810d
            java.lang.Object r9 = r6.f190b
            wa.a r9 = (wa.C4568a) r9
            if (r3 == 0) goto L76
            na.z r9 = r9.f38612o
            ha.i r9 = r9.f35195d
            Za.B r9 = r9.q(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            la.i r10 = new la.i
            la.h r2 = r9.getAnnotations()
            r3 = 2
            la.h[] r3 = new la.InterfaceC3861h[r3]
            r3[r0] = r2
            r3[r1] = r5
            r10.<init>(r3)
            Za.y r9 = com.bumptech.glide.e.E(r9, r10)
            java.lang.String r10 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r10)
            Za.B r9 = (Za.B) r9
            if (r8 == 0) goto L6d
            goto L75
        L6d:
            Za.B r8 = r9.u0(r1)
            Za.e0 r9 = Za.AbstractC0664c.f(r9, r8)
        L75:
            return r9
        L76:
            Za.a0 r3 = Za.a0.f8966b
            r6 = 6
            ya.a r0 = J4.i.x(r3, r8, r0, r4, r6)
            Za.y r0 = r7.G(r2, r0)
            java.lang.String r2 = "getArrayType(...)"
            if (r8 == 0) goto L98
            if (r10 == 0) goto L8a
            Za.f0 r8 = Za.f0.f8986e
            goto L8c
        L8a:
            Za.f0 r8 = Za.f0.f8984c
        L8c:
            na.z r9 = r9.f38612o
            ha.i r9 = r9.f35195d
            Za.B r8 = r9.h(r8, r0, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)
            return r8
        L98:
            na.z r8 = r9.f38612o
            ha.i r8 = r8.f35195d
            Za.f0 r10 = Za.f0.f8984c
            Za.B r8 = r8.h(r10, r0, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)
            na.z r9 = r9.f38612o
            ha.i r9 = r9.f35195d
            Za.f0 r10 = Za.f0.f8986e
            Za.B r9 = r9.h(r10, r0, r5)
            Za.B r9 = r9.u0(r1)
            Za.e0 r8 = Za.AbstractC0664c.f(r8, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.f.F(qa.h, ya.a, boolean):Za.e0");
    }

    public AbstractC0685y G(InterfaceC4751d interfaceC4751d, C4724a attr) {
        AbstractC0685y abstractC0685yG;
        B bM;
        Intrinsics.checkNotNullParameter(attr, "attr");
        boolean z3 = interfaceC4751d instanceof y;
        A5.e eVar = (A5.e) this.f9076b;
        if (z3) {
            Class cls = Void.TYPE;
            Class cls2 = ((y) interfaceC4751d).f36437a;
            ha.k kVarD = Intrinsics.areEqual(cls2, cls) ? null : Qa.c.b(cls2.getName()).d();
            B bS = kVarD != null ? ((C4568a) eVar.f190b).f38612o.f35195d.s(kVarD) : ((C4568a) eVar.f190b).f38612o.f35195d.w();
            Intrinsics.checkNotNull(bS);
            return bS;
        }
        boolean z7 = false;
        if (interfaceC4751d instanceof p) {
            p pVar = (p) interfaceC4751d;
            if (!attr.f39810d) {
                if (attr.f39807a != a0.f8965a) {
                    z7 = true;
                }
            }
            boolean zD = pVar.d();
            Type type = pVar.f36429a;
            if (!zD && !z7) {
                B bM2 = m(pVar, attr, null);
                return bM2 != null ? bM2 : bb.l.c(bb.k.f11884c, type.toString());
            }
            B bM3 = m(pVar, attr.b(EnumC4725b.f39815c), null);
            if (bM3 != null && (bM = m(pVar, attr.b(EnumC4725b.f39814b), bM3)) != null) {
                return zD ? new C4731h(bM3, bM) : AbstractC0664c.f(bM3, bM);
            }
            return bb.l.c(bb.k.f11884c, type.toString());
        }
        if (interfaceC4751d instanceof qa.h) {
            return F((qa.h) interfaceC4751d, attr, false);
        }
        if (interfaceC4751d instanceof C4282D) {
            AbstractC4279A abstractC4279AC = ((C4282D) interfaceC4751d).c();
            if (abstractC4279AC != null && (abstractC0685yG = G(abstractC4279AC, attr)) != null) {
                return abstractC0685yG;
            }
            B bM4 = ((C4568a) eVar.f190b).f38612o.f35195d.m();
            Intrinsics.checkNotNullExpressionValue(bM4, "getDefaultBound(...)");
            return bM4;
        }
        if (interfaceC4751d == null) {
            B bM5 = ((C4568a) eVar.f190b).f38612o.f35195d.m();
            Intrinsics.checkNotNullExpressionValue(bM5, "getDefaultBound(...)");
            return bM5;
        }
        throw new UnsupportedOperationException("Unsupported type: " + interfaceC4751d);
    }

    public void H(v.e eVar) {
        ArrayList arrayList = (ArrayList) this.f9076b;
        arrayList.clear();
        int size = eVar.f37998q0.size();
        for (int i7 = 0; i7 < size; i7++) {
            v.d dVar = (v.d) eVar.f37998q0.get(i7);
            int[] iArr = dVar.f37975p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(dVar);
            }
        }
        eVar.f38000s0.f31232b = true;
    }

    @Override // r1.z
    public void a(u uVar) {
        long jC;
        long j;
        A0.b.h((A0.y) this.f9077c);
        int i7 = A0.A.f7a;
        A0.y yVar = (A0.y) this.f9077c;
        synchronized (yVar) {
            try {
                long j9 = yVar.f80c;
                jC = j9 != -9223372036854775807L ? j9 + yVar.f79b : yVar.c();
            } finally {
            }
        }
        A0.y yVar2 = (A0.y) this.f9077c;
        synchronized (yVar2) {
            j = yVar2.f79b;
        }
        if (jC == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        C4655q c4655q = (C4655q) this.f9076b;
        if (j != c4655q.f39182p) {
            C4654p c4654pA = c4655q.a();
            c4654pA.f39150o = j;
            C4655q c4655q2 = new C4655q(c4654pA);
            this.f9076b = c4655q2;
            ((E) this.f9078d).a(c4655q2);
        }
        int iA = uVar.a();
        ((E) this.f9078d).c(iA, uVar);
        ((E) this.f9078d).d(jC, 1, iA, 0, null);
    }

    @Override // r1.z
    public void b(A0.y yVar, R0.p pVar, C4313E c4313e) {
        this.f9077c = yVar;
        c4313e.a();
        c4313e.b();
        E eTrack = pVar.track(c4313e.f36629d, 5);
        this.f9078d = eTrack;
        eTrack.a((C4655q) this.f9076b);
    }

    @Override // o2.InterfaceC4102e
    public boolean c() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f9076b;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [P9.j, W9.q] */
    @Override // rb.InterfaceC4368e
    public Object collect(InterfaceC4369f interfaceC4369f, N9.d frame) throws Throwable {
        sb.l lVar = new sb.l(new InterfaceC4368e[]{(InterfaceC4368e) this.f9076b, (c0) this.f9077c}, new A4.j((q) this.f9078d, (N9.d) null), interfaceC4369f, null);
        n nVar = new n(frame, frame.getContext());
        Object objQ = android.support.v4.media.session.a.Q(nVar, nVar, lVar);
        O9.a aVar = O9.a.f6161a;
        if (objQ == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        A a3 = A.f4453a;
        if (objQ != aVar) {
            objQ = a3;
        }
        return objQ == aVar ? objQ : a3;
    }

    public File g(Context context, String str) {
        ((B8.c) this.f9077c).getClass();
        return new File(context.getDir("lib", 0), B8.c.j(str));
    }

    @Override // I9.a
    public Object get() {
        switch (this.f9075a) {
            case 16:
                return new o(new C4040b(), new C4039a(), (InterfaceC4443b) ((A5.e) this.f9076b).get(), (C4501f) ((B6.e) this.f9077c).get(), (C4502g) ((Y1.h) this.f9078d).get());
            default:
                return new C4498c((Context) ((C3303a) this.f9076b).f31009b, (v5.d) ((I9.a) this.f9077c).get(), (C4496a) ((C4019d) this.f9078d).get());
        }
    }

    @Override // i1.b
    public List getCues(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i7 = 0;
        while (true) {
            List list = (List) this.f9076b;
            if (i7 >= list.size()) {
                break;
            }
            int i9 = i7 * 2;
            long[] jArr = (long[]) this.f9077c;
            if (jArr[i9] <= j && j < jArr[i9 + 1]) {
                C4237c c4237c = (C4237c) list.get(i7);
                C4737b c4737b = c4237c.f36140a;
                if (c4737b.f39868e == -3.4028235E38f) {
                    arrayList2.add(c4237c);
                } else {
                    arrayList.add(c4737b);
                }
            }
            i7++;
        }
        Collections.sort(arrayList2, new B6.a(14));
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            C4737b c4737b2 = ((C4237c) arrayList2.get(i10)).f36140a;
            arrayList.add(new C4737b(c4737b2.f39864a, c4737b2.f39865b, c4737b2.f39866c, c4737b2.f39867d, (-1) - i10, 1, c4737b2.f39870g, c4737b2.f39871h, c4737b2.f39872i, c4737b2.f39875n, c4737b2.f39876o, c4737b2.j, c4737b2.k, c4737b2.f39873l, c4737b2.f39874m, c4737b2.f39877p, c4737b2.f39878q));
        }
        return arrayList;
    }

    @Override // i1.b
    public long getEventTime(int i7) {
        A0.b.e(i7 >= 0);
        long[] jArr = (long[]) this.f9078d;
        A0.b.e(i7 < jArr.length);
        return jArr[i7];
    }

    @Override // i1.b
    public int getEventTimeCount() {
        return ((long[]) this.f9078d).length;
    }

    @Override // i1.b
    public int getNextEventTimeIndex(long j) {
        long[] jArr = (long[]) this.f9078d;
        int iB = A0.A.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public s h() {
        UUID uuid = (UUID) this.f9076b;
        j jVar = (j) this.f9077c;
        HashSet hashSet = (HashSet) this.f9078d;
        s sVar = new s();
        sVar.f10430a = uuid;
        sVar.f10431b = jVar;
        sVar.f10432c = hashSet;
        androidx.work.c cVar = jVar.j;
        boolean z3 = cVar.f10373h.f10376a.size() > 0 || cVar.f10369d || cVar.f10367b || cVar.f10368c;
        if (((j) this.f9077c).f9098q && z3) {
            throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
        }
        this.f9076b = UUID.randomUUID();
        j jVar2 = (j) this.f9077c;
        j jVar3 = new j();
        jVar3.f9085b = 1;
        androidx.work.i iVar = androidx.work.i.f10385c;
        jVar3.f9088e = iVar;
        jVar3.f9089f = iVar;
        jVar3.j = androidx.work.c.f10365i;
        jVar3.f9093l = 1;
        jVar3.f9094m = 30000L;
        jVar3.f9097p = -1L;
        jVar3.f9099r = 1;
        jVar3.f9084a = jVar2.f9084a;
        jVar3.f9086c = jVar2.f9086c;
        jVar3.f9085b = jVar2.f9085b;
        jVar3.f9087d = jVar2.f9087d;
        jVar3.f9088e = new androidx.work.i(jVar2.f9088e);
        jVar3.f9089f = new androidx.work.i(jVar2.f9089f);
        jVar3.f9090g = jVar2.f9090g;
        jVar3.f9091h = jVar2.f9091h;
        jVar3.f9092i = jVar2.f9092i;
        androidx.work.c cVar2 = jVar2.j;
        androidx.work.c cVar3 = new androidx.work.c();
        cVar3.f10366a = 1;
        cVar3.f10371f = -1L;
        cVar3.f10372g = -1L;
        cVar3.f10373h = new androidx.work.e();
        cVar3.f10367b = cVar2.f10367b;
        cVar3.f10368c = cVar2.f10368c;
        cVar3.f10366a = cVar2.f10366a;
        cVar3.f10369d = cVar2.f10369d;
        cVar3.f10370e = cVar2.f10370e;
        cVar3.f10373h = cVar2.f10373h;
        jVar3.j = cVar3;
        jVar3.k = jVar2.k;
        jVar3.f9093l = jVar2.f9093l;
        jVar3.f9094m = jVar2.f9094m;
        jVar3.f9095n = jVar2.f9095n;
        jVar3.f9096o = jVar2.f9096o;
        jVar3.f9097p = jVar2.f9097p;
        jVar3.f9098q = jVar2.f9098q;
        jVar3.f9099r = jVar2.f9099r;
        this.f9077c = jVar3;
        jVar3.f9084a = ((UUID) this.f9076b).toString();
        return sVar;
    }

    public o5.i i() {
        String strConcat = ((String) this.f9076b) == null ? " backendName" : "";
        if (((l5.c) this.f9078d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new o5.i((String) this.f9076b, (byte[]) this.f9077c, (l5.c) this.f9078d);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    @Override // com.facebook.internal.K
    public void k(JSONObject jSONObject) {
        String string;
        Bundle bundle = (Bundle) this.f9076b;
        com.facebook.login.n nVar = (com.facebook.login.n) this.f9077c;
        if (jSONObject == null) {
            string = null;
        } else {
            try {
                string = jSONObject.getString("id");
            } catch (JSONException e2) {
                com.facebook.login.u uVarD = nVar.d();
                r rVar = nVar.d().f19917g;
                String message = e2.getMessage();
                ArrayList arrayList = new ArrayList();
                arrayList.add("Caught exception");
                if (message != null) {
                    arrayList.add(message);
                }
                uVarD.c(new t(rVar, com.facebook.login.s.ERROR, null, TextUtils.join(": ", arrayList), null));
                return;
            }
        }
        bundle.putString("com.facebook.platform.extra.USER_ID", string);
        nVar.t((r) this.f9078d, bundle);
    }

    public void l(Context context, String str) throws Throwable {
        J jK;
        String str2;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        B8.c cVar = (B8.c) this.f9077c;
        HashSet hashSet = (HashSet) this.f9076b;
        if (hashSet.contains(str)) {
            d("%s already loaded previously!", str);
            return;
        }
        try {
            cVar.getClass();
            System.loadLibrary(str);
            hashSet.add(str);
            d("%s (%s) was loaded normally!", str, null);
        } catch (UnsatisfiedLinkError e2) {
            d("Loading the library normally failed: %s", Log.getStackTraceString(e2));
            d("%s (%s) was not loaded normally, re-linking...", str, null);
            File fileG = g(context, str);
            if (!fileG.exists()) {
                File dir = context.getDir("lib", 0);
                File fileG2 = g(context, str);
                cVar.getClass();
                File[] fileArrListFiles = dir.listFiles(new gc.a(B8.c.j(str)));
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (!file.getAbsolutePath().equals(fileG2.getAbsolutePath())) {
                            try {
                                file.delete();
                            } catch (SecurityException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                }
                String[] strArr = Build.SUPPORTED_ABIS;
                if (strArr.length <= 0) {
                    String str3 = Build.CPU_ABI2;
                    strArr = (str3 == null || str3.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str3};
                }
                String strJ = B8.c.j(str);
                ((C4350b) this.f9078d).getClass();
                try {
                    jK = C4350b.k(context, strArr, strJ, this);
                } catch (Throwable th) {
                    th = th;
                    jK = null;
                }
                try {
                    if (jK == null) {
                        throw new A0.f(strJ);
                    }
                    int i7 = 0;
                    while (true) {
                        int i9 = i7 + 1;
                        ZipFile zipFile = (ZipFile) jK.f8936b;
                        try {
                            if (i7 < 5) {
                                d("Found %s! Extracting...", strJ);
                                if (fileG.exists() || fileG.createNewFile()) {
                                    try {
                                        inputStream = zipFile.getInputStream((ZipEntry) jK.f8937c);
                                        try {
                                            fileOutputStream2 = new FileOutputStream(fileG);
                                            try {
                                                byte[] bArr = new byte[4096];
                                                long j = 0;
                                                while (true) {
                                                    int i10 = inputStream.read(bArr);
                                                    if (i10 == -1) {
                                                        break;
                                                    }
                                                    fileOutputStream2.write(bArr, 0, i10);
                                                    j += (long) i10;
                                                    strJ = strJ;
                                                }
                                                fileOutputStream2.flush();
                                                fileOutputStream2.getFD().sync();
                                                if (j == fileG.length()) {
                                                    C4350b.l(inputStream);
                                                    C4350b.l(fileOutputStream2);
                                                    fileG.setReadable(true, false);
                                                    fileG.setExecutable(true, false);
                                                    fileG.setWritable(true);
                                                    zipFile.close();
                                                    break;
                                                }
                                                C4350b.l(inputStream);
                                                C4350b.l(fileOutputStream2);
                                                str2 = strJ;
                                            } catch (FileNotFoundException unused) {
                                                str2 = strJ;
                                                C4350b.l(inputStream);
                                                C4350b.l(fileOutputStream2);
                                                i7 = i9;
                                                strJ = str2;
                                            } catch (IOException unused2) {
                                                str2 = strJ;
                                                C4350b.l(inputStream);
                                                C4350b.l(fileOutputStream2);
                                                i7 = i9;
                                                strJ = str2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                fileOutputStream = fileOutputStream2;
                                                C4350b.l(inputStream);
                                                C4350b.l(fileOutputStream);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException unused3) {
                                            str2 = strJ;
                                            fileOutputStream2 = null;
                                            C4350b.l(inputStream);
                                            C4350b.l(fileOutputStream2);
                                            i7 = i9;
                                            strJ = str2;
                                        } catch (IOException unused4) {
                                            str2 = strJ;
                                            fileOutputStream2 = null;
                                            C4350b.l(inputStream);
                                            C4350b.l(fileOutputStream2);
                                            i7 = i9;
                                            strJ = str2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            fileOutputStream = null;
                                            C4350b.l(inputStream);
                                            C4350b.l(fileOutputStream);
                                            throw th;
                                        }
                                    } catch (FileNotFoundException unused5) {
                                        str2 = strJ;
                                        inputStream = null;
                                    } catch (IOException unused6) {
                                        str2 = strJ;
                                        inputStream = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        inputStream = null;
                                    }
                                } else {
                                    str2 = strJ;
                                }
                                i7 = i9;
                                strJ = str2;
                            } else if (zipFile != null) {
                                zipFile.close();
                            }
                        } catch (IOException unused7) {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    J j9 = jK;
                    if (j9 != null) {
                        try {
                            ZipFile zipFile2 = (ZipFile) j9.f8936b;
                            if (zipFile2 != null) {
                                zipFile2.close();
                            }
                        } catch (IOException unused8) {
                        }
                    }
                    throw th;
                }
            }
            String absolutePath = fileG.getAbsolutePath();
            cVar.getClass();
            System.load(absolutePath);
            hashSet.add(str);
            d("%s (%s) was re-linked!", str, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01da  */
    /* JADX WARN: Type inference failed for: r10v9, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Za.B m(qa.p r21, ya.C4724a r22, Za.B r23) {
        /*
            Method dump skipped, instruction units count: 1121
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.f.m(qa.p, ya.a, Za.B):Za.B");
    }

    @Override // com.facebook.internal.K
    public void n(com.facebook.p pVar) {
        com.facebook.login.n nVar = (com.facebook.login.n) this.f9077c;
        com.facebook.login.u uVarD = nVar.d();
        r rVar = nVar.d().f19917g;
        String message = pVar == null ? null : pVar.getMessage();
        ArrayList arrayList = new ArrayList();
        arrayList.add("Caught exception");
        if (message != null) {
            arrayList.add(message);
        }
        uVarD.c(new t(rVar, com.facebook.login.s.ERROR, null, TextUtils.join(": ", arrayList), null));
    }

    public void p(Runnable runnable) {
        ((ExecutorC0844i) this.f9076b).execute(runnable);
    }

    public String q() {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : ((LinkedHashMap) this.f9078d).entrySet()) {
            sb2.append((String) entry.getKey());
            sb2.append(": ");
            sb2.append((String) entry.getValue());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public ColorStateList r(int i7) {
        int resourceId;
        ColorStateList colorStateList;
        TypedArray typedArray = (TypedArray) this.f9077c;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (colorStateList = C.h.getColorStateList((Context) this.f9076b, resourceId)) == null) ? typedArray.getColorStateList(i7) : colorStateList;
    }

    public Drawable s(int i7) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f9077c;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0) ? typedArray.getDrawable(i7) : AbstractC4550a.o((Context) this.f9076b, resourceId);
    }

    @Override // o2.InterfaceC4102e
    public void shutdown() {
        ((ConnectivityManager) this.f9076b).unregisterNetworkCallback((Y1.e) this.f9078d);
    }

    public Drawable t(int i7) {
        int resourceId;
        Drawable drawableD;
        if (!((TypedArray) this.f9077c).hasValue(i7) || (resourceId = ((TypedArray) this.f9077c).getResourceId(i7, 0)) == 0) {
            return null;
        }
        C3990t c3990tA = C3990t.a();
        Context context = (Context) this.f9076b;
        synchronized (c3990tA) {
            drawableD = c3990tA.f34820a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public String toString() {
        String str;
        switch (this.f9075a) {
            case 8:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f9076b);
                sb2.append('{');
                androidx.viewpager.widget.b bVar = (androidx.viewpager.widget.b) ((androidx.viewpager.widget.b) this.f9077c).f10327c;
                String str2 = "";
                while (bVar != null) {
                    Object obj = bVar.f10326b;
                    sb2.append(str2);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    bVar = (androidx.viewpager.widget.b) bVar.f10327c;
                    str2 = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 27:
                StringBuilder sb3 = new StringBuilder();
                String str3 = "************* " + ((String) this.f9076b) + " Head ****************\n";
                sb3.append(str3);
                for (Map.Entry entry : ((LinkedHashMap) this.f9077c).entrySet()) {
                    sb3.append((String) entry.getKey());
                    sb3.append(": ");
                    sb3.append((String) entry.getValue());
                    sb3.append("\n");
                }
                sb3.append("Rom Info           : ");
                String lowerCase = "unknown";
                w wVar = AbstractC4667b.f39250v;
                if (wVar == null) {
                    AbstractC4667b.f39250v = new w(2);
                    try {
                        str = Build.BRAND;
                    } catch (Throwable unused) {
                    }
                    String lowerCase2 = !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
                    try {
                        String str4 = Build.MANUFACTURER;
                        if (!TextUtils.isEmpty(str4)) {
                            lowerCase = str4.toLowerCase();
                        }
                        break;
                    } catch (Throwable unused2) {
                    }
                    String[] strArr = AbstractC4667b.f39232b;
                    if (AbstractC4667b.m(lowerCase2, lowerCase, strArr)) {
                        AbstractC4667b.f39250v.f19750b = strArr[0];
                        String strG = AbstractC4667b.g(RomUtils.KEY_VERSION_EMUI);
                        String[] strArrSplit = strG.split("_");
                        if (strArrSplit.length > 1) {
                            AbstractC4667b.f39250v.f19751c = strArrSplit[1];
                        } else {
                            AbstractC4667b.f39250v.f19751c = strG;
                        }
                        wVar = AbstractC4667b.f39250v;
                    } else {
                        String[] strArr2 = AbstractC4667b.f39233c;
                        if (AbstractC4667b.m(lowerCase2, lowerCase, strArr2)) {
                            w wVar2 = AbstractC4667b.f39250v;
                            wVar2.f19750b = strArr2[0];
                            wVar2.f19751c = AbstractC4667b.g("ro.vivo.os.build.display.id");
                            wVar = AbstractC4667b.f39250v;
                        } else {
                            String[] strArr3 = AbstractC4667b.f39234d;
                            if (AbstractC4667b.m(lowerCase2, lowerCase, strArr3)) {
                                w wVar3 = AbstractC4667b.f39250v;
                                wVar3.f19750b = strArr3[0];
                                wVar3.f19751c = AbstractC4667b.g("ro.build.version.incremental");
                                wVar = AbstractC4667b.f39250v;
                            } else {
                                String[] strArr4 = AbstractC4667b.f39235e;
                                if (AbstractC4667b.m(lowerCase2, lowerCase, strArr4)) {
                                    w wVar4 = AbstractC4667b.f39250v;
                                    wVar4.f19750b = strArr4[0];
                                    wVar4.f19751c = AbstractC4667b.g(RomUtils.KEY_VERSION_OPPO);
                                    wVar = AbstractC4667b.f39250v;
                                } else {
                                    String[] strArr5 = AbstractC4667b.f39236f;
                                    if (AbstractC4667b.m(lowerCase2, lowerCase, strArr5)) {
                                        w wVar5 = AbstractC4667b.f39250v;
                                        wVar5.f19750b = strArr5[0];
                                        wVar5.f19751c = AbstractC4667b.g("ro.letv.release.version");
                                        wVar = AbstractC4667b.f39250v;
                                    } else {
                                        String[] strArr6 = AbstractC4667b.f39237g;
                                        if (AbstractC4667b.m(lowerCase2, lowerCase, strArr6)) {
                                            w wVar6 = AbstractC4667b.f39250v;
                                            wVar6.f19750b = strArr6[0];
                                            wVar6.f19751c = AbstractC4667b.g("ro.build.uiversion");
                                            wVar = AbstractC4667b.f39250v;
                                        } else {
                                            String[] strArr7 = AbstractC4667b.f39238h;
                                            if (AbstractC4667b.m(lowerCase2, lowerCase, strArr7)) {
                                                w wVar7 = AbstractC4667b.f39250v;
                                                wVar7.f19750b = strArr7[0];
                                                wVar7.f19751c = AbstractC4667b.g("ro.build.MiFavor_version");
                                                wVar = AbstractC4667b.f39250v;
                                            } else {
                                                String[] strArr8 = AbstractC4667b.f39239i;
                                                if (AbstractC4667b.m(lowerCase2, lowerCase, strArr8)) {
                                                    w wVar8 = AbstractC4667b.f39250v;
                                                    wVar8.f19750b = strArr8[0];
                                                    wVar8.f19751c = AbstractC4667b.g("ro.rom.version");
                                                    wVar = AbstractC4667b.f39250v;
                                                } else {
                                                    String[] strArr9 = AbstractC4667b.j;
                                                    if (AbstractC4667b.m(lowerCase2, lowerCase, strArr9)) {
                                                        w wVar9 = AbstractC4667b.f39250v;
                                                        wVar9.f19750b = strArr9[0];
                                                        wVar9.f19751c = AbstractC4667b.g("ro.build.rom.id");
                                                        wVar = AbstractC4667b.f39250v;
                                                    } else {
                                                        String[] strArr10 = AbstractC4667b.k;
                                                        if (AbstractC4667b.m(lowerCase2, lowerCase, strArr10)) {
                                                            AbstractC4667b.f39250v.f19750b = strArr10[0];
                                                        } else {
                                                            String[] strArr11 = AbstractC4667b.f39240l;
                                                            if (AbstractC4667b.m(lowerCase2, lowerCase, strArr11)) {
                                                                AbstractC4667b.f39250v.f19750b = strArr11[0];
                                                            } else {
                                                                String[] strArr12 = AbstractC4667b.f39241m;
                                                                if (AbstractC4667b.m(lowerCase2, lowerCase, strArr12)) {
                                                                    AbstractC4667b.f39250v.f19750b = strArr12[0];
                                                                } else {
                                                                    String[] strArr13 = AbstractC4667b.f39242n;
                                                                    if (AbstractC4667b.m(lowerCase2, lowerCase, strArr13)) {
                                                                        AbstractC4667b.f39250v.f19750b = strArr13[0];
                                                                    } else {
                                                                        String[] strArr14 = AbstractC4667b.f39243o;
                                                                        if (AbstractC4667b.m(lowerCase2, lowerCase, strArr14)) {
                                                                            AbstractC4667b.f39250v.f19750b = strArr14[0];
                                                                        } else {
                                                                            String[] strArr15 = AbstractC4667b.f39244p;
                                                                            if (AbstractC4667b.m(lowerCase2, lowerCase, strArr15)) {
                                                                                AbstractC4667b.f39250v.f19750b = strArr15[0];
                                                                            } else {
                                                                                String[] strArr16 = AbstractC4667b.f39245q;
                                                                                if (AbstractC4667b.m(lowerCase2, lowerCase, strArr16)) {
                                                                                    AbstractC4667b.f39250v.f19750b = strArr16[0];
                                                                                } else {
                                                                                    String[] strArr17 = AbstractC4667b.f39246r;
                                                                                    if (AbstractC4667b.m(lowerCase2, lowerCase, strArr17)) {
                                                                                        AbstractC4667b.f39250v.f19750b = strArr17[0];
                                                                                    } else {
                                                                                        String[] strArr18 = AbstractC4667b.f39247s;
                                                                                        if (AbstractC4667b.m(lowerCase2, lowerCase, strArr18)) {
                                                                                            AbstractC4667b.f39250v.f19750b = strArr18[0];
                                                                                        } else {
                                                                                            String[] strArr19 = AbstractC4667b.f39248t;
                                                                                            if (AbstractC4667b.m(lowerCase2, lowerCase, strArr19)) {
                                                                                                AbstractC4667b.f39250v.f19750b = strArr19[0];
                                                                                            } else {
                                                                                                String[] strArr20 = AbstractC4667b.f39249u;
                                                                                                if (AbstractC4667b.m(lowerCase2, lowerCase, strArr20)) {
                                                                                                    AbstractC4667b.f39250v.f19750b = strArr20[0];
                                                                                                } else {
                                                                                                    AbstractC4667b.f39250v.f19750b = lowerCase;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        AbstractC4667b.f39250v.f19751c = AbstractC4667b.g("");
                                                        wVar = AbstractC4667b.f39250v;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                sb3.append(wVar);
                sb3.append("\nDevice Manufacturer: ");
                sb3.append(Build.MANUFACTURER);
                sb3.append("\nDevice Model       : ");
                sb3.append(Build.MODEL);
                sb3.append("\nAndroid Version    : ");
                sb3.append(Build.VERSION.RELEASE);
                sb3.append("\nAndroid SDK        : ");
                sb3.append(Build.VERSION.SDK_INT);
                sb3.append("\nApp VersionName    : ");
                sb3.append(AbstractC4667b.e());
                sb3.append("\nApp VersionCode    : ");
                String packageName = AbstractC4667b.d().getPackageName();
                int i7 = -1;
                if (!AbstractC4667b.n(packageName)) {
                    try {
                        PackageInfo packageInfo = AbstractC4667b.d().getPackageManager().getPackageInfo(packageName, 0);
                        if (packageInfo != null) {
                            i7 = packageInfo.versionCode;
                            break;
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        e2.printStackTrace();
                    }
                }
                sb3.append(i7);
                sb3.append("\n");
                sb3.append(q());
                sb3.append(str3);
                sb3.append("\n");
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public Typeface u(int i7, int i9, W w9) {
        int resourceId = ((TypedArray) this.f9077c).getResourceId(i7, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f9078d) == null) {
            this.f9078d = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.f9078d;
        ThreadLocal threadLocal = D.o.f1132a;
        Context context = (Context) this.f9076b;
        if (context.isRestricted()) {
            return null;
        }
        return D.o.b(context, resourceId, typedValue, i9, w9, true, false);
    }

    public C0699d v(String str) {
        C1.z zVarA = C1.z.a(1, "SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?");
        if (str == null) {
            zVarA.O(1);
        } else {
            zVarA.g(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f9076b;
        workDatabase_Impl.b();
        Cursor cursorS0 = com.bumptech.glide.d.s0(workDatabase_Impl, zVarA);
        try {
            return cursorS0.moveToFirst() ? new C0699d(cursorS0.getString(com.bumptech.glide.c.m(cursorS0, "work_spec_id")), cursorS0.getInt(com.bumptech.glide.c.m(cursorS0, "system_id"))) : null;
        } finally {
            cursorS0.close();
            zVarA.release();
        }
    }

    public void w(C0699d c0699d) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f9076b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((C0697b) this.f9077c).f(c0699d);
            workDatabase_Impl.n();
        } finally {
            workDatabase_Impl.j();
        }
    }

    public boolean y(int i7, androidx.constraintlayout.widget.e eVar, v.d dVar) {
        int[] iArr = dVar.f37975p0;
        int i9 = iArr[0];
        w.b bVar = (w.b) this.f9077c;
        bVar.f38398a = i9;
        bVar.f38399b = iArr[1];
        bVar.f38400c = dVar.q();
        bVar.f38401d = dVar.k();
        bVar.f38406i = false;
        bVar.j = i7;
        boolean z3 = bVar.f38398a == 3;
        boolean z7 = bVar.f38399b == 3;
        boolean z10 = z3 && dVar.f37943W > 0.0f;
        boolean z11 = z7 && dVar.f37943W > 0.0f;
        int[] iArr2 = dVar.f37979t;
        if (z10 && iArr2[0] == 4) {
            bVar.f38398a = 1;
        }
        if (z11 && iArr2[1] == 4) {
            bVar.f38399b = 1;
        }
        eVar.b(dVar, bVar);
        dVar.O(bVar.f38402e);
        dVar.L(bVar.f38403f);
        dVar.f37926E = bVar.f38405h;
        dVar.I(bVar.f38404g);
        bVar.j = 0;
        return bVar.f38406i;
    }

    public /* synthetic */ f(int i7, boolean z3) {
        this.f9075a = i7;
    }

    public f(App context) {
        this.f9075a = 20;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9076b = context;
        this.f9077c = C8.a.l(new C4276a(1, this));
        this.f9078d = C8.a.l(new C4276a(0, this));
    }

    public f(Ba.f resolver, C4227c kotlinClassFinder) {
        this.f9075a = 18;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f9076b = resolver;
        this.f9077c = kotlinClassFinder;
        this.f9078d = new ConcurrentHashMap();
    }

    public f(f2.k kVar, l lVar) {
        Object kVar2;
        this.f9075a = 17;
        this.f9076b = kVar;
        this.f9077c = lVar;
        int i7 = Build.VERSION.SDK_INT;
        if (AbstractC4489a.f37754a) {
            kVar2 = new A0.e(false);
        } else if (i7 != 26 && i7 != 27) {
            kVar2 = new A0.e(true);
        } else {
            kVar2 = new u2.k();
        }
        this.f9078d = kVar2;
    }

    public f(WorkDatabase_Impl database) {
        this.f9075a = 0;
        this.f9076b = database;
        Intrinsics.checkNotNullParameter(database, "database");
        this.f9077c = new C0697b(database, 2);
        this.f9078d = new e(database, 0);
    }

    public f(ArrayList arrayList) {
        this.f9075a = 19;
        this.f9076b = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f9077c = new long[arrayList.size() * 2];
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            C4237c c4237c = (C4237c) arrayList.get(i7);
            int i9 = i7 * 2;
            long[] jArr = (long[]) this.f9077c;
            jArr[i9] = c4237c.f36141b;
            jArr[i9 + 1] = c4237c.f36142c;
        }
        long[] jArr2 = (long[]) this.f9077c;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f9078d = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    public f(ExecutorService executorService) {
        this.f9075a = 6;
        this.f9077c = new Handler(Looper.getMainLooper());
        this.f9078d = new I.i(this, 1);
        this.f9076b = new ExecutorC0844i(executorService);
    }

    public f(Collection collection) {
        this.f9075a = 5;
        String nonce = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(nonce, "randomUUID().toString()");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        int iH = S3.b.H(Y9.e.f8659a, new C0710f(43, 128, 1));
        ArrayList arrayListR0 = K9.t.R0(K9.t.R0(K9.t.R0(K9.t.R0(K9.t.Q0(new C0707c('0', '9'), K9.t.O0(new C0707c('a', 'z'), new C0707c('A', 'Z'))), '-'), '.'), '_'), '~');
        ArrayList arrayList = new ArrayList(iH);
        for (int i7 = 0; i7 < iH; i7++) {
            Y9.d random = Y9.e.f8659a;
            Intrinsics.checkNotNullParameter(arrayListR0, "<this>");
            Intrinsics.checkNotNullParameter(random, "random");
            if (!arrayListR0.isEmpty()) {
                int size = arrayListR0.size();
                random.getClass();
                int iC = Y9.e.f8660b.c(size);
                Intrinsics.checkNotNullParameter(arrayListR0, "<this>");
                Character ch = (Character) arrayListR0.get(iC);
                ch.getClass();
                arrayList.add(ch);
            } else {
                throw new NoSuchElementException("Collection is empty.");
            }
        }
        String codeVerifier = K9.t.J0(arrayList, "", null, null, null, 62);
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        if (((nonce == null || nonce.length() == 0) ? false : !(mb.u.O(nonce, ' ', 0, false, 6) >= 0)) && com.facebook.appevents.i.m(codeVerifier)) {
            HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
            hashSet.add(Scopes.OPEN_ID);
            Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(permissions)");
            this.f9076b = setUnmodifiableSet;
            this.f9077c = nonce;
            this.f9078d = codeVerifier;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public f(A5.e c5, InterfaceC4572e typeParameterResolver) {
        this.f9075a = 28;
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        this.f9076b = c5;
        this.f9077c = typeParameterResolver;
        this.f9078d = new com.facebook.applinks.a(new C4728e());
    }

    public f(InterfaceC3815j classifierDescriptor, List arguments, f fVar) {
        this.f9075a = 11;
        Intrinsics.checkNotNullParameter(classifierDescriptor, "classifierDescriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f9076b = classifierDescriptor;
        this.f9077c = arguments;
        this.f9078d = fVar;
    }

    public f(C0710f argumentRange, List[] unboxParameters, Method method) {
        this.f9075a = 7;
        Intrinsics.checkNotNullParameter(argumentRange, "argumentRange");
        Intrinsics.checkNotNullParameter(unboxParameters, "unboxParameters");
        this.f9076b = argumentRange;
        this.f9077c = unboxParameters;
        this.f9078d = method;
    }

    public f(Context context, TypedArray typedArray) {
        this.f9075a = 12;
        this.f9076b = context;
        this.f9077c = typedArray;
    }

    public f(Context context, LocationManager locationManager) {
        this.f9075a = 10;
        this.f9078d = new C3643E();
        this.f9076b = context;
        this.f9077c = locationManager;
    }

    public f(ConnectivityManager connectivityManager, l lVar) {
        this.f9075a = 14;
        this.f9076b = connectivityManager;
        this.f9077c = lVar;
        Y1.e eVar = new Y1.e(this, 1);
        this.f9078d = eVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), eVar);
    }

    public f(v.e eVar) {
        this.f9075a = 26;
        this.f9076b = new ArrayList();
        this.f9077c = new w.b();
        this.f9078d = eVar;
    }

    public f(int i7, String str, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.f9075a = 22;
        this.f9076b = str;
        if (arrayList == null) {
            listUnmodifiableList = Collections.emptyList();
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.f9077c = listUnmodifiableList;
        this.f9078d = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(InterfaceC4368e interfaceC4368e, c0 c0Var, q qVar) {
        this.f9075a = 23;
        this.f9076b = interfaceC4368e;
        this.f9077c = c0Var;
        this.f9078d = (P9.j) qVar;
    }

    public f(Class cls) {
        this.f9075a = 1;
        this.f9078d = new HashSet();
        this.f9076b = UUID.randomUUID();
        this.f9077c = new j(((UUID) this.f9076b).toString(), cls.getName());
        ((HashSet) this.f9078d).add(cls.getName());
        ((j) this.f9077c).f9087d = OverwritingInputMerger.class.getName();
    }

    public f(String str, int i7) {
        this.f9075a = i7;
        switch (i7) {
            case 21:
                C4654p c4654p = new C4654p();
                c4654p.k = str;
                this.f9076b = new C4655q(c4654p);
                break;
            default:
                androidx.viewpager.widget.b bVar = new androidx.viewpager.widget.b(5);
                this.f9077c = bVar;
                this.f9078d = bVar;
                this.f9076b = str;
                break;
        }
    }

    public f(C3303a c3303a) {
        this.f9075a = 13;
        this.f9075a = 13;
        this.f9076b = c3303a;
        this.f9077c = Choreographer.getInstance();
        this.f9078d = new ChoreographerFrameCallbackC3570i(this, 1);
    }

    public f(int i7) {
        this.f9075a = i7;
        switch (i7) {
            case 9:
                B8.c cVar = new B8.c(26);
                C4350b c4350b = new C4350b();
                this.f9076b = new HashSet();
                this.f9077c = cVar;
                this.f9078d = c4350b;
                break;
            default:
                this.f9076b = Collections.emptyList();
                this.f9077c = Collections.emptyList();
                break;
        }
    }
}
