package com.example.shortsky.data;

import Z1.a;
import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\rJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\rJL\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0017J\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010\rJ\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\rR\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b,\u0010\rR\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b-\u0010\r¨\u0006."}, d2 = {"Lcom/example/shortsky/data/ZiXunInfo;", "Landroid/os/Parcelable;", "", "url", "taskId", "taskDetail", "", "taskType", "taskCount", "taskCompleteCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)V", "getCount", "()I", "getCompleteCount", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)Lcom/example/shortsky/data/ZiXunInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "getTaskId", "getTaskDetail", "I", "getTaskType", "getTaskCount", "getTaskCompleteCount", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZiXunInfo implements Parcelable {
    public static final Parcelable.Creator<ZiXunInfo> CREATOR = new Creator();

    @InterfaceC0981b("taskCompleteCount")
    private final int taskCompleteCount;

    @InterfaceC0981b("taskCount")
    private final int taskCount;

    @InterfaceC0981b("taskDetail")
    private final String taskDetail;

    @InterfaceC0981b("task_id")
    private final String taskId;

    @InterfaceC0981b("taskType")
    private final int taskType;

    @InterfaceC0981b("url")
    private final String url;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ZiXunInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ZiXunInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ZiXunInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ZiXunInfo[] newArray(int i7) {
            return new ZiXunInfo[i7];
        }
    }

    public ZiXunInfo() {
        this(null, null, null, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ ZiXunInfo copy$default(ZiXunInfo ziXunInfo, String str, String str2, String str3, int i7, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = ziXunInfo.url;
        }
        if ((i11 & 2) != 0) {
            str2 = ziXunInfo.taskId;
        }
        String str4 = str2;
        if ((i11 & 4) != 0) {
            str3 = ziXunInfo.taskDetail;
        }
        String str5 = str3;
        if ((i11 & 8) != 0) {
            i7 = ziXunInfo.taskType;
        }
        int i12 = i7;
        if ((i11 & 16) != 0) {
            i9 = ziXunInfo.taskCount;
        }
        int i13 = i9;
        if ((i11 & 32) != 0) {
            i10 = ziXunInfo.taskCompleteCount;
        }
        return ziXunInfo.copy(str, str4, str5, i12, i13, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTaskDetail() {
        return this.taskDetail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTaskType() {
        return this.taskType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTaskCount() {
        return this.taskCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTaskCompleteCount() {
        return this.taskCompleteCount;
    }

    public final ZiXunInfo copy(String url, String taskId, String taskDetail, int taskType, int taskCount, int taskCompleteCount) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
        return new ZiXunInfo(url, taskId, taskDetail, taskType, taskCount, taskCompleteCount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZiXunInfo)) {
            return false;
        }
        ZiXunInfo ziXunInfo = (ZiXunInfo) other;
        return Intrinsics.areEqual(this.url, ziXunInfo.url) && Intrinsics.areEqual(this.taskId, ziXunInfo.taskId) && Intrinsics.areEqual(this.taskDetail, ziXunInfo.taskDetail) && this.taskType == ziXunInfo.taskType && this.taskCount == ziXunInfo.taskCount && this.taskCompleteCount == ziXunInfo.taskCompleteCount;
    }

    public final int getCompleteCount() {
        if (this.taskType == 1) {
            return 0;
        }
        return this.taskCompleteCount;
    }

    public final int getCount() {
        if (this.taskType == 1) {
            return 1;
        }
        return this.taskCount;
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

    public final int getTaskType() {
        return this.taskType;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Integer.hashCode(this.taskCompleteCount) + e.a(this.taskCount, e.a(this.taskType, AbstractC3879d.f(AbstractC3879d.f(this.url.hashCode() * 31, 31, this.taskId), 31, this.taskDetail), 31), 31);
    }

    public String toString() {
        String str = this.url;
        String str2 = this.taskId;
        String str3 = this.taskDetail;
        int i7 = this.taskType;
        int i9 = this.taskCount;
        int i10 = this.taskCompleteCount;
        StringBuilder sbQ = a.q("ZiXunInfo(url=", str, ", taskId=", str2, ", taskDetail=");
        AbstractC3879d.u(i7, str3, ", taskType=", ", taskCount=", sbQ);
        sbQ.append(i9);
        sbQ.append(", taskCompleteCount=");
        sbQ.append(i10);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.url);
        dest.writeString(this.taskId);
        dest.writeString(this.taskDetail);
        dest.writeInt(this.taskType);
        dest.writeInt(this.taskCount);
        dest.writeInt(this.taskCompleteCount);
    }

    public ZiXunInfo(String url, String taskId, String taskDetail, int i7, int i9, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
        this.url = url;
        this.taskId = taskId;
        this.taskDetail = taskDetail;
        this.taskType = i7;
        this.taskCount = i9;
        this.taskCompleteCount = i10;
    }

    public /* synthetic */ ZiXunInfo(String str, String str2, String str3, int i7, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) == 0 ? str3 : "", (i11 & 8) != 0 ? 0 : i7, (i11 & 16) != 0 ? 0 : i9, (i11 & 32) != 0 ? 0 : i10);
    }
}
