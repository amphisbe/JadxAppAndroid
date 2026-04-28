package com.example.shortsky.data;

import K9.w;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001&B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J7\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\nHÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/example/shortsky/data/PromoBoxData;", "", "scheduleList", "", "Lcom/example/shortsky/data/PromoBoxData$Schedule;", "isReceived", "", "expireTime", "", "receivedCoin", "", "<init>", "(Ljava/util/List;ZJLjava/lang/String;)V", "getScheduleList", "()Ljava/util/List;", "setScheduleList", "(Ljava/util/List;)V", "()Z", "setReceived", "(Z)V", "getExpireTime", "()J", "setExpireTime", "(J)V", "getReceivedCoin", "()Ljava/lang/String;", "setReceivedCoin", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Schedule", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PromoBoxData {

    @InterfaceC0981b("expire_time")
    private long expireTime;

    @InterfaceC0981b("is_received")
    private boolean isReceived;

    @InterfaceC0981b("received_coin")
    private String receivedCoin;

    @InterfaceC0981b("schedule_list")
    private List<Schedule> scheduleList;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006$"}, d2 = {"Lcom/example/shortsky/data/PromoBoxData$Schedule;", "", CampaignEx.JSON_KEY_TITLE, "", "schedule", "Lcom/example/shortsky/data/PromoBoxData$Schedule$Schedule;", NotificationCompat.CATEGORY_STATUS, "", "type", "<init>", "(Ljava/lang/String;Lcom/example/shortsky/data/PromoBoxData$Schedule$Schedule;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSchedule", "()Lcom/example/shortsky/data/PromoBoxData$Schedule$Schedule;", "setSchedule", "(Lcom/example/shortsky/data/PromoBoxData$Schedule$Schedule;)V", "getStatus", "()I", "setStatus", "(I)V", "getType", "setType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "Schedule", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Schedule {

        @InterfaceC0981b("schedule")
        private C0169Schedule schedule;

        @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
        private int status;

        @InterfaceC0981b(CampaignEx.JSON_KEY_TITLE)
        private String title;

        @InterfaceC0981b("type")
        private String type;

        /* JADX INFO: renamed from: com.example.shortsky.data.PromoBoxData$Schedule$Schedule, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/data/PromoBoxData$Schedule$Schedule;", "", "curr", "", "condition", "<init>", "(II)V", "getCurr", "()I", "setCurr", "(I)V", "getCondition", "setCondition", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class C0169Schedule {

            @InterfaceC0981b("condition")
            private int condition;

            @InterfaceC0981b("curr")
            private int curr;

            /* JADX WARN: Illegal instructions before constructor call */
            public C0169Schedule() {
                int i7 = 0;
                this(i7, i7, 3, null);
            }

            public static /* synthetic */ C0169Schedule copy$default(C0169Schedule c0169Schedule, int i7, int i9, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    i7 = c0169Schedule.curr;
                }
                if ((i10 & 2) != 0) {
                    i9 = c0169Schedule.condition;
                }
                return c0169Schedule.copy(i7, i9);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCurr() {
                return this.curr;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getCondition() {
                return this.condition;
            }

            public final C0169Schedule copy(int curr, int condition) {
                return new C0169Schedule(curr, condition);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof C0169Schedule)) {
                    return false;
                }
                C0169Schedule c0169Schedule = (C0169Schedule) other;
                return this.curr == c0169Schedule.curr && this.condition == c0169Schedule.condition;
            }

            public final int getCondition() {
                return this.condition;
            }

            public final int getCurr() {
                return this.curr;
            }

            public int hashCode() {
                return Integer.hashCode(this.condition) + (Integer.hashCode(this.curr) * 31);
            }

            public final void setCondition(int i7) {
                this.condition = i7;
            }

            public final void setCurr(int i7) {
                this.curr = i7;
            }

            public String toString() {
                return AbstractC4549a.f("Schedule(curr=", this.curr, ", condition=", this.condition, ")");
            }

            public C0169Schedule(int i7, int i9) {
                this.curr = i7;
                this.condition = i9;
            }

            public /* synthetic */ C0169Schedule(int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? 0 : i9);
            }
        }

        public Schedule() {
            this(null, null, 0, null, 15, null);
        }

        public static /* synthetic */ Schedule copy$default(Schedule schedule, String str, C0169Schedule c0169Schedule, int i7, String str2, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                str = schedule.title;
            }
            if ((i9 & 2) != 0) {
                c0169Schedule = schedule.schedule;
            }
            if ((i9 & 4) != 0) {
                i7 = schedule.status;
            }
            if ((i9 & 8) != 0) {
                str2 = schedule.type;
            }
            return schedule.copy(str, c0169Schedule, i7, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final C0169Schedule getSchedule() {
            return this.schedule;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public final Schedule copy(String title, C0169Schedule schedule, int status, String type) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(schedule, "schedule");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Schedule(title, schedule, status, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Schedule)) {
                return false;
            }
            Schedule schedule = (Schedule) other;
            return Intrinsics.areEqual(this.title, schedule.title) && Intrinsics.areEqual(this.schedule, schedule.schedule) && this.status == schedule.status && Intrinsics.areEqual(this.type, schedule.type);
        }

        public final C0169Schedule getSchedule() {
            return this.schedule;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.type.hashCode() + e.a(this.status, (this.schedule.hashCode() + (this.title.hashCode() * 31)) * 31, 31);
        }

        public final void setSchedule(C0169Schedule c0169Schedule) {
            Intrinsics.checkNotNullParameter(c0169Schedule, "<set-?>");
            this.schedule = c0169Schedule;
        }

        public final void setStatus(int i7) {
            this.status = i7;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }

        public final void setType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }

        public String toString() {
            return "Schedule(title=" + this.title + ", schedule=" + this.schedule + ", status=" + this.status + ", type=" + this.type + ")";
        }

        public Schedule(String title, C0169Schedule schedule, int i7, String type) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(schedule, "schedule");
            Intrinsics.checkNotNullParameter(type, "type");
            this.title = title;
            this.schedule = schedule;
            this.status = i7;
            this.type = type;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Schedule(String str, C0169Schedule c0169Schedule, int i7, String str2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            int i10 = 0;
            this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? new C0169Schedule(i10, i10, 3, null) : c0169Schedule, (i9 & 4) != 0 ? 0 : i7, (i9 & 8) != 0 ? "" : str2);
        }
    }

    public PromoBoxData() {
        this(null, false, 0L, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PromoBoxData copy$default(PromoBoxData promoBoxData, List list, boolean z3, long j, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = promoBoxData.scheduleList;
        }
        if ((i7 & 2) != 0) {
            z3 = promoBoxData.isReceived;
        }
        boolean z7 = z3;
        if ((i7 & 4) != 0) {
            j = promoBoxData.expireTime;
        }
        long j9 = j;
        if ((i7 & 8) != 0) {
            str = promoBoxData.receivedCoin;
        }
        return promoBoxData.copy(list, z7, j9, str);
    }

    public final List<Schedule> component1() {
        return this.scheduleList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsReceived() {
        return this.isReceived;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExpireTime() {
        return this.expireTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReceivedCoin() {
        return this.receivedCoin;
    }

    public final PromoBoxData copy(List<Schedule> scheduleList, boolean isReceived, long expireTime, String receivedCoin) {
        Intrinsics.checkNotNullParameter(scheduleList, "scheduleList");
        Intrinsics.checkNotNullParameter(receivedCoin, "receivedCoin");
        return new PromoBoxData(scheduleList, isReceived, expireTime, receivedCoin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromoBoxData)) {
            return false;
        }
        PromoBoxData promoBoxData = (PromoBoxData) other;
        return Intrinsics.areEqual(this.scheduleList, promoBoxData.scheduleList) && this.isReceived == promoBoxData.isReceived && this.expireTime == promoBoxData.expireTime && Intrinsics.areEqual(this.receivedCoin, promoBoxData.receivedCoin);
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final String getReceivedCoin() {
        return this.receivedCoin;
    }

    public final List<Schedule> getScheduleList() {
        return this.scheduleList;
    }

    public int hashCode() {
        return this.receivedCoin.hashCode() + AbstractC4549a.c(this.expireTime, e.b(this.scheduleList.hashCode() * 31, 31, this.isReceived), 31);
    }

    public final boolean isReceived() {
        return this.isReceived;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setReceived(boolean z3) {
        this.isReceived = z3;
    }

    public final void setReceivedCoin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.receivedCoin = str;
    }

    public final void setScheduleList(List<Schedule> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.scheduleList = list;
    }

    public String toString() {
        return "PromoBoxData(scheduleList=" + this.scheduleList + ", isReceived=" + this.isReceived + ", expireTime=" + this.expireTime + ", receivedCoin=" + this.receivedCoin + ")";
    }

    public PromoBoxData(List<Schedule> scheduleList, boolean z3, long j, String receivedCoin) {
        Intrinsics.checkNotNullParameter(scheduleList, "scheduleList");
        Intrinsics.checkNotNullParameter(receivedCoin, "receivedCoin");
        this.scheduleList = scheduleList;
        this.isReceived = z3;
        this.expireTime = j;
        this.receivedCoin = receivedCoin;
    }

    public /* synthetic */ PromoBoxData(List list, boolean z3, long j, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? w.f4882a : list, (i7 & 2) != 0 ? false : z3, (i7 & 4) != 0 ? 0L : j, (i7 & 8) != 0 ? "" : str);
    }
}
