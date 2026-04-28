package com.bumptech.glide;

import D2.n;
import K9.A;
import K9.q;
import K9.t;
import W9.p;
import Yb.l;
import Za.AbstractC0664c;
import Za.AbstractC0680t;
import Za.AbstractC0685y;
import Za.B;
import Za.G;
import Za.P;
import Za.U;
import Za.c0;
import Za.e0;
import Za.f0;
import ab.InterfaceC0714d;
import android.app.Activity;
import android.app.UiModeManager;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.TextView;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import com.vungle.ads.BuildConfig;
import f.C3410a;
import h7.EnumC3629a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import k7.C3783b;
import ka.EnumC3812g;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3815j;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import s.AbstractC4395g;
import s.C4391c;
import s.C4394f;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements S.j, h7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static UiModeManager f16573a;

    public static final List C(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex(IPortraitService.FROM);
        int columnIndex4 = cursor.getColumnIndex("to");
        L9.c cVarO = l.O();
        while (cursor.moveToNext()) {
            int i7 = cursor.getInt(columnIndex);
            int i9 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(toColumnIndex)");
            cVarO.add(new E1.d(i7, i9, string, string2));
        }
        return t.X0(l.I(cVarO));
    }

    public static final E1.e D(H1.c cVar, String str, boolean z3) {
        Cursor cursorQ = cVar.q("PRAGMA index_xinfo(`" + str + "`)");
        try {
            Cursor cursor = cursorQ;
            int columnIndex = cursor.getColumnIndex("seqno");
            int columnIndex2 = cursor.getColumnIndex(BidResponsedEx.KEY_CID);
            int columnIndex3 = cursor.getColumnIndex("name");
            int columnIndex4 = cursor.getColumnIndex(CampaignEx.JSON_KEY_DESC);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursor.moveToNext()) {
                    if (cursor.getInt(columnIndex2) >= 0) {
                        int i7 = cursor.getInt(columnIndex);
                        String columnName = cursor.getString(columnIndex3);
                        String str2 = cursor.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i7);
                        Intrinsics.checkNotNullExpressionValue(columnName, "columnName");
                        treeMap.put(numValueOf, columnName);
                        treeMap2.put(Integer.valueOf(i7), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "columnsMap.values");
                List listC1 = t.c1(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "ordersMap.values");
                E1.e eVar = new E1.e(str, listC1, t.c1(collectionValues2), z3);
                u0.e(cursorQ, null);
                return eVar;
            }
            u0.e(cursorQ, null);
            return null;
        } finally {
        }
    }

    public static final AbstractC0685y E(AbstractC0685y abstractC0685y, InterfaceC3861h newAnnotations) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        return (abstractC0685y.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? abstractC0685y : abstractC0685y.t0().w0(AbstractC0664c.s(abstractC0685y.c0(), newAnnotations));
    }

    public static final e0 F(AbstractC0685y abstractC0685y) {
        e0 e0VarR;
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        e0 e0VarT0 = abstractC0685y.t0();
        if (e0VarT0 instanceof AbstractC0680t) {
            AbstractC0680t abstractC0680t = (AbstractC0680t) e0VarT0;
            B bR = abstractC0680t.f9011b;
            if (!bR.h0().getParameters().isEmpty() && bR.h0().d() != null) {
                List parameters = bR.h0().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                List list = parameters;
                ArrayList arrayList = new ArrayList(q.k0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new G((W) it.next()));
                }
                bR = AbstractC0664c.r(bR, arrayList, null, 2);
            }
            B bR2 = abstractC0680t.f9012c;
            if (!bR2.h0().getParameters().isEmpty() && bR2.h0().d() != null) {
                List parameters2 = bR2.h0().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                List list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(q.k0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new G((W) it2.next()));
                }
                bR2 = AbstractC0664c.r(bR2, arrayList2, null, 2);
            }
            e0VarR = AbstractC0664c.f(bR, bR2);
        } else {
            if (!(e0VarT0 instanceof B)) {
                throw new A0.f();
            }
            B b8 = (B) e0VarT0;
            boolean zIsEmpty = b8.h0().getParameters().isEmpty();
            e0VarR = b8;
            if (!zIsEmpty) {
                InterfaceC3814i interfaceC3814iD = b8.h0().d();
                e0VarR = b8;
                if (interfaceC3814iD != null) {
                    List parameters3 = b8.h0().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters3, "getParameters(...)");
                    List list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(q.k0(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new G((W) it3.next()));
                    }
                    e0VarR = AbstractC0664c.r(b8, arrayList3, null, 2);
                }
            }
        }
        return AbstractC0664c.i(e0VarR, e0VarT0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016e, code lost:
    
        r14 = com.facebook.internal.L.H(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0176, code lost:
    
        if (Y4.a.b(r3) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0179, code lost:
    
        com.facebook.v.c().execute(new D9.b(r14, 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0187, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0188, code lost:
    
        Y4.a.a(r3, r14);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void G(java.util.HashMap r14) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.e.G(java.util.HashMap):void");
    }

    public static final void H(TextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.getPaint().setFakeBoldText(true);
    }

    public static final void I(TextView view, String key) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        view.setText(com.example.shortsky.common.language.e.a(key));
    }

    public static /* synthetic */ void a(int i7) {
        String str = (i7 == 7 || i7 == 10) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 7 || i7 == 10) ? 2 : 3];
        switch (i7) {
            case 1:
            case 3:
            case 18:
            case 20:
                objArr[0] = "supertype";
                break;
            case 2:
            case 17:
            case 19:
            default:
                objArr[0] = "subtype";
                break;
            case 4:
                objArr[0] = "typeCheckingProcedureCallbacks";
                break;
            case 5:
            case 8:
            case 23:
                objArr[0] = MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD;
                break;
            case 6:
            case 9:
                objArr[0] = "argument";
                break;
            case 7:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                break;
            case 11:
                objArr[0] = "type1";
                break;
            case 12:
                objArr[0] = "type2";
                break;
            case 13:
                objArr[0] = "typeParameter";
                break;
            case 14:
                objArr[0] = "typeArgument";
                break;
            case 15:
                objArr[0] = "typeParameterVariance";
                break;
            case 16:
                objArr[0] = "typeArgumentVariance";
                break;
            case 21:
                objArr[0] = "subtypeArgumentProjection";
                break;
            case 22:
                objArr[0] = "supertypeArgumentProjection";
                break;
        }
        if (i7 == 7) {
            objArr[1] = "getOutType";
        } else if (i7 != 10) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
        } else {
            objArr[1] = "getInType";
        }
        switch (i7) {
            case 5:
            case 6:
                objArr[2] = "getOutType";
                break;
            case 7:
            case 10:
                break;
            case 8:
            case 9:
                objArr[2] = "getInType";
                break;
            case 11:
            case 12:
                objArr[2] = "equalTypes";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "getEffectiveProjectionKind";
                break;
            case 17:
            case 18:
                objArr[2] = "isSubtypeOf";
                break;
            case 19:
            case 20:
                objArr[2] = "checkSubtypeForTheSameConstructor";
                break;
            case 21:
            case 22:
            case 23:
                objArr[2] = "capture";
                break;
            default:
                objArr[2] = "findCorrespondingSupertype";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 7 && i7 != 10) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static int b(boolean[] zArr, int i7, int[] iArr, boolean z3) {
        int i9 = 0;
        for (int i10 : iArr) {
            int i11 = 0;
            while (i11 < i10) {
                zArr[i7] = z3;
                i11++;
                i7++;
            }
            i9 += i10;
            z3 = !z3;
        }
        return i9;
    }

    public static final G c(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        return new G(abstractC0685y);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String g(ka.InterfaceC3811f r4, Ba.g r5) {
        /*
            java.lang.String r0 = "klass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "typeMappingConfiguration"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r5.getClass()
            java.lang.String r0 = "classDescriptor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            ka.l r1 = r4.d()
            java.lang.String r2 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            Ia.f r2 = r4.getName()
            if (r2 == 0) goto L28
            Ia.f r3 = Ia.h.f4119a
            boolean r3 = r2.f4116b
            if (r3 != 0) goto L28
            goto L2a
        L28:
            Ia.f r2 = Ia.h.f4121c
        L2a:
            java.lang.String r2 = r2.c()
            java.lang.String r3 = "getIdentifier(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            boolean r3 = r1 instanceof ka.InterfaceC3792G
            if (r3 == 0) goto L68
            ka.G r1 = (ka.InterfaceC3792G) r1
            na.B r1 = (na.AbstractC4046B) r1
            Ia.c r4 = r1.f35045e
            boolean r5 = r4.d()
            if (r5 == 0) goto L44
            goto L67
        L44:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r4 = r4.b()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r0 = 46
            r1 = 47
            java.lang.String r4 = mb.u.Z(r4, r0, r1)
            r5.append(r4)
            r5.append(r1)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
        L67:
            return r2
        L68:
            boolean r3 = r1 instanceof ka.InterfaceC3811f
            if (r3 == 0) goto L70
            r3 = r1
            ka.f r3 = (ka.InterfaceC3811f) r3
            goto L71
        L70:
            r3 = 0
        L71:
            if (r3 == 0) goto L8f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r4 = g(r3, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r4 = 36
            r5.append(r4)
            r5.append(r2)
            java.lang.String r4 = r5.toString()
            return r4
        L8f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected container: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = " for "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.e.g(ka.f, Ba.g):java.lang.String");
    }

    public static final boolean h(AbstractC0685y abstractC0685y, P p7, Set set) {
        boolean zH;
        if (Intrinsics.areEqual(abstractC0685y.h0(), p7)) {
            return true;
        }
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        InterfaceC3815j interfaceC3815j = interfaceC3814iD instanceof InterfaceC3815j ? (InterfaceC3815j) interfaceC3814iD : null;
        List listG = interfaceC3815j != null ? interfaceC3815j.g() : null;
        Iterable iterableH1 = t.h1(abstractC0685y.b0());
        if (!(iterableH1 instanceof Collection) || !((Collection) iterableH1).isEmpty()) {
            Iterator it = iterableH1.iterator();
            do {
                K9.B b8 = (K9.B) it;
                if (b8.f4857b.hasNext()) {
                    A a3 = (A) b8.next();
                    int i7 = a3.f4854a;
                    U u10 = (U) a3.f4855b;
                    W w9 = listG != null ? (W) t.F0(i7, listG) : null;
                    if ((w9 == null || set == null || !set.contains(w9)) && !u10.c()) {
                        AbstractC0685y abstractC0685yB = u10.b();
                        Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
                        zH = h(abstractC0685yB, p7, set);
                    } else {
                        zH = false;
                    }
                }
            } while (!zH);
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static I2.b j(Activity activity, AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
        String plat = ad.getPlat();
        switch (plat.hashCode()) {
            case -1911674237:
                if (plat.equals("Pangle")) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(ad, "ad");
                    return new F3.a(activity, ad, 0);
                }
                return null;
            case -1721428911:
                if (plat.equals(BuildConfig.OMSDK_PARTNER_NAME)) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(ad, "ad");
                    return new F3.a(activity, ad, 5);
                }
                return null;
            case -1164953351:
                if (plat.equals("Mintegral")) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(ad, "ad");
                    return new F3.a(activity, ad, 4);
                }
                return null;
            case 77124:
                if (plat.equals("Max")) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(ad, "ad");
                    return new F3.a(activity, ad, 3);
                }
                return null;
            case 2320020:
                if (plat.equals("KWAI")) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(ad, "ad");
                    return new F3.a(activity, ad, 2);
                }
                return null;
            case 1304944900:
                if (plat.equals("GoogleAdMob")) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(ad, "ad");
                    return new F3.a(activity, ad, 1);
                }
                return null;
            default:
                return null;
        }
    }

    public static final G k(AbstractC0685y type, f0 projectionKind, W w9) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(projectionKind, "projectionKind");
        if ((w9 != null ? w9.getVariance() : null) == projectionKind) {
            projectionKind = f0.f8984c;
        }
        return new G(type, projectionKind);
    }

    public static final void m(AbstractC0685y abstractC0685y, B b8, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        if (interfaceC3814iD instanceof W) {
            if (!Intrinsics.areEqual(abstractC0685y.h0(), b8.h0())) {
                linkedHashSet.add(interfaceC3814iD);
                return;
            }
            for (AbstractC0685y abstractC0685y2 : ((W) interfaceC3814iD).getUpperBounds()) {
                Intrinsics.checkNotNull(abstractC0685y2);
                m(abstractC0685y2, b8, linkedHashSet, set);
            }
            return;
        }
        InterfaceC3814i interfaceC3814iD2 = abstractC0685y.h0().d();
        InterfaceC3815j interfaceC3815j = interfaceC3814iD2 instanceof InterfaceC3815j ? (InterfaceC3815j) interfaceC3814iD2 : null;
        List listG = interfaceC3815j != null ? interfaceC3815j.g() : null;
        int i7 = 0;
        for (U u10 : abstractC0685y.b0()) {
            int i9 = i7 + 1;
            W w9 = listG != null ? (W) t.F0(i7, listG) : null;
            if ((w9 == null || set == null || !set.contains(w9)) && !u10.c() && !t.v0(linkedHashSet, u10.b().h0().d()) && !Intrinsics.areEqual(u10.b().h0(), b8.h0())) {
                AbstractC0685y abstractC0685yB = u10.b();
                Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
                m(abstractC0685yB, b8, linkedHashSet, set);
            }
            i7 = i9;
        }
    }

    public static final ha.i n(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        ha.i iVarC = abstractC0685y.h0().c();
        Intrinsics.checkNotNullExpressionValue(iVarC, "getBuiltIns(...)");
        return iVarC;
    }

    public static final Ia.b o(Fa.f fVar, int i7) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return com.facebook.appevents.g.o(fVar.j0(i7), fVar.R(i7));
    }

    public static final Ia.f q(Fa.f fVar, int i7) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Ia.f fVarD = Ia.f.d(fVar.getString(i7));
        Intrinsics.checkNotNullExpressionValue(fVarD, "guessByFirstCharacter(...)");
        return fVarD;
    }

    public static Object r(Bundle bundle, String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            return I.d.a(bundle, str, C3410a.class);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (C3410a.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static int s(int i7, int i9) {
        if (i9 == 0) {
            return 0;
        }
        return (i7 + i9) % i9;
    }

    public static final AbstractC0685y t(W w9) {
        Object obj;
        Intrinsics.checkNotNullParameter(w9, "<this>");
        List upperBounds = w9.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List upperBounds2 = w9.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC3814i interfaceC3814iD = ((AbstractC0685y) next).h0().d();
            InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
            if (interfaceC3811f != null && interfaceC3811f.getKind() != EnumC3812g.f34003b && interfaceC3811f.getKind() != EnumC3812g.f34006e) {
                obj = next;
                break;
            }
        }
        AbstractC0685y abstractC0685y = (AbstractC0685y) obj;
        if (abstractC0685y != null) {
            return abstractC0685y;
        }
        List upperBounds3 = w9.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds3, "getUpperBounds(...)");
        Object objC0 = t.C0(upperBounds3);
        Intrinsics.checkNotNullExpressionValue(objC0, "first(...)");
        return (AbstractC0685y) objC0;
    }

    public static final boolean u(W typeParameter, P p7, Set set) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        List upperBounds = typeParameter.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        List<AbstractC0685y> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AbstractC0685y abstractC0685y : list) {
            Intrinsics.checkNotNull(abstractC0685y);
            if (h(abstractC0685y, typeParameter.f().h0(), set) && (p7 == null || Intrinsics.areEqual(abstractC0685y.h0(), p7))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean v(W w9, P p7, int i7) {
        if ((i7 & 2) != 0) {
            p7 = null;
        }
        return u(w9, p7, null);
    }

    public static final boolean w(AbstractC0685y abstractC0685y, AbstractC0685y superType) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return InterfaceC0714d.f9136a.b(abstractC0685y, superType);
    }

    public static final n x(p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new n(block);
    }

    public static final e0 y(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        if (abstractC0685y == null) {
            c0.a(1);
            throw null;
        }
        e0 e0VarG = c0.g(abstractC0685y, true);
        Intrinsics.checkNotNullExpressionValue(e0VarG, "makeNullable(...)");
        return e0VarG;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00f2 A[EDGE_INSN: B:12:0x00f2->B:78:0x023a BREAK  A[LOOP:1: B:70:0x01f2->B:170:?]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object z(Za.AbstractC0685y r23, Ba.s r24, W9.q r25) {
        /*
            Method dump skipped, instruction units count: 1168
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.e.z(Za.y, Ba.s, W9.q):java.lang.Object");
    }

    public abstract void A(C4394f c4394f, C4394f c4394f2);

    public abstract void B(C4394f c4394f, Thread thread);

    public abstract boolean d(AbstractC4395g abstractC4395g, C4391c c4391c, C4391c c4391c2);

    public abstract boolean e(AbstractC4395g abstractC4395g, Object obj, Object obj2);

    public abstract boolean f(AbstractC4395g abstractC4395g, C4394f c4394f, C4394f c4394f2);

    @Override // h7.d
    public C3783b i(String str, int i7, EnumMap enumMap) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        int iP = p();
        EnumC3629a enumC3629a = EnumC3629a.f32802f;
        if (enumMap.containsKey(enumC3629a)) {
            iP = Integer.parseInt(enumMap.get(enumC3629a).toString());
        }
        boolean[] zArrL = l(str);
        int length = zArrL.length;
        int i9 = iP + length;
        int iMax = Math.max(200, i9);
        int iMax2 = Math.max(1, 200);
        int i10 = iMax / i9;
        int i11 = (iMax - (length * i10)) / 2;
        C3783b c3783b = new C3783b(iMax, iMax2);
        int i12 = 0;
        while (i12 < length) {
            if (zArrL[i12]) {
                c3783b.c(i11, 0, i10, iMax2);
            }
            i12++;
            i11 += i10;
        }
        return c3783b;
    }

    public abstract boolean[] l(String str);

    public int p() {
        return 10;
    }
}
