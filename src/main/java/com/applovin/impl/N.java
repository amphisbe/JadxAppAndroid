package com.applovin.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import ba.InterfaceC1007l;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.adapters.ByteDanceMediationAdapter;
import com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ;
import com.bytedance.sdk.openadsdk.uLe.ed.ZAy;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzea;
import com.google.android.gms.internal.ads.zzgym;
import com.google.android.gms.internal.play_billing.zzgr;
import com.mbridge.msdk.foundation.same.report.l;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class N {
    public static int A(int i7, int i9, int i10) {
        return zzgr.zzz(i7) + i9 + i10;
    }

    public static void B(String str, String str2, String str3) {
        com.mbridge.msdk.foundation.tools.p0.b(str3, str + str2);
    }

    public static void C(String str, String str2, String str3) {
        com.mbridge.msdk.foundation.tools.p0.a(str3, str + str2);
    }

    public static int a(float f5) {
        return com.mbridge.msdk.foundation.tools.u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), f5);
    }

    public static int b(int i7, int i9, int i10) {
        return zzgym.zzD(i7) + i9 + i10;
    }

    public static InterfaceC1007l c(Class cls, String str, String str2, int i7) {
        return Reflection.mutableProperty1(new MutablePropertyReference1Impl(cls, str, str2, i7));
    }

    public static l4 d(String str, long j, TimeUnit timeUnit) {
        return l4.a(str, Long.valueOf(timeUnit.toMillis(j)));
    }

    public static ZAy e(String str) {
        ZAy zAy = new ZAy();
        zAy.ed(str);
        return zAy;
    }

    public static IObjectWrapper f(Parcel parcel) {
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
        parcel.recycle();
        return iObjectWrapperAsInterface;
    }

    public static com.mbridge.msdk.foundation.same.report.l g(String str) {
        return new l.b(str).a();
    }

    public static com.mbridge.msdk.setting.g h(com.mbridge.msdk.setting.h hVar) {
        return hVar.d(com.mbridge.msdk.foundation.controller.c.m().b());
    }

    public static String i(int i7, String str) {
        return i7 + str;
    }

    public static String j(int i7, String str, String str2, String str3) {
        return str + i7 + str2 + str3;
    }

    public static String k(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String l(Exception exc, StringBuilder sb2) {
        sb2.append(exc.getMessage());
        return sb2.toString();
    }

    public static String m(String str, String str2, int i7, Object[] objArr) {
        String str3 = String.format(str, Arrays.copyOf(objArr, i7));
        Intrinsics.checkNotNullExpressionValue(str3, str2);
        return str3;
    }

    public static String n(StringBuilder sb2, String str, char c5) {
        sb2.append(str);
        sb2.append(c5);
        return sb2.toString();
    }

    public static StringBuilder o(int i7, String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(i7);
        sb2.append(str4);
        return sb2;
    }

    public static Type p(tc.f fVar, String str, K9.w wVar, Class cls, String str2) {
        fVar.T(str, wVar);
        fVar.O();
        Type typeX = S3.b.x(Reflection.typeOf(cls));
        Intrinsics.checkNotNullParameter(typeX, str2);
        return typeX;
    }

    public static HashMap q(String str, String str2) {
        HashMap map = new HashMap();
        map.put(str, str2);
        return map;
    }

    public static void r(int i7, String str, String str2) {
        zzea.zzf(str2, str + i7);
    }

    public static void s(Bundle bundle, String str) {
        bundle.putLong(str, zzv.zzD().currentTimeMillis());
    }

    public static void t(MaxAdFormat maxAdFormat, StringBuilder sb2, String str) {
        sb2.append(maxAdFormat.getLabel());
        sb2.append(str);
    }

    public static void u(String str, int i7, RelativeLayout.LayoutParams layoutParams, int i9) {
        layoutParams.addRule(i9, str.substring(i7).hashCode());
    }

    public static void v(String str, String str2, String str3) {
        zzea.zzf(str3, str2.concat(String.valueOf(str)));
    }

    public static void w(StringBuilder sb2, MaxAdListener maxAdListener, com.applovin.impl.sdk.o oVar, String str) {
        sb2.append(maxAdListener);
        oVar.a(str, sb2.toString());
    }

    public static void x(StringBuilder sb2, String str, ByteDanceMediationAdapter byteDanceMediationAdapter) {
        sb2.append(str);
        byteDanceMediationAdapter.log(sb2.toString());
    }

    public static void y(UnsatisfiedLinkError unsatisfiedLinkError, StringBuilder sb2, String str) {
        sb2.append(unsatisfiedLinkError.getMessage());
        CmLog.w(str, sb2.toString());
    }

    public static boolean z(CjQ cjQ, String str) {
        return TextUtils.equals(cjQ.cMH().ed(), str);
    }
}
