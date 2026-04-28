package com.bytedance.adsdk.ugeno.ZAy;

import com.mbridge.msdk.video.bt.component.e;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private String CjQ;
    private ZAy HFI;
    private int JEb = 1;
    private int JXf;
    private Map<String, TreeMap<Float, String>> ZAy;
    private JSONObject cMH;
    private long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f17213pc;
    private String qQ;
    private long ys;

    public static class ZAy {
        public String ZAy;
        public String ed;
    }

    public String CjQ() {
        return this.qQ;
    }

    public long HFI() {
        return this.ys;
    }

    public String JEb() {
        return this.CjQ;
    }

    public long JXf() {
        return this.ed;
    }

    public JSONObject ZAy() {
        return this.cMH;
    }

    public int cMH() {
        return this.JEb;
    }

    public Map<String, TreeMap<Float, String>> ed() {
        return this.ZAy;
    }

    public int pc() {
        return this.JXf;
    }

    public ZAy qQ() {
        return this.HFI;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AnimationModel{mKeyFramesMap=");
        sb2.append(this.ZAy);
        sb2.append(", mDuration=");
        sb2.append(this.ed);
        sb2.append(", mPlayCount=");
        sb2.append(this.JXf);
        sb2.append(", mPlayDirection=");
        sb2.append(this.f17213pc);
        sb2.append(", mDelay=");
        sb2.append(this.ys);
        sb2.append(", mName=");
        sb2.append(this.CjQ);
        sb2.append(", mPlayState=");
        sb2.append(this.JEb);
        sb2.append(", mTransformOrigin='");
        sb2.append(this.HFI);
        sb2.append("', mTimingFunction='");
        return e.i(sb2, this.qQ, "'}");
    }

    public String ys() {
        return this.f17213pc;
    }

    public void JXf(String str) {
        this.CjQ = str;
    }

    public void ZAy(JSONObject jSONObject) {
        this.cMH = jSONObject;
    }

    public void ed(long j) {
        this.ys = j;
    }

    public void ZAy(Map<String, TreeMap<Float, String>> map) {
        this.ZAy = map;
    }

    public void ed(String str) {
        this.qQ = str;
    }

    public void ZAy(long j) {
        this.ed = j;
    }

    public void ed(int i7) {
        this.JEb = i7;
    }

    public void ZAy(int i7) {
        this.JXf = i7;
    }

    public void ZAy(String str) {
        this.f17213pc = str;
    }

    public void ZAy(ZAy zAy) {
        this.HFI = zAy;
    }
}
