package com.bytedance.applog;

import android.accounts.Account;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.applog.alink.IALinkListener;
import com.bytedance.applog.event.EventBuilder;
import com.bytedance.applog.event.IEventHandler;
import com.bytedance.applog.exposure.ViewExposureManager;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.network.INetworkClient;
import com.bytedance.applog.oneid.IDBindCallback;
import com.bytedance.applog.profile.UserProfileCallback;
import com.bytedance.bdtracker.d;
import com.bytedance.bdtracker.f;
import com.bytedance.bdtracker.l0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AppLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IAppLogInstance f17258a = newInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f17259b = false;

    public static void activateALink(Uri uri) {
        f17258a.activateALink(uri);
    }

    public static void addDataObserver(IDataObserver iDataObserver) {
        f17258a.addDataObserver(iDataObserver);
    }

    public static void addEventObserver(IEventObserver iEventObserver) {
        f17258a.addEventObserver(iEventObserver);
    }

    public static String addNetCommonParams(Context context, String str, boolean z3, Level level) {
        return f17258a.addNetCommonParams(context, str, z3, level);
    }

    public static void addSessionHook(ISessionObserver iSessionObserver) {
        f17258a.addSessionHook(iSessionObserver);
    }

    public static void bind(Map<String, String> map, IDBindCallback iDBindCallback) {
        f17258a.bind(map, iDBindCallback);
    }

    public static void clearDb() {
        f17258a.clearDb();
    }

    public static void flush() {
        f17258a.flush();
    }

    public static <T> T getAbConfig(String str, T t10) {
        return (T) f17258a.getAbConfig(str, t10);
    }

    public static String getAbSdkVersion() {
        return f17258a.getAbSdkVersion();
    }

    public static IActiveCustomParamsCallback getActiveCustomParams() {
        return f17258a.getActiveCustomParams();
    }

    @Deprecated
    public static String getAid() {
        return f17258a.getAid();
    }

    public static JSONObject getAllAbTestConfigs() {
        return f17258a.getAllAbTestConfigs();
    }

    public static f getAppContext() {
        return f17258a.getAppContext();
    }

    public static String getAppId() {
        return f17258a.getAppId();
    }

    public static String getClientUdid() {
        return f17258a.getClientUdid();
    }

    public static Context getContext() {
        return f17258a.getContext();
    }

    public static String getDid() {
        return f17258a.getDid();
    }

    public static boolean getEncryptAndCompress() {
        return f17258a.getEncryptAndCompress();
    }

    public static JSONObject getHeader() {
        return f17258a.getHeader();
    }

    public static IHeaderCustomTimelyCallback getHeaderCustomCallback() {
        return f17258a.getHeaderCustomCallback();
    }

    public static <T> T getHeaderValue(String str, T t10, Class<T> cls) {
        return (T) f17258a.getHeaderValue(str, t10, cls);
    }

    public static String getIid() {
        return f17258a.getIid();
    }

    public static InitConfig getInitConfig() {
        return f17258a.getInitConfig();
    }

    public static IAppLogInstance getInstance() {
        return f17258a;
    }

    public static INetworkClient getNetClient() {
        return f17258a.getNetClient();
    }

    public static String getOpenUdid() {
        return f17258a.getOpenUdid();
    }

    public static Map<String, String> getRequestHeader() {
        return f17258a.getRequestHeader();
    }

    public static String getSdkVersion() {
        return f17258a.getSdkVersion();
    }

    public static String getSessionId() {
        return f17258a.getSessionId();
    }

    public static String getSsid() {
        return f17258a.getSsid();
    }

    public static void getSsidGroup(Map<String, String> map) {
        f17258a.getSsidGroup(map);
    }

    public static String getUdid() {
        return f17258a.getUdid();
    }

    public static UriConfig getUriRuntime() {
        return f17258a.getUriRuntime();
    }

    public static String getUserID() {
        return f17258a.getUserID();
    }

    public static String getUserUniqueID() {
        return f17258a.getUserUniqueID();
    }

    public static ViewExposureManager getViewExposureManager() {
        return f17258a.getViewExposureManager();
    }

    public static JSONObject getViewProperties(View view) {
        return f17258a.getViewProperties(view);
    }

    public static boolean hasStarted() {
        return f17258a.hasStarted();
    }

    public static void ignoreAutoTrackClick(View view) {
        f17258a.ignoreAutoTrackClick(view);
    }

    public static void ignoreAutoTrackClickByViewType(Class<?>... clsArr) {
        f17258a.ignoreAutoTrackClickByViewType(clsArr);
    }

    public static void ignoreAutoTrackPage(Class<?>... clsArr) {
        f17258a.ignoreAutoTrackPage(clsArr);
    }

    public static void init(Context context, InitConfig initConfig) {
        synchronized (AppLog.class) {
            try {
                if (l0.b.a(f17259b, "Default AppLog is initialized, please create another instance by `AppLog.newInstance()`")) {
                    return;
                }
                f17259b = true;
                if (TextUtils.isEmpty(initConfig.getSpName())) {
                    initConfig.setSpName("applog_stats");
                }
                f17258a.init(context, initConfig);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void initH5Bridge(View view, String str) {
        f17258a.initH5Bridge(view, str);
    }

    public static void initWebViewBridge(View view, String str) {
        f17258a.initWebViewBridge(view, str);
    }

    public static boolean isAutoTrackClickIgnored(View view) {
        return f17258a.isAutoTrackClickIgnored(view);
    }

    public static boolean isAutoTrackPageIgnored(Class<?> cls) {
        return f17258a.isAutoTrackPageIgnored(cls);
    }

    public static boolean isH5BridgeEnable() {
        return f17258a.isH5BridgeEnable();
    }

    public static boolean isH5CollectEnable() {
        return f17258a.isH5CollectEnable();
    }

    public static boolean isNewUser() {
        return f17258a.isNewUser();
    }

    public static boolean isPrivacyMode() {
        return f17258a.isPrivacyMode();
    }

    public static boolean manualActivate() {
        return f17258a.manualActivate();
    }

    public static EventBuilder newEvent(String str) {
        return f17258a.newEvent(str);
    }

    public static IAppLogInstance newInstance() {
        return new d();
    }

    public static void onActivityPause() {
        f17258a.onActivityPause();
    }

    public static void onActivityResumed(Activity activity, int i7) {
        f17258a.onActivityResumed(activity, i7);
    }

    public static void onEventV3(String str) {
        f17258a.onEventV3(str);
    }

    public static void onMiscEvent(String str, JSONObject jSONObject) {
        f17258a.onMiscEvent(str, jSONObject);
    }

    public static void onPause(Context context) {
        f17258a.onPause(context);
    }

    public static void onResume(Context context) {
        f17258a.onResume(context);
    }

    public static void pauseDurationEvent(String str) {
        f17258a.pauseDurationEvent(str);
    }

    public static void profileAppend(JSONObject jSONObject) {
        f17258a.profileAppend(jSONObject);
    }

    public static void profileIncrement(JSONObject jSONObject) {
        f17258a.profileIncrement(jSONObject);
    }

    public static void profileSet(JSONObject jSONObject) {
        f17258a.profileSet(jSONObject);
    }

    public static void profileSetOnce(JSONObject jSONObject) {
        f17258a.profileSetOnce(jSONObject);
    }

    public static void profileUnset(String str) {
        f17258a.profileUnset(str);
    }

    public static void pullAbTestConfigs() {
        f17258a.pullAbTestConfigs();
    }

    public static void putCommonParams(Context context, Map<String, String> map, boolean z3, Level level) {
        f17258a.putCommonParams(context, map, z3, level);
    }

    public static void registerHeaderCustomCallback(IHeaderCustomTimelyCallback iHeaderCustomTimelyCallback) {
        f17258a.registerHeaderCustomCallback(iHeaderCustomTimelyCallback);
    }

    public static void removeAllDataObserver() {
        f17258a.removeAllDataObserver();
    }

    public static void removeDataObserver(IDataObserver iDataObserver) {
        f17258a.removeDataObserver(iDataObserver);
    }

    public static void removeEventObserver(IEventObserver iEventObserver) {
        f17258a.removeEventObserver(iEventObserver);
    }

    public static void removeHeaderInfo(String str) {
        f17258a.removeHeaderInfo(str);
    }

    public static void removeOaidObserver(IOaidObserver iOaidObserver) {
        f17258a.removeOaidObserver(iOaidObserver);
    }

    public static void removeSessionHook(ISessionObserver iSessionObserver) {
        f17258a.removeSessionHook(iSessionObserver);
    }

    @Deprecated
    public static boolean reportPhoneDetailInfo() {
        return f17258a.reportPhoneDetailInfo();
    }

    public static void resumeDurationEvent(String str) {
        f17258a.resumeDurationEvent(str);
    }

    public static void setALinkListener(IALinkListener iALinkListener) {
        f17258a.setALinkListener(iALinkListener);
    }

    public static void setAccount(Account account) {
        f17258a.setAccount(account);
    }

    public static void setActiveCustomParams(IActiveCustomParamsCallback iActiveCustomParamsCallback) {
        f17258a.setActiveCustomParams(iActiveCustomParamsCallback);
    }

    public static void setAppContext(f fVar) {
        f17258a.setAppContext(fVar);
    }

    public static void setAppLanguageAndRegion(String str, String str2) {
        f17258a.setAppLanguageAndRegion(str, str2);
    }

    public static void setAppTrack(JSONObject jSONObject) {
        f17258a.setAppTrack(jSONObject);
    }

    public static void setClipboardEnabled(boolean z3) {
        f17258a.setClipboardEnabled(z3);
    }

    public static void setDevToolsEnable(boolean z3) {
        LogUtils.setEnable(z3);
    }

    public static void setEncryptAndCompress(boolean z3) {
        f17258a.setEncryptAndCompress(z3);
    }

    public static void setEventFilterByClient(List<String> list, boolean z3) {
        f17258a.setEventFilterByClient(list, z3);
    }

    public static void setEventHandler(IEventHandler iEventHandler) {
        f17258a.setEventHandler(iEventHandler);
    }

    public static void setExternalAbVersion(String str) {
        f17258a.setExternalAbVersion(str);
    }

    public static void setExtraParams(IExtraParams iExtraParams) {
        f17258a.setExtraParams(iExtraParams);
    }

    @Deprecated
    public static void setForbidReportPhoneDetailInfo(boolean z3) {
        f17258a.setForbidReportPhoneDetailInfo(z3);
    }

    public static void setGPSLocation(float f5, float f10, String str) {
        f17258a.setGPSLocation(f5, f10, str);
    }

    public static void setGoogleAid(String str) {
        f17258a.setGoogleAid(str);
    }

    public static void setHeaderInfo(String str, Object obj) {
        f17258a.setHeaderInfo(str, obj);
    }

    public static void setOaidObserver(IOaidObserver iOaidObserver) {
        f17258a.setOaidObserver(iOaidObserver);
    }

    public static void setPrivacyMode(boolean z3) {
        f17258a.setPrivacyMode(z3);
    }

    public static void setPullAbTestConfigsThrottleMills(Long l9) {
        f17258a.setPullAbTestConfigsThrottleMills(l9);
    }

    public static void setRangersEventVerifyEnable(boolean z3, String str) {
        f17258a.setRangersEventVerifyEnable(z3, str);
    }

    public static void setTouchPoint(String str) {
        f17258a.setTouchPoint(str);
    }

    public static void setTracerData(JSONObject jSONObject) {
        f17258a.setTracerData(jSONObject);
    }

    public static void setUriRuntime(UriConfig uriConfig) {
        f17258a.setUriRuntime(uriConfig);
    }

    public static void setUserAgent(String str) {
        f17258a.setUserAgent(str);
    }

    public static void setUserID(long j) {
        f17258a.setUserID(j);
    }

    public static void setUserUniqueID(String str) {
        f17258a.setUserUniqueID(str);
    }

    public static void setViewId(Dialog dialog, String str) {
        f17258a.setViewId(dialog, str);
    }

    public static void setViewProperties(View view, JSONObject jSONObject) {
        f17258a.setViewProperties(view, jSONObject);
    }

    public static void start() {
        f17258a.start();
    }

    public static void startDurationEvent(String str) {
        f17258a.startDurationEvent(str);
    }

    public static void startSimulator(String str) {
        f17258a.startSimulator(str);
    }

    public static void stopDurationEvent(String str, JSONObject jSONObject) {
        f17258a.stopDurationEvent(str, jSONObject);
    }

    public static void trackClick(View view) {
        f17258a.trackClick(view);
    }

    public static void trackPage(Activity activity) {
        f17258a.trackPage(activity);
    }

    public static void userProfileSetOnce(JSONObject jSONObject, UserProfileCallback userProfileCallback) {
        f17258a.userProfileSetOnce(jSONObject, userProfileCallback);
    }

    public static void userProfileSync(JSONObject jSONObject, UserProfileCallback userProfileCallback) {
        f17258a.userProfileSync(jSONObject, userProfileCallback);
    }

    public static void addEventObserver(IEventObserver iEventObserver, IPresetEventObserver iPresetEventObserver) {
        f17258a.addEventObserver(iEventObserver, iPresetEventObserver);
    }

    public static void init(Context context, InitConfig initConfig, Activity activity) {
        synchronized (AppLog.class) {
            try {
                if (l0.b.a(f17259b, "Default AppLog is initialized, please create another instance by `new AppLogInstance()`")) {
                    return;
                }
                f17259b = true;
                if (TextUtils.isEmpty(initConfig.getSpName())) {
                    initConfig.setSpName("applog_stats");
                }
                f17258a.init(context, initConfig, activity);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onEventV3(String str, Bundle bundle) {
        f17258a.onEventV3(str, bundle);
    }

    public static void pullAbTestConfigs(int i7, IPullAbTestConfigCallback iPullAbTestConfigCallback) {
        f17258a.pullAbTestConfigs(i7, iPullAbTestConfigCallback);
    }

    public static void removeEventObserver(IEventObserver iEventObserver, IPresetEventObserver iPresetEventObserver) {
        f17258a.removeEventObserver(iEventObserver, iPresetEventObserver);
    }

    public static void setHeaderInfo(HashMap<String, Object> map) {
        f17258a.setHeaderInfo(map);
    }

    public static void setUserUniqueID(String str, String str2) {
        f17258a.setUserUniqueID(str, str2);
    }

    public static void setViewId(View view, String str) {
        f17258a.setViewId(view, str);
    }

    public static void trackClick(View view, JSONObject jSONObject) {
        f17258a.trackClick(view, jSONObject);
    }

    public static void trackPage(Activity activity, JSONObject jSONObject) {
        f17258a.trackPage(activity, jSONObject);
    }

    public static void onEventV3(String str, Bundle bundle, int i7) {
        f17258a.onEventV3(str, bundle, i7);
    }

    public static void setViewId(Object obj, String str) {
        f17258a.setViewId(obj, str);
    }

    public static void trackPage(Object obj) {
        f17258a.trackPage(obj);
    }

    public static void onEventV3(String str, JSONObject jSONObject) {
        f17258a.onEventV3(str, jSONObject);
    }

    public static void trackPage(Object obj, JSONObject jSONObject) {
        f17258a.trackPage(obj, jSONObject);
    }

    public static void onEventV3(String str, JSONObject jSONObject, int i7) {
        f17258a.onEventV3(str, jSONObject, i7);
    }
}
