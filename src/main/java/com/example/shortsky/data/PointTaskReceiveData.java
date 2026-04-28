package com.example.shortsky.data;

import Z1.a;
import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/example/shortsky/data/PointTaskReceiveData;", "", "score", "", "adInfo", "Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo;", "<init>", "(ILcom/example/shortsky/data/PointTaskReceiveData$AdInfo;)V", "getScore", "()I", "setScore", "(I)V", "getAdInfo", "()Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo;", "setAdInfo", "(Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo;)V", "toJinbiInfoData", "Lcom/example/shortsky/data/JinbiInfoData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "AdInfo", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PointTaskReceiveData {

    @InterfaceC0981b("adInfo")
    private AdInfo adInfo;

    @InterfaceC0981b("score")
    private int score;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo;", "", "coin", "", "info", "Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo$Info;", "<init>", "(ILcom/example/shortsky/data/PointTaskReceiveData$AdInfo$Info;)V", "getCoin", "()I", "setCoin", "(I)V", "getInfo", "()Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo$Info;", "setInfo", "(Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo$Info;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Info", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AdInfo {

        @InterfaceC0981b("coin")
        private int coin;

        @InterfaceC0981b("info")
        private Info info;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo$Info;", "", "popType", "", "scene", "ziXunInfo", "Lcom/example/shortsky/data/ZiXunInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/example/shortsky/data/ZiXunInfo;)V", "getPopType", "()Ljava/lang/String;", "setPopType", "(Ljava/lang/String;)V", "getScene", "setScene", "getZiXunInfo", "()Lcom/example/shortsky/data/ZiXunInfo;", "setZiXunInfo", "(Lcom/example/shortsky/data/ZiXunInfo;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Info {

            @InterfaceC0981b("pop_type")
            private String popType;

            @InterfaceC0981b("scene")
            private String scene;

            @InterfaceC0981b("zixun_obj")
            private ZiXunInfo ziXunInfo;

            public Info() {
                this(null, null, null, 7, null);
            }

            public static /* synthetic */ Info copy$default(Info info, String str, String str2, ZiXunInfo ziXunInfo, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = info.popType;
                }
                if ((i7 & 2) != 0) {
                    str2 = info.scene;
                }
                if ((i7 & 4) != 0) {
                    ziXunInfo = info.ziXunInfo;
                }
                return info.copy(str, str2, ziXunInfo);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPopType() {
                return this.popType;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getScene() {
                return this.scene;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final ZiXunInfo getZiXunInfo() {
                return this.ziXunInfo;
            }

            public final Info copy(String popType, String scene, ZiXunInfo ziXunInfo) {
                Intrinsics.checkNotNullParameter(popType, "popType");
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(ziXunInfo, "ziXunInfo");
                return new Info(popType, scene, ziXunInfo);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Info)) {
                    return false;
                }
                Info info = (Info) other;
                return Intrinsics.areEqual(this.popType, info.popType) && Intrinsics.areEqual(this.scene, info.scene) && Intrinsics.areEqual(this.ziXunInfo, info.ziXunInfo);
            }

            public final String getPopType() {
                return this.popType;
            }

            public final String getScene() {
                return this.scene;
            }

            public final ZiXunInfo getZiXunInfo() {
                return this.ziXunInfo;
            }

            public int hashCode() {
                return this.ziXunInfo.hashCode() + AbstractC3879d.f(this.popType.hashCode() * 31, 31, this.scene);
            }

            public final void setPopType(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.popType = str;
            }

            public final void setScene(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.scene = str;
            }

            public final void setZiXunInfo(ZiXunInfo ziXunInfo) {
                Intrinsics.checkNotNullParameter(ziXunInfo, "<set-?>");
                this.ziXunInfo = ziXunInfo;
            }

            public String toString() {
                String str = this.popType;
                String str2 = this.scene;
                ZiXunInfo ziXunInfo = this.ziXunInfo;
                StringBuilder sbQ = a.q("Info(popType=", str, ", scene=", str2, ", ziXunInfo=");
                sbQ.append(ziXunInfo);
                sbQ.append(")");
                return sbQ.toString();
            }

            public Info(String popType, String scene, ZiXunInfo ziXunInfo) {
                Intrinsics.checkNotNullParameter(popType, "popType");
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(ziXunInfo, "ziXunInfo");
                this.popType = popType;
                this.scene = scene;
                this.ziXunInfo = ziXunInfo;
            }

            public /* synthetic */ Info(String str, String str2, ZiXunInfo ziXunInfo, int i7, DefaultConstructorMarker defaultConstructorMarker) {
                this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? new ZiXunInfo(null, null, null, 0, 0, 0, 63, null) : ziXunInfo);
            }
        }

        public AdInfo() {
            this(0, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ AdInfo copy$default(AdInfo adInfo, int i7, Info info, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                i7 = adInfo.coin;
            }
            if ((i9 & 2) != 0) {
                info = adInfo.info;
            }
            return adInfo.copy(i7, info);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCoin() {
            return this.coin;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Info getInfo() {
            return this.info;
        }

        public final AdInfo copy(int coin, Info info) {
            Intrinsics.checkNotNullParameter(info, "info");
            return new AdInfo(coin, info);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdInfo)) {
                return false;
            }
            AdInfo adInfo = (AdInfo) other;
            return this.coin == adInfo.coin && Intrinsics.areEqual(this.info, adInfo.info);
        }

        public final int getCoin() {
            return this.coin;
        }

        public final Info getInfo() {
            return this.info;
        }

        public int hashCode() {
            return this.info.hashCode() + (Integer.hashCode(this.coin) * 31);
        }

        public final void setCoin(int i7) {
            this.coin = i7;
        }

        public final void setInfo(Info info) {
            Intrinsics.checkNotNullParameter(info, "<set-?>");
            this.info = info;
        }

        public String toString() {
            return "AdInfo(coin=" + this.coin + ", info=" + this.info + ")";
        }

        public AdInfo(int i7, Info info) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.coin = i7;
            this.info = info;
        }

        public /* synthetic */ AdInfo(int i7, Info info, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? new Info(null, null, null, 7, null) : info);
        }
    }

    public PointTaskReceiveData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PointTaskReceiveData copy$default(PointTaskReceiveData pointTaskReceiveData, int i7, AdInfo adInfo, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = pointTaskReceiveData.score;
        }
        if ((i9 & 2) != 0) {
            adInfo = pointTaskReceiveData.adInfo;
        }
        return pointTaskReceiveData.copy(i7, adInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AdInfo getAdInfo() {
        return this.adInfo;
    }

    public final PointTaskReceiveData copy(int score, AdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        return new PointTaskReceiveData(score, adInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointTaskReceiveData)) {
            return false;
        }
        PointTaskReceiveData pointTaskReceiveData = (PointTaskReceiveData) other;
        return this.score == pointTaskReceiveData.score && Intrinsics.areEqual(this.adInfo, pointTaskReceiveData.adInfo);
    }

    public final AdInfo getAdInfo() {
        return this.adInfo;
    }

    public final int getScore() {
        return this.score;
    }

    public int hashCode() {
        return this.adInfo.hashCode() + (Integer.hashCode(this.score) * 31);
    }

    public final void setAdInfo(AdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "<set-?>");
        this.adInfo = adInfo;
    }

    public final void setScore(int i7) {
        this.score = i7;
    }

    public final JinbiInfoData toJinbiInfoData() {
        return new JinbiInfoData(null, this.adInfo.getCoin() > 0 ? 2 : 0, String.valueOf(this.adInfo.getCoin()), null, String.valueOf(this.score), null, this.adInfo.getInfo().getPopType(), this.adInfo.getInfo().getZiXunInfo(), this.adInfo.getInfo().getScene(), null, 0, 1577, null);
    }

    public String toString() {
        return "PointTaskReceiveData(score=" + this.score + ", adInfo=" + this.adInfo + ")";
    }

    public PointTaskReceiveData(int i7, AdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.score = i7;
        this.adInfo = adInfo;
    }

    public /* synthetic */ PointTaskReceiveData(int i7, AdInfo adInfo, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? new AdInfo(0, null, 3, 0 == true ? 1 : 0) : adInfo);
    }
}
