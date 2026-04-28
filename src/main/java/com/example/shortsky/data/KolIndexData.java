package com.example.shortsky.data;

import K9.F;
import K9.w;
import K9.x;
import b7.InterfaceC0981b;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.example.shortsky.model.InviteKolSubsidiesModel;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.video.bt.component.e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004@ABCBo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0015\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u00107\u001a\u00020\u0011HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003Jq\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R*\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018¨\u0006D"}, d2 = {"Lcom/example/shortsky/data/KolIndexData;", "", "maxCoin", "", "inviteData", "Lcom/example/shortsky/data/KolIndexData$InviteData;", "subsidyInviteData", "Lcom/example/shortsky/data/KolIndexData$SubsidyInviteData;", "subsidyConfig", "", "Lcom/example/shortsky/data/KolIndexData$KolStep;", "contactList", "Lcom/example/shortsky/data/Contact;", "inviteStepRewardSetting", "", "Lcom/example/shortsky/data/Step;", "kolUpgradeRule", "Lcom/example/shortsky/data/KolUpgradeRule;", "tutorialUrl", "<init>", "(Ljava/lang/String;Lcom/example/shortsky/data/KolIndexData$InviteData;Lcom/example/shortsky/data/KolIndexData$SubsidyInviteData;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/example/shortsky/data/KolUpgradeRule;Ljava/lang/String;)V", "getMaxCoin", "()Ljava/lang/String;", "setMaxCoin", "(Ljava/lang/String;)V", "getInviteData", "()Lcom/example/shortsky/data/KolIndexData$InviteData;", "setInviteData", "(Lcom/example/shortsky/data/KolIndexData$InviteData;)V", "getSubsidyInviteData", "()Lcom/example/shortsky/data/KolIndexData$SubsidyInviteData;", "setSubsidyInviteData", "(Lcom/example/shortsky/data/KolIndexData$SubsidyInviteData;)V", "getSubsidyConfig", "()Ljava/util/List;", "setSubsidyConfig", "(Ljava/util/List;)V", "getContactList", "setContactList", "getInviteStepRewardSetting", "()Ljava/util/Map;", "setInviteStepRewardSetting", "(Ljava/util/Map;)V", "getKolUpgradeRule", "()Lcom/example/shortsky/data/KolUpgradeRule;", "setKolUpgradeRule", "(Lcom/example/shortsky/data/KolUpgradeRule;)V", "getTutorialUrl", "setTutorialUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "InviteData", "SubsidyInviteData", "SubsidyConfig", "KolStep", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class KolIndexData {

    @InterfaceC0981b("contact_list")
    private List<Contact> contactList;

    @InterfaceC0981b("invite_data")
    private InviteData inviteData;

    @InterfaceC0981b("invite_step_reward_setting")
    private Map<String, Step> inviteStepRewardSetting;

    @InterfaceC0981b("kol_upgrade_rule")
    private KolUpgradeRule kolUpgradeRule;

    @InterfaceC0981b("max_coin")
    private String maxCoin;

    @InterfaceC0981b("subsidy_config")
    private List<KolStep> subsidyConfig;

    @InterfaceC0981b("subsidy_invite_data")
    private SubsidyInviteData subsidyInviteData;

    @InterfaceC0981b("tutorial_url")
    private String tutorialUrl;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/data/KolIndexData$InviteData;", "", MetricsSQLiteCacheKt.METRICS_COUNT, "", "coin", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCount", "()Ljava/lang/String;", "setCount", "(Ljava/lang/String;)V", "getCoin", "setCoin", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InviteData {

        @InterfaceC0981b("coin")
        private String coin;

        @InterfaceC0981b(MetricsSQLiteCacheKt.METRICS_COUNT)
        private String count;

        public InviteData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ InviteData copy$default(InviteData inviteData, String str, String str2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = inviteData.count;
            }
            if ((i7 & 2) != 0) {
                str2 = inviteData.coin;
            }
            return inviteData.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCoin() {
            return this.coin;
        }

        public final InviteData copy(String count, String coin) {
            Intrinsics.checkNotNullParameter(count, "count");
            Intrinsics.checkNotNullParameter(coin, "coin");
            return new InviteData(count, coin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InviteData)) {
                return false;
            }
            InviteData inviteData = (InviteData) other;
            return Intrinsics.areEqual(this.count, inviteData.count) && Intrinsics.areEqual(this.coin, inviteData.coin);
        }

        public final String getCoin() {
            return this.coin;
        }

        public final String getCount() {
            return this.count;
        }

        public int hashCode() {
            return this.coin.hashCode() + (this.count.hashCode() * 31);
        }

        public final void setCoin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.coin = str;
        }

        public final void setCount(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.count = str;
        }

        public String toString() {
            return AbstractC4549a.i("InviteData(count=", this.count, ", coin=", this.coin, ")");
        }

        public InviteData(String count, String coin) {
            Intrinsics.checkNotNullParameter(count, "count");
            Intrinsics.checkNotNullParameter(coin, "coin");
            this.count = count;
            this.coin = coin;
        }

        public /* synthetic */ InviteData(String str, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010%\u001a\u00020&J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003JY\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u00100\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001e\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u00064"}, d2 = {"Lcom/example/shortsky/data/KolIndexData$KolStep;", "", "id", "", AppLovinEventTypes.USER_COMPLETED_LEVEL, "totalCoin", "", "extractCoin", "coin", "money", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "needCount", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V", "getId", "()I", "setId", "(I)V", "getLevel", "setLevel", "getTotalCoin", "()Ljava/lang/String;", "setTotalCoin", "(Ljava/lang/String;)V", "getExtractCoin", "setExtractCoin", "getCoin", "setCoin", "getMoney", "setMoney", "getActive", "()Z", "setActive", "(Z)V", "getNeedCount", "setNeedCount", "toInviteKolSubsidiesModel", "Lcom/example/shortsky/model/InviteKolSubsidiesModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class KolStep {

        @InterfaceC0981b(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
        private boolean active;

        @InterfaceC0981b("coin_fmt")
        private String coin;

        @InterfaceC0981b("extract_coin")
        private String extractCoin;

        @InterfaceC0981b("id")
        private int id;

        @InterfaceC0981b(AppLovinEventTypes.USER_COMPLETED_LEVEL)
        private int level;

        @InterfaceC0981b("money")
        private String money;

        @InterfaceC0981b("need_count")
        private int needCount;

        @InterfaceC0981b("total_coin")
        private String totalCoin;

        public KolStep() {
            this(0, 0, null, null, null, null, false, 0, 255, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTotalCoin() {
            return this.totalCoin;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getExtractCoin() {
            return this.extractCoin;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCoin() {
            return this.coin;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMoney() {
            return this.money;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getNeedCount() {
            return this.needCount;
        }

        public final KolStep copy(int id, int level, String totalCoin, String extractCoin, String coin, String money, boolean active, int needCount) {
            Intrinsics.checkNotNullParameter(totalCoin, "totalCoin");
            Intrinsics.checkNotNullParameter(extractCoin, "extractCoin");
            Intrinsics.checkNotNullParameter(coin, "coin");
            Intrinsics.checkNotNullParameter(money, "money");
            return new KolStep(id, level, totalCoin, extractCoin, coin, money, active, needCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KolStep)) {
                return false;
            }
            KolStep kolStep = (KolStep) other;
            return this.id == kolStep.id && this.level == kolStep.level && Intrinsics.areEqual(this.totalCoin, kolStep.totalCoin) && Intrinsics.areEqual(this.extractCoin, kolStep.extractCoin) && Intrinsics.areEqual(this.coin, kolStep.coin) && Intrinsics.areEqual(this.money, kolStep.money) && this.active == kolStep.active && this.needCount == kolStep.needCount;
        }

        public final boolean getActive() {
            return this.active;
        }

        public final String getCoin() {
            return this.coin;
        }

        public final String getExtractCoin() {
            return this.extractCoin;
        }

        public final int getId() {
            return this.id;
        }

        public final int getLevel() {
            return this.level;
        }

        public final String getMoney() {
            return this.money;
        }

        public final int getNeedCount() {
            return this.needCount;
        }

        public final String getTotalCoin() {
            return this.totalCoin;
        }

        public int hashCode() {
            return Integer.hashCode(this.needCount) + e.b(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(e.a(this.level, Integer.hashCode(this.id) * 31, 31), 31, this.totalCoin), 31, this.extractCoin), 31, this.coin), 31, this.money), 31, this.active);
        }

        public final void setActive(boolean z3) {
            this.active = z3;
        }

        public final void setCoin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.coin = str;
        }

        public final void setExtractCoin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.extractCoin = str;
        }

        public final void setId(int i7) {
            this.id = i7;
        }

        public final void setLevel(int i7) {
            this.level = i7;
        }

        public final void setMoney(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.money = str;
        }

        public final void setNeedCount(int i7) {
            this.needCount = i7;
        }

        public final void setTotalCoin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.totalCoin = str;
        }

        public final InviteKolSubsidiesModel toInviteKolSubsidiesModel() {
            int i7 = this.level;
            String str = this.totalCoin;
            String str2 = this.extractCoin;
            String str3 = this.coin;
            return new InviteKolSubsidiesModel(i7, str, str2, str3, this.money, this.needCount, this.active, (Intrinsics.areEqual(str3, "0") || !this.active) ? "" : com.example.shortsky.common.language.e.a("reward_task_invite_extract"));
        }

        public String toString() {
            int i7 = this.id;
            int i9 = this.level;
            String str = this.totalCoin;
            String str2 = this.extractCoin;
            String str3 = this.coin;
            String str4 = this.money;
            boolean z3 = this.active;
            int i10 = this.needCount;
            StringBuilder sbS = AbstractC3879d.s("KolStep(id=", i7, ", level=", i9, ", totalCoin=");
            AbstractC3879d.w(sbS, str, ", extractCoin=", str2, ", coin=");
            AbstractC3879d.w(sbS, str3, ", money=", str4, ", active=");
            sbS.append(z3);
            sbS.append(", needCount=");
            sbS.append(i10);
            sbS.append(")");
            return sbS.toString();
        }

        public KolStep(int i7, int i9, String totalCoin, String extractCoin, String coin, String money, boolean z3, int i10) {
            Intrinsics.checkNotNullParameter(totalCoin, "totalCoin");
            Intrinsics.checkNotNullParameter(extractCoin, "extractCoin");
            Intrinsics.checkNotNullParameter(coin, "coin");
            Intrinsics.checkNotNullParameter(money, "money");
            this.id = i7;
            this.level = i9;
            this.totalCoin = totalCoin;
            this.extractCoin = extractCoin;
            this.coin = coin;
            this.money = money;
            this.active = z3;
            this.needCount = i10;
        }

        public /* synthetic */ KolStep(int i7, int i9, String str, String str2, String str3, String str4, boolean z3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? 0 : i9, (i11 & 4) != 0 ? "" : str, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? "" : str3, (i11 & 32) == 0 ? str4 : "", (i11 & 64) != 0 ? false : z3, (i11 & 128) == 0 ? i10 : 0);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/example/shortsky/data/KolIndexData$SubsidyConfig;", "", "step1", "Lcom/example/shortsky/data/KolIndexData$KolStep;", "step2", "step3", "<init>", "(Lcom/example/shortsky/data/KolIndexData$KolStep;Lcom/example/shortsky/data/KolIndexData$KolStep;Lcom/example/shortsky/data/KolIndexData$KolStep;)V", "getStep1", "()Lcom/example/shortsky/data/KolIndexData$KolStep;", "setStep1", "(Lcom/example/shortsky/data/KolIndexData$KolStep;)V", "getStep2", "setStep2", "getStep3", "setStep3", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SubsidyConfig {

        @InterfaceC0981b("step1")
        private KolStep step1;

        @InterfaceC0981b("step2")
        private KolStep step2;

        @InterfaceC0981b("step3")
        private KolStep step3;

        public SubsidyConfig() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ SubsidyConfig copy$default(SubsidyConfig subsidyConfig, KolStep kolStep, KolStep kolStep2, KolStep kolStep3, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                kolStep = subsidyConfig.step1;
            }
            if ((i7 & 2) != 0) {
                kolStep2 = subsidyConfig.step2;
            }
            if ((i7 & 4) != 0) {
                kolStep3 = subsidyConfig.step3;
            }
            return subsidyConfig.copy(kolStep, kolStep2, kolStep3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final KolStep getStep1() {
            return this.step1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final KolStep getStep2() {
            return this.step2;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final KolStep getStep3() {
            return this.step3;
        }

        public final SubsidyConfig copy(KolStep step1, KolStep step2, KolStep step3) {
            Intrinsics.checkNotNullParameter(step1, "step1");
            Intrinsics.checkNotNullParameter(step2, "step2");
            Intrinsics.checkNotNullParameter(step3, "step3");
            return new SubsidyConfig(step1, step2, step3);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubsidyConfig)) {
                return false;
            }
            SubsidyConfig subsidyConfig = (SubsidyConfig) other;
            return Intrinsics.areEqual(this.step1, subsidyConfig.step1) && Intrinsics.areEqual(this.step2, subsidyConfig.step2) && Intrinsics.areEqual(this.step3, subsidyConfig.step3);
        }

        public final KolStep getStep1() {
            return this.step1;
        }

        public final KolStep getStep2() {
            return this.step2;
        }

        public final KolStep getStep3() {
            return this.step3;
        }

        public int hashCode() {
            return this.step3.hashCode() + ((this.step2.hashCode() + (this.step1.hashCode() * 31)) * 31);
        }

        public final void setStep1(KolStep kolStep) {
            Intrinsics.checkNotNullParameter(kolStep, "<set-?>");
            this.step1 = kolStep;
        }

        public final void setStep2(KolStep kolStep) {
            Intrinsics.checkNotNullParameter(kolStep, "<set-?>");
            this.step2 = kolStep;
        }

        public final void setStep3(KolStep kolStep) {
            Intrinsics.checkNotNullParameter(kolStep, "<set-?>");
            this.step3 = kolStep;
        }

        public String toString() {
            return "SubsidyConfig(step1=" + this.step1 + ", step2=" + this.step2 + ", step3=" + this.step3 + ")";
        }

        public SubsidyConfig(KolStep step1, KolStep step2, KolStep step3) {
            Intrinsics.checkNotNullParameter(step1, "step1");
            Intrinsics.checkNotNullParameter(step2, "step2");
            Intrinsics.checkNotNullParameter(step3, "step3");
            this.step1 = step1;
            this.step2 = step2;
            this.step3 = step3;
        }

        public /* synthetic */ SubsidyConfig(KolStep kolStep, KolStep kolStep2, KolStep kolStep3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            KolStep kolStep4;
            KolStep kolStep5;
            KolStep kolStep6;
            if ((i7 & 1) != 0) {
                kolStep4 = new KolStep(0, 0, null, null, null, null, false, 0, 255, null);
            } else {
                kolStep4 = kolStep;
            }
            if ((i7 & 2) != 0) {
                kolStep5 = new KolStep(0, 0, null, null, null, null, false, 0, 255, null);
            } else {
                kolStep5 = kolStep2;
            }
            if ((i7 & 4) != 0) {
                kolStep6 = new KolStep(0, 0, null, null, null, null, false, 0, 255, null);
            } else {
                kolStep6 = kolStep3;
            }
            this(kolStep4, kolStep5, kolStep6);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/data/KolIndexData$SubsidyInviteData;", "", "totalCount", "", "activeCount", "<init>", "(II)V", "getTotalCount", "()I", "setTotalCount", "(I)V", "getActiveCount", "setActiveCount", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SubsidyInviteData {

        @InterfaceC0981b("active_count")
        private int activeCount;

        @InterfaceC0981b("total_count")
        private int totalCount;

        /* JADX WARN: Illegal instructions before constructor call */
        public SubsidyInviteData() {
            int i7 = 0;
            this(i7, i7, 3, null);
        }

        public static /* synthetic */ SubsidyInviteData copy$default(SubsidyInviteData subsidyInviteData, int i7, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i7 = subsidyInviteData.totalCount;
            }
            if ((i10 & 2) != 0) {
                i9 = subsidyInviteData.activeCount;
            }
            return subsidyInviteData.copy(i7, i9);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTotalCount() {
            return this.totalCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getActiveCount() {
            return this.activeCount;
        }

        public final SubsidyInviteData copy(int totalCount, int activeCount) {
            return new SubsidyInviteData(totalCount, activeCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubsidyInviteData)) {
                return false;
            }
            SubsidyInviteData subsidyInviteData = (SubsidyInviteData) other;
            return this.totalCount == subsidyInviteData.totalCount && this.activeCount == subsidyInviteData.activeCount;
        }

        public final int getActiveCount() {
            return this.activeCount;
        }

        public final int getTotalCount() {
            return this.totalCount;
        }

        public int hashCode() {
            return Integer.hashCode(this.activeCount) + (Integer.hashCode(this.totalCount) * 31);
        }

        public final void setActiveCount(int i7) {
            this.activeCount = i7;
        }

        public final void setTotalCount(int i7) {
            this.totalCount = i7;
        }

        public String toString() {
            return AbstractC4549a.f("SubsidyInviteData(totalCount=", this.totalCount, ", activeCount=", this.activeCount, ")");
        }

        public SubsidyInviteData(int i7, int i9) {
            this.totalCount = i7;
            this.activeCount = i9;
        }

        public /* synthetic */ SubsidyInviteData(int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? 0 : i9);
        }
    }

    public KolIndexData() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMaxCoin() {
        return this.maxCoin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InviteData getInviteData() {
        return this.inviteData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SubsidyInviteData getSubsidyInviteData() {
        return this.subsidyInviteData;
    }

    public final List<KolStep> component4() {
        return this.subsidyConfig;
    }

    public final List<Contact> component5() {
        return this.contactList;
    }

    public final Map<String, Step> component6() {
        return this.inviteStepRewardSetting;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final KolUpgradeRule getKolUpgradeRule() {
        return this.kolUpgradeRule;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTutorialUrl() {
        return this.tutorialUrl;
    }

    public final KolIndexData copy(String maxCoin, InviteData inviteData, SubsidyInviteData subsidyInviteData, List<KolStep> subsidyConfig, List<Contact> contactList, Map<String, Step> inviteStepRewardSetting, KolUpgradeRule kolUpgradeRule, String tutorialUrl) {
        Intrinsics.checkNotNullParameter(maxCoin, "maxCoin");
        Intrinsics.checkNotNullParameter(inviteData, "inviteData");
        Intrinsics.checkNotNullParameter(subsidyInviteData, "subsidyInviteData");
        Intrinsics.checkNotNullParameter(subsidyConfig, "subsidyConfig");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(inviteStepRewardSetting, "inviteStepRewardSetting");
        Intrinsics.checkNotNullParameter(kolUpgradeRule, "kolUpgradeRule");
        Intrinsics.checkNotNullParameter(tutorialUrl, "tutorialUrl");
        return new KolIndexData(maxCoin, inviteData, subsidyInviteData, subsidyConfig, contactList, inviteStepRewardSetting, kolUpgradeRule, tutorialUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KolIndexData)) {
            return false;
        }
        KolIndexData kolIndexData = (KolIndexData) other;
        return Intrinsics.areEqual(this.maxCoin, kolIndexData.maxCoin) && Intrinsics.areEqual(this.inviteData, kolIndexData.inviteData) && Intrinsics.areEqual(this.subsidyInviteData, kolIndexData.subsidyInviteData) && Intrinsics.areEqual(this.subsidyConfig, kolIndexData.subsidyConfig) && Intrinsics.areEqual(this.contactList, kolIndexData.contactList) && Intrinsics.areEqual(this.inviteStepRewardSetting, kolIndexData.inviteStepRewardSetting) && Intrinsics.areEqual(this.kolUpgradeRule, kolIndexData.kolUpgradeRule) && Intrinsics.areEqual(this.tutorialUrl, kolIndexData.tutorialUrl);
    }

    public final List<Contact> getContactList() {
        return this.contactList;
    }

    public final InviteData getInviteData() {
        return this.inviteData;
    }

    public final Map<String, Step> getInviteStepRewardSetting() {
        return this.inviteStepRewardSetting;
    }

    public final KolUpgradeRule getKolUpgradeRule() {
        return this.kolUpgradeRule;
    }

    public final String getMaxCoin() {
        return this.maxCoin;
    }

    public final List<KolStep> getSubsidyConfig() {
        return this.subsidyConfig;
    }

    public final SubsidyInviteData getSubsidyInviteData() {
        return this.subsidyInviteData;
    }

    public final String getTutorialUrl() {
        return this.tutorialUrl;
    }

    public int hashCode() {
        return this.tutorialUrl.hashCode() + ((this.kolUpgradeRule.hashCode() + ((this.inviteStepRewardSetting.hashCode() + AbstractC4549a.d(this.contactList, AbstractC4549a.d(this.subsidyConfig, (this.subsidyInviteData.hashCode() + ((this.inviteData.hashCode() + (this.maxCoin.hashCode() * 31)) * 31)) * 31, 31), 31)) * 31)) * 31);
    }

    public final void setContactList(List<Contact> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contactList = list;
    }

    public final void setInviteData(InviteData inviteData) {
        Intrinsics.checkNotNullParameter(inviteData, "<set-?>");
        this.inviteData = inviteData;
    }

    public final void setInviteStepRewardSetting(Map<String, Step> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.inviteStepRewardSetting = map;
    }

    public final void setKolUpgradeRule(KolUpgradeRule kolUpgradeRule) {
        Intrinsics.checkNotNullParameter(kolUpgradeRule, "<set-?>");
        this.kolUpgradeRule = kolUpgradeRule;
    }

    public final void setMaxCoin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxCoin = str;
    }

    public final void setSubsidyConfig(List<KolStep> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.subsidyConfig = list;
    }

    public final void setSubsidyInviteData(SubsidyInviteData subsidyInviteData) {
        Intrinsics.checkNotNullParameter(subsidyInviteData, "<set-?>");
        this.subsidyInviteData = subsidyInviteData;
    }

    public final void setTutorialUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tutorialUrl = str;
    }

    public String toString() {
        return "KolIndexData(maxCoin=" + this.maxCoin + ", inviteData=" + this.inviteData + ", subsidyInviteData=" + this.subsidyInviteData + ", subsidyConfig=" + this.subsidyConfig + ", contactList=" + this.contactList + ", inviteStepRewardSetting=" + this.inviteStepRewardSetting + ", kolUpgradeRule=" + this.kolUpgradeRule + ", tutorialUrl=" + this.tutorialUrl + ")";
    }

    public KolIndexData(String maxCoin, InviteData inviteData, SubsidyInviteData subsidyInviteData, List<KolStep> subsidyConfig, List<Contact> contactList, Map<String, Step> inviteStepRewardSetting, KolUpgradeRule kolUpgradeRule, String tutorialUrl) {
        Intrinsics.checkNotNullParameter(maxCoin, "maxCoin");
        Intrinsics.checkNotNullParameter(inviteData, "inviteData");
        Intrinsics.checkNotNullParameter(subsidyInviteData, "subsidyInviteData");
        Intrinsics.checkNotNullParameter(subsidyConfig, "subsidyConfig");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(inviteStepRewardSetting, "inviteStepRewardSetting");
        Intrinsics.checkNotNullParameter(kolUpgradeRule, "kolUpgradeRule");
        Intrinsics.checkNotNullParameter(tutorialUrl, "tutorialUrl");
        this.maxCoin = maxCoin;
        this.inviteData = inviteData;
        this.subsidyInviteData = subsidyInviteData;
        this.subsidyConfig = subsidyConfig;
        this.contactList = contactList;
        this.inviteStepRewardSetting = inviteStepRewardSetting;
        this.kolUpgradeRule = kolUpgradeRule;
        this.tutorialUrl = tutorialUrl;
    }

    public /* synthetic */ KolIndexData(String str, InviteData inviteData, SubsidyInviteData subsidyInviteData, List list, List list2, Map map, KolUpgradeRule kolUpgradeRule, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        InviteData inviteData2;
        SubsidyInviteData subsidyInviteData2;
        Map map2;
        String str3 = (i7 & 1) != 0 ? "" : str;
        int i9 = 3;
        String str4 = null;
        byte b8 = 0;
        byte b10 = 0;
        byte b11 = 0;
        if ((i7 & 2) != 0) {
            inviteData2 = new InviteData(str4, b11 == true ? 1 : 0, i9, b10 == true ? 1 : 0);
        } else {
            inviteData2 = inviteData;
        }
        int i10 = 0;
        if ((i7 & 4) != 0) {
            subsidyInviteData2 = new SubsidyInviteData(i10, i10, i9, b8 == true ? 1 : 0);
        } else {
            subsidyInviteData2 = subsidyInviteData;
        }
        int i11 = i7 & 8;
        List list3 = w.f4882a;
        List list4 = i11 != 0 ? list3 : list;
        list3 = (i7 & 16) == 0 ? list2 : list3;
        if ((i7 & 32) != 0) {
            F.x();
            map2 = x.f4883a;
        } else {
            map2 = map;
        }
        this(str3, inviteData2, subsidyInviteData2, list4, list3, map2, (i7 & 64) != 0 ? new KolUpgradeRule(0, 1, null) : kolUpgradeRule, (i7 & 128) == 0 ? str2 : "");
    }
}
