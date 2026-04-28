package com.bytedance.adsdk.ugeno.pc.ed;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.pc.HFI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy {
    public static final HashSet<String> ZAy = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"));
    protected String CjQ;
    protected Map<String, String> HFI;
    protected com.bytedance.adsdk.ugeno.ed.JXf JXf;
    protected HFI.ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected String f17239pc;
    protected String qQ;
    protected String ys;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.pc.ed.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0062ZAy {
        public static ZAy ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
            ZAy ZAy;
            if (zAy == null) {
                return null;
            }
            com.bytedance.adsdk.ugeno.pc.ed edVarZAy = com.bytedance.adsdk.ugeno.pc.pc.ZAy(zAy.ed());
            return (edVarZAy == null || (ZAy = edVarZAy.ZAy(jXf, str, zAy)) == null) ? new JXf(jXf, str, zAy) : ZAy;
        }
    }

    public ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
        this.JXf = jXf;
        this.ed = zAy;
        this.qQ = str;
        ys();
    }

    private void ys() {
        HFI.ZAy zAy = this.ed;
        if (zAy == null) {
            return;
        }
        this.f17239pc = zAy.ZAy();
        this.ys = this.ed.ed();
        Map<String, String> mapJXf = this.ed.JXf();
        this.HFI = mapJXf;
        if (mapJXf == null || mapJXf.isEmpty() || !this.HFI.containsKey("emitCustomEvent")) {
            return;
        }
        this.CjQ = this.HFI.get("emitCustomEvent");
    }

    public void JXf() {
        if (pc()) {
            HFI.ZAy zAy = new HFI.ZAy();
            zAy.ZAy("custom");
            zAy.ed("emit");
            HashMap map = new HashMap();
            map.put("name", this.CjQ);
            zAy.ZAy(map);
            new ed(this.JXf, this.ys, zAy).ZAy();
        }
    }

    public abstract void ZAy();

    public void ed() {
        JXf();
    }

    public boolean pc() {
        return !TextUtils.isEmpty(this.CjQ);
    }
}
