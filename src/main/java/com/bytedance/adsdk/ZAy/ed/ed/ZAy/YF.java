package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class YF extends uLe {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final ThreadLocal<StringBuilder> f17118pc = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.ZAy.ed.ed.ZAy.YF.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public YF() {
        super(com.bytedance.adsdk.ZAy.ed.pc.JXf.PLUS);
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        Object objZAy;
        Object objZAy2 = this.ZAy.ZAy(map);
        if (objZAy2 == null || (objZAy = this.ed.ZAy(map)) == null) {
            return null;
        }
        if (!(objZAy2 instanceof String) && !(objZAy instanceof String)) {
            return com.bytedance.adsdk.ZAy.ed.ys.ZAy.CjQ.ZAy((Number) objZAy2, (Number) objZAy);
        }
        StringBuilder sb2 = f17118pc.get();
        sb2.append(objZAy2);
        sb2.append(objZAy);
        String string = sb2.toString();
        sb2.setLength(0);
        return string;
    }
}
