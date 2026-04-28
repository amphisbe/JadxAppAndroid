package a5;

import B8.c;
import K9.AbstractC0528l;
import K9.F;
import K9.q;
import K9.t;
import K9.w;
import L9.g;
import L9.l;
import La.e;
import La.n;
import Sa.o;
import U9.h;
import Va.m;
import Za.B;
import Za.P;
import a2.f;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import android.util.Log;
import android.widget.ImageView;
import androidx.view.LifecycleOwner;
import androidx.view.View;
import com.facebook.v;
import com.formal.shortsky.R;
import f2.C3427a;
import gb.InterfaceC3541e;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import ka.C3810e;
import ka.C3824s;
import ka.InterfaceC3807b;
import ka.InterfaceC3811f;
import ka.InterfaceC3815j;
import ka.InterfaceC3817l;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import lb.i;
import lb.k;
import mb.AbstractC3930a;
import mb.u;
import na.C4061Q;
import na.C4070h;
import pa.C4229e;
import s2.C4407a;
import s2.C4408b;
import s2.InterfaceC4409c;
import t2.C4434a;
import t2.InterfaceC4437d;
import ua.C4509a;
import va.C4538e;
import w1.AbstractC4549a;
import xa.C4619i;

/* JADX INFO: renamed from: a5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0702b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f9110a = 2;

    public static Set A(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        Intrinsics.checkNotNullExpressionValue(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static final void B(ImageView imageView, int i7) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setImageResource(i7);
    }

    public static final boolean C(PublicKey publicKey, String data, String signature) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(signature, "signature");
        try {
            Signature signature2 = Signature.getInstance("SHA256withRSA");
            signature2.initVerify(publicKey);
            byte[] bytes = data.getBytes(AbstractC3930a.f34522a);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            signature2.update(bytes);
            byte[] bArrDecode = Base64.decode(signature, 8);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(signature, Base64.URL_SAFE)");
            return signature2.verify(bArrDecode);
        } catch (Exception unused) {
            return false;
        }
    }

    public static /* synthetic */ void a(int i7) {
        String str = i7 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i7 != 18 ? 3 : 2];
        switch (i7) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i7 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i7) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static void b(String str, Exception exc) {
        Log.e("OMIDLIB", str, exc);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if (ob.AbstractC4133C.k(r6, r0) != r1) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0074 -> B:14:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(long r6, long r8, qb.InterfaceC4288A r10, P9.c r11) {
        /*
            boolean r0 = r11 instanceof qb.C4289B
            if (r0 == 0) goto L13
            r0 = r11
            qb.B r0 = (qb.C4289B) r0
            int r1 = r0.f36442d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36442d = r1
            goto L18
        L13:
            qb.B r0 = new qb.B
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f36441c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f36442d
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4a
            if (r2 == r5) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            long r6 = r0.f36439a
            qb.A r8 = r0.f36440b
            I4.d.u(r11)
        L30:
            r10 = r8
            goto L5a
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            long r6 = r0.f36439a
            qb.A r8 = r0.f36440b
            I4.d.u(r11)
            goto L6a
        L42:
            long r6 = r0.f36439a
            qb.A r10 = r0.f36440b
            I4.d.u(r11)
            goto L5a
        L4a:
            I4.d.u(r11)
            r0.f36440b = r10
            r0.f36439a = r6
            r0.f36442d = r5
            java.lang.Object r8 = ob.AbstractC4133C.k(r8, r0)
            if (r8 != r1) goto L5a
            goto L76
        L5a:
            J9.A r8 = J9.A.f4453a
            r0.f36440b = r10
            r0.f36439a = r6
            r0.f36442d = r4
            java.lang.Object r8 = r10.e(r0, r8)
            if (r8 != r1) goto L69
            goto L76
        L69:
            r8 = r10
        L6a:
            r0.f36440b = r8
            r0.f36439a = r6
            r0.f36442d = r3
            java.lang.Object r9 = ob.AbstractC4133C.k(r6, r0)
            if (r9 != r1) goto L30
        L76:
            O9.a r6 = O9.a.f6161a
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.AbstractC0702b.c(long, long, qb.A, P9.c):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00dc, code lost:
    
        if (ob.AbstractC4133C.k(r13 / 1000000, r1) != r2) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00ca -> B:26:0x0083). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00dc -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void d(long r21, long r23, qb.InterfaceC4288A r25, P9.c r26) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.AbstractC0702b.d(long, long, qb.A, P9.c):void");
    }

    public static l f(l builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        g gVar = builder.f5403a;
        gVar.b();
        return gVar.f5393i > 0 ? builder : l.f5402b;
    }

    public static final f g(B b8, InterfaceC3815j interfaceC3815j, int i7) {
        if (interfaceC3815j == null || bb.l.f(interfaceC3815j)) {
            return null;
        }
        int size = interfaceC3815j.g().size() + i7;
        if (interfaceC3815j.q()) {
            List listSubList = b8.b0().subList(i7, size);
            InterfaceC3817l interfaceC3817lD = interfaceC3815j.d();
            return new f(interfaceC3815j, listSubList, g(b8, interfaceC3817lD instanceof InterfaceC3815j ? (InterfaceC3815j) interfaceC3817lD : null, size));
        }
        if (size != b8.b0().size()) {
            e.o(interfaceC3815j);
        }
        return new f(interfaceC3815j, b8.b0().subList(i7, b8.b0().size()), (f) null);
    }

    public static int i(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final List j(InterfaceC3815j interfaceC3815j) {
        List parameters;
        Object next;
        P pL;
        Intrinsics.checkNotNullParameter(interfaceC3815j, "<this>");
        List listG = interfaceC3815j.g();
        Intrinsics.checkNotNullExpressionValue(listG, "getDeclaredTypeParameters(...)");
        if (!interfaceC3815j.q() && !(interfaceC3815j.d() instanceof InterfaceC3807b)) {
            return listG;
        }
        int i7 = Pa.e.f6396a;
        Intrinsics.checkNotNullParameter(interfaceC3815j, "<this>");
        Intrinsics.checkNotNullParameter(interfaceC3815j, "<this>");
        Pa.b bVar = Pa.b.f6391b;
        i iVarM = k.M(k.T(bVar, interfaceC3815j), 1);
        C3824s predicate = C3824s.f34033d;
        Intrinsics.checkNotNullParameter(iVarM, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        List listZ = k.Z(k.Q(k.N(new h(iVarM, predicate), C3824s.f34034e), C3824s.f34035f));
        Intrinsics.checkNotNullParameter(interfaceC3815j, "<this>");
        Intrinsics.checkNotNullParameter(interfaceC3815j, "<this>");
        Iterator it = k.M(k.T(bVar, interfaceC3815j), 1).iterator();
        while (true) {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next instanceof InterfaceC3811f) {
                break;
            }
        }
        InterfaceC3811f interfaceC3811f = (InterfaceC3811f) next;
        if (interfaceC3811f != null && (pL = interfaceC3811f.l()) != null) {
            parameters = pL.getParameters();
        }
        if (parameters == null) {
            parameters = w.f4882a;
        }
        if (listZ.isEmpty() && parameters.isEmpty()) {
            List listG2 = interfaceC3815j.g();
            Intrinsics.checkNotNullExpressionValue(listG2, "getDeclaredTypeParameters(...)");
            return listG2;
        }
        ArrayList<W> arrayListQ0 = t.Q0(parameters, listZ);
        ArrayList arrayList = new ArrayList(q.k0(arrayListQ0, 10));
        for (W w9 : arrayListQ0) {
            Intrinsics.checkNotNull(w9);
            arrayList.add(new C3810e(w9, interfaceC3815j, listG.size()));
        }
        return t.Q0(arrayList, listG);
    }

    public static float[] k(int i7, float[] fArr) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i7, length);
        float[] fArr2 = new float[i7];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    public static int l(E9.b bVar, long j, long j9) {
        bVar.h(8, 16);
        ByteBuffer byteBuffer = bVar.f2377a;
        int i7 = bVar.f2378b - 8;
        bVar.f2378b = i7;
        byteBuffer.putLong(i7, j9);
        for (int i9 = 0; i9 < 4; i9++) {
            ByteBuffer byteBuffer2 = bVar.f2377a;
            int i10 = bVar.f2378b - 1;
            bVar.f2378b = i10;
            byteBuffer2.put(i10, (byte) 0);
        }
        bVar.i((int) j);
        return bVar.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096 A[Catch: NumberFormatException -> 0x00aa, LOOP:3: B:25:0x0068->B:44:0x0096, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0095 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static E.g[] m(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.AbstractC0702b.m(java.lang.String):E.g[]");
    }

    public static E.g[] n(E.g[] gVarArr) {
        E.g[] gVarArr2 = new E.g[gVarArr.length];
        for (int i7 = 0; i7 < gVarArr.length; i7++) {
            gVarArr2[i7] = new E.g(gVarArr[i7]);
        }
        return gVarArr2;
    }

    public static String o(long j) {
        if (j < 1000) {
            return j + " B";
        }
        double d9 = j;
        double d10 = 1000;
        int iLog = (int) (Math.log(d9) / Math.log(d10));
        String str = "kMGTPE".charAt(iLog - 1) + "";
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.US, "%.1f %sB", Arrays.copyOf(new Object[]{Double.valueOf(d9 / Math.pow(d10, iLog)), str}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static C4061Q p(Ia.f fVar, InterfaceC3811f interfaceC3811f) {
        if (fVar == null) {
            a(19);
            throw null;
        }
        if (interfaceC3811f == null) {
            a(20);
            throw null;
        }
        Collection collectionM = interfaceC3811f.m();
        if (collectionM.size() != 1) {
            return null;
        }
        for (C4061Q c4061q : ((C4070h) collectionM.iterator().next()).w()) {
            if (c4061q.getName().equals(fVar)) {
                return c4061q;
            }
        }
        return null;
    }

    public static final String q(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            android.content.pm.Signature[] signatures = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 64).signatures;
            StringBuilder sb2 = new StringBuilder();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            Intrinsics.checkNotNullExpressionValue(signatures, "signatures");
            int length = signatures.length;
            int i7 = 0;
            while (i7 < length) {
                android.content.pm.Signature signature = signatures[i7];
                i7++;
                messageDigest.update(signature.toByteArray());
                sb2.append(Base64.encodeToString(messageDigest.digest(), 0));
                sb2.append(":");
            }
            if (sb2.length() > 0) {
                sb2.setLength(sb2.length() - 1);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static /* synthetic */ Collection r(o oVar, Sa.f fVar, int i7) {
        if ((i7 & 1) != 0) {
            fVar = Sa.f.f7345m;
        }
        o.f7371a.getClass();
        return oVar.c(fVar, Sa.l.f7364b);
    }

    public static final PublicKey s(String key) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(key, "key");
        byte[] bArrDecode = Base64.decode(u.a0(u.a0(u.a0(key, "\n", ""), "-----BEGIN PUBLIC KEY-----", ""), "-----END PUBLIC KEY-----", ""), 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(pubKeyString, Base64.DEFAULT)");
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArrDecode));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "kf.generatePublic(x509publicKey)");
        return publicKeyGeneratePublic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String t(String kid) {
        Intrinsics.checkNotNullParameter(kid, "kid");
        v vVar = v.f19952a;
        URL url = new URL("https", Intrinsics.stringPlus("www.", v.f19966q), "/.well-known/oauth/openid/keys/");
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        v.c().execute(new RunnableC0701a(url, objectRef, kid, reentrantLock, conditionNewCondition, 0));
        reentrantLock.lock();
        try {
            conditionNewCondition.await(5000L, TimeUnit.MILLISECONDS);
            reentrantLock.unlock();
            return (String) objectRef.element;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static HashSet u(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        HashSet hashSet = new HashSet(F.A(elements.length));
        AbstractC0528l.E0(elements, hashSet);
        return hashSet;
    }

    public static String v(InterfaceC3541e interfaceC3541e, C4538e functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        if (interfaceC3541e.a(functionDescriptor)) {
            return null;
        }
        return interfaceC3541e.getDescription();
    }

    public static final void w(ImageView imageView, Object obj, Integer num, Integer num2, int i7, boolean z3, boolean z7, int i9, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        f2.k kVarA = C3427a.a(imageView.getContext());
        p2.g gVar = new p2.g(imageView.getContext());
        gVar.f35850c = obj;
        gVar.f35851d = new r2.a(imageView);
        gVar.f35862q = null;
        gVar.f35863r = null;
        gVar.f35864s = 0;
        int i13 = z7 ? 100 : 0;
        gVar.f35854g = i13 > 0 ? new C4434a(i13) : InterfaceC4437d.f37428a;
        LifecycleOwner lifecycleOwner = View.get(imageView);
        gVar.f35861p = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
        int iIntValue = R.drawable.index_map2;
        gVar.f35859n = Integer.valueOf(num != null ? num.intValue() : R.drawable.index_map2);
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        gVar.f35860o = Integer.valueOf(iIntValue);
        if (z3) {
            gVar.f35853f = U8.b.T(AbstractC0528l.F0(new InterfaceC4409c[]{new C4407a()}));
        } else if (i7 != 0) {
            float fB = AbstractC4549a.b(i7, 1);
            gVar.f35853f = U8.b.T(AbstractC0528l.F0(new InterfaceC4409c[]{new C4408b(fB, fB, fB, fB)}));
        } else if (i9 > 0 || i10 > 0 || i11 > 0 || i12 > 0) {
            gVar.f35853f = U8.b.T(AbstractC0528l.F0(new InterfaceC4409c[]{new C4408b(AbstractC4549a.b(i9, 1), AbstractC4549a.b(i10, 1), AbstractC4549a.b(i11, 1), AbstractC4549a.b(i12, 1))}));
        }
        gVar.f35852e = new c(13);
        kVarA.b(gVar.a());
    }

    public static LinkedHashSet x(Ia.f fVar, Collection collection, Collection collection2, InterfaceC3811f interfaceC3811f, m mVar, n nVar, boolean z3) {
        if (fVar == null) {
            a(12);
            throw null;
        }
        if (collection == null) {
            a(13);
            throw null;
        }
        if (interfaceC3811f == null) {
            a(15);
            throw null;
        }
        if (mVar == null) {
            a(16);
            throw null;
        }
        if (nVar == null) {
            a(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        nVar.h(fVar, collection, collection2, interfaceC3811f, new C4509a(mVar, linkedHashSet, z3));
        return linkedHashSet;
    }

    public static LinkedHashSet y(Ia.f fVar, AbstractCollection abstractCollection, Collection collection, InterfaceC3811f interfaceC3811f, m mVar, n nVar) {
        if (fVar == null) {
            a(0);
            throw null;
        }
        if (interfaceC3811f == null) {
            a(3);
            throw null;
        }
        if (mVar == null) {
            a(4);
            throw null;
        }
        if (nVar != null) {
            return x(fVar, abstractCollection, collection, interfaceC3811f, mVar, nVar, false);
        }
        a(5);
        throw null;
    }

    public static LinkedHashSet z(Ia.f fVar, Collection collection, AbstractCollection abstractCollection, C4619i c4619i, C4229e c4229e, n nVar) {
        if (fVar == null) {
            a(6);
            throw null;
        }
        if (collection == null) {
            a(7);
            throw null;
        }
        if (c4619i == null) {
            a(9);
            throw null;
        }
        if (c4229e == null) {
            a(10);
            throw null;
        }
        if (nVar != null) {
            return x(fVar, collection, abstractCollection, c4619i, c4229e, nVar, true);
        }
        a(11);
        throw null;
    }

    public abstract String e();

    public abstract List h(String str, List list);
}
