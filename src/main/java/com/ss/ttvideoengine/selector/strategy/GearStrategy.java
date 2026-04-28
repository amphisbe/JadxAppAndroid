package com.ss.ttvideoengine.selector.strategy;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.vcloud.abrmodule.ABRResult;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictor;
import com.bytedance.vcloud.strategy.IStrategyStateSupplier;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.InfoWrapper;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTNetWorkListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.info.HARInfo;
import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.strategrycenter.StrategyCenter;
import com.ss.ttvideoengine.strategrycenter.StrategyHelper;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.ss.ttvideoengine.superresolution.SRStrategyConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class GearStrategy {
    public static final int GEAR_STRATEGY_DOWNGRADE_NARROW_SCREEN = 2;
    public static final int GEAR_STRATEGY_DOWNGRADE_NONE = 0;
    public static final int GEAR_STRATEGY_DOWNGRADE_SR = 1;
    public static final int GEAR_STRATEGY_ERROR_CONFIG_NULL = -6;
    public static final int GEAR_STRATEGY_ERROR_GEAR_STRATEGY_DISABLED = -7;
    public static final int GEAR_STRATEGY_ERROR_JSON_PARSE_FAIL = -1;
    public static final int GEAR_STRATEGY_ERROR_METHOD_CALLBACK_LISTENER_NULL = -5;
    public static final int GEAR_STRATEGY_ERROR_OK = 0;
    public static final int GEAR_STRATEGY_ERROR_STRATEGY_CENTER_NOT_RUNNING = -3;
    public static final int GEAR_STRATEGY_ERROR_STRATEGY_RESULT_NULL = -4;
    public static final int GEAR_STRATEGY_ERROR_VIDEO_INFO_EMPTY = -2;
    public static final String GEAR_STRATEGY_KEY_ABR_MAX_CACHE_BITRATE = "max_cache_bitrate";
    public static final String GEAR_STRATEGY_KEY_ABR_SR_INFO = "sr_info";
    public static final String GEAR_STRATEGY_KEY_ABR_STARTUP_AVERAGE_SPEED = "average_speed";
    public static final String GEAR_STRATEGY_KEY_ABR_STARTUP_BITRATE_BEFORE_FIT_SCREEN = "bitrate_before_fit_screen";
    public static final String GEAR_STRATEGY_KEY_ABR_STARTUP_INFO = "startup_info";
    public static final String GEAR_STRATEGY_KEY_ABR_STARTUP_PREDICT_SPEED = "predict_speed";
    public static final String GEAR_STRATEGY_KEY_ABR_STARTUP_SPEED = "startup_speed";
    public static final String GEAR_STRATEGY_KEY_ABR_VERSION = "abr_ver";
    public static final String GEAR_STRATEGY_KEY_AUDIO_BITRATE = "audio_bitrarte";
    public static final String GEAR_STRATEGY_KEY_AUDIO_CALC_BITRATE = "audio_calc_bitrarte";
    public static final String GEAR_STRATEGY_KEY_BLOCK_DOWNGRADE_BITRATE = "bdowngrade_bitrate";
    public static final String GEAR_STRATEGY_KEY_CONFIG_QUALITY = "config_quality";
    public static final String GEAR_STRATEGY_KEY_CURVE_ADJUST_FACTOR = "curve_adjust_factor";
    public static final String GEAR_STRATEGY_KEY_CURVE_ADJUST_MODE = "curve_adjust_mode";
    public static final String GEAR_STRATEGY_KEY_DOWNGRADE_TYPE = "downgrade_type";
    public static final String GEAR_STRATEGY_KEY_ERROR_CODE = "error_code";
    public static final String GEAR_STRATEGY_KEY_ERROR_DESC = "error_desc";
    public static final String GEAR_STRATEGY_KEY_EXTRA_CONFIG = "extra_config";
    public static final String GEAR_STRATEGY_KEY_EXTRA_INFO = "extra_info";
    public static final String GEAR_STRATEGY_KEY_INITIAL_SPEED = "initial_speed";
    public static final String GEAR_STRATEGY_KEY_SELECT_REASON = "select_reason";
    public static final String GEAR_STRATEGY_KEY_SPEED = "speed";
    public static final String GEAR_STRATEGY_KEY_SR_GEARS = "sr_gears";
    public static final String GEAR_STRATEGY_KEY_STRATEGY_MODULE = "strategy_module";
    public static final String GEAR_STRATEGY_KEY_STRATEGY_TYPE = "strategy_type";
    public static final String GEAR_STRATEGY_KEY_USER_ENTER_FULLSCREEN = "user_enter_fullscreen";
    public static final String GEAR_STRATEGY_KEY_USER_EXPECTED_BITRATE = "expected_bitrate";
    public static final String GEAR_STRATEGY_KEY_USER_QUALITY_SENSITIVITY = "user_quality_sen";
    public static final String GEAR_STRATEGY_KEY_USE_LAST_NETWORK_SPEED = "use_last_network_speed";
    public static final String GEAR_STRATEGY_KEY_VIDEO_BITRATE = "video_bitrarte";
    public static final String GEAR_STRATEGY_KEY_VIDEO_BITRATE_ORIGIN = "video_bitrarte_origin";
    public static final String GEAR_STRATEGY_KEY_VIDEO_BITRATE_USER_SELECTED = "video_bitrarte_user_selected";
    public static final String GEAR_STRATEGY_KEY_VIDEO_CALC_BITRATE = "video_calc_bitrarte";
    public static final String GEAR_STRATEGY_KEY_VIDEO_QUALITY_DESC = "video_quality_desc";
    public static final String GEAR_STRATEGY_KEY_VIDEO_QUALITY_DESC_ORIGIN = "video_quality_desc_origin";
    public static final String GEAR_STRATEGY_KEY_VIDEO_RESOLUTION = "video_resolution";
    public static final String GEAR_STRATEGY_KEY_VIDEO_RESOLUTION_ORIGIN = "video_resolution_origin";
    public static final int GEAR_STRATEGY_REASON_AUTO_BITRATE_SET = 3;
    public static final int GEAR_STRATEGY_REASON_BANDWIDTH_SET = 4;
    public static final int GEAR_STRATEGY_REASON_BEST_RESOLUTION_MAX_CACHE = 12;
    public static final int GEAR_STRATEGY_REASON_CALLBACK = 13;
    public static final int GEAR_STRATEGY_REASON_CONFIG_QUALITY_LOWEST = 11;
    public static final int GEAR_STRATEGY_REASON_Cache1 = 7;
    public static final int GEAR_STRATEGY_REASON_Cache2 = 8;
    public static final int GEAR_STRATEGY_REASON_DEFAULT_BITRATE = 2;
    public static final int GEAR_STRATEGY_REASON_DEFAULT_GEAR = 1;
    public static final int GEAR_STRATEGY_REASON_FALLBACK = 6;
    public static final int GEAR_STRATEGY_REASON_GEAR_SET = 5;
    public static final int GEAR_STRATEGY_REASON_PRELOAD_CACHE = 10;
    public static final int GEAR_STRATEGY_REASON_USER_SELECTED = 9;
    public static final int GEAR_STRATEGY_SELECT_METHOD_CALLBACK = 2;
    public static final int GEAR_STRATEGY_SELECT_METHOD_NATIVE = 1;
    public static final int GEAR_STRATEGY_SELECT_TYPE_PLAY = 1;
    public static final int GEAR_STRATEGY_SELECT_TYPE_PRELOAD = 2;
    public static final String GEAR_STRATEGY_VALUE_CONFIG_QUALITY_DEFAULT = "1";
    public static final String GEAR_STRATEGY_VALUE_CONFIG_QUALITY_HIGH = "2";
    public static final String GEAR_STRATEGY_VALUE_CONFIG_QUALITY_LOW = "3";
    public static final String GEAR_STRATEGY_VALUE_CONFIG_QUALITY_LOW_LITE = "4";
    public static final String GEAR_STRATEGY_VALUE_CURVE_ADJUST_MODE_BITRATE = "2";
    public static final String GEAR_STRATEGY_VALUE_CURVE_ADJUST_MODE_SPEED = "1";
    public static final int KEY_4G_MAX_QUALITY_DESC = 20;
    public static final int KEY_4G_MAX_RESOLUTION = 19;
    public static final int KEY_ABR_AVERAGE_DOWNLOAD_SPEED = 39;
    public static final int KEY_ABR_AVERAGE_STARTUP_END_NETWORK_SPEED = 40;
    public static final int KEY_ABR_DOWNLOAD_SPEED = 36;
    public static final int KEY_ABR_FIXED_LEVEL = 45;
    public static final int KEY_ABR_FLOW_JSON = 53;
    public static final int KEY_ABR_NARROW_SCREEN_USE_WIDTH = 31;
    public static final int KEY_ABR_NETWORK_SPEED = 37;
    public static final int KEY_ABR_NETWORK_SPEED_CONFIDENCE = 38;
    public static final int KEY_ABR_ONCE_TYPE = 16;
    public static final int KEY_ABR_POOL_ENABLE = 56;
    public static final int KEY_ABR_PRELOAD_JSON = 54;
    public static final int KEY_ABR_STARTUP_BANDWIDTH_PARAMETER = 47;
    public static final int KEY_ABR_STARTUP_FIRST_PARAM = 48;
    public static final int KEY_ABR_STARTUP_FOURTH_PARAM = 51;
    public static final int KEY_ABR_STARTUP_JSON = 55;
    public static final int KEY_ABR_STARTUP_MODEL = 46;
    public static final int KEY_ABR_STARTUP_SECOND_PARAM = 49;
    public static final int KEY_ABR_STARTUP_SPEED_TYPE = 9;
    public static final int KEY_ABR_STARTUP_THIRD_PARAM = 50;
    public static final int KEY_ABR_STARTUP_USE_CACHE = 52;
    public static final int KEY_ABR_SWITCH_CS_MODEL = 44;
    public static final int KEY_ABR_USER_ENTER_FULL_SCREEN = 11;
    public static final int KEY_ABR_USER_QUALITY_SENSITIVITY = 10;
    public static final int KEY_ABR_WITH_SR = 12;
    public static final int KEY_CACHE_INFO = 57;
    public static final int KEY_DISPLAY_HEIGHT = 27;
    public static final int KEY_DISPLAY_WIDTH = 26;
    public static final int KEY_DOWNGRADE_QUALITY_DESC = 8;
    public static final int KEY_DOWNGRADE_RESOLUTION = 7;
    public static final int KEY_GEAR_STRATEGY_CONFIG = 3;
    public static final int KEY_GEAR_STRATEGY_MODULE = 2;
    public static final int KEY_GEAR_STRATEGY_SELECT_METHOD = 4;
    public static final int KEY_GEAR_STRATEGY_TYPE = 1;
    public static final int KEY_HAR_SCORE = 42;
    public static final int KEY_HAR_STATUS = 41;
    public static final int KEY_LOG_LEVEL = 33;
    public static final int KEY_QUICK_FILE_CACHE = 32;
    public static final int KEY_QUICK_GET_FILE_CACHE = 23;
    public static final int KEY_SCREEN_HEIGHT = 25;
    public static final int KEY_SCREEN_WIDTH = 24;
    public static final int KEY_SR_BENCHMARK = 15;
    public static final int KEY_SR_ENABLED = 13;
    public static final int KEY_SR_SATISFIED = 14;
    public static final int KEY_SR_STRATEGY_CONFIG = 30;
    public static final int KEY_SR_SUPPORT_BITRATE = 43;
    public static final int KEY_SUB_TAG = 29;
    public static final int KEY_TAG = 28;
    public static final int KEY_USER_DOWNGRADE_BITRATE = 35;
    public static final int KEY_USER_EXPECTED_BITRATE = 34;
    public static final int KEY_USER_EXPECTED_QUALITY_DESC = 6;
    public static final int KEY_USER_EXPECTED_RESOLUTION = 5;
    public static final int KEY_WIFI_DEFAULT_QUALITY_DESC = 18;
    public static final int KEY_WIFI_DEFAULT_RESOLUTION = 17;
    public static final int KEY_WIFI_MAX_RESOLUTION = 21;
    public static final int KEY_WIFI_MAX_RESOLUTION_QUALITY_DESC = 22;
    public static final String TAG = "TTVideoEngine.GearStrategy";
    private static GearStrategyConfig mGlobalConfig = new GearStrategyConfig();
    private static Lock mPreloadCacheLock = new ReentrantLock();
    private static LruCache<String, Map<Long, Map<String, Object>>> mPreloadCache = new LruCache<>(100);

    private static void cacheInfoToStrategyParam(IVideoModel iVideoModel, GearStrategyConfig gearStrategyConfig, Map<String, String> map) {
        int intValue = gearStrategyConfig.getIntValue(23);
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList == null || videoInfoList.size() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(15);
                    long jQuickGetCacheFileSize = intValue == 1 ? TTVideoEngine.quickGetCacheFileSize(valueStr) : TTVideoEngine.getCacheFileSize(valueStr);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("bitrate", videoInfo.getValueInt(3));
                    jSONObject2.put("fileSize", jQuickGetCacheFileSize);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("caches", jSONArray);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        map.put(Integer.toString(57), jSONObject.toString());
    }

    private static void checkSRInfo(IVideoModel iVideoModel, GearStrategyConfig gearStrategyConfig, Map<String, Object> map) {
        Object objectValue = gearStrategyConfig.getObjectValue(30, null);
        if (objectValue == null || !(objectValue instanceof SRStrategyConfig)) {
            return;
        }
        SRStrategyConfig sRStrategyConfig = (SRStrategyConfig) objectValue;
        SRStrategy sRStrategy = new SRStrategy();
        boolean z3 = false;
        int i7 = iVideoModel.hasFormat(IVideoModel.Format.DASH) ? 2 : 0;
        if (iVideoModel.hasFormat(IVideoModel.Format.MP4)) {
            i7 |= 1;
        }
        sRStrategyConfig.setCurrentVideoFormatType(i7);
        sRStrategyConfig.setCurrentDuration(iVideoModel.getVideoRefInt(3));
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() > 0) {
            Iterator<VideoInfo> it = videoInfoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String valueStr = it.next().getValueStr(7);
                if (valueStr != null && valueStr.toLowerCase(Locale.getDefault()).contains("hdr")) {
                    z3 = true;
                    break;
                }
            }
        }
        sRStrategyConfig.setIsHdr(z3);
        sRStrategy.updateConfig(sRStrategyConfig);
        gearStrategyConfig.setIntValue(13, sRStrategy.isSREnabled() ? 1 : 0);
        gearStrategyConfig.setIntValue(14, sRStrategy.isSRSatisfied() ? 1 : 0);
        gearStrategyConfig.setObjectValue(15, sRStrategy.getSRBenchmark());
        getSrSupportBitrate(iVideoModel, sRStrategy, gearStrategyConfig);
        map.put(SRStrategy.KEY_ENABLE_SR_STRATEGY, 1);
        map.put(SRStrategy.KEY_ENABLE_ABR_SR, 1);
        map.put(SRStrategy.KEY_SR_FAIL_REASON, Integer.valueOf(sRStrategy.getSRNotUseReason()));
        map.put(SRStrategy.KEY_SR_SATISFIED, Integer.valueOf(sRStrategy.isSRSatisfied() ? 1 : 0));
    }

    private static void configIntToStrategyParam(GearStrategyConfig gearStrategyConfig, int i7, Map<String, String> map, int i9) {
        map.put(Integer.toString(i7), Integer.toString(gearStrategyConfig.getIntValue(i7, i9)));
    }

    private static void configStringToStrategyParam(GearStrategyConfig gearStrategyConfig, int i7, Map<String, String> map, String str) {
        map.put(Integer.toString(i7), gearStrategyConfig.getStringValue(i7, str));
    }

    public static int getBitrateFromVideoModel(IVideoModel iVideoModel, int i7, String str, int i9) {
        Resolution resolutionValueOf = Resolution.valueOf(i7);
        if (resolutionValueOf != Resolution.Undefine || !TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put(32, str);
            VideoInfo videoInfo = iVideoModel.getVideoInfo(resolutionValueOf, (Map<Integer, String>) map, false);
            if (videoInfo != null) {
                return 1 == i9 ? videoInfo.getValueInt(44) : videoInfo.getValueInt(3);
            }
        }
        return -1;
    }

    public static GearStrategyConfig getGlobalConfig() {
        return mGlobalConfig;
    }

    public static JSONArray getMediaInfoJson(IVideoModel iVideoModel, int i7) {
        List<VideoInfo> videoInfoList;
        JSONArray jSONArray = new JSONArray();
        if (iVideoModel != null && (videoInfoList = iVideoModel.getVideoInfoList()) != null && videoInfoList.size() != 0) {
            try {
                for (VideoInfo videoInfo : videoInfoList) {
                    if (videoInfo != null) {
                        JSONObject jSONObject = new JSONObject();
                        if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                            jSONObject.put(GearStrategyConsts.EV_MEDIA_TYPE, videoInfo.getMediatype());
                            jSONObject.put("bitrate", videoInfo.getValueInt(3));
                            Resolution resolution = videoInfo.getResolution();
                            jSONObject.put("res", resolution != null ? resolution.getIndex() : -1);
                            jSONObject.put(GearStrategyConsts.EV_QUALITY, videoInfo.getValueStr(32));
                            jSONObject.put("width", videoInfo.getValueInt(1));
                            jSONObject.put("height", videoInfo.getValueInt(2));
                            if (i7 != -1) {
                                String valueStr = videoInfo.getValueStr(15);
                                jSONObject.put("cache", 1 == i7 ? TTVideoEngine.quickGetCacheFileSize(valueStr) : TTVideoEngine.getCacheFileSize(valueStr));
                            }
                        } else {
                            jSONObject.put(GearStrategyConsts.EV_MEDIA_TYPE, videoInfo.getMediatype());
                            jSONObject.put("bitrate", videoInfo.getValueInt(3));
                        }
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray;
    }

    public static String getMediaInfoString(IVideoModel iVideoModel, int i7) {
        JSONArray mediaInfoJson = getMediaInfoJson(iVideoModel, i7);
        return mediaInfoJson != null ? mediaInfoJson.toString() : "";
    }

    @Nullable
    public static Map<String, Object> getPreloadInfo(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        mPreloadCacheLock.lock();
        Map<Long, Map<String, Object>> map = mPreloadCache.get(str);
        Map<String, Object> map2 = map != null ? map.get(Long.valueOf(j)) : null;
        mPreloadCacheLock.unlock();
        return map2;
    }

    public static void getSrSupportBitrate(IVideoModel iVideoModel, SRStrategy sRStrategy, GearStrategyConfig gearStrategyConfig) {
        LinkedList linkedList = new LinkedList();
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() > 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                    int valueInt = videoInfo.getValueInt(3);
                    if (sRStrategy.videoInfoSupportSR(videoInfo, videoInfoList).booleanValue()) {
                        linkedList.add(Integer.valueOf(valueInt));
                    }
                }
            }
        }
        gearStrategyConfig.setObjectValueIfNotExist(43, linkedList);
    }

    @Nullable
    public static IVideoInfo getVideoInfo(@NonNull IVideoModel iVideoModel, long j) {
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (j > 0 && videoInfoList != null) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null && videoInfo.getMediatype() != VideoRef.TYPE_AUDIO && videoInfo.getResolution() != null && videoInfo.getValueInt(3) == j) {
                    return videoInfo;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x000a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.ss.ttvideoengine.model.IVideoInfo getVideoInfoByBitrate(com.ss.ttvideoengine.model.IVideoModel r7, int r8, int r9) {
        /*
            java.util.List r7 = r7.getVideoInfoList()
            if (r7 == 0) goto L49
            java.util.Iterator r7 = r7.iterator()
        La:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r0 = r7.next()
            com.ss.ttvideoengine.model.VideoInfo r0 = (com.ss.ttvideoengine.model.VideoInfo) r0
            if (r0 == 0) goto La
            int r1 = r0.getMediatype()
            int r2 = com.ss.ttvideoengine.model.VideoRef.TYPE_AUDIO
            if (r1 == r2) goto La
            com.ss.ttvideoengine.Resolution r1 = r0.getResolution()
            if (r1 != 0) goto L27
            goto La
        L27:
            r1 = 1
            r2 = 3
            if (r1 != r9) goto L3e
            r1 = 44
            int r1 = r0.getValueInt(r1)
            long r3 = (long) r1
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto L43
            int r1 = r0.getValueInt(r2)
        L3c:
            long r3 = (long) r1
            goto L43
        L3e:
            int r1 = r0.getValueInt(r2)
            goto L3c
        L43:
            long r1 = (long) r8
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto La
            goto L4a
        L49:
            r0 = 0
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.selector.strategy.GearStrategy.getVideoInfoByBitrate(com.ss.ttvideoengine.model.IVideoModel, int, int):com.ss.ttvideoengine.model.IVideoInfo");
    }

    public static int intMapGet(Map<String, Integer> map, String str, int i7) {
        Integer num = map.get(str);
        return num != null ? num.intValue() : i7;
    }

    public static Map<String, Object> parseABRResult(ABRResult aBRResult) {
        return GearStrategyABR.parseABRResult(aBRResult);
    }

    public static Map<String, String> select(IVideoModel iVideoModel, int i7, GearStrategyConfig gearStrategyConfig) {
        GearStrategyConfig gearStrategyConfig2;
        IVideoModel iVideoModel2;
        Map<String, Integer> mapSelectResolution;
        int i9;
        int i10;
        int i11 = i7;
        TTVideoEngineLog.i(TAG, "[GearStrategy]select selectType=" + i11);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int intValue = mGlobalConfig.getIntValue(1, -1);
        int intValue2 = mGlobalConfig.getIntValue(2, -1);
        map.put(GEAR_STRATEGY_KEY_STRATEGY_TYPE, Integer.toString(intValue));
        map.put(GEAR_STRATEGY_KEY_STRATEGY_MODULE, Integer.toString(intValue2));
        map.put(GEAR_STRATEGY_KEY_VIDEO_BITRATE, Integer.toString(0));
        map.put(GEAR_STRATEGY_KEY_AUDIO_BITRATE, Integer.toString(0));
        map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(0));
        if (gearStrategyConfig == null) {
            map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(-6));
            map.put(GEAR_STRATEGY_KEY_ERROR_DESC, "config is null");
            return map;
        }
        if (!InfoWrapper.isGearStrategyEnable()) {
            TTVideoEngineLog.d(TAG, "select -> GearStrategy is disabled by settings");
            map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(-7));
            map.put(GEAR_STRATEGY_KEY_ERROR_DESC, "GearStrategy is disabled by settings");
            return map;
        }
        gearStrategyConfig.parse();
        if (iVideoModel == null) {
            map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(-2));
            map.put(GEAR_STRATEGY_KEY_ERROR_DESC, "video info empty");
            return map;
        }
        checkSRInfo(iVideoModel, gearStrategyConfig, map2);
        int bitrateFromVideoModel = getBitrateFromVideoModel(iVideoModel, gearStrategyConfig.getIntValue(5, -1), gearStrategyConfig.getStringValue(6, ""), EngineGlobalConfig.getInstance().getEnableUseRealBitrate());
        gearStrategyConfig.setIntValue(34, bitrateFromVideoModel);
        map.put(GEAR_STRATEGY_KEY_USER_EXPECTED_BITRATE, Integer.toString(bitrateFromVideoModel));
        int bitrateFromVideoModel2 = getBitrateFromVideoModel(iVideoModel, gearStrategyConfig.getIntValue(7, -1), gearStrategyConfig.getStringValue(8, ""), EngineGlobalConfig.getInstance().getEnableUseRealBitrate());
        gearStrategyConfig.setIntValue(35, bitrateFromVideoModel2);
        map.put(GEAR_STRATEGY_KEY_BLOCK_DOWNGRADE_BITRATE, Integer.toString(bitrateFromVideoModel2));
        if (2 != intValue) {
            GearStrategyContext gearStrategyContext = new GearStrategyContext(null);
            Map<String, String> param = gearStrategyConfig.getParam();
            gearStrategyConfig2 = gearStrategyConfig;
            int intValue3 = gearStrategyConfig2.getIntValue(4, -1);
            if (1 != intValue3 || StrategyHelper.helper().isRunning()) {
                String extraConfig = mGlobalConfig.getExtraConfig();
                if (!TextUtils.isEmpty(extraConfig)) {
                    param.put(GEAR_STRATEGY_KEY_EXTRA_CONFIG, extraConfig);
                }
                iVideoModel2 = iVideoModel;
                gearStrategyContext.setVideoModel(iVideoModel2);
                if (2 == intValue3) {
                    IGearStrategyListener gearStrategyListener = gearStrategyConfig.getGearStrategyListener();
                    if (gearStrategyListener == null) {
                        map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(-5));
                        map.put(GEAR_STRATEGY_KEY_ERROR_DESC, "select method is callback but listener is null");
                        mapSelectResolution = null;
                        i11 = i7;
                    } else {
                        i11 = i7;
                        mapSelectResolution = gearStrategyListener.selectBitrate(iVideoModel2, param, i11);
                        map.put(GEAR_STRATEGY_KEY_SELECT_REASON, Integer.toString(13));
                        if (mapSelectResolution == null) {
                            map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(-4));
                            map.put(GEAR_STRATEGY_KEY_ERROR_DESC, "select result null");
                        }
                    }
                } else {
                    i11 = i7;
                    mapSelectResolution = StrategyHelper.helper().selectResolution(iVideoModel2, i11, param, gearStrategyContext);
                    if (mapSelectResolution == null) {
                        map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(-4));
                        map.put(GEAR_STRATEGY_KEY_ERROR_DESC, "select result null");
                    }
                }
                if (mapSelectResolution != null) {
                    Integer num = mapSelectResolution.get("video");
                    int iIntValue = num != null ? num.intValue() : 0;
                    Integer num2 = mapSelectResolution.get("audio");
                    iIntValue = num2 != null ? num2.intValue() : 0;
                    i9 = iIntValue;
                } else {
                    i9 = 0;
                }
                map.put(GEAR_STRATEGY_KEY_VIDEO_BITRATE, Integer.toString(i9));
                map.put(GEAR_STRATEGY_KEY_AUDIO_BITRATE, Integer.toString(iIntValue));
                i10 = 2;
            } else {
                map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(-3));
                map.put(GEAR_STRATEGY_KEY_ERROR_DESC, "strategy center not running");
                i10 = 2;
                iVideoModel2 = iVideoModel;
                i11 = i7;
            }
        } else if (1 == intValue2) {
            GearStrategyABR.select(iVideoModel, i11, gearStrategyConfig, map);
            iVideoModel2 = iVideoModel;
            gearStrategyConfig2 = gearStrategyConfig;
            i10 = 2;
        } else {
            Map<String, String> param2 = gearStrategyConfig.getParam();
            configIntToStrategyParam(mGlobalConfig, 33, param2, 5);
            configIntToStrategyParam(gearStrategyConfig, 34, param2, -1);
            configIntToStrategyParam(gearStrategyConfig, 35, param2, -1);
            configIntToStrategyParam(gearStrategyConfig, 24, param2, -1);
            configIntToStrategyParam(gearStrategyConfig, 25, param2, -1);
            configIntToStrategyParam(gearStrategyConfig, 26, param2, -1);
            configIntToStrategyParam(gearStrategyConfig, 27, param2, -1);
            configIntToStrategyParam(gearStrategyConfig, 31, param2, -1);
            configStringToStrategyParam(gearStrategyConfig, 28, param2, "");
            configStringToStrategyParam(gearStrategyConfig, 29, param2, "");
            speedInfoToStrategyParam(gearStrategyConfig, param2);
            HARInfo hARInfo = TTVideoEngine.getHARInfo();
            if (hARInfo != null) {
                param2.put(Integer.toString(41), Integer.toString(hARInfo.getHARStatus()));
                param2.put(Integer.toString(42), Integer.toString(hARInfo.getHARScore()));
            }
            srInfoToStrategyParam(gearStrategyConfig, param2);
            cacheInfoToStrategyParam(iVideoModel, gearStrategyConfig, param2);
            if (!StrategyHelper.helper().isRunning()) {
                map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(-3));
                map.put(GEAR_STRATEGY_KEY_ERROR_DESC, "strategy center not running");
                return map;
            }
            GearStrategyContext gearStrategyContext2 = new GearStrategyContext(null);
            HashMap map3 = new HashMap();
            gearStrategyContext2.setGearStrategyListener(new IGearStrategyListener() { // from class: com.ss.ttvideoengine.selector.strategy.GearStrategy.1
                @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
                public void onAfterSelect(IVideoModel iVideoModel3, Map<String, String> map4, int i12, Object obj) {
                    ((Map) obj).putAll(map4);
                }

                @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
                public void onBeforeSelect(IVideoModel iVideoModel3, Map<String, String> map4, int i12, Object obj) {
                }
            });
            TTVideoEngineLog.d(TAG, "[GearStrategy]before selectResolution param=" + new JSONObject(param2).toString());
            gearStrategyContext2.setUserData(map3);
            Map<String, Integer> mapSelectResolution2 = StrategyHelper.helper().selectResolution(iVideoModel, i11, param2, gearStrategyContext2);
            if (mapSelectResolution2 == null) {
                map.put(GEAR_STRATEGY_KEY_ERROR_CODE, Integer.toString(-4));
                map.put(GEAR_STRATEGY_KEY_ERROR_DESC, "select result null");
                return map;
            }
            TTVideoEngineLog.d(TAG, "[GearStrategy]after selectResolution res=" + new JSONObject(mapSelectResolution2).toString());
            TTVideoEngineLog.d(TAG, "[GearStrategy]after selectResolution strategyResult=" + new JSONObject(map3).toString());
            int iIntMapGet = intMapGet(mapSelectResolution2, "video", 0);
            int iIntMapGet2 = intMapGet(mapSelectResolution2, "audio", 0);
            String strStringMapGetString = stringMapGetString(map3, IStrategyStateSupplier.VIDEO_BITRATE_ORIGIN, Integer.toString(iIntMapGet));
            String strStringMapGetString2 = stringMapGetString(map3, "downgrade_type", Integer.toString(0));
            String strStringMapGetString3 = stringMapGetString(map3, "user_quality_sen", "-1.0");
            String strStringMapGetString4 = stringMapGetString(map3, "user_enter_full_screen", PerfUtils.NATIVE_SECURITY_SESSION_ID);
            String strStringMapGetString5 = stringMapGetString(map3, "max_cache_bitrate", PerfUtils.NATIVE_SECURITY_SESSION_ID);
            String strStringMapGetString6 = stringMapGetString(map3, "bitrate_before_fit_screen", PerfUtils.NATIVE_SECURITY_SESSION_ID);
            String strStringMapGetString7 = stringMapGetString(map3, "startup_speed", "-1.0");
            String strStringMapGetString8 = stringMapGetString(map3, IStrategyStateSupplier.STARTUP_PREDICT_SPEED, "-1.0");
            String strStringMapGetString9 = stringMapGetString(map3, IStrategyStateSupplier.STARTUP_AVERAGE_SPEED, "-1.0");
            String strStringMapGetString10 = stringMapGetString(map3, "sr_info", "");
            String strStringMapGetString11 = stringMapGetString(map3, "startup_info", "");
            map.put(GEAR_STRATEGY_KEY_VIDEO_BITRATE, Integer.toString(iIntMapGet));
            map.put(GEAR_STRATEGY_KEY_AUDIO_BITRATE, Integer.toString(iIntMapGet2));
            map.put(GEAR_STRATEGY_KEY_VIDEO_BITRATE_ORIGIN, strStringMapGetString);
            map.put("downgrade_type", strStringMapGetString2);
            map.put("user_quality_sen", strStringMapGetString3);
            map.put(GEAR_STRATEGY_KEY_USER_ENTER_FULLSCREEN, strStringMapGetString4);
            map.put("max_cache_bitrate", strStringMapGetString5);
            map.put("bitrate_before_fit_screen", strStringMapGetString6);
            map.put("startup_speed", strStringMapGetString7);
            map.put(GEAR_STRATEGY_KEY_ABR_STARTUP_PREDICT_SPEED, strStringMapGetString8);
            map.put(GEAR_STRATEGY_KEY_ABR_STARTUP_AVERAGE_SPEED, strStringMapGetString9);
            map.put("sr_info", strStringMapGetString10);
            map.put("startup_info", strStringMapGetString11);
            i10 = 2;
            iVideoModel2 = iVideoModel;
            i11 = i7;
            gearStrategyConfig2 = gearStrategyConfig;
        }
        if (i10 == i11) {
            setPreloadInfo(iVideoModel2, gearStrategyConfig2, map);
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e8 A[EDGE_INSN: B:63:0x00e8->B:46:0x00e8 BREAK  A[LOOP:0: B:26:0x00a1->B:64:0x00a1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.ss.ttvideoengine.selector.SelectedInfo selectBitrate(com.ss.ttvideoengine.model.IVideoModel r17, int r18, java.util.Map<java.lang.String, java.lang.String> r19) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.selector.strategy.GearStrategy.selectBitrate(com.ss.ttvideoengine.model.IVideoModel, int, java.util.Map):com.ss.ttvideoengine.selector.SelectedInfo");
    }

    public static void setGlobalConfig(GearStrategyConfig gearStrategyConfig) {
        if (gearStrategyConfig == null) {
            return;
        }
        mGlobalConfig = gearStrategyConfig;
        gearStrategyConfig.parse();
        int intValue = mGlobalConfig.getIntValue(1, -1);
        int intValue2 = mGlobalConfig.getIntValue(2, -1);
        if (2 == intValue && 1 == intValue2) {
            GearStrategyABR.setGlobalConfig(gearStrategyConfig);
        }
    }

    private static void setPreloadInfo(IVideoModel iVideoModel, GearStrategyConfig gearStrategyConfig, Map<String, String> map) {
        String videoRefStr = iVideoModel.getVideoRefStr(2);
        HashMap map2 = new HashMap();
        map2.put("sw", Integer.valueOf(gearStrategyConfig.getIntValue(24, -1)));
        map2.put("sh", Integer.valueOf(gearStrategyConfig.getIntValue(25, -1)));
        map2.put("dw", Integer.valueOf(gearStrategyConfig.getIntValue(26, -1)));
        map2.put("dh", Integer.valueOf(gearStrategyConfig.getIntValue(27, -1)));
        map2.put("ue", Integer.valueOf(gearStrategyConfig.getIntValue(34, -1)));
        map2.put(GearStrategyConsts.EV_USER_DOWNGRADE, Integer.valueOf(gearStrategyConfig.getIntValue(35, -1)));
        map2.put("ns", Integer.valueOf(TTNetWorkListener.getInstance().getCurrentAccessType()));
        map2.put(GearStrategyConsts.EV_VIDEO_BITRATE_ORIGIN, Integer.valueOf(stringMapGetInt(map, GEAR_STRATEGY_KEY_VIDEO_BITRATE_ORIGIN, -1)));
        int iStringMapGetInt = stringMapGetInt(map, GEAR_STRATEGY_KEY_VIDEO_BITRATE, -1);
        map2.put(GearStrategyConsts.EV_VIDEO_BITRATE, Integer.valueOf(iStringMapGetInt));
        map2.put(GearStrategyConsts.EV_DOWNGRADE_TYPE, Integer.valueOf(stringMapGetInt(map, "downgrade_type", -1)));
        JSONArray mediaInfoJson = getMediaInfoJson(iVideoModel, -1);
        if (mediaInfoJson != null) {
            map2.put(GearStrategyConsts.EV_MEDIA_INFO, mediaInfoJson);
        }
        setPreloadInfo(videoRefStr, iStringMapGetInt, map2);
    }

    private static void speedInfoToStrategyParam(GearStrategyConfig gearStrategyConfig, Map<String, String> map) {
        float averageDownloadSpeed;
        float predictSpeed;
        float lastPredictConfidence;
        float averageDownloadSpeed2;
        ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
        float f5 = 0.0f;
        if (iSpeedPredictor != null) {
            Map<String, String> downloadSpeed = iSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO);
            if (downloadSpeed != null && downloadSpeed.get("download_speed") != null) {
                f5 = Float.parseFloat(downloadSpeed.get("download_speed"));
            }
            predictSpeed = StrategyCenter.sNetAbrSpeedPredictor.getPredictSpeed(0);
            lastPredictConfidence = StrategyCenter.sNetAbrSpeedPredictor.getLastPredictConfidence();
            averageDownloadSpeed2 = StrategyCenter.sNetAbrSpeedPredictor.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, 1, true);
            averageDownloadSpeed = StrategyCenter.sNetAbrSpeedPredictor.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, gearStrategyConfig.getIntValue(9, 4), false);
        } else {
            averageDownloadSpeed = 0.0f;
            predictSpeed = 0.0f;
            lastPredictConfidence = 0.0f;
            averageDownloadSpeed2 = 0.0f;
        }
        map.put(Integer.toString(36), Float.toString(f5));
        map.put(Integer.toString(37), Float.toString(predictSpeed));
        map.put(Integer.toString(38), Float.toString(lastPredictConfidence));
        map.put(Integer.toString(39), Float.toString(averageDownloadSpeed2));
        map.put(Integer.toString(40), Float.toString(averageDownloadSpeed));
    }

    private static void srInfoToStrategyParam(GearStrategyConfig gearStrategyConfig, Map<String, String> map) {
        configIntToStrategyParam(gearStrategyConfig, 13, map, 0);
        configIntToStrategyParam(gearStrategyConfig, 14, map, 0);
        Object objectValue = gearStrategyConfig.getObjectValue(15, null);
        if (objectValue != null) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) objectValue).entrySet()) {
                JSONArray jSONArray = new JSONArray();
                Object value = entry.getValue();
                if (value != null && (value instanceof List)) {
                    Iterator it = ((List) value).iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((Integer) it.next()).toString());
                    }
                }
                try {
                    jSONObject.put(((Integer) entry.getKey()).toString(), jSONArray);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            map.put(Integer.toString(15), jSONObject.toString());
        }
        Object objectValue2 = gearStrategyConfig.getObjectValue(43, null);
        if (objectValue2 != null) {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = ((List) objectValue2).iterator();
            while (it2.hasNext()) {
                jSONArray2.put((Integer) it2.next());
            }
            try {
                jSONObject2.put("bitrates", jSONArray2);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            map.put(Integer.toString(43), jSONObject2.toString());
        }
    }

    public static float stringMapGetFloat(Map<String, String> map, String str, float f5) {
        String str2 = map.get(str);
        if (str2 == null) {
            return f5;
        }
        try {
            return Float.parseFloat(str2);
        } catch (NumberFormatException unused) {
            return f5;
        }
    }

    public static int stringMapGetInt(Map<String, String> map, String str, int i7) {
        String str2 = map.get(str);
        if (str2 == null) {
            return i7;
        }
        try {
            return Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            return i7;
        }
    }

    public static long stringMapGetLong(Map<String, String> map, String str, long j) {
        String str2 = map.get(str);
        if (str2 == null) {
            return j;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    public static String stringMapGetString(Map<String, String> map, String str, String str2) {
        String str3 = map.get(str);
        return str3 != null ? str3 : str2;
    }

    public static void setPreloadInfo(String str, long j, Map<String, Object> map) {
        if (TextUtils.isEmpty(str) || map == null) {
            return;
        }
        mPreloadCacheLock.lock();
        Map<Long, Map<String, Object>> map2 = mPreloadCache.get(str);
        if (map2 == null) {
            map2 = new HashMap<>();
            mPreloadCache.put(str, map2);
        }
        map2.put(Long.valueOf(j), map);
        mPreloadCacheLock.unlock();
    }
}
