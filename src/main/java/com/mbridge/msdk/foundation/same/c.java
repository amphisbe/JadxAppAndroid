package com.mbridge.msdk.foundation.same;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    public static abstract class a {
        public abstract void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar);
    }

    public static long a(long j, long j9) {
        return j >= 0 ? j : j9;
    }

    public static String b(List<CampaignEx> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (CampaignEx campaignEx : list) {
            if (campaignEx != null && campaignEx.getCreativeId() != 0) {
                arrayList.add(campaignEx);
            }
        }
        if (arrayList.size() == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            try {
                CampaignEx campaignEx2 = (CampaignEx) arrayList.get(i7);
                if (campaignEx2 != null) {
                    long creativeId = campaignEx2.getCreativeId();
                    if (i7 == arrayList.size() - 1) {
                        sb2.append(creativeId);
                    } else {
                        sb2.append(creativeId);
                        sb2.append(",");
                    }
                }
            } catch (Exception e2) {
                p0.b("SameCommon", "getCreativeID", e2);
            }
        }
        return sb2.toString();
    }

    public static boolean a(Context context, CampaignEx campaignEx) {
        if (context != null && campaignEx != null) {
            boolean zC = u0.c(context, campaignEx.getPackageName());
            boolean zC2 = u0.c(campaignEx);
            if (campaignEx.getWtick() == 1) {
                return true;
            }
            if (zC2 && zC) {
                return true;
            }
            if (!zC2 && !zC) {
                return true;
            }
        }
        return false;
    }

    public static void a(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.c cVar, a aVar) {
        a(campaignEx, context, cVar, aVar, 1);
    }

    public static void a(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.c cVar, a aVar, int i7) {
        int i9;
        if (campaignEx == null || aVar == null) {
            return;
        }
        if (cVar == null) {
            try {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        boolean zC = u0.c(campaignEx);
        int iD = u0.d(context, campaignEx.getPackageName());
        if (context != null) {
            try {
                i9 = f.b(context) ? 1 : 2;
            } catch (Exception e10) {
                p0.b("SameCommon", e10.getMessage());
                i9 = 0;
            }
        } else {
            i9 = 0;
        }
        e eVar = new e();
        eVar.a(BidResponsedEx.KEY_CID, campaignEx.getId());
        eVar.a(CampaignEx.JSON_KEY_WITHOUT_INSTALL_CHECK, Integer.valueOf(campaignEx.getWtick()));
        eVar.a(CampaignEx.JSON_KEY_RETARGET_OFFER, Integer.valueOf(campaignEx.getRetarget_offer()));
        eVar.a("ind", Integer.valueOf(iD));
        eVar.a("stage", Integer.valueOf(i7));
        eVar.a("ac", 0);
        eVar.a("per", Integer.valueOf(i9));
        if (zC) {
            if (iD != 1) {
                cVar.a("m_campaign_filtered", eVar);
                aVar.a("m_campaign_filtered", cVar);
            }
            cVar.a("m_campaign_ind_retarget", eVar);
            aVar.a("m_campaign_ind_retarget", cVar);
            return;
        }
        if (iD == 1) {
            cVar.a("m_campaign_filtered", eVar);
            aVar.a("m_campaign_filtered", cVar);
        }
        cVar.a("m_campaign_ind_unretarget", eVar);
        aVar.a("m_campaign_ind_unretarget", cVar);
    }

    public static boolean b(Context context, CampaignEx campaignEx) {
        if (context != null && campaignEx != null) {
            boolean zC = u0.c(context, campaignEx.getPackageName());
            if (u0.c(campaignEx) || campaignEx.getWtick() == 1 || !zC) {
                return true;
            }
        }
        return false;
    }

    public static byte[] b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length != 4) {
                return null;
            }
            byte[] bArr = new byte[4];
            for (int i7 = 0; i7 < 4; i7++) {
                int i9 = Integer.parseInt(strArrSplit[i7]);
                if (i9 >= 0 && i9 <= 255) {
                    bArr[i7] = (byte) i9;
                }
                return null;
            }
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                String str3 = "";
                if (strArrSplit.length == 2) {
                    String str4 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str4)) {
                        String str5 = strArrSplit[1];
                        if (str5 != null) {
                            str3 = str5;
                        }
                        jSONObject.put(str4, str3);
                    }
                } else if (strArrSplit.length == 1) {
                    String str6 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str6)) {
                        jSONObject.put(str6, "");
                    }
                }
            }
            return jSONObject;
        } catch (Exception e2) {
            p0.a("SameCommon", "coverReportMessage", e2);
            return null;
        } catch (Throwable th) {
            p0.a("SameCommon", "coverReportMessage", th);
            return null;
        }
    }

    public static String a(List<CampaignEx> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (int i7 = 0; i7 < list.size(); i7++) {
                try {
                    CampaignEx campaignEx = list.get(i7);
                    if (campaignEx != null) {
                        String id = campaignEx.getId();
                        if (i7 == list.size() - 1) {
                            sb2.append(id);
                        } else {
                            sb2.append(id);
                            sb2.append(",");
                        }
                    }
                } catch (Exception unused) {
                }
            }
            return sb2.toString();
        }
        return "";
    }

    public static String a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[1024];
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                int i7 = inputStream.read(bArr);
                if (i7 != -1) {
                    sb2.append(new String(bArr, 0, i7));
                } else {
                    return sb2.toString();
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
