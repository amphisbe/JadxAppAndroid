package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.par.ZAy.ed;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.BarrageMaskInfo;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {

    public static class ZAy {
        public String ZAy;
        public int ed;

        public ZAy(String str, int i7) {
            this.ZAy = str;
            this.ed = i7;
        }
    }

    private static com.bytedance.sdk.openadsdk.core.model.blP CjQ(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.blP blp = new com.bytedance.sdk.openadsdk.core.model.blP();
        if (jSONObject == null) {
            blp.pc(5);
            blp.ys(30);
            blp.HFI(70);
            blp.qQ(1);
            blp.CjQ(com.bytedance.sdk.openadsdk.core.model.blP.ZAy);
            blp.JXf(0);
            blp.ed(0);
            blp.ZAy(3);
            return blp;
        }
        blp.pc(jSONObject.optInt("ceiling_time", 5));
        blp.ys(jSONObject.optInt("ceiling_ratio", 30));
        blp.HFI(jSONObject.optInt("expand_ratio", 70));
        blp.qQ(jSONObject.optInt("back_type", 1));
        blp.CjQ(jSONObject.optInt("boc_return_type", com.bytedance.sdk.openadsdk.core.model.blP.ZAy));
        blp.JXf(jSONObject.optInt("pre_render_status", 0));
        blp.ed(jSONObject.optInt("pre_render_use_gecko", 0));
        blp.ZAy(jSONObject.optInt("pre_render_add_type", 3));
        return blp;
    }

    private static com.bytedance.sdk.openadsdk.core.model.HFI HFI(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.HFI hfi = new com.bytedance.sdk.openadsdk.core.model.HFI();
        hfi.ed(jSONObject.optString(TTVideoEngineInterface.PLAY_API_KEY_APPNAME));
        hfi.JXf(jSONObject.optString(CampaignEx.JSON_KEY_PACKAGE_NAME));
        hfi.ZAy(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
        hfi.ZAy(jSONObject.optDouble("score", -1.0d));
        hfi.ZAy(jSONObject.optInt("comment_num", -1));
        hfi.ed(jSONObject.optInt(CampaignEx.JSON_KEY_APP_SIZE, 0));
        hfi.pc(jSONObject.optString("app_category"));
        return hfi;
    }

    private static com.bytedance.sdk.openadsdk.core.model.CjQ JEb(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.model.CjQ();
        if (jSONObject == null) {
            cjQ.JXf(0);
            cjQ.pc(0);
            cjQ.ed(new ArrayList());
            cjQ.ys(0);
            cjQ.ZAy(new ArrayList());
            cjQ.ed(0);
            cjQ.ZAy(0);
            return cjQ;
        }
        cjQ.JXf(jSONObject.optInt("interceptor_x", 0));
        cjQ.pc(jSONObject.optInt("interceptor_y", 0));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i7)));
            }
        }
        cjQ.ed(arrayList);
        cjQ.ys(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i9));
            }
        }
        cjQ.ZAy(arrayList2);
        cjQ.ed(jSONObject.optInt("boc_index", 0));
        cjQ.ZAy(jSONObject.optInt("is_act", 0));
        return cjQ;
    }

    private static com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy JXf(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy zAy = new com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy();
        zAy.ZAy(jSONObject.optString("id"));
        zAy.ed(jSONObject.optString("md5"));
        zAy.JXf(jSONObject.optString("url"));
        return zAy;
    }

    private static Map<String, Object> QgL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    private static boolean ZAy(int i7) {
        return i7 == 2 || i7 == 3 || i7 == 8;
    }

    private static com.bytedance.sdk.openadsdk.core.model.bzE cMH(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.bzE bze = new com.bytedance.sdk.openadsdk.core.model.bzE();
        bze.ZAy(jSONObject.optInt("if_send_click", 0));
        return bze;
    }

    public static AdSlot ed(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("mCodeId", "");
        int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float fOptDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int iOptInt3 = jSONObject.optInt("mAdCount", 6);
        boolean zOptBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String strOptString2 = jSONObject.optString("mRewardName", "");
        int iOptInt4 = jSONObject.optInt("mRewardAmount", 0);
        String strOptString3 = jSONObject.optString("mMediaExtra", "");
        String strOptString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int iOptInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean zOptBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String strOptString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(strOptString).setImageAcceptedSize(iOptInt, iOptInt2).setExpressViewAcceptedSize(fOptDouble, fOptDouble2).setAdCount(iOptInt3).setSupportDeepLink(zOptBoolean).setRewardName(strOptString2).setRewardAmount(iOptInt4).setMediaExtra(strOptString3).setUserID(strOptString4).setNativeAdType(iOptInt5).setIsAutoPlay(zOptBoolean2).isExpressAd(zOptBoolean3).withBid(strOptString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    private static com.bytedance.sdk.openadsdk.core.model.TH par(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.TH th = new com.bytedance.sdk.openadsdk.core.model.TH();
        th.ZAy(jSONObject.optString("deeplink_url"));
        th.ed(jSONObject.optString("fallback_url"));
        th.ZAy(jSONObject.optInt("fallback_type"));
        return th;
    }

    private static com.bytedance.sdk.openadsdk.core.model.qQ pc(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("splash_clickarea", 2);
        int iOptInt2 = jSONObject.optInt("splash_layout_id", 1);
        long jOptLong = jSONObject.optLong("load_wait_time", 0L);
        long j = jOptLong >= 0 ? jOptLong : 0L;
        int iOptInt3 = jSONObject.optInt("skip_time", -1);
        com.bytedance.sdk.openadsdk.core.model.qQ qQVar = new com.bytedance.sdk.openadsdk.core.model.qQ();
        qQVar.ed(iOptInt);
        qQVar.JXf(iOptInt2);
        qQVar.ZAy(j);
        qQVar.ZAy(iOptInt3);
        return qQVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.nZD qQ(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.nZD nzd = new com.bytedance.sdk.openadsdk.core.model.nZD();
        if (jSONObject == null) {
            nzd.ZAy(10L);
            nzd.ed(20L);
            nzd.JXf(10L);
            nzd.pc(20L);
            nzd.ZAy("");
            return nzd;
        }
        nzd.ZAy(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        nzd.ed(jSONObject.optLong("straight_lp_showtime", 20L));
        nzd.JXf(jSONObject.optLong("onlyagg_loading_maxtime", 10L));
        nzd.pc(jSONObject.optLong("straight_agg_showtime", 20L));
        nzd.ZAy(jSONObject.optString("loading_text", ""));
        return nzd;
    }

    private static FilterWord ys(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    FilterWord filterWordYs = ys(jSONArrayOptJSONArray.optJSONObject(i7));
                    if (filterWordYs != null && filterWordYs.isValid()) {
                        filterWord.addOption(filterWordYs);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static Pair<com.bytedance.sdk.openadsdk.core.model.ZAy, ArrayList<Integer>> ZAy(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Vgq vgq) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.ZAy zAy = new com.bytedance.sdk.openadsdk.core.model.ZAy();
            zAy.ZAy(jSONObject.optString("request_id"));
            zAy.ZAy(jSONObject.optInt("ret"));
            zAy.ed(jSONObject.optInt("multi_ad_style", 0));
            zAy.ed(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
            String strOptString = jSONObject.optString("gdid_encrypted");
            zAy.ZAy(com.bytedance.sdk.openadsdk.core.model.lw.ZAy(jSONObject.optJSONObject("loop_config")));
            String strOptString2 = jSONObject.optString("auction_price");
            if (zAy.JXf() != 0) {
                return null;
            }
            zAy.ZAy(com.bytedance.sdk.openadsdk.core.model.ycf.ZAy(jSONObject.optString("multi_ad_config")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                jSONArrayOptJSONArray.length();
                int i7 = 0;
                ?? arrayList2 = zAy.cMH() ? new ArrayList() : null;
                while (i7 < jSONArrayOptJSONArray.length()) {
                    com.bytedance.sdk.openadsdk.core.model.hjQ hjqZAy = ZAy(jSONArrayOptJSONArray.optJSONObject(i7), adSlot, vgq, zAy, i7);
                    ?? r92 = arrayList2;
                    if (!zAy.cMH()) {
                        r92 = hjq;
                    }
                    int iZAy = ZAy(hjqZAy);
                    if (iZAy != 200) {
                        if (hjqZAy != null) {
                            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjqZAy, pOH.JXf(hjqZAy.uyq()), iZAy);
                        } else {
                            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, "", iZAy);
                        }
                        arrayList.add(Integer.valueOf(iZAy));
                        if (r92 != 0 && hjqZAy != null) {
                            r92.add(new ZAy(hjqZAy.NK(), iZAy));
                        }
                        if (hjqZAy != null && (hjqZAy.iXK() == 39 || hjqZAy.iXK() == 41)) {
                            zAy.ed(0);
                        }
                        jSONArrayOptJSONArray.remove(i7);
                        i7--;
                    } else {
                        hjqZAy.bzE(strOptString2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            hjqZAy.JEb(strOptString);
                        }
                        zAy.ZAy(hjqZAy);
                    }
                    i7++;
                    hjq = null;
                    arrayList2 = r92;
                }
                List<com.bytedance.sdk.openadsdk.core.model.hjQ> listPc = zAy.pc();
                ZAy(listPc, zAy);
                if (listPc != null) {
                    if (zAy.cMH() && listPc.size() == 1) {
                        zAy.ed(0);
                        listPc.get(0).CjQ(false);
                    }
                    int size = listPc.size();
                    jSONObject.put("creatives", jSONArrayOptJSONArray);
                    for (int i9 = 0; i9 < size; i9++) {
                        com.bytedance.sdk.openadsdk.core.model.hjQ hjq2 = listPc.get(i9);
                        if (hjq2 != null) {
                            hjq2.uBq(jSONObject.toString());
                        }
                    }
                }
                if (arrayList2 != 0 && !arrayList2.isEmpty()) {
                    ZAy((ArrayList<ZAy>) arrayList2);
                }
            }
            return new Pair<>(zAy, arrayList);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.AdInfoFactory", th.getMessage());
            return null;
        }
    }

    private static int JXf(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        int iZAy;
        String strJXf = pOH.JXf(hjq.uyq());
        if (hjq.vi() == 0) {
            iZAy = ZAy(hjq.UK());
            if (iZAy != 200) {
                com.bytedance.sdk.openadsdk.pc.JXf.JXf(hjq, strJXf, iZAy);
                return iZAy;
            }
        } else {
            iZAy = 200;
        }
        int iDs = hjq.Ds();
        if (iDs != 2 && iDs != 3) {
            if (iDs == 4) {
                int iZAy2 = ZAy(hjq.VR());
                if (iZAy2 == 200) {
                    return iZAy2;
                }
                com.bytedance.sdk.openadsdk.pc.JXf.JXf(hjq, strJXf, iZAy2);
                return iZAy2;
            }
            if (iDs != 8) {
                return iZAy;
            }
        }
        if (!pc(hjq) || !TextUtils.isEmpty(hjq.qOE())) {
            return iZAy;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.JXf(hjq, strJXf, 406);
        return 406;
    }

    private static boolean pc(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        return (hjq.EuA() || hjq.Jk()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int ed(com.bytedance.sdk.openadsdk.core.model.hjQ r8) {
        /*
            int r0 = r8.uyq()
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.pOH.JXf(r0)
            int r1 = r8.vi()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != 0) goto L1c
            com.bytedance.sdk.openadsdk.core.model.TH r1 = r8.UK()
            int r1 = ZAy(r1)
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r8, r0, r1)
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r3 = r8.Ds()
            r4 = 2
            r5 = 406(0x196, float:5.69E-43)
            r6 = 417(0x1a1, float:5.84E-43)
            r7 = 407(0x197, float:5.7E-43)
            if (r3 == r4) goto L79
            r4 = 3
            if (r3 == r4) goto L79
            r4 = 4
            if (r3 == r4) goto L35
            r4 = 8
            if (r3 == r4) goto L79
            goto L8d
        L35:
            com.bytedance.sdk.openadsdk.core.model.HFI r3 = r8.VR()
            if (r3 != 0) goto L40
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r8, r0, r7)
            r1 = r7
            goto L8d
        L40:
            java.lang.String r4 = r3.JXf()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L59
            java.lang.String r4 = r3.ZAy()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L59
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r8, r0, r6)
            r1 = r6
            goto L8d
        L59:
            java.lang.String r4 = r3.JXf()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L69
            r1 = 416(0x1a0, float:5.83E-43)
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r8, r0, r1)
            goto L8d
        L69:
            java.lang.String r3 = r3.ZAy()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L8d
            r1 = 408(0x198, float:5.72E-43)
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r8, r0, r1)
            goto L8d
        L79:
            boolean r3 = pc(r8)
            if (r3 == 0) goto L8d
            java.lang.String r3 = r8.qOE()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L8d
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r8, r0, r5)
            r1 = r5
        L8d:
            if (r1 == r6) goto L9a
            if (r1 == r7) goto L9a
            if (r1 != r5) goto L94
            goto L9a
        L94:
            if (r1 == r2) goto L99
            com.bytedance.sdk.openadsdk.pc.JXf.ed(r8, r0, r1)
        L99:
            return r2
        L9a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ed.ed(com.bytedance.sdk.openadsdk.core.model.hjQ):int");
    }

    private static void ZAy(List<com.bytedance.sdk.openadsdk.core.model.hjQ> list, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = list.get(0);
        if (!zAy.cMH() || hjq == null || !hjq.jBV() || pOH.RMZ() == 0) {
            return;
        }
        zAy.ed(0);
        hjq.CjQ(false);
    }

    public static com.bytedance.sdk.openadsdk.core.model.hjQ ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return ZAy(jSONObject, null, null, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0692 A[PHI: r0
  0x0692: PHI (r0v84 int) = (r0v83 int), (r0v132 int) binds: [B:165:0x067e, B:170:0x068f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.openadsdk.core.model.hjQ ZAy(org.json.JSONObject r16, com.bytedance.sdk.openadsdk.AdSlot r17, com.bytedance.sdk.openadsdk.core.model.Vgq r18, com.bytedance.sdk.openadsdk.core.model.ZAy r19, int r20) {
        /*
            Method dump skipped, instruction units count: 2052
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ed.ZAy(org.json.JSONObject, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.Vgq, com.bytedance.sdk.openadsdk.core.model.ZAy, int):com.bytedance.sdk.openadsdk.core.model.hjQ");
    }

    private static void ZAy(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("iv_skip_time", -1);
            int iOptInt2 = jSONObject.optInt("rv_skip_time", -1);
            if (iOptInt != -1) {
                hjq.Dh(iOptInt);
            }
            if (iOptInt2 != -1) {
                hjq.Al(iOptInt2);
            }
        }
    }

    private static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, -1);
            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.par.ZAy, ed.ZAy> ZAy(String str, int i7, int i9) {
        int iJXf;
        int iYs;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i9 == 1 || i9 == 5) {
            iJXf = 0;
            iYs = 0;
        } else {
            iJXf = DZJ.JXf(uLe.ZAy());
            iYs = DZJ.ys(uLe.ZAy());
            if (i7 == 2) {
                iYs = iJXf;
                iJXf = iYs;
            }
        }
        com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.ys ysVar = new com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.ys(uLe.ZAy(), iJXf, iYs);
        return new Pair<>(ysVar.ZAy(str, (File) null, new ArrayList()), ysVar.HFI);
    }

    private static void ZAy(com.bytedance.sdk.openadsdk.core.par.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        zAy.ZAy(hjq);
        if (!ZAy(hjq.Ds())) {
            hjq.Vgq(2);
        }
        hjq.par(1);
        hjq.ZAy(zAy);
        if (!TextUtils.isEmpty(zAy.pc())) {
            hjq.VN(zAy.pc());
        }
        if (!TextUtils.isEmpty(zAy.ys())) {
            hjq.nZD(zAy.ys());
        }
        hjq.YF(zAy.HFI());
        hjq.ZAy((com.bytedance.sdk.openadsdk.core.model.HFI) null);
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = hjq.JA();
        if (edVarJA == null) {
            edVarJA = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed();
        }
        edVarJA.JXf(zAy.qQ());
        edVarJA.ZAy(zAy.CjQ());
        edVarJA.HFI((String) null);
        edVarJA.ed((String) null);
        edVarJA.pc((String) null);
        hjq.ZAy(edVarJA);
        if (zAy.ed() != null && !TextUtils.isEmpty(zAy.ed().ys())) {
            com.bytedance.sdk.openadsdk.core.model.YF yf = new com.bytedance.sdk.openadsdk.core.model.YF();
            yf.ZAy(zAy.ed().ys());
            yf.ZAy(zAy.ed().ed());
            yf.ed(zAy.ed().JXf());
            hjq.ZAy(yf);
            return;
        }
        if (hjq.DX() == null) {
            com.bytedance.sdk.openadsdk.core.model.YF yf2 = new com.bytedance.sdk.openadsdk.core.model.YF();
            yf2.ZAy("https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/static/images/2023620white.jpeg");
            yf2.ZAy(98);
            yf2.ed(98);
            hjq.ZAy(yf2);
        }
    }

    private static com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed ZAy(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, boolean z3) {
        int iOptInt;
        if (jSONObject == null) {
            return null;
        }
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed();
        edVar.ed(jSONObject.optInt("cover_height"));
        edVar.JXf(jSONObject.optInt("cover_width"));
        edVar.ZAy(jSONObject.optString(IVideoEventLogger.LOG_CALLBCK_RESOLUTION));
        edVar.ZAy(jSONObject.optLong("size"));
        double dOptDouble = jSONObject.optDouble("video_duration", 0.0d);
        edVar.ZAy(dOptDouble);
        int i7 = 1;
        int iOptInt2 = jSONObject.optInt("replay_time", 1);
        if (dOptDouble <= 15.0d && hjq.zEM() != 1 && com.bytedance.sdk.openadsdk.core.model.hjQ.ys(hjq)) {
            i7 = iOptInt2;
        }
        edVar.cMH(i7);
        edVar.ed(jSONObject.optString("cover_url"));
        edVar.JXf(jSONObject.optString(CampaignEx.JSON_KEY_VIDEO_URL));
        edVar.pc(jSONObject.optString(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD));
        edVar.ys(jSONObject.optString("playable_download_url"));
        edVar.HFI(jSONObject.optString(BarrageMaskInfo.KEY_MASK_FILE_HASH));
        edVar.CjQ(jSONObject.optInt("if_playable_loading_show", 0));
        edVar.JEb(jSONObject.optInt("remove_loading_page_type", 0));
        edVar.ZAy(jSONObject.optInt("fallback_endcard_judge", 0));
        edVar.ys(jSONObject.optInt("video_preload_size", 307200));
        edVar.HFI(jSONObject.optInt("reward_video_cached_type", 0));
        edVar.qQ(jSONObject.optInt("execute_cached_type", 0));
        if (z3) {
            iOptInt = jSONObject.optInt("endcard_render", 0);
        } else {
            iOptInt = jSONObject.optInt("endcard_render", -1);
        }
        edVar.pc(iOptInt);
        return edVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ r5) {
        /*
            r0 = 401(0x191, float:5.62E-43)
            r1 = 0
            if (r5 != 0) goto Lb
            java.lang.String r5 = ""
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r1, r5, r0)
            return r0
        Lb:
            int r2 = r5.uyq()
            java.lang.String r2 = com.bytedance.sdk.openadsdk.utils.pOH.JXf(r2)
            java.lang.String r3 = r5.dsM()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto Lbd
            java.lang.String r3 = r5.dsM()
            int r3 = r3.length()
            r4 = 1
            if (r3 > r4) goto L2a
            goto Lbd
        L2a:
            boolean r3 = r5.Jk()
            if (r3 == 0) goto L64
            int r3 = r5.uyq()
            if (r3 >= 0) goto L47
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.qzz()
            if (r3 == 0) goto L44
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.qzz()
            r3.getDurationSlotType()
            goto L47
        L44:
            r5.GQ()
        L47:
            boolean r3 = r5.RU()
            if (r3 == 0) goto L4f
            java.lang.String r2 = "fullscreen_interstitial_ad"
        L4f:
            java.lang.String r3 = r5.Xs()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L5f
            java.lang.String r3 = "load_html_fail"
            com.bytedance.sdk.openadsdk.pc.JXf.ed(r5, r2, r3, r1)
            return r0
        L5f:
            java.lang.String r0 = "load_html_success"
            com.bytedance.sdk.openadsdk.pc.JXf.ed(r5, r2, r0, r1)
        L64:
            int r0 = r5.vi()
            if (r0 != 0) goto La9
            int r0 = r5.GZ()
            r1 = 2
            r3 = 200(0xc8, float:2.8E-43)
            if (r0 == r1) goto L9b
            r1 = 3
            if (r0 == r1) goto L9b
            r1 = 4
            if (r0 == r1) goto L9b
            r1 = 5
            if (r0 == r1) goto L89
            r1 = 15
            if (r0 == r1) goto L89
            r1 = 16
            if (r0 == r1) goto L9b
            r1 = 50
            if (r0 == r1) goto L89
            goto La9
        L89:
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed r0 = r5.JA()
            boolean r1 = r5.EuA()
            int r0 = ZAy(r0, r1)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r5, r2, r0)
            return r0
        L9b:
            java.util.List r0 = r5.sSc()
            int r0 = ZAy(r0)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r5, r2, r0)
            return r0
        La9:
            com.bytedance.sdk.openadsdk.core.settings.HFI r0 = com.bytedance.sdk.openadsdk.core.settings.TH.JA()
            boolean r0 = r0.gMv()
            if (r0 == 0) goto Lb8
            int r5 = JXf(r5)
            goto Lbc
        Lb8:
            int r5 = ed(r5)
        Lbc:
            return r5
        Lbd:
            r0 = 402(0x192, float:5.63E-43)
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(r5, r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ed.ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ):int");
    }

    private static int ZAy(com.bytedance.sdk.openadsdk.core.model.TH th) {
        if (th == null) {
            return 200;
        }
        if (TextUtils.isEmpty(th.ZAy())) {
            return 403;
        }
        if (TextUtils.isEmpty(th.ed())) {
            return 404;
        }
        return (th.JXf() == 1 || th.JXf() == 2) ? 200 : 405;
    }

    private static int ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar, boolean z3) {
        if (edVar == null) {
            return 413;
        }
        if (TextUtils.isEmpty(edVar.par())) {
            return 414;
        }
        return (z3 || !TextUtils.isEmpty(edVar.cMH())) ? 200 : 415;
    }

    private static int ZAy(com.bytedance.sdk.openadsdk.core.model.HFI hfi) {
        if (hfi == null) {
            return 407;
        }
        if (TextUtils.isEmpty(hfi.ZAy())) {
            return 408;
        }
        return TextUtils.isEmpty(hfi.JXf()) ? 416 : 200;
    }

    private static int ZAy(List<com.bytedance.sdk.openadsdk.core.model.YF> list) {
        if (list == null) {
            return 409;
        }
        if (list.size() <= 0) {
            return 410;
        }
        for (com.bytedance.sdk.openadsdk.core.model.YF yf : list) {
            if (yf == null) {
                return 411;
            }
            if (TextUtils.isEmpty(yf.ZAy())) {
                return 412;
            }
        }
        return 200;
    }

    private static void ZAy(final ArrayList<ZAy> arrayList) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("multiple_ads_parsing_error", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.core.ed.1
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                for (ZAy zAy : arrayList) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(BidResponsedEx.KEY_CID, zAy.ZAy);
                    jSONObject2.put("error_msg", zAy.ed);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("multiple_ads_parsing_error").ed(jSONObject.toString());
            }
        });
    }
}
