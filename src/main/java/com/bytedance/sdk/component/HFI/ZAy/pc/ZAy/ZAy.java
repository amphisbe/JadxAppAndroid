package com.bytedance.sdk.component.HFI.ZAy.pc.ZAy;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements com.bytedance.sdk.component.HFI.ZAy.pc.ZAy {
    private String CjQ;
    private long HFI;
    private String JEb;
    private byte JXf;
    private int QgL;
    protected JSONObject ZAy;
    private byte cMH;
    private ed ed;
    private String par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private byte f18140pc;
    private long qQ;
    private long ys;

    public ZAy(String str, JSONObject jSONObject) {
        this.JEb = str;
        this.ZAy = jSONObject;
    }

    public static com.bytedance.sdk.component.HFI.ZAy.pc.ZAy JXf(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            int iOptInt2 = jSONObject.optInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
            ZAy zAy = new ZAy();
            zAy.ZAy((byte) iOptInt);
            zAy.ed((byte) iOptInt2);
            zAy.ZAy(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
            zAy.ZAy(jSONObject.optString("localId"));
            zAy.ed(jSONObject.optString("genTime"));
            zAy.ZAy(jSONObject.optInt("channel"));
            return zAy;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public long CjQ() {
        return this.ys;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public String HFI() {
        if (TextUtils.isEmpty(this.JEb)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.JEb);
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, qQ());
            jSONObject.put("genTime", QgL());
            jSONObject.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, (int) this.f18140pc);
            jSONObject.put("type", (int) this.JXf);
            jSONObject.put("channel", this.QgL);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public long JEb() {
        return this.HFI;
    }

    public String QgL() {
        return this.CjQ;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public ed ZAy() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public int cMH() {
        return this.QgL;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public byte ed() {
        return this.cMH;
    }

    public String par() {
        return this.par;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public byte pc() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public synchronized JSONObject qQ() {
        ed edVar;
        try {
            if (this.ZAy == null && (edVar = this.ed) != null) {
                this.ZAy = edVar.ZAy(par());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public byte ys() {
        return this.f18140pc;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public void ZAy(JSONObject jSONObject) {
        this.ZAy = jSONObject;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public void ed(String str) {
        this.CjQ = str;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public void ZAy(byte b8) {
        this.JXf = b8;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public void ed(long j) {
        this.HFI = j;
    }

    public ZAy(String str, ed edVar) {
        this.JEb = str;
        this.ed = edVar;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public void ZAy(String str) {
        this.JEb = str;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public void ed(byte b8) {
        this.f18140pc = b8;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public void ZAy(long j) {
        this.ys = j;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public void ZAy(int i7) {
        this.QgL = i7;
    }

    private ZAy() {
    }

    public void JXf(byte b8) {
        this.cMH = b8;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public String JXf() {
        return this.JEb;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy
    public void JXf(long j) {
        this.qQ = j;
    }
}
