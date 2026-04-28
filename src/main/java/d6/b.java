package D6;

import A0.u;
import android.text.TextUtils;
import android.util.Log;
import c7.m;
import com.applovin.impl.N;
import com.google.gson.t;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1479b;

    public /* synthetic */ b(String str, int i7, boolean z3) {
        this.f1478a = i7;
        this.f1479b = str;
    }

    public static void a(com.facebook.applinks.a aVar, g gVar) {
        b(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", gVar.f1497a);
        b(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        b(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", "19.3.0");
        b(aVar, "Accept", "application/json");
        b(aVar, "X-CRASHLYTICS-DEVICE-MODEL", gVar.f1498b);
        b(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", gVar.f1499c);
        b(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", gVar.f1500d);
        b(aVar, "X-CRASHLYTICS-INSTALLATION-ID", gVar.f1501e.c().f38211a);
    }

    public static void b(com.facebook.applinks.a aVar, String str, String str2) {
        if (str2 != null) {
            ((HashMap) aVar.f19559d).put(str, str2);
        }
    }

    public static HashMap c(g gVar) {
        HashMap map = new HashMap();
        map.put("build_version", gVar.f1504h);
        map.put("display_version", gVar.f1503g);
        map.put("source", Integer.toString(gVar.f1505i));
        String str = gVar.f1502f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public static b e(u uVar) {
        String str;
        uVar.z(2);
        int iO = uVar.o();
        int i7 = iO >> 1;
        int iO2 = ((uVar.o() >> 3) & 31) | ((iO & 1) << 5);
        if (i7 == 4 || i7 == 5 || i7 == 7) {
            str = "dvhe";
        } else if (i7 == 8) {
            str = "hev1";
        } else {
            if (i7 != 9) {
                return null;
            }
            str = "avc3";
        }
        String str2 = iO2 < 10 ? ".0" : ".";
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 24);
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i7);
        sb2.append(str2);
        sb2.append(iO2);
        return new b(sb2.toString(), 1, false);
    }

    @Override // c7.m
    public Object construct() {
        switch (this.f1478a) {
            case 3:
                throw new t(this.f1479b);
            default:
                throw new t(this.f1479b);
        }
    }

    public JSONObject d(A6.a aVar) {
        StringBuilder sb2 = new StringBuilder("Settings response code was: ");
        int i7 = aVar.f237c;
        sb2.append(i7);
        String string = sb2.toString();
        s6.b bVar = s6.b.f37253a;
        bVar.f(string);
        String str = this.f1479b;
        if (i7 != 200 && i7 != 201 && i7 != 202 && i7 != 203) {
            String strJ = N.j(i7, "Settings request failed; (status: ", ") from ", str);
            if (!bVar.b(6)) {
                return null;
            }
            Log.e("FirebaseCrashlytics", strJ, null);
            return null;
        }
        String str2 = aVar.f236b;
        try {
            return new JSONObject(str2);
        } catch (Exception e2) {
            bVar.g("Failed to parse settings JSON from " + str, e2);
            bVar.g("Settings response " + str2, null);
            return null;
        }
    }

    public String toString() {
        switch (this.f1478a) {
            case 5:
                return this.f1479b;
            default:
                return super.toString();
        }
    }

    public b(String name, int i7) {
        this.f1478a = i7;
        switch (i7) {
            case 5:
                Intrinsics.checkNotNullParameter(name, "name");
                this.f1479b = name;
                break;
            default:
                this.f1479b = Z1.a.l("UnityScar", name);
                break;
        }
    }

    public b(String str, N6.e eVar) {
        this.f1478a = 0;
        if (str != null) {
            this.f1479b = str;
            return;
        }
        throw new IllegalArgumentException("url must not be null.");
    }
}
