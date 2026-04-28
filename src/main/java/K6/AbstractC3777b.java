package k6;

import Ba.k;
import Ba.l;
import F0.r;
import K9.AbstractC0521e;
import K9.t;
import O4.j;
import Sa.n;
import Sa.o;
import a5.AbstractC0702b;
import aa.C0710f;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Path;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.inputmethod.EditorInfo;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.example.shortsky.Config;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.vungle.ads.internal.signals.SignalManager;
import fa.InterfaceC3487g;
import ha.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import ka.InterfaceC3800O;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import mb.u;
import ta.AbstractC4458g;

/* JADX INFO: renamed from: k6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3777b {
    public static void A(Runnable runnable) {
        new Handler(Looper.getMainLooper()).postDelayed(runnable, 0L);
    }

    public static void B(EditorInfo editorInfo, CharSequence charSequence, int i7, int i9) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i7);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i9);
    }

    public static void C() {
        Config config = Config.INSTANCE;
        if (!config.getChannelInfo().getReportEffective()) {
            Intrinsics.checkNotNullParameter("videoAd24: Config.channelInfo.reportEffective == false", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        if (System.currentTimeMillis() - config.getInstallTime() > SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
            Intrinsics.checkNotNullParameter("videoAd24: Config.installTime", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        if (config.getVideoAdRevenueNum() == config.getChannelInfo().getAdCount()) {
            Adjust.trackEvent(new AdjustEvent("i8hrze"));
            return;
        }
        String msg = "videoAd24: " + config.getVideoAdRevenueNum() + " - " + config.getChannelInfo().getAdCount();
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
    }

    public static final boolean a(Object[] objArr, int i7, int i9, List list) {
        if (i9 != list.size()) {
            return false;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            if (!Intrinsics.areEqual(objArr[i7 + i10], list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final String b(Object[] objArr, int i7, int i9, AbstractC0521e abstractC0521e) {
        StringBuilder sb2 = new StringBuilder((i9 * 3) + 2);
        sb2.append("[");
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i7 + i10];
            if (obj == abstractC0521e) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static ArrayList c(ArrayList arrayList, Object obj) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static final Object d(Object possiblyPrimitiveType, boolean z3) {
        Qa.c cVar;
        Intrinsics.checkNotNullParameter(Ba.g.f605c, "<this>");
        Intrinsics.checkNotNullParameter(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!z3) {
            return possiblyPrimitiveType;
        }
        l possiblyPrimitiveType2 = (l) possiblyPrimitiveType;
        Intrinsics.checkNotNullParameter(possiblyPrimitiveType2, "possiblyPrimitiveType");
        if (!(possiblyPrimitiveType2 instanceof k) || (cVar = ((k) possiblyPrimitiveType2).f614i) == null) {
            return possiblyPrimitiveType2;
        }
        Ia.c cVar2 = cVar.f6772d;
        if (cVar2 == null) {
            Qa.c.a(15);
            throw null;
        }
        String strD = Qa.b.b(cVar2).d();
        Intrinsics.checkNotNullExpressionValue(strD, "getInternalName(...)");
        return Ba.g.d(strD);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static P4.d e(org.json.JSONObject r13) {
        /*
            r0 = 0
            if (r13 != 0) goto L5
            goto L79
        L5:
            java.lang.String r1 = "use_case"
            java.lang.String r3 = r13.getString(r1)     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = "asset_uri"
            java.lang.String r4 = r13.getString(r1)     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = "rules_uri"
            java.lang.String r5 = r13.optString(r1, r0)     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = "version_id"
            int r6 = r13.getInt(r1)     // Catch: java.lang.Exception -> L79
            P4.e r1 = P4.e.f6345a     // Catch: java.lang.Exception -> L79
            java.lang.String r2 = "thresholds"
            org.json.JSONArray r13 = r13.getJSONArray(r2)     // Catch: java.lang.Exception -> L79
            java.lang.Class<P4.e> r2 = P4.e.class
            boolean r7 = Y4.a.b(r2)     // Catch: java.lang.Exception -> L79
            if (r7 == 0) goto L2f
        L2d:
            r7 = r0
            goto L68
        L2f:
            boolean r7 = Y4.a.b(r1)     // Catch: java.lang.Throwable -> L63
            if (r7 == 0) goto L36
            goto L2d
        L36:
            if (r13 != 0) goto L39
            goto L2d
        L39:
            int r7 = r13.length()     // Catch: java.lang.Throwable -> L58
            float[] r7 = new float[r7]     // Catch: java.lang.Throwable -> L58
            int r8 = r13.length()     // Catch: java.lang.Throwable -> L58
            if (r8 <= 0) goto L68
            r9 = 0
        L46:
            int r10 = r9 + 1
            java.lang.String r11 = r13.getString(r9)     // Catch: java.lang.Throwable -> L58 org.json.JSONException -> L5a
            java.lang.String r12 = "jsonArray.getString(i)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)     // Catch: java.lang.Throwable -> L58 org.json.JSONException -> L5a
            float r11 = java.lang.Float.parseFloat(r11)     // Catch: java.lang.Throwable -> L58 org.json.JSONException -> L5a
            r7[r9] = r11     // Catch: java.lang.Throwable -> L58 org.json.JSONException -> L5a
            goto L5a
        L58:
            r13 = move-exception
            goto L5f
        L5a:
            if (r10 < r8) goto L5d
            goto L68
        L5d:
            r9 = r10
            goto L46
        L5f:
            Y4.a.a(r1, r13)     // Catch: java.lang.Throwable -> L63
            goto L2d
        L63:
            r13 = move-exception
            Y4.a.a(r2, r13)     // Catch: java.lang.Exception -> L79
            goto L2d
        L68:
            P4.d r13 = new P4.d     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = "useCase"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = "assetUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)     // Catch: java.lang.Exception -> L79
            r2 = r13
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L79
            r0 = r13
        L79:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k6.AbstractC3777b.e(org.json.JSONObject):P4.d");
    }

    public static void f(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void g(int i7) {
        if (2 > i7 || i7 >= 37) {
            StringBuilder sbQ = AbstractC3879d.q(i7, "radix ", " was not in valid range ");
            sbQ.append(new C0710f(2, 36, 1));
            throw new IllegalArgumentException(sbQ.toString());
        }
    }

    public static final Collection h(Collection collection, Collection collection2) {
        Intrinsics.checkNotNullParameter(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static boolean i(char c5, char c8, boolean z3) {
        if (c5 == c8) {
            return true;
        }
        if (!z3) {
            return false;
        }
        char upperCase = Character.toUpperCase(c5);
        char upperCase2 = Character.toUpperCase(c8);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static void j(P4.d master, ArrayList slaves) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(master, "master");
        Intrinsics.checkNotNullParameter(slaves, "slaves");
        String str = master.f6337a;
        File fileB = P4.g.b();
        int i7 = master.f6340d;
        if (fileB != null && (fileArrListFiles = fileB.listFiles()) != null && fileArrListFiles.length != 0) {
            String str2 = str + '_' + i7;
            int length = fileArrListFiles.length;
            int i9 = 0;
            while (i9 < length) {
                File file = fileArrListFiles[i9];
                i9++;
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "name");
                if (u.g0(name, str, false) && !u.g0(name, str2, false)) {
                    file.delete();
                }
            }
        }
        String str3 = master.f6337a + '_' + i7;
        r rVar = new r(slaves, 7);
        String str4 = master.f6338b;
        File file2 = new File(P4.g.b(), str3);
        if (str4 == null || file2.exists()) {
            rVar.b(file2);
        } else {
            new j(str4, file2, rVar).execute(new String[0]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0183, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r12) == false) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList k(android.view.View r9, java.util.List r10, int r11, int r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k6.AbstractC3777b.k(android.view.View, java.util.List, int, int, java.lang.String):java.util.ArrayList");
    }

    public static ArrayList l(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        if (childCount > 0) {
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                View child = viewGroup.getChildAt(i7);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    arrayList.add(child);
                }
                if (i9 >= childCount) {
                    break;
                }
                i7 = i9;
            }
        }
        return arrayList;
    }

    public static final int m(InterfaceC3487g interfaceC3487g) {
        Intrinsics.checkNotNullParameter(interfaceC3487g, "<this>");
        return interfaceC3487g.a().size();
    }

    public static float n(int i7, String[] strArr) {
        float f5 = Float.parseFloat(strArr[i7]);
        if (f5 >= 0.0f && f5 <= 1.0f) {
            return f5;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f5);
    }

    public static boolean o(InterfaceC3809d callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        if (!AbstractC4458g.f37576d.contains(callableMemberDescriptor.getName())) {
            return false;
        }
        if (!t.v0(AbstractC4458g.f37575c, Pa.e.c(callableMemberDescriptor)) || !callableMemberDescriptor.w().isEmpty()) {
            if (!i.z(callableMemberDescriptor)) {
                return false;
            }
            Collection collectionE = callableMemberDescriptor.e();
            Intrinsics.checkNotNullExpressionValue(collectionE, "getOverriddenDescriptors(...)");
            Collection<InterfaceC3809d> collection = collectionE;
            if (collection.isEmpty()) {
                return false;
            }
            for (InterfaceC3809d interfaceC3809d : collection) {
                Intrinsics.checkNotNull(interfaceC3809d);
                if (o(interfaceC3809d)) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean p(InterfaceC3800O interfaceC3800O) {
        Intrinsics.checkNotNullParameter(interfaceC3800O, "<this>");
        return interfaceC3800O.getGetter() == null;
    }

    public static boolean q(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static boolean r(char c5) {
        return Character.isWhitespace(c5) || Character.isSpaceChar(c5);
    }

    public static final jb.g s(ArrayList scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        jb.g gVar = new jb.g();
        for (Object obj : scopes) {
            o oVar = (o) obj;
            if (oVar != null && oVar != n.f7370b) {
                gVar.add(obj);
            }
        }
        return gVar;
    }

    public static ArrayList t(ArrayList arrayList, Object obj) {
        if (arrayList == null) {
            return arrayList;
        }
        arrayList.remove(obj);
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static final void u(Object[] objArr, int i7, int i9) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        while (i7 < i9) {
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            objArr[i7] = null;
            i7++;
        }
    }

    public static TypedValue v(Context context, int i7) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean w(Context context, int i7, boolean z3) {
        TypedValue typedValueV = v(context, i7);
        return (typedValueV == null || typedValueV.type != 18) ? z3 : typedValueV.data != 0;
    }

    public static int x(Context context, int i7, int i9) {
        TypedValue typedValueV = v(context, i7);
        return (typedValueV == null || typedValueV.type != 16) ? i9 : typedValueV.data;
    }

    public static TimeInterpolator y(Context context, int i7, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!q(strValueOf, "cubic-bezier") && !q(strValueOf, MBridgeConstans.DYNAMIC_VIEW_WX_PATH)) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (q(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return O.a.b(n(0, strArrSplit), n(1, strArrSplit), n(2, strArrSplit), n(3, strArrSplit));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!q(strValueOf, MBridgeConstans.DYNAMIC_VIEW_WX_PATH)) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        try {
            E.g.b(AbstractC0702b.m(strSubstring), path);
            return O.a.c(path);
        } catch (RuntimeException e2) {
            throw new RuntimeException("Error in parsing ".concat(strSubstring), e2);
        }
    }

    public static TypedValue z(Context context, int i7, String str) {
        TypedValue typedValueV = v(context, i7);
        if (typedValueV != null) {
            return typedValueV;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i7)));
    }
}
