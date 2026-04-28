package com.facebook;

import K9.AbstractC0528l;
import android.net.Uri;
import android.os.Bundle;
import com.applovin.impl.N;
import com.facebook.internal.AbstractC3003j;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class C {
    public static final String j;
    public static final Pattern k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile String f19385l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1135a f19386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f19388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f19389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f19390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z f19392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public G f19393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19394i;

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        StringBuilder sb2 = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        if (iNextInt > 0) {
            int i7 = 0;
            do {
                i7++;
                sb2.append(charArray[secureRandom.nextInt(charArray.length)]);
            } while (i7 < iNextInt);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        j = string;
        k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public C(C1135a c1135a, String str, Bundle bundle, G g10, z zVar) {
        this.f19386a = c1135a;
        this.f19387b = str;
        this.f19391f = null;
        j(zVar);
        this.f19393h = g10 == null ? G.f19420a : g10;
        if (bundle != null) {
            this.f19389d = new Bundle(bundle);
        } else {
            this.f19389d = new Bundle();
        }
        this.f19391f = v.d();
    }

    public static String f() {
        String strB = v.b();
        AbstractC3003j.l();
        String str = v.f19957f;
        if (str == null) {
            throw new p("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        if (strB.length() <= 0 || str.length() <= 0) {
            return null;
        }
        return strB + '|' + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r6 = this;
            android.os.Bundle r0 = r6.f19389d
            java.lang.String r1 = r6.e()
            r2 = 0
            if (r1 != 0) goto Lb
            r3 = r2
            goto L11
        Lb:
            java.lang.String r3 = "|"
            boolean r3 = mb.u.F(r1, r3, r2)
        L11:
            java.lang.String r4 = "access_token"
            if (r1 == 0) goto L26
            java.lang.String r5 = "IG"
            boolean r1 = mb.u.g0(r1, r5, r2)
            if (r1 == 0) goto L26
            if (r3 != 0) goto L26
            boolean r1 = r6.i()
            if (r1 == 0) goto L26
            goto L3d
        L26:
            java.lang.String r1 = com.facebook.v.e()
            java.lang.String r2 = "instagram.com"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 1
            if (r1 != 0) goto L34
            goto L39
        L34:
            boolean r1 = r6.i()
            r2 = r2 ^ r1
        L39:
            if (r2 != 0) goto L45
            if (r3 != 0) goto L45
        L3d:
            java.lang.String r1 = f()
            r0.putString(r4, r1)
            goto L4e
        L45:
            java.lang.String r1 = r6.e()
            if (r1 == 0) goto L4e
            r0.putString(r4, r1)
        L4e:
            boolean r1 = r0.containsKey(r4)
            if (r1 != 0) goto L73
            com.facebook.v r1 = com.facebook.v.f19952a
            com.facebook.internal.AbstractC3003j.l()
            java.lang.String r1 = com.facebook.v.f19957f
            if (r1 == 0) goto L6b
            boolean r1 = com.facebook.internal.L.D(r1)
            if (r1 == 0) goto L73
            java.lang.String r1 = "C"
            java.lang.String r2 = "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change."
            android.util.Log.w(r1, r2)
            goto L73
        L6b:
            com.facebook.p r0 = new com.facebook.p
            java.lang.String r1 = "A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information."
            r0.<init>(r1)
            throw r0
        L73:
            java.lang.String r1 = "sdk"
            java.lang.String r2 = "android"
            r0.putString(r1, r2)
            java.lang.String r1 = "format"
            java.lang.String r2 = "json"
            r0.putString(r1, r2)
            com.facebook.v r0 = com.facebook.v.f19952a
            com.facebook.H r0 = com.facebook.H.f19429g
            com.facebook.v.h(r0)
            com.facebook.H r0 = com.facebook.H.f19428f
            com.facebook.v.h(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.C.a():void");
    }

    public final String b(String str, boolean z3) {
        if (!z3 && this.f19393h == G.f19421b) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f19389d.keySet()) {
            Object obj = this.f19389d.get(str2);
            if (obj == null) {
                obj = "";
            }
            if (Rb.c.J(obj)) {
                builderBuildUpon.appendQueryParameter(str2, Rb.c.u(obj).toString());
            } else if (this.f19393h != G.f19420a) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
                throw new IllegalArgumentException(str3);
            }
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.toString()");
        return string;
    }

    public final F c() throws Throwable {
        Intrinsics.checkNotNullParameter(this, "request");
        C[] requests = {this};
        Intrinsics.checkNotNullParameter(requests, "requests");
        List requests2 = AbstractC0528l.F0(requests);
        Intrinsics.checkNotNullParameter(requests2, "requests");
        ArrayList arrayListB = Rb.c.B(new E(requests2));
        if (arrayListB.size() == 1) {
            return (F) arrayListB.get(0);
        }
        throw new p("invalid state: expected a single response");
    }

    public final D d() {
        C[] requests = {this};
        Intrinsics.checkNotNullParameter(requests, "requests");
        List requests2 = AbstractC0528l.F0(requests);
        Intrinsics.checkNotNullParameter(requests2, "requests");
        E requests3 = new E(requests2);
        Intrinsics.checkNotNullParameter(requests3, "requests");
        AbstractC3003j.i(requests3);
        D d9 = new D(requests3);
        d9.executeOnExecutor(v.c(), new Void[0]);
        return d9;
    }

    public final String e() {
        C1135a c1135a = this.f19386a;
        if (c1135a != null) {
            if (!this.f19389d.containsKey("access_token")) {
                B8.c cVar = com.facebook.internal.E.f19623c;
                String str = c1135a.f19460e;
                cVar.t(str);
                return str;
            }
        } else if (!this.f19389d.containsKey("access_token")) {
            return f();
        }
        return this.f19389d.getString("access_token");
    }

    public final String g() {
        String strM;
        String str;
        if (this.f19393h == G.f19421b && (str = this.f19387b) != null && mb.u.H(str, "/videos", false)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            strM = N.m("https://graph-video.%s", "java.lang.String.format(format, *args)", 1, new Object[]{v.e()});
        } else {
            String subdomain = v.e();
            Intrinsics.checkNotNullParameter(subdomain, "subdomain");
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            strM = N.m("https://graph.%s", "java.lang.String.format(format, *args)", 1, new Object[]{subdomain});
        }
        String strH = h(strM);
        a();
        return b(strH, false);
    }

    public final String h(String str) {
        if (!(!Intrinsics.areEqual(v.e(), "instagram.com") ? true : !i())) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = N.m("https://graph.%s", "java.lang.String.format(format, *args)", 1, new Object[]{v.f19966q});
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String strM = this.f19387b;
        if (!k.matcher(strM).matches()) {
            strM = N.m("%s/%s", "java.lang.String.format(format, *args)", 2, new Object[]{this.f19391f, strM});
        }
        return N.m("%s/%s", "java.lang.String.format(format, *args)", 2, new Object[]{str, strM});
    }

    public final boolean i() {
        String str = this.f19387b;
        if (str == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder("^/?");
        sb2.append(v.b());
        sb2.append("/?.*");
        return this.f19394i || Pattern.matches(sb2.toString(), str) || Pattern.matches("^/?app/?.*", str);
    }

    public final void j(z zVar) {
        v vVar = v.f19952a;
        v.h(H.f19429g);
        v.h(H.f19428f);
        this.f19392g = zVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.f19386a;
        if (obj == null) {
            obj = "null";
        }
        sb2.append(obj);
        sb2.append(", graphPath: ");
        sb2.append(this.f19387b);
        sb2.append(", graphObject: ");
        sb2.append(this.f19388c);
        sb2.append(", httpMethod: ");
        sb2.append(this.f19393h);
        sb2.append(", parameters: ");
        sb2.append(this.f19389d);
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder()\n        .append(\"{Request: \")\n        .append(\" accessToken: \")\n        .append(if (accessToken == null) \"null\" else accessToken)\n        .append(\", graphPath: \")\n        .append(graphPath)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", httpMethod: \")\n        .append(httpMethod)\n        .append(\", parameters: \")\n        .append(parameters)\n        .append(\"}\")\n        .toString()");
        return string;
    }
}
