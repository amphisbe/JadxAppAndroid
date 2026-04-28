package Ba;

import A0.A;
import C1.E;
import Da.C0384g;
import Da.C0389l;
import Da.C0396t;
import Da.C0401y;
import Da.G;
import Da.W;
import Ja.AbstractC0504k;
import Ja.C0500g;
import Ja.C0506m;
import Va.EnumC0629a;
import Va.InterfaceC0630b;
import Va.InterfaceC0632d;
import Va.u;
import Za.AbstractC0685y;
import Za.J;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.webkit.WebView;
import com.formal.shortsky.R;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex;
import ga.AbstractC3523b;
import ga.C3522a;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import ka.InterfaceC3803S;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import l5.C3845b;
import m.AbstractC3879d;
import m5.C3920a;
import n.AbstractC3985q0;
import n.C3990t;
import n.P0;
import n.d1;
import n3.C4015c;
import na.z;
import p6.C4213b;
import p6.C4220i;
import p6.InterfaceC4214c;
import pa.C4225a;
import pa.C4226b;
import pa.C4227c;
import qa.AbstractC4285c;
import ta.x;
import v6.C4526a;
import v6.v;
import v6.w;
import w2.AbstractC4550a;
import x6.AbstractC4604m;
import x6.C4593b;
import x6.C4595d;
import x6.C4596e;
import x6.InterfaceC4594c;
import y0.AbstractC4653o;
import y6.C4676A;
import y6.C4677B;
import y6.C4688d0;
import y6.C4690e0;
import y6.C4694g0;
import y6.C4696h0;
import y6.F;
import y6.K0;
import y6.O;
import y6.P;
import y6.Q;
import z6.C4745a;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements InterfaceC0630b, InterfaceC0632d, InterfaceC4214c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f597f;

    public d(N6.e eVar, WebView webView, String str, List list, Q7.c cVar) {
        ArrayList arrayList = new ArrayList();
        this.f594c = arrayList;
        this.f595d = new HashMap();
        this.f592a = eVar;
        this.f593b = webView;
        this.f596e = str;
        this.f597f = cVar;
        if (list != null) {
            arrayList.addAll(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Q7.g gVar = (Q7.g) it.next();
                ((HashMap) this.f595d).put(UUID.randomUUID().toString(), gVar);
            }
        }
    }

    public static void J(Drawable drawable, int i7) {
        PorterDuff.Mode mode = C3990t.f34818b;
        int[] iArr = AbstractC3985q0.f34798a;
        drawable.mutate().setColorFilter(C3990t.c(i7, mode));
    }

    public static D0.p i(DataInputStream dataInputStream) throws IOException {
        int i7 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i9 = 0; i9 < i7; i9++) {
            String utf = dataInputStream.readUTF();
            int i10 = dataInputStream.readInt();
            if (i10 < 0) {
                throw new IOException(AbstractC4653o.a(31, i10, "Invalid value size: "));
            }
            int iMin = Math.min(i10, 10485760);
            byte[] bArrCopyOf = A.f12f;
            int i11 = 0;
            while (i11 != i10) {
                int i12 = i11 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i12);
                dataInputStream.readFully(bArrCopyOf, i11, iMin);
                iMin = Math.min(i10 - i12, 10485760);
                i11 = i12;
            }
            map.put(utf, bArrCopyOf);
        }
        return new D0.p(map);
    }

    public static void j(D0.p pVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setEntrySet = pVar.f1208b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public static final Na.g k(d dVar, Ia.f fVar, Object obj) {
        Na.g gVarB = Na.h.f5979a.b(obj, (z) dVar.f594c);
        if (gVarB != null) {
            return gVarB;
        }
        String message = "Unsupported annotation argument: " + fVar;
        Intrinsics.checkNotNullParameter(message, "message");
        return new Na.j(message);
    }

    public static P l(P p7, C4596e c4596e, B6.e eVar) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        O oA = p7.a();
        String strC = ((InterfaceC4594c) c4596e.f38756b).c();
        if (strC != null) {
            oA.f39513e = new C4688d0(strC);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        C4595d c4595d = (C4595d) ((AtomicMarkableReference) ((G1.b) eVar.f549d).f3228c).getReference();
        synchronized (c4595d) {
            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(c4595d.f38751a));
        }
        List listX = x(mapUnmodifiableMap);
        C4595d c4595d2 = (C4595d) ((AtomicMarkableReference) ((G1.b) eVar.f550e).f3228c).getReference();
        synchronized (c4595d2) {
            mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(c4595d2.f38751a));
        }
        List listX2 = x(mapUnmodifiableMap2);
        if (!listX.isEmpty() || !listX2.isEmpty()) {
            Q q10 = p7.f39519c;
            oA.f39511c = new Q(q10.f39523a, listX, listX2, q10.f39526d, q10.f39527e, q10.f39528f, q10.f39529g);
        }
        return oA.a();
    }

    public static K0 m(P p7, B6.e eVar) {
        List listUnmodifiableList;
        Tb.o oVar = (Tb.o) eVar.f551f;
        synchronized (oVar) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(oVar.f7684a));
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < listUnmodifiableList.size(); i7++) {
            AbstractC4604m abstractC4604m = (AbstractC4604m) listUnmodifiableList.get(i7);
            abstractC4604m.getClass();
            C4690e0 c4690e0 = new C4690e0();
            C4593b c4593b = (C4593b) abstractC4604m;
            String str = c4593b.f38749e;
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            String str2 = c4593b.f38746b;
            if (str2 == null) {
                throw new NullPointerException("Null rolloutId");
            }
            c4690e0.f39614a = new C4694g0(str2, str);
            String str3 = c4593b.f38747c;
            if (str3 == null) {
                throw new NullPointerException("Null parameterKey");
            }
            c4690e0.f39615b = str3;
            String str4 = c4593b.f38748d;
            if (str4 == null) {
                throw new NullPointerException("Null parameterValue");
            }
            c4690e0.f39616c = str4;
            c4690e0.f39617d = c4593b.f38750f;
            c4690e0.f39618e = (byte) (c4690e0.f39618e | 1);
            arrayList.add(c4690e0.a());
        }
        if (arrayList.isEmpty()) {
            return p7;
        }
        O oA = p7.a();
        oA.f39514f = new C4696h0(arrayList);
        return oA.a();
    }

    public static boolean n(int i7, int[] iArr) {
        for (int i9 : iArr) {
            if (i9 == i7) {
                return true;
            }
        }
        return false;
    }

    public static d o(Context context, w wVar, B6.e eVar, D9.d dVar, C4596e c4596e, B6.e eVar2, qc.c cVar, D6.e eVar3, J j, v6.i iVar, w6.e eVar4) {
        v6.q qVar = new v6.q(context, wVar, dVar, cVar, eVar3);
        B6.c cVar2 = new B6.c(eVar, eVar3, iVar);
        C4745a c4745a = C6.a.f950b;
        o5.o.b(context);
        return new d(qVar, cVar2, new C6.a(new C6.d(o5.o.a().c(new C3920a(C6.a.f951c, C6.a.f952d)).a("FIREBASE_CRASHLYTICS_REPORT", new C3845b("json"), C6.a.f953e), eVar3.h(), j)), c4596e, eVar2, wVar, eVar4);
    }

    public static ColorStateList p(Context context, int i7) {
        int iC = d1.c(context, R.attr.colorControlHighlight);
        int iB = d1.b(context, R.attr.colorButtonNormal);
        int[] iArr = d1.f34705b;
        int[] iArr2 = d1.f34707d;
        int iG = E.a.g(iC, i7);
        return new ColorStateList(new int[][]{iArr, iArr2, d1.f34706c, d1.f34709f}, new int[]{iB, iG, E.a.g(iC, i7), i7});
    }

    public static /* synthetic */ List r(d dVar, E e2, q qVar, boolean z3, Boolean bool, boolean z7, int i7) {
        boolean z10 = (i7 & 4) != 0 ? false : z3;
        if ((i7 & 16) != 0) {
            bool = null;
        }
        return dVar.q(e2, qVar, z10, false, bool, (i7 & 32) != 0 ? false : z7);
    }

    public static q t(AbstractC0504k proto, Fa.f nameResolver, Fa.g typeTable, EnumC0629a kind, boolean z3) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (proto instanceof C0389l) {
            C0500g c0500g = Ha.h.f3865a;
            Ha.e eVarA = Ha.h.a((C0389l) proto, nameResolver, typeTable);
            if (eVarA == null) {
                return null;
            }
            return com.facebook.appevents.i.g(eVarA);
        }
        if (proto instanceof C0401y) {
            C0500g c0500g2 = Ha.h.f3865a;
            Ha.e eVarC = Ha.h.c((C0401y) proto, nameResolver, typeTable);
            if (eVarC == null) {
                return null;
            }
            return com.facebook.appevents.i.g(eVarC);
        }
        if (!(proto instanceof G)) {
            return null;
        }
        C0506m propertySignature = Ga.k.f3393d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        Ga.e eVar = (Ga.e) M4.l.o(proto, propertySignature);
        if (eVar == null) {
            return null;
        }
        int iOrdinal = kind.ordinal();
        if (iOrdinal == 1) {
            return com.bumptech.glide.d.D((G) proto, nameResolver, typeTable, true, true, z3);
        }
        if (iOrdinal == 2) {
            if ((eVar.f3347b & 4) != 4) {
                return null;
            }
            Ga.c signature = eVar.f3350e;
            Intrinsics.checkNotNullExpressionValue(signature, "getGetter(...)");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(signature, "signature");
            String name = nameResolver.getString(signature.f3336c);
            String desc = nameResolver.getString(signature.f3337d);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new q(AbstractC3879d.m(name, desc));
        }
        if (iOrdinal != 3 || (eVar.f3347b & 8) != 8) {
            return null;
        }
        Ga.c signature2 = eVar.f3351f;
        Intrinsics.checkNotNullExpressionValue(signature2, "getSetter(...)");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(signature2, "signature");
        String name2 = nameResolver.getString(signature2.f3336c);
        String desc2 = nameResolver.getString(signature2.f3337d);
        Intrinsics.checkNotNullParameter(name2, "name");
        Intrinsics.checkNotNullParameter(desc2, "desc");
        return new q(AbstractC3879d.m(name2, desc2));
    }

    public static LayerDrawable w(P0 p02, Context context, int i7) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i7);
        Drawable drawableC = p02.c(context, R.drawable.abc_star_black_48dp);
        Drawable drawableC2 = p02.c(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableC;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableC2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static List x(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                throw new NullPointerException("Null value");
            }
            arrayList.add(new F(str, str2));
        }
        Collections.sort(arrayList, new B6.a(16));
        return Collections.unmodifiableList(arrayList);
    }

    @Override // Va.InterfaceC0630b
    public Object A(E container, G proto, AbstractC0685y expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return F(container, proto, EnumC0629a.f7980b, expectedType, a.f583c);
    }

    public void B(long j) {
        D0.n nVar;
        D0.n nVar2 = (D0.n) this.f596e;
        nVar2.l(j);
        D0.n nVar3 = (D0.n) this.f597f;
        if (nVar3 != null) {
            nVar3.l(j);
        }
        boolean zJ = nVar2.j();
        SparseArray sparseArray = (SparseArray) this.f593b;
        HashMap map = (HashMap) this.f592a;
        if (zJ || (nVar = (D0.n) this.f597f) == null || !nVar.j()) {
            nVar2.p(map, sparseArray);
        } else {
            ((D0.n) this.f597f).p(map, sparseArray);
            nVar2.n(map);
        }
        D0.n nVar4 = (D0.n) this.f597f;
        if (nVar4 != null) {
            nVar4.i();
            this.f597f = null;
        }
    }

    public boolean C(Ia.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (classId.e() == null || !Intrinsics.areEqual(classId.f().b(), "Container")) {
            return false;
        }
        C4226b klass = com.facebook.appevents.g.n((C4227c) this.f592a, classId, (Ha.f) this.f597f);
        if (klass != null) {
            LinkedHashSet linkedHashSet = AbstractC3523b.f32389a;
            Intrinsics.checkNotNullParameter(klass, "klass");
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            C3522a visitor = new C3522a(booleanRef);
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            Class klass2 = klass.f36091a;
            Intrinsics.checkNotNullParameter(klass2, "klass");
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            Iterator it = ArrayIteratorKt.iterator(klass2.getDeclaredAnnotations());
            while (it.hasNext()) {
                Annotation annotation = (Annotation) it.next();
                Intrinsics.checkNotNull(annotation);
                Ia.b classId2 = AbstractC4285c.a(com.bumptech.glide.d.y(com.bumptech.glide.d.v(annotation)));
                C4225a source = new C4225a(annotation);
                Intrinsics.checkNotNullParameter(classId2, "classId");
                Intrinsics.checkNotNullParameter(source, "source");
                if (Intrinsics.areEqual(classId2, x.f37610b)) {
                    visitor.f32388a.element = true;
                }
            }
            if (booleanRef.element) {
                return true;
            }
        }
        return false;
    }

    public B6.e D(Ia.b annotationClassId, InterfaceC3803S source, List result) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        return new B6.e(this, Yb.l.T((z) this.f594c, annotationClassId, (Y1.h) this.f595d), annotationClassId, result, source);
    }

    @Override // Va.InterfaceC0632d
    public List D0(E container, G proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return G(container, proto, b.f587c);
    }

    public B6.e E(Ia.b annotationClassId, C4225a source, List result) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        if (AbstractC3523b.f32389a.contains(annotationClassId)) {
            return null;
        }
        return D(annotationClassId, source, result);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object F(C1.E r10, Da.G r11, Va.EnumC0629a r12, Za.AbstractC0685y r13, W9.p r14) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ba.d.F(C1.E, Da.G, Va.a, Za.y, W9.p):java.lang.Object");
    }

    @Override // Va.InterfaceC0632d
    public List F0(u container, C0396t proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        String name = ((Fa.f) container.f740b).getString(proto.f1967d);
        String desc = Ha.b.b(container.f8048g.b());
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return r(this, container, new q(name + '#' + desc), false, null, false, 60);
    }

    public List G(E e2, G g10, b bVar) {
        Boolean boolC = Fa.e.f3038B.c(g10.f1597d);
        Intrinsics.checkNotNullExpressionValue(boolC, "get(...)");
        boolean zD = Ha.h.d(g10);
        b bVar2 = b.f585a;
        K9.w wVar = K9.w.f4882a;
        if (bVar == bVar2) {
            q qVarD = com.bumptech.glide.d.D(g10, (Fa.f) e2.f740b, (Fa.g) e2.f741c, (40 & 8) != 0 ? false : false, (40 & 16) != 0 ? false : true, true);
            return qVarD == null ? wVar : r(this, e2, qVarD, true, boolC, zD, 8);
        }
        q qVarD2 = com.bumptech.glide.d.D(g10, (Fa.f) e2.f740b, (Fa.g) e2.f741c, (40 & 8) != 0 ? false : true, (40 & 16) != 0 ? false : false, true);
        if (qVarD2 == null) {
            return wVar;
        }
        return mb.u.F(qVarD2.f625a, "$delegate", false) != (bVar == b.f587c) ? wVar : q(e2, qVarD2, true, true, boolC, zD);
    }

    public void H(String str) {
        HashMap map = (HashMap) this.f592a;
        D0.k kVar = (D0.k) map.get(str);
        if (kVar != null && kVar.f1192c.isEmpty() && kVar.f1193d.isEmpty()) {
            map.remove(str);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f595d;
            int i7 = kVar.f1190a;
            boolean z3 = sparseBooleanArray.get(i7);
            ((D0.n) this.f596e).m(kVar, z3);
            SparseArray sparseArray = (SparseArray) this.f593b;
            if (z3) {
                sparseArray.remove(i7);
                sparseBooleanArray.delete(i7);
            } else {
                sparseArray.put(i7, null);
                ((SparseBooleanArray) this.f594c).put(i7, true);
            }
        }
    }

    public Task I(w6.b bVar, String str) {
        TaskCompletionSource taskCompletionSource;
        ArrayList<File> arrayListB = ((B6.c) this.f593b).b();
        ArrayList<C4526a> arrayList = new ArrayList();
        for (File file : arrayListB) {
            try {
                C4745a c4745a = B6.c.f538g;
                String strE = B6.c.e(file);
                c4745a.getClass();
                arrayList.add(new C4526a(C4745a.i(strE), file.getName(), file));
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e2);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (C4526a c4526a : arrayList) {
            if (str == null || str.equals(c4526a.f38209b)) {
                C6.a aVar = (C6.a) this.f594c;
                C4677B c4677b = c4526a.f38208a;
                boolean z3 = true;
                if (c4677b.f39431f == null || c4677b.f39432g == null) {
                    v vVarB = ((w) this.f597f).b(true);
                    C4676A c4676aA = c4526a.f38208a.a();
                    c4676aA.f39420e = vVarB.f38296a;
                    C4676A c4676aA2 = c4676aA.a().a();
                    c4676aA2.f39421f = vVarB.f38297b;
                    c4526a = new C4526a(c4676aA2.a(), c4526a.f38209b, c4526a.f38210c);
                }
                boolean z7 = str != null;
                C6.d dVar = aVar.f954a;
                synchronized (dVar.f968f) {
                    try {
                        taskCompletionSource = new TaskCompletionSource();
                        if (z7) {
                            ((AtomicInteger) dVar.f971i.f8937c).getAndIncrement();
                            if (dVar.f968f.size() >= dVar.f967e) {
                                z3 = false;
                            }
                            if (z3) {
                                s6.b bVar2 = s6.b.f37253a;
                                bVar2.c("Enqueueing report: " + c4526a.f38209b);
                                bVar2.c("Queue size: " + dVar.f968f.size());
                                dVar.f969g.execute(new C6.c(0, dVar, c4526a, taskCompletionSource));
                                bVar2.c("Closing task for report: " + c4526a.f38209b);
                                taskCompletionSource.trySetResult(c4526a);
                            } else {
                                dVar.a();
                                String str2 = "Dropping report due to queue being full: " + c4526a.f38209b;
                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                    Log.d("FirebaseCrashlytics", str2, null);
                                }
                                ((AtomicInteger) dVar.f971i.f8936b).getAndIncrement();
                                taskCompletionSource.trySetResult(c4526a);
                            }
                        } else {
                            dVar.b(c4526a, taskCompletionSource);
                        }
                    } finally {
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(bVar, new com.ss.ttvideoengine.strategy.f(this, 18)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }

    public void K() {
        ((D0.n) this.f596e).k((HashMap) this.f592a);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f594c;
        int size = sparseBooleanArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((SparseArray) this.f593b).remove(sparseBooleanArray.keyAt(i7));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.f595d).clear();
    }

    @Override // Va.InterfaceC0632d
    public List L(E container, AbstractC0504k proto, EnumC0629a kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind == EnumC0629a.f7980b) {
            return G(container, (G) proto, b.f585a);
        }
        q qVarT = t(proto, (Fa.f) container.f740b, (Fa.g) container.f741c, kind, false);
        return qVarT == null ? K9.w.f4882a : r(this, container, qVarT, false, null, false, 60);
    }

    @Override // Va.InterfaceC0632d
    public List V(E container, AbstractC0504k proto, EnumC0629a kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        q signature = t(proto, (Fa.f) container.f740b, (Fa.g) container.f741c, kind, false);
        if (signature == null) {
            return K9.w.f4882a;
        }
        Intrinsics.checkNotNullParameter(signature, "signature");
        return r(this, container, new q(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), signature.f625a, "@0")), false, null, false, 60);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    @Override // Va.InterfaceC0632d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List Y(C1.E r11, Ja.AbstractC0504k r12, Va.EnumC0629a r13, int r14, Da.Z r15) {
        /*
            r10 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "callableProto"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.Object r15 = r11.f740b
            Fa.f r15 = (Fa.f) r15
            java.lang.Object r0 = r11.f741c
            Fa.g r0 = (Fa.g) r0
            r1 = 0
            Ba.q r13 = t(r12, r15, r0, r13, r1)
            if (r13 == 0) goto Laf
            boolean r15 = r12 instanceof Da.C0401y
            java.lang.String r0 = "<this>"
            r2 = 64
            r3 = 1
            if (r15 == 0) goto L3e
            Da.y r12 = (Da.C0401y) r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r15 = r12.n()
            if (r15 != 0) goto L3c
            int r12 = r12.f2010c
            r12 = r12 & r2
            if (r12 != r2) goto L6c
        L3c:
            r1 = r3
            goto L6c
        L3e:
            boolean r15 = r12 instanceof Da.G
            if (r15 == 0) goto L53
            Da.G r12 = (Da.G) r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r15 = r12.n()
            if (r15 != 0) goto L3c
            int r12 = r12.f1596c
            r12 = r12 & r2
            if (r12 != r2) goto L6c
            goto L3c
        L53:
            boolean r15 = r12 instanceof Da.C0389l
            if (r15 == 0) goto L97
            java.lang.String r12 = "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r12)
            r12 = r11
            Va.u r12 = (Va.u) r12
            Da.i r15 = Da.EnumC0386i.ENUM_CLASS
            Da.i r0 = r12.f8049h
            if (r0 != r15) goto L67
            r1 = 2
            goto L6c
        L67:
            boolean r12 = r12.f8050i
            if (r12 == 0) goto L6c
            goto L3c
        L6c:
            int r14 = r14 + r1
            java.lang.String r12 = "signature"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r12)
            Ba.q r5 = new Ba.q
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = r13.f625a
            r12.append(r13)
            r12.append(r2)
            r12.append(r14)
            java.lang.String r12 = r12.toString()
            r5.<init>(r12)
            r7 = 0
            r8 = 0
            r6 = 0
            r9 = 60
            r3 = r10
            r4 = r11
            java.util.List r11 = r(r3, r4, r5, r6, r7, r8, r9)
            return r11
        L97:
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Unsupported message: "
            r13.<init>(r14)
            java.lang.Class r12 = r12.getClass()
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r11.<init>(r12)
            throw r11
        Laf:
            K9.w r11 = K9.w.f4882a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Ba.d.Y(C1.E, Ja.k, Va.a, int, Da.Z):java.util.List");
    }

    @Override // Va.InterfaceC0630b
    public Object Z(E container, G proto, AbstractC0685y expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return F(container, proto, EnumC0629a.f7981c, expectedType, a.f582b);
    }

    @Override // p6.InterfaceC4214c
    public Object a(Class cls) {
        if (!((Set) this.f592a).contains(p6.q.a(cls))) {
            throw new A0.f("Attempting to request an undeclared dependency " + cls + ".");
        }
        Object objA = ((InterfaceC4214c) this.f597f).a(cls);
        if (!cls.equals(M6.a.class)) {
            return objA;
        }
        return new p6.r();
    }

    @Override // p6.InterfaceC4214c
    public O6.b b(p6.q qVar) {
        if (((Set) this.f593b).contains(qVar)) {
            return ((InterfaceC4214c) this.f597f).b(qVar);
        }
        throw new A0.f("Attempting to request an undeclared dependency Provider<" + qVar + ">.");
    }

    @Override // Va.InterfaceC0632d
    public ArrayList b0(W proto, Fa.f nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Object objI = proto.i(Ga.k.f3397h);
        Intrinsics.checkNotNullExpressionValue(objI, "getExtension(...)");
        Iterable<C0384g> iterable = (Iterable) objI;
        ArrayList arrayList = new ArrayList(K9.q.k0(iterable, 10));
        for (C0384g proto2 : iterable) {
            Intrinsics.checkNotNull(proto2);
            Intrinsics.checkNotNullParameter(proto2, "proto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            arrayList.add(((qc.c) this.f596e).f(proto2, nameResolver));
        }
        return arrayList;
    }

    @Override // p6.InterfaceC4214c
    public p6.o c(p6.q qVar) {
        if (((Set) this.f594c).contains(qVar)) {
            return ((InterfaceC4214c) this.f597f).c(qVar);
        }
        throw new A0.f("Attempting to request an undeclared dependency Deferred<" + qVar + ">.");
    }

    @Override // p6.InterfaceC4214c
    public O6.b d(Class cls) {
        return b(p6.q.a(cls));
    }

    @Override // p6.InterfaceC4214c
    public O6.b e(p6.q qVar) {
        if (((Set) this.f596e).contains(qVar)) {
            return ((InterfaceC4214c) this.f597f).e(qVar);
        }
        throw new A0.f("Attempting to request an undeclared dependency Provider<Set<" + qVar + ">>.");
    }

    @Override // p6.InterfaceC4214c
    public Set f(p6.q qVar) {
        if (((Set) this.f595d).contains(qVar)) {
            return ((InterfaceC4214c) this.f597f).f(qVar);
        }
        throw new A0.f("Attempting to request an undeclared dependency Set<" + qVar + ">.");
    }

    @Override // p6.InterfaceC4214c
    public Object g(p6.q qVar) {
        if (((Set) this.f592a).contains(qVar)) {
            return ((InterfaceC4214c) this.f597f).g(qVar);
        }
        throw new A0.f("Attempting to request an undeclared dependency " + qVar + ".");
    }

    @Override // Va.InterfaceC0632d
    public ArrayList h(Da.Q proto, Fa.f nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Object objI = proto.i(Ga.k.f3395f);
        Intrinsics.checkNotNullExpressionValue(objI, "getExtension(...)");
        Iterable<C0384g> iterable = (Iterable) objI;
        ArrayList arrayList = new ArrayList(K9.q.k0(iterable, 10));
        for (C0384g proto2 : iterable) {
            Intrinsics.checkNotNull(proto2);
            Intrinsics.checkNotNullParameter(proto2, "proto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            arrayList.add(((qc.c) this.f596e).f(proto2, nameResolver));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List q(C1.E r9, Ba.q r10, boolean r11, boolean r12, java.lang.Boolean r13, boolean r14) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f597f
            r7 = r0
            Ha.f r7 = (Ha.f) r7
            java.lang.Object r0 = r8.f592a
            r6 = r0
            pa.c r6 = (pa.C4227c) r6
            r1 = r9
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            pa.b r11 = com.bumptech.glide.c.o(r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r12 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r12)
            if (r11 != 0) goto L34
            boolean r11 = r9 instanceof Va.u
            r12 = 0
            if (r11 == 0) goto L33
            Va.u r9 = (Va.u) r9
            java.lang.Object r9 = r9.f742d
            ka.S r9 = (ka.InterfaceC3803S) r9
            boolean r11 = r9 instanceof Ba.p
            if (r11 == 0) goto L2c
            Ba.p r9 = (Ba.p) r9
            goto L2d
        L2c:
            r9 = r12
        L2d:
            if (r9 == 0) goto L33
            pa.b r9 = r9.f624b
            r11 = r9
            goto L34
        L33:
            r11 = r12
        L34:
            K9.w r9 = K9.w.f4882a
            if (r11 != 0) goto L39
            return r9
        L39:
            java.lang.String r12 = "binaryClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r12)
            java.lang.Object r12 = r8.f593b
            Ya.e r12 = (Ya.e) r12
            java.lang.Object r11 = r12.invoke(r11)
            Ba.c r11 = (Ba.c) r11
            java.util.HashMap r11 = r11.f589a
            java.lang.Object r10 = r11.get(r10)
            java.util.List r10 = (java.util.List) r10
            if (r10 != 0) goto L53
            goto L54
        L53:
            r9 = r10
        L54:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Ba.d.q(C1.E, Ba.q, boolean, boolean, java.lang.Boolean, boolean):java.util.List");
    }

    public D0.k s(String str) {
        return (D0.k) ((HashMap) this.f592a).get(str);
    }

    public p6.o u(Class cls) {
        return c(p6.q.a(cls));
    }

    public D0.k v(String str) {
        HashMap map = (HashMap) this.f592a;
        D0.k kVar = (D0.k) map.get(str);
        if (kVar != null) {
            return kVar;
        }
        SparseArray sparseArray = (SparseArray) this.f593b;
        int size = sparseArray.size();
        int i7 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i7 < size && i7 == sparseArray.keyAt(i7)) {
                i7++;
            }
            iKeyAt = i7;
        }
        D0.k kVar2 = new D0.k(iKeyAt, str, D0.p.f1206c);
        map.put(str, kVar2);
        sparseArray.put(iKeyAt, str);
        ((SparseBooleanArray) this.f595d).put(iKeyAt, true);
        ((D0.n) this.f596e).o(kVar2);
        return kVar2;
    }

    @Override // Va.InterfaceC0632d
    public List y(E container, G proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return G(container, proto, b.f586b);
    }

    public ColorStateList z(Context context, int i7) {
        if (i7 == R.drawable.abc_edit_text_material) {
            return C.h.getColorStateList(context, R.color.abc_tint_edittext);
        }
        if (i7 == 2131165300) {
            return C.h.getColorStateList(context, R.color.abc_tint_switch_track);
        }
        if (i7 != R.drawable.abc_switch_thumb_material) {
            if (i7 == R.drawable.abc_btn_default_mtrl_shape) {
                return p(context, d1.c(context, R.attr.colorButtonNormal));
            }
            if (i7 == R.drawable.abc_btn_borderless_material) {
                return p(context, 0);
            }
            if (i7 == R.drawable.abc_btn_colored_material) {
                return p(context, d1.c(context, R.attr.colorAccent));
            }
            if (i7 == 2131165295 || i7 == R.drawable.abc_spinner_textfield_background_material) {
                return C.h.getColorStateList(context, R.color.abc_tint_spinner);
            }
            if (n(i7, (int[]) this.f593b)) {
                return d1.d(context, R.attr.colorControlNormal);
            }
            if (n(i7, (int[]) this.f596e)) {
                return C.h.getColorStateList(context, R.color.abc_tint_default);
            }
            if (n(i7, (int[]) this.f597f)) {
                return C.h.getColorStateList(context, R.color.abc_tint_btn_checkable);
            }
            if (i7 == R.drawable.abc_seekbar_thumb_material) {
                return C.h.getColorStateList(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = d1.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = d1.f34705b;
            iArr2[0] = d1.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = d1.f34708e;
            iArr2[1] = d1.c(context, R.attr.colorControlActivated);
            iArr[2] = d1.f34709f;
            iArr2[2] = d1.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = d1.f34705b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = d1.f34708e;
            iArr2[1] = d1.c(context, R.attr.colorControlActivated);
            iArr[2] = d1.f34709f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    @Override // Va.InterfaceC0632d
    public ArrayList z0(u container) {
        Intrinsics.checkNotNullParameter(container, "container");
        InterfaceC3803S interfaceC3803S = (InterfaceC3803S) container.f742d;
        p pVar = interfaceC3803S instanceof p ? (p) interfaceC3803S : null;
        C4226b kotlinClass = pVar != null ? pVar.f624b : null;
        if (kotlinClass == null) {
            throw new IllegalStateException(("Class for loading annotations is not found: " + container.f8048g.a()).toString());
        }
        ArrayList arrayList = new ArrayList(1);
        C4015c visitor = new C4015c(3, this, arrayList, false);
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Class klass = kotlinClass.f36091a;
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Iterator it = ArrayIteratorKt.iterator(klass.getDeclaredAnnotations());
        while (it.hasNext()) {
            Annotation annotation = (Annotation) it.next();
            Intrinsics.checkNotNull(annotation);
            Class clsY = com.bumptech.glide.d.y(com.bumptech.glide.d.v(annotation));
            Ia.b classId = AbstractC4285c.a(clsY);
            C4225a source = new C4225a(annotation);
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(source, "source");
            B6.e eVarE = ((d) visitor.f34895b).E(classId, source, (ArrayList) visitor.f34896c);
            if (eVarE != null) {
                AbstractC4550a.y(eVarE, annotation, clsY);
            }
        }
        return arrayList;
    }

    public d(z module, Y1.h notFoundClasses, Ya.l storageManager, C4227c kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f592a = kotlinClassFinder;
        this.f593b = storageManager.b(new Aa.b(this, 2));
        this.f594c = module;
        this.f595d = notFoundClasses;
        this.f596e = new qc.c(module, notFoundClasses);
        this.f597f = Ha.f.f3858g;
    }

    public d(C4213b c4213b, InterfaceC4214c interfaceC4214c) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (C4220i c4220i : c4213b.f36046c) {
            int i7 = c4220i.f36067c;
            boolean z3 = i7 == 0;
            int i9 = c4220i.f36066b;
            p6.q qVar = c4220i.f36065a;
            if (z3) {
                if (i9 == 2) {
                    hashSet4.add(qVar);
                } else {
                    hashSet.add(qVar);
                }
            } else if (i7 == 2) {
                hashSet3.add(qVar);
            } else if (i9 == 2) {
                hashSet5.add(qVar);
            } else {
                hashSet2.add(qVar);
            }
        }
        if (!c4213b.f36050g.isEmpty()) {
            hashSet.add(p6.q.a(M6.a.class));
        }
        this.f592a = Collections.unmodifiableSet(hashSet);
        this.f593b = Collections.unmodifiableSet(hashSet2);
        this.f594c = Collections.unmodifiableSet(hashSet3);
        this.f595d = Collections.unmodifiableSet(hashSet4);
        this.f596e = Collections.unmodifiableSet(hashSet5);
        this.f597f = interfaceC4214c;
    }

    public d() {
        this.f592a = new int[]{2131165310, 2131165308, 2131165234};
        this.f593b = new int[]{2131165258, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.f594c = new int[]{2131165307, 2131165309, 2131165251, R.drawable.abc_text_cursor_material, com.bytedance.R.drawable.abc_text_select_handle_left_mtrl, com.bytedance.R.drawable.abc_text_select_handle_middle_mtrl, com.bytedance.R.drawable.abc_text_select_handle_right_mtrl};
        this.f595d = new int[]{2131165283, R.drawable.abc_cab_background_internal_bg, 2131165282};
        this.f596e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f597f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public d(v6.q qVar, B6.c cVar, C6.a aVar, C4596e c4596e, B6.e eVar, w wVar, w6.e eVar2) {
        this.f592a = qVar;
        this.f593b = cVar;
        this.f594c = aVar;
        this.f595d = c4596e;
        this.f596e = eVar;
        this.f597f = wVar;
    }

    public d(B0.b bVar, File file) {
        this.f592a = new HashMap();
        this.f593b = new SparseArray();
        this.f594c = new SparseBooleanArray();
        this.f595d = new SparseBooleanArray();
        D0.l lVar = new D0.l(bVar);
        D0.m mVar = file != null ? new D0.m(new File(file, CachedContentIndex.FILE_NAME)) : null;
        this.f596e = lVar;
        this.f597f = mVar;
    }

    public d(Sb.c taskRunner) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.f592a = taskRunner;
        this.f597f = Wb.i.f8182a;
    }
}
