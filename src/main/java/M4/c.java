package M4;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.L;
import com.facebook.internal.A;
import com.facebook.internal.x;
import com.facebook.v;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f5637a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f5638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f5639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f5640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static b f5641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Intent f5642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object f5643g;

    public static final void a(Context context, ArrayList arrayList, boolean z3) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList<String> skuList = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String purchase = (String) it.next();
            try {
                String sku = new JSONObject(purchase).getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                Intrinsics.checkNotNullExpressionValue(sku, "sku");
                Intrinsics.checkNotNullExpressionValue(purchase, "purchase");
                map.put(sku, purchase);
                skuList.add(sku);
            } catch (JSONException e2) {
                Log.e("M4.c", "Error parsing in-app purchase data.", e2);
            }
        }
        h hVar = h.f5671a;
        Object obj = f5643g;
        LinkedHashMap linkedHashMap = null;
        if (!Y4.a.b(h.class)) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(skuList, "skuList");
                h hVar2 = h.f5671a;
                LinkedHashMap linkedHashMapJ = hVar2.j(skuList);
                ArrayList arrayList2 = new ArrayList();
                for (String str : skuList) {
                    if (!linkedHashMapJ.containsKey(str)) {
                        arrayList2.add(str);
                    }
                }
                linkedHashMapJ.putAll(hVar2.g(context, arrayList2, obj, z3));
                linkedHashMap = linkedHashMapJ;
            } catch (Throwable th) {
                Y4.a.a(h.class, th);
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            String str4 = (String) map.get(str2);
            if (str4 != null) {
                O4.h.a(str4, str3, z3);
            }
        }
    }

    public static final void b() {
        if (f5638b == null) {
            Boolean boolValueOf = Boolean.valueOf(l.l("com.android.vending.billing.IInAppBillingService$Stub") != null);
            f5638b = boolValueOf;
            if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                f5639c = Boolean.valueOf(l.l("com.android.billingclient.api.ProxyBillingActivity") != null);
                h hVar = h.f5671a;
                if (!Y4.a.b(h.class)) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences sharedPreferences = h.f5675e;
                        long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
                        if (j == 0) {
                            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        } else if (jCurrentTimeMillis - j > 604800) {
                            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        }
                    } catch (Throwable th) {
                        Y4.a.a(h.class, th);
                    }
                }
                Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
                Intrinsics.checkNotNullExpressionValue(intent, "Intent(\"com.android.vending.billing.InAppBillingService.BIND\")\n            .setPackage(\"com.android.vending\")");
                f5642f = intent;
                f5640d = new a();
                f5641e = new b();
            }
        }
        if (Intrinsics.areEqual(f5638b, Boolean.FALSE)) {
            return;
        }
        Z6.a aVar = O4.h.f6138a;
        x xVarB = A.b(v.b());
        if (xVarB != null && L.c() && xVarB.f19757f && f5637a.compareAndSet(false, true)) {
            Context contextA = v.a();
            if (contextA instanceof Application) {
                Application application = (Application) contextA;
                b bVar = f5641e;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callbacks");
                    throw null;
                }
                application.registerActivityLifecycleCallbacks(bVar);
                Intent intent2 = f5642f;
                if (intent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("intent");
                    throw null;
                }
                a aVar2 = f5640d;
                if (aVar2 != null) {
                    contextA.bindService(intent2, aVar2, 1);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("serviceConnection");
                    throw null;
                }
            }
        }
    }
}
