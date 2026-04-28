package com.bytedance.sdk.shortplay.a;

import Pb.AbstractC0616y;
import Pb.I;
import Pb.InterfaceC0602j;
import Pb.InterfaceC0603k;
import Pb.InterfaceC0615x;
import Pb.J;
import Pb.M;
import Pb.N;
import Pb.P;
import Pb.V;
import Pb.X;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.pglcrypt.MVCryptUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.shortplay.a.b;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f18887a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile k f18888c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final N f18889b;

    public interface a extends b<JSONObject> {
    }

    public interface b<T> {
        void a(IOException iOException);

        boolean a(X x3, T t10);
    }

    public interface c extends b<String> {
    }

    public enum d {
        LIST("list"),
        SEARCH(AppLovinEventTypes.USER_EXECUTED_SEARCH),
        DETAIL("detail"),
        CATEGORY("category");


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f18906e;

        d(String str) {
            this.f18906e = str;
        }
    }

    static {
        Pattern pattern = J.f6422d;
        f18887a = I.b("application/json;charset=utf-8");
    }

    private k() {
        M m3 = new M();
        TimeUnit unit = TimeUnit.SECONDS;
        Intrinsics.checkNotNullParameter(unit, "unit");
        m3.f6459w = Qb.c.b(10L, unit);
        m3.b(10L, unit);
        m3.d(10L, unit);
        m3.f(10L, unit);
        m3.a(new com.bytedance.sdk.shortplay.a.b.a());
        InterfaceC0615x eventListenerFactory = new InterfaceC0615x() { // from class: com.bytedance.sdk.shortplay.a.k.1
            @Override // Pb.InterfaceC0615x
            @NonNull
            public final AbstractC0616y create(@NonNull InterfaceC0602j interfaceC0602j) {
                return new com.bytedance.sdk.shortplay.a.b.c();
            }
        };
        Intrinsics.checkNotNullParameter(eventListenerFactory, "eventListenerFactory");
        m3.f6443e = eventListenerFactory;
        this.f18889b = new N(m3);
    }

    public static k a() {
        if (f18888c == null) {
            synchronized (k.class) {
                try {
                    if (f18888c == null) {
                        f18888c = new k();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18888c;
    }

    public static String a(String str) {
        return AbstractC3879d.m(com.bytedance.sdk.shortplay.a.d.a.a("app_request_host", "https://api.bytedrama.com"), str);
    }

    public static String a(String str, String str2, String str3) throws JSONException {
        byte[] bArrB;
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
        int iOptInt = jSONObject.optInt("cypher", -1);
        if (iOptInt == 4) {
            MVCryptUtils.a();
            Object obj = MVCryptUtils.a(string).second;
            return obj != null ? (String) obj : "";
        }
        if (iOptInt == 0) {
            return string;
        }
        g.b(str + ", " + str2 + "/" + str3);
        return (TextUtils.isEmpty(str2) || (bArrB = com.bytedance.sdk.shortplay.a.a.b(Base64.decode(string, 0), h.a(str2))) == null) ? str : new String(bArrB);
    }

    @Nullable
    public static String a(JSONObject jSONObject, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strEncodeToString = Base64.encodeToString(com.bytedance.sdk.shortplay.a.a.a(jSONObject.toString().getBytes(), h.a(str)), 0);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, strEncodeToString);
            return jSONObject2.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    @Nullable
    public static JSONObject a(JSONObject jSONObject) {
        Object obj;
        try {
            MVCryptUtils.a();
            Pair<Integer, JSONObject> pairA = MVCryptUtils.a(jSONObject);
            if (((Integer) pairA.first).intValue() != 0 || (obj = pairA.second) == null) {
                return null;
            }
            return (JSONObject) obj;
        } catch (Throwable th) {
            e.a("", th);
            return null;
        }
    }

    public final void a(String str, JSONObject jSONObject, a aVar, d dVar) {
        a(str, jSONObject, aVar, true, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final JSONObject jSONObject, final a aVar, final boolean z3, final d dVar) {
        String string;
        final String str2;
        JSONObject jSONObjectA;
        final String str3 = l.b().appId;
        Uri uriBuild = Uri.parse(a(str)).buildUpon().appendQueryParameter(MBridgeConstans.APP_ID, str3).build();
        P p7 = new P();
        p7.j(uriBuild.toString());
        if (!z3 || (jSONObjectA = a(jSONObject)) == null) {
            string = null;
        } else {
            p7.d("x-pgli18n", "4");
            string = jSONObjectA.toString();
        }
        if (string == null) {
            String strA = h.a();
            String strA2 = a(jSONObject, strA);
            p7.d("Salt", strA);
            g.b(strA2 + ", " + strA + "/" + str3);
            str2 = strA;
            string = strA2;
        } else {
            str2 = "";
        }
        if (string == null) {
            string = jSONObject.toString();
        }
        p7.d("sdk-version", PSSDK.getVersion());
        p7.d("os", "android");
        p7.g(V.create(string, f18887a));
        if (dVar == d.LIST || dVar == d.DETAIL || dVar == d.SEARCH || dVar == d.CATEGORY) {
            p7.i(com.bytedance.sdk.shortplay.a.b.b.class, new com.bytedance.sdk.shortplay.a.b.b(dVar.f18906e, jSONObject));
        }
        String strB = o.b();
        if (!TextUtils.isEmpty(strB)) {
            p7.d("accesstoken", strB);
        }
        this.f18889b.b(p7.b()).c(new InterfaceC0603k() { // from class: com.bytedance.sdk.shortplay.a.k.2
            @Override // Pb.InterfaceC0603k
            public final void onFailure(@NonNull InterfaceC0602j interfaceC0602j, @NonNull IOException iOException) {
                aVar.a(iOException);
            }

            @Override // Pb.InterfaceC0603k
            public final void onResponse(@NonNull InterfaceC0602j interfaceC0602j, @NonNull X x3) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    int i7 = x3.f6531d;
                    if (i7 != 200) {
                        aVar2.a(new IOException("response httpCode is ".concat(String.valueOf(i7))));
                        return;
                    }
                    try {
                        String strString = x3.f6534g.string();
                        String strA3 = k.a(strString, str2, str3);
                        if (strA3 == null) {
                            aVar.a(new IOException("response body is null"));
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject(strA3);
                        if (z3) {
                            int iOptInt = jSONObject2.optInt(Module.ResponseKey.Code);
                            String strOptString = jSONObject2.optString(PglCryptUtils.KEY_MESSAGE);
                            if (iOptInt == 10014 || iOptInt == 10015) {
                                com.bytedance.sdk.shortplay.a.d.a(x3, iOptInt, strOptString);
                                k.this.a(str, jSONObject, aVar, false, dVar);
                                return;
                            }
                        }
                        if (aVar.a(x3, jSONObject2)) {
                            com.bytedance.sdk.shortplay.a.b.a.a().a(x3, strString);
                        }
                    } catch (Throwable th) {
                        b.InterfaceC0155b interfaceC0155b = com.bytedance.sdk.shortplay.a.b.f18739b;
                        if (interfaceC0155b != null) {
                            interfaceC0155b.a("response parse fail", "NetClient", th);
                        } else {
                            com.bytedance.sdk.shortplay.a.b.f18740c = new b.a("response parse fail", "NetClient", th);
                        }
                        aVar.a(new IOException(th));
                    }
                }
            }
        });
    }
}
