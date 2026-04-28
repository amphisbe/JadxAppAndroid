package com.ss.ttvideoengine.strategrycenter;

import Z1.a;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.bytedance.vcloud.strategy.IAppService;
import com.bytedance.vcloud.strategy.ILogCallback;
import com.bytedance.vcloud.strategy.StrategyCenterJniLoader;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.LibraryLoaderProxy;
import com.ss.ttvideoengine.TTNetWorkListener;
import com.ss.ttvideoengine.TTNetworkStateCallback;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.database.IKVStorage;
import com.ss.ttvideoengine.database.IKVStorageProvider;
import com.ss.ttvideoengine.database.KVDBManager;
import com.ss.ttvideoengine.log.PortraitNetworkScore;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.model.BareVideoModel;
import com.ss.ttvideoengine.model.BarrageMaskInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.portrait.PortraitChangeListener;
import com.ss.ttvideoengine.portrait.PortraitEngine;
import com.ss.ttvideoengine.preload.PreloadScene;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConfig;
import com.ss.ttvideoengine.selector.strategy.GearStrategyContext;
import com.ss.ttvideoengine.selector.strategy.IGearStrategyListener;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class StrategyHelper {
    public static final String LOG_KEY_PRECISE_CACHE_CONTROL = "st_play_task_op";
    static final String TAG = "VCStrategy";
    private IStrategyEventListener mEventListener;
    private com.bytedance.vcloud.strategy.StrategyCenter mCenter = null;
    private IStrategyStateSupplier mSupplier = null;
    private IPortraitService mPortraitService = null;
    private boolean mDidSetAppInfo = false;
    private long mIOManager = 0;
    private long mIOManagerVersion = 0;
    private Context mContext = null;
    private int mLogLevel = 5;
    private int mAppID = 0;
    private boolean mCheckPlayerVer = false;
    private boolean mPlayerIsMatch = false;
    private TTNetworkStateCallback mNetWorkChangeCb = null;
    private WeakReference<TTNetworkStateCallback> mNetWorkChangeCbr = null;
    private final ReentrantLock mLock = new ReentrantLock();
    private DBHelper mDBHelper = null;
    private Map<Integer, Integer> mModuleSwitchMap = new ConcurrentHashMap(5);
    private StrategyEvent mInnerEvent = new StrategyEvent();
    private Map<Integer, Integer> mSettingMap = new ConcurrentHashMap();
    private Map<Integer, String> mJsonStringMap = new ConcurrentHashMap();
    private IKVStorageProvider mStorageProvider = null;
    private int mEnableSpeedInfoUpdate = 0;
    private boolean mSpeedInfoUpdate = true;
    private float mLastBandwidth = -1.0f;
    private ReentrantLock mSpeedLock = new ReentrantLock();

    public final class DBHelper {
        private static final String dataBaseName = "TTVideoEngine_vod_strategy_database_v01";
        private static final String dataIndex = "data_index";
        Context mContext;
        private final ArrayList<String> mIndexArray = new ArrayList<>();
        IKVStorage mKVStorage = null;
        final int mMaxCacheNum = 2000;
        WeakReference<StrategyHelper> mSHelper;

        public DBHelper(Context context, StrategyHelper strategyHelper) {
            this.mSHelper = null;
            this.mContext = context;
            this.mSHelper = new WeakReference<>(strategyHelper);
        }

        private boolean _create() {
            if (this.mKVStorage == null) {
                if (StrategyHelper.this.mStorageProvider == null) {
                    this.mKVStorage = new KVDBManager(this.mContext, dataBaseName);
                    TTVideoEngineLog.d(StrategyHelper.TAG, "use KVDBManager");
                    return ((KVDBManager) this.mKVStorage).isCreateDBSuccess();
                }
                this.mKVStorage = StrategyHelper.this.mStorageProvider.getKVStorage(dataBaseName);
                TTVideoEngineLog.d(StrategyHelper.TAG, "use kv storage provider");
            }
            return this.mKVStorage != null;
        }

        private void _loadData() {
            ArrayList<String> arrayListStringToStringArray;
            StrategyHelper strategyHelper = this.mSHelper.get();
            if (strategyHelper == null || (arrayListStringToStringArray = stringToStringArray(this.mKVStorage.getString(dataIndex))) == null || arrayListStringToStringArray.isEmpty()) {
                return;
            }
            this.mIndexArray.addAll(arrayListStringToStringArray);
            Iterator<String> it = arrayListStringToStringArray.iterator();
            while (it.hasNext()) {
                String string = this.mKVStorage.getString(it.next());
                if (!TextUtils.isEmpty(string)) {
                    strategyHelper.getCenter().businessEvent(com.bytedance.vcloud.strategy.StrategyCenter.DATA_SERIALIZED_UPDATE, string);
                }
            }
        }

        private void _saveDataIndexes() {
            this.mKVStorage.putString(dataIndex, indexToString(this.mIndexArray));
        }

        private String indexToString(ArrayList<String> arrayList) {
            if (arrayList == null) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder(arrayList.size());
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                sb2.append(arrayList.get(i7));
                if (i7 < arrayList.size() - 1) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        @Nullable
        private ArrayList<String> stringToStringArray(String str) {
            ArrayList<String> arrayList = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                String[] strArrSplit = str.split(",");
                if (strArrSplit == null || strArrSplit.length <= 0) {
                    return null;
                }
                ArrayList<String> arrayList2 = new ArrayList<>();
                try {
                    for (String str2 : strArrSplit) {
                        if (!TextUtils.isEmpty(str2)) {
                            arrayList2.add(str2);
                        }
                    }
                    return arrayList2;
                } catch (Throwable th) {
                    th = th;
                    arrayList = arrayList2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            TTVideoEngineLog.d(th);
            return arrayList;
        }

        public void clear() {
            try {
                this.mKVStorage.clear();
            } catch (Throwable th) {
                TTVideoEngineLog.e(StrategyHelper.TAG, "clear fail. " + th.toString());
            }
        }

        public void event(int i7, String str, String str2) {
            switch (i7) {
                case 1:
                    loadDB();
                    break;
                case 2:
                    saveData(str, str2);
                    break;
                case 3:
                    removeData(str);
                    break;
                case 4:
                    saveKeyValue(str, str2);
                    break;
                case 5:
                    loadKeyValue(str);
                    break;
                case 6:
                    clear();
                    break;
            }
        }

        public void loadDB() {
            try {
                if (_create()) {
                    _loadData();
                } else {
                    TTVideoEngineLog.e(StrategyHelper.TAG, "create db fail.");
                }
            } catch (Throwable th) {
                TTVideoEngineLog.d(th);
            }
        }

        public void loadKeyValue(String str) {
            try {
                if (!_create()) {
                    TTVideoEngineLog.e(StrategyHelper.TAG, "create db fail.");
                    return;
                }
                StrategyHelper strategyHelper = this.mSHelper.get();
                if (strategyHelper == null) {
                    return;
                }
                strategyHelper.getCenter().businessEvent(com.bytedance.vcloud.strategy.StrategyCenter.DATA_SERIALIZED_KEY_VALUE, this.mKVStorage.getString(str));
            } catch (Throwable th) {
                TTVideoEngineLog.e(StrategyHelper.TAG, "load key value fail. " + th.toString());
            }
        }

        public void removeData(String str) {
            try {
                this.mIndexArray.remove(str);
                this.mKVStorage.removeString(str);
                _saveDataIndexes();
            } catch (Throwable th) {
                TTVideoEngineLog.e(StrategyHelper.TAG, "remove data fail. " + th.toString());
            }
        }

        public void saveData(String str, String str2) {
            try {
                this.mIndexArray.add(str);
                if (this.mIndexArray.size() > 2000) {
                    this.mKVStorage.removeString(this.mIndexArray.remove(0));
                }
                _saveDataIndexes();
                this.mKVStorage.putString(str, str2);
            } catch (Throwable th) {
                TTVideoEngineLog.e(StrategyHelper.TAG, "save data fail. " + th.toString());
            }
        }

        public void saveKeyValue(String str, String str2) {
            try {
                this.mKVStorage.putString(str, str2);
            } catch (Throwable th) {
                TTVideoEngineLog.e(StrategyHelper.TAG, "save key value fail. " + th.toString());
            }
        }
    }

    public static class MyALogCallBak implements ILogCallback {
        @Override // com.bytedance.vcloud.strategy.ILogCallback
        public void log(String str) {
            TTVideoEngineLog.i(StrategyHelper.TAG, str);
        }
    }

    public class MyAppServer implements IAppService {
        private WeakReference<StrategyHelper> mHelper;

        public MyAppServer(StrategyHelper strategyHelper) {
            this.mHelper = null;
            this.mHelper = new WeakReference<>(strategyHelper);
        }

        @Override // com.bytedance.vcloud.strategy.IAppService
        public void addGroupConfig(String str, String str2, String str3) {
            StrategyHelper strategyHelper = this.mHelper.get();
            if (strategyHelper == null || strategyHelper.mPortraitService == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str3);
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    arrayList.add(jSONArray.getString(i7));
                }
            } catch (Throwable unused) {
            }
            strategyHelper.mPortraitService.addGroupConfig(a.r(IPortraitService.FROM, str, "name", str2), arrayList);
        }

        @Override // com.bytedance.vcloud.strategy.IAppService
        public String getMediaPortrait(String str, String str2, String str3) {
            StrategyHelper strategyHelper = this.mHelper.get();
            if (strategyHelper != null && strategyHelper.mPortraitService != null) {
                HashMap mapR = a.r("type", IPortraitService.TYPE_ONE_PORTRAIT, "name", str3);
                mapR.put("video_id", str2);
                mapR.put(IPortraitService.FROM, str);
                Map<String, String> portraits = strategyHelper.mPortraitService.getPortraits(mapR);
                if (portraits != null) {
                    return new JSONObject(portraits).toString();
                }
            }
            return null;
        }

        @Override // com.bytedance.vcloud.strategy.IAppService
        public String getMediaPortraits(String str, String str2, String str3) {
            StrategyHelper strategyHelper = this.mHelper.get();
            if (strategyHelper != null && strategyHelper.mPortraitService != null) {
                HashMap mapR = a.r("type", IPortraitService.TYPE_GROUP_PORTRAITS, "name", str3);
                mapR.put("video_id", str2);
                mapR.put(IPortraitService.FROM, str);
                Map<String, String> portraits = strategyHelper.mPortraitService.getPortraits(mapR);
                if (portraits != null) {
                    return new JSONObject(portraits).toString();
                }
            }
            return null;
        }

        @Override // com.bytedance.vcloud.strategy.IAppService
        @Nullable
        public String getPortrait(String str, String str2) {
            StrategyHelper strategyHelper = this.mHelper.get();
            if (strategyHelper == null || strategyHelper.mPortraitService == null) {
                return null;
            }
            HashMap mapR = a.r("type", IPortraitService.TYPE_ONE_PORTRAIT, IPortraitService.FROM, str);
            mapR.put("name", str2);
            Map<String, String> portraits = strategyHelper.mPortraitService.getPortraits(mapR);
            return (portraits == null || !portraits.containsKey(str2)) ? "" : portraits.get(str2);
        }

        @Override // com.bytedance.vcloud.strategy.IAppService
        @Nullable
        public String getPortraits(String str, String str2) {
            StrategyHelper strategyHelper = this.mHelper.get();
            if (strategyHelper != null && strategyHelper.mPortraitService != null) {
                HashMap mapR = a.r("type", IPortraitService.TYPE_GROUP_PORTRAITS, "name", str2);
                mapR.put(IPortraitService.FROM, str);
                Map<String, String> portraits = strategyHelper.mPortraitService.getPortraits(mapR);
                if (portraits != null) {
                    return new JSONObject(portraits).toString();
                }
            }
            return null;
        }
    }

    public class MyIStrategyEventListener implements com.bytedance.vcloud.strategy.IStrategyEventListener {
        private WeakReference<StrategyHelper> mHelper;

        public MyIStrategyEventListener(StrategyHelper strategyHelper) {
            this.mHelper = null;
            this.mHelper = new WeakReference<>(strategyHelper);
        }

        @Override // com.bytedance.vcloud.strategy.IStrategyEventListener
        public void onEvent(String str, int i7, int i9, String str2) {
            StringBuilder sbO = N.o(i7, "on event, videoID = ", str, ", key = ", ", value = ");
            sbO.append(i9);
            sbO.append(", info = ");
            sbO.append(str2);
            TTVideoEngineLog.i(StrategyHelper.TAG, sbO.toString());
            if (i7 == 2019) {
                StrategyHelper strategyHelper = this.mHelper.get();
                if (strategyHelper == null || strategyHelper.mDBHelper == null) {
                    return;
                }
                strategyHelper.mDBHelper.event(i9, str, str2);
                return;
            }
            StrategyHelper.this.mInnerEvent.event(str, i7, i9, str2);
            StrategyHelper.this.mLock.lock();
            if (StrategyHelper.this.mEventListener == null) {
                StrategyHelper.this.mLock.unlock();
                return;
            }
            StrategyHelper.this.mLock.unlock();
            if (i7 == 2012 || i7 >= 2500) {
                StrategyHelper.this.mEventListener.onEvent(str, i7, i9, str2);
            }
        }

        @Override // com.bytedance.vcloud.strategy.IStrategyEventListener
        public void onEventLog(String str, String str2) {
            TTVideoEngineLog.d(StrategyHelper.TAG, "eventName: " + str + ", logInfo: " + str2);
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                VideoEventManager.instance.addEventV2(true, new JSONObject(str2), str);
            } catch (JSONException e2) {
                TTVideoEngineLog.d(e2);
            }
        }
    }

    public static class StrategyHelperHolder {
        private static final StrategyHelper Instance = new StrategyHelper();

        private StrategyHelperHolder() {
        }
    }

    private void _configParams() {
        this.mDBHelper = new DBHelper(this.mContext, this);
        getCenter().setIntValue(10000, this.mLogLevel);
        getCenter().setIntValue(801, StrategyKeys.mInteractionBlockDurationPreloaded);
        getCenter().setIntValue(802, StrategyKeys.mInteractionBlockDurationNonPreloaded);
        for (Map.Entry<Integer, String> entry : this.mJsonStringMap.entrySet()) {
            getCenter().setAlgorithmJson(entry.getKey().intValue(), entry.getValue());
        }
        for (Map.Entry<Integer, Integer> entry2 : this.mSettingMap.entrySet()) {
            getCenter().setIntValue(entry2.getKey().intValue(), entry2.getValue().intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String _mapToString(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    jSONObject.put(key, value);
                }
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _netState(int i7) {
        if (i7 == -1) {
            return 0;
        }
        if (i7 == 0) {
            return 20;
        }
        return (i7 == 2 || i7 == 3 || i7 == 1 || i7 == 4) ? 10 : -1;
    }

    private void _netStateListener() {
        if (this.mNetWorkChangeCb != null) {
            return;
        }
        this.mNetWorkChangeCb = new TTNetworkStateCallback() { // from class: com.ss.ttvideoengine.strategrycenter.StrategyHelper.3
            @Override // com.ss.ttvideoengine.TTNetworkStateCallback
            public void onAccessChanged(int i7, int i9, int i10) {
                if (i7 != 0) {
                    return;
                }
                StrategyHelper.this.getCenter().businessEvent(1202, StrategyHelper._netState(i10));
            }
        };
        if (TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 16L)) {
            return;
        }
        this.mNetWorkChangeCbr = new WeakReference<>(this.mNetWorkChangeCb);
        TTNetWorkListener.getInstance().startListen(this.mNetWorkChangeCbr);
    }

    private Map<String, Integer> _stringToIntValueMap(String str) {
        if (str == null || str.length() < 2) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : str.split(",")) {
            try {
                try {
                    String[] strArrSplit = str2.split(":");
                    if (strArrSplit.length == 2) {
                        map.put(strArrSplit[0], Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                    }
                } catch (NumberFormatException e2) {
                    TTVideoEngineLog.d(e2);
                    return map;
                }
            } catch (Throwable unused) {
                return map;
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Map<String, String> _stringToMap(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str) || map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.getString(next);
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                    map.put(next, string);
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }

    public static void buildMaskInfo(Map map, String str, String str2) {
        try {
            List arrayList = map.containsKey("infos") ? (List) map.get("infos") : new ArrayList();
            HashMap map2 = new HashMap();
            map2.put(BarrageMaskInfo.KEY_MASK_FILE_HASH, str2);
            if (!TextUtils.isEmpty(str)) {
                map2.put("urls", new String[]{str});
            }
            map2.put("media_type", "mask");
            arrayList.add(map2);
            map.put("infos", arrayList);
        } catch (Throwable th) {
            TTVideoEngineLog.e(TAG, th.toString());
        }
    }

    public static void buildMediaInfo(Map map, String str, String str2, String[] strArr) {
        try {
            List arrayList = map.containsKey("infos") ? (List) map.get("infos") : new ArrayList();
            HashMap map2 = new HashMap();
            map2.put("urls", strArr);
            map2.put(BarrageMaskInfo.KEY_MASK_FILE_HASH, str2);
            arrayList.add(map2);
            if (TextUtils.isEmpty(str)) {
                str = str2;
            }
            map.put("vid", str);
            map.put("infos", arrayList);
        } catch (Throwable th) {
            TTVideoEngineLog.e(TAG, th.toString());
        }
    }

    public static StrategyHelper helper() {
        return StrategyHelperHolder.Instance;
    }

    private void internalStart(boolean z3) {
        TTVideoEngineLog.i(TAG, "internalStart needLoadLibrary=" + z3);
        getCenter().create(this.mContext, z3);
        if (!getCenter().isLoadLibrarySucceed()) {
            TTVideoEngineLog.i(TAG, "internalStart isLoadLibrarySucceed false");
            return;
        }
        _configParams();
        _netStateListener();
        if (this.mJsonStringMap.get(31001) == null) {
            setAlgorithmJson(31001, this.mAppID == 32 ? "{\"strategy_center_v1\":{\"feed\":{\"preload_strategy\":{\"name\":\"adaptive\",\"low_buf\":5,\"high_buf\":20,\"tasks\":[{\"count\":5,\"size\":800,\"offset\":0}]}},\"fullscreen_immersive\":{\"preload_strategy\":{\"name\":\"adaptive\",\"low_buf\":5,\"high_buf\":20,\"tasks\":[{\"count\":5,\"size\":800,\"offset\":0}]}},\"story\":{\"preload_strategy\":{\"name\":\"adaptive\",\"low_buf\":5,\"high_buf\":20,\"tasks\":[{\"count\":5,\"size\":800,\"offset\":0}]}}}}" : "{\"strategy_center_v1\":{\"engine_default\":{\"preload_strategy\":{\"name\":\"default\",\"tasks\":[{\"download_progress\":100,\"count\":5,\"offset\":0,\"size\":800}]}},\"video_range_request\":{\"enable_concurrent_download\":0,\"allowed_segment_download\":0,\"fixed_size\":3000,\"fixed_duration\":10}}}");
        }
        getCenter().setIOManager(this.mIOManager, this.mIOManagerVersion);
        if (!getCenter().isIOManagerVersionMatch()) {
            TTVideoEngineLog.i(TAG, "io manager interface not match, start fail.");
            return;
        }
        getCenter().setLogCallback(new MyALogCallBak());
        if (this.mPortraitService != null) {
            getCenter().setAppServer(new MyAppServer(this));
        }
        JSONObject jsonObject = SettingsHelper.helper().getJsonObject(SettingsHelper.MODULE_VOD);
        if (jsonObject != null) {
            getCenter().setSettingsInfo(SettingsHelper.MODULE_VOD, jsonObject.toString());
        }
        PreloadScene preloadScene = new PreloadScene("engine_default");
        preloadScene.mSceneId = "engine_default";
        preloadScene.mBriefSceneId = "engine_brief_default";
        preloadScene.mAutoPlay = 1;
        preloadScene.mMute = 0;
        preloadScene.mMaxVisibleCardCnt = 1;
        preloadScene.setAlgorithmName("engine_default");
        helper().getCenter().createScene(preloadScene.toJsonString());
        getCenter().setStateSupplier(new com.bytedance.vcloud.strategy.IStrategyStateSupplier() { // from class: com.ss.ttvideoengine.strategrycenter.StrategyHelper.1
            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public double getNetworkScore() {
                return PortraitNetworkScore.getInstance().getLastTargetBitrate();
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public double getNetworkSpeed() {
                if (StrategyHelper.this.mSupplier != null) {
                    return StrategyHelper.this.mSupplier.getNetworkSpeed();
                }
                return 0.0d;
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public int getNetworkType() {
                return StrategyHelper._netState(TTNetWorkListener.getInstance().getCurrentAccessType());
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public String mediaInfoJsonString(String str) {
                Map<String, Object> mapMediaInfo;
                if (StrategyHelper.this.mSupplier == null || (mapMediaInfo = StrategyHelper.this.mSupplier.mediaInfo(str)) == null) {
                    return null;
                }
                try {
                    return new JSONObject(mapMediaInfo).toString();
                } catch (Throwable th) {
                    TTVideoEngineLog.d(th);
                    return null;
                }
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public String onAfterSelect(String str, String str2, int i7, Object obj) {
                IGearStrategyListener gearStrategyListener;
                GearStrategyContext gearStrategyContext;
                TTVideoEngine tTVideoEngine;
                Object userData;
                GearStrategyConfig gearStrategyConfig;
                TTVideoEngineLog.i(StrategyHelper.TAG, "[GearStrategy] StrategyHelper.onAfterSelect type=" + i7 + " context=" + obj);
                if (obj instanceof GearStrategyContext) {
                    gearStrategyContext = (GearStrategyContext) obj;
                    gearStrategyListener = gearStrategyContext.getGearStrategyListener();
                } else {
                    gearStrategyListener = null;
                    gearStrategyContext = null;
                }
                if (gearStrategyListener == null && (gearStrategyConfig = TTVideoEngine.getGearStrategyConfig()) != null) {
                    gearStrategyListener = gearStrategyConfig.getGearStrategyListener();
                }
                if (gearStrategyListener == null) {
                    TTVideoEngineLog.i(StrategyHelper.TAG, "listener is null");
                    return str2;
                }
                if (gearStrategyContext != null) {
                    userData = gearStrategyContext.getUserData();
                    WeakReference<TTVideoEngine> videoEngineRef = gearStrategyContext.getVideoEngineRef();
                    tTVideoEngine = videoEngineRef != null ? videoEngineRef.get() : null;
                } else {
                    tTVideoEngine = null;
                    userData = null;
                }
                HashMap map = new HashMap();
                StrategyHelper.this._stringToMap(str2, map);
                if (tTVideoEngine != null) {
                    tTVideoEngine.setLoggerLongOption(109, System.currentTimeMillis());
                }
                gearStrategyListener.onAfterSelect(null, map, i7, userData);
                if (tTVideoEngine == null) {
                    return "";
                }
                tTVideoEngine.setLoggerLongOption(110, System.currentTimeMillis());
                if (map.containsKey(GearStrategy.GEAR_STRATEGY_KEY_VIDEO_BITRATE_USER_SELECTED)) {
                    try {
                        tTVideoEngine.setLoggerLongOption(101, Long.parseLong((String) map.get(GearStrategy.GEAR_STRATEGY_KEY_VIDEO_BITRATE_USER_SELECTED)));
                    } catch (NumberFormatException unused) {
                    }
                    tTVideoEngine.setLoggerIntOption(102, 9);
                    return "";
                }
                if (map.containsKey(GearStrategy.GEAR_STRATEGY_KEY_VIDEO_BITRATE)) {
                    try {
                        tTVideoEngine.setLoggerLongOption(101, Long.parseLong((String) map.get(GearStrategy.GEAR_STRATEGY_KEY_VIDEO_BITRATE)));
                    } catch (NumberFormatException unused2) {
                    }
                }
                if (map.containsKey(GearStrategy.GEAR_STRATEGY_KEY_SELECT_REASON)) {
                    try {
                        tTVideoEngine.setLoggerIntOption(102, Integer.parseInt((String) map.get(GearStrategy.GEAR_STRATEGY_KEY_SELECT_REASON)));
                    } catch (NumberFormatException unused3) {
                    }
                }
                if (map.containsKey("speed")) {
                    try {
                        tTVideoEngine.setLoggerLongOption(103, Long.parseLong((String) map.get("speed")));
                    } catch (NumberFormatException unused4) {
                    }
                }
                if (!map.containsKey(104)) {
                    return "";
                }
                try {
                    tTVideoEngine.setLoggerIntOption(104, Integer.parseInt((String) map.get(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE)));
                    return "";
                } catch (NumberFormatException unused5) {
                    return "";
                }
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public String onBeforeSelect(String str, String str2, int i7, Object obj) {
                GearStrategyContext gearStrategyContext;
                IGearStrategyListener gearStrategyListener;
                TTVideoEngine tTVideoEngine;
                Object userData;
                GearStrategyConfig gearStrategyConfig;
                TTVideoEngineLog.i(StrategyHelper.TAG, "[GearStrategy] StrategyHelper.onBeforeSelect type=" + i7 + " context=" + obj);
                IVideoModel iVideoModelBuild = null;
                if (obj instanceof GearStrategyContext) {
                    gearStrategyContext = (GearStrategyContext) obj;
                    gearStrategyListener = gearStrategyContext.getGearStrategyListener();
                } else {
                    gearStrategyContext = null;
                    gearStrategyListener = null;
                }
                if (gearStrategyListener == null && (gearStrategyConfig = TTVideoEngine.getGearStrategyConfig()) != null) {
                    gearStrategyListener = gearStrategyConfig.getGearStrategyListener();
                }
                if (gearStrategyListener == null) {
                    TTVideoEngineLog.i(StrategyHelper.TAG, "listener is null");
                    return str2;
                }
                if (gearStrategyContext != null) {
                    userData = gearStrategyContext.getUserData();
                    IVideoModel videoModel = gearStrategyContext.getVideoModel();
                    WeakReference<TTVideoEngine> videoEngineRef = gearStrategyContext.getVideoEngineRef();
                    tTVideoEngine = videoEngineRef != null ? videoEngineRef.get() : null;
                    iVideoModelBuild = videoModel;
                } else {
                    tTVideoEngine = null;
                    userData = null;
                }
                if (iVideoModelBuild == null) {
                    iVideoModelBuild = new BareVideoModel.Builder().build();
                    iVideoModelBuild.fromMediaInfoJsonString(str);
                }
                HashMap map = new HashMap();
                StrategyHelper.this._stringToMap(str2, map);
                if (tTVideoEngine != null) {
                    tTVideoEngine.setLoggerLongOption(107, System.currentTimeMillis());
                }
                gearStrategyListener.onBeforeSelect(iVideoModelBuild, map, i7, userData);
                if (tTVideoEngine != null) {
                    tTVideoEngine.setLoggerLongOption(108, System.currentTimeMillis());
                }
                StrategyHelper.this.getCenter().updateMedia(iVideoModelBuild.getVideoRefStr(2), "", iVideoModelBuild.toMediaInfoJsonString());
                return StrategyHelper.this._mapToString(map);
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public String selectBitrateJsonString(String str, int i7) {
                Map<String, Integer> mapSelectBitrate;
                if (StrategyHelper.this.mSupplier == null || (mapSelectBitrate = StrategyHelper.this.mSupplier.selectBitrate(str, i7)) == null) {
                    return null;
                }
                try {
                    return new JSONObject(mapSelectBitrate).toString();
                } catch (Throwable th) {
                    TTVideoEngineLog.d(th);
                    return null;
                }
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            @Nullable
            public String selectBitrateJsonString(String str, String str2, int i7) {
                Map<String, Integer> mapSelectBitrate;
                if (StrategyHelper.this.mSupplier == null || (mapSelectBitrate = StrategyHelper.this.mSupplier.selectBitrate(new StrategyMediaParam(str, str2, i7))) == null) {
                    return null;
                }
                try {
                    return new JSONObject(mapSelectBitrate).toString();
                } catch (Throwable th) {
                    TTVideoEngineLog.d(th);
                    return null;
                }
            }
        });
        getCenter().start(this.mContext, z3);
        helper().getCenter().switchToScene("engine_default");
        Map<String, Object> allLabels = PortraitEngine.getInstance().getAllLabels();
        if (allLabels != null) {
            try {
                getCenter().businessEvent(com.bytedance.vcloud.strategy.StrategyCenter.VOD_SETTINGS_PORTRAIT, new JSONObject(allLabels).toString());
            } catch (Exception unused) {
            }
        }
        PortraitEngine.getInstance().addPortraitListener(new PortraitChangeListener() { // from class: com.ss.ttvideoengine.strategrycenter.StrategyHelper.2
            @Override // com.ss.ttvideoengine.portrait.PortraitChangeListener
            public void onPortraitChange(String str, Object obj) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(str, obj);
                } catch (Exception unused2) {
                }
                StrategyHelper.this.getCenter().businessEvent(com.bytedance.vcloud.strategy.StrategyCenter.VOD_SETTINGS_PORTRAIT, jSONObject.toString());
            }
        });
    }

    public boolean checkPlayerVersion(int i7) {
        if (i7 != -1 && getCenter().isLoadLibrarySucceed()) {
            this.mCheckPlayerVer = true;
            this.mPlayerIsMatch = getCenter().iPlayerVersion() == i7;
        }
        return this.mPlayerIsMatch;
    }

    public void configAppInfo(String str, Map map) {
        if (!this.mDidSetAppInfo && getCenter().isLoadLibrarySucceed()) {
            getCenter().setAppInfo(str);
            this.mDidSetAppInfo = true;
        }
        if (map == null || !map.containsKey("appid")) {
            return;
        }
        this.mAppID = TTHelper.parseInt(map.get("appid"));
    }

    public void enableSpeedInfoUpdate(int i7) {
        this.mEnableSpeedInfoUpdate = i7;
    }

    public com.bytedance.vcloud.strategy.StrategyCenter getCenter() {
        if (this.mCenter == null) {
            this.mLock.lock();
            try {
                if (this.mCenter == null) {
                    this.mCenter = new com.bytedance.vcloud.strategy.StrategyCenter(new MyIStrategyEventListener(this));
                }
            } finally {
                this.mLock.unlock();
            }
        }
        return this.mCenter;
    }

    @Nullable
    public Map<String, Object> getLogData(String str) {
        return this.mInnerEvent.getLogData(str);
    }

    public int getLogLevel() {
        return this.mLogLevel;
    }

    public float getNetworkSpeed() {
        if (this.mEnableSpeedInfoUpdate == 0) {
            return helper().getCenter().getFloatValue(com.bytedance.vcloud.strategy.StrategyCenter.GET_NETWORK_SPEED, -1.0f);
        }
        this.mSpeedLock.lock();
        try {
            if (!this.mSpeedInfoUpdate && this.mLastBandwidth > 0.0f) {
                TTVideoEngineLog.d(TAG, "speed doesnt need to be updated, update: " + this.mSpeedInfoUpdate + ", last: " + this.mLastBandwidth);
                return this.mLastBandwidth;
            }
            float floatValue = helper().getCenter().getFloatValue(com.bytedance.vcloud.strategy.StrategyCenter.GET_NETWORK_SPEED, -1.0f);
            if (floatValue > 0.0f) {
                TTVideoEngineLog.d(TAG, "speed update success, result: " + floatValue);
                this.mLastBandwidth = floatValue;
                this.mSpeedInfoUpdate = false;
            }
            return this.mLastBandwidth;
        } finally {
            this.mSpeedLock.unlock();
        }
    }

    public IStrategyStateSupplier getSupplier() {
        return this.mSupplier;
    }

    public boolean isRunning() {
        return getCenter().isRunning();
    }

    public boolean loadPluginLibrary(LibraryLoaderProxy libraryLoaderProxy) {
        this.mLock.lock();
        try {
            StrategyCenterJniLoader.loadCustomLibrary();
            return libraryLoaderProxy.loadLibrary("preload");
        } catch (Throwable th) {
            try {
                TTVideoEngineLog.i(TAG, th.toString());
                this.mLock.unlock();
                return false;
            } finally {
                this.mLock.unlock();
            }
        }
    }

    public int moduleSwitch(int i7) {
        if (!this.mModuleSwitchMap.containsKey(Integer.valueOf(i7))) {
            if (!getCenter().isRunning()) {
                return 0;
            }
            this.mModuleSwitchMap.put(Integer.valueOf(i7), Integer.valueOf(getCenter().getIntValue(i7, 0)));
        }
        return ((Integer) TTHelper.nonNullElse(this.mModuleSwitchMap.get(Integer.valueOf(i7)), 0)).intValue();
    }

    public boolean needCheckPlayerVersion() {
        return !this.mCheckPlayerVer;
    }

    public boolean playerIsMatch() {
        return this.mPlayerIsMatch;
    }

    @Nullable
    public Map<String, Object> popOneEventLog(String str) {
        return this.mInnerEvent.popLogData(1, str);
    }

    @Nullable
    public Map<String, Object> popOnePlayLog(String str) {
        return this.mInnerEvent.popLogData(0, str);
    }

    public void removeLogData(String str) {
        this.mInnerEvent.removeLogData(str);
    }

    @Nullable
    public Map<String, Integer> selectResolution(IVideoModel iVideoModel, int i7, @Nullable Map<String, String> map, GearStrategyContext gearStrategyContext) {
        String strSelectBitrate = getCenter().selectBitrate(iVideoModel.toMediaInfoJsonString(), i7, _mapToString(map), gearStrategyContext);
        if (!TextUtils.isEmpty(strSelectBitrate)) {
            return _stringToIntValueMap(strSelectBitrate);
        }
        e.s("[GearStrategy]StrategyHelper.selectResolution result invalid retString=", strSelectBitrate, TAG);
        return null;
    }

    public Map<String, Integer> selectResolutionStringMap(IVideoModel iVideoModel, int i7, @Nullable Map<String, String> map, GearStrategyContext gearStrategyContext) {
        String str;
        String str2;
        TTVideoEngineLog.i(TAG, "[GearStrategy]GearStrategy called");
        String strSelectBitrateStringMapWithObject = EngineGlobalConfig.getInstance().getEnableSelectUseObject() == 1 ? getCenter().selectBitrateStringMapWithObject(iVideoModel.getMediaInfo(), i7, _mapToString(map), gearStrategyContext) : getCenter().selectBitrateStringMap(iVideoModel.toMediaInfoJsonString(), i7, _mapToString(map), gearStrategyContext);
        if (TextUtils.isEmpty(strSelectBitrateStringMapWithObject)) {
            e.s("[GearStrategy]StrategyHelper.selectResolution result invalid retString=", strSelectBitrateStringMapWithObject, TAG);
            return null;
        }
        HashMap map2 = new HashMap();
        _stringToMap(strSelectBitrateStringMapWithObject, map2);
        if (map != null) {
            map.putAll(map2);
        }
        HashMap map3 = new HashMap();
        if (map2.containsKey("video") && (str2 = (String) map2.get("video")) != null) {
            map3.put("video", Integer.valueOf(Integer.parseInt(str2)));
        }
        if (map2.containsKey("audio") && (str = (String) map2.get("audio")) != null) {
            map3.put("audio", Integer.valueOf(Integer.parseInt(str)));
        }
        return map3;
    }

    public void setAlgorithmJson(int i7, String str) {
        if (TextUtils.isEmpty(str)) {
            e.A("[preload] Algorithm json ", str, TAG);
        } else if (getCenter().isLoadLibrarySucceed()) {
            getCenter().setAlgorithmJson(i7, str);
        } else {
            this.mJsonStringMap.put(Integer.valueOf(i7), str);
        }
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setEventListener(IStrategyEventListener iStrategyEventListener) {
        this.mLock.lock();
        try {
            this.mEventListener = iStrategyEventListener;
        } finally {
            this.mLock.unlock();
        }
    }

    public void setIOManager(long j, long j9) {
        this.mLock.lock();
        try {
            this.mIOManager = j;
            this.mIOManagerVersion = j9;
        } finally {
            this.mLock.unlock();
        }
    }

    public void setIntValue(int i7, int i9) {
        if (i7 <= 50000 || i7 >= 60000) {
            return;
        }
        if (i7 >= 58000 && i7 <= 58999 && i7 == 58001) {
            enableSpeedInfoUpdate(i9);
        }
        if (getCenter().isLoadLibrarySucceed()) {
            getCenter().setIntValue(i7, i9);
        } else {
            this.mSettingMap.put(Integer.valueOf(i7), Integer.valueOf(i9));
        }
    }

    public void setKVStorageProvider(IKVStorageProvider iKVStorageProvider) {
        this.mStorageProvider = iKVStorageProvider;
    }

    public void setLogLevel(int i7) {
        getCenter().setIntValue(10000, i7);
        this.mLogLevel = i7;
    }

    public void setPortraitService(IPortraitService iPortraitService) {
        this.mLock.lock();
        try {
            if (this.mPortraitService == null && iPortraitService != null) {
                getCenter().setAppServer(new MyAppServer(this));
            }
            this.mPortraitService = iPortraitService;
            this.mLock.unlock();
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public void setStringValue(int i7, String str) {
        if (i7 <= 50000 || i7 >= 60000) {
            return;
        }
        if (getCenter().isLoadLibrarySucceed()) {
            getCenter().setStringValue(i7, str);
        } else {
            this.mJsonStringMap.put(Integer.valueOf(i7), str);
        }
    }

    public void setSupplier(IStrategyStateSupplier iStrategyStateSupplier) {
        this.mSupplier = iStrategyStateSupplier;
    }

    public void speedInfoUpdate() {
        this.mSpeedLock.lock();
        try {
            TTVideoEngineLog.d(TAG, "speed info update");
            this.mSpeedInfoUpdate = true;
        } finally {
            this.mSpeedLock.unlock();
        }
    }

    public void start(boolean z3) {
        getCenter();
        this.mLock.lock();
        try {
            internalStart(z3);
        } finally {
            try {
            } finally {
            }
        }
    }

    @Nullable
    public Map<String, Object> getLogData(String str, String str2) {
        return this.mInnerEvent.getLogData(str, str2);
    }
}
