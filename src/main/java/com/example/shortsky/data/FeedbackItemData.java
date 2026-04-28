package com.example.shortsky.data;

import K9.w;
import Z1.a;
import b7.InterfaceC0981b;
import com.example.shortsky.model.FeedbackHistoryModel;
import com.mbridge.msdk.video.bt.component.e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001f\u001a\u00020 J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003JA\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/example/shortsky/data/FeedbackItemData;", "", "id", "", "state", "content", "", "imgList", "", "dateTime", "", "<init>", "(IILjava/lang/String;Ljava/util/List;J)V", "getId", "()I", "setId", "(I)V", "getState", "setState", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getImgList", "()Ljava/util/List;", "setImgList", "(Ljava/util/List;)V", "getDateTime", "()J", "setDateTime", "(J)V", "toFeedbackHistoryModel", "Lcom/example/shortsky/model/FeedbackHistoryModel;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeedbackItemData {

    @InterfaceC0981b("content")
    private String content;

    @InterfaceC0981b("dateTime")
    private long dateTime;

    @InterfaceC0981b("id")
    private int id;

    @InterfaceC0981b("imgList")
    private List<String> imgList;

    @InterfaceC0981b("state")
    private int state;

    public FeedbackItemData() {
        this(0, 0, null, null, 0L, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackItemData copy$default(FeedbackItemData feedbackItemData, int i7, int i9, String str, List list, long j, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = feedbackItemData.id;
        }
        if ((i10 & 2) != 0) {
            i9 = feedbackItemData.state;
        }
        int i11 = i9;
        if ((i10 & 4) != 0) {
            str = feedbackItemData.content;
        }
        String str2 = str;
        if ((i10 & 8) != 0) {
            list = feedbackItemData.imgList;
        }
        List list2 = list;
        if ((i10 & 16) != 0) {
            j = feedbackItemData.dateTime;
        }
        return feedbackItemData.copy(i7, i11, str2, list2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final List<String> component4() {
        return this.imgList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getDateTime() {
        return this.dateTime;
    }

    public final FeedbackItemData copy(int id, int state, String content, List<String> imgList, long dateTime) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imgList, "imgList");
        return new FeedbackItemData(id, state, content, imgList, dateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackItemData)) {
            return false;
        }
        FeedbackItemData feedbackItemData = (FeedbackItemData) other;
        return this.id == feedbackItemData.id && this.state == feedbackItemData.state && Intrinsics.areEqual(this.content, feedbackItemData.content) && Intrinsics.areEqual(this.imgList, feedbackItemData.imgList) && this.dateTime == feedbackItemData.dateTime;
    }

    public final String getContent() {
        return this.content;
    }

    public final long getDateTime() {
        return this.dateTime;
    }

    public final int getId() {
        return this.id;
    }

    public final List<String> getImgList() {
        return this.imgList;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        return Long.hashCode(this.dateTime) + AbstractC4549a.d(this.imgList, AbstractC3879d.f(e.a(this.state, Integer.hashCode(this.id) * 31, 31), 31, this.content), 31);
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setDateTime(long j) {
        this.dateTime = j;
    }

    public final void setId(int i7) {
        this.id = i7;
    }

    public final void setImgList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imgList = list;
    }

    public final void setState(int i7) {
        this.state = i7;
    }

    public final FeedbackHistoryModel toFeedbackHistoryModel() {
        int i7 = this.id;
        String str = this.content;
        long j = this.dateTime * ((long) 1000);
        Intrinsics.checkNotNullParameter("yyyy-MM-dd HH:mm", "format");
        String str2 = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return new FeedbackHistoryModel(i7, str, str2, this.state);
    }

    public String toString() {
        int i7 = this.id;
        int i9 = this.state;
        String str = this.content;
        List<String> list = this.imgList;
        long j = this.dateTime;
        StringBuilder sbS = AbstractC3879d.s("FeedbackItemData(id=", i7, ", state=", i9, ", content=");
        sbS.append(str);
        sbS.append(", imgList=");
        sbS.append(list);
        sbS.append(", dateTime=");
        return a.g(j, ")", sbS);
    }

    public FeedbackItemData(int i7, int i9, String content, List<String> imgList, long j) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imgList, "imgList");
        this.id = i7;
        this.state = i9;
        this.content = content;
        this.imgList = imgList;
        this.dateTime = j;
    }

    public /* synthetic */ FeedbackItemData(int i7, int i9, String str, List list, long j, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) == 0 ? i9 : 0, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? w.f4882a : list, (i10 & 16) != 0 ? 0L : j);
    }
}
