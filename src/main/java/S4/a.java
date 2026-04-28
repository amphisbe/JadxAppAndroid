package S4;

import A0.p;
import J9.j;
import K9.F;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.C;
import com.facebook.appevents.k;
import com.facebook.internal.L;
import com.facebook.v;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mb.AbstractC3930a;
import mb.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7281a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Object f7282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Object f7283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Object f7284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static JSONObject f7285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f7286f;

    public static final boolean a(String pathID, String str) {
        HashSet hashSet = g.f7306e;
        b bVar = b.f7287a;
        String str2 = null;
        if (!Y4.a.b(b.class)) {
            try {
                Intrinsics.checkNotNullParameter(pathID, "pathID");
                LinkedHashMap linkedHashMap = b.f7288b;
                if (linkedHashMap.containsKey(pathID)) {
                    str2 = (String) linkedHashMap.get(pathID);
                }
            } catch (Throwable th) {
                Y4.a.a(b.class, th);
            }
        }
        if (str2 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(str2, "other")) {
            L.M(new p(20, str2, str));
        }
        return true;
    }

    public static void b(View view, View rootView, String activityName) {
        HashSet hashSet;
        Field declaredField;
        Field declaredField2;
        Object obj;
        Intrinsics.checkNotNullParameter(view, "hostView");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        int iHashCode = view.hashCode();
        HashSet hashSet2 = g.f7306e;
        HashSet hashSet3 = null;
        if (Y4.a.b(g.class)) {
            hashSet = null;
        } else {
            try {
                hashSet = g.f7306e;
            } catch (Throwable th) {
                Y4.a.a(g.class, th);
                hashSet = null;
            }
        }
        if (hashSet.contains(Integer.valueOf(iHashCode))) {
            return;
        }
        K4.g gVar = K4.g.f4702a;
        g gVar2 = new g(view, rootView, activityName);
        if (!Y4.a.b(K4.g.class)) {
            try {
                Intrinsics.checkNotNullParameter(view, "view");
                try {
                    try {
                        declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    } catch (Exception unused) {
                    }
                } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                    declaredField = null;
                }
                try {
                    declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                } catch (ClassNotFoundException | NoSuchFieldException unused3) {
                    declaredField2 = null;
                }
                if (declaredField == null || declaredField2 == null) {
                    view.setOnClickListener(gVar2);
                } else {
                    declaredField.setAccessible(true);
                    declaredField2.setAccessible(true);
                    try {
                        declaredField.setAccessible(true);
                        obj = declaredField.get(view);
                    } catch (IllegalAccessException unused4) {
                        obj = null;
                    }
                    if (obj == null) {
                        view.setOnClickListener(gVar2);
                    } else {
                        declaredField2.set(obj, gVar2);
                    }
                }
            } catch (Throwable th2) {
                Y4.a.a(K4.g.class, th2);
            }
        }
        if (!Y4.a.b(g.class)) {
            try {
                hashSet3 = g.f7306e;
            } catch (Throwable th3) {
                Y4.a.a(g.class, th3);
            }
        }
        hashSet3.add(Integer.valueOf(iHashCode));
    }

    public static final float[] c(String appName, JSONObject viewHierarchy) {
        if (Y4.a.b(a.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(viewHierarchy, "viewHierarchy");
            Intrinsics.checkNotNullParameter(appName, "appName");
            if (!f7286f) {
                return null;
            }
            float[] fArr = new float[30];
            for (int i7 = 0; i7 < 30; i7++) {
                fArr[i7] = 0.0f;
            }
            try {
                String lowerCase = appName.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                JSONObject jSONObject = new JSONObject(viewHierarchy.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW).toString());
                String screenName = viewHierarchy.optString("screenname");
                JSONArray jSONArray = new JSONArray();
                a aVar = f7281a;
                aVar.k(jSONArray, jSONObject);
                aVar.n(fArr, aVar.i(jSONObject));
                JSONObject jSONObjectD = aVar.d(jSONObject);
                if (jSONObjectD == null) {
                    return null;
                }
                Intrinsics.checkNotNullExpressionValue(screenName, "screenName");
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "viewTree.toString()");
                aVar.n(fArr, aVar.h(jSONObjectD, jSONArray, screenName, string, lowerCase));
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            Y4.a.a(a.class, th);
            return null;
        }
    }

    public static final String e(String buttonText, String activityName, String appName) {
        if (Y4.a.b(a.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(appName, "appName");
            String str = appName + " | " + activityName + ", " + buttonText;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            return lowerCase;
        } catch (Throwable th) {
            Y4.a.a(a.class, th);
            return null;
        }
    }

    public static final void f(File file) {
        if (Y4.a.b(a.class)) {
            return;
        }
        try {
            try {
                f7285e = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                f7285e = new JSONObject(new String(bArr, AbstractC3930a.f34522a));
                f7282b = F.C(new j("ENGLISH", "1"), new j("GERMAN", "2"), new j("SPANISH", "3"), new j("JAPANESE", "4"));
                f7283c = F.C(new j("VIEW_CONTENT", "0"), new j("SEARCH", "1"), new j("ADD_TO_CART", "2"), new j("ADD_TO_WISHLIST", "3"), new j("INITIATE_CHECKOUT", "4"), new j("ADD_PAYMENT_INFO", "5"), new j("PURCHASE", "6"), new j("LEAD", "7"), new j("COMPLETE_REGISTRATION", PerfUtils.ERRORCODE_ID));
                f7284d = F.C(new j("BUTTON_TEXT", "1"), new j("PAGE_TITLE", "2"), new j("RESOLVED_DOCUMENT_LINK", "3"), new j("BUTTON_ID", "4"));
                f7286f = true;
            } catch (Throwable th) {
                Y4.a.a(a.class, th);
            }
        } catch (Exception unused) {
        }
    }

    public static void j(String event, String str, float[] fArr) {
        boolean zContains;
        boolean zContains2;
        d dVar = d.f7293a;
        int i7 = 0;
        if (Y4.a.b(d.class)) {
            zContains = false;
        } else {
            try {
                Intrinsics.checkNotNullParameter(event, "event");
                zContains = d.f7295c.contains(event);
            } catch (Throwable th) {
                Y4.a.a(d.class, th);
                zContains = false;
            }
        }
        if (zContains) {
            k loggerImpl = new k(v.a(), (String) null);
            Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
            if (Y4.a.b(loggerImpl)) {
                return;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putString("_is_suggested_event", "1");
                bundle.putString("_button_text", str);
                loggerImpl.d(bundle, event);
                return;
            } catch (Throwable th2) {
                Y4.a.a(loggerImpl, th2);
                return;
            }
        }
        d dVar2 = d.f7293a;
        if (Y4.a.b(d.class)) {
            zContains2 = false;
        } else {
            try {
                Intrinsics.checkNotNullParameter(event, "event");
                zContains2 = d.f7296d.contains(event);
            } catch (Throwable th3) {
                Y4.a.a(d.class, th3);
                zContains2 = false;
            }
        }
        if (zContains2) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putString("event_name", event);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb2 = new StringBuilder();
                int length = fArr.length;
                while (i7 < length) {
                    float f5 = fArr[i7];
                    i7++;
                    sb2.append(f5);
                    sb2.append(",");
                }
                jSONObject.put("dense", sb2.toString());
                jSONObject.put("button_text", str);
                bundle2.putString(TtmlNode.TAG_METADATA, jSONObject.toString());
                String str2 = C.j;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{v.b()}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
                C cL = Rb.c.L(null, str3, null, null);
                Intrinsics.checkNotNullParameter(bundle2, "<set-?>");
                cL.f19389d = bundle2;
                cL.c();
            } catch (JSONException unused) {
            }
        }
    }

    public JSONObject d(JSONObject jSONObject) {
        int length;
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                int i7 = 0;
                while (true) {
                    int i9 = i7 + 1;
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i7);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "children.getJSONObject(i)");
                    JSONObject jSONObjectD = d(jSONObject2);
                    if (jSONObjectD != null) {
                        return jSONObjectD;
                    }
                    if (i9 >= length) {
                        break;
                    }
                    i7 = i9;
                }
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
        return null;
    }

    public boolean g(String[] strArr, String[] strArr2) {
        if (Y4.a.b(this)) {
            return false;
        }
        try {
            int length = strArr.length;
            int i7 = 0;
            while (i7 < length) {
                String str = strArr[i7];
                i7++;
                int length2 = strArr2.length;
                int i9 = 0;
                while (i9 < length2) {
                    String str2 = strArr2[i9];
                    i9++;
                    if (u.F(str2, str, false)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return false;
        }
    }

    public float[] h(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i7 = 0; i7 < 30; i7++) {
                fArr[i7] = 0.0f;
            }
            int length = jSONArray.length();
            fArr[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                if (length2 > 0) {
                    int i9 = 0;
                    while (true) {
                        int i10 = i9 + 1;
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "siblings.getJSONObject(i)");
                        if (!Y4.a.b(this)) {
                            try {
                                if (((jSONObject2.optInt("classtypebitmask") & 1) << 5) > 0) {
                                    fArr[9] = fArr[9] + 1.0f;
                                }
                            } catch (Throwable th) {
                                Y4.a.a(this, th);
                            }
                        }
                        if (i10 >= length2) {
                            break;
                        }
                        i9 = i10;
                    }
                }
            } catch (JSONException unused) {
            }
            fArr[13] = -1.0f;
            fArr[14] = -1.0f;
            String str4 = str + '|' + str3;
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            o(jSONObject, sb3, sb2);
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "hintSB.toString()");
            String string2 = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "textSB.toString()");
            fArr[15] = m("COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
            fArr[16] = m("COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            fArr[17] = m("COMPLETE_REGISTRATION", "BUTTON_ID", string) ? 1.0f : 0.0f;
            fArr[18] = u.F(str2, "password", false) ? 1.0f : 0.0f;
            fArr[19] = l("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? 1.0f : 0.0f;
            fArr[20] = l("(?i)(sign in)|login|signIn", str2) ? 1.0f : 0.0f;
            fArr[21] = l("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? 1.0f : 0.0f;
            fArr[22] = m("PURCHASE", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
            fArr[24] = m("PURCHASE", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            fArr[25] = l("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? 1.0f : 0.0f;
            fArr[27] = l("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? 1.0f : 0.0f;
            fArr[28] = m("LEAD", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
            fArr[29] = m("LEAD", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            return fArr;
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return null;
        }
    }

    public float[] i(JSONObject jSONObject) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            int i7 = 0;
            for (int i9 = 0; i9 < 30; i9++) {
                fArr[i9] = 0.0f;
            }
            String strOptString = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
            Intrinsics.checkNotNullExpressionValue(strOptString, "node.optString(TEXT_KEY)");
            String lowerCase = strOptString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "node.optString(HINT_KEY)");
            String lowerCase2 = strOptString2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase()");
            String strOptString3 = jSONObject.optString("classname");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "node.optString(CLASS_NAME_KEY)");
            String lowerCase3 = strOptString3.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "(this as java.lang.String).toLowerCase()");
            int iOptInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (g(new String[]{"$", "amount", "price", "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (g(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (g(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (g(new String[]{AppLovinEventTypes.USER_EXECUTED_SEARCH}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 3 || iOptInt == 2) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (u.F(lowerCase3, "checkbox", false)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (g(new String[]{CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (u.F(lowerCase3, "radio", false) && u.F(lowerCase3, "button", false)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                if (length > 0) {
                    while (true) {
                        int i10 = i7 + 1;
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i7);
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "childViews.getJSONObject(i)");
                        n(fArr, i(jSONObject2));
                        if (i10 >= length) {
                            break;
                        }
                        i7 = i10;
                    }
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public boolean k(JSONArray jSONArray, JSONObject jSONObject) {
        boolean z3;
        if (Y4.a.b(this)) {
            return false;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            int length = jSONArrayOptJSONArray.length();
            if (length > 0) {
                int i7 = 0;
                while (true) {
                    int i9 = i7 + 1;
                    if (jSONArrayOptJSONArray.getJSONObject(i7).optBoolean("is_interacted")) {
                        z3 = true;
                        break;
                    }
                    if (i9 >= length) {
                        break;
                    }
                    i7 = i9;
                }
                z3 = false;
            } else {
                z3 = false;
            }
            boolean z7 = z3;
            JSONArray jSONArray2 = new JSONArray();
            if (z3) {
                int length2 = jSONArrayOptJSONArray.length();
                if (length2 > 0) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i10));
                        if (i11 >= length2) {
                            break;
                        }
                        i10 = i11;
                    }
                }
            } else {
                int length3 = jSONArrayOptJSONArray.length();
                if (length3 > 0) {
                    int i12 = 0;
                    while (true) {
                        int i13 = i12 + 1;
                        JSONObject child = jSONArrayOptJSONArray.getJSONObject(i12);
                        Intrinsics.checkNotNullExpressionValue(child, "child");
                        if (k(jSONArray, child)) {
                            jSONArray2.put(child);
                            z7 = true;
                        }
                        if (i13 >= length3) {
                            break;
                        }
                        i12 = i13;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
            }
            return z7;
        } catch (JSONException unused) {
            return false;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return false;
        }
    }

    public boolean l(String str, String str2) {
        if (Y4.a.b(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    public boolean m(String str, String str2, String str3) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        if (Y4.a.b(this)) {
            return false;
        }
        try {
            JSONObject jSONObject = f7285e;
            String strOptString = null;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rules");
                throw null;
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rulesForLanguage");
            if (jSONObjectOptJSONObject5 == null) {
                jSONObjectOptJSONObject = null;
            } else {
                ?? r42 = f7282b;
                if (r42 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("languageInfo");
                    throw null;
                }
                jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject((String) r42.get("ENGLISH"));
            }
            if (jSONObjectOptJSONObject == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rulesForEvent")) == null) {
                jSONObjectOptJSONObject3 = null;
            } else {
                ?? r12 = f7283c;
                if (r12 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventInfo");
                    throw null;
                }
                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject((String) r12.get(str));
            }
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("positiveRules")) != null) {
                ?? r02 = f7284d;
                if (r02 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("textTypeInfo");
                    throw null;
                }
                strOptString = jSONObjectOptJSONObject4.optString((String) r02.get(str2));
            }
            if (strOptString == null) {
                return false;
            }
            return l(strOptString, str3);
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return false;
        }
    }

    public void n(float[] fArr, float[] fArr2) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            int length = fArr.length - 1;
            if (length < 0) {
                return;
            }
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                fArr[i7] = fArr[i7] + fArr2[i7];
                if (i9 > length) {
                    return;
                } else {
                    i7 = i9;
                }
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public void o(JSONObject jSONObject, StringBuilder sb2, StringBuilder sb3) {
        int length;
        if (Y4.a.b(this)) {
            return;
        }
        try {
            String strOptString = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT, "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "view.optString(TEXT_KEY, \"\")");
            String lowerCase = strOptString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "view.optString(HINT_KEY, \"\")");
            String lowerCase2 = strOptString2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase()");
            if (lowerCase.length() > 0) {
                sb2.append(lowerCase);
                sb2.append(" ");
            }
            if (lowerCase2.length() > 0) {
                sb3.append(lowerCase2);
                sb3.append(" ");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
                return;
            }
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                try {
                    JSONObject currentChildView = jSONArrayOptJSONArray.getJSONObject(i7);
                    Intrinsics.checkNotNullExpressionValue(currentChildView, "currentChildView");
                    o(currentChildView, sb2, sb3);
                } catch (JSONException unused) {
                }
                if (i9 >= length) {
                    return;
                } else {
                    i7 = i9;
                }
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
