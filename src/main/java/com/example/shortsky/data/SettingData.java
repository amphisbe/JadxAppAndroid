package com.example.shortsky.data;

import K9.w;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bH\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B©\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010S\u001a\u00020\u0003HÆ\u0003J\u000f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u0007HÆ\u0003J\t\u0010V\u001a\u00020\tHÆ\u0003J\t\u0010W\u001a\u00020\u000bHÆ\u0003J\t\u0010X\u001a\u00020\rHÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\u000f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005HÆ\u0003J\t\u0010[\u001a\u00020\u0012HÆ\u0003J\t\u0010\\\u001a\u00020\u0014HÆ\u0003J\t\u0010]\u001a\u00020\u0016HÆ\u0003J\t\u0010^\u001a\u00020\u0018HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u001bHÆ\u0003J\t\u0010a\u001a\u00020\u0012HÆ\u0003J«\u0001\u0010b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0012HÆ\u0001J\u0013\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010f\u001a\u00020\u0003HÖ\u0001J\t\u0010g\u001a\u00020\u0012HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010 \"\u0004\b8\u0010\"R$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010$\"\u0004\b:\u0010&R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001e\u0010\u0019\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010 \"\u0004\bL\u0010\"R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001e\u0010\u001c\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010<\"\u0004\bR\u0010>¨\u0006h"}, d2 = {"Lcom/example/shortsky/data/SettingData;", "", "audit", "", "globalSetting", "", "shareData", "Lcom/example/shortsky/data/ShareData;", "upgradeData", "Lcom/example/shortsky/data/UpgradeData;", "userInfo", "Lcom/example/shortsky/data/UserData;", "dramaAdvert", "Lcom/example/shortsky/data/DramaAdvertData;", "scoreRaceCoin", "popData", "Lcom/example/shortsky/data/BannerData;", "loginRewardCoin", "", "adDisplayConfig", "Lcom/example/shortsky/data/AdDisplayConfigData;", "newerGiftData", "Lcom/example/shortsky/data/NewerGiftData;", "vpnEmulatorRule", "Lcom/example/shortsky/data/VpnEmulatorRule;", "showPayment", "channelInfo", "Lcom/example/shortsky/data/ChannelInfo;", "apiDomain", "<init>", "(ILjava/util/List;Lcom/example/shortsky/data/ShareData;Lcom/example/shortsky/data/UpgradeData;Lcom/example/shortsky/data/UserData;Lcom/example/shortsky/data/DramaAdvertData;ILjava/util/List;Ljava/lang/String;Lcom/example/shortsky/data/AdDisplayConfigData;Lcom/example/shortsky/data/NewerGiftData;Lcom/example/shortsky/data/VpnEmulatorRule;ILcom/example/shortsky/data/ChannelInfo;Ljava/lang/String;)V", "getAudit", "()I", "setAudit", "(I)V", "getGlobalSetting", "()Ljava/util/List;", "setGlobalSetting", "(Ljava/util/List;)V", "getShareData", "()Lcom/example/shortsky/data/ShareData;", "setShareData", "(Lcom/example/shortsky/data/ShareData;)V", "getUpgradeData", "()Lcom/example/shortsky/data/UpgradeData;", "setUpgradeData", "(Lcom/example/shortsky/data/UpgradeData;)V", "getUserInfo", "()Lcom/example/shortsky/data/UserData;", "setUserInfo", "(Lcom/example/shortsky/data/UserData;)V", "getDramaAdvert", "()Lcom/example/shortsky/data/DramaAdvertData;", "setDramaAdvert", "(Lcom/example/shortsky/data/DramaAdvertData;)V", "getScoreRaceCoin", "setScoreRaceCoin", "getPopData", "setPopData", "getLoginRewardCoin", "()Ljava/lang/String;", "setLoginRewardCoin", "(Ljava/lang/String;)V", "getAdDisplayConfig", "()Lcom/example/shortsky/data/AdDisplayConfigData;", "setAdDisplayConfig", "(Lcom/example/shortsky/data/AdDisplayConfigData;)V", "getNewerGiftData", "()Lcom/example/shortsky/data/NewerGiftData;", "setNewerGiftData", "(Lcom/example/shortsky/data/NewerGiftData;)V", "getVpnEmulatorRule", "()Lcom/example/shortsky/data/VpnEmulatorRule;", "setVpnEmulatorRule", "(Lcom/example/shortsky/data/VpnEmulatorRule;)V", "getShowPayment", "setShowPayment", "getChannelInfo", "()Lcom/example/shortsky/data/ChannelInfo;", "setChannelInfo", "(Lcom/example/shortsky/data/ChannelInfo;)V", "getApiDomain", "setApiDomain", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SettingData {

    @InterfaceC0981b("ad_display_config")
    private AdDisplayConfigData adDisplayConfig;

    @InterfaceC0981b("api_domain")
    private String apiDomain;

    @InterfaceC0981b("audit")
    private int audit;

    @InterfaceC0981b("channel_info")
    private ChannelInfo channelInfo;

    @InterfaceC0981b("drama_advert")
    private DramaAdvertData dramaAdvert;

    @InterfaceC0981b("global_setting")
    private List<? extends Object> globalSetting;

    @InterfaceC0981b("login_reward_coin")
    private String loginRewardCoin;

    @InterfaceC0981b("show_newer_gift")
    private NewerGiftData newerGiftData;

    @InterfaceC0981b("pop_data")
    private List<BannerData> popData;

    @InterfaceC0981b("score_race_coin")
    private int scoreRaceCoin;

    @InterfaceC0981b("share_data")
    private ShareData shareData;

    @InterfaceC0981b("show_payment")
    private int showPayment;

    @InterfaceC0981b("upgrade_data")
    private UpgradeData upgradeData;

    @InterfaceC0981b("user_info")
    private UserData userInfo;

    @InterfaceC0981b("vpn_emulator_rule")
    private VpnEmulatorRule vpnEmulatorRule;

    public SettingData() {
        this(0, null, null, null, null, null, 0, null, null, null, null, null, 0, null, null, 32767, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAudit() {
        return this.audit;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AdDisplayConfigData getAdDisplayConfig() {
        return this.adDisplayConfig;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final NewerGiftData getNewerGiftData() {
        return this.newerGiftData;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final VpnEmulatorRule getVpnEmulatorRule() {
        return this.vpnEmulatorRule;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getShowPayment() {
        return this.showPayment;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ChannelInfo getChannelInfo() {
        return this.channelInfo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getApiDomain() {
        return this.apiDomain;
    }

    public final List<Object> component2() {
        return this.globalSetting;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ShareData getShareData() {
        return this.shareData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UpgradeData getUpgradeData() {
        return this.upgradeData;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UserData getUserInfo() {
        return this.userInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DramaAdvertData getDramaAdvert() {
        return this.dramaAdvert;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getScoreRaceCoin() {
        return this.scoreRaceCoin;
    }

    public final List<BannerData> component8() {
        return this.popData;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLoginRewardCoin() {
        return this.loginRewardCoin;
    }

    public final SettingData copy(int audit, List<? extends Object> globalSetting, ShareData shareData, UpgradeData upgradeData, UserData userInfo, DramaAdvertData dramaAdvert, int scoreRaceCoin, List<BannerData> popData, String loginRewardCoin, AdDisplayConfigData adDisplayConfig, NewerGiftData newerGiftData, VpnEmulatorRule vpnEmulatorRule, int showPayment, ChannelInfo channelInfo, String apiDomain) {
        Intrinsics.checkNotNullParameter(globalSetting, "globalSetting");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(upgradeData, "upgradeData");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(dramaAdvert, "dramaAdvert");
        Intrinsics.checkNotNullParameter(popData, "popData");
        Intrinsics.checkNotNullParameter(loginRewardCoin, "loginRewardCoin");
        Intrinsics.checkNotNullParameter(adDisplayConfig, "adDisplayConfig");
        Intrinsics.checkNotNullParameter(newerGiftData, "newerGiftData");
        Intrinsics.checkNotNullParameter(vpnEmulatorRule, "vpnEmulatorRule");
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(apiDomain, "apiDomain");
        return new SettingData(audit, globalSetting, shareData, upgradeData, userInfo, dramaAdvert, scoreRaceCoin, popData, loginRewardCoin, adDisplayConfig, newerGiftData, vpnEmulatorRule, showPayment, channelInfo, apiDomain);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingData)) {
            return false;
        }
        SettingData settingData = (SettingData) other;
        return this.audit == settingData.audit && Intrinsics.areEqual(this.globalSetting, settingData.globalSetting) && Intrinsics.areEqual(this.shareData, settingData.shareData) && Intrinsics.areEqual(this.upgradeData, settingData.upgradeData) && Intrinsics.areEqual(this.userInfo, settingData.userInfo) && Intrinsics.areEqual(this.dramaAdvert, settingData.dramaAdvert) && this.scoreRaceCoin == settingData.scoreRaceCoin && Intrinsics.areEqual(this.popData, settingData.popData) && Intrinsics.areEqual(this.loginRewardCoin, settingData.loginRewardCoin) && Intrinsics.areEqual(this.adDisplayConfig, settingData.adDisplayConfig) && Intrinsics.areEqual(this.newerGiftData, settingData.newerGiftData) && Intrinsics.areEqual(this.vpnEmulatorRule, settingData.vpnEmulatorRule) && this.showPayment == settingData.showPayment && Intrinsics.areEqual(this.channelInfo, settingData.channelInfo) && Intrinsics.areEqual(this.apiDomain, settingData.apiDomain);
    }

    public final AdDisplayConfigData getAdDisplayConfig() {
        return this.adDisplayConfig;
    }

    public final String getApiDomain() {
        return this.apiDomain;
    }

    public final int getAudit() {
        return this.audit;
    }

    public final ChannelInfo getChannelInfo() {
        return this.channelInfo;
    }

    public final DramaAdvertData getDramaAdvert() {
        return this.dramaAdvert;
    }

    public final List<Object> getGlobalSetting() {
        return this.globalSetting;
    }

    public final String getLoginRewardCoin() {
        return this.loginRewardCoin;
    }

    public final NewerGiftData getNewerGiftData() {
        return this.newerGiftData;
    }

    public final List<BannerData> getPopData() {
        return this.popData;
    }

    public final int getScoreRaceCoin() {
        return this.scoreRaceCoin;
    }

    public final ShareData getShareData() {
        return this.shareData;
    }

    public final int getShowPayment() {
        return this.showPayment;
    }

    public final UpgradeData getUpgradeData() {
        return this.upgradeData;
    }

    public final UserData getUserInfo() {
        return this.userInfo;
    }

    public final VpnEmulatorRule getVpnEmulatorRule() {
        return this.vpnEmulatorRule;
    }

    public int hashCode() {
        return this.apiDomain.hashCode() + ((this.channelInfo.hashCode() + e.a(this.showPayment, (this.vpnEmulatorRule.hashCode() + ((this.newerGiftData.hashCode() + ((this.adDisplayConfig.hashCode() + AbstractC3879d.f(AbstractC4549a.d(this.popData, e.a(this.scoreRaceCoin, (this.dramaAdvert.hashCode() + ((this.userInfo.hashCode() + ((this.upgradeData.hashCode() + ((this.shareData.hashCode() + AbstractC4549a.d(this.globalSetting, Integer.hashCode(this.audit) * 31, 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31, this.loginRewardCoin)) * 31)) * 31)) * 31, 31)) * 31);
    }

    public final void setAdDisplayConfig(AdDisplayConfigData adDisplayConfigData) {
        Intrinsics.checkNotNullParameter(adDisplayConfigData, "<set-?>");
        this.adDisplayConfig = adDisplayConfigData;
    }

    public final void setApiDomain(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.apiDomain = str;
    }

    public final void setAudit(int i7) {
        this.audit = i7;
    }

    public final void setChannelInfo(ChannelInfo channelInfo) {
        Intrinsics.checkNotNullParameter(channelInfo, "<set-?>");
        this.channelInfo = channelInfo;
    }

    public final void setDramaAdvert(DramaAdvertData dramaAdvertData) {
        Intrinsics.checkNotNullParameter(dramaAdvertData, "<set-?>");
        this.dramaAdvert = dramaAdvertData;
    }

    public final void setGlobalSetting(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.globalSetting = list;
    }

    public final void setLoginRewardCoin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loginRewardCoin = str;
    }

    public final void setNewerGiftData(NewerGiftData newerGiftData) {
        Intrinsics.checkNotNullParameter(newerGiftData, "<set-?>");
        this.newerGiftData = newerGiftData;
    }

    public final void setPopData(List<BannerData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.popData = list;
    }

    public final void setScoreRaceCoin(int i7) {
        this.scoreRaceCoin = i7;
    }

    public final void setShareData(ShareData shareData) {
        Intrinsics.checkNotNullParameter(shareData, "<set-?>");
        this.shareData = shareData;
    }

    public final void setShowPayment(int i7) {
        this.showPayment = i7;
    }

    public final void setUpgradeData(UpgradeData upgradeData) {
        Intrinsics.checkNotNullParameter(upgradeData, "<set-?>");
        this.upgradeData = upgradeData;
    }

    public final void setUserInfo(UserData userData) {
        Intrinsics.checkNotNullParameter(userData, "<set-?>");
        this.userInfo = userData;
    }

    public final void setVpnEmulatorRule(VpnEmulatorRule vpnEmulatorRule) {
        Intrinsics.checkNotNullParameter(vpnEmulatorRule, "<set-?>");
        this.vpnEmulatorRule = vpnEmulatorRule;
    }

    public String toString() {
        int i7 = this.audit;
        List<? extends Object> list = this.globalSetting;
        ShareData shareData = this.shareData;
        UpgradeData upgradeData = this.upgradeData;
        UserData userData = this.userInfo;
        DramaAdvertData dramaAdvertData = this.dramaAdvert;
        int i9 = this.scoreRaceCoin;
        List<BannerData> list2 = this.popData;
        String str = this.loginRewardCoin;
        AdDisplayConfigData adDisplayConfigData = this.adDisplayConfig;
        NewerGiftData newerGiftData = this.newerGiftData;
        VpnEmulatorRule vpnEmulatorRule = this.vpnEmulatorRule;
        int i10 = this.showPayment;
        ChannelInfo channelInfo = this.channelInfo;
        String str2 = this.apiDomain;
        StringBuilder sb2 = new StringBuilder("SettingData(audit=");
        sb2.append(i7);
        sb2.append(", globalSetting=");
        sb2.append(list);
        sb2.append(", shareData=");
        sb2.append(shareData);
        sb2.append(", upgradeData=");
        sb2.append(upgradeData);
        sb2.append(", userInfo=");
        sb2.append(userData);
        sb2.append(", dramaAdvert=");
        sb2.append(dramaAdvertData);
        sb2.append(", scoreRaceCoin=");
        sb2.append(i9);
        sb2.append(", popData=");
        sb2.append(list2);
        sb2.append(", loginRewardCoin=");
        sb2.append(str);
        sb2.append(", adDisplayConfig=");
        sb2.append(adDisplayConfigData);
        sb2.append(", newerGiftData=");
        sb2.append(newerGiftData);
        sb2.append(", vpnEmulatorRule=");
        sb2.append(vpnEmulatorRule);
        sb2.append(", showPayment=");
        sb2.append(i10);
        sb2.append(", channelInfo=");
        sb2.append(channelInfo);
        sb2.append(", apiDomain=");
        return e.i(sb2, str2, ")");
    }

    public SettingData(int i7, List<? extends Object> globalSetting, ShareData shareData, UpgradeData upgradeData, UserData userInfo, DramaAdvertData dramaAdvert, int i9, List<BannerData> popData, String loginRewardCoin, AdDisplayConfigData adDisplayConfig, NewerGiftData newerGiftData, VpnEmulatorRule vpnEmulatorRule, int i10, ChannelInfo channelInfo, String apiDomain) {
        Intrinsics.checkNotNullParameter(globalSetting, "globalSetting");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(upgradeData, "upgradeData");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(dramaAdvert, "dramaAdvert");
        Intrinsics.checkNotNullParameter(popData, "popData");
        Intrinsics.checkNotNullParameter(loginRewardCoin, "loginRewardCoin");
        Intrinsics.checkNotNullParameter(adDisplayConfig, "adDisplayConfig");
        Intrinsics.checkNotNullParameter(newerGiftData, "newerGiftData");
        Intrinsics.checkNotNullParameter(vpnEmulatorRule, "vpnEmulatorRule");
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(apiDomain, "apiDomain");
        this.audit = i7;
        this.globalSetting = globalSetting;
        this.shareData = shareData;
        this.upgradeData = upgradeData;
        this.userInfo = userInfo;
        this.dramaAdvert = dramaAdvert;
        this.scoreRaceCoin = i9;
        this.popData = popData;
        this.loginRewardCoin = loginRewardCoin;
        this.adDisplayConfig = adDisplayConfig;
        this.newerGiftData = newerGiftData;
        this.vpnEmulatorRule = vpnEmulatorRule;
        this.showPayment = i10;
        this.channelInfo = channelInfo;
        this.apiDomain = apiDomain;
    }

    public /* synthetic */ SettingData(int i7, List list, ShareData shareData, UpgradeData upgradeData, UserData userData, DramaAdvertData dramaAdvertData, int i9, List list2, String str, AdDisplayConfigData adDisplayConfigData, NewerGiftData newerGiftData, VpnEmulatorRule vpnEmulatorRule, int i10, ChannelInfo channelInfo, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        int i12;
        VpnEmulatorRule vpnEmulatorRule2;
        int i13 = (i11 & 1) != 0 ? 0 : i7;
        int i14 = i11 & 2;
        List list3 = w.f4882a;
        List list4 = i14 != 0 ? list3 : list;
        ShareData shareData2 = (i11 & 4) != 0 ? new ShareData(null, null, null, null, null, 31, null) : shareData;
        UpgradeData upgradeData2 = (i11 & 8) != 0 ? new UpgradeData(false, null, null, false, null, null, 63, null) : upgradeData;
        UserData userData2 = (i11 & 16) != 0 ? new UserData(0, null, null, null, null, 0, null, 0, false, null, null, null, 0, 0, null, 0, 0, null, false, false, null, null, null, null, 0, 0, 0, 0, 0, 536870911, null) : userData;
        DramaAdvertData dramaAdvertData2 = (i11 & 32) != 0 ? new DramaAdvertData(0, 0, 0, 0, 0, 0, 63, null) : dramaAdvertData;
        int i15 = (i11 & 64) != 0 ? 0 : i9;
        list3 = (i11 & 128) == 0 ? list2 : list3;
        String str4 = (i11 & 256) != 0 ? "" : str;
        AdDisplayConfigData adDisplayConfigData2 = (i11 & 512) != 0 ? new AdDisplayConfigData(null, null, 3, null) : adDisplayConfigData;
        NewerGiftData newerGiftData2 = (i11 & 1024) != 0 ? new NewerGiftData(0, null, 3, null) : newerGiftData;
        if ((i11 & 2048) != 0) {
            str3 = "";
            i12 = 0;
            vpnEmulatorRule2 = new VpnEmulatorRule(false, false, 3, null);
        } else {
            str3 = "";
            i12 = 0;
            vpnEmulatorRule2 = vpnEmulatorRule;
        }
        this(i13, list4, shareData2, upgradeData2, userData2, dramaAdvertData2, i15, list3, str4, adDisplayConfigData2, newerGiftData2, vpnEmulatorRule2, (i11 & 4096) == 0 ? i10 : i12, (i11 & 8192) != 0 ? new ChannelInfo(0, 0, false, 7, null) : channelInfo, (i11 & 16384) != 0 ? str3 : str2);
    }
}
