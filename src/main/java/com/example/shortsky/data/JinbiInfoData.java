package com.example.shortsky.data;

import E4.C0405c;
import J9.j;
import W9.a;
import b7.InterfaceC0981b;
import com.applovin.impl.N;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.example.shortsky.common.language.e;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.model.AdType;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u0018J=\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0018J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0018J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0018J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0018J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0018J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0018J\u0012\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0018J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u0018J\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010\u0016J\u0084\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b/\u0010\u0018J\u0010\u00100\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b0\u0010\u0016J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b9\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b:\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b;\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b<\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b=\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010>\u001a\u0004\b?\u0010)R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00105\u001a\u0004\b@\u0010\u0018\"\u0004\bA\u0010BR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00105\u001a\u0004\bC\u0010\u0018\"\u0004\bD\u0010BR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00107\u001a\u0004\bE\u0010\u0016\"\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/example/shortsky/data/JinbiInfoData;", "", "", "fanbeiMima", "", "fanbeiX", "jinbi", "jinbiYue", "jifen", "activeScore", "tanchuang", "Lcom/example/shortsky/data/ZiXunInfo;", "ziXunInfo", "scene", "seasonReward", "vipDays", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/shortsky/data/ZiXunInfo;Ljava/lang/String;Ljava/lang/String;I)V", "Lcom/example/shortsky/model/AdType;", "tcType", "()Lcom/example/shortsky/model/AdType;", "getBtnIcon", "()I", "getBtnText", "()Ljava/lang/String;", "getTips", "T", "Lkotlin/Function0;", "onAd", "onInfo", "onDefault", TextureRenderKeys.KEY_IS_CALLBACK, "(LW9/a;LW9/a;LW9/a;)Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lcom/example/shortsky/data/ZiXunInfo;", "component9", "component10", "component11", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/shortsky/data/ZiXunInfo;Ljava/lang/String;Ljava/lang/String;I)Lcom/example/shortsky/data/JinbiInfoData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFanbeiMima", "I", "getFanbeiX", "getJinbi", "getJinbiYue", "getJifen", "getActiveScore", "getTanchuang", "Lcom/example/shortsky/data/ZiXunInfo;", "getZiXunInfo", "getScene", "setScene", "(Ljava/lang/String;)V", "getSeasonReward", "setSeasonReward", "getVipDays", "setVipDays", "(I)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class JinbiInfoData {

    @InterfaceC0981b("active_score")
    private final String activeScore;

    @InterfaceC0981b("fanbei_mima")
    private final String fanbeiMima;

    @InterfaceC0981b("fanbei_x")
    private final int fanbeiX;

    @InterfaceC0981b("jifen")
    private final String jifen;

    @InterfaceC0981b("jinbi")
    private final String jinbi;

    @InterfaceC0981b("jinbi_yue")
    private final String jinbiYue;
    private String scene;
    private String seasonReward;

    @InterfaceC0981b("tanchuang")
    private final String tanchuang;
    private int vipDays;

    @InterfaceC0981b("zixun_obj")
    private final ZiXunInfo ziXunInfo;

    public JinbiInfoData() {
        this(null, 0, null, null, null, null, null, null, null, null, 0, 2047, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getBtnIcon$lambda$2() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getBtnText$lambda$3(JinbiInfoData this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return e.c("button_task_firefy", new j(MetricsSQLiteCacheKt.METRICS_PARAMS, this$0.jinbi));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getBtnText$lambda$4(JinbiInfoData this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return e.c("button_task_firefy", new j(MetricsSQLiteCacheKt.METRICS_PARAMS, this$0.jinbi));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getBtnText$lambda$5() {
        return e.a("ok");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getTips$lambda$6() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getTips$lambda$7() {
        return e.a("pop_firefy_tips");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getTips$lambda$8() {
        return null;
    }

    public final <T> T callback(a onAd, a onInfo, a onDefault) {
        Intrinsics.checkNotNullParameter(onAd, "onAd");
        Intrinsics.checkNotNullParameter(onInfo, "onInfo");
        Intrinsics.checkNotNullParameter(onDefault, "onDefault");
        return this.fanbeiX > 0 ? tcType() == AdType.DOUBLE ? (T) onAd.invoke() : (T) onInfo.invoke() : (T) onDefault.invoke();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFanbeiMima() {
        return this.fanbeiMima;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSeasonReward() {
        return this.seasonReward;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getVipDays() {
        return this.vipDays;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFanbeiX() {
        return this.fanbeiX;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJinbi() {
        return this.jinbi;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getJinbiYue() {
        return this.jinbiYue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getJifen() {
        return this.jifen;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getActiveScore() {
        return this.activeScore;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTanchuang() {
        return this.tanchuang;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ZiXunInfo getZiXunInfo() {
        return this.ziXunInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getScene() {
        return this.scene;
    }

    public final JinbiInfoData copy(String fanbeiMima, int fanbeiX, String jinbi, String jinbiYue, String jifen, String activeScore, String tanchuang, ZiXunInfo ziXunInfo, String scene, String seasonReward, int vipDays) {
        Intrinsics.checkNotNullParameter(fanbeiMima, "fanbeiMima");
        Intrinsics.checkNotNullParameter(jinbi, "jinbi");
        Intrinsics.checkNotNullParameter(jinbiYue, "jinbiYue");
        Intrinsics.checkNotNullParameter(tanchuang, "tanchuang");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(seasonReward, "seasonReward");
        return new JinbiInfoData(fanbeiMima, fanbeiX, jinbi, jinbiYue, jifen, activeScore, tanchuang, ziXunInfo, scene, seasonReward, vipDays);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JinbiInfoData)) {
            return false;
        }
        JinbiInfoData jinbiInfoData = (JinbiInfoData) other;
        return Intrinsics.areEqual(this.fanbeiMima, jinbiInfoData.fanbeiMima) && this.fanbeiX == jinbiInfoData.fanbeiX && Intrinsics.areEqual(this.jinbi, jinbiInfoData.jinbi) && Intrinsics.areEqual(this.jinbiYue, jinbiInfoData.jinbiYue) && Intrinsics.areEqual(this.jifen, jinbiInfoData.jifen) && Intrinsics.areEqual(this.activeScore, jinbiInfoData.activeScore) && Intrinsics.areEqual(this.tanchuang, jinbiInfoData.tanchuang) && Intrinsics.areEqual(this.ziXunInfo, jinbiInfoData.ziXunInfo) && Intrinsics.areEqual(this.scene, jinbiInfoData.scene) && Intrinsics.areEqual(this.seasonReward, jinbiInfoData.seasonReward) && this.vipDays == jinbiInfoData.vipDays;
    }

    public final String getActiveScore() {
        return this.activeScore;
    }

    public final int getBtnIcon() {
        return ((Number) callback(new C0405c(9), new C0405c(10), new C0405c(11))).intValue();
    }

    public final String getBtnText() {
        final int i7 = 0;
        final int i9 = 1;
        return (String) callback(new a(this) { // from class: a4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ JinbiInfoData f9103b;

            {
                this.f9103b = this;
            }

            @Override // W9.a
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        return JinbiInfoData.getBtnText$lambda$3(this.f9103b);
                    default:
                        return JinbiInfoData.getBtnText$lambda$4(this.f9103b);
                }
            }
        }, new a(this) { // from class: a4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ JinbiInfoData f9103b;

            {
                this.f9103b = this;
            }

            @Override // W9.a
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        return JinbiInfoData.getBtnText$lambda$3(this.f9103b);
                    default:
                        return JinbiInfoData.getBtnText$lambda$4(this.f9103b);
                }
            }
        }, new C0405c(12));
    }

    public final String getFanbeiMima() {
        return this.fanbeiMima;
    }

    public final int getFanbeiX() {
        return this.fanbeiX;
    }

    public final String getJifen() {
        return this.jifen;
    }

    public final String getJinbi() {
        return this.jinbi;
    }

    public final String getJinbiYue() {
        return this.jinbiYue;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getSeasonReward() {
        return this.seasonReward;
    }

    public final String getTanchuang() {
        return this.tanchuang;
    }

    public final String getTips() {
        return (String) callback(new C0405c(13), new C0405c(14), new C0405c(15));
    }

    public final int getVipDays() {
        return this.vipDays;
    }

    public final ZiXunInfo getZiXunInfo() {
        return this.ziXunInfo;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f(AbstractC3879d.f(com.mbridge.msdk.video.bt.component.e.a(this.fanbeiX, this.fanbeiMima.hashCode() * 31, 31), 31, this.jinbi), 31, this.jinbiYue);
        String str = this.jifen;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.activeScore;
        int iF2 = AbstractC3879d.f((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.tanchuang);
        ZiXunInfo ziXunInfo = this.ziXunInfo;
        return Integer.hashCode(this.vipDays) + AbstractC3879d.f(AbstractC3879d.f((iF2 + (ziXunInfo != null ? ziXunInfo.hashCode() : 0)) * 31, 31, this.scene), 31, this.seasonReward);
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public final void setSeasonReward(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.seasonReward = str;
    }

    public final void setVipDays(int i7) {
        this.vipDays = i7;
    }

    public final AdType tcType() {
        return AdType.INSTANCE.fromString(this.tanchuang);
    }

    public String toString() {
        String str = this.fanbeiMima;
        int i7 = this.fanbeiX;
        String str2 = this.jinbi;
        String str3 = this.jinbiYue;
        String str4 = this.jifen;
        String str5 = this.activeScore;
        String str6 = this.tanchuang;
        ZiXunInfo ziXunInfo = this.ziXunInfo;
        String str7 = this.scene;
        String str8 = this.seasonReward;
        int i9 = this.vipDays;
        StringBuilder sbO = N.o(i7, "JinbiInfoData(fanbeiMima=", str, ", fanbeiX=", ", jinbi=");
        AbstractC3879d.w(sbO, str2, ", jinbiYue=", str3, ", jifen=");
        AbstractC3879d.w(sbO, str4, ", activeScore=", str5, ", tanchuang=");
        sbO.append(str6);
        sbO.append(", ziXunInfo=");
        sbO.append(ziXunInfo);
        sbO.append(", scene=");
        AbstractC3879d.w(sbO, str7, ", seasonReward=", str8, ", vipDays=");
        return AbstractC3879d.p(sbO, i9, ")");
    }

    public JinbiInfoData(String fanbeiMima, int i7, String jinbi, String jinbiYue, String str, String str2, String tanchuang, ZiXunInfo ziXunInfo, String scene, String seasonReward, int i9) {
        Intrinsics.checkNotNullParameter(fanbeiMima, "fanbeiMima");
        Intrinsics.checkNotNullParameter(jinbi, "jinbi");
        Intrinsics.checkNotNullParameter(jinbiYue, "jinbiYue");
        Intrinsics.checkNotNullParameter(tanchuang, "tanchuang");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(seasonReward, "seasonReward");
        this.fanbeiMima = fanbeiMima;
        this.fanbeiX = i7;
        this.jinbi = jinbi;
        this.jinbiYue = jinbiYue;
        this.jifen = str;
        this.activeScore = str2;
        this.tanchuang = tanchuang;
        this.ziXunInfo = ziXunInfo;
        this.scene = scene;
        this.seasonReward = seasonReward;
        this.vipDays = i9;
    }

    public /* synthetic */ JinbiInfoData(String str, int i7, String str2, String str3, String str4, String str5, String str6, ZiXunInfo ziXunInfo, String str7, String str8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0 : i7, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? "" : str6, (i10 & 128) == 0 ? ziXunInfo : null, (i10 & 256) != 0 ? "" : str7, (i10 & 512) == 0 ? str8 : "", (i10 & 1024) == 0 ? i9 : 0);
    }
}
