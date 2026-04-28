package com.mbridge.msdk.foundation.same.report;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class BatchReportMessage implements Parcelable {
    public static final Parcelable.Creator<BatchReportMessage> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f25679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25680c;

    public class a implements Parcelable.Creator<BatchReportMessage> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BatchReportMessage createFromParcel(Parcel parcel) {
            return new BatchReportMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BatchReportMessage[] newArray(int i7) {
            return new BatchReportMessage[i7];
        }
    }

    public BatchReportMessage(String str, String str2, long j) {
        this.f25680c = str;
        this.f25678a = str2;
        this.f25679b = j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getReportMessage() {
        return this.f25678a;
    }

    public long getTimestamp() {
        return this.f25679b;
    }

    public String getUuid() {
        return this.f25680c;
    }

    public void setReportMessage(String str) {
        this.f25678a = str;
    }

    public void setTimestamp(long j) {
        this.f25679b = j;
    }

    public void setUuid(String str) {
        this.f25680c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f25680c);
        parcel.writeString(this.f25678a);
        parcel.writeLong(this.f25679b);
    }

    public BatchReportMessage(Parcel parcel) {
        this.f25680c = parcel.readString();
        this.f25678a = parcel.readString();
        this.f25679b = parcel.readLong();
    }
}
