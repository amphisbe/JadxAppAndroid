package M4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.v;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5671a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f5672b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f5673c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f5674d = v.a().getPackageName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SharedPreferences f5675e = v.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SharedPreferences f5676f = v.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    public static final ArrayList f(Context context, Object obj) {
        if (Y4.a.b(h.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            h hVar = f5671a;
            return hVar.a(hVar.e(context, "inapp", obj));
        } catch (Throwable th) {
            Y4.a.a(h.class, th);
            return null;
        }
    }

    public final ArrayList a(ArrayList arrayList) {
        SharedPreferences sharedPreferences = f5676f;
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    long j = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (jCurrentTimeMillis - (j / 1000) <= 86400 && !Intrinsics.areEqual(sharedPreferences.getString(string, ""), string2)) {
                        editorEdit.putString(string, string2);
                        arrayList2.add(str);
                    }
                } catch (JSONException unused) {
                }
            }
            editorEdit.apply();
            return arrayList2;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final Class b(Context context, String className) {
        Class<?> clsLoadClass;
        if (Y4.a.b(this)) {
            return null;
        }
        HashMap map = f5673c;
        try {
            Class cls = (Class) map.get(className);
            if (cls != null) {
                return cls;
            }
            if (Y4.a.b(l.class)) {
                clsLoadClass = null;
            } else {
                try {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(className, "className");
                    try {
                        clsLoadClass = context.getClassLoader().loadClass(className);
                    } catch (ClassNotFoundException unused) {
                        clsLoadClass = null;
                    }
                } catch (Throwable th) {
                    Y4.a.a(l.class, th);
                }
            }
            if (clsLoadClass != null) {
                map.put(className, clsLoadClass);
            }
            return clsLoadClass;
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.reflect.Method c(java.lang.Class r7, java.lang.String r8) {
        /*
            r6 = this;
            boolean r0 = Y4.a.b(r6)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.HashMap r0 = M4.h.f5672b     // Catch: java.lang.Throwable -> L34
            java.lang.Object r2 = r0.get(r8)     // Catch: java.lang.Throwable -> L34
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L13
            return r2
        L13:
            int r2 = r8.hashCode()     // Catch: java.lang.Throwable -> L34
            java.lang.Class<android.os.Bundle> r3 = android.os.Bundle.class
            java.lang.String r4 = "TYPE"
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            switch(r2) {
                case -1801122596: goto L6d;
                case -1450694211: goto L5a;
                case -1123215065: goto L4a;
                case -594356707: goto L37;
                case -573310373: goto L21;
                default: goto L20;
            }
        L20:
            goto L75
        L21:
            java.lang.String r2 = "getSkuDetails"
            boolean r2 = r8.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L2a
            goto L75
        L2a:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L34
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r5, r5, r3}     // Catch: java.lang.Throwable -> L34
            goto L80
        L34:
            r7 = move-exception
            goto L9c
        L37:
            java.lang.String r2 = "getPurchaseHistory"
            boolean r2 = r8.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L40
            goto L75
        L40:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L34
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r5, r5, r5, r3}     // Catch: java.lang.Throwable -> L34
            goto L80
        L4a:
            java.lang.String r2 = "asInterface"
            boolean r2 = r8.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L53
            goto L75
        L53:
            java.lang.Class<android.os.IBinder> r2 = android.os.IBinder.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> L34
            goto L80
        L5a:
            java.lang.String r2 = "isBillingSupported"
            boolean r2 = r8.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L63
            goto L75
        L63:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L34
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r5, r5}     // Catch: java.lang.Throwable -> L34
            goto L80
        L6d:
            java.lang.String r2 = "getPurchases"
            boolean r2 = r8.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L77
        L75:
            r2 = r1
            goto L80
        L77:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L34
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r5, r5, r5}     // Catch: java.lang.Throwable -> L34
        L80:
            if (r2 != 0) goto L8b
            java.lang.Class[] r2 = new java.lang.Class[]{r1}     // Catch: java.lang.Throwable -> L34
            java.lang.reflect.Method r7 = M4.l.m(r7, r8, r2)     // Catch: java.lang.Throwable -> L34
            goto L96
        L8b:
            int r3 = r2.length     // Catch: java.lang.Throwable -> L34
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = (java.lang.Class[]) r2     // Catch: java.lang.Throwable -> L34
            java.lang.reflect.Method r7 = M4.l.m(r7, r8, r2)     // Catch: java.lang.Throwable -> L34
        L96:
            if (r7 == 0) goto L9b
            r0.put(r8, r7)     // Catch: java.lang.Throwable -> L34
        L9b:
            return r7
        L9c:
            Y4.a.a(r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.h.c(java.lang.Class, java.lang.String):java.lang.reflect.Method");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList d(android.content.Context r21, java.lang.Object r22) {
        /*
            r20 = this;
            r7 = r20
            java.lang.String r0 = "inapp"
            boolean r1 = Y4.a.b(r20)
            r8 = 0
            if (r1 == 0) goto Lc
            return r8
        Lc:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L87
            r9.<init>()     // Catch: java.lang.Throwable -> L87
            r10 = r21
            r11 = r22
            boolean r1 = r7.i(r10, r0, r11)     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L9c
            r1 = 0
            r12 = r1
            r13 = r12
            r1 = r8
        L1f:
            r2 = 6
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r3 = M4.h.f5674d     // Catch: java.lang.Throwable -> L87
            android.os.Bundle r4 = new android.os.Bundle     // Catch: java.lang.Throwable -> L87
            r4.<init>()     // Catch: java.lang.Throwable -> L87
            java.lang.Object[] r6 = new java.lang.Object[]{r2, r3, r0, r1, r4}     // Catch: java.lang.Throwable -> L87
            java.lang.String r3 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r4 = "getPurchaseHistory"
            r1 = r20
            r2 = r21
            r5 = r22
            java.lang.Object r1 = r1.h(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L90
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L87
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            android.os.Bundle r1 = (android.os.Bundle) r1     // Catch: java.lang.Throwable -> L87
            java.lang.String r6 = "RESPONSE_CODE"
            int r6 = r1.getInt(r6)     // Catch: java.lang.Throwable -> L87
            if (r6 != 0) goto L90
            java.lang.String r6 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r6 = r1.getStringArrayList(r6)     // Catch: java.lang.Throwable -> L87
            if (r6 != 0) goto L59
            goto L90
        L59:
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L87
        L5d:
            boolean r14 = r6.hasNext()     // Catch: java.lang.Throwable -> L87
            if (r14 == 0) goto L89
            java.lang.Object r14 = r6.next()     // Catch: java.lang.Throwable -> L87
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Throwable -> L87
            org.json.JSONObject r15 = new org.json.JSONObject     // Catch: org.json.JSONException -> L85 java.lang.Throwable -> L87
            r15.<init>(r14)     // Catch: org.json.JSONException -> L85 java.lang.Throwable -> L87
            java.lang.String r8 = "purchaseTime"
            long r16 = r15.getLong(r8)     // Catch: org.json.JSONException -> L85 java.lang.Throwable -> L87
            long r16 = r16 / r4
            long r16 = r2 - r16
            r18 = 1200(0x4b0, double:5.93E-321)
            int r8 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r8 <= 0) goto L80
            r13 = 1
            goto L89
        L80:
            r9.add(r14)     // Catch: org.json.JSONException -> L85 java.lang.Throwable -> L87
            int r12 = r12 + 1
        L85:
            r8 = 0
            goto L5d
        L87:
            r0 = move-exception
            goto L9d
        L89:
            java.lang.String r2 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r1 = r1.getString(r2)     // Catch: java.lang.Throwable -> L87
            goto L91
        L90:
            r1 = 0
        L91:
            r2 = 30
            if (r12 >= r2) goto L9c
            if (r1 == 0) goto L9c
            if (r13 == 0) goto L9a
            goto L9c
        L9a:
            r8 = 0
            goto L1f
        L9c:
            return r9
        L9d:
            Y4.a.a(r7, r0)
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.h.d(android.content.Context, java.lang.Object):java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList e(android.content.Context r13, java.lang.String r14, java.lang.Object r15) {
        /*
            r12 = this;
            boolean r0 = Y4.a.b(r12)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L51
            r0.<init>()     // Catch: java.lang.Throwable -> L51
            if (r15 != 0) goto L10
            return r0
        L10:
            boolean r2 = r12.i(r13, r14, r15)     // Catch: java.lang.Throwable -> L51
            if (r2 == 0) goto L5a
            r2 = 0
            r3 = r1
        L18:
            r4 = 3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = M4.h.f5674d     // Catch: java.lang.Throwable -> L51
            java.lang.Object[] r11 = new java.lang.Object[]{r4, r5, r14, r3}     // Catch: java.lang.Throwable -> L51
            java.lang.String r8 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r9 = "getPurchases"
            r6 = r12
            r7 = r13
            r10 = r15
            java.lang.Object r3 = r6.h(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L51
            if (r3 == 0) goto L53
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = "RESPONSE_CODE"
            int r4 = r3.getInt(r4)     // Catch: java.lang.Throwable -> L51
            if (r4 != 0) goto L53
            java.lang.String r4 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r4 = r3.getStringArrayList(r4)     // Catch: java.lang.Throwable -> L51
            if (r4 == 0) goto L5a
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L51
            int r2 = r2 + r5
            r0.addAll(r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r3 = r3.getString(r4)     // Catch: java.lang.Throwable -> L51
            goto L54
        L51:
            r13 = move-exception
            goto L5b
        L53:
            r3 = r1
        L54:
            r4 = 30
            if (r2 >= r4) goto L5a
            if (r3 != 0) goto L18
        L5a:
            return r0
        L5b:
            Y4.a.a(r12, r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.h.e(android.content.Context, java.lang.String, java.lang.Object):java.util.ArrayList");
    }

    public final LinkedHashMap g(Context context, ArrayList arrayList, Object obj, boolean z3) {
        int size;
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                Object objH = h(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, new Object[]{3, f5674d, z3 ? "subs" : "inapp", bundle});
                if (objH != null) {
                    Bundle bundle2 = (Bundle) objH;
                    if (bundle2.getInt("RESPONSE_CODE") == 0) {
                        ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList != null && arrayList.size() == stringArrayList.size() && arrayList.size() - 1 >= 0) {
                            int i7 = 0;
                            while (true) {
                                int i9 = i7 + 1;
                                Object obj2 = arrayList.get(i7);
                                Intrinsics.checkNotNullExpressionValue(obj2, "skuList[i]");
                                String str = stringArrayList.get(i7);
                                Intrinsics.checkNotNullExpressionValue(str, "skuDetailsList[i]");
                                linkedHashMap.put(obj2, str);
                                if (i9 > size) {
                                    break;
                                }
                                i7 = i9;
                            }
                        }
                        k(linkedHashMap);
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final Object h(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodC;
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            Class clsB = b(context, str);
            if (clsB == null || (methodC = c(clsB, str2)) == null) {
                return null;
            }
            return l.s(clsB, methodC, obj, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final boolean i(Context context, String str, Object obj) {
        if (Y4.a.b(this) || obj == null) {
            return false;
        }
        try {
            Object objH = h(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, f5674d, str});
            if (objH != null) {
                return ((Integer) objH).intValue() == 0;
            }
            return false;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return false;
        }
    }

    public final LinkedHashMap j(ArrayList arrayList) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String sku = (String) it.next();
                String string = f5675e.getString(sku, null);
                if (string != null) {
                    List listD0 = u.d0(string, new String[]{";"}, 2, 2);
                    if (jCurrentTimeMillis - Long.parseLong((String) listD0.get(0)) < 43200) {
                        Intrinsics.checkNotNullExpressionValue(sku, "sku");
                        linkedHashMap.put(sku, listD0.get(1));
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final void k(LinkedHashMap linkedHashMap) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorEdit = f5675e.edit();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                editorEdit.putString((String) entry.getKey(), jCurrentTimeMillis + ';' + ((String) entry.getValue()));
            }
            editorEdit.apply();
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
