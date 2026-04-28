package com.bytedance.adsdk.ed.ys;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.bytedance.adsdk.ed.JXf.JXf.ys;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.net.DNSParser;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class lw {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.ys.lw$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[ys.ed.values().length];
            ZAy = iArr;
            try {
                iArr[ys.ed.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[ys.ed.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static com.bytedance.adsdk.ed.JXf.JXf.ys ZAy(com.bytedance.adsdk.ed.qQ qQVar) {
        Rect rectPc = qQVar.pc();
        return new com.bytedance.adsdk.ed.JXf.JXf.ys(Collections.emptyList(), qQVar, "__container", -1L, ys.ZAy.PRE_COMP, -1L, null, Collections.emptyList(), new com.bytedance.adsdk.ed.JXf.ZAy.QgL(), 0, 0, 0, 0.0f, 0.0f, rectPc.width(), rectPc.height(), null, null, Collections.emptyList(), ys.ed.NONE, null, false, null, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r38v10 */
    /* JADX WARN: Type inference failed for: r38v11 */
    /* JADX WARN: Type inference failed for: r38v12 */
    /* JADX WARN: Type inference failed for: r38v13 */
    /* JADX WARN: Type inference failed for: r38v14 */
    /* JADX WARN: Type inference failed for: r38v15 */
    /* JADX WARN: Type inference failed for: r38v16 */
    /* JADX WARN: Type inference failed for: r38v17 */
    /* JADX WARN: Type inference failed for: r38v18 */
    /* JADX WARN: Type inference failed for: r38v19 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v20 */
    /* JADX WARN: Type inference failed for: r38v21 */
    /* JADX WARN: Type inference failed for: r38v22 */
    /* JADX WARN: Type inference failed for: r38v23 */
    /* JADX WARN: Type inference failed for: r38v24 */
    /* JADX WARN: Type inference failed for: r38v25 */
    /* JADX WARN: Type inference failed for: r38v26 */
    /* JADX WARN: Type inference failed for: r38v27 */
    /* JADX WARN: Type inference failed for: r38v28 */
    /* JADX WARN: Type inference failed for: r38v29 */
    /* JADX WARN: Type inference failed for: r38v30 */
    /* JADX WARN: Type inference failed for: r38v31 */
    /* JADX WARN: Type inference failed for: r38v32 */
    /* JADX WARN: Type inference failed for: r38v33 */
    /* JADX WARN: Type inference failed for: r38v34 */
    /* JADX WARN: Type inference failed for: r38v35 */
    /* JADX WARN: Type inference failed for: r38v36 */
    /* JADX WARN: Type inference failed for: r38v37 */
    /* JADX WARN: Type inference failed for: r38v38 */
    /* JADX WARN: Type inference failed for: r38v39 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v40 */
    /* JADX WARN: Type inference failed for: r38v41 */
    /* JADX WARN: Type inference failed for: r38v42 */
    /* JADX WARN: Type inference failed for: r38v43 */
    /* JADX WARN: Type inference failed for: r38v44 */
    /* JADX WARN: Type inference failed for: r38v45 */
    /* JADX WARN: Type inference failed for: r38v46 */
    /* JADX WARN: Type inference failed for: r38v47 */
    /* JADX WARN: Type inference failed for: r38v48 */
    /* JADX WARN: Type inference failed for: r38v49 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r38v9 */
    public static com.bytedance.adsdk.ed.JXf.JXf.ys ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        ArrayList arrayList;
        String str;
        int i7 = 2;
        int i9 = 1;
        ys.ed edVar = ys.ed.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.beginObject();
        long jNextInt = 0;
        boolean z3 = false;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        ys.ed edVar2 = edVar;
        com.bytedance.adsdk.ed.JXf.ZAy.QgL qgLZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.cMH cmhHFI = null;
        com.bytedance.adsdk.ed.JXf.ZAy.par parVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ed.ZAy ZAy = null;
        cMH cmhZAy = null;
        int iZAy = 0;
        int iZAy2 = 0;
        int color = 0;
        boolean zNextBoolean = false;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fQQ = 0.0f;
        long jNextInt2 = -1;
        float fNextDouble4 = 1.0f;
        ys.ZAy zAy = null;
        String strNextString = null;
        float fNextDouble5 = 0.0f;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            ?? r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            switch (strNextName.hashCode()) {
                case -995424086:
                    if (strNextName.equals("parent")) {
                        r38 = z3;
                    }
                    break;
                case -903568142:
                    if (strNextName.equals("shapes")) {
                        r38 = i9;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        r38 = i7;
                    }
                    break;
                case 116:
                    if (strNextName.equals(IVideoEventLogger.LOG_CALLBACK_TIME)) {
                        r38 = 3;
                    }
                    break;
                case 119:
                    if (strNextName.equals(SRStrategy.MEDIAINFO_KEY_WIDTH)) {
                        r38 = 4;
                    }
                    break;
                case 3177:
                    if (strNextName.equals("cl")) {
                        r38 = 5;
                    }
                    break;
                case 3233:
                    if (strNextName.equals("ef")) {
                        r38 = 6;
                    }
                    break;
                case 3324:
                    if (strNextName.equals("hd")) {
                        r38 = 7;
                    }
                    break;
                case 3367:
                    if (strNextName.equals(DNSParser.DNS_RESULT_IP)) {
                        r38 = 8;
                    }
                    break;
                case 3432:
                    if (strNextName.equals("ks")) {
                        r38 = 9;
                    }
                    break;
                case 3519:
                    if (strNextName.equals("nm")) {
                        r38 = 10;
                    }
                    break;
                case 3553:
                    if (strNextName.equals("op")) {
                        r38 = 11;
                    }
                    break;
                case 3664:
                    if (strNextName.equals(SRStrategy.KEY_SR_STRATEGY_CONFIG)) {
                        r38 = 12;
                    }
                    break;
                case 3669:
                    if (strNextName.equals("sh")) {
                        r38 = 13;
                    }
                    break;
                case 3679:
                    if (strNextName.equals(IVideoEventLogger.FEATURE_KEY_SR)) {
                        r38 = 14;
                    }
                    break;
                case 3681:
                    if (strNextName.equals("st")) {
                        r38 = 15;
                    }
                    break;
                case 3684:
                    if (strNextName.equals("sw")) {
                        r38 = 16;
                    }
                    break;
                case 3705:
                    if (strNextName.equals("tm")) {
                        r38 = 17;
                    }
                    break;
                case 3712:
                    if (strNextName.equals(TtmlNode.TAG_TT)) {
                        r38 = 18;
                    }
                    break;
                case 3717:
                    if (strNextName.equals("ty")) {
                        r38 = 19;
                    }
                    break;
                case 104415:
                    if (strNextName.equals("ind")) {
                        r38 = 20;
                    }
                    break;
                case 108390670:
                    if (strNextName.equals("refId")) {
                        r38 = 21;
                    }
                    break;
                case 1441620890:
                    if (strNextName.equals("masksProperties")) {
                        r38 = 22;
                    }
                    break;
            }
            switch (r38) {
                case 0:
                    jNextInt2 = jsonReader.nextInt();
                    i7 = 2;
                    i9 = 1;
                    z3 = false;
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.ed.JXf.ed.JXf jXfZAy = CjQ.ZAy(jsonReader, qQVar);
                        if (jXfZAy != null) {
                            arrayList3.add(jXfZAy);
                        }
                    }
                    jsonReader.endArray();
                    i7 = 2;
                    i9 = 1;
                    z3 = false;
                    break;
                case 2:
                    fNextDouble3 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.ed.HFI.HFI.ZAy()));
                    i7 = 2;
                    i9 = 1;
                    z3 = false;
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                parVarZAy = ed.ZAy(jsonReader, qQVar);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!strNextName2.equals("d")) {
                            jsonReader.skipValue();
                        } else {
                            cmhHFI = pc.HFI(jsonReader, qQVar);
                        }
                    }
                    jsonReader.endObject();
                    i7 = 2;
                    i9 = 1;
                    z3 = false;
                    break;
                case 4:
                    fNextDouble2 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.ed.HFI.HFI.ZAy()));
                    i7 = 2;
                    i9 = 1;
                    z3 = false;
                    break;
                case 5:
                    strNextString3 = jsonReader.nextString();
                    i7 = 2;
                    i9 = 1;
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.getClass();
                            if (!strNextName3.equals("nm")) {
                                if (!strNextName3.equals("ty")) {
                                    jsonReader.skipValue();
                                } else {
                                    int iNextInt = jsonReader.nextInt();
                                    if (iNextInt == 29) {
                                        ZAy = ys.ZAy(jsonReader, qQVar);
                                    } else if (iNextInt == 25) {
                                        cmhZAy = new par().ZAy(jsonReader, qQVar);
                                    }
                                }
                            } else {
                                arrayList4.add(jsonReader.nextString());
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    qQVar.ZAy("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList4)));
                    i7 = 2;
                    i9 = 1;
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    i7 = 2;
                    i9 = 1;
                    break;
                case 8:
                    fNextDouble5 = (float) jsonReader.nextDouble();
                    i7 = 2;
                    i9 = 1;
                    break;
                case 9:
                    qgLZAy = JXf.ZAy(jsonReader, qQVar);
                    i7 = 2;
                    i9 = 1;
                    break;
                case 10:
                    strNextString2 = jsonReader.nextString();
                    i7 = 2;
                    i9 = 1;
                    break;
                case 11:
                    fQQ = (float) jsonReader.nextDouble();
                    i7 = 2;
                    i9 = 1;
                    break;
                case 12:
                    color = Color.parseColor(jsonReader.nextString());
                    i7 = 2;
                    i9 = 1;
                    break;
                case 13:
                    iZAy2 = (int) (com.bytedance.adsdk.ed.HFI.HFI.ZAy() * jsonReader.nextInt());
                    i7 = 2;
                    i9 = 1;
                    break;
                case 14:
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    i7 = 2;
                    i9 = 1;
                    break;
                case 15:
                    fNextDouble = (float) jsonReader.nextDouble();
                    i7 = 2;
                    i9 = 1;
                    break;
                case 16:
                    iZAy = (int) (com.bytedance.adsdk.ed.HFI.HFI.ZAy() * jsonReader.nextInt());
                    break;
                case 17:
                    edVarZAy = pc.ZAy(jsonReader, qQVar, z3);
                    break;
                case 18:
                    int iNextInt2 = jsonReader.nextInt();
                    if (iNextInt2 >= ys.ed.values().length) {
                        qQVar.ZAy("Unsupported matte type: ".concat(String.valueOf(iNextInt2)));
                        i7 = 2;
                        i9 = 1;
                        z3 = false;
                    } else {
                        edVar2 = ys.ed.values()[iNextInt2];
                        int i10 = AnonymousClass1.ZAy[edVar2.ordinal()];
                        if (i10 == i9) {
                            qQVar.ZAy("Unsupported matte type: Luma");
                        } else if (i10 == i7) {
                            qQVar.ZAy("Unsupported matte type: Luma Inverted");
                        }
                        qQVar.ZAy(i9);
                    }
                    break;
                case 19:
                    int iNextInt3 = jsonReader.nextInt();
                    zAy = ys.ZAy.UNKNOWN;
                    if (iNextInt3 < zAy.ordinal()) {
                        zAy = ys.ZAy.values()[iNextInt3];
                    }
                    break;
                case 20:
                    jNextInt = jsonReader.nextInt();
                    break;
                case 21:
                    strNextString = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList2.add(ycf.ZAy(jsonReader, qQVar));
                    }
                    qQVar.ZAy(arrayList2.size());
                    jsonReader.endArray();
                    i7 = 2;
                    i9 = 1;
                    z3 = false;
                    break;
                default:
                    jsonReader.skipValue();
                    i7 = 2;
                    i9 = 1;
                    z3 = false;
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList5 = new ArrayList();
        if (fNextDouble5 > 0.0f) {
            arrayList = arrayList2;
            str = strNextString3;
            arrayList5.add(new com.bytedance.adsdk.ed.qQ.ZAy(qQVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble5)));
        } else {
            arrayList = arrayList2;
            str = strNextString3;
        }
        if (fQQ <= 0.0f) {
            fQQ = qQVar.qQ();
        }
        arrayList5.add(new com.bytedance.adsdk.ed.qQ.ZAy(qQVar, fValueOf2, fValueOf2, null, fNextDouble5, Float.valueOf(fQQ)));
        arrayList5.add(new com.bytedance.adsdk.ed.qQ.ZAy(qQVar, fValueOf, fValueOf, null, fQQ, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || "ai".equals(str)) {
            qQVar.ZAy("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.ed.JXf.JXf.ys(arrayList3, qQVar, strNextString2, jNextInt, zAy, jNextInt2, strNextString, arrayList, qgLZAy, iZAy, iZAy2, color, fNextDouble4, fNextDouble, fNextDouble2, fNextDouble3, cmhHFI, parVarZAy, arrayList5, edVar2, edVarZAy, zNextBoolean, ZAy, cmhZAy);
    }
}
