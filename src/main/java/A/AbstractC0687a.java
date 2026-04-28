package a;

import A0.s;
import Db.d;
import E3.g;
import Fb.AbstractC0478b;
import Fb.C0477a;
import Fb.f;
import Fb.h;
import Fb.p;
import Gb.m;
import I2.b;
import Ia.c;
import K9.q;
import K9.r;
import Sa.o;
import W9.l;
import Z5.e;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.G;
import Za.K;
import Za.P;
import Za.f0;
import android.app.UiModeManager;
import android.os.Build;
import android.util.Log;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.N;
import ba.C0987D;
import ba.EnumC0988E;
import ba.InterfaceC1000e;
import ca.AbstractC1082a;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.example.shortsky.ad.model.AdInfoModel;
import com.formal.shortsky.R;
import ea.InterfaceC3380B;
import ea.r0;
import i.C3650d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ka.InterfaceC3793H;
import ka.InterfaceC3796K;
import ka.InterfaceC3814i;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import l3.C3841a;
import n7.C4041c;
import o3.DialogInterfaceOnClickListenerC4107e;
import t.AbstractC4428f;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: a.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0687a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static UiModeManager f9041a;

    public static p a(l builderAction) {
        C0477a json = AbstractC0478b.f3080d;
        Intrinsics.checkNotNullParameter(json, "from");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        Intrinsics.checkNotNullParameter(json, "json");
        f fVar = new f();
        h hVar = json.f3081a;
        fVar.f3090a = hVar.f3101a;
        fVar.f3091b = hVar.f3106f;
        fVar.f3092c = hVar.f3102b;
        fVar.f3093d = hVar.f3103c;
        fVar.f3094e = hVar.f3104d;
        boolean z3 = hVar.f3105e;
        fVar.f3095f = z3;
        String str = hVar.f3107g;
        fVar.f3096g = str;
        fVar.f3097h = hVar.f3108h;
        boolean z7 = hVar.f3109i;
        fVar.f3098i = z7;
        String str2 = hVar.j;
        fVar.j = str2;
        fVar.k = hVar.k;
        fVar.f3099l = hVar.f3110l;
        fVar.f3100m = json.f3082b;
        builderAction.invoke(fVar);
        if (z7 && !Intrinsics.areEqual(str2, "type")) {
            throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
        }
        if (z3) {
            if (!Intrinsics.areEqual(str, "    ")) {
                for (int i7 = 0; i7 < str.length(); i7++) {
                    char cCharAt = str.charAt(i7);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!Intrinsics.areEqual(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        boolean z10 = fVar.f3090a;
        boolean z11 = fVar.f3092c;
        boolean z12 = fVar.f3094e;
        boolean z13 = fVar.f3091b;
        boolean z14 = fVar.k;
        boolean z15 = fVar.f3099l;
        boolean z16 = fVar.f3093d;
        boolean z17 = fVar.f3095f;
        String str3 = fVar.f3096g;
        boolean z18 = fVar.f3097h;
        boolean z19 = fVar.f3098i;
        String discriminator = fVar.j;
        h configuration = new h(z10, z11, z16, z12, z17, z13, str3, z18, z19, discriminator, z14, z15);
        e module = fVar.f3100m;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(module, "module");
        p pVar = new p(configuration, module);
        if (!Intrinsics.areEqual(module, Hb.a.f3866a)) {
            Intrinsics.checkNotNullParameter(discriminator, "discriminator");
            m collector = new m();
            module.getClass();
            Intrinsics.checkNotNullParameter(collector, "collector");
        }
        return pVar;
    }

    public static void b(String str, Exception exc) {
        Log.e("OMIDLIB", str, exc);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(qb.x r4, W9.a r5, P9.c r6) {
        /*
            boolean r0 = r6 instanceof qb.v
            if (r0 == 0) goto L13
            r0 = r6
            qb.v r0 = (qb.v) r0
            int r1 = r0.f36521c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36521c = r1
            goto L18
        L13:
            qb.v r0 = new qb.v
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f36520b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f36521c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            W9.a r5 = r0.f36519a
            I4.d.u(r6)     // Catch: java.lang.Throwable -> L29
            goto L6b
        L29:
            r4 = move-exception
            goto L71
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            I4.d.u(r6)
            N9.i r6 = r0.getContext()
            ob.g0 r2 = ob.C4148g0.f35625a
            N9.g r6 = r6.get(r2)
            if (r6 != r4) goto L75
            r0.f36519a = r5     // Catch: java.lang.Throwable -> L29
            r0.f36521c = r3     // Catch: java.lang.Throwable -> L29
            ob.k r6 = new ob.k     // Catch: java.lang.Throwable -> L29
            N9.d r2 = fc.a.t(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r2)     // Catch: java.lang.Throwable -> L29
            r6.s()     // Catch: java.lang.Throwable -> L29
            E4.f r2 = new E4.f     // Catch: java.lang.Throwable -> L29
            r3 = 2
            r2.<init>(r6, r3)     // Catch: java.lang.Throwable -> L29
            qb.w r4 = (qb.w) r4     // Catch: java.lang.Throwable -> L29
            r4.d0(r2)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.r()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L68
            java.lang.String r6 = "frame"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r6)     // Catch: java.lang.Throwable -> L29
        L68:
            if (r4 != r1) goto L6b
            return r1
        L6b:
            r5.invoke()
            J9.A r4 = J9.A.f4453a
            return r4
        L71:
            r5.invoke()
            throw r4
        L75:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC0687a.c(qb.x, W9.a, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.work.e d(byte[] r7) throws java.lang.Throwable {
        /*
            androidx.work.e r0 = new androidx.work.e
            r0.<init>()
            if (r7 != 0) goto L8
            return r0
        L8:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r7)
            r7 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4b
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4b
            int r7 = r2.readInt()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
        L17:
            if (r7 <= 0) goto L36
            java.lang.String r3 = r2.readUTF()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            boolean r4 = r2.readBoolean()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            androidx.work.d r5 = new androidx.work.d     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            r5.<init>(r3, r4)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            java.util.HashSet r3 = r0.f10376a     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            r3.add(r5)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            int r7 = r7 + (-1)
            goto L17
        L32:
            r7 = move-exception
            goto L60
        L34:
            r7 = move-exception
            goto L4f
        L36:
            r2.close()     // Catch: java.io.IOException -> L3a
            goto L3e
        L3a:
            r7 = move-exception
            r7.printStackTrace()
        L3e:
            r1.close()     // Catch: java.io.IOException -> L42
            goto L5f
        L42:
            r7 = move-exception
            r7.printStackTrace()
            goto L5f
        L47:
            r0 = move-exception
            r2 = r7
            r7 = r0
            goto L60
        L4b:
            r2 = move-exception
            r6 = r2
            r2 = r7
            r7 = r6
        L4f:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L5c
            r2.close()     // Catch: java.io.IOException -> L58
            goto L5c
        L58:
            r7 = move-exception
            r7.printStackTrace()
        L5c:
            r1.close()     // Catch: java.io.IOException -> L42
        L5f:
            return r0
        L60:
            if (r2 == 0) goto L6a
            r2.close()     // Catch: java.io.IOException -> L66
            goto L6a
        L66:
            r0 = move-exception
            r0.printStackTrace()
        L6a:
            r1.close()     // Catch: java.io.IOException -> L6e
            goto L72
        L6e:
            r0 = move-exception
            r0.printStackTrace()
        L72:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC0687a.d(byte[]):androidx.work.e");
    }

    public static final void e(InterfaceC3793H interfaceC3793H, c fqName, ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(interfaceC3793H, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        if (interfaceC3793H instanceof InterfaceC3796K) {
            ((InterfaceC3796K) interfaceC3793H).b(fqName, packageFragments);
        } else {
            packageFragments.addAll(interfaceC3793H.a(fqName));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (I4.d.b(r9, r1, kotlin.jvm.internal.Intrinsics.areEqual(r7, r2) ? r0.getWidth() : u2.g.e(r7.f36173a, r8), kotlin.jvm.internal.Intrinsics.areEqual(r7, r2) ? r0.getHeight() : u2.g.e(r7.f36174b, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap f(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, q2.C4249f r7, int r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC0687a.f(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, q2.f, int, boolean):android.graphics.Bitmap");
    }

    public static final r0 g(InterfaceC1000e interfaceC1000e, List arguments, boolean z3, List annotations) {
        InterfaceC3814i descriptor;
        K k;
        G g10;
        Intrinsics.checkNotNullParameter(interfaceC1000e, "<this>");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        InterfaceC3380B interfaceC3380B = interfaceC1000e instanceof InterfaceC3380B ? (InterfaceC3380B) interfaceC1000e : null;
        if (interfaceC3380B == null || (descriptor = interfaceC3380B.getDescriptor()) == null) {
            throw new V9.a("Cannot create type for an unsupported classifier: " + interfaceC1000e + " (" + interfaceC1000e.getClass() + ')');
        }
        P pL = descriptor.l();
        Intrinsics.checkNotNullExpressionValue(pL, "getTypeConstructor(...)");
        List parameters = pL.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (parameters.size() != arguments.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
        }
        if (annotations.isEmpty()) {
            K.f8938b.getClass();
            k = K.f8939c;
        } else {
            K.f8938b.getClass();
            k = K.f8939c;
        }
        List parameters2 = pL.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
        List list = arguments;
        ArrayList arrayList = new ArrayList(q.k0(list, 10));
        int i7 = 0;
        for (Object obj : list) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                K9.p.j0();
                throw null;
            }
            C0987D c0987d = (C0987D) obj;
            r0 r0Var = (r0) c0987d.f11828b;
            AbstractC0685y abstractC0685y = r0Var != null ? r0Var.f31604a : null;
            EnumC0988E enumC0988E = c0987d.f11827a;
            int i10 = enumC0988E == null ? -1 : AbstractC1082a.f12224a[enumC0988E.ordinal()];
            if (i10 == -1) {
                Object obj2 = parameters2.get(i7);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                g10 = new G((W) obj2);
            } else if (i10 == 1) {
                f0 f0Var = f0.f8984c;
                Intrinsics.checkNotNull(abstractC0685y);
                g10 = new G(abstractC0685y, f0Var);
            } else if (i10 == 2) {
                f0 f0Var2 = f0.f8985d;
                Intrinsics.checkNotNull(abstractC0685y);
                g10 = new G(abstractC0685y, f0Var2);
            } else {
                if (i10 != 3) {
                    throw new A0.f();
                }
                f0 f0Var3 = f0.f8986e;
                Intrinsics.checkNotNull(abstractC0685y);
                g10 = new G(abstractC0685y, f0Var3);
            }
            arrayList.add(g10);
            i7 = i9;
        }
        return new r0(AbstractC0664c.v(k, pL, arrayList, z3), null);
    }

    public static void h(d dVar, Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (serializer.getDescriptor().b()) {
            dVar.v(serializer, obj);
        } else if (obj == null) {
            dVar.s();
        } else {
            dVar.v(serializer, obj);
        }
    }

    public static final HashSet i(Iterable iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setE = ((o) it.next()).e();
            if (setE == null) {
                return null;
            }
            r.o0(setE, hashSet);
        }
        return hashSet;
    }

    public static int m(int i7) {
        if (i7 == 0) {
            return 1;
        }
        if (i7 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC4549a.e(i7, "Could not convert ", " to BackoffPolicy"));
    }

    public static int n(int i7) {
        if (i7 == 0) {
            return 1;
        }
        if (i7 == 1) {
            return 2;
        }
        if (i7 == 2) {
            return 3;
        }
        if (i7 == 3) {
            return 4;
        }
        if (i7 == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT < 30 || i7 != 5) {
            throw new IllegalArgumentException(AbstractC4549a.e(i7, "Could not convert ", " to NetworkType"));
        }
        return 6;
    }

    public static int o(int i7) {
        if (i7 == 0) {
            return 1;
        }
        if (i7 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC4549a.e(i7, "Could not convert ", " to OutOfQuotaPolicy"));
    }

    public static int p(int i7) {
        if (i7 == 0) {
            return 1;
        }
        if (i7 == 1) {
            return 2;
        }
        if (i7 == 2) {
            return 3;
        }
        if (i7 == 3) {
            return 4;
        }
        if (i7 == 4) {
            return 5;
        }
        if (i7 == 5) {
            return 6;
        }
        throw new IllegalArgumentException(AbstractC4549a.e(i7, "Could not convert ", " to State"));
    }

    public static final boolean q(InterfaceC3793H interfaceC3793H, c fqName) {
        Intrinsics.checkNotNullParameter(interfaceC3793H, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return interfaceC3793H instanceof InterfaceC3796K ? ((InterfaceC3796K) interfaceC3793H).c(fqName) : t(interfaceC3793H, fqName).isEmpty();
    }

    public static void s(N n10, FrameLayout frameLayout, int i7, C4041c c4041c) {
        g gVar = g.f2131a;
        List listA = g.a("list_native");
        List list = listA;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (i7 < 0 || i7 >= list.size()) {
            c4041c.q(null, "no ad");
            return;
        }
        AdInfoModel adInfoModel = (AdInfoModel) listA.get(i7);
        adInfoModel.setTypeInt(3);
        String plat = adInfoModel.getPlat();
        adInfoModel.setLayoutId(Intrinsics.areEqual(plat, "Max") ? Intrinsics.areEqual(adInfoModel.getPosition(), "list_native") ? R.layout.ad_layout_zj_max_native : R.layout.ad_layout_mine_max_native : Intrinsics.areEqual(plat, "GoogleAdMob") ? Intrinsics.areEqual(adInfoModel.getPosition(), "list_native") ? R.layout.ad_layout_zj_google_native : R.layout.ad_layout_mine_google_native : 0);
        if (adInfoModel.getLayoutId() == 0) {
            s(n10, frameLayout, i7 + 1, c4041c);
            return;
        }
        adInfoModel.setDestroyKey("list_native");
        b bVarJ = com.bumptech.glide.e.j(n10, adInfoModel);
        if (bVarJ == null) {
            s(n10, frameLayout, i7 + 1, c4041c);
        } else {
            bVarJ.i(frameLayout, new s(i7, c4041c, n10, frameLayout));
        }
    }

    public static final ArrayList t(InterfaceC3793H interfaceC3793H, c fqName) {
        Intrinsics.checkNotNullParameter(interfaceC3793H, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        e(interfaceC3793H, fqName, arrayList);
        return arrayList;
    }

    public static final void u(EditText view, String key) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        view.setHint(com.example.shortsky.common.language.e.a(key));
    }

    public static final void v(MainActivity mainActivity, C3841a dialogData, W9.a aVar) {
        Intrinsics.checkNotNullParameter(mainActivity, "<this>");
        Intrinsics.checkNotNullParameter(dialogData, "dialogData");
        O5.b bVar = new O5.b(mainActivity);
        C3650d c3650d = (C3650d) bVar.f53c;
        c3650d.f33007d = dialogData.f34120a;
        c3650d.f33009f = dialogData.f34121b;
        com.facebook.login.h hVar = new com.facebook.login.h(aVar, 2);
        c3650d.f33010g = dialogData.f34122c;
        c3650d.f33011h = hVar;
        DialogInterfaceOnClickListenerC4107e dialogInterfaceOnClickListenerC4107e = new DialogInterfaceOnClickListenerC4107e();
        c3650d.f33012i = dialogData.f34123d;
        c3650d.j = dialogInterfaceOnClickListenerC4107e;
        bVar.i().show();
    }

    public static int w(int i7) {
        int iD = AbstractC4428f.d(i7);
        if (iD == 0) {
            return 0;
        }
        int i9 = 1;
        if (iD != 1) {
            i9 = 2;
            if (iD != 2) {
                i9 = 3;
                if (iD != 3) {
                    i9 = 4;
                    if (iD != 4) {
                        if (iD == 5) {
                            return 5;
                        }
                        throw new IllegalArgumentException("Could not convert " + Z1.a.C(i7) + " to int");
                    }
                }
            }
        }
        return i9;
    }

    public abstract Method j(Class cls, Field field);

    public abstract Constructor k(Class cls);

    public abstract String[] l(Class cls);

    public abstract boolean r(Class cls);
}
