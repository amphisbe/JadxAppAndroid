package com.kwai.network.a;

import androidx.annotation.Nullable;
import com.kwai.network.a.c0;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class s5 extends u5 {
    public c0.c a(String str) {
        this.f23369e = str;
        try {
            new JSONObject(this.f23369e);
            return this;
        } catch (JSONException unused) {
            throw new RuntimeException("Only JSON content is accepted");
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|52|3|(1:5)(10:7|(1:9)|48|11|12|13|(2:20|(1:22)(2:25|(2:50|27)(1:31)))|(3:35|(4:38|(1:58)(3:55|42|59)|56|36)|53)|45|46)|6|48|11|12|13|(4:16|18|20|(0)(0))|(4:33|35|(1:36)|53)|45|46) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ac, code lost:
    
        com.kwai.network.a.gc.a("NetworkService", "commonRequest params failed.", r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:11:0x0026, B:13:0x002e, B:16:0x0034, B:18:0x003a, B:20:0x0042, B:22:0x004d, B:25:0x0052, B:27:0x005c, B:31:0x006d, B:30:0x0063, B:33:0x0072, B:35:0x0078, B:36:0x0080, B:38:0x0086, B:40:0x0098, B:42:0x009e), top: B:48:0x0026, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052 A[Catch: Exception -> 0x0050, TRY_LEAVE, TryCatch #0 {Exception -> 0x0050, blocks: (B:11:0x0026, B:13:0x002e, B:16:0x0034, B:18:0x003a, B:20:0x0042, B:22:0x004d, B:25:0x0052, B:27:0x005c, B:31:0x006d, B:30:0x0063, B:33:0x0072, B:35:0x0078, B:36:0x0080, B:38:0x0086, B:40:0x0098, B:42:0x009e), top: B:48:0x0026, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0086 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:11:0x0026, B:13:0x002e, B:16:0x0034, B:18:0x003a, B:20:0x0042, B:22:0x004d, B:25:0x0052, B:27:0x005c, B:31:0x006d, B:30:0x0063, B:33:0x0072, B:35:0x0078, B:36:0x0080, B:38:0x0086, B:40:0x0098, B:42:0x009e), top: B:48:0x0026, inners: #1 }] */
    @Override // com.kwai.network.a.c0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String c() {
        /*
            r7 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = r7.f23369e     // Catch: java.lang.Exception -> L26
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L26
            if (r1 != 0) goto L16
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L26
            java.lang.String r2 = r7.f23369e     // Catch: java.lang.Exception -> L26
            r1.<init>(r2)     // Catch: java.lang.Exception -> L26
        L14:
            r0 = r1
            goto L26
        L16:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r7.f23367c     // Catch: java.lang.Exception -> L26
            int r1 = r1.size()     // Catch: java.lang.Exception -> L26
            if (r1 <= 0) goto L26
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L26
            java.util.Map<java.lang.String, java.lang.Object> r2 = r7.f23367c     // Catch: java.lang.Exception -> L26
            r1.<init>(r2)     // Catch: java.lang.Exception -> L26
            goto L14
        L26:
            java.util.Map r1 = com.kwai.network.a.r5.a()     // Catch: java.lang.Exception -> L50
            java.lang.String r2 = "ifa"
            java.lang.String r3 = "device"
            boolean r4 = com.kwai.network.a.r5.f23173c     // Catch: java.lang.Exception -> L50
            if (r4 != 0) goto L70
            if (r1 == 0) goto L70
            boolean r4 = r1.containsKey(r3)     // Catch: java.lang.Exception -> L50
            if (r4 == 0) goto L70
            java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Exception -> L50
            org.json.JSONObject r3 = (org.json.JSONObject) r3     // Catch: java.lang.Exception -> L50
            if (r3 == 0) goto L70
            java.lang.String r4 = r3.optString(r2)     // Catch: java.lang.Exception -> L50
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L50
            r5 = 1
            if (r4 != 0) goto L52
            com.kwai.network.a.r5.f23173c = r5     // Catch: java.lang.Exception -> L50
            goto L70
        L50:
            r1 = move-exception
            goto Lac
        L52:
            java.lang.String r4 = com.kwai.network.a.n5.a()     // Catch: java.lang.Exception -> L50
            boolean r6 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L50
            if (r6 != 0) goto L6d
            r3.put(r2, r4)     // Catch: java.lang.Exception -> L50 org.json.JSONException -> L62
            com.kwai.network.a.r5.f23173c = r5     // Catch: java.lang.Exception -> L50 org.json.JSONException -> L62
            goto L70
        L62:
            r2 = move-exception
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Exception -> L50
            java.lang.String r3 = "tryUpdateIfa"
            com.kwai.network.a.gc.a(r3, r2)     // Catch: java.lang.Exception -> L50
            goto L70
        L6d:
            com.kwai.network.a.c7.b()     // Catch: java.lang.Exception -> L50
        L70:
            if (r1 == 0) goto Lb3
            int r2 = r1.size()     // Catch: java.lang.Exception -> L50
            if (r2 <= 0) goto Lb3
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Exception -> L50
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L50
        L80:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> L50
            if (r2 == 0) goto Lb3
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> L50
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Exception -> L50
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Exception -> L50
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L50
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L50
            if (r3 != 0) goto L80
            java.lang.Object r3 = r2.getValue()     // Catch: java.lang.Exception -> L50
            if (r3 == 0) goto L80
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Exception -> L50
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L50
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L50
            r0.put(r3, r2)     // Catch: java.lang.Exception -> L50
            goto L80
        Lac:
            java.lang.String r2 = "NetworkService"
            java.lang.String r3 = "commonRequest params failed."
            com.kwai.network.a.gc.a(r2, r3, r1)
        Lb3:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.s5.c():java.lang.String");
    }

    @Override // com.kwai.network.a.u5, com.kwai.network.a.c0.c
    @Nullable
    public List<String> a() {
        return x5.f23674a;
    }
}
