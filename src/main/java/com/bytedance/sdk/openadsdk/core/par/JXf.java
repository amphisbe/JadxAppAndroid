package com.bytedance.sdk.openadsdk.core.par;

import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.par.JXf.ZAy;
import com.bytedance.sdk.openadsdk.core.par.ed.JXf;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    protected String CjQ;
    protected List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> HFI;
    protected ZAy.EnumC0133ZAy JXf;
    private hjQ QgL;
    protected int ZAy;
    private String cMH;
    protected int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected ZAy.ed f18567pc;
    protected List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> qQ;
    protected String ys;
    private final AtomicBoolean par = new AtomicBoolean(false);
    protected String JEb = "endcard_click";

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.par.JXf$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[ZAy.ed.values().length];
            ZAy = iArr;
            try {
                iArr[ZAy.ed.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[ZAy.ed.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[ZAy.ed.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public JXf(int i7, int i9, ZAy.EnumC0133ZAy enumC0133ZAy, ZAy.ed edVar, String str, List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list, List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list2, String str2) {
        this.HFI = new ArrayList();
        this.qQ = new ArrayList();
        this.ZAy = i7;
        this.ed = i9;
        this.JXf = enumC0133ZAy;
        this.f18567pc = edVar;
        this.ys = str;
        this.HFI = list;
        this.qQ = list2;
        this.CjQ = str2;
    }

    public String HFI() {
        return this.ys;
    }

    public int JXf() {
        return this.ed;
    }

    public void ZAy(long j) {
        com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(null, this.HFI, null, j, this.cMH, new JXf.ed(this.JEb, this.QgL), null);
    }

    public int ed() {
        return this.ZAy;
    }

    public String pc() {
        int i7 = AnonymousClass1.ZAy[this.f18567pc.ordinal()];
        if (i7 == 1) {
            ZAy.EnumC0133ZAy enumC0133ZAy = this.JXf;
            if (enumC0133ZAy == ZAy.EnumC0133ZAy.IMAGE) {
                return e.i(new StringBuilder("<html><head></head><body style=\"margin:0;padding:0\"><img src=\""), this.ys, "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>");
            }
            if (enumC0133ZAy == ZAy.EnumC0133ZAy.JAVASCRIPT) {
                return e.i(new StringBuilder("<script src=\""), this.ys, "\"></script>");
            }
            return null;
        }
        if (i7 == 2) {
            return this.ys;
        }
        if (i7 != 3) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"");
        sb2.append(this.ZAy);
        sb2.append("\" height=\"");
        sb2.append(this.ed);
        sb2.append("\" src=\"");
        return e.i(sb2, this.ys, "\"></iframe>");
    }

    public String ys() {
        if (this.f18567pc == ZAy.ed.STATIC_RESOURCE && this.JXf == ZAy.EnumC0133ZAy.IMAGE) {
            return this.ys;
        }
        return null;
    }

    public static float ZAy(int i7, int i9, int i10, int i11, ZAy.ed edVar, ZAy.EnumC0133ZAy enumC0133ZAy) {
        if (i9 == 0 || i11 == 0) {
            return 0.0f;
        }
        float f5 = i7;
        float f10 = i10;
        return ZAy(edVar, enumC0133ZAy) / ((Math.abs((f5 - f10) / f5) + Math.abs((f5 / i9) - (f10 / i11))) + 1.0f);
    }

    public void ed(long j) {
        if (this.par.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.par.ed.JXf.ed((hjQ) null, this.qQ, (com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy) null, j, this.cMH, (String) null);
        }
    }

    public static JXf ed(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        String strOptString = jSONObject.optString("creativeType", ZAy.EnumC0133ZAy.NONE.toString());
        String strOptString2 = jSONObject.optString("resourceType", ZAy.ed.HTML_RESOURCE.toString());
        String strOptString3 = jSONObject.optString("contentUrl");
        String strOptString4 = jSONObject.optString("clickThroughUri");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
            arrayList.add(new JXf.ZAy(jSONArrayOptJSONArray.optString(i7)).ZAy());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
            arrayList2.add(new JXf.ZAy(jSONArrayOptJSONArray2.optString(i9)).ZAy());
        }
        return new JXf(iOptInt, iOptInt2, ZAy.EnumC0133ZAy.valueOf(strOptString), ZAy.ed.valueOf(strOptString2), strOptString3, arrayList, arrayList2, strOptString4);
    }

    private static float ZAy(ZAy.ed edVar, ZAy.EnumC0133ZAy enumC0133ZAy) {
        int i7 = AnonymousClass1.ZAy[edVar.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                return i7 != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        }
        if (ZAy.EnumC0133ZAy.JAVASCRIPT.equals(enumC0133ZAy)) {
            return 1.0f;
        }
        return ZAy.EnumC0133ZAy.IMAGE.equals(enumC0133ZAy) ? 0.8f : 0.0f;
    }

    public void ZAy(String str) {
        this.cMH = str;
    }

    public JSONObject ZAy() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.ZAy);
        jSONObject.put("height", this.ed);
        jSONObject.put("creativeType", this.JXf.toString());
        jSONObject.put("resourceType", this.f18567pc.toString());
        jSONObject.put("contentUrl", this.ys);
        jSONObject.put("clickThroughUri", this.CjQ);
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.HFI));
        jSONObject.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.qQ));
        return jSONObject;
    }

    public void ZAy(hjQ hjq) {
        this.QgL = hjq;
    }
}
