package com.example.shortsky.model;

import K9.F;
import K9.w;
import K9.x;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+BK\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000bHÆ\u0003JM\u0010%\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\tHÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Lcom/example/shortsky/model/TurntableData;", "", "boxConfigList", "", "Lcom/example/shortsky/model/TurntableData$BoxConfig;", "dayCount", "", "leftCount", "todayTurntableCount", "", "lan", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "getBoxConfigList", "()Ljava/util/List;", "setBoxConfigList", "(Ljava/util/List;)V", "getDayCount", "()Ljava/lang/String;", "setDayCount", "(Ljava/lang/String;)V", "getLeftCount", "setLeftCount", "getTodayTurntableCount", "()I", "setTodayTurntableCount", "(I)V", "getLan", "()Ljava/util/Map;", "setLan", "(Ljava/util/Map;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "BoxConfig", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TurntableData {

    @InterfaceC0981b("box_config_list")
    private List<BoxConfig> boxConfigList;

    @InterfaceC0981b("day_count")
    private String dayCount;
    private Map<String, String> lan;

    @InterfaceC0981b("left_count")
    private String leftCount;

    @InterfaceC0981b("today_turntable_count")
    private int todayTurntableCount;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/example/shortsky/model/TurntableData$BoxConfig;", "", "coin", "", "number", "", NotificationCompat.CATEGORY_STATUS, "<init>", "(ILjava/lang/String;I)V", "getCoin", "()I", "setCoin", "(I)V", "getNumber", "()Ljava/lang/String;", "setNumber", "(Ljava/lang/String;)V", "getStatus", "setStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BoxConfig {

        @InterfaceC0981b("coin")
        private int coin;

        @InterfaceC0981b("number")
        private String number;

        @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
        private int status;

        public BoxConfig() {
            this(0, null, 0, 7, null);
        }

        public static /* synthetic */ BoxConfig copy$default(BoxConfig boxConfig, int i7, String str, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i7 = boxConfig.coin;
            }
            if ((i10 & 2) != 0) {
                str = boxConfig.number;
            }
            if ((i10 & 4) != 0) {
                i9 = boxConfig.status;
            }
            return boxConfig.copy(i7, str, i9);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCoin() {
            return this.coin;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNumber() {
            return this.number;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        public final BoxConfig copy(int coin, String number, int status) {
            Intrinsics.checkNotNullParameter(number, "number");
            return new BoxConfig(coin, number, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BoxConfig)) {
                return false;
            }
            BoxConfig boxConfig = (BoxConfig) other;
            return this.coin == boxConfig.coin && Intrinsics.areEqual(this.number, boxConfig.number) && this.status == boxConfig.status;
        }

        public final int getCoin() {
            return this.coin;
        }

        public final String getNumber() {
            return this.number;
        }

        public final int getStatus() {
            return this.status;
        }

        public int hashCode() {
            return Integer.hashCode(this.status) + AbstractC3879d.f(Integer.hashCode(this.coin) * 31, 31, this.number);
        }

        public final void setCoin(int i7) {
            this.coin = i7;
        }

        public final void setNumber(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.number = str;
        }

        public final void setStatus(int i7) {
            this.status = i7;
        }

        public String toString() {
            int i7 = this.coin;
            String str = this.number;
            return AbstractC3879d.p(Z1.a.p(i7, "BoxConfig(coin=", ", number=", str, ", status="), this.status, ")");
        }

        public BoxConfig(int i7, String number, int i9) {
            Intrinsics.checkNotNullParameter(number, "number");
            this.coin = i7;
            this.number = number;
            this.status = i9;
        }

        public /* synthetic */ BoxConfig(int i7, String str, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? 0 : i9);
        }
    }

    public TurntableData() {
        this(null, null, null, 0, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TurntableData copy$default(TurntableData turntableData, List list, String str, String str2, int i7, Map map, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = turntableData.boxConfigList;
        }
        if ((i9 & 2) != 0) {
            str = turntableData.dayCount;
        }
        String str3 = str;
        if ((i9 & 4) != 0) {
            str2 = turntableData.leftCount;
        }
        String str4 = str2;
        if ((i9 & 8) != 0) {
            i7 = turntableData.todayTurntableCount;
        }
        int i10 = i7;
        if ((i9 & 16) != 0) {
            map = turntableData.lan;
        }
        return turntableData.copy(list, str3, str4, i10, map);
    }

    public final List<BoxConfig> component1() {
        return this.boxConfigList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDayCount() {
        return this.dayCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLeftCount() {
        return this.leftCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTodayTurntableCount() {
        return this.todayTurntableCount;
    }

    public final Map<String, String> component5() {
        return this.lan;
    }

    public final TurntableData copy(List<BoxConfig> boxConfigList, String dayCount, String leftCount, int todayTurntableCount, Map<String, String> lan) {
        Intrinsics.checkNotNullParameter(boxConfigList, "boxConfigList");
        Intrinsics.checkNotNullParameter(dayCount, "dayCount");
        Intrinsics.checkNotNullParameter(leftCount, "leftCount");
        Intrinsics.checkNotNullParameter(lan, "lan");
        return new TurntableData(boxConfigList, dayCount, leftCount, todayTurntableCount, lan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TurntableData)) {
            return false;
        }
        TurntableData turntableData = (TurntableData) other;
        return Intrinsics.areEqual(this.boxConfigList, turntableData.boxConfigList) && Intrinsics.areEqual(this.dayCount, turntableData.dayCount) && Intrinsics.areEqual(this.leftCount, turntableData.leftCount) && this.todayTurntableCount == turntableData.todayTurntableCount && Intrinsics.areEqual(this.lan, turntableData.lan);
    }

    public final List<BoxConfig> getBoxConfigList() {
        return this.boxConfigList;
    }

    public final String getDayCount() {
        return this.dayCount;
    }

    public final Map<String, String> getLan() {
        return this.lan;
    }

    public final String getLeftCount() {
        return this.leftCount;
    }

    public final int getTodayTurntableCount() {
        return this.todayTurntableCount;
    }

    public int hashCode() {
        return this.lan.hashCode() + e.a(this.todayTurntableCount, AbstractC3879d.f(AbstractC3879d.f(this.boxConfigList.hashCode() * 31, 31, this.dayCount), 31, this.leftCount), 31);
    }

    public final void setBoxConfigList(List<BoxConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.boxConfigList = list;
    }

    public final void setDayCount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dayCount = str;
    }

    public final void setLan(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.lan = map;
    }

    public final void setLeftCount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.leftCount = str;
    }

    public final void setTodayTurntableCount(int i7) {
        this.todayTurntableCount = i7;
    }

    public String toString() {
        List<BoxConfig> list = this.boxConfigList;
        String str = this.dayCount;
        String str2 = this.leftCount;
        int i7 = this.todayTurntableCount;
        Map<String, String> map = this.lan;
        StringBuilder sb2 = new StringBuilder("TurntableData(boxConfigList=");
        sb2.append(list);
        sb2.append(", dayCount=");
        sb2.append(str);
        sb2.append(", leftCount=");
        AbstractC3879d.u(i7, str2, ", todayTurntableCount=", ", lan=", sb2);
        sb2.append(map);
        sb2.append(")");
        return sb2.toString();
    }

    public TurntableData(List<BoxConfig> boxConfigList, String dayCount, String leftCount, int i7, Map<String, String> lan) {
        Intrinsics.checkNotNullParameter(boxConfigList, "boxConfigList");
        Intrinsics.checkNotNullParameter(dayCount, "dayCount");
        Intrinsics.checkNotNullParameter(leftCount, "leftCount");
        Intrinsics.checkNotNullParameter(lan, "lan");
        this.boxConfigList = boxConfigList;
        this.dayCount = dayCount;
        this.leftCount = leftCount;
        this.todayTurntableCount = i7;
        this.lan = lan;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TurntableData(List list, String str, String str2, int i7, Map map, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i9 & 1) != 0 ? w.f4882a : list;
        String str3 = (i9 & 2) != 0 ? "" : str;
        String str4 = (i9 & 4) == 0 ? str2 : "";
        int i10 = (i9 & 8) != 0 ? 0 : i7;
        if ((i9 & 16) != 0) {
            F.x();
            map = x.f4883a;
        }
        this(list, str3, str4, i10, map);
    }
}
