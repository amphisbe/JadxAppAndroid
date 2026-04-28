package com.mbridge.msdk.video.bt.component;

import Cb.g;
import Ia.f;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import ba.w;
import com.mbridge.msdk.foundation.tools.p0;
import com.ss.texturerender.TextureRenderLog;
import com.ss.ttvideoengine.configcenter.IEngineConfig;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class e {
    public static void A(String str, String str2, String str3) {
        TTVideoEngineLog.i(str3, str + str2);
    }

    public static void B(StringBuilder sb2, int i7, String str) {
        sb2.append(i7);
        TTVideoEngineLog.d(str, sb2.toString());
    }

    public static void C(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        TTVideoEngineLog.i(str2, sb2.toString());
    }

    public static /* synthetic */ String D(int i7) {
        switch (i7) {
            case 1:
                return "AZTEC";
            case 2:
                return "CODABAR";
            case 3:
                return "CODE_39";
            case 4:
                return "CODE_93";
            case 5:
                return "CODE_128";
            case 6:
                return "DATA_MATRIX";
            case 7:
                return "EAN_8";
            case 8:
                return "EAN_13";
            case 9:
                return "ITF";
            case 10:
                return "MAXICODE";
            case 11:
                return "PDF_417";
            case 12:
                return "QR_CODE";
            case 13:
                return "RSS_14";
            case 14:
                return "RSS_EXPANDED";
            case 15:
                return "UPC_A";
            case 16:
                return "UPC_E";
            case 17:
                return "UPC_EAN_EXTENSION";
            default:
                return "null";
        }
    }

    public static int a(int i7, int i9, int i10) {
        return (Integer.hashCode(i7) + i9) * i10;
    }

    public static int b(int i7, int i9, boolean z3) {
        return (Boolean.hashCode(z3) + i7) * i9;
    }

    public static f c(Ia.c cVar, String str, Ia.c cVar2, String str2) {
        Intrinsics.checkNotNullExpressionValue(cVar, str);
        f fVarF = cVar2.f();
        Intrinsics.checkNotNullExpressionValue(fVarF, str2);
        return fVarF;
    }

    public static w d(Class cls, String str, String str2, int i7) {
        return Reflection.property1(new PropertyReference1Impl(cls, str, str2, i7));
    }

    public static ClassCastException e(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String f(char c5, String str, String str2) {
        return str + str2 + c5;
    }

    public static String g(Object obj, String str) {
        return str + obj;
    }

    public static String h(StringBuilder sb2, int i7, char c5) {
        sb2.append(i7);
        sb2.append(c5);
        return sb2.toString();
    }

    public static String i(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String j(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static StringBuilder k(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static StringBuilder l(Throwable th, a aVar, Object obj, String str) {
        aVar.a(obj, th.getMessage());
        return new StringBuilder(str);
    }

    public static Pattern m(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, str2);
        Pattern patternCompile = Pattern.compile(str3);
        Intrinsics.checkNotNullExpressionValue(patternCompile, str4);
        Intrinsics.checkNotNullParameter(patternCompile, str5);
        return patternCompile;
    }

    public static void n(int i7, int i9, int i10, int i11, SpannableStringBuilder spannableStringBuilder) {
        spannableStringBuilder.setSpan(new StyleSpan(i7), i9, i10, i11);
    }

    public static void o(int i7, int i9, String str, String str2) {
        TextureRenderLog.i(i9, str2, str + i7);
    }

    public static void p(int i7, String str, String str2) {
        TTVideoEngineLog.d(str2, str + i7);
    }

    public static void q(IEngineConfig iEngineConfig, int i7, IVideoEventLogger iVideoEventLogger, String str) {
        iVideoEventLogger.addFeature(str, Integer.valueOf(iEngineConfig.getIntOption(i7)));
    }

    public static void r(String str, int i7, String str2, int i9, String str3) {
        TTVideoEngineLog.e(str3, str + i7 + str2 + i9);
    }

    public static void s(String str, String str2, String str3) {
        TTVideoEngineLog.d(str3, str + str2);
    }

    public static void t(String str, String str2, Throwable th) {
        p0.b(str2, str + th);
    }

    public static void u(StringBuilder sb2, int i7, String str) {
        sb2.append(i7);
        TTVideoEngineLog.i(str, sb2.toString());
    }

    public static void v(StringBuilder sb2, int i7, String str, int i9, String str2) {
        sb2.append(i7);
        sb2.append(str);
        sb2.append(i9);
        sb2.append(str2);
    }

    public static void w(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        TTVideoEngineLog.d(str2, sb2.toString());
    }

    public static void x(Throwable th, StringBuilder sb2, String str) {
        sb2.append(th.getMessage());
        p0.a(str, sb2.toString());
    }

    public static boolean y(Db.b bVar, String str, g gVar, String str2, g gVar2) {
        Intrinsics.checkNotNullParameter(bVar, str);
        Intrinsics.checkNotNullParameter(gVar, str2);
        return bVar.o(gVar2);
    }

    public static void z(int i7, String str, String str2) {
        TTVideoEngineLog.i(str2, str + i7);
    }
}
