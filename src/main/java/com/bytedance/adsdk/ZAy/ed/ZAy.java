package com.bytedance.adsdk.ZAy.ed;

import com.bytedance.adsdk.ZAy.ed.JXf.ZAy.CjQ;
import com.bytedance.adsdk.ZAy.ed.JXf.ZAy.HFI;
import com.bytedance.adsdk.ZAy.ed.JXf.ZAy.JEb;
import com.bytedance.adsdk.ZAy.ed.JXf.ZAy.JXf;
import com.bytedance.adsdk.ZAy.ed.JXf.ZAy.cMH;
import com.bytedance.adsdk.ZAy.ed.JXf.ZAy.ed;
import com.bytedance.adsdk.ZAy.ed.JXf.ZAy.pc;
import com.bytedance.adsdk.ZAy.ed.JXf.ZAy.qQ;
import com.bytedance.adsdk.ZAy.ed.JXf.ZAy.ys;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static final com.bytedance.adsdk.ZAy.ed.JXf.ZAy ZAy;
    private com.bytedance.adsdk.ZAy.ed.ed.ZAy JXf;
    private final com.bytedance.adsdk.ZAy.ed.JXf.ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> f17117pc = new LinkedList();
    private String ys;

    static {
        int i7 = 8;
        HFI[] hfiArr = {new cMH(), new pc(), new JEb(), new ed(), new ys(), new com.bytedance.adsdk.ZAy.ed.JXf.ZAy.ZAy(), new qQ(), new JXf(), new CjQ()};
        final com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy = new com.bytedance.adsdk.ZAy.ed.JXf.ZAy() { // from class: com.bytedance.adsdk.ZAy.ed.ZAy.1
            @Override // com.bytedance.adsdk.ZAy.ed.JXf.ZAy
            public int ZAy(String str, int i9, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque) {
                return i9;
            }
        };
        while (i7 >= 0) {
            final HFI hfi = hfiArr[i7];
            i7--;
            zAy = new com.bytedance.adsdk.ZAy.ed.JXf.ZAy() { // from class: com.bytedance.adsdk.ZAy.ed.ZAy.2
                @Override // com.bytedance.adsdk.ZAy.ed.JXf.ZAy
                public int ZAy(String str, int i9, Deque<com.bytedance.adsdk.ZAy.ed.ed.ZAy> deque) {
                    return hfi.ZAy(str, i9, deque, zAy);
                }
            };
        }
        ZAy = zAy;
    }

    private ZAy(String str, com.bytedance.adsdk.ZAy.ed.JXf.ZAy zAy) {
        this.ed = zAy;
        this.ys = str;
        try {
            ZAy();
        } catch (Exception e2) {
            throw new com.bytedance.adsdk.ZAy.ZAy.ed(str, e2);
        }
    }

    public static ZAy ZAy(String str) {
        return new ZAy(str, ZAy);
    }

    private void ZAy() {
        int length = this.ys.length();
        int i7 = 0;
        while (i7 < length) {
            int iZAy = this.ed.ZAy(this.ys, i7, this.f17117pc);
            if (iZAy == i7) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.ys.substring(0, i7));
            }
            i7 = iZAy;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.ZAy.ed.ed.ZAy zAyPollFirst = this.f17117pc.pollFirst();
            if (zAyPollFirst == null) {
                this.JXf = com.bytedance.adsdk.ZAy.ed.ys.ed.ZAy(arrayList, this.ys, i7);
                this.f17117pc = null;
                return;
            }
            arrayList.add(0, zAyPollFirst);
        }
    }

    public <T> T ZAy(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("default_key", jSONObject);
        return (T) ZAy(map);
    }

    public <T> T ZAy(Map<String, JSONObject> map) {
        return (T) this.JXf.ZAy(map);
    }
}
