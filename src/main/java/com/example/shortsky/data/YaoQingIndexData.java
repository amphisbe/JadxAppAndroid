package com.example.shortsky.data;

import K9.F;
import K9.w;
import K9.x;
import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b%\u0010 J\u001c\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b.\u0010)J\u0012\u0010/\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b3\u0010)J\u0092\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b6\u0010)J\u0010\u00107\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b7\u0010 J\u001a\u0010;\u001a\u00020:2\b\u00109\u001a\u0004\u0018\u000108HÖ\u0003¢\u0006\u0004\b;\u0010<R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010=\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010@R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010A\u001a\u0004\bB\u0010$\"\u0004\bC\u0010DR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010E\u001a\u0004\bF\u0010 \"\u0004\bG\u0010HR.\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010I\u001a\u0004\bJ\u0010'\"\u0004\bK\u0010LR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010M\u001a\u0004\bN\u0010)\"\u0004\bO\u0010PR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010Q\u001a\u0004\bR\u0010+\"\u0004\bS\u0010TR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010U\u001a\u0004\bV\u0010-\"\u0004\bW\u0010XR\"\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010M\u001a\u0004\bY\u0010)\"\u0004\bZ\u0010PR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010[\u001a\u0004\b\\\u00100\"\u0004\b]\u0010^R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010_\u001a\u0004\b`\u00102\"\u0004\ba\u0010bR\"\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010M\u001a\u0004\bc\u0010)\"\u0004\bd\u0010P¨\u0006e"}, d2 = {"Lcom/example/shortsky/data/YaoQingIndexData;", "Landroid/os/Parcelable;", "Lcom/example/shortsky/data/InviteData;", "inviteData", "", "", "inviteLevelSetting", "", "inviteStepCount", "", "Lcom/example/shortsky/data/Step;", "inviteStepRewardSetting", "maxCoin", "Lcom/example/shortsky/data/ShareDataX;", "shareData", "Lcom/example/shortsky/data/UserData;", "userInfo", "inviteRuleDesc", "Lcom/example/shortsky/data/KolData;", "kolData", "Lcom/example/shortsky/data/KolUpgradeRule;", "kolUpgradeRule", "tutorialUrl", "<init>", "(Lcom/example/shortsky/data/InviteData;Ljava/util/List;ILjava/util/Map;Ljava/lang/String;Lcom/example/shortsky/data/ShareDataX;Lcom/example/shortsky/data/UserData;Ljava/lang/String;Lcom/example/shortsky/data/KolData;Lcom/example/shortsky/data/KolUpgradeRule;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/example/shortsky/data/InviteData;", "component2", "()Ljava/util/List;", "component3", "component4", "()Ljava/util/Map;", "component5", "()Ljava/lang/String;", "component6", "()Lcom/example/shortsky/data/ShareDataX;", "component7", "()Lcom/example/shortsky/data/UserData;", "component8", "component9", "()Lcom/example/shortsky/data/KolData;", "component10", "()Lcom/example/shortsky/data/KolUpgradeRule;", "component11", "copy", "(Lcom/example/shortsky/data/InviteData;Ljava/util/List;ILjava/util/Map;Ljava/lang/String;Lcom/example/shortsky/data/ShareDataX;Lcom/example/shortsky/data/UserData;Ljava/lang/String;Lcom/example/shortsky/data/KolData;Lcom/example/shortsky/data/KolUpgradeRule;Ljava/lang/String;)Lcom/example/shortsky/data/YaoQingIndexData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/example/shortsky/data/InviteData;", "getInviteData", "setInviteData", "(Lcom/example/shortsky/data/InviteData;)V", "Ljava/util/List;", "getInviteLevelSetting", "setInviteLevelSetting", "(Ljava/util/List;)V", "I", "getInviteStepCount", "setInviteStepCount", "(I)V", "Ljava/util/Map;", "getInviteStepRewardSetting", "setInviteStepRewardSetting", "(Ljava/util/Map;)V", "Ljava/lang/String;", "getMaxCoin", "setMaxCoin", "(Ljava/lang/String;)V", "Lcom/example/shortsky/data/ShareDataX;", "getShareData", "setShareData", "(Lcom/example/shortsky/data/ShareDataX;)V", "Lcom/example/shortsky/data/UserData;", "getUserInfo", "setUserInfo", "(Lcom/example/shortsky/data/UserData;)V", "getInviteRuleDesc", "setInviteRuleDesc", "Lcom/example/shortsky/data/KolData;", "getKolData", "setKolData", "(Lcom/example/shortsky/data/KolData;)V", "Lcom/example/shortsky/data/KolUpgradeRule;", "getKolUpgradeRule", "setKolUpgradeRule", "(Lcom/example/shortsky/data/KolUpgradeRule;)V", "getTutorialUrl", "setTutorialUrl", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class YaoQingIndexData implements Parcelable {
    public static final Parcelable.Creator<YaoQingIndexData> CREATOR = new Creator();

    @InterfaceC0981b("invite_data")
    private InviteData inviteData;

    @InterfaceC0981b("invite_level_setting")
    private List<String> inviteLevelSetting;

    @InterfaceC0981b("invite_rule_desc")
    private String inviteRuleDesc;

    @InterfaceC0981b("invite_step_count")
    private int inviteStepCount;

    @InterfaceC0981b("invite_step_reward_setting")
    private Map<String, Step> inviteStepRewardSetting;

    @InterfaceC0981b("kol_data")
    private KolData kolData;

    @InterfaceC0981b("kol_upgrade_rule")
    private KolUpgradeRule kolUpgradeRule;

    @InterfaceC0981b("max_coin")
    private String maxCoin;

    @InterfaceC0981b("share_data")
    private ShareDataX shareData;

    @InterfaceC0981b("tutorial_url")
    private String tutorialUrl;

    @InterfaceC0981b("user_info")
    private UserData userInfo;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<YaoQingIndexData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final YaoQingIndexData createFromParcel(Parcel parcel) {
            String string;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            InviteData inviteDataCreateFromParcel = InviteData.CREATOR.createFromParcel(parcel);
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i7 = parcel.readInt();
            int i9 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i9);
            int i10 = 0;
            while (true) {
                string = parcel.readString();
                if (i10 == i9) {
                    break;
                }
                linkedHashMap.put(string, Step.CREATOR.createFromParcel(parcel));
                i10++;
            }
            return new YaoQingIndexData(inviteDataCreateFromParcel, arrayListCreateStringArrayList, i7, linkedHashMap, string, ShareDataX.CREATOR.createFromParcel(parcel), UserData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() == 0 ? null : KolData.CREATOR.createFromParcel(parcel), KolUpgradeRule.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final YaoQingIndexData[] newArray(int i7) {
            return new YaoQingIndexData[i7];
        }
    }

    public YaoQingIndexData() {
        this(null, null, 0, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InviteData getInviteData() {
        return this.inviteData;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final KolUpgradeRule getKolUpgradeRule() {
        return this.kolUpgradeRule;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTutorialUrl() {
        return this.tutorialUrl;
    }

    public final List<String> component2() {
        return this.inviteLevelSetting;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInviteStepCount() {
        return this.inviteStepCount;
    }

    public final Map<String, Step> component4() {
        return this.inviteStepRewardSetting;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMaxCoin() {
        return this.maxCoin;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ShareDataX getShareData() {
        return this.shareData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UserData getUserInfo() {
        return this.userInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getInviteRuleDesc() {
        return this.inviteRuleDesc;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final KolData getKolData() {
        return this.kolData;
    }

    public final YaoQingIndexData copy(InviteData inviteData, List<String> inviteLevelSetting, int inviteStepCount, Map<String, Step> inviteStepRewardSetting, String maxCoin, ShareDataX shareData, UserData userInfo, String inviteRuleDesc, KolData kolData, KolUpgradeRule kolUpgradeRule, String tutorialUrl) {
        Intrinsics.checkNotNullParameter(inviteData, "inviteData");
        Intrinsics.checkNotNullParameter(inviteLevelSetting, "inviteLevelSetting");
        Intrinsics.checkNotNullParameter(inviteStepRewardSetting, "inviteStepRewardSetting");
        Intrinsics.checkNotNullParameter(maxCoin, "maxCoin");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(inviteRuleDesc, "inviteRuleDesc");
        Intrinsics.checkNotNullParameter(kolUpgradeRule, "kolUpgradeRule");
        Intrinsics.checkNotNullParameter(tutorialUrl, "tutorialUrl");
        return new YaoQingIndexData(inviteData, inviteLevelSetting, inviteStepCount, inviteStepRewardSetting, maxCoin, shareData, userInfo, inviteRuleDesc, kolData, kolUpgradeRule, tutorialUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YaoQingIndexData)) {
            return false;
        }
        YaoQingIndexData yaoQingIndexData = (YaoQingIndexData) other;
        return Intrinsics.areEqual(this.inviteData, yaoQingIndexData.inviteData) && Intrinsics.areEqual(this.inviteLevelSetting, yaoQingIndexData.inviteLevelSetting) && this.inviteStepCount == yaoQingIndexData.inviteStepCount && Intrinsics.areEqual(this.inviteStepRewardSetting, yaoQingIndexData.inviteStepRewardSetting) && Intrinsics.areEqual(this.maxCoin, yaoQingIndexData.maxCoin) && Intrinsics.areEqual(this.shareData, yaoQingIndexData.shareData) && Intrinsics.areEqual(this.userInfo, yaoQingIndexData.userInfo) && Intrinsics.areEqual(this.inviteRuleDesc, yaoQingIndexData.inviteRuleDesc) && Intrinsics.areEqual(this.kolData, yaoQingIndexData.kolData) && Intrinsics.areEqual(this.kolUpgradeRule, yaoQingIndexData.kolUpgradeRule) && Intrinsics.areEqual(this.tutorialUrl, yaoQingIndexData.tutorialUrl);
    }

    public final InviteData getInviteData() {
        return this.inviteData;
    }

    public final List<String> getInviteLevelSetting() {
        return this.inviteLevelSetting;
    }

    public final String getInviteRuleDesc() {
        return this.inviteRuleDesc;
    }

    public final int getInviteStepCount() {
        return this.inviteStepCount;
    }

    public final Map<String, Step> getInviteStepRewardSetting() {
        return this.inviteStepRewardSetting;
    }

    public final KolData getKolData() {
        return this.kolData;
    }

    public final KolUpgradeRule getKolUpgradeRule() {
        return this.kolUpgradeRule;
    }

    public final String getMaxCoin() {
        return this.maxCoin;
    }

    public final ShareDataX getShareData() {
        return this.shareData;
    }

    public final String getTutorialUrl() {
        return this.tutorialUrl;
    }

    public final UserData getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f((this.userInfo.hashCode() + ((this.shareData.hashCode() + AbstractC3879d.f((this.inviteStepRewardSetting.hashCode() + e.a(this.inviteStepCount, AbstractC4549a.d(this.inviteLevelSetting, this.inviteData.hashCode() * 31, 31), 31)) * 31, 31, this.maxCoin)) * 31)) * 31, 31, this.inviteRuleDesc);
        KolData kolData = this.kolData;
        return this.tutorialUrl.hashCode() + ((this.kolUpgradeRule.hashCode() + ((iF + (kolData == null ? 0 : kolData.hashCode())) * 31)) * 31);
    }

    public final void setInviteData(InviteData inviteData) {
        Intrinsics.checkNotNullParameter(inviteData, "<set-?>");
        this.inviteData = inviteData;
    }

    public final void setInviteLevelSetting(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.inviteLevelSetting = list;
    }

    public final void setInviteRuleDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.inviteRuleDesc = str;
    }

    public final void setInviteStepCount(int i7) {
        this.inviteStepCount = i7;
    }

    public final void setInviteStepRewardSetting(Map<String, Step> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.inviteStepRewardSetting = map;
    }

    public final void setKolData(KolData kolData) {
        this.kolData = kolData;
    }

    public final void setKolUpgradeRule(KolUpgradeRule kolUpgradeRule) {
        Intrinsics.checkNotNullParameter(kolUpgradeRule, "<set-?>");
        this.kolUpgradeRule = kolUpgradeRule;
    }

    public final void setMaxCoin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxCoin = str;
    }

    public final void setShareData(ShareDataX shareDataX) {
        Intrinsics.checkNotNullParameter(shareDataX, "<set-?>");
        this.shareData = shareDataX;
    }

    public final void setTutorialUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tutorialUrl = str;
    }

    public final void setUserInfo(UserData userData) {
        Intrinsics.checkNotNullParameter(userData, "<set-?>");
        this.userInfo = userData;
    }

    public String toString() {
        InviteData inviteData = this.inviteData;
        List<String> list = this.inviteLevelSetting;
        int i7 = this.inviteStepCount;
        Map<String, Step> map = this.inviteStepRewardSetting;
        String str = this.maxCoin;
        ShareDataX shareDataX = this.shareData;
        UserData userData = this.userInfo;
        String str2 = this.inviteRuleDesc;
        KolData kolData = this.kolData;
        KolUpgradeRule kolUpgradeRule = this.kolUpgradeRule;
        String str3 = this.tutorialUrl;
        StringBuilder sb2 = new StringBuilder("YaoQingIndexData(inviteData=");
        sb2.append(inviteData);
        sb2.append(", inviteLevelSetting=");
        sb2.append(list);
        sb2.append(", inviteStepCount=");
        sb2.append(i7);
        sb2.append(", inviteStepRewardSetting=");
        sb2.append(map);
        sb2.append(", maxCoin=");
        sb2.append(str);
        sb2.append(", shareData=");
        sb2.append(shareDataX);
        sb2.append(", userInfo=");
        sb2.append(userData);
        sb2.append(", inviteRuleDesc=");
        sb2.append(str2);
        sb2.append(", kolData=");
        sb2.append(kolData);
        sb2.append(", kolUpgradeRule=");
        sb2.append(kolUpgradeRule);
        sb2.append(", tutorialUrl=");
        return e.i(sb2, str3, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.inviteData.writeToParcel(dest, flags);
        dest.writeStringList(this.inviteLevelSetting);
        dest.writeInt(this.inviteStepCount);
        Map<String, Step> map = this.inviteStepRewardSetting;
        dest.writeInt(map.size());
        for (Map.Entry<String, Step> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            entry.getValue().writeToParcel(dest, flags);
        }
        dest.writeString(this.maxCoin);
        this.shareData.writeToParcel(dest, flags);
        this.userInfo.writeToParcel(dest, flags);
        dest.writeString(this.inviteRuleDesc);
        KolData kolData = this.kolData;
        if (kolData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            kolData.writeToParcel(dest, flags);
        }
        this.kolUpgradeRule.writeToParcel(dest, flags);
        dest.writeString(this.tutorialUrl);
    }

    public YaoQingIndexData(InviteData inviteData, List<String> inviteLevelSetting, int i7, Map<String, Step> inviteStepRewardSetting, String maxCoin, ShareDataX shareData, UserData userInfo, String inviteRuleDesc, KolData kolData, KolUpgradeRule kolUpgradeRule, String tutorialUrl) {
        Intrinsics.checkNotNullParameter(inviteData, "inviteData");
        Intrinsics.checkNotNullParameter(inviteLevelSetting, "inviteLevelSetting");
        Intrinsics.checkNotNullParameter(inviteStepRewardSetting, "inviteStepRewardSetting");
        Intrinsics.checkNotNullParameter(maxCoin, "maxCoin");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(inviteRuleDesc, "inviteRuleDesc");
        Intrinsics.checkNotNullParameter(kolUpgradeRule, "kolUpgradeRule");
        Intrinsics.checkNotNullParameter(tutorialUrl, "tutorialUrl");
        this.inviteData = inviteData;
        this.inviteLevelSetting = inviteLevelSetting;
        this.inviteStepCount = i7;
        this.inviteStepRewardSetting = inviteStepRewardSetting;
        this.maxCoin = maxCoin;
        this.shareData = shareData;
        this.userInfo = userInfo;
        this.inviteRuleDesc = inviteRuleDesc;
        this.kolData = kolData;
        this.kolUpgradeRule = kolUpgradeRule;
        this.tutorialUrl = tutorialUrl;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ YaoQingIndexData(InviteData inviteData, List list, int i7, Map map, String str, ShareDataX shareDataX, UserData userData, String str2, KolData kolData, KolUpgradeRule kolUpgradeRule, String str3, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        Map map2;
        InviteData inviteData2 = (i9 & 1) != 0 ? new InviteData(0, 0, 3, null) : inviteData;
        List list2 = (i9 & 2) != 0 ? w.f4882a : list;
        int i10 = (i9 & 4) != 0 ? 0 : i7;
        if ((i9 & 8) != 0) {
            F.x();
            map2 = x.f4883a;
        } else {
            map2 = map;
        }
        this(inviteData2, list2, i10, map2, (i9 & 16) != 0 ? "" : str, (i9 & 32) != 0 ? new ShareDataX(null, 1, null) : shareDataX, (i9 & 64) != 0 ? new UserData(0, null, null, null, null, 0, null, 0, false, null, null, null, 0, 0, null, 0, 0, null, false, false, null, null, null, null, 0, 0, 0, 0, 0, 536870911, null) : userData, (i9 & 128) != 0 ? "" : str2, (i9 & 256) != 0 ? null : kolData, (i9 & 512) != 0 ? new KolUpgradeRule(0, 1, null) : kolUpgradeRule, (i9 & 1024) == 0 ? str3 : "");
    }
}
