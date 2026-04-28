package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.applovin.impl.N;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/example/shortsky/data/FireflyTaskInfoData;", "", "fireflyTaskInfo", "Lcom/example/shortsky/data/FireflyTaskInfoData$FireflyTaskInfo;", "<init>", "(Lcom/example/shortsky/data/FireflyTaskInfoData$FireflyTaskInfo;)V", "getFireflyTaskInfo", "()Lcom/example/shortsky/data/FireflyTaskInfoData$FireflyTaskInfo;", "setFireflyTaskInfo", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FireflyTaskInfo", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FireflyTaskInfoData {

    @InterfaceC0981b("firefly_task_info")
    private FireflyTaskInfo fireflyTaskInfo;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003Jm\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0005HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001e\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u0014¨\u0006;"}, d2 = {"Lcom/example/shortsky/data/FireflyTaskInfoData$FireflyTaskInfo;", "", "taskId", "", "taskCount", "", "taskCompleteCount", "taskBonus", "taskDetail", "taskOpenUrl", "taskSequence", "taskType", "localTime", "", "taskName", "<init>", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;IIJLjava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "getTaskCount", "()I", "setTaskCount", "(I)V", "getTaskCompleteCount", "setTaskCompleteCount", "getTaskBonus", "setTaskBonus", "getTaskDetail", "setTaskDetail", "getTaskOpenUrl", "setTaskOpenUrl", "getTaskSequence", "setTaskSequence", "getTaskType", "setTaskType", "getLocalTime", "()J", "setLocalTime", "(J)V", "getTaskName", "setTaskName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FireflyTaskInfo {

        @InterfaceC0981b("localTime")
        private long localTime;

        @InterfaceC0981b("taskBonus")
        private int taskBonus;

        @InterfaceC0981b("taskCompleteCount")
        private int taskCompleteCount;

        @InterfaceC0981b("taskCount")
        private int taskCount;

        @InterfaceC0981b("taskDetail")
        private String taskDetail;

        @InterfaceC0981b("taskId")
        private String taskId;

        @InterfaceC0981b("taskName")
        private String taskName;

        @InterfaceC0981b("taskOpenUrl")
        private String taskOpenUrl;

        @InterfaceC0981b("taskSequence")
        private int taskSequence;

        @InterfaceC0981b("taskType")
        private int taskType;

        public FireflyTaskInfo() {
            this(null, 0, 0, 0, null, null, 0, 0, 0L, null, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getTaskName() {
            return this.taskName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTaskCount() {
            return this.taskCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTaskCompleteCount() {
            return this.taskCompleteCount;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTaskBonus() {
            return this.taskBonus;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTaskDetail() {
            return this.taskDetail;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTaskOpenUrl() {
            return this.taskOpenUrl;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getTaskSequence() {
            return this.taskSequence;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getTaskType() {
            return this.taskType;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final long getLocalTime() {
            return this.localTime;
        }

        public final FireflyTaskInfo copy(String taskId, int taskCount, int taskCompleteCount, int taskBonus, String taskDetail, String taskOpenUrl, int taskSequence, int taskType, long localTime, String taskName) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
            Intrinsics.checkNotNullParameter(taskOpenUrl, "taskOpenUrl");
            Intrinsics.checkNotNullParameter(taskName, "taskName");
            return new FireflyTaskInfo(taskId, taskCount, taskCompleteCount, taskBonus, taskDetail, taskOpenUrl, taskSequence, taskType, localTime, taskName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FireflyTaskInfo)) {
                return false;
            }
            FireflyTaskInfo fireflyTaskInfo = (FireflyTaskInfo) other;
            return Intrinsics.areEqual(this.taskId, fireflyTaskInfo.taskId) && this.taskCount == fireflyTaskInfo.taskCount && this.taskCompleteCount == fireflyTaskInfo.taskCompleteCount && this.taskBonus == fireflyTaskInfo.taskBonus && Intrinsics.areEqual(this.taskDetail, fireflyTaskInfo.taskDetail) && Intrinsics.areEqual(this.taskOpenUrl, fireflyTaskInfo.taskOpenUrl) && this.taskSequence == fireflyTaskInfo.taskSequence && this.taskType == fireflyTaskInfo.taskType && this.localTime == fireflyTaskInfo.localTime && Intrinsics.areEqual(this.taskName, fireflyTaskInfo.taskName);
        }

        public final long getLocalTime() {
            return this.localTime;
        }

        public final int getTaskBonus() {
            return this.taskBonus;
        }

        public final int getTaskCompleteCount() {
            return this.taskCompleteCount;
        }

        public final int getTaskCount() {
            return this.taskCount;
        }

        public final String getTaskDetail() {
            return this.taskDetail;
        }

        public final String getTaskId() {
            return this.taskId;
        }

        public final String getTaskName() {
            return this.taskName;
        }

        public final String getTaskOpenUrl() {
            return this.taskOpenUrl;
        }

        public final int getTaskSequence() {
            return this.taskSequence;
        }

        public final int getTaskType() {
            return this.taskType;
        }

        public int hashCode() {
            return this.taskName.hashCode() + AbstractC4549a.c(this.localTime, e.a(this.taskType, e.a(this.taskSequence, AbstractC3879d.f(AbstractC3879d.f(e.a(this.taskBonus, e.a(this.taskCompleteCount, e.a(this.taskCount, this.taskId.hashCode() * 31, 31), 31), 31), 31, this.taskDetail), 31, this.taskOpenUrl), 31), 31), 31);
        }

        public final void setLocalTime(long j) {
            this.localTime = j;
        }

        public final void setTaskBonus(int i7) {
            this.taskBonus = i7;
        }

        public final void setTaskCompleteCount(int i7) {
            this.taskCompleteCount = i7;
        }

        public final void setTaskCount(int i7) {
            this.taskCount = i7;
        }

        public final void setTaskDetail(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.taskDetail = str;
        }

        public final void setTaskId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.taskId = str;
        }

        public final void setTaskName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.taskName = str;
        }

        public final void setTaskOpenUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.taskOpenUrl = str;
        }

        public final void setTaskSequence(int i7) {
            this.taskSequence = i7;
        }

        public final void setTaskType(int i7) {
            this.taskType = i7;
        }

        public String toString() {
            String str = this.taskId;
            int i7 = this.taskCount;
            int i9 = this.taskCompleteCount;
            int i10 = this.taskBonus;
            String str2 = this.taskDetail;
            String str3 = this.taskOpenUrl;
            int i11 = this.taskSequence;
            int i12 = this.taskType;
            long j = this.localTime;
            String str4 = this.taskName;
            StringBuilder sbO = N.o(i7, "FireflyTaskInfo(taskId=", str, ", taskCount=", ", taskCompleteCount=");
            e.v(sbO, i9, ", taskBonus=", i10, ", taskDetail=");
            AbstractC3879d.w(sbO, str2, ", taskOpenUrl=", str3, ", taskSequence=");
            e.v(sbO, i11, ", taskType=", i12, ", localTime=");
            sbO.append(j);
            sbO.append(", taskName=");
            sbO.append(str4);
            sbO.append(")");
            return sbO.toString();
        }

        public FireflyTaskInfo(String taskId, int i7, int i9, int i10, String taskDetail, String taskOpenUrl, int i11, int i12, long j, String taskName) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
            Intrinsics.checkNotNullParameter(taskOpenUrl, "taskOpenUrl");
            Intrinsics.checkNotNullParameter(taskName, "taskName");
            this.taskId = taskId;
            this.taskCount = i7;
            this.taskCompleteCount = i9;
            this.taskBonus = i10;
            this.taskDetail = taskDetail;
            this.taskOpenUrl = taskOpenUrl;
            this.taskSequence = i11;
            this.taskType = i12;
            this.localTime = j;
            this.taskName = taskName;
        }

        public /* synthetic */ FireflyTaskInfo(String str, int i7, int i9, int i10, String str2, String str3, int i11, int i12, long j, String str4, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? "" : str, (i13 & 2) != 0 ? 0 : i7, (i13 & 4) != 0 ? 0 : i9, (i13 & 8) != 0 ? 0 : i10, (i13 & 16) != 0 ? "" : str2, (i13 & 32) != 0 ? "" : str3, (i13 & 64) != 0 ? 0 : i11, (i13 & 128) == 0 ? i12 : 0, (i13 & 256) != 0 ? 0L : j, (i13 & 512) == 0 ? str4 : "");
        }
    }

    public FireflyTaskInfoData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FireflyTaskInfoData copy$default(FireflyTaskInfoData fireflyTaskInfoData, FireflyTaskInfo fireflyTaskInfo, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            fireflyTaskInfo = fireflyTaskInfoData.fireflyTaskInfo;
        }
        return fireflyTaskInfoData.copy(fireflyTaskInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FireflyTaskInfo getFireflyTaskInfo() {
        return this.fireflyTaskInfo;
    }

    public final FireflyTaskInfoData copy(FireflyTaskInfo fireflyTaskInfo) {
        Intrinsics.checkNotNullParameter(fireflyTaskInfo, "fireflyTaskInfo");
        return new FireflyTaskInfoData(fireflyTaskInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FireflyTaskInfoData) && Intrinsics.areEqual(this.fireflyTaskInfo, ((FireflyTaskInfoData) other).fireflyTaskInfo);
    }

    public final FireflyTaskInfo getFireflyTaskInfo() {
        return this.fireflyTaskInfo;
    }

    public int hashCode() {
        return this.fireflyTaskInfo.hashCode();
    }

    public final void setFireflyTaskInfo(FireflyTaskInfo fireflyTaskInfo) {
        Intrinsics.checkNotNullParameter(fireflyTaskInfo, "<set-?>");
        this.fireflyTaskInfo = fireflyTaskInfo;
    }

    public String toString() {
        return "FireflyTaskInfoData(fireflyTaskInfo=" + this.fireflyTaskInfo + ")";
    }

    public FireflyTaskInfoData(FireflyTaskInfo fireflyTaskInfo) {
        Intrinsics.checkNotNullParameter(fireflyTaskInfo, "fireflyTaskInfo");
        this.fireflyTaskInfo = fireflyTaskInfo;
    }

    public /* synthetic */ FireflyTaskInfoData(FireflyTaskInfo fireflyTaskInfo, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        FireflyTaskInfo fireflyTaskInfo2;
        if ((i7 & 1) != 0) {
            fireflyTaskInfo2 = new FireflyTaskInfo(null, 0, 0, 0, null, null, 0, 0, 0L, null, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD, null);
        } else {
            fireflyTaskInfo2 = fireflyTaskInfo;
        }
        this(fireflyTaskInfo2);
    }
}
