package com.bytedance.adsdk.ed.ys;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.adsdk.ed.JXf.JXf.ys;
import com.bytedance.adsdk.ed.cMH;
import com.bytedance.adsdk.ed.qQ;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class hjQ {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.json.JSONArray JXf(android.util.JsonReader r8) {
        /*
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            r8.beginArray()     // Catch: java.lang.Exception -> L66
        L8:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L66
            if (r1 == 0) goto L63
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L66
            r1.<init>()     // Catch: java.lang.Exception -> L66
            r0.put(r1)     // Catch: java.lang.Exception -> L66
            r8.beginObject()     // Catch: java.lang.Exception -> L66
        L19:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Exception -> L66
            if (r2 == 0) goto L5f
            java.lang.String r2 = r8.nextName()     // Catch: java.lang.Exception -> L66
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> L66
            r4 = 3324(0xcfc, float:4.658E-42)
            r5 = 1
            java.lang.String r6 = "hd"
            java.lang.String r7 = "vid"
            if (r3 == r4) goto L3e
            r4 = 116753(0x1c811, float:1.63606E-40)
            if (r3 == r4) goto L36
            goto L46
        L36:
            boolean r2 = r2.equals(r7)     // Catch: java.lang.Exception -> L66
            if (r2 == 0) goto L46
            r2 = 0
            goto L47
        L3e:
            boolean r2 = r2.equals(r6)     // Catch: java.lang.Exception -> L66
            if (r2 == 0) goto L46
            r2 = r5
            goto L47
        L46:
            r2 = -1
        L47:
            if (r2 == 0) goto L57
            if (r2 == r5) goto L4f
            r8.skipValue()     // Catch: java.lang.Exception -> L66
            goto L19
        L4f:
            int r2 = r8.nextInt()     // Catch: org.json.JSONException -> L19 java.lang.Exception -> L66
            r1.put(r6, r2)     // Catch: org.json.JSONException -> L19 java.lang.Exception -> L66
            goto L19
        L57:
            java.lang.String r2 = r8.nextString()     // Catch: org.json.JSONException -> L19 java.lang.Exception -> L66
            r1.put(r7, r2)     // Catch: org.json.JSONException -> L19 java.lang.Exception -> L66
            goto L19
        L5f:
            r8.endObject()     // Catch: java.lang.Exception -> L66
            goto L8
        L63:
            r8.endArray()     // Catch: java.lang.Exception -> L66
        L66:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ys.hjQ.JXf(android.util.JsonReader):org.json.JSONArray");
    }

    public static com.bytedance.adsdk.ed.qQ ZAy(JsonReader jsonReader) throws IOException {
        float fZAy = com.bytedance.adsdk.ed.HFI.HFI.ZAy();
        LongSparseArray<com.bytedance.adsdk.ed.JXf.JXf.ys> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray<com.bytedance.adsdk.ed.JXf.pc> sparseArray = new SparseArray<>();
        qQ.JXf jXf = new qQ.JXf();
        qQ.ZAy zAy = new qQ.ZAy();
        qQ.ed edVar = new qQ.ed();
        com.bytedance.adsdk.ed.qQ qQVar = new com.bytedance.adsdk.ed.qQ();
        jsonReader.beginObject();
        int iNextInt = 0;
        int iNextInt2 = 0;
        String strNextString = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "assets":
                    ZAy(jsonReader, qQVar, map, map2);
                    continue;
                    break;
                case "layers":
                    ZAy(jsonReader, qQVar, arrayList, longSparseArray);
                    continue;
                    break;
                case "globalEvent":
                    ZAy(jsonReader, edVar);
                    continue;
                    break;
                case "h":
                    iNextInt2 = jsonReader.nextInt();
                    continue;
                    break;
                case "v":
                    String[] strArrSplit = jsonReader.nextString().split("\\.");
                    if (com.bytedance.adsdk.ed.HFI.HFI.ZAy(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        continue;
                    } else {
                        qQVar.ZAy("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case "w":
                    iNextInt = jsonReader.nextInt();
                    continue;
                    break;
                case "dl":
                    strNextString = jsonReader.nextString();
                    continue;
                    break;
                case "fr":
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "gc":
                    ZAy(jsonReader, zAy);
                    break;
                case "ip":
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "op":
                    fNextDouble = ((float) jsonReader.nextDouble()) - 0.01f;
                    continue;
                    break;
                case "chars":
                    ZAy(jsonReader, qQVar, sparseArray);
                    break;
                case "fonts":
                    ZAy(jsonReader, map3);
                    break;
                case "timer":
                    ZAy(jsonReader, jXf);
                    break;
                case "markers":
                    ZAy(jsonReader, arrayList2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        qQVar.ZAy(new Rect(0, 0, (int) (iNextInt * fZAy), (int) (iNextInt2 * fZAy)), fNextDouble2, fNextDouble, fNextDouble3, arrayList, longSparseArray, map, map2, sparseArray, map3, arrayList2, jXf, strNextString, zAy, edVar);
        return qQVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ed(android.util.JsonReader r5, com.bytedance.adsdk.ed.qQ.ZAy r6) {
        /*
            r5.beginObject()     // Catch: java.io.IOException -> L62
        L3:
            boolean r0 = r5.hasNext()     // Catch: java.io.IOException -> L62
            if (r0 == 0) goto L5f
            java.lang.String r0 = r5.nextName()     // Catch: java.io.IOException -> L62
            int r1 = r0.hashCode()     // Catch: java.io.IOException -> L62
            r2 = 3239(0xca7, float:4.539E-42)
            r3 = 1
            r4 = 2
            if (r1 == r2) goto L35
            r2 = 3276(0xccc, float:4.59E-42)
            if (r1 == r2) goto L2b
            r2 = 107027(0x1a213, float:1.49977E-40)
            if (r1 == r2) goto L21
            goto L3f
        L21:
            java.lang.String r1 = "lel"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L62
            if (r0 == 0) goto L3f
            r0 = r4
            goto L40
        L2b:
            java.lang.String r1 = "fr"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L62
            if (r0 == 0) goto L3f
            r0 = 0
            goto L40
        L35:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L62
            if (r0 == 0) goto L3f
            r0 = r3
            goto L40
        L3f:
            r0 = -1
        L40:
            if (r0 == 0) goto L58
            if (r0 == r3) goto L51
            if (r0 == r4) goto L4a
            r5.skipValue()     // Catch: java.io.IOException -> L62
            goto L3
        L4a:
            org.json.JSONArray r0 = JXf(r5)     // Catch: java.io.IOException -> L62
            r6.qQ = r0     // Catch: java.io.IOException -> L62
            goto L3
        L51:
            java.lang.String r0 = r5.nextString()     // Catch: java.io.IOException -> L62
            r6.HFI = r0     // Catch: java.io.IOException -> L62
            goto L3
        L58:
            int r0 = r5.nextInt()     // Catch: java.io.IOException -> L62
            r6.ys = r0     // Catch: java.io.IOException -> L62
            goto L3
        L5f:
            r5.endObject()     // Catch: java.io.IOException -> L62
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ys.hjQ.ed(android.util.JsonReader, com.bytedance.adsdk.ed.qQ$ZAy):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.bytedance.adsdk.ed.cMH.ZAy> pc(android.util.JsonReader r5) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ys.hjQ.pc(android.util.JsonReader):java.util.List");
    }

    private static Map<String, Object> ed(JsonReader jsonReader) throws IOException {
        HashMap map = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("lel")) {
                map.put("lel", JXf(jsonReader));
            } else if (!strNextName.equals("lottie_back")) {
                jsonReader.skipValue();
            } else {
                JSONObject jSONObject = new JSONObject();
                map.put("lottie_back", jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    if (strNextName2.equals("hd")) {
                        try {
                            jSONObject.putOpt("hd", Integer.valueOf(jsonReader.nextInt()));
                            jSONObject.putOpt("vid", "lottie_back");
                        } catch (JSONException unused) {
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            }
        }
        jsonReader.endObject();
        Object objRemove = map.remove("lottie_back");
        if (objRemove instanceof JSONObject) {
            Object obj = map.get("lel");
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(objRemove);
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(objRemove);
                map.put("lel", jSONArray);
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ZAy(android.util.JsonReader r7, com.bytedance.adsdk.ed.qQ.ed r8) {
        /*
            r7.beginObject()     // Catch: java.lang.Exception -> L92
        L3:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L8f
            java.lang.String r0 = r7.nextName()     // Catch: java.lang.Exception -> L92
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L92
            r2 = 3239(0xca7, float:4.539E-42)
            r3 = 1
            r4 = 2
            r5 = 0
            r6 = -1
            if (r1 == r2) goto L38
            r2 = 107027(0x1a213, float:1.49977E-40)
            if (r1 == r2) goto L2e
            r2 = 3237004(0x31648c, float:4.536009E-39)
            if (r1 == r2) goto L24
            goto L42
        L24:
            java.lang.String r1 = "inel"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L42
            r0 = r5
            goto L43
        L2e:
            java.lang.String r1 = "lel"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L42
            r0 = r4
            goto L43
        L38:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L42
            r0 = r3
            goto L43
        L42:
            r0 = r6
        L43:
            if (r0 == 0) goto L5b
            if (r0 == r3) goto L54
            if (r0 == r4) goto L4d
            r7.skipValue()     // Catch: java.lang.Exception -> L92
            goto L3
        L4d:
            org.json.JSONArray r0 = JXf(r7)     // Catch: java.lang.Exception -> L92
            r8.JXf = r0     // Catch: java.lang.Exception -> L92
            goto L3
        L54:
            java.lang.String r0 = r7.nextString()     // Catch: java.lang.Exception -> L92
            r8.ZAy = r0     // Catch: java.lang.Exception -> L92
            goto L3
        L5b:
            int[] r0 = new int[]{r6, r6}     // Catch: java.lang.Exception -> L92
            int[][] r0 = new int[][]{r0}     // Catch: java.lang.Exception -> L92
            r8.ed = r0     // Catch: java.lang.Exception -> L92
            r7.beginArray()     // Catch: java.lang.Exception -> L92
            boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L8a
            r7.beginArray()     // Catch: java.lang.Exception -> L92
            r0 = r5
        L72:
            if (r0 >= r4) goto L87
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L92
            if (r1 == 0) goto L84
            int[][] r1 = r8.ed     // Catch: java.lang.Exception -> L92
            r1 = r1[r5]     // Catch: java.lang.Exception -> L92
            int r2 = r7.nextInt()     // Catch: java.lang.Exception -> L92
            r1[r0] = r2     // Catch: java.lang.Exception -> L92
        L84:
            int r0 = r0 + 1
            goto L72
        L87:
            r7.endArray()     // Catch: java.lang.Exception -> L92
        L8a:
            r7.endArray()     // Catch: java.lang.Exception -> L92
            goto L3
        L8f:
            r7.endObject()     // Catch: java.lang.Exception -> L92
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ys.hjQ.ZAy(android.util.JsonReader, com.bytedance.adsdk.ed.qQ$ed):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ZAy(android.util.JsonReader r7, com.bytedance.adsdk.ed.qQ.ZAy r8) {
        /*
            r7.beginObject()     // Catch: java.lang.Exception -> L91
        L3:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> L91
            if (r0 == 0) goto L8e
            java.lang.String r0 = r7.nextName()     // Catch: java.lang.Exception -> L91
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L91
            r2 = 3139(0xc43, float:4.399E-42)
            r3 = 1
            r4 = 2
            r5 = 3
            r6 = 4
            if (r1 == r2) goto L53
            r2 = 3232(0xca0, float:4.529E-42)
            if (r1 == r2) goto L49
            r2 = 3571(0xdf3, float:5.004E-42)
            if (r1 == r2) goto L3f
            r2 = 3666(0xe52, float:5.137E-42)
            if (r1 == r2) goto L35
            r2 = 98713(0x18199, float:1.38326E-40)
            if (r1 == r2) goto L2b
            goto L5d
        L2b:
            java.lang.String r1 = "cpf"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L91
            if (r0 == 0) goto L5d
            r0 = r6
            goto L5e
        L35:
            java.lang.String r1 = "se"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L91
            if (r0 == 0) goto L5d
            r0 = 0
            goto L5e
        L3f:
            java.lang.String r1 = "pc"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L91
            if (r0 == 0) goto L5d
            r0 = r5
            goto L5e
        L49:
            java.lang.String r1 = "ee"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L91
            if (r0 == 0) goto L5d
            r0 = r4
            goto L5e
        L53:
            java.lang.String r1 = "be"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L91
            if (r0 == 0) goto L5d
            r0 = r3
            goto L5e
        L5d:
            r0 = -1
        L5e:
            if (r0 == 0) goto L86
            if (r0 == r3) goto L7e
            if (r0 == r4) goto L77
            if (r0 == r5) goto L70
            if (r0 == r6) goto L6c
            r7.skipValue()     // Catch: java.lang.Exception -> L91
            goto L3
        L6c:
            ed(r7, r8)     // Catch: java.lang.Exception -> L91
            goto L3
        L70:
            int r0 = r7.nextInt()     // Catch: java.lang.Exception -> L91
            r8.f17195pc = r0     // Catch: java.lang.Exception -> L91
            goto L3
        L77:
            java.util.Map r0 = ed(r7)     // Catch: java.lang.Exception -> L91
            r8.JXf = r0     // Catch: java.lang.Exception -> L91
            goto L3
        L7e:
            java.util.Map r0 = ed(r7)     // Catch: java.lang.Exception -> L91
            r8.ed = r0     // Catch: java.lang.Exception -> L91
            goto L3
        L86:
            int r0 = r7.nextInt()     // Catch: java.lang.Exception -> L91
            r8.ZAy = r0     // Catch: java.lang.Exception -> L91
            goto L3
        L8e:
            r7.endObject()     // Catch: java.lang.Exception -> L91
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ys.hjQ.ZAy(android.util.JsonReader, com.bytedance.adsdk.ed.qQ$ZAy):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ZAy(android.util.JsonReader r6, com.bytedance.adsdk.ed.qQ.JXf r7) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ys.hjQ.ZAy(android.util.JsonReader, com.bytedance.adsdk.ed.qQ$JXf):void");
    }

    private static void ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, List<com.bytedance.adsdk.ed.JXf.JXf.ys> list, LongSparseArray<com.bytedance.adsdk.ed.JXf.JXf.ys> longSparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.ed.JXf.JXf.ys ysVarZAy = lw.ZAy(jsonReader, qQVar);
            ysVarZAy.par();
            ys.ZAy zAy = ys.ZAy.PRE_COMP;
            list.add(ysVarZAy);
            longSparseArray.put(ysVarZAy.ys(), ysVarZAy);
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static void ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, Map<String, List<com.bytedance.adsdk.ed.JXf.JXf.ys>> map, Map<String, com.bytedance.adsdk.ed.cMH> map2) throws IOException {
        int i7;
        int i9 = 2;
        int i10 = -1;
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            int iNextInt = 0;
            int iNextInt2 = 0;
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            String strNextString4 = null;
            List<cMH.ZAy> listPc = null;
            String strNextString5 = null;
            int[][] iArr = null;
            JSONArray jSONArrayJXf = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                switch (strNextName.hashCode()) {
                    case -1109732030:
                        i7 = strNextName.equals("layers") ? 0 : i10;
                        break;
                    case 104:
                        i7 = strNextName.equals("h") ? 1 : i10;
                        break;
                    case 112:
                        i7 = strNextName.equals("p") ? i9 : i10;
                        break;
                    case 117:
                        i7 = strNextName.equals(t.f21492i) ? 3 : i10;
                        break;
                    case 119:
                        i7 = strNextName.equals(SRStrategy.MEDIAINFO_KEY_WIDTH) ? 4 : i10;
                        break;
                    case 3239:
                        i7 = strNextName.equals(t.f21495n) ? 5 : i10;
                        break;
                    case 3355:
                        i7 = strNextName.equals("id") ? 6 : i10;
                        break;
                    case 3695:
                        i7 = strNextName.equals("tc") ? 7 : i10;
                        break;
                    case 107027:
                        i7 = strNextName.equals("lel") ? 8 : i10;
                        break;
                    case 112793:
                        i7 = strNextName.equals("rel") ? 9 : i10;
                        break;
                    case 3237004:
                        i7 = strNextName.equals("inel") ? 10 : i10;
                        break;
                    default:
                        i7 = i10;
                        break;
                }
                switch (i7) {
                    case 0:
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            com.bytedance.adsdk.ed.JXf.JXf.ys ysVarZAy = lw.ZAy(jsonReader, qQVar);
                            longSparseArray.put(ysVarZAy.ys(), ysVarZAy);
                            arrayList.add(ysVarZAy);
                        }
                        jsonReader.endArray();
                        i9 = 2;
                        i10 = -1;
                        break;
                    case 1:
                        iNextInt2 = jsonReader.nextInt();
                        break;
                    case 2:
                        strNextString2 = jsonReader.nextString();
                        break;
                    case 3:
                        strNextString3 = jsonReader.nextString();
                        break;
                    case 4:
                        iNextInt = jsonReader.nextInt();
                        break;
                    case 5:
                        strNextString5 = jsonReader.nextString();
                        break;
                    case 6:
                        strNextString = jsonReader.nextString();
                        break;
                    case 7:
                        jsonReader.beginArray();
                        listPc = pc(jsonReader);
                        jsonReader.endArray();
                        break;
                    case 8:
                        jSONArrayJXf = JXf(jsonReader);
                        break;
                    case 9:
                        strNextString4 = jsonReader.nextString();
                        break;
                    case 10:
                        int[][] iArr2 = {new int[]{i10, i10}};
                        jsonReader.beginArray();
                        if (jsonReader.hasNext()) {
                            jsonReader.beginArray();
                            for (int i11 = 0; i11 < i9; i11++) {
                                if (jsonReader.hasNext()) {
                                    iArr2[0][i11] = jsonReader.nextInt();
                                }
                            }
                            jsonReader.endArray();
                        }
                        jsonReader.endArray();
                        iArr = iArr2;
                        break;
                    default:
                        jsonReader.skipValue();
                        i9 = 2;
                        i10 = -1;
                        break;
                }
            }
            jsonReader.endObject();
            if (strNextString2 != null) {
                com.bytedance.adsdk.ed.cMH cmh = new com.bytedance.adsdk.ed.cMH(iNextInt, iNextInt2, strNextString, strNextString2, strNextString3, strNextString4, listPc, strNextString5, iArr, jSONArrayJXf);
                map2.put(cmh.CjQ(), cmh);
            } else {
                map.put(strNextString, arrayList);
            }
            i9 = 2;
            i10 = -1;
        }
        jsonReader.endArray();
    }

    private static void ZAy(JsonReader jsonReader, Map<String, com.bytedance.adsdk.ed.JXf.JXf> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("list")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.ed.JXf.JXf jXfZAy = bzE.ZAy(jsonReader);
                    map.put(jXfZAy.ed(), jXfZAy);
                }
                jsonReader.endArray();
            }
        }
        jsonReader.endObject();
    }

    private static void ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, SparseArray<com.bytedance.adsdk.ed.JXf.pc> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.ed.JXf.pc pcVarZAy = TH.ZAy(jsonReader, qQVar);
            sparseArray.put(pcVarZAy.hashCode(), pcVarZAy);
        }
        jsonReader.endArray();
    }

    private static void ZAy(JsonReader jsonReader, List<com.bytedance.adsdk.ed.JXf.HFI> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            float fNextDouble = 0.0f;
            String strNextString = null;
            float fNextDouble2 = 0.0f;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                switch (strNextName) {
                    case "cm":
                        strNextString = jsonReader.nextString();
                        break;
                    case "dr":
                        fNextDouble2 = (float) jsonReader.nextDouble();
                        break;
                    case "tm":
                        fNextDouble = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new com.bytedance.adsdk.ed.JXf.HFI(strNextString, fNextDouble, fNextDouble2));
        }
        jsonReader.endArray();
    }
}
