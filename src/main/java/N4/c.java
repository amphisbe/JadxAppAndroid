package N4;

import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.L;
import com.facebook.v;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static JSONArray f5931c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f5929a = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f5932d = {NotificationCompat.CATEGORY_EVENT, "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    public static final void a(Bundle params, String event) {
        String language;
        String country;
        if (Y4.a.b(c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(event, "event");
            params.putString(NotificationCompat.CATEGORY_EVENT, event);
            StringBuilder sb2 = new StringBuilder();
            Locale locale = L.f19649i;
            String str = "";
            if (locale == null || (language = locale.getLanguage()) == null) {
                language = "";
            }
            sb2.append(language);
            sb2.append('_');
            Locale locale2 = L.f19649i;
            if (locale2 == null || (country = locale2.getCountry()) == null) {
                country = "";
            }
            sb2.append(country);
            params.putString("_locale", sb2.toString());
            String str2 = L.f19648h;
            if (str2 == null) {
                str2 = "";
            }
            params.putString("_appVersion", str2);
            params.putString("_deviceOS", "ANDROID");
            params.putString("_platform", "mobile");
            String str3 = Build.MODEL;
            if (str3 == null) {
                str3 = "";
            }
            params.putString("_deviceModel", str3);
            params.putString("_nativeAppID", v.b());
            String str4 = L.f19648h;
            if (str4 != null) {
                str = str4;
            }
            params.putString("_nativeAppShortVersion", str);
            params.putString("_timezone", L.f19646f);
            params.putString("_carrier", L.f19647g);
            params.putString("_deviceOSTypeName", "ANDROID");
            params.putString("_deviceOSVersion", Build.VERSION.RELEASE);
            params.putLong("_remainingDiskGB", L.f19644d);
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
        }
    }

    public static final String b(JSONObject logic) {
        if (Y4.a.b(c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(logic, "logic");
            Iterator<String> itKeys = logic.keys();
            if (itKeys.hasNext()) {
                return itKeys.next();
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
            return null;
        }
    }

    public static final String c(Bundle bundle) {
        String strOptString;
        if (Y4.a.b(c.class)) {
            return null;
        }
        try {
            JSONArray jSONArray = f5931c;
            if (jSONArray == null) {
                return "[]";
            }
            Integer numValueOf = jSONArray == null ? null : Integer.valueOf(jSONArray.length());
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return "[]";
            }
            JSONArray jSONArray2 = f5931c;
            if (jSONArray2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray2.length();
            if (length > 0) {
                int i7 = 0;
                while (true) {
                    int i9 = i7 + 1;
                    String strOptString2 = jSONArray2.optString(i7);
                    if (strOptString2 != null) {
                        JSONObject jSONObject = new JSONObject(strOptString2);
                        long jOptLong = jSONObject.optLong("id");
                        if (jOptLong != 0 && (strOptString = jSONObject.optString("rule")) != null && d(bundle, strOptString)) {
                            arrayList.add(Long.valueOf(jOptLong));
                        }
                    }
                    if (i9 >= length) {
                        break;
                    }
                    i7 = i9;
                }
            }
            String string = new JSONArray((Collection) arrayList).toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONArray(res).toString()");
            return string;
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
            return null;
        }
    }

    public static final boolean d(Bundle bundle, String str) {
        int length;
        if (!Y4.a.b(c.class) && str != null && bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strB = b(jSONObject);
                if (strB == null) {
                    return false;
                }
                Object obj = jSONObject.get(strB);
                int iHashCode = strB.hashCode();
                if (iHashCode != 3555) {
                    if (iHashCode != 96727) {
                        if (iHashCode == 109267 && strB.equals("not")) {
                            return !d(bundle, obj.toString());
                        }
                    } else if (strB.equals("and")) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (jSONArray == null) {
                            return false;
                        }
                        int length2 = jSONArray.length();
                        if (length2 > 0) {
                            int i7 = 0;
                            while (true) {
                                int i9 = i7 + 1;
                                if (!d(bundle, jSONArray.get(i7).toString())) {
                                    return false;
                                }
                                if (i9 >= length2) {
                                    break;
                                }
                                i7 = i9;
                            }
                        }
                        return true;
                    }
                } else if (strB.equals(SRStrategy.KEY_ORIGIN_RESOLUTION)) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    if (jSONArray2 != null && (length = jSONArray2.length()) > 0) {
                        int i10 = 0;
                        while (true) {
                            int i11 = i10 + 1;
                            if (d(bundle, jSONArray2.get(i10).toString())) {
                                return true;
                            }
                            if (i11 >= length) {
                                break;
                            }
                            i10 = i11;
                        }
                    }
                    return false;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    return false;
                }
                return g(strB, jSONObject2, bundle);
            } catch (Throwable th) {
                Y4.a.a(c.class, th);
            }
        }
        return false;
    }

    public static final void e(Bundle bundle, String event) {
        if (Y4.a.b(c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            if (!f5930b || bundle == null) {
                return;
            }
            try {
                a(bundle, event);
                bundle.putString("_audiencePropertyIds", c(bundle));
                bundle.putString("cs_maca", "1");
                f(bundle);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
        }
    }

    public static final void f(Bundle params) {
        if (Y4.a.b(c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            String[] strArr = f5932d;
            int i7 = 0;
            while (i7 < 13) {
                String str = strArr[i7];
                i7++;
                params.remove(str);
            }
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0280 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0281 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:5:0x000a, B:8:0x001b, B:23:0x0056, B:28:0x0069, B:27:0x0061, B:39:0x0091, B:43:0x0099, B:47:0x00a5, B:50:0x00af, B:52:0x00b5, B:54:0x00c0, B:55:0x00cd, B:56:0x00d2, B:57:0x00d3, B:58:0x00d8, B:59:0x00d9, B:62:0x00e3, B:65:0x00f0, B:167:0x0281, B:170:0x0289, B:171:0x028d, B:173:0x0293, B:175:0x029b, B:177:0x02aa, B:180:0x02b9, B:181:0x02be, B:182:0x02bf, B:183:0x02c4, B:68:0x00fa, B:71:0x0104, B:73:0x010a, B:75:0x0115, B:76:0x0122, B:77:0x0127, B:78:0x0128, B:79:0x012d, B:80:0x012e, B:189:0x02d2, B:192:0x02da, B:193:0x02de, B:195:0x02e4, B:197:0x02ec, B:199:0x02fb, B:202:0x030a, B:203:0x030f, B:204:0x0310, B:205:0x0315, B:83:0x0138, B:86:0x0142, B:88:0x0148, B:90:0x0153, B:91:0x0160, B:92:0x0165, B:93:0x0166, B:94:0x016b, B:95:0x016c, B:143:0x021c, B:98:0x0176, B:137:0x0200, B:101:0x0180, B:128:0x01da, B:104:0x018a, B:107:0x0194, B:159:0x0262, B:110:0x019e, B:113:0x01a8, B:246:0x03cd, B:116:0x01b2, B:149:0x0232, B:119:0x01bc, B:122:0x01c6, B:155:0x024e, B:125:0x01d0, B:131:0x01ec, B:134:0x01f6, B:140:0x0212, B:146:0x0228, B:152:0x0244, B:156:0x0258, B:162:0x0274, B:184:0x02c5, B:206:0x0316, B:209:0x0320, B:211:0x0326, B:213:0x0331, B:216:0x0340, B:217:0x0345, B:218:0x0346, B:219:0x034b, B:220:0x034c, B:223:0x0356, B:224:0x0360, B:240:0x03b8, B:227:0x036a, B:230:0x0374, B:231:0x039a, B:234:0x03a3, B:235:0x03ac, B:241:0x03c1, B:247:0x03d6, B:250:0x03df, B:252:0x03e5, B:254:0x03f0, B:258:0x0400, B:259:0x0405, B:260:0x0406, B:261:0x040b, B:35:0x007f, B:22:0x0052, B:14:0x0033, B:17:0x003f), top: B:266:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02e4 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:5:0x000a, B:8:0x001b, B:23:0x0056, B:28:0x0069, B:27:0x0061, B:39:0x0091, B:43:0x0099, B:47:0x00a5, B:50:0x00af, B:52:0x00b5, B:54:0x00c0, B:55:0x00cd, B:56:0x00d2, B:57:0x00d3, B:58:0x00d8, B:59:0x00d9, B:62:0x00e3, B:65:0x00f0, B:167:0x0281, B:170:0x0289, B:171:0x028d, B:173:0x0293, B:175:0x029b, B:177:0x02aa, B:180:0x02b9, B:181:0x02be, B:182:0x02bf, B:183:0x02c4, B:68:0x00fa, B:71:0x0104, B:73:0x010a, B:75:0x0115, B:76:0x0122, B:77:0x0127, B:78:0x0128, B:79:0x012d, B:80:0x012e, B:189:0x02d2, B:192:0x02da, B:193:0x02de, B:195:0x02e4, B:197:0x02ec, B:199:0x02fb, B:202:0x030a, B:203:0x030f, B:204:0x0310, B:205:0x0315, B:83:0x0138, B:86:0x0142, B:88:0x0148, B:90:0x0153, B:91:0x0160, B:92:0x0165, B:93:0x0166, B:94:0x016b, B:95:0x016c, B:143:0x021c, B:98:0x0176, B:137:0x0200, B:101:0x0180, B:128:0x01da, B:104:0x018a, B:107:0x0194, B:159:0x0262, B:110:0x019e, B:113:0x01a8, B:246:0x03cd, B:116:0x01b2, B:149:0x0232, B:119:0x01bc, B:122:0x01c6, B:155:0x024e, B:125:0x01d0, B:131:0x01ec, B:134:0x01f6, B:140:0x0212, B:146:0x0228, B:152:0x0244, B:156:0x0258, B:162:0x0274, B:184:0x02c5, B:206:0x0316, B:209:0x0320, B:211:0x0326, B:213:0x0331, B:216:0x0340, B:217:0x0345, B:218:0x0346, B:219:0x034b, B:220:0x034c, B:223:0x0356, B:224:0x0360, B:240:0x03b8, B:227:0x036a, B:230:0x0374, B:231:0x039a, B:234:0x03a3, B:235:0x03ac, B:241:0x03c1, B:247:0x03d6, B:250:0x03df, B:252:0x03e5, B:254:0x03f0, B:258:0x0400, B:259:0x0405, B:260:0x0406, B:261:0x040b, B:35:0x007f, B:22:0x0052, B:14:0x0033, B:17:0x003f), top: B:266:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03b8 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:5:0x000a, B:8:0x001b, B:23:0x0056, B:28:0x0069, B:27:0x0061, B:39:0x0091, B:43:0x0099, B:47:0x00a5, B:50:0x00af, B:52:0x00b5, B:54:0x00c0, B:55:0x00cd, B:56:0x00d2, B:57:0x00d3, B:58:0x00d8, B:59:0x00d9, B:62:0x00e3, B:65:0x00f0, B:167:0x0281, B:170:0x0289, B:171:0x028d, B:173:0x0293, B:175:0x029b, B:177:0x02aa, B:180:0x02b9, B:181:0x02be, B:182:0x02bf, B:183:0x02c4, B:68:0x00fa, B:71:0x0104, B:73:0x010a, B:75:0x0115, B:76:0x0122, B:77:0x0127, B:78:0x0128, B:79:0x012d, B:80:0x012e, B:189:0x02d2, B:192:0x02da, B:193:0x02de, B:195:0x02e4, B:197:0x02ec, B:199:0x02fb, B:202:0x030a, B:203:0x030f, B:204:0x0310, B:205:0x0315, B:83:0x0138, B:86:0x0142, B:88:0x0148, B:90:0x0153, B:91:0x0160, B:92:0x0165, B:93:0x0166, B:94:0x016b, B:95:0x016c, B:143:0x021c, B:98:0x0176, B:137:0x0200, B:101:0x0180, B:128:0x01da, B:104:0x018a, B:107:0x0194, B:159:0x0262, B:110:0x019e, B:113:0x01a8, B:246:0x03cd, B:116:0x01b2, B:149:0x0232, B:119:0x01bc, B:122:0x01c6, B:155:0x024e, B:125:0x01d0, B:131:0x01ec, B:134:0x01f6, B:140:0x0212, B:146:0x0228, B:152:0x0244, B:156:0x0258, B:162:0x0274, B:184:0x02c5, B:206:0x0316, B:209:0x0320, B:211:0x0326, B:213:0x0331, B:216:0x0340, B:217:0x0345, B:218:0x0346, B:219:0x034b, B:220:0x034c, B:223:0x0356, B:224:0x0360, B:240:0x03b8, B:227:0x036a, B:230:0x0374, B:231:0x039a, B:234:0x03a3, B:235:0x03ac, B:241:0x03c1, B:247:0x03d6, B:250:0x03df, B:252:0x03e5, B:254:0x03f0, B:258:0x0400, B:259:0x0405, B:260:0x0406, B:261:0x040b, B:35:0x007f, B:22:0x0052, B:14:0x0033, B:17:0x003f), top: B:266:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03cd A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:5:0x000a, B:8:0x001b, B:23:0x0056, B:28:0x0069, B:27:0x0061, B:39:0x0091, B:43:0x0099, B:47:0x00a5, B:50:0x00af, B:52:0x00b5, B:54:0x00c0, B:55:0x00cd, B:56:0x00d2, B:57:0x00d3, B:58:0x00d8, B:59:0x00d9, B:62:0x00e3, B:65:0x00f0, B:167:0x0281, B:170:0x0289, B:171:0x028d, B:173:0x0293, B:175:0x029b, B:177:0x02aa, B:180:0x02b9, B:181:0x02be, B:182:0x02bf, B:183:0x02c4, B:68:0x00fa, B:71:0x0104, B:73:0x010a, B:75:0x0115, B:76:0x0122, B:77:0x0127, B:78:0x0128, B:79:0x012d, B:80:0x012e, B:189:0x02d2, B:192:0x02da, B:193:0x02de, B:195:0x02e4, B:197:0x02ec, B:199:0x02fb, B:202:0x030a, B:203:0x030f, B:204:0x0310, B:205:0x0315, B:83:0x0138, B:86:0x0142, B:88:0x0148, B:90:0x0153, B:91:0x0160, B:92:0x0165, B:93:0x0166, B:94:0x016b, B:95:0x016c, B:143:0x021c, B:98:0x0176, B:137:0x0200, B:101:0x0180, B:128:0x01da, B:104:0x018a, B:107:0x0194, B:159:0x0262, B:110:0x019e, B:113:0x01a8, B:246:0x03cd, B:116:0x01b2, B:149:0x0232, B:119:0x01bc, B:122:0x01c6, B:155:0x024e, B:125:0x01d0, B:131:0x01ec, B:134:0x01f6, B:140:0x0212, B:146:0x0228, B:152:0x0244, B:156:0x0258, B:162:0x0274, B:184:0x02c5, B:206:0x0316, B:209:0x0320, B:211:0x0326, B:213:0x0331, B:216:0x0340, B:217:0x0345, B:218:0x0346, B:219:0x034b, B:220:0x034c, B:223:0x0356, B:224:0x0360, B:240:0x03b8, B:227:0x036a, B:230:0x0374, B:231:0x039a, B:234:0x03a3, B:235:0x03ac, B:241:0x03c1, B:247:0x03d6, B:250:0x03df, B:252:0x03e5, B:254:0x03f0, B:258:0x0400, B:259:0x0405, B:260:0x0406, B:261:0x040b, B:35:0x007f, B:22:0x0052, B:14:0x0033, B:17:0x003f), top: B:266:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:310:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean g(java.lang.String r9, org.json.JSONObject r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instruction units count: 1174
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: N4.c.g(java.lang.String, org.json.JSONObject, android.os.Bundle):boolean");
    }
}
