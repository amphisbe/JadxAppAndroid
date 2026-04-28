package n3;

import A0.C0323a;
import Aa.i;
import B2.k;
import C1.E;
import D2.C0376f;
import D2.m;
import Da.C0381d;
import Da.C0384g;
import Da.C0389l;
import Da.C0396t;
import Da.C0401y;
import Da.G;
import Da.I;
import Da.J;
import Da.K;
import Da.L;
import Da.Q;
import Da.W;
import Da.Z;
import Eb.C0438j;
import Eb.C0444p;
import Fa.f;
import H2.p;
import J9.o;
import Ja.AbstractC0504k;
import K2.C0511b;
import K2.C0512c;
import K9.q;
import K9.t;
import K9.w;
import M4.l;
import Va.EnumC0629a;
import Va.InterfaceC0630b;
import Va.InterfaceC0632d;
import Za.AbstractC0664c;
import Za.AbstractC0680t;
import Za.AbstractC0685y;
import Za.B;
import Za.C0677p;
import Za.P;
import Za.U;
import Za.e0;
import a2.C0697b;
import ab.C0711a;
import ab.C0715e;
import ab.C0716f;
import ab.C0719i;
import ab.InterfaceC0712b;
import ab.InterfaceC0713c;
import ab.u;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaCodec;
import android.os.Handler;
import android.util.Log;
import android.webkit.WebMessagePort;
import b4.AbstractC0948u;
import ba.InterfaceC0999d;
import com.bumptech.glide.load.data.d;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase_Impl;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.model.BottomTabModel;
import db.C3326a;
import db.EnumC3327b;
import db.InterfaceC3328c;
import db.InterfaceC3329d;
import db.e;
import db.g;
import db.h;
import h8.EnumC3630a;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import k8.InterfaceC3785a;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import la.C3856c;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;
import y0.AbstractC4653o;

/* JADX INFO: renamed from: n3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4015c implements d, f, PAGInterstitialAdInteractionListener, InterfaceC3785a, k, InterfaceC0712b, Ob.b, InterfaceC0630b, InterfaceC0632d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34896c;

    public /* synthetic */ C4015c(int i7, Object obj, Object obj2) {
        this.f34894a = i7;
        this.f34896c = obj;
        this.f34895b = obj2;
    }

    @Override // Va.InterfaceC0630b
    public Object A(E container, G proto, AbstractC0685y expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        C0381d c0381d = (C0381d) l.o(proto, ((Wa.a) this.f34895b).f7879i);
        if (c0381d == null) {
            return null;
        }
        return ((qc.c) this.f34896c).w(expectedType, c0381d, (f) container.f740b);
    }

    @Override // ab.InterfaceC0712b
    public boolean A0(U u10) {
        return com.bumptech.glide.d.Z(u10);
    }

    @Override // ab.InterfaceC0712b
    public e0 B(ArrayList types) {
        B b8;
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (e0) t.T0(types);
        }
        ArrayList arrayList = new ArrayList(q.k0(types, 10));
        Iterator it = types.iterator();
        boolean z3 = false;
        boolean z7 = false;
        while (it.hasNext()) {
            e0 e0Var = (e0) it.next();
            z3 = z3 || AbstractC0664c.k(e0Var);
            if (e0Var instanceof B) {
                b8 = (B) e0Var;
            } else {
                if (!(e0Var instanceof AbstractC0680t)) {
                    throw new A0.f();
                }
                Intrinsics.checkNotNullParameter(e0Var, "<this>");
                e0Var.t0();
                b8 = ((AbstractC0680t) e0Var).f9011b;
                z7 = true;
            }
            arrayList.add(b8);
        }
        if (z3) {
            return bb.l.c(bb.k.f11903x, types.toString());
        }
        u uVar = u.f9165a;
        if (!z7) {
            return uVar.b(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(q.k0(types, 10));
        Iterator it2 = types.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AbstractC0664c.F((e0) it2.next()));
        }
        return AbstractC0664c.f(uVar.b(arrayList), uVar.b(arrayList2));
    }

    @Override // ab.InterfaceC0712b
    public e0 B0(U u10) {
        return com.bumptech.glide.d.F(u10);
    }

    @Override // ab.InterfaceC0712b
    public boolean C(InterfaceC3329d interfaceC3329d) {
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        return !Intrinsics.areEqual(com.bumptech.glide.d.x0(v0(interfaceC3329d)), com.bumptech.glide.d.x0(e(interfaceC3329d)));
    }

    @Override // Ob.b
    public void C0() {
        AbstractC0948u abstractC0948u = (AbstractC0948u) this.f34895b;
        BottomTabModel bottomTabModel = (BottomTabModel) this.f34896c;
        abstractC0948u.f11577r.setImageResource(bottomTabModel.getIconNormal());
        abstractC0948u.f11579t.setTextColor(bottomTabModel.getTextColorNormal());
    }

    @Override // ab.InterfaceC0712b
    public void D(e eVar, g constructor) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
    }

    @Override // Va.InterfaceC0632d
    public List D0(E container, G proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        ((Wa.a) this.f34895b).getClass();
        w wVar = w.f4882a;
        ArrayList arrayList = new ArrayList(q.k0(wVar, 10));
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            arrayList.add(M0((C0384g) it.next(), (f) container.f740b));
        }
        return arrayList;
    }

    @Override // ab.InterfaceC0712b
    public B E(e eVar, boolean z3) {
        return com.bumptech.glide.d.C0(eVar, z3);
    }

    @Override // ab.InterfaceC0712b
    public Collection E0(g gVar) {
        return com.bumptech.glide.d.w0(gVar);
    }

    @Override // ab.InterfaceC0712b
    public void F(InterfaceC3329d interfaceC3329d) {
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        AbstractC0680t abstractC0680tH = com.bumptech.glide.d.h(interfaceC3329d);
        if (abstractC0680tH != null) {
            com.bumptech.glide.d.g(abstractC0680tH);
        }
    }

    @Override // Va.InterfaceC0632d
    public List F0(Va.u container, C0396t proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Iterable iterable = (List) proto.i(((Wa.a) this.f34895b).f7878h);
        if (iterable == null) {
            iterable = w.f4882a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.k0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(M0((C0384g) it.next(), (f) container.f740b));
        }
        return arrayList;
    }

    @Override // ab.InterfaceC0712b
    public B G(AbstractC0680t abstractC0680t) {
        return com.bumptech.glide.d.c0(abstractC0680t);
    }

    @Override // ab.InterfaceC0712b
    public boolean G0(g gVar) {
        return com.bumptech.glide.d.P(gVar);
    }

    @Override // ab.InterfaceC0712b
    public e0 H(InterfaceC3328c interfaceC3328c) {
        return com.bumptech.glide.d.d0(interfaceC3328c);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public F0.AbstractC0458e[] H0(android.os.Handler r11, F0.T r12, F0.T r13, F0.T r14, F0.T r15) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n3.C4015c.H0(android.os.Handler, F0.T, F0.T, F0.T, F0.T):F0.e[]");
    }

    @Override // ab.InterfaceC0712b
    public P I(InterfaceC3329d interfaceC3329d) {
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        B bJ = com.bumptech.glide.d.j(interfaceC3329d);
        if (bJ == null) {
            bJ = v0(interfaceC3329d);
        }
        return com.bumptech.glide.d.x0(bJ);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [W9.l, kotlin.jvm.internal.Lambda] */
    public Ab.c I0(InterfaceC0999d key) {
        Object objPutIfAbsent;
        switch (this.f34894a) {
            case 9:
                Intrinsics.checkNotNullParameter(key, "key");
                return ((C0438j) ((C0444p) this.f34896c).get(com.bumptech.glide.d.y(key))).f2509a;
            default:
                Intrinsics.checkNotNullParameter(key, "key");
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f34896c;
                Class clsY = com.bumptech.glide.d.y(key);
                Object c0438j = concurrentHashMap.get(clsY);
                if (c0438j == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsY, (c0438j = new C0438j((Ab.c) ((Lambda) this.f34895b).invoke(key))))) != null) {
                    c0438j = objPutIfAbsent;
                }
                return ((C0438j) c0438j).f2509a;
        }
    }

    @Override // ab.InterfaceC0712b
    public C0711a J(e eVar) {
        return com.bumptech.glide.d.v0(this, eVar);
    }

    public File J0() {
        if (((File) this.f34895b) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f34895b) == null) {
                        k6.g gVar = (k6.g) this.f34896c;
                        gVar.a();
                        this.f34895b = new File(gVar.f33934a.getFilesDir(), "PersistedInstallation." + ((k6.g) this.f34896c).d() + ".json");
                    }
                } finally {
                }
            }
        }
        return (File) this.f34895b;
    }

    @Override // ab.InterfaceC0712b
    public boolean K(InterfaceC3329d interfaceC3329d) {
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        B bJ = com.bumptech.glide.d.j(interfaceC3329d);
        return (bJ != null ? com.bumptech.glide.d.f(bJ) : null) != null;
    }

    public synchronized Map K0() {
        try {
            if (((Map) this.f34896c) == null) {
                this.f34896c = Collections.unmodifiableMap(new HashMap((HashMap) this.f34895b));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.f34896c;
    }

    @Override // Va.InterfaceC0632d
    public List L(E container, AbstractC0504k proto, EnumC0629a kind) {
        List list;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        boolean z3 = proto instanceof C0389l;
        Wa.a aVar = (Wa.a) this.f34895b;
        if (z3) {
            list = (List) ((C0389l) proto).i(aVar.f7872b);
        } else if (proto instanceof C0401y) {
            list = (List) ((C0401y) proto).i(aVar.f7874d);
        } else {
            if (!(proto instanceof G)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int iOrdinal = kind.ordinal();
            if (iOrdinal == 1) {
                list = (List) ((G) proto).i(aVar.f7875e);
            } else if (iOrdinal == 2) {
                list = (List) ((G) proto).i(aVar.f7876f);
            } else {
                if (iOrdinal != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                list = (List) ((G) proto).i(aVar.f7877g);
            }
        }
        if (list == null) {
            list = w.f4882a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(q.k0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(M0((C0384g) it.next(), (f) container.f740b));
        }
        return arrayList;
    }

    public void L0(Q6.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", aVar.f6709a);
            jSONObject.put("Status", AbstractC4428f.d(aVar.f6710b));
            jSONObject.put("AuthToken", aVar.f6711c);
            jSONObject.put("RefreshToken", aVar.f6712d);
            jSONObject.put("TokenCreationEpochInSecs", aVar.f6714f);
            jSONObject.put("ExpiresInSecs", aVar.f6713e);
            jSONObject.put("FisError", aVar.f6715g);
            k6.g gVar = (k6.g) this.f34896c;
            gVar.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", gVar.f33934a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(J0())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @Override // ab.InterfaceC0712b
    public boolean M(e eVar) {
        return com.bumptech.glide.d.Q(eVar);
    }

    public C3856c M0(C0384g proto, f nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        return ((qc.c) this.f34896c).f(proto, nameResolver);
    }

    @Override // ab.InterfaceC0712b
    public EnumC3327b N(InterfaceC3328c interfaceC3328c) {
        return com.bumptech.glide.d.q(interfaceC3328c);
    }

    public void N0(J.e eVar) {
        int i7 = eVar.f4172b;
        Handler handler = (Handler) this.f34896c;
        R1.q qVar = (R1.q) this.f34895b;
        if (i7 != 0) {
            handler.post(new J.a(i7, 0, qVar));
        } else {
            handler.post(new j6.b(4, qVar, eVar.f4171a));
        }
    }

    @Override // ab.InterfaceC0712b
    public AbstractC0680t O(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.h(interfaceC3329d);
    }

    public Q6.a O0() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(J0());
            while (true) {
                try {
                    int i7 = fileInputStream.read(bArr, 0, 16384);
                    if (i7 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i7);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i9 = AbstractC4428f.e(5)[iOptInt];
        if (i9 == 0) {
            throw new NullPointerException("Null registrationStatus");
        }
        String str = i9 == 0 ? " registrationStatus" : "";
        if (str.isEmpty()) {
            return new Q6.a(strOptString, i9, jOptLong2, strOptString2, strOptString3, strOptString4, jOptLong);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    @Override // ab.InterfaceC0712b
    public boolean P(InterfaceC3328c interfaceC3328c) {
        return com.bumptech.glide.d.Y(interfaceC3328c);
    }

    public void P0(String str) {
        F2.b bVar;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f34895b).get(str);
                X2.g.c(obj, "Argument must not be null");
                bVar = (F2.b) obj;
                int i7 = bVar.f2903b;
                if (i7 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + bVar.f2903b);
                }
                int i9 = i7 - 1;
                bVar.f2903b = i9;
                if (i9 == 0) {
                    F2.b bVar2 = (F2.b) ((HashMap) this.f34895b).remove(str);
                    if (!bVar2.equals(bVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + bVar + ", but actually removed: " + bVar2 + ", safeKey: " + str);
                    }
                    V6.c cVar = (V6.c) this.f34896c;
                    synchronized (((ArrayDeque) cVar.f7952b)) {
                        if (((ArrayDeque) cVar.f7952b).size() < 10) {
                            ((ArrayDeque) cVar.f7952b).offer(bVar2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bVar.f2902a.unlock();
    }

    @Override // ab.InterfaceC0712b
    public boolean Q(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return com.bumptech.glide.d.S(com.bumptech.glide.d.x0(eVar));
    }

    public C0323a Q0() throws IOException {
        File file = (File) this.f34895b;
        if (file.exists()) {
            File file2 = (File) this.f34896c;
            if (file2.exists()) {
                file.delete();
            } else if (!file.renameTo(file2)) {
                String strValueOf = String.valueOf(file);
                String strValueOf2 = String.valueOf(file2);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 37);
                sb2.append("Couldn't rename file ");
                sb2.append(strValueOf);
                sb2.append(" to backup file ");
                sb2.append(strValueOf2);
                Log.w("AtomicFile", sb2.toString());
            }
        }
        try {
            return new C0323a(file);
        } catch (FileNotFoundException e2) {
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String strValueOf3 = String.valueOf(file);
                StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 16);
                sb3.append("Couldn't create ");
                sb3.append(strValueOf3);
                throw new IOException(sb3.toString(), e2);
            }
            try {
                return new C0323a(file);
            } catch (FileNotFoundException e10) {
                String strValueOf4 = String.valueOf(file);
                StringBuilder sb4 = new StringBuilder(strValueOf4.length() + 16);
                sb4.append("Couldn't create ");
                sb4.append(strValueOf4);
                throw new IOException(sb4.toString(), e10);
            }
        }
    }

    @Override // Fa.f
    public boolean R(int i7) {
        return ((Boolean) R0(i7).f4483c).booleanValue();
    }

    public o R0(int i7) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z3 = false;
        while (i7 != -1) {
            J j = (J) ((K) this.f34896c).f1633b.get(i7);
            String str = (String) ((L) this.f34895b).f1639b.get(j.f1626d);
            I i9 = j.f1627e;
            Intrinsics.checkNotNull(i9);
            int iOrdinal = i9.ordinal();
            if (iOrdinal == 0) {
                linkedList2.addFirst(str);
            } else if (iOrdinal == 1) {
                linkedList.addFirst(str);
            } else {
                if (iOrdinal != 2) {
                    throw new A0.f();
                }
                linkedList2.addFirst(str);
                z3 = true;
            }
            i7 = j.f1625c;
        }
        return new o(linkedList, linkedList2, Boolean.valueOf(z3));
    }

    @Override // ab.InterfaceC0712b
    public boolean S(e eVar, e eVar2) {
        return com.bumptech.glide.d.L(eVar, eVar2);
    }

    @Override // ab.InterfaceC0712b
    public boolean T(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        B bJ = com.bumptech.glide.d.j(eVar);
        return (bJ != null ? com.bumptech.glide.d.e(this, bJ) : null) != null;
    }

    @Override // ab.InterfaceC0712b
    public int U(db.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (fVar instanceof e) {
            return com.bumptech.glide.d.c((InterfaceC3329d) fVar);
        }
        if (fVar instanceof C3326a) {
            return ((C3326a) fVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + fVar + ", " + Reflection.getOrCreateKotlinClass(fVar.getClass())).toString());
    }

    @Override // Va.InterfaceC0632d
    public List V(E container, AbstractC0504k proto, EnumC0629a kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        boolean z3 = proto instanceof C0401y;
        Wa.a aVar = (Wa.a) this.f34895b;
        if (z3) {
            aVar.getClass();
        } else {
            if (!(proto instanceof G)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int iOrdinal = kind.ordinal();
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            aVar.getClass();
        }
        w wVar = w.f4882a;
        ArrayList arrayList = new ArrayList(q.k0(wVar, 10));
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            arrayList.add(M0((C0384g) it.next(), (f) container.f740b));
        }
        return arrayList;
    }

    @Override // ab.InterfaceC0712b
    public boolean W(InterfaceC3328c receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return receiver instanceof Ma.a;
    }

    @Override // ab.InterfaceC0712b
    public Za.G X(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.l(interfaceC3329d);
    }

    @Override // Va.InterfaceC0632d
    public List Y(E container, AbstractC0504k callableProto, EnumC0629a kind, int i7, Z proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callableProto, "callableProto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Iterable iterable = (List) proto.i(((Wa.a) this.f34895b).j);
        if (iterable == null) {
            iterable = w.f4882a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.k0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(M0((C0384g) it.next(), (f) container.f740b));
        }
        return arrayList;
    }

    @Override // Va.InterfaceC0630b
    public Object Z(E container, G proto, AbstractC0685y expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return null;
    }

    @Override // ab.InterfaceC0712b
    public B a(e eVar) {
        EnumC3327b enumC3327b = EnumC3327b.f31166a;
        return com.bumptech.glide.d.p(eVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean a0(g gVar) {
        return com.bumptech.glide.d.V(gVar);
    }

    @Override // ab.InterfaceC0712b
    public P b(e eVar) {
        return com.bumptech.glide.d.x0(eVar);
    }

    @Override // Va.InterfaceC0632d
    public ArrayList b0(W proto, f nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.i(((Wa.a) this.f34895b).f7880l);
        if (iterable == null) {
            iterable = w.f4882a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.k0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(M0((C0384g) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // ab.InterfaceC0712b
    public boolean c(g gVar) {
        return com.bumptech.glide.d.N(gVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean c0(g c12, g c22) {
        Intrinsics.checkNotNullParameter(c12, "c1");
        Intrinsics.checkNotNullParameter(c22, "c2");
        if (!(c12 instanceof P)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!(c22 instanceof P)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!com.bumptech.glide.d.b(c12, c22)) {
            P p7 = (P) c12;
            P p10 = (P) c22;
            if (!((InterfaceC0713c) this.f34896c).a(p7, p10)) {
                HashMap map = (HashMap) this.f34895b;
                if (map != null) {
                    P p11 = (P) map.get(p7);
                    P p12 = (P) map.get(p10);
                    if ((p11 == null || !Intrinsics.areEqual(p11, p10)) && (p12 == null || !Intrinsics.areEqual(p12, p7))) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // ab.InterfaceC0712b
    public h d(U u10) {
        return com.bumptech.glide.d.H(u10);
    }

    @Override // ab.InterfaceC0712b
    public boolean d0(g gVar) {
        return com.bumptech.glide.d.O(gVar);
    }

    @Override // ab.InterfaceC0712b
    public B e(InterfaceC3329d interfaceC3329d) {
        B bZ0;
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        AbstractC0680t abstractC0680tH = com.bumptech.glide.d.h(interfaceC3329d);
        if (abstractC0680tH != null && (bZ0 = com.bumptech.glide.d.z0(abstractC0680tH)) != null) {
            return bZ0;
        }
        B bJ = com.bumptech.glide.d.j(interfaceC3329d);
        Intrinsics.checkNotNull(bJ);
        return bJ;
    }

    @Override // ab.InterfaceC0712b
    public boolean e0(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return com.bumptech.glide.d.N(com.bumptech.glide.d.x0(eVar));
    }

    @Override // ab.InterfaceC0712b
    public InterfaceC3328c f(e eVar) {
        return com.bumptech.glide.d.e(this, eVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean f0(g gVar) {
        return com.bumptech.glide.d.M(gVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean g(e eVar) {
        return com.bumptech.glide.d.U(eVar);
    }

    @Override // ab.InterfaceC0712b
    public boolean g0(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return com.bumptech.glide.d.V(I(eVar)) && !com.bumptech.glide.d.W(eVar);
    }

    @Override // Fa.f
    public String getString(int i7) {
        String str = (String) ((L) this.f34895b).f1639b.get(i7);
        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        return str;
    }

    @Override // Va.InterfaceC0632d
    public ArrayList h(Q proto, f nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.i(((Wa.a) this.f34895b).k);
        if (iterable == null) {
            iterable = w.f4882a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.k0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(M0((C0384g) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // ab.InterfaceC0712b
    public B h0(AbstractC0680t abstractC0680t) {
        return com.bumptech.glide.d.z0(abstractC0680t);
    }

    @Override // ab.InterfaceC0712b
    public U i(Ma.b bVar) {
        return com.bumptech.glide.d.r0(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ab.InterfaceC0712b
    public U i0(db.f fVar, int i7) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (fVar instanceof e) {
            return com.bumptech.glide.d.x((InterfaceC3329d) fVar, i7);
        }
        if (fVar instanceof C3326a) {
            E e2 = ((C3326a) fVar).get(i7);
            Intrinsics.checkNotNullExpressionValue(e2, "get(...)");
            return (U) e2;
        }
        throw new IllegalStateException(("unknown type argument list type: " + fVar + ", " + Reflection.getOrCreateKotlinClass(fVar.getClass())).toString());
    }

    @Override // ab.InterfaceC0712b
    public e0 j(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.e0(interfaceC3329d);
    }

    @Override // Fa.f
    public String j0(int i7) {
        o oVarR0 = R0(i7);
        List list = (List) oVarR0.f4481a;
        String strJ0 = t.J0((List) oVarR0.f4482b, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return strJ0;
        }
        return t.J0(list, "/", null, null, null, 62) + '/' + strJ0;
    }

    @Override // ab.InterfaceC0712b
    public e0 k(e eVar, e eVar2) {
        return com.bumptech.glide.d.s(this, eVar, eVar2);
    }

    @Override // B2.b
    public boolean k0(Object obj, File file, B2.h hVar) {
        return ((C0511b) this.f34896c).k0(new C0512c((E2.a) this.f34895b, ((BitmapDrawable) ((D2.B) obj).get()).getBitmap()), file, hVar);
    }

    @Override // com.bumptech.glide.load.data.d
    public void l(Exception exc) {
        D2.G g10 = (D2.G) this.f34896c;
        p pVar = (p) this.f34895b;
        p pVar2 = g10.f1261f;
        if (pVar2 == null || pVar2 != pVar) {
            return;
        }
        C0376f c0376f = g10.f1262g;
        com.bumptech.glide.load.data.e eVar = pVar.f3768c;
        g10.f1257b.b(c0376f, exc, eVar, eVar.getDataSource());
    }

    @Override // ab.InterfaceC0712b
    public InterfaceC3329d l0(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.D0(this, interfaceC3329d);
    }

    @Override // ab.InterfaceC0712b
    public C0719i m(InterfaceC3328c interfaceC3328c) {
        return com.bumptech.glide.d.y0(interfaceC3328c);
    }

    @Override // ab.InterfaceC0712b
    public U m0(e eVar, int i7) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (i7 < 0 || i7 >= com.bumptech.glide.d.c(eVar)) {
            return null;
        }
        return com.bumptech.glide.d.x(eVar, i7);
    }

    @Override // ab.InterfaceC0712b
    public boolean n(g gVar) {
        return com.bumptech.glide.d.T(gVar);
    }

    @Override // ab.InterfaceC0712b
    public B n0(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.j(interfaceC3329d);
    }

    @Override // ab.InterfaceC0712b
    public Collection o(e eVar) {
        return com.bumptech.glide.d.q0(this, eVar);
    }

    @Override // B2.k
    public int o0(B2.h hVar) {
        return 2;
    }

    @Override // o8.InterfaceC4126a
    public void onAdClick() {
        N3.a aVar = ((I3.a) this.f34895b).f3913c;
        if (aVar != null) {
            aVar.w((AdInfoModel) this.f34896c);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        N3.a aVar = (N3.a) this.f34895b;
        AdInfoModel adInfoModel = ((G3.c) this.f34896c).f3244b;
        Intrinsics.checkNotNull(adInfoModel);
        aVar.w(adInfoModel);
    }

    @Override // o8.InterfaceC4126a
    public void onAdClose() {
        y2.g.a("kwai", "onAdClose");
        I3.a aVar = (I3.a) this.f34895b;
        N3.a aVar2 = aVar.f3913c;
        if (aVar2 != null) {
            aVar2.t((AdInfoModel) this.f34896c);
        }
        aVar.f3914d = null;
        aVar.f3912b = null;
        aVar.f3913c = null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
        N3.a aVar = (N3.a) this.f34895b;
        G3.c cVar = (G3.c) this.f34896c;
        AdInfoModel adInfoModel = cVar.f3244b;
        Intrinsics.checkNotNull(adInfoModel);
        aVar.t(adInfoModel);
        cVar.f3243a = null;
        cVar.f3244b = null;
    }

    @Override // o8.InterfaceC4126a
    public void onAdPlayComplete() {
        y2.g.a("kwai", "onAdPlayComplete");
    }

    @Override // o8.InterfaceC4126a
    public void onAdShow() {
        N3.a aVar = ((I3.a) this.f34895b).f3913c;
        if (aVar != null) {
            aVar.f((AdInfoModel) this.f34896c);
        }
    }

    @Override // o8.InterfaceC4126a
    public void onAdShowFailed(EnumC3630a kwaiError) {
        Intrinsics.checkNotNullParameter(kwaiError, "kwaiError");
        StringBuilder sbP = Z1.a.p(kwaiError.f32819a, "code=", " msg=", kwaiError.f32820b, " - ");
        AdInfoModel adInfoModel = (AdInfoModel) this.f34896c;
        sbP.append(adInfoModel);
        y2.g.a("kwai", sbP.toString());
        I3.a aVar = (I3.a) this.f34895b;
        N3.a aVar2 = aVar.f3913c;
        if (aVar2 != null) {
            String str = kwaiError.f32820b;
            StringBuilder sb2 = new StringBuilder("code=");
            AbstractC4653o.c(kwaiError.f32819a, " msg=", str, " - ", sb2);
            sb2.append(adInfoModel);
            aVar2.q(adInfoModel, sb2.toString());
        }
        aVar.f3914d = null;
        aVar.f3912b = null;
        aVar.f3913c = null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        N3.a aVar = (N3.a) this.f34895b;
        AdInfoModel adInfoModel = ((G3.c) this.f34896c).f3244b;
        Intrinsics.checkNotNull(adInfoModel);
        aVar.f(adInfoModel);
    }

    @Override // Ob.b
    public void p(float f5) {
    }

    @Override // ab.InterfaceC0712b
    public boolean p0(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        return com.bumptech.glide.d.U(v0(e0Var)) != com.bumptech.glide.d.U(e(e0Var));
    }

    @Override // ab.InterfaceC0712b
    public boolean q(g gVar) {
        return com.bumptech.glide.d.S(gVar);
    }

    @Override // Ob.b
    public void q0() {
        AbstractC0948u abstractC0948u = (AbstractC0948u) this.f34895b;
        BottomTabModel bottomTabModel = (BottomTabModel) this.f34896c;
        abstractC0948u.f11577r.setImageResource(bottomTabModel.getIconChecked());
        abstractC0948u.f11579t.setTextColor(bottomTabModel.getTextColorChecked());
    }

    @Override // ab.InterfaceC0712b
    public void r(e eVar) {
        com.bumptech.glide.d.a0(eVar);
    }

    @Override // ab.InterfaceC0712b
    public e r0(e eVar) {
        B bO0;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        C0677p c0677pF = com.bumptech.glide.d.f(eVar);
        return (c0677pF == null || (bO0 = com.bumptech.glide.d.o0(c0677pF)) == null) ? eVar : bO0;
    }

    @Override // ab.InterfaceC0712b
    public C0677p s(e eVar) {
        return com.bumptech.glide.d.f(eVar);
    }

    @Override // ab.InterfaceC0712b
    public B s0(C0677p c0677p) {
        return com.bumptech.glide.d.o0(c0677p);
    }

    @Override // ab.InterfaceC0712b
    public void t(e eVar) {
        com.bumptech.glide.d.b0(eVar);
    }

    @Override // ab.InterfaceC0712b
    public int t0(InterfaceC3329d interfaceC3329d) {
        return com.bumptech.glide.d.c(interfaceC3329d);
    }

    @Override // ab.InterfaceC0712b
    public h u(ka.W w9) {
        return com.bumptech.glide.d.I(w9);
    }

    @Override // ab.InterfaceC0712b
    public db.f u0(e eVar) {
        return com.bumptech.glide.d.d(eVar);
    }

    @Override // ab.InterfaceC0712b
    public U v(InterfaceC3329d interfaceC3329d, int i7) {
        return com.bumptech.glide.d.x(interfaceC3329d, i7);
    }

    @Override // ab.InterfaceC0712b
    public B v0(InterfaceC3329d interfaceC3329d) {
        B bC0;
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        AbstractC0680t abstractC0680tH = com.bumptech.glide.d.h(interfaceC3329d);
        if (abstractC0680tH != null && (bC0 = com.bumptech.glide.d.c0(abstractC0680tH)) != null) {
            return bC0;
        }
        B bJ = com.bumptech.glide.d.j(interfaceC3329d);
        Intrinsics.checkNotNull(bJ);
        return bJ;
    }

    @Override // Ob.b
    public void w(float f5) {
    }

    @Override // com.bumptech.glide.load.data.d
    public void w0(Object obj) {
        D2.G g10 = (D2.G) this.f34896c;
        p pVar = (p) this.f34895b;
        p pVar2 = g10.f1261f;
        if (pVar2 == null || pVar2 != pVar) {
            return;
        }
        m mVar = g10.f1256a.f1292p;
        if (obj != null && mVar.a(pVar.f3768c.getDataSource())) {
            g10.f1260e = obj;
            g10.f1257b.l();
            return;
        }
        B2.e eVar = pVar.f3766a;
        com.bumptech.glide.load.data.e eVar2 = pVar.f3768c;
        g10.f1257b.c(eVar, obj, eVar2, eVar2.getDataSource(), g10.f1262g);
    }

    @Override // ab.InterfaceC0712b
    public boolean x(ka.W w9, g gVar) {
        return com.bumptech.glide.d.K(w9, gVar);
    }

    @Override // ab.InterfaceC0712b
    public int x0(g gVar) {
        return com.bumptech.glide.d.p0(gVar);
    }

    @Override // Va.InterfaceC0632d
    public List y(E container, G proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        ((Wa.a) this.f34895b).getClass();
        w wVar = w.f4882a;
        ArrayList arrayList = new ArrayList(q.k0(wVar, 10));
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            arrayList.add(M0((C0384g) it.next(), (f) container.f740b));
        }
        return arrayList;
    }

    @Override // ab.InterfaceC0712b
    public boolean y0(InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return receiver instanceof i;
    }

    @Override // ab.InterfaceC0712b
    public ka.W z(g gVar, int i7) {
        return com.bumptech.glide.d.C(gVar, i7);
    }

    @Override // Va.InterfaceC0632d
    public ArrayList z0(Va.u container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Iterable iterable = (List) container.f8046e.i(((Wa.a) this.f34895b).f7873c);
        if (iterable == null) {
            iterable = w.f4882a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.k0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(M0((C0384g) it.next(), (f) container.f740b));
        }
        return arrayList;
    }

    public /* synthetic */ C4015c(int i7, Object obj, Object obj2, boolean z3) {
        this.f34894a = i7;
        this.f34895b = obj;
        this.f34896c = obj2;
    }

    public /* synthetic */ C4015c(Object obj, int i7) {
        this.f34894a = i7;
        this.f34896c = obj;
    }

    public C4015c(L strings, K qualifiedNames) {
        this.f34894a = 13;
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(qualifiedNames, "qualifiedNames");
        this.f34895b = strings;
        this.f34896c = qualifiedNames;
    }

    public C4015c(HashMap map, InterfaceC0713c equalityAxioms) {
        this.f34894a = 19;
        C0716f kotlinTypeRefiner = C0716f.f9138a;
        C0715e kotlinTypePreparator = C0715e.f9137a;
        Intrinsics.checkNotNullParameter(equalityAxioms, "equalityAxioms");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        this.f34895b = map;
        this.f34896c = equalityAxioms;
    }

    public C4015c(InterfaceC3787B module, Y1.h notFoundClasses, Wa.a protocol) {
        this.f34894a = 26;
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.f34895b = protocol;
        this.f34896c = new qc.c(module, notFoundClasses);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4015c(int i7, W9.l compute) {
        this.f34894a = i7;
        switch (i7) {
            case 10:
                Intrinsics.checkNotNullParameter(compute, "compute");
                this.f34895b = (Lambda) compute;
                this.f34896c = new ConcurrentHashMap();
                break;
            default:
                Intrinsics.checkNotNullParameter(compute, "compute");
                this.f34895b = (Lambda) compute;
                this.f34896c = new C0444p(this);
                break;
        }
    }

    public C4015c(ChuckerDatabase_Impl database) {
        this.f34894a = 0;
        this.f34895b = database;
        Intrinsics.checkNotNullParameter(database, "database");
        new C0697b(database, 7);
        Intrinsics.checkNotNullParameter(database, "database");
        new C4014b(database);
        this.f34896c = new a2.e(database, 11);
        new a2.e(database, 12);
    }

    public C4015c(File file) {
        this.f34894a = 1;
        this.f34895b = file;
        this.f34896c = new File(String.valueOf(file.getPath()).concat(".bak"));
    }

    public C4015c(int i7) {
        this.f34894a = i7;
        switch (i7) {
            case 8:
                this.f34895b = new Rect();
                this.f34896c = new Rect();
                break;
            case 12:
                this.f34895b = new HashMap();
                this.f34896c = new V6.c(7);
                break;
            case 17:
                A4.i iVar = new A4.i(16);
                this.f34895b = iVar;
                this.f34896c = new V6.c(iVar, 13);
                break;
            case 22:
                break;
            case 24:
                this.f34895b = new AtomicReference();
                this.f34896c = new r.e();
                break;
            case 28:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f34895b = byteArrayOutputStream;
                this.f34896c = new DataOutputStream(byteArrayOutputStream);
                break;
            case 29:
                this.f34895b = new HashMap();
                this.f34896c = null;
                break;
            default:
                this.f34895b = new HashMap();
                break;
        }
    }

    public C4015c(WebMessagePort webMessagePort) {
        this.f34894a = 22;
        this.f34895b = webMessagePort;
    }

    public C4015c(Context context) {
        this.f34894a = 11;
        this.f34895b = context;
        this.f34896c = new B8.c(8);
    }

    public C4015c(MediaCodec.CryptoInfo cryptoInfo) {
        this.f34894a = 7;
        this.f34895b = cryptoInfo;
        this.f34896c = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }
}
