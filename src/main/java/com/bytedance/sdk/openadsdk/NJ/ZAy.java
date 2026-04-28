package com.bytedance.sdk.openadsdk.NJ;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.VN;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements Comparable<ZAy> {
    private int JXf;
    private long bzE;
    private final String ed;
    private int qQ;
    private int ys;
    private final ArrayList<Long> ZAy = new ArrayList<>();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final ArrayList<Long> f18320pc = new ArrayList<>();
    private final ArrayList<Long> HFI = new ArrayList<>();
    private final ArrayList<Long> CjQ = new ArrayList<>();
    private final HashMap<String, ed> JEb = new HashMap<>();
    private int cMH = 0;
    private int par = 0;
    private final HashMap<String, ed> QgL = new HashMap<>();
    private int TH = 0;
    private final ArrayList<String> GEA = new ArrayList<>();

    public ZAy(String str) {
        this.ed = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0107 A[PHI: r10 r14
  0x0107: PHI (r10v3 int) = (r10v2 int), (r10v5 int), (r10v5 int) binds: [B:34:0x00e6, B:39:0x00fa, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r14v2 long) = (r14v1 long), (r14v4 long), (r14v4 long) binds: [B:34:0x00e6, B:39:0x00fa, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ed(org.json.JSONObject r25, org.json.JSONObject r26) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.NJ.ZAy.ed(org.json.JSONObject, org.json.JSONObject):void");
    }

    public void ZAy(String str, String str2) {
        ed edVar;
        ed edVar2;
        ed edVar3;
        ed edVar4;
        ed edVar5;
        ed edVar6;
        str.getClass();
        switch (str) {
            case "landingContinue":
                if (!TextUtils.isEmpty(str2) && (edVar = this.QgL.get(str2)) != null) {
                    edVar.pc(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingPause":
                if (!TextUtils.isEmpty(str2) && (edVar2 = this.QgL.get(str2)) != null) {
                    edVar2.JXf(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingStart":
                if (!TextUtils.isEmpty(str2) && this.QgL.get(str2) == null) {
                    ed edVar7 = new ed();
                    this.QgL.put(str2, edVar7);
                    edVar7.ZAy(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_over":
            case "feed_break":
            case "videoForceBreak":
            case "play_error":
                if (!TextUtils.isEmpty(str2) && (edVar3 = this.JEb.get(str2)) != null && edVar3.ZAy() != ed.ys) {
                    edVar3.ed(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().GEA()) {
                        this.cMH = (int) (edVar3.ZAy(this.bzE, SystemClock.elapsedRealtime()) + ((long) this.cMH));
                    }
                    break;
                }
                break;
            case "feed_play":
                this.HFI.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().CjQ()) {
                    this.qQ++;
                }
                if (!TextUtils.isEmpty(str2) && this.JEb.get(str2) == null) {
                    ed edVar8 = new ed();
                    this.JEb.put(str2, edVar8);
                    edVar8.ZAy(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "show":
                this.ZAy.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().HFI()) {
                    this.JXf++;
                    break;
                }
                break;
            case "click":
                if (!this.GEA.contains(str2)) {
                    if (this.GEA.size() > 50) {
                        this.GEA.subList(0, 25).clear();
                    }
                    this.GEA.add(str2);
                    this.f18320pc.add(Long.valueOf(SystemClock.elapsedRealtime()));
                    if (com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().qQ()) {
                        this.ys++;
                    }
                    break;
                }
                break;
            case "feed_continue":
                if (!TextUtils.isEmpty(str2) && (edVar4 = this.JEb.get(str2)) != null) {
                    edVar4.pc(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_pause":
                if (!TextUtils.isEmpty(str2) && (edVar5 = this.JEb.get(str2)) != null) {
                    edVar5.JXf(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingFinish":
                if (!TextUtils.isEmpty(str2) && (edVar6 = this.QgL.get(str2)) != null && edVar6.ZAy() != ed.ys) {
                    edVar6.ed(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().bzE()) {
                        this.TH = (int) (edVar6.ZAy(this.bzE, SystemClock.elapsedRealtime()) + ((long) this.TH));
                    }
                    break;
                }
                break;
            case "videoPercent30":
                if (com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().uLe()) {
                    this.par++;
                    break;
                }
                break;
            case "dislike":
                this.CjQ.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
        }
    }

    public JSONObject ZAy(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            ZAy(jSONObject2, jSONObject);
            ed(jSONObject2, jSONObject);
        } catch (Throwable th) {
            VN.JXf(th.getMessage(), new Object[0]);
        }
        return jSONObject2;
    }

    public String ed() {
        return this.ed;
    }

    private void ZAy(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j, JSONObject jSONObject2) throws JSONException {
        int size = arrayList.size() - 1;
        int i7 = 0;
        for (int i9 : iArr) {
            long j9 = j - (((long) i9) * 60000);
            while (size >= 0 && arrayList.get(size).longValue() >= j9) {
                i7++;
                size--;
            }
            if (i7 != 0) {
                jSONObject.put(str + i9, i7);
                int iOptInt = jSONObject2.optInt(str + i9) + i7;
                if (iOptInt != 0) {
                    jSONObject2.put(str + i9, iOptInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void ZAy(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i7;
        int i9;
        int i10;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ZAy("show_c_", jSONObject, this.ZAy, com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().JEb(), jElapsedRealtime, jSONObject2);
        ZAy("click_c_", jSONObject, this.f18320pc, com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().cMH(), jElapsedRealtime, jSONObject2);
        ZAy("v_play_c_", jSONObject, this.HFI, com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().par(), jElapsedRealtime, jSONObject2);
        ZAy("dislike_c_", jSONObject, this.CjQ, com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().NJ(), jElapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().HFI() && (i10 = this.JXf) != 0) {
            jSONObject.put("show_c_s", i10);
            int iOptInt = jSONObject2.optInt("show_c_s") + this.JXf;
            if (iOptInt != 0) {
                jSONObject2.put("show_c_s", iOptInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().qQ() && (i9 = this.ys) != 0) {
            jSONObject.put("click_c_s", i9);
            int iOptInt2 = jSONObject2.optInt("click_c_s") + this.ys;
            if (iOptInt2 != 0) {
                jSONObject2.put("click_c_s", iOptInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().CjQ() || (i7 = this.qQ) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i7);
        int iOptInt3 = jSONObject2.optInt("v_play_c_s") + this.qQ;
        if (iOptInt3 != 0) {
            jSONObject2.put("v_play_c_s", iOptInt3);
        }
    }

    public void ZAy() {
        this.bzE = SystemClock.elapsedRealtime();
        this.par = 0;
        this.ys = 0;
        this.JXf = 0;
        this.TH = 0;
        this.cMH = 0;
        this.qQ = 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public int compareTo(ZAy zAy) {
        return zAy.JXf - this.JXf;
    }
}
