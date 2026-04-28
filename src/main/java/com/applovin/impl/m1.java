package com.applovin.impl;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.DataLoaderHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m1 extends z1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private JSONObject f14693i;

    public m1(com.applovin.impl.sdk.k kVar) {
        super(kVar, y1.b.ERROR);
    }

    public void a(String str, Throwable th) {
        a(str, th, new HashMap());
    }

    public void b() {
        this.f14693i = JsonUtils.deserialize((String) this.f16415a.a(l4.f14321I));
    }

    public void a(String str, String str2, Throwable th) {
        a(str, str2, th, new HashMap());
    }

    public void a(String str, String str2, Throwable th, Map map) {
        a(AbstractC3879d.n(str, ":", str2), th, map);
    }

    public void a(String str, Throwable th, Map map) {
        map.put("source", str);
        map.put("top_main_method", th.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        for (Throwable th2 : th.getSuppressed()) {
            HashMap map2 = new HashMap();
            CollectionUtils.putStringIfValid("source", str, map2);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), map2);
            CollectionUtils.putStringIfValid("suppressed_throwable", th2.toString(), map2);
            arrayList.add(map2);
        }
        a(y1.f16349s0, arrayList, 0L);
    }

    public void a(String str, String str2, com.applovin.impl.sdk.ad.b bVar) {
        HashMap mapR = Z1.a.r("source", str, "error_message", str2);
        if (bVar != null) {
            mapR.putAll(a2.a((AppLovinAdImpl) bVar));
            mapR.putAll(a2.a(bVar));
            boolean zQ0 = bVar.Q0();
            mapR.put("is_video_stream", String.valueOf(zQ0));
            if (zQ0 && (bVar instanceof com.applovin.impl.sdk.ad.a)) {
                CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_VIDEO_URL, ((com.applovin.impl.sdk.ad.a) bVar).q1(), mapR);
            } else {
                CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_VIDEO_URL, bVar.S(), mapR);
            }
        }
        d(y1.f16359x0, mapR);
    }

    public void a(String str, String str2, int i7, String str3) {
        List listA = a(str2);
        boolean z3 = listA != null;
        if (z3 && listA.contains(Integer.valueOf(i7))) {
            return;
        }
        if (z3 || i7 >= 400) {
            HashMap map = new HashMap(4);
            map.put("source", str);
            map.put("url", StringUtils.emptyIfNull(str2));
            map.put(Module.ResponseKey.Code, String.valueOf(i7));
            map.put("error_message", a2.a(str3));
            d(y1.f16287A0, map);
        }
    }

    private List a(String str) {
        List<Integer> integerList = JsonUtils.getIntegerList(this.f14693i, StringUtils.getHost(str), null);
        return integerList == null ? JsonUtils.getIntegerList(this.f14693i, DataLoaderHelper.PRELOAD_DEFAULT_SCENE, null) : integerList;
    }
}
