package com.bytedance.adsdk.ed.ys;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    /* JADX WARN: Multi-variable type inference failed */
    private static boolean JXf(com.bytedance.adsdk.ed.JXf.ZAy.ed edVar) {
        if (edVar != null) {
            return edVar.ed() && ((Float) ((com.bytedance.adsdk.ed.qQ.ZAy) edVar.JXf().get(0)).ZAy).floatValue() == 0.0f;
        }
        return true;
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.QgL ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar) throws IOException {
        boolean z3 = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z3) {
            jsonReader.beginObject();
        }
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVar = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ys ysVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> thEd = null;
        com.bytedance.adsdk.ed.JXf.ZAy.qQ qQVarPc = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy2 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.pc pcVarEd = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy3 = null;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("k")) {
                            ysVarZAy = ZAy.ZAy(jsonReader, qQVar);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                    break;
                case "o":
                    pcVarEd = pc.ed(jsonReader, qQVar);
                    continue;
                    break;
                case "p":
                    thEd = ZAy.ed(jsonReader, qQVar);
                    continue;
                    break;
                case "r":
                    break;
                case "s":
                    qQVarPc = pc.pc(jsonReader, qQVar);
                    continue;
                    break;
                case "eo":
                    edVarZAy4 = pc.ZAy(jsonReader, qQVar, false);
                    continue;
                    break;
                case "rz":
                    qQVar.ZAy("Lottie doesn't support 3D layers.");
                    break;
                case "sa":
                    edVarZAy2 = pc.ZAy(jsonReader, qQVar, false);
                    continue;
                    break;
                case "sk":
                    edVarZAy = pc.ZAy(jsonReader, qQVar, false);
                    continue;
                    break;
                case "so":
                    edVarZAy3 = pc.ZAy(jsonReader, qQVar, false);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            com.bytedance.adsdk.ed.JXf.ZAy.ed edVarZAy5 = pc.ZAy(jsonReader, qQVar, false);
            if (edVarZAy5.JXf().isEmpty()) {
                edVarZAy5.JXf().add(new com.bytedance.adsdk.ed.qQ.ZAy(qQVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(qQVar.qQ())));
            } else if (((com.bytedance.adsdk.ed.qQ.ZAy) edVarZAy5.JXf().get(0)).ZAy == 0) {
                edVarZAy5.JXf().set(0, new com.bytedance.adsdk.ed.qQ.ZAy(qQVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(qQVar.qQ())));
            }
            edVar = edVarZAy5;
        }
        if (z3) {
            jsonReader.endObject();
        }
        com.bytedance.adsdk.ed.JXf.ZAy.ys ysVar = ZAy(ysVarZAy) ? null : ysVarZAy;
        if (ZAy(thEd)) {
            thEd = null;
        }
        return new com.bytedance.adsdk.ed.JXf.ZAy.QgL(ysVar, thEd, ZAy(qQVarPc) ? null : qQVarPc, ZAy(edVar) ? null : edVar, pcVarEd, edVarZAy3, edVarZAy4, ed(edVarZAy) ? null : edVarZAy, JXf(edVarZAy2) ? null : edVarZAy2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean ed(com.bytedance.adsdk.ed.JXf.ZAy.ed edVar) {
        if (edVar != null) {
            return edVar.ed() && ((Float) ((com.bytedance.adsdk.ed.qQ.ZAy) edVar.JXf().get(0)).ZAy).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean ZAy(com.bytedance.adsdk.ed.JXf.ZAy.ys ysVar) {
        if (ysVar != null) {
            return ysVar.ed() && ysVar.JXf().get(0).ZAy.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean ZAy(com.bytedance.adsdk.ed.JXf.ZAy.TH<PointF, PointF> th) {
        if (th != null) {
            return !(th instanceof com.bytedance.adsdk.ed.JXf.ZAy.JEb) && th.ed() && th.JXf().get(0).ZAy.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean ZAy(com.bytedance.adsdk.ed.JXf.ZAy.ed edVar) {
        if (edVar != null) {
            return edVar.ed() && ((Float) ((com.bytedance.adsdk.ed.qQ.ZAy) edVar.JXf().get(0)).ZAy).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean ZAy(com.bytedance.adsdk.ed.JXf.ZAy.qQ qQVar) {
        if (qQVar != null) {
            return qQVar.ed() && ((com.bytedance.adsdk.ed.qQ.JXf) ((com.bytedance.adsdk.ed.qQ.ZAy) qQVar.JXf().get(0)).ZAy).ed(1.0f, 1.0f);
        }
        return true;
    }
}
