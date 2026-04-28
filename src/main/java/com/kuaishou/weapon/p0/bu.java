package com.kuaishou.weapon.p0;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class bu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f21146d = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21149c;

    public bu(Context context, int i7, boolean z3) {
        this.f21147a = context;
        this.f21148b = z3;
        this.f21149c = i7;
    }

    public String a(String str) {
        try {
            synchronized (f21146d) {
                try {
                    JSONObject jSONObjectA = new ck(str, ci.j).a(this.f21147a);
                    if (jSONObjectA == null) {
                        return null;
                    }
                    JSONObject jSONObjectA2 = a();
                    if (jSONObjectA2 == null) {
                        return null;
                    }
                    jSONObjectA.put("module_section", jSONObjectA2);
                    return jSONObjectA.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x04d4 A[Catch: all -> 0x0537, TRY_ENTER, TryCatch #2 {all -> 0x0537, blocks: (B:161:0x0379, B:163:0x0381, B:164:0x0386, B:167:0x039e, B:169:0x03ab, B:171:0x03b4, B:173:0x03bd, B:175:0x03c6, B:177:0x03cf, B:179:0x03d8, B:181:0x03e1, B:183:0x03ea, B:185:0x03f3, B:187:0x03fc, B:189:0x0405, B:191:0x040e, B:193:0x0417, B:195:0x0420, B:197:0x0429, B:199:0x0432, B:201:0x043b, B:203:0x0444, B:205:0x044d, B:207:0x0456, B:211:0x049c, B:213:0x04a7, B:215:0x04b2, B:217:0x04bb, B:220:0x04d4, B:222:0x04e1, B:224:0x04e7, B:226:0x04f0, B:228:0x04f6, B:230:0x04ff, B:232:0x0505, B:234:0x050e, B:235:0x0512, B:237:0x0516, B:206:0x0452, B:202:0x0440, B:198:0x042e, B:194:0x041c, B:190:0x040a, B:186:0x03f8, B:182:0x03e6, B:178:0x03d4, B:174:0x03c2, B:170:0x03b0, B:208:0x045a), top: B:258:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0516 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject a() {
        /*
            Method dump skipped, instruction units count: 1375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.bu.a():org.json.JSONObject");
    }
}
