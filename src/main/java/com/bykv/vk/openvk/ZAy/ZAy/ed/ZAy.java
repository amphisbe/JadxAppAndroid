package com.bykv.vk.openvk.ZAy.ZAy.ed;

import com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static int JXf = 10;
    public static int ZAy = 10;
    public static int ed = 10;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static int f16644pc = 10;
    private static ed ys;

    public static int JXf() {
        return ed;
    }

    public static void ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            ZAy = jSONObject.optInt("splash", 10);
            ed = jSONObject.optInt("reward", 10);
            JXf = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            f16644pc = iOptInt;
            if (ZAy < 0) {
                ZAy = 10;
            }
            if (ed < 0) {
                ed = 10;
            }
            if (JXf < 0) {
                JXf = 10;
            }
            if (iOptInt < 0) {
                f16644pc = 10;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static int ed() {
        return ZAy;
    }

    public static int pc() {
        return JXf;
    }

    public static int ys() {
        return f16644pc;
    }

    public static void ZAy(ed edVar) {
        ys = edVar;
    }

    public static void ZAy() {
        ed edVar = ys;
        if (edVar != null) {
            edVar.pc();
        }
    }
}
