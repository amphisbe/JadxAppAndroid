package com.facebook.appevents;

import D2.y;
import E4.AbstractC0416n;
import R0.G;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import c4.C1067o;
import com.facebook.login.EnumC3016a;
import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.tencent.mmkv.MMKV;
import com.vungle.ads.internal.signals.SignalManager;
import h0.InterfaceC3566e;
import i0.AbstractC3664a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Calendar;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import mb.AbstractC3930a;
import mb.u;
import wa.C4570c;
import y2.AbstractC4667b;
import za.InterfaceC4749b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f19516a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f19517b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static G f19518c;

    public static final Ia.c A(Ia.c cVar, Ia.c packageName) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "prefix");
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!Intrinsics.areEqual(cVar, packageName) && !packageName.d()) {
            String strB = cVar.b();
            Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
            String strB2 = packageName.b();
            Intrinsics.checkNotNullExpressionValue(strB2, "asString(...)");
            if (!u.g0(strB, strB2, false) || strB.charAt(strB2.length()) != '.') {
                return cVar;
            }
        }
        if (packageName.d()) {
            return cVar;
        }
        if (Intrinsics.areEqual(cVar, packageName)) {
            Ia.c ROOT = Ia.c.f4105c;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            return ROOT;
        }
        String strB3 = cVar.b();
        Intrinsics.checkNotNullExpressionValue(strB3, "asString(...)");
        String strSubstring = strB3.substring(packageName.b().length() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return new Ia.c(strSubstring);
    }

    public static int B(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i7});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static String C(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            byte[] bytes = str.getBytes(AbstractC3930a.f34522a);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Base64.encodeToString(bytes, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static final int D(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Integer numQ0 = u.q0(str);
        if (numQ0 != null) {
            return numQ0.intValue();
        }
        return 0;
    }

    public static AdError E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            AdError adErrorH = g.h(101, "Missing or invalid ad Unit ID configured for this ad source instance in the AdMob or Ad Manager UI.");
            Log.e(com.kuaishou.weapon.p0.t.f21488e, adErrorH.toString());
            return adErrorH;
        }
        if (!TextUtils.isEmpty(str2)) {
            return null;
        }
        AdError adErrorH2 = g.h(101, "Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.");
        Log.e(com.kuaishou.weapon.p0.t.f21488e, adErrorH2.toString());
        return adErrorH2;
    }

    public static AdError F(String str, String str2, String str3) {
        AdError adErrorE = E(str, str2);
        if (adErrorE != null) {
            return adErrorE;
        }
        if (!TextUtils.isEmpty(str3)) {
            return null;
        }
        AdError adErrorH = g.h(103, "Missing or invalid Mintegral bidding signal in this ad request.");
        Log.w(com.kuaishou.weapon.p0.t.f21488e, adErrorH.toString());
        return adErrorH;
    }

    public static final Exception a(V.a aVar, String str, U.a aVar2) {
        return new U.a(aVar, str);
    }

    public static boolean b(int i7, String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        MMKV mmkv = AbstractC0416n.f2299a;
        String key = "app_activity_one_time_prefix_" + activityId;
        Intrinsics.checkNotNullParameter(key, "key");
        MMKV mmkv2 = AbstractC0416n.f2299a;
        if (mmkv2.a(key, false)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String key2 = "app_activity_time_prefix_" + activityId;
        Intrinsics.checkNotNullParameter(key2, "key");
        if (j(jCurrentTimeMillis) - j(mmkv2.c(0L, key2)) < ((long) i7) * SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
            return false;
        }
        AbstractC0416n.a(Long.valueOf(jCurrentTimeMillis), Z1.a.l("app_activity_time_prefix_", activityId));
        return true;
    }

    public static int c(Context context, float f5) {
        Resources resources = context.getResources();
        if (resources == null) {
            return 0;
        }
        return (int) TypedValue.applyDimension(1, f5 + 0.5f, resources.getDisplayMetrics());
    }

    public static void d(String str, String str2, Object obj) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, String.format(str2, obj));
        }
    }

    public static void e(String str, String str2, Exception exc) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 6)) {
            Log.e(strConcat, str2, exc);
        }
    }

    public static final String f(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str == null || str.length() == 0) {
            return "";
        }
        byte[] bytes = str.getBytes();
        byte[] bArrDigest = null;
        if (bytes != null && bytes.length > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                messageDigest.update(bytes);
                bArrDigest = messageDigest.digest();
            } catch (NoSuchAlgorithmException e2) {
                e2.printStackTrace();
            }
        }
        if (bArrDigest == null) {
            return "";
        }
        char[] cArr = AbstractC4667b.f39231a;
        int length = bArrDigest.length;
        if (length <= 0) {
            return "";
        }
        char[] cArr2 = new char[length << 1];
        int i7 = 0;
        for (byte b8 : bArrDigest) {
            int i9 = i7 + 1;
            cArr2[i7] = cArr[(b8 >> 4) & 15];
            i7 += 2;
            cArr2[i9] = cArr[b8 & 15];
        }
        return new String(cArr2);
    }

    public static Ba.q g(com.bumptech.glide.d signature) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        if (signature instanceof Ha.e) {
            Ha.e eVar = (Ha.e) signature;
            String name = eVar.f3856c;
            Intrinsics.checkNotNullParameter(name, "name");
            String desc = eVar.f3857d;
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new Ba.q(AbstractC3879d.m(name, desc));
        }
        if (!(signature instanceof Ha.d)) {
            throw new A0.f();
        }
        Ha.d dVar = (Ha.d) signature;
        String name2 = dVar.f3854c;
        Intrinsics.checkNotNullParameter(name2, "name");
        String desc2 = dVar.f3855d;
        Intrinsics.checkNotNullParameter(desc2, "desc");
        return new Ba.q(name2 + '#' + desc2);
    }

    public static final String h(String codeVerifier) {
        EnumC3016a codeChallengeMethod = EnumC3016a.f19814a;
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        Intrinsics.checkNotNullParameter(codeChallengeMethod, "codeChallengeMethod");
        if (!m(codeVerifier)) {
            throw new com.facebook.p("Invalid Code Verifier.");
        }
        try {
            byte[] bytes = codeVerifier.getBytes(AbstractC3930a.f34523b);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "{\n      // try to generate challenge with S256\n      val bytes: ByteArray = codeVerifier.toByteArray(Charsets.US_ASCII)\n      val messageDigest = MessageDigest.getInstance(\"SHA-256\")\n      messageDigest.update(bytes, 0, bytes.size)\n      val digest = messageDigest.digest()\n\n      Base64.encodeToString(digest, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)\n    }");
            return strEncodeToString;
        } catch (Exception e2) {
            throw new com.facebook.p(e2);
        }
    }

    public static N9.g i(N9.g gVar, N9.h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!Intrinsics.areEqual(gVar.getKey(), key)) {
            return null;
        }
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
        return gVar;
    }

    public static long j(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static String k(EditText editText) {
        return editText.getText().toString();
    }

    public static final void l(View view, boolean z3) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSelected(z3);
    }

    public static final boolean m(String input) {
        if (input == null || input.length() == 0 || input.length() < 43 || input.length() > 128) {
            return false;
        }
        Pattern patternM = com.mbridge.msdk.video.bt.component.e.m("^[-._~A-Za-z0-9]+$", "pattern", "^[-._~A-Za-z0-9]+$", "compile(...)", "nativePattern");
        Intrinsics.checkNotNullParameter(input, "input");
        return patternM.matcher(input).matches();
    }

    public static N9.i n(N9.g gVar, N9.h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual(gVar.getKey(), key) ? N9.j.f5971a : gVar;
    }

    public static final synchronized void q(y eventsToPersist) {
        if (Y4.a.b(i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(eventsToPersist, "eventsToPersist");
            r rVarC = g.C();
            for (b bVar : eventsToPersist.e()) {
                s sVarB = eventsToPersist.b(bVar);
                if (sVarB == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                rVarC.a(bVar, sVarB.b());
            }
            g.E(rVarC);
        } catch (Throwable th) {
            Y4.a.a(i.class, th);
        }
    }

    public static final synchronized void r(b accessTokenAppIdPair, s appEvents) {
        if (Y4.a.b(i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            r rVarC = g.C();
            rVarC.a(accessTokenAppIdPair, appEvents.b());
            g.E(rVarC);
        } catch (Throwable th) {
            Y4.a.a(i.class, th);
        }
    }

    public static N9.i s(N9.g gVar, N9.i context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return context == N9.j.f5971a ? gVar : (N9.i) context.fold(gVar, new B4.d(3));
    }

    public static final String t(String input) {
        Intrinsics.checkNotNullParameter(input, "<this>");
        mb.k option = mb.k.f34552a;
        Intrinsics.checkNotNullParameter("https?://[^\\s\"',>]+", "pattern");
        Intrinsics.checkNotNullParameter(option, "option");
        Pattern nativePattern = Pattern.compile("https?://[^\\s\"',>]+", (2 & 2) != 0 ? 2 | 64 : 2);
        Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
        Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter("", "replacement");
        String strReplaceAll = nativePattern.matcher(input).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public static final C4570c u(A5.e eVar, InterfaceC4749b annotationsOwner) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(annotationsOwner, "annotationsOwner");
        return new C4570c(eVar, annotationsOwner, false);
    }

    public static final void v(int i7, View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (i7 > -1) {
            v10.setBackgroundResource(i7);
        } else {
            v10.setBackground(null);
        }
    }

    public static final void w(View view, boolean z3) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(z3 ? 8 : 0);
    }

    public static void x(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence == null && text.length() == 0) {
                return;
            }
            if (!(charSequence instanceof Spanned)) {
                if ((charSequence == null) == (text == null)) {
                    if (charSequence == null) {
                        return;
                    }
                    int length = charSequence.length();
                    if (length == text.length()) {
                        for (int i7 = 0; i7 < length; i7++) {
                            if (charSequence.charAt(i7) == text.charAt(i7)) {
                            }
                        }
                        return;
                    }
                }
            } else if (charSequence.equals(text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    public static void y(TextView textView, InterfaceC3566e interfaceC3566e) {
        TextWatcher c1067o = interfaceC3566e == null ? null : new C1067o(interfaceC3566e, 2);
        int i7 = AbstractC3664a.f33156a;
        Object tag = textView.getTag(com.formal.shortsky.R.id.textWatcher);
        textView.setTag(com.formal.shortsky.R.id.textWatcher, c1067o);
        TextWatcher textWatcher = (TextWatcher) tag;
        if (textWatcher != null) {
            textView.removeTextChangedListener(textWatcher);
        }
        if (c1067o != null) {
            textView.addTextChangedListener(c1067o);
        }
    }

    public static final void z(View view, boolean z3) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(z3 ? 0 : 8);
    }

    public abstract void o(Throwable th);

    public abstract void p(Y1.h hVar);
}
