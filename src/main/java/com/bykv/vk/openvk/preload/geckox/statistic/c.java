package com.bykv.vk.openvk.preload.geckox.statistic;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.just.agentweb.DefaultWebClient;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static void a(com.bykv.vk.openvk.preload.geckox.b bVar, com.bykv.vk.openvk.preload.geckox.buffer.a.a aVar) {
        IStatisticMonitor iStatisticMonitorQ = bVar.q();
        if (iStatisticMonitorQ != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("params_for_special", "gecko");
                jSONObject.put("device_id", bVar.r());
                jSONObject.put("os", 0);
                jSONObject.put("app_version", bVar.o());
                jSONObject.put("api_version", "v3");
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, bVar.k());
                jSONObject.put("x_tt_logid", aVar.f16986e);
                jSONObject.put("http_status", aVar.f16988g);
                jSONObject.put("err_msg", aVar.f16985d);
                if (TextUtils.isEmpty(aVar.f16986e)) {
                    jSONObject.put("deployments_info", aVar.f16983b);
                    jSONObject.put("local_info", aVar.f16982a);
                    jSONObject.put("custom_info", aVar.f16984c);
                } else {
                    jSONObject.put("deployments_info", "");
                    jSONObject.put("local_info", "");
                    jSONObject.put("custom_info", "");
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Build.VERSION.SDK_INT);
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, sb2.toString());
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "android");
                jSONObject.put("device_model", Build.MODEL);
                jSONObject.put("ac", aVar.f16987f);
                iStatisticMonitorQ.upload("geckosdk_query_pkgs", jSONObject);
            } catch (Throwable th) {
                GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
    }

    private static List<StatisticModel.PackageStatisticModel.DownloadFailRecords> b(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    private static Integer a(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return Integer.valueOf(list.size());
    }

    private static void a(com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar, List<StatisticModel.PackageStatisticModel> list) {
        if (aVar.f17101z && aVar.f17074A) {
            StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel);
            packageStatisticModel.statsType = 0;
            packageStatisticModel.accessKey = aVar.f17078a;
            packageStatisticModel.groupName = aVar.f17079b;
            packageStatisticModel.channel = aVar.f17080c;
            packageStatisticModel.f17073ac = aVar.f17089n;
            packageStatisticModel.id = aVar.f17091p;
            packageStatisticModel.downloadRetryTimes = a(aVar.f17096u);
            packageStatisticModel.downloadUrl = aVar.f17095t;
            packageStatisticModel.downloadFailRecords = b(aVar.f17096u);
            packageStatisticModel.downloadDuration = Long.valueOf(aVar.f17098w - aVar.f17097v);
            if (aVar.f17075B) {
                StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                list.add(packageStatisticModel2);
                packageStatisticModel2.accessKey = aVar.f17078a;
                packageStatisticModel2.groupName = aVar.f17079b;
                packageStatisticModel2.statsType = 2;
                packageStatisticModel2.id = aVar.f17091p;
                packageStatisticModel2.channel = aVar.f17080c;
                packageStatisticModel2.activeCheckDuration = Long.valueOf(aVar.f17099x - aVar.f17098w);
                packageStatisticModel2.applyDuration = Long.valueOf(aVar.f17100y - aVar.f17099x);
                return;
            }
            StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel3);
            packageStatisticModel3.statsType = 3;
            packageStatisticModel3.accessKey = aVar.f17078a;
            packageStatisticModel3.groupName = aVar.f17079b;
            packageStatisticModel3.errCode = "500";
            packageStatisticModel3.id = aVar.f17091p;
            packageStatisticModel3.channel = aVar.f17080c;
            packageStatisticModel3.errMsg = aVar.f17077D;
            return;
        }
        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
        list.add(packageStatisticModel4);
        packageStatisticModel4.statsType = 1;
        packageStatisticModel4.accessKey = aVar.f17078a;
        packageStatisticModel4.groupName = aVar.f17079b;
        packageStatisticModel4.channel = aVar.f17080c;
        packageStatisticModel4.f17073ac = aVar.f17089n;
        packageStatisticModel4.id = aVar.f17091p;
        packageStatisticModel4.downloadRetryTimes = a(aVar.f17096u);
        packageStatisticModel4.downloadUrl = aVar.f17095t;
        packageStatisticModel4.downloadFailRecords = b(aVar.f17096u);
        if (!aVar.f17101z) {
            packageStatisticModel4.errCode = "300";
            List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list2 = aVar.f17096u;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            packageStatisticModel4.errMsg = aVar.f17096u.get(0).reason;
            return;
        }
        if (aVar.f17074A) {
            return;
        }
        packageStatisticModel4.errCode = "450";
        packageStatisticModel4.errMsg = aVar.f17076C;
    }

    public static void a(final com.bykv.vk.openvk.preload.geckox.b bVar, a aVar) {
        StatisticModel statisticModel;
        ArrayList arrayList = new ArrayList();
        for (com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar2 : aVar.a()) {
            if (aVar2.f17081d != null || aVar2.f17083f != 0) {
                if (aVar2.f17085h && aVar2.f17086i) {
                    StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel);
                    packageStatisticModel.statsType = 100;
                    packageStatisticModel.groupName = aVar2.f17079b;
                    packageStatisticModel.accessKey = aVar2.f17078a;
                    packageStatisticModel.channel = aVar2.f17080c;
                    packageStatisticModel.f17073ac = aVar2.f17089n;
                    packageStatisticModel.id = aVar2.f17091p;
                    packageStatisticModel.patchId = aVar2.f17090o;
                    packageStatisticModel.downloadRetryTimes = a(aVar2.f17082e);
                    packageStatisticModel.downloadUrl = aVar2.f17081d;
                    packageStatisticModel.downloadFailRecords = b(aVar2.f17082e);
                    packageStatisticModel.downloadDuration = Long.valueOf(aVar2.f17084g - aVar2.f17083f);
                    if (!aVar2.j) {
                        StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel2);
                        packageStatisticModel2.statsType = 100;
                        packageStatisticModel2.channel = aVar2.f17080c;
                        packageStatisticModel2.errCode = "403";
                        packageStatisticModel2.errMsg = aVar2.f17093r;
                        packageStatisticModel2.f17073ac = aVar2.f17089n;
                        packageStatisticModel2.patchId = aVar2.f17090o;
                        packageStatisticModel2.id = aVar2.f17091p;
                        packageStatisticModel2.downloadRetryTimes = a(aVar2.f17082e);
                        packageStatisticModel2.downloadUrl = aVar2.f17081d;
                        packageStatisticModel2.downloadFailRecords = b(aVar2.f17082e);
                    } else if (aVar2.k) {
                        StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel3);
                        packageStatisticModel3.accessKey = aVar2.f17078a;
                        packageStatisticModel3.groupName = aVar2.f17079b;
                        packageStatisticModel3.statsType = 102;
                        packageStatisticModel3.patchId = aVar2.f17090o;
                        packageStatisticModel3.id = aVar2.f17091p;
                        packageStatisticModel3.channel = aVar2.f17080c;
                        packageStatisticModel3.activeCheckDuration = Long.valueOf(aVar2.f17087l - aVar2.f17084g);
                        packageStatisticModel3.applyDuration = Long.valueOf(aVar2.f17088m - aVar2.f17087l);
                    } else {
                        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel4);
                        packageStatisticModel4.accessKey = aVar2.f17078a;
                        packageStatisticModel4.groupName = aVar2.f17079b;
                        packageStatisticModel4.statsType = 103;
                        packageStatisticModel4.errCode = "501";
                        packageStatisticModel4.channel = aVar2.f17080c;
                        packageStatisticModel4.patchId = aVar2.f17090o;
                        packageStatisticModel4.id = aVar2.f17091p;
                        packageStatisticModel4.errMsg = aVar2.f17094s;
                        a(aVar2, arrayList);
                    }
                } else {
                    StatisticModel.PackageStatisticModel packageStatisticModel5 = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel5);
                    packageStatisticModel5.statsType = 101;
                    packageStatisticModel5.accessKey = aVar2.f17078a;
                    packageStatisticModel5.groupName = aVar2.f17079b;
                    packageStatisticModel5.channel = aVar2.f17080c;
                    packageStatisticModel5.f17073ac = aVar2.f17089n;
                    packageStatisticModel5.patchId = aVar2.f17090o;
                    packageStatisticModel5.id = aVar2.f17091p;
                    packageStatisticModel5.downloadRetryTimes = a(aVar2.f17082e);
                    packageStatisticModel5.downloadUrl = aVar2.f17081d;
                    packageStatisticModel5.downloadFailRecords = b(aVar2.f17082e);
                    if (!aVar2.f17085h) {
                        packageStatisticModel5.errCode = "301";
                        List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list = aVar2.f17082e;
                        if (list != null && !list.isEmpty()) {
                            packageStatisticModel5.errMsg = aVar2.f17082e.get(0).reason;
                        }
                    } else if (!aVar2.f17086i) {
                        packageStatisticModel5.errCode = "402";
                        packageStatisticModel5.errMsg = aVar2.f17092q;
                    }
                    a(aVar2, arrayList);
                }
            }
            a(aVar2, arrayList);
        }
        Context contextA = bVar.a();
        arrayList.addAll(com.bykv.vk.openvk.preload.geckox.a.a.a(contextA));
        if (arrayList.isEmpty()) {
            statisticModel = null;
        } else {
            Common common = new Common(bVar.k(), bVar.o(), bVar.r(), com.bykv.vk.openvk.preload.geckox.utils.a.b(contextA), e.a(contextA), bVar.l(), bVar.m());
            StatisticModel statisticModel2 = new StatisticModel();
            statisticModel2.common = common;
            statisticModel2.packages = arrayList;
            String string = UUID.randomUUID().toString();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((StatisticModel.PackageStatisticModel) it.next()).logId = string;
            }
            statisticModel = statisticModel2;
        }
        if (statisticModel == null || statisticModel.packages == null) {
            return;
        }
        IStatisticMonitor iStatisticMonitorQ = bVar.q();
        if (iStatisticMonitorQ != null) {
            try {
                for (StatisticModel.PackageStatisticModel packageStatisticModel6 : statisticModel.packages) {
                    Common common2 = statisticModel.common;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("params_for_special", "gecko");
                    jSONObject.put(TtmlNode.TAG_REGION, common2.region);
                    jSONObject.put("err_code", packageStatisticModel6.errCode);
                    jSONObject.put("err_msg", packageStatisticModel6.errMsg);
                    jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, common2.sdkVersion);
                    jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_ACCESS_KEY, packageStatisticModel6.accessKey);
                    jSONObject.put("stats_type", packageStatisticModel6.statsType);
                    jSONObject.put("device_id", common2.deviceId);
                    Long l9 = packageStatisticModel6.patchId;
                    jSONObject.put("patch_id", l9 == null ? 0L : l9.longValue());
                    jSONObject.put("group_name", packageStatisticModel6.groupName);
                    jSONObject.put("os", common2.os);
                    jSONObject.put("app_version", common2.appVersion);
                    jSONObject.put("device_model", common2.deviceModel);
                    jSONObject.put("channel", packageStatisticModel6.channel);
                    Long l10 = packageStatisticModel6.id;
                    jSONObject.put("id", l10 == null ? 0L : l10.longValue());
                    jSONObject.put("ac", common2.f17062ac);
                    Integer num = packageStatisticModel6.downloadRetryTimes;
                    jSONObject.put("download_retry_times", num == null ? 0 : num.intValue());
                    String str = packageStatisticModel6.downloadUrl;
                    Object obj = "";
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put(DownloadModel.DOWNLOAD_URL, str);
                    jSONObject.put("download_duration", packageStatisticModel6.downloadDuration);
                    List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list2 = packageStatisticModel6.downloadFailRecords;
                    if (list2 != null) {
                        obj = list2;
                    }
                    jSONObject.put("download_fail_records", obj);
                    jSONObject.put("log_id", packageStatisticModel6.logId);
                    Long l11 = packageStatisticModel6.activeCheckDuration;
                    jSONObject.put("active_check_duration", l11 == null ? 0L : l11.longValue());
                    Long l12 = packageStatisticModel6.applyDuration;
                    jSONObject.put("apply_duration", l12 == null ? 0L : l12.longValue());
                    iStatisticMonitorQ.upload("geckosdk_update_stats", jSONObject);
                }
            } catch (Throwable th) {
                GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
        if (bVar.c()) {
            try {
                final String strA = com.bykv.vk.openvk.preload.geckox.c.b.a().b().a(statisticModel);
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                final String str2 = DefaultWebClient.HTTPS_SCHEME + bVar.j() + "/gecko/server/packages/stats";
                com.bykv.vk.openvk.preload.geckox.b.g().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        for (int i7 = 0; i7 < 3; i7++) {
                            try {
                                Response responseDoPost = bVar.i().doPost(str2, strA);
                                if (responseDoPost.code != 200) {
                                    throw new NetworkErrorException("net work get failed, code: " + responseDoPost.code + ", url:" + str2);
                                }
                                if (new JSONObject(responseDoPost.body).getInt(NotificationCompat.CATEGORY_STATUS) == 0) {
                                    return;
                                }
                            } catch (Exception e2) {
                                GeckoLogger.w("gecko-debug-tag", "upload statistic:", e2);
                            }
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }
}
