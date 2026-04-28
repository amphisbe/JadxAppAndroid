package com.bumptech.glide;

import Ba.q;
import C1.C0357c;
import C1.v;
import Da.G;
import Ja.C0500g;
import Ja.C0506m;
import K9.AbstractC0528l;
import M4.l;
import Na.n;
import Za.AbstractC0664c;
import Za.AbstractC0680t;
import Za.AbstractC0685y;
import Za.B;
import Za.C0667f;
import Za.C0677p;
import Za.C0684x;
import Za.E;
import Za.P;
import Za.S;
import Za.U;
import Za.c0;
import Za.e0;
import Za.f0;
import ab.C0711a;
import ab.C0718h;
import ab.C0719i;
import ab.InterfaceC0712b;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import androidx.fragment.app.Fragment;
import ba.InterfaceC0999d;
import com.adjust.sdk.Constants;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.ad.model.AdInfoModel;
import com.hjq.toast.Toaster;
import com.ss.ttm.player.C;
import db.EnumC3327b;
import db.InterfaceC3328c;
import db.InterfaceC3329d;
import ea.C3383b;
import ha.o;
import java.io.File;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.ListIterator;
import ka.C3828w;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3792G;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.W;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import la.C3862i;
import la.InterfaceC3861h;
import m.AbstractC3879d;
import mb.u;
import na.AbstractC4046B;
import qa.AbstractC4285c;
import s.C4396h;
import s.C4398j;
import s.C4399k;
import sa.C4418b;
import sa.InterfaceC4417a;
import w1.AbstractC4549a;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f16571b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16572a = 3;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class A(InterfaceC0999d interfaceC0999d) {
        Intrinsics.checkNotNullParameter(interfaceC0999d, "<this>");
        Class<?> jClass = ((ClassBasedDeclarationContainer) interfaceC0999d).getJClass();
        if (jClass.isPrimitive()) {
            Intrinsics.checkNotNull(jClass, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
            return jClass;
        }
        String name = jClass.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final void A0(Intent intent, J9.j... pairs) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        intent.putExtras(o((J9.j[]) Arrays.copyOf(pairs, pairs.length)));
    }

    public static final InterfaceC0999d B(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return Reflection.getOrCreateKotlinClass(cls);
    }

    public static final void B0(Fragment fragment, J9.j... params) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        fragment.setArguments(o((J9.j[]) Arrays.copyOf(params, params.length)));
    }

    public static W C(db.g receiver, int i7) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            Object obj = ((P) receiver).getParameters().get(i7);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return (W) obj;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static B C0(db.e receiver, boolean z3) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof B) {
            return ((B) receiver).u0(z3);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static final q D(G proto, Fa.f nameResolver, Fa.g typeTable, boolean z3, boolean z7, boolean z10) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        C0506m propertySignature = Ga.k.f3393d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        Ga.e eVar = (Ga.e) l.o(proto, propertySignature);
        if (eVar == null) {
            return null;
        }
        if (z3) {
            C0500g c0500g = Ha.h.f3865a;
            Ha.d dVarB = Ha.h.b(proto, nameResolver, typeTable, z10);
            if (dVarB == null) {
                return null;
            }
            return com.facebook.appevents.i.g(dVarB);
        }
        if (!z7 || (eVar.f3347b & 2) != 2) {
            return null;
        }
        Ga.c signature = eVar.f3349d;
        Intrinsics.checkNotNullExpressionValue(signature, "getSyntheticMethod(...)");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(signature, "signature");
        String name = nameResolver.getString(signature.f3336c);
        String desc = nameResolver.getString(signature.f3337d);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new q(AbstractC3879d.m(name, desc));
    }

    public static InterfaceC3329d D0(InterfaceC0712b interfaceC0712b, InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof db.e) {
            return interfaceC0712b.E((db.e) receiver, true);
        }
        if (!(receiver instanceof AbstractC0680t)) {
            throw new IllegalStateException("sealed");
        }
        AbstractC0680t abstractC0680t = (AbstractC0680t) receiver;
        return interfaceC0712b.k(interfaceC0712b.E(interfaceC0712b.G(abstractC0680t), true), interfaceC0712b.E(interfaceC0712b.h0(abstractC0680t), true));
    }

    public static e0 F(U receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof U) {
            return receiver.b().t0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static W G(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            InterfaceC3814i interfaceC3814iD = ((P) receiver).d();
            if (interfaceC3814iD instanceof W) {
                return (W) interfaceC3814iD;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static db.h H(U receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof U) {
            f0 f0VarA = receiver.a();
            Intrinsics.checkNotNullExpressionValue(f0VarA, "getProjectionKind(...)");
            return l.e(f0VarA);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static db.h I(W receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver != null) {
            f0 variance = receiver.getVariance();
            Intrinsics.checkNotNullExpressionValue(variance, "getVariance(...)");
            return l.e(variance);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean J(AbstractC0685y receiver, Ia.c fqName) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (receiver != null) {
            return receiver.getAnnotations().f(fqName);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean K(W receiver, db.g gVar) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (gVar == null ? true : gVar instanceof P) {
            return e.v(receiver, (P) gVar, 4);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean L(db.e a3, db.e b8) {
        Intrinsics.checkNotNullParameter(a3, "a");
        Intrinsics.checkNotNullParameter(b8, "b");
        if (!(a3 instanceof B)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a3 + ", " + Reflection.getOrCreateKotlinClass(a3.getClass())).toString());
        }
        if (b8 instanceof B) {
            return ((B) a3).b0() == ((B) b8).b0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b8 + ", " + Reflection.getOrCreateKotlinClass(b8.getClass())).toString());
    }

    public static boolean M(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            return ha.i.G((P) receiver, o.f32887a);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean N(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            return ((P) receiver).d() instanceof InterfaceC3811f;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean O(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (!(receiver instanceof P)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
        }
        InterfaceC3814i interfaceC3814iD = ((P) receiver).d();
        InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
        if (interfaceC3811f == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(interfaceC3811f, "<this>");
        return (interfaceC3811f.h() != EnumC3786A.f33962b || interfaceC3811f.getKind() == EnumC3812g.f34004c || interfaceC3811f.getKind() == EnumC3812g.f34005d || interfaceC3811f.getKind() == EnumC3812g.f34006e) ? false : true;
    }

    public static boolean P(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            return ((P) receiver).f();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean Q(InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0685y) {
            return AbstractC0664c.k((AbstractC0685y) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean R(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            InterfaceC3814i interfaceC3814iD = ((P) receiver).d();
            InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
            return (interfaceC3811f != null ? interfaceC3811f.I() : null) instanceof C3828w;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean S(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            return receiver instanceof n;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean T(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            return receiver instanceof C0684x;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean U(db.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof B) {
            return ((B) receiver).m0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean V(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            return ha.i.G((P) receiver, o.f32889b);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean W(InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0685y) {
            return c0.e((AbstractC0685y) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean X(db.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0685y) {
            return ha.i.F((AbstractC0685y) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean Y(InterfaceC3328c receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof C0718h) {
            return ((C0718h) receiver).f9145g;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static boolean Z(U receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof U) {
            return receiver.c();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static final String a(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        sb2.append(AbstractC0528l.z0(parameterTypes, "", "(", ")", C3383b.f31532m, 24));
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        sb2.append(AbstractC4285c.b(returnType));
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a0(db.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (!(receiver instanceof B)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
        }
        AbstractC0685y abstractC0685y = (AbstractC0685y) receiver;
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        if (abstractC0685y instanceof C0677p) {
            B b8 = ((C0677p) abstractC0685y).f9006b;
        }
    }

    public static boolean b(db.g c12, db.g c22) {
        Intrinsics.checkNotNullParameter(c12, "c1");
        Intrinsics.checkNotNullParameter(c22, "c2");
        if (!(c12 instanceof P)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c12 + ", " + Reflection.getOrCreateKotlinClass(c12.getClass())).toString());
        }
        if (c22 instanceof P) {
            return Intrinsics.areEqual(c12, c22);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c22 + ", " + Reflection.getOrCreateKotlinClass(c22.getClass())).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b0(db.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (!(receiver instanceof B)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
        }
        AbstractC0685y abstractC0685y = (AbstractC0685y) receiver;
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        if (abstractC0685y instanceof C0677p) {
            B b8 = ((C0677p) abstractC0685y).f9006b;
        }
    }

    public static int c(InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0685y) {
            return ((AbstractC0685y) receiver).b0().size();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static B c0(AbstractC0680t receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0680t) {
            return receiver.f9011b;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static db.f d(db.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof B) {
            return (db.f) receiver;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static e0 d0(InterfaceC3328c receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof C0718h) {
            return ((C0718h) receiver).f9142d;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static InterfaceC3328c e(InterfaceC0712b interfaceC0712b, db.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof B) {
            if (receiver instanceof E) {
                return interfaceC0712b.f(((E) receiver).f8928b);
            }
            if (receiver instanceof C0718h) {
                return (C0718h) receiver;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static e0 e0(InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof e0) {
            return AbstractC0664c.n((e0) receiver, false);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static C0677p f(db.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof B) {
            if (receiver instanceof C0677p) {
                return (C0677p) receiver;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static final void f0(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        intent.addFlags(C.ENCODING_PCM_MU_LAW);
    }

    public static void g(AbstractC0680t receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
    }

    public static void g0(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
    }

    public static AbstractC0680t h(InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0685y) {
            e0 e0VarT0 = ((AbstractC0685y) receiver).t0();
            if (e0VarT0 instanceof AbstractC0680t) {
                return (AbstractC0680t) e0VarT0;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static void h0(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
    }

    public static C4398j i(ob.G this_asListenableFuture) {
        Intrinsics.checkNotNullParameter(this_asListenableFuture, "<this>");
        C4396h completer = new C4396h();
        completer.f37191c = new C4399k();
        C4398j c4398j = new C4398j(completer);
        completer.f37190b = c4398j;
        completer.f37189a = AbstractC4549a.class;
        try {
            Intrinsics.checkNotNullParameter(this_asListenableFuture, "$this_asListenableFuture");
            Intrinsics.checkNotNullParameter(completer, "completer");
            this_asListenableFuture.k(new C0357c(3, completer, this_asListenableFuture));
            completer.f37189a = "Deferred.asListenableFuture";
        } catch (Exception e2) {
            c4398j.f37195b.j(e2);
        }
        Intrinsics.checkNotNullExpressionValue(c4398j, "getFuture { completer ->…        }\n    }\n    tag\n}");
        return c4398j;
    }

    public static void i0(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
    }

    public static B j(InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0685y) {
            e0 e0VarT0 = ((AbstractC0685y) receiver).t0();
            if (e0VarT0 instanceof B) {
                return (B) e0VarT0;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static void j0(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
    }

    public static void k0(AdInfoModel adInfoModel, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (adInfoModel == null || adInfoModel.getTypeInt() != 3) {
            Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("no_network"));
        }
    }

    public static Za.G l(InterfaceC3329d receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0685y) {
            return e.c((AbstractC0685y) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static void m(String str) {
        try {
            f16571b = ((Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null)).getApplicationContext();
        } catch (Exception unused) {
        }
        Context context = f16571b;
        if (!TextUtils.isEmpty(str)) {
            try {
                System.loadLibrary(str);
                return;
            } catch (Throwable th) {
                StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("loadLibrary ", str, " fail! Error: ");
                sbK.append(th.getMessage());
                Log.i("a", sbK.toString());
            }
        }
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                System.load((context.getApplicationInfo().dataDir + "/lib") + File.separator + "lib" + str + ".so");
                return;
            } catch (Throwable th2) {
                Log.i("a", "load  fail! Error: " + th2.getMessage());
            }
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            a2.f fVar = new a2.f(9);
            if (str.length() == 0) {
                throw new IllegalArgumentException("Given library is either null or empty");
            }
            a2.f.d("Beginning load of %s...", str);
            fVar.l(context, str);
        } catch (Throwable unused2) {
        }
    }

    public static void m0(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
    }

    public static final void n(StateLayout view, P3.g gVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        P3.f fVar = gVar != null ? gVar.f6318a : null;
        int i7 = fVar == null ? -1 : Q3.c.f6684a[fVar.ordinal()];
        if (i7 == 1) {
            StateLayout.j(view, gVar.f6319b, false, false, 6);
            return;
        }
        if (i7 == 2) {
            StateLayout.g(view);
        } else if (i7 == 3) {
            view.k(D3.f.f1415b, gVar.f6319b);
        } else {
            if (i7 != 4) {
                return;
            }
            view.k(D3.f.f1416c, gVar.f6319b);
        }
    }

    public static void n0(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
    }

    public static final Bundle o(J9.j... jVarArr) {
        Bundle bundle = new Bundle(jVarArr.length);
        for (J9.j jVar : jVarArr) {
            String str = (String) jVar.f4471a;
            Object obj = jVar.f4472b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException(AbstractC4549a.i("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, "\""));
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException(AbstractC4549a.i("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, "\""));
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static B o0(C0677p receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof C0677p) {
            return receiver.f9006b;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static Za.B p(db.e r20) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.p(db.e):Za.B");
    }

    public static int p0(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            return ((P) receiver).getParameters().size();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static EnumC3327b q(InterfaceC3328c receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof C0718h) {
            return ((C0718h) receiver).f9140b;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static Collection q0(InterfaceC0712b interfaceC0712b, db.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        P pB = interfaceC0712b.b(receiver);
        if (pB instanceof n) {
            return ((n) pB).f5985a;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static final InterfaceC3861h r(InterfaceC3861h first, InterfaceC3861h second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return first.isEmpty() ? second : second.isEmpty() ? first : new C3862i(new InterfaceC3861h[]{first, second});
    }

    public static U r0(Ma.b receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof C0719i) {
            return ((C0719i) receiver).f9146a;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static e0 s(InterfaceC0712b interfaceC0712b, db.e lowerBound, db.e upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        if (!(lowerBound instanceof B)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + interfaceC0712b + ", " + Reflection.getOrCreateKotlinClass(interfaceC0712b.getClass())).toString());
        }
        if (upperBound instanceof B) {
            return AbstractC0664c.f((B) lowerBound, (B) upperBound);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + interfaceC0712b + ", " + Reflection.getOrCreateKotlinClass(interfaceC0712b.getClass())).toString());
    }

    public static final Cursor s0(v db2, G1.f sqLiteQuery) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(sqLiteQuery, "sqLiteQuery");
        return db2.m(sqLiteQuery, null);
    }

    public static int t(Context context, double d9) {
        return (int) ((d9 * ((double) context.getResources().getDisplayMetrics().density)) + 0.5d);
    }

    public static final void t0(C4418b c4418b, InterfaceC4417a from, InterfaceC3811f scopeOwner, Ia.f name) {
        Intrinsics.checkNotNullParameter(c4418b, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(scopeOwner, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        if (c4418b == C4418b.f37286a) {
            return;
        }
        from.getClass();
    }

    public static final void u(H1.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        L9.c cVarO = Yb.l.O();
        Cursor cursorQ = db2.q("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        try {
            Cursor cursor = cursorQ;
            while (cursor.moveToNext()) {
                cVarO.add(cursor.getString(0));
            }
            u0.e(cursorQ, null);
            ListIterator listIterator = Yb.l.I(cVarO).listIterator(0);
            while (true) {
                L9.a aVar = (L9.a) listIterator;
                if (!aVar.hasNext()) {
                    return;
                }
                String triggerName = (String) aVar.next();
                Intrinsics.checkNotNullExpressionValue(triggerName, "triggerName");
                if (u.g0(triggerName, "room_fts_content_sync_", false)) {
                    db2.l("DROP TRIGGER IF EXISTS ".concat(triggerName));
                }
            }
        } finally {
        }
    }

    public static final void u0(C4418b c4418b, InterfaceC4417a from, InterfaceC3792G scopeOwner, Ia.f name) {
        Intrinsics.checkNotNullParameter(c4418b, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(scopeOwner, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        String packageFqName = ((AbstractC4046B) scopeOwner).f35045e.b();
        Intrinsics.checkNotNullExpressionValue(packageFqName, "asString(...)");
        String name2 = name.b();
        Intrinsics.checkNotNullExpressionValue(name2, "asString(...)");
        Intrinsics.checkNotNullParameter(c4418b, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name2, "name");
        if (c4418b == C4418b.f37286a) {
            return;
        }
        from.getClass();
    }

    public static final InterfaceC0999d v(Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "<this>");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        Intrinsics.checkNotNullExpressionValue(clsAnnotationType, "annotationType(...)");
        InterfaceC0999d interfaceC0999dB = B(clsAnnotationType);
        Intrinsics.checkNotNull(interfaceC0999dB, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return interfaceC0999dB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0711a v0(InterfaceC0712b interfaceC0712b, db.e type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof B) {
            C0667f c0667f = S.f8956b;
            AbstractC0685y kotlinType = (AbstractC0685y) type;
            Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
            return new C0711a(interfaceC0712b, c0667f.e(kotlinType.h0(), kotlinType.b0()).c());
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + Reflection.getOrCreateKotlinClass(type.getClass())).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0015, B:8:0x001b, B:15:0x0039, B:17:0x003f, B:24:0x005e, B:23:0x005b, B:14:0x0036, B:11:0x0032, B:20:0x0057), top: B:39:0x0015, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String w(android.content.Context r5) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = com.facebook.appevents.k.a()
            if (r0 != 0) goto L7c
            java.lang.Object r0 = com.facebook.appevents.k.c()
            monitor-enter(r0)
            java.lang.String r1 = com.facebook.appevents.k.a()     // Catch: java.lang.Throwable -> L76
            if (r1 != 0) goto L78
            java.lang.String r1 = "com.facebook.sdk.appEventPreferences"
            r2 = 0
            android.content.SharedPreferences r1 = r5.getSharedPreferences(r1, r2)     // Catch: java.lang.Throwable -> L76
            java.lang.String r3 = "anonymousAppDeviceGUID"
            r4 = 0
            java.lang.String r1 = r1.getString(r3, r4)     // Catch: java.lang.Throwable -> L76
            java.lang.Class<com.facebook.appevents.k> r3 = com.facebook.appevents.k.class
            boolean r4 = Y4.a.b(r3)     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L32
            goto L39
        L32:
            com.facebook.appevents.k.f19524e = r1     // Catch: java.lang.Throwable -> L35
            goto L39
        L35:
            r1 = move-exception
            Y4.a.a(r3, r1)     // Catch: java.lang.Throwable -> L76
        L39:
            java.lang.String r1 = com.facebook.appevents.k.a()     // Catch: java.lang.Throwable -> L76
            if (r1 != 0) goto L78
            java.lang.String r1 = "XZ"
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L76
            java.lang.String r4 = "randomUUID()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)     // Catch: java.lang.Throwable -> L76
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r3)     // Catch: java.lang.Throwable -> L76
            java.lang.Class<com.facebook.appevents.k> r3 = com.facebook.appevents.k.class
            boolean r4 = Y4.a.b(r3)     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L57
            goto L5e
        L57:
            com.facebook.appevents.k.f19524e = r1     // Catch: java.lang.Throwable -> L5a
            goto L5e
        L5a:
            r1 = move-exception
            Y4.a.a(r3, r1)     // Catch: java.lang.Throwable -> L76
        L5e:
            java.lang.String r1 = "com.facebook.sdk.appEventPreferences"
            android.content.SharedPreferences r5 = r5.getSharedPreferences(r1, r2)     // Catch: java.lang.Throwable -> L76
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L76
            java.lang.String r1 = "anonymousAppDeviceGUID"
            java.lang.String r2 = com.facebook.appevents.k.a()     // Catch: java.lang.Throwable -> L76
            android.content.SharedPreferences$Editor r5 = r5.putString(r1, r2)     // Catch: java.lang.Throwable -> L76
            r5.apply()     // Catch: java.lang.Throwable -> L76
            goto L78
        L76:
            r5 = move-exception
            goto L7a
        L78:
            monitor-exit(r0)
            goto L7c
        L7a:
            monitor-exit(r0)
            throw r5
        L7c:
            java.lang.String r5 = com.facebook.appevents.k.a()
            if (r5 == 0) goto L83
            return r5
        L83:
            java.lang.String r5 = "Required value was null."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.w(android.content.Context):java.lang.String");
    }

    public static Collection w0(db.g receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof P) {
            Collection collectionE = ((P) receiver).e();
            Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
            return collectionE;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static U x(InterfaceC3329d receiver, int i7) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0685y) {
            return (U) ((AbstractC0685y) receiver).b0().get(i7);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static P x0(db.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof B) {
            return ((B) receiver).h0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public static final Class y(InterfaceC0999d interfaceC0999d) {
        Intrinsics.checkNotNullParameter(interfaceC0999d, "<this>");
        Class<?> jClass = ((ClassBasedDeclarationContainer) interfaceC0999d).getJClass();
        Intrinsics.checkNotNull(jClass, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return jClass;
    }

    public static C0719i y0(InterfaceC3328c receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof C0718h) {
            return ((C0718h) receiver).f9141c;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class z(InterfaceC0999d interfaceC0999d) {
        Intrinsics.checkNotNullParameter(interfaceC0999d, "<this>");
        Class<?> jClass = ((ClassBasedDeclarationContainer) interfaceC0999d).getJClass();
        if (!jClass.isPrimitive()) {
            Intrinsics.checkNotNull(jClass, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return jClass;
        }
        String name = jClass.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    jClass = Double.class;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    jClass = Integer.class;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    jClass = Byte.class;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    jClass = Character.class;
                }
                break;
            case 3327612:
                if (name.equals(Constants.LONG)) {
                    jClass = Long.class;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    jClass = Void.class;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    jClass = Boolean.class;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    jClass = Float.class;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    jClass = Short.class;
                }
                break;
        }
        Intrinsics.checkNotNull(jClass, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return jClass;
    }

    public static B z0(AbstractC0680t receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver instanceof AbstractC0680t) {
            return receiver.f9012c;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
    }

    public abstract String k();

    public String toString() {
        switch (this.f16572a) {
            case 3:
                return k();
            default:
                return super.toString();
        }
    }
}
