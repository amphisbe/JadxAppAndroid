package com.bytedance.applog;

import android.accounts.Account;
import android.text.TextUtils;
import com.bytedance.applog.network.INetworkClient;
import com.bytedance.bdtracker.k2;
import com.bytedance.bdtracker.l0;
import com.bytedance.bdtracker.l5;
import com.bytedance.bdtracker.z;
import com.bytedance.mpaas.IEncryptor;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class InitConfig {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f17260A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Map<String, Object> f17261B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Account f17262C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f17263D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public INetworkClient f17264E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f17266G;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f17270L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f17271M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public ISensitiveInfoProvider f17272N;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public List<String> f17278T;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public String f17282X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f17283Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17285a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z f17293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ILogger f17299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17301i;
    public String j;
    public IPicker k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17305l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17308n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f17312p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f17314q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f17316r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public UriConfig f17318s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f17320t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f17322u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f17324v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f17326w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f17328x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f17329y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f17330z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17287b = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17306m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f17310o = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f17265F = true;
    public boolean H = false;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f17267I = true;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f17268J = true;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f17269K = true;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f17273O = true;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f17274P = true;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f17275Q = false;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f17276R = false;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f17277S = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f17279U = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f17280V = false;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f17281W = true;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public IpcDataChecker f17284Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @Deprecated
    public String f17286a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    @Deprecated
    public String f17288b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f17290c0 = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f17292d0 = false;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f17294e0 = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f17296f0 = true;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f17298g0 = true;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f17300h0 = true;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f17302i0 = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f17303j0 = false;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f17304k0 = false;
    public boolean l0 = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f17307m0 = true;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f17309n0 = 6;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f17311o0 = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f17313p0 = true;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f17315q0 = 2000;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f17317r0 = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Map<String, String> f17319s0 = null;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f17321t0 = true;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f17323u0 = true;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f17325v0 = true;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public Set<String> f17327w0 = new HashSet(4);

    public interface IpcDataChecker {
        boolean checkIpcData(String[] strArr);
    }

    public InitConfig(String str, String str2) {
        this.f17285a = str;
        this.f17289c = str2;
    }

    public void addLoaderFilter(String str) {
        this.f17327w0.add(str);
    }

    public boolean autoStart() {
        return this.f17287b;
    }

    public InitConfig clearABCacheOnUserChange(boolean z3) {
        this.f17281W = z3;
        return this;
    }

    public void clearDidAndIid(String str) {
        this.f17263D = true;
        this.f17291d = str;
    }

    public InitConfig disableDeferredALink() {
        this.f17280V = false;
        return this;
    }

    public InitConfig enableDeferredALink() {
        this.f17280V = true;
        return this;
    }

    public Account getAccount() {
        return this.f17262C;
    }

    public String getAid() {
        return this.f17285a;
    }

    public String getAliyunUdid() {
        return this.j;
    }

    public boolean getAnonymous() {
        return this.f17305l;
    }

    public String getAppImei() {
        return this.f17282X;
    }

    public String getAppName() {
        return this.f17316r;
    }

    public int getAutoTrackEventType() {
        return this.f17309n0;
    }

    public String getChannel() {
        return this.f17289c;
    }

    public String getClearKey() {
        return this.f17291d;
    }

    public Map<String, Object> getCommonHeader() {
        return this.f17261B;
    }

    public String getDbName() {
        if (!TextUtils.isEmpty(this.f17270L)) {
            return this.f17270L;
        }
        return l0.b.a((Object) this.f17285a) + "@bd_tea_agent.db";
    }

    public IEncryptor getEncryptor() {
        return this.f17293e;
    }

    public int getGaidTimeOutMilliSeconds() {
        return this.f17315q0;
    }

    public String getGoogleAid() {
        return this.f17295f;
    }

    public List<String> getH5BridgeAllowlist() {
        return this.f17278T;
    }

    public Map<String, String> getHttpHeaders() {
        return this.f17319s0;
    }

    public IpcDataChecker getIpcDataChecker() {
        return this.f17284Z;
    }

    public String getLanguage() {
        return this.f17297g;
    }

    public Set<String> getLoaderFilters() {
        return this.f17327w0;
    }

    public boolean getLocalTest() {
        return this.f17306m;
    }

    public ILogger getLogger() {
        return this.f17299h;
    }

    public String getManifestVersion() {
        return this.f17329y;
    }

    public int getManifestVersionCode() {
        return this.f17328x;
    }

    public INetworkClient getNetworkClient() {
        return this.f17264E;
    }

    public boolean getNotReuqestSender() {
        return this.f17314q;
    }

    public IPicker getPicker() {
        return this.k;
    }

    public l5 getPreInstallCallback() {
        return null;
    }

    public int getProcess() {
        return this.f17310o;
    }

    public String getRegion() {
        return this.f17301i;
    }

    public String getReleaseBuild() {
        return this.f17312p;
    }

    public ISensitiveInfoProvider getSensitiveInfoProvider() {
        return this.f17272N;
    }

    public String getSpName() {
        return this.f17271M;
    }

    public int getTrackCrashType() {
        return this.f17317r0;
    }

    public String getTweakedChannel() {
        return this.f17322u;
    }

    public int getUpdateVersionCode() {
        return this.f17326w;
    }

    public UriConfig getUriConfig() {
        return this.f17318s;
    }

    @Deprecated
    public String getUserUniqueId() {
        return this.f17286a0;
    }

    @Deprecated
    public String getUserUniqueIdType() {
        return this.f17288b0;
    }

    public String getVersion() {
        return this.f17320t;
    }

    public int getVersionCode() {
        return this.f17324v;
    }

    public String getVersionMinor() {
        return this.f17330z;
    }

    public String getZiJieCloudPkg() {
        return this.f17260A;
    }

    public boolean isAbEnable() {
        return this.H;
    }

    public boolean isAndroidIdEnabled() {
        return this.f17300h0;
    }

    public boolean isAutoActive() {
        return this.f17265F;
    }

    public boolean isAutoTrackEnabled() {
        return this.f17267I;
    }

    public boolean isAutoTrackFragmentEnabled() {
        return this.f17294e0;
    }

    public boolean isClearABCacheOnUserChange() {
        return this.f17281W;
    }

    public boolean isClearDidAndIid() {
        return this.f17263D;
    }

    public boolean isCongestionControlEnable() {
        return this.f17269K;
    }

    public boolean isDeferredALinkEnabled() {
        return this.f17280V;
    }

    public boolean isEventFilterEnable() {
        return this.f17283Y;
    }

    public boolean isExposureEnabled() {
        return this.f17302i0;
    }

    public boolean isGaidEnabled() {
        return this.f17313p0;
    }

    public boolean isH5BridgeAllowAll() {
        return this.f17279U;
    }

    public boolean isH5BridgeEnable() {
        return this.f17275Q;
    }

    public boolean isH5CollectEnable() {
        return this.f17276R;
    }

    public boolean isHandleLifeCycle() {
        return this.f17268J;
    }

    public boolean isHarmonyEnabled() {
        return this.f17292d0;
    }

    public boolean isIccIdEnabled() {
        return this.f17321t0;
    }

    public boolean isImeiEnable() {
        return this.f17274P;
    }

    public boolean isLogEnable() {
        return this.f17277S;
    }

    public boolean isMacEnable() {
        return this.f17273O;
    }

    public boolean isMetaSecEnabled() {
        return this.f17296f0;
    }

    public boolean isMigrateEnabled() {
        return this.f17311o0;
    }

    public boolean isMonitorEnabled() {
        return this.f17303j0;
    }

    public boolean isOaidEnabled() {
        return this.f17298g0;
    }

    public boolean isOperatorInfoEnabled() {
        return this.f17307m0;
    }

    public boolean isPageMetaAnnotationEnable() {
        return this.f17325v0;
    }

    public boolean isPlayEnable() {
        return this.f17308n;
    }

    public boolean isReportOaidEnable() {
        return this.l0;
    }

    public boolean isScreenOrientationEnabled() {
        return this.f17304k0;
    }

    public boolean isSerialNumberEnable() {
        return this.f17323u0;
    }

    public boolean isSilenceInBackground() {
        return this.f17266G;
    }

    public boolean isTrackEventEnabled() {
        return this.f17290c0;
    }

    public InitConfig putCommonHeader(Map<String, Object> map) {
        this.f17261B = map;
        return this;
    }

    public void setAbEnable(boolean z3) {
        this.H = z3;
    }

    public InitConfig setAccount(Account account) {
        this.f17262C = account;
        return this;
    }

    public InitConfig setAliyunUdid(String str) {
        this.j = str;
        return this;
    }

    public void setAndroidIdEnabled(boolean z3) {
        this.f17300h0 = z3;
    }

    public InitConfig setAnonymous(boolean z3) {
        this.f17305l = z3;
        return this;
    }

    public void setAppImei(String str) {
        this.f17282X = str;
    }

    public InitConfig setAppName(String str) {
        this.f17316r = str;
        return this;
    }

    public void setAutoActive(boolean z3) {
        this.f17265F = z3;
    }

    public InitConfig setAutoStart(boolean z3) {
        this.f17287b = z3;
        return this;
    }

    public void setAutoTrackEnabled(boolean z3) {
        this.f17267I = z3;
    }

    public void setAutoTrackEventType(int i7) {
        this.f17309n0 = i7;
    }

    public void setAutoTrackFragmentEnabled(boolean z3) {
        this.f17294e0 = z3;
    }

    public void setChannel(String str) {
        this.f17289c = str;
    }

    public void setCongestionControlEnable(boolean z3) {
        this.f17269K = z3;
    }

    public InitConfig setDbName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f17270L = str;
        }
        return this;
    }

    public InitConfig setEnablePlay(boolean z3) {
        this.f17308n = z3;
        return this;
    }

    public InitConfig setEncryptor(IEncryptor iEncryptor) {
        this.f17293e = new z(iEncryptor, "a");
        return this;
    }

    public void setEventFilterEnable(boolean z3) {
        this.f17283Y = z3;
    }

    public void setExposureEnabled(boolean z3) {
        this.f17302i0 = z3;
    }

    public void setGaidEnabled(boolean z3) {
        this.f17313p0 = z3;
    }

    public void setGaidTimeOutMilliSeconds(int i7) {
        this.f17315q0 = i7;
    }

    public InitConfig setGoogleAid(String str) {
        this.f17295f = str;
        return this;
    }

    public InitConfig setH5BridgeAllowAll(boolean z3) {
        this.f17279U = z3;
        return this;
    }

    public InitConfig setH5BridgeAllowlist(List<String> list) {
        this.f17278T = list;
        return this;
    }

    public InitConfig setH5BridgeEnable(boolean z3) {
        this.f17275Q = z3;
        return this;
    }

    public InitConfig setH5CollectEnable(boolean z3) {
        this.f17276R = z3;
        return this;
    }

    public void setHandleLifeCycle(boolean z3) {
        this.f17268J = z3;
    }

    public void setHarmonyEnable(boolean z3) {
        this.f17292d0 = z3;
    }

    public void setHttpHeaders(Map<String, String> map) {
        this.f17319s0 = map;
    }

    public void setIccIdEnabled(boolean z3) {
        this.f17321t0 = z3;
    }

    public InitConfig setImeiEnable(boolean z3) {
        this.f17274P = z3;
        return this;
    }

    public InitConfig setIpcDataChecker(IpcDataChecker ipcDataChecker) {
        this.f17284Z = ipcDataChecker;
        return this;
    }

    public InitConfig setLanguage(String str) {
        this.f17297g = str;
        return this;
    }

    public InitConfig setLocalTest(boolean z3) {
        this.f17306m = z3;
        return this;
    }

    public InitConfig setLogEnable(boolean z3) {
        this.f17277S = z3;
        return this;
    }

    public InitConfig setLogger(ILogger iLogger) {
        this.f17299h = iLogger;
        return this;
    }

    public void setMacEnable(boolean z3) {
        this.f17273O = z3;
    }

    public InitConfig setMainProcess() {
        this.f17310o = 1;
        return this;
    }

    public InitConfig setManifestVersion(String str) {
        this.f17329y = str;
        return this;
    }

    public InitConfig setManifestVersionCode(int i7) {
        this.f17328x = i7;
        return this;
    }

    public void setMetaSecEnabled(boolean z3) {
        this.f17296f0 = z3;
    }

    public void setMigrateEnabled(boolean z3) {
        this.f17311o0 = z3;
    }

    public void setMonitorEnabled(boolean z3) {
        k2.b(this);
        this.f17303j0 = z3;
    }

    public InitConfig setNetworkClient(INetworkClient iNetworkClient) {
        this.f17264E = iNetworkClient;
        return this;
    }

    public InitConfig setNotRequestSender(boolean z3) {
        this.f17314q = z3;
        return this;
    }

    public void setOaidEnabled(boolean z3) {
        this.f17298g0 = z3;
    }

    public void setOperatorInfoEnabled(boolean z3) {
        this.f17307m0 = z3;
    }

    public void setPageMetaAnnotationEnable(boolean z3) {
        this.f17325v0 = z3;
    }

    public InitConfig setPicker(IPicker iPicker) {
        this.k = iPicker;
        return this;
    }

    public InitConfig setPreInstallChannelCallback(l5 l5Var) {
        return this;
    }

    public InitConfig setProcess(int i7) {
        this.f17310o = i7;
        return this;
    }

    public InitConfig setRegion(String str) {
        this.f17301i = str;
        return this;
    }

    public InitConfig setReleaseBuild(String str) {
        this.f17312p = str;
        return this;
    }

    public void setReportOaidEnable(boolean z3) {
        this.l0 = z3;
    }

    public void setScreenOrientationEnabled(boolean z3) {
        this.f17304k0 = z3;
    }

    public void setSensitiveInfoProvider(ISensitiveInfoProvider iSensitiveInfoProvider) {
        this.f17272N = iSensitiveInfoProvider;
    }

    public void setSerialNumberEnable(boolean z3) {
        this.f17323u0 = z3;
    }

    public void setSilenceInBackground(boolean z3) {
        this.f17266G = z3;
    }

    public InitConfig setSpName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f17271M = str;
        }
        return this;
    }

    public void setTrackCrashType(int i7) {
        this.f17317r0 = i7;
    }

    public void setTrackEventEnabled(boolean z3) {
        this.f17290c0 = z3;
    }

    public InitConfig setTweakedChannel(String str) {
        this.f17322u = str;
        return this;
    }

    public InitConfig setUpdateVersionCode(int i7) {
        this.f17326w = i7;
        return this;
    }

    public InitConfig setUriConfig(int i7) {
        this.f17318s = UriConfig.createUriConfig(i7);
        return this;
    }

    @Deprecated
    public InitConfig setUserUniqueId(String str) {
        this.f17286a0 = str;
        return this;
    }

    @Deprecated
    public InitConfig setUserUniqueIdType(String str) {
        this.f17288b0 = str;
        return this;
    }

    public InitConfig setVersion(String str) {
        this.f17320t = str;
        return this;
    }

    public InitConfig setVersionCode(int i7) {
        this.f17324v = i7;
        return this;
    }

    public InitConfig setVersionMinor(String str) {
        this.f17330z = str;
        return this;
    }

    public InitConfig setZiJieCloudPkg(String str) {
        this.f17260A = str;
        return this;
    }

    public InitConfig setEncryptor(IEncryptor iEncryptor, String str) {
        this.f17293e = new z(iEncryptor, str);
        return this;
    }

    public InitConfig setUriConfig(UriConfig uriConfig) {
        this.f17318s = uriConfig;
        return this;
    }
}
