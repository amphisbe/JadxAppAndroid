package I4;

import Eb.C0453z;
import K9.t;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import ba.InterfaceC0984A;
import ba.InterfaceC0985B;
import ba.InterfaceC0999d;
import ba.InterfaceC1000e;
import com.example.shortsky.modules.rewards.RewardActivity;
import com.facebook.internal.E;
import com.facebook.v;
import com.formal.shortsky.R;
import com.ss.texturerender.TextureRenderKeys;
import dc.C3340k;
import ea.r0;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import k0.C3739e;
import k0.InterfaceC3736b;
import k0.K;
import ka.EnumC3812g;
import ka.InterfaceC3799N;
import ka.InterfaceC3800O;
import ka.InterfaceC3807b;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import n0.C4007d;
import n0.C4012i;
import na.C4054J;
import ob.InterfaceC4131A;
import r6.C4350b;
import t.AbstractC4428f;
import ta.AbstractC4456e;
import ta.AbstractC4457f;
import ta.AbstractC4458g;
import ta.C4452a;
import ta.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f3937a;

    public static void a(C0.j jVar) {
        if (jVar != null) {
            try {
                jVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final double b(int i7, int i9, int i10, int i11, int i12) {
        double d9 = ((double) i10) / ((double) i7);
        double d10 = ((double) i11) / ((double) i9);
        int iD = AbstractC4428f.d(i12);
        if (iD == 0) {
            return Math.max(d9, d10);
        }
        if (iD == 1) {
            return Math.min(d9, d10);
        }
        throw new A0.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static Wa.d c(Ia.c r7, Ya.o r8, ka.InterfaceC3787B r9, java.io.InputStream r10) {
        /*
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "storageManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "module"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "inputStream"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            Ea.a r0 = Ea.a.f2417f     // Catch: java.lang.Throwable -> L7e
            Ea.a r6 = y6.u0.C(r10)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = "ourVersion"
            Ea.a r1 = Ea.a.f2417f     // Catch: java.lang.Throwable -> L7e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L7e
            int r0 = r6.f3031c     // Catch: java.lang.Throwable -> L7e
            int r2 = r6.f3030b     // Catch: java.lang.Throwable -> L7e
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L39
            int r2 = r1.f3030b     // Catch: java.lang.Throwable -> L7e
            if (r2 != 0) goto L37
            int r2 = r1.f3031c     // Catch: java.lang.Throwable -> L7e
            if (r0 != r2) goto L37
            goto L41
        L37:
            r4 = r3
            goto L41
        L39:
            int r5 = r1.f3030b     // Catch: java.lang.Throwable -> L7e
            if (r2 != r5) goto L37
            int r2 = r1.f3031c     // Catch: java.lang.Throwable -> L7e
            if (r0 > r2) goto L37
        L41:
            r0 = 0
            if (r4 == 0) goto L80
            Ja.g r2 = new Ja.g     // Catch: java.lang.Throwable -> L7e
            r2.<init>()     // Catch: java.lang.Throwable -> L7e
            Ea.b.a(r2)     // Catch: java.lang.Throwable -> L7e
            Da.a r4 = Da.E.k     // Catch: java.lang.Throwable -> L7e
            r4.getClass()     // Catch: java.lang.Throwable -> L7e
            H0.v r5 = new H0.v     // Catch: java.lang.Throwable -> L7e
            r5.<init>(r10)     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r2 = r4.a(r5, r2)     // Catch: java.lang.Throwable -> L7e
            Ja.b r2 = (Ja.AbstractC0495b) r2     // Catch: java.lang.Throwable -> L7e
            r5.b(r3)     // Catch: Ja.q -> L7a java.lang.Throwable -> L7e
            boolean r3 = r2.isInitialized()     // Catch: java.lang.Throwable -> L7e
            if (r3 == 0) goto L69
            Da.E r2 = (Da.E) r2     // Catch: java.lang.Throwable -> L7e
            r5 = r2
            goto L81
        L69:
            A0.f r7 = new A0.f     // Catch: java.lang.Throwable -> L7e
            r7.<init>()     // Catch: java.lang.Throwable -> L7e
            Ja.q r8 = new Ja.q     // Catch: java.lang.Throwable -> L7e
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L7e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L7e
            r8.f4565a = r2     // Catch: java.lang.Throwable -> L7e
            throw r8     // Catch: java.lang.Throwable -> L7e
        L7a:
            r7 = move-exception
            r7.f4565a = r2     // Catch: java.lang.Throwable -> L7e
            throw r7     // Catch: java.lang.Throwable -> L7e
        L7e:
            r7 = move-exception
            goto Lb1
        L80:
            r5 = r0
        L81:
            y6.u0.e(r10, r0)
            if (r5 == 0) goto L90
            Wa.d r10 = new Wa.d
            r1 = r10
            r2 = r7
            r3 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return r10
        L90:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Kotlin built-in definition format version is not supported: expected "
            r8.<init>(r9)
            r8.append(r1)
            java.lang.String r9 = ", actual "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r9 = ". Please update Kotlin"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        Lb1:
            throw r7     // Catch: java.lang.Throwable -> Lb2
        Lb2:
            r8 = move-exception
            y6.u0.e(r10, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.d.c(Ia.c, Ya.o, ka.B, java.io.InputStream):Wa.d");
    }

    public static C4007d d(Z6.a aVar, List migrations, InterfaceC4131A scope, C0453z produceFile) {
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        C4012i serializer = C4012i.f34868a;
        Ab.f produceFile2 = new Ab.f(produceFile, 25);
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile2, "produceFile");
        InterfaceC3736b cVar = aVar;
        if (aVar == null) {
            cVar = new Rb.c(28);
        }
        InterfaceC3736b interfaceC3736b = cVar;
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        return new C4007d(new K(produceFile2, serializer, Yb.l.X(new C3739e(migrations, null)), interfaceC3736b, scope));
    }

    public static final J9.k e(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new J9.k(exception);
    }

    public static Object f(j6.c cVar) {
        Object obj;
        if (!cVar.isDone()) {
            throw new IllegalStateException(Yb.d.f0("Future was expected to be done: %s", cVar));
        }
        boolean z3 = false;
        while (true) {
            try {
                obj = cVar.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final InterfaceC0999d g(InterfaceC1000e interfaceC1000e) {
        Object obj;
        Intrinsics.checkNotNullParameter(interfaceC1000e, "<this>");
        if (interfaceC1000e instanceof InterfaceC0999d) {
            return (InterfaceC0999d) interfaceC1000e;
        }
        if (!(interfaceC1000e instanceof InterfaceC0985B)) {
            throw new V9.a("Cannot calculate JVM erasure for type: " + interfaceC1000e);
        }
        List upperBounds = ((InterfaceC0985B) interfaceC1000e).getUpperBounds();
        Iterator it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC0984A interfaceC0984A = (InterfaceC0984A) next;
            Intrinsics.checkNotNull(interfaceC0984A, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC3814i interfaceC3814iD = ((r0) interfaceC0984A).f31604a.h0().d();
            InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
            if (interfaceC3811f != null && interfaceC3811f.getKind() != EnumC3812g.f34003b && interfaceC3811f.getKind() != EnumC3812g.f34006e) {
                obj = next;
                break;
            }
        }
        InterfaceC0984A interfaceC0984A2 = (InterfaceC0984A) obj;
        if (interfaceC0984A2 == null) {
            interfaceC0984A2 = (InterfaceC0984A) t.E0(upperBounds);
        }
        return interfaceC0984A2 != null ? h(interfaceC0984A2) : Reflection.getOrCreateKotlinClass(Object.class);
    }

    public static final InterfaceC0999d h(InterfaceC0984A interfaceC0984A) {
        InterfaceC0999d interfaceC0999dG;
        Intrinsics.checkNotNullParameter(interfaceC0984A, "<this>");
        InterfaceC1000e classifier = interfaceC0984A.getClassifier();
        if (classifier != null && (interfaceC0999dG = g(classifier)) != null) {
            return interfaceC0999dG;
        }
        throw new V9.a("Cannot calculate JVM erasure for type: " + interfaceC0984A);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, java.util.Map] */
    public static final String i(InterfaceC3827v callableMemberDescriptor) {
        InterfaceC3809d interfaceC3809dK;
        Ia.f fVar;
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        InterfaceC3809d interfaceC3809dJ = ha.i.z(callableMemberDescriptor) ? j(callableMemberDescriptor) : null;
        if (interfaceC3809dJ == null || (interfaceC3809dK = Pa.e.k(interfaceC3809dJ)) == null) {
            return null;
        }
        if (interfaceC3809dK instanceof InterfaceC3800O) {
            Intrinsics.checkNotNullParameter(interfaceC3809dK, "<this>");
            ha.i.z(interfaceC3809dK);
            InterfaceC3809d interfaceC3809dB = Pa.e.b(Pa.e.k(interfaceC3809dK), C4452a.f37547e);
            if (interfaceC3809dB == null || (fVar = (Ia.f) AbstractC4458g.f37573a.get(Pa.e.g(interfaceC3809dB))) == null) {
                return null;
            }
            return fVar.b();
        }
        if (!(interfaceC3809dK instanceof C4054J)) {
            return null;
        }
        int i7 = AbstractC4456e.f37571l;
        C4054J functionDescriptor = (C4054J) interfaceC3809dK;
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        LinkedHashMap linkedHashMap = H.f37543i;
        String strG = fc.a.g(functionDescriptor);
        Ia.f fVar2 = strG == null ? null : (Ia.f) linkedHashMap.get(strG);
        if (fVar2 != null) {
            return fVar2.b();
        }
        return null;
    }

    public static final InterfaceC3809d j(InterfaceC3809d interfaceC3809d) {
        Intrinsics.checkNotNullParameter(interfaceC3809d, "<this>");
        if (!H.j.contains(interfaceC3809d.getName()) && !AbstractC4458g.f37576d.contains(Pa.e.k(interfaceC3809d).getName())) {
            return null;
        }
        if ((interfaceC3809d instanceof InterfaceC3800O) || (interfaceC3809d instanceof InterfaceC3799N)) {
            return Pa.e.b(interfaceC3809d, C4452a.f37549g);
        }
        if (interfaceC3809d instanceof C4054J) {
            return Pa.e.b(interfaceC3809d, C4452a.f37550h);
        }
        return null;
    }

    public static final InterfaceC3809d k(InterfaceC3809d interfaceC3809d) {
        Intrinsics.checkNotNullParameter(interfaceC3809d, "<this>");
        InterfaceC3809d interfaceC3809dJ = j(interfaceC3809d);
        if (interfaceC3809dJ != null) {
            return interfaceC3809dJ;
        }
        int i7 = AbstractC4457f.f37572l;
        Ia.f name = interfaceC3809d.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (AbstractC4457f.b(name)) {
            return Pa.e.b(interfaceC3809d, C4452a.f37551i);
        }
        return null;
    }

    public static final int l(int i7, int i9, int i10) {
        if (i10 > 0) {
            if (i7 >= i9) {
                return i9;
            }
            int i11 = i9 % i10;
            if (i11 < 0) {
                i11 += i10;
            }
            int i12 = i7 % i10;
            if (i12 < 0) {
                i12 += i10;
            }
            int i13 = (i11 - i12) % i10;
            if (i13 < 0) {
                i13 += i10;
            }
            return i9 - i13;
        }
        if (i10 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i7 <= i9) {
            return i9;
        }
        int i14 = -i10;
        int i15 = i7 % i14;
        if (i15 < 0) {
            i15 += i14;
        }
        int i16 = i9 % i14;
        if (i16 < 0) {
            i16 += i14;
        }
        int i17 = (i15 - i16) % i14;
        if (i17 < 0) {
            i17 += i14;
        }
        return i9 + i17;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0172, code lost:
    
        if (r2 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0179, code lost:
    
        return !ha.i.z(r14);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m(ka.InterfaceC3811f r14, ka.InterfaceC3809d r15) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.d.m(ka.f, ka.d):boolean");
    }

    public static void n(Context context, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("ARG_PARAM_SCROLL_BOTTOM", Boolean.valueOf(z3))}, 1);
        Intent intent = new Intent(context, (Class<?>) RewardActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        if (!(context instanceof Activity)) {
            com.bumptech.glide.d.f0(intent);
        }
        context.startActivity(intent);
    }

    public static String o(X509Certificate certificate) {
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        if (certificate == null) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        StringBuilder sb2 = new StringBuilder("sha256/");
        Intrinsics.checkNotNullParameter(certificate, "<this>");
        C3340k c3340k = C3340k.f31224d;
        byte[] encoded = certificate.getPublicKey().getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "publicKey.encoded");
        sb2.append(C4350b.v(encoded).c("SHA-256").a());
        return sb2.toString();
    }

    public static final String p(Reader reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "<this>");
        StringWriter out = new StringWriter();
        Intrinsics.checkNotNullParameter(reader, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        char[] cArr = new char[8192];
        int i7 = reader.read(cArr);
        while (i7 >= 0) {
            out.write(cArr, 0, i7);
            i7 = reader.read(cArr);
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final Object q(Set set, Enum r22, Enum r32, Enum r42, boolean z3) {
        Set setG1;
        if (!z3) {
            if (r42 != null && (setG1 = t.g1(K9.K.F(set, r42))) != null) {
                set = setG1;
            }
            return t.U0(set);
        }
        Enum r12 = set.contains(r22) ? r22 : set.contains(r32) ? r32 : null;
        if (Intrinsics.areEqual(r12, r22) && Intrinsics.areEqual(r42, r32)) {
            return null;
        }
        return r42 == null ? r12 : r42;
    }

    public static final Collection r(Collection collection, W9.l descriptorByHandle) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        jb.j jVar = new jb.j();
        while (!linkedList.isEmpty()) {
            Object objC0 = t.C0(linkedList);
            jb.j jVar2 = new jb.j();
            ArrayList arrayListG = La.n.g(objC0, linkedList, descriptorByHandle, new Aa.b(jVar2, 6));
            Intrinsics.checkNotNullExpressionValue(arrayListG, "extractMembersOverridableInBothWays(...)");
            if (arrayListG.size() == 1 && jVar2.isEmpty()) {
                Object objS0 = t.S0(arrayListG);
                Intrinsics.checkNotNullExpressionValue(objS0, "single(...)");
                jVar.add(objS0);
            } else {
                Object objS = La.n.s(arrayListG, descriptorByHandle);
                InterfaceC3807b interfaceC3807b = (InterfaceC3807b) descriptorByHandle.invoke(objS);
                for (Object obj : arrayListG) {
                    Intrinsics.checkNotNull(obj);
                    if (!La.n.k(interfaceC3807b, (InterfaceC3807b) descriptorByHandle.invoke(obj))) {
                        jVar2.add(obj);
                    }
                }
                if (!jVar2.isEmpty()) {
                    jVar.addAll(jVar2);
                }
                jVar.add(objS);
            }
        }
        return jVar;
    }

    public static final void s(View view, F1.g gVar) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, gVar);
    }

    public static void t(HashMap map) {
        SharedPreferences sharedPreferences = v.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        Object obj = map.get("dataset_id");
        Object obj2 = map.get("endpoint");
        Object obj3 = map.get(TextureRenderKeys.KEY_IS_BMF_VQSCORE_ACCESS_KEY);
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("dataset_id", obj.toString());
        editorEdit.putString("endpoint", obj2.toString());
        editorEdit.putString(TextureRenderKeys.KEY_IS_BMF_VQSCORE_ACCESS_KEY, obj3.toString());
        editorEdit.apply();
        B8.c cVar = E.f19623c;
        B8.c.p(com.facebook.H.f19426d, "I4.d".toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }

    public static final void u(Object obj) {
        if (obj instanceof J9.k) {
            throw ((J9.k) obj).f4473a;
        }
    }
}
