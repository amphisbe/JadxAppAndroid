package com.example.shortsky.data;

import E4.b0;
import K9.w;
import Z1.a;
import b7.InterfaceC0981b;
import com.example.shortsky.model.FeedbackDetailsModel;
import com.formal.shortsky.R;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/example/shortsky/data/FeedbackDetailData;", "", "state", "", "dataList", "", "Lcom/example/shortsky/data/FeedbackDetailData$ItemData;", "<init>", "(ILjava/util/List;)V", "getState", "()I", "setState", "(I)V", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ItemData", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeedbackDetailData {

    @InterfaceC0981b("dataList")
    private List<ItemData> dataList;

    @InterfaceC0981b("state")
    private int state;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020\"H\u0002J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003JA\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010)\u001a\u00020\"2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/example/shortsky/data/FeedbackDetailData$ItemData;", "", "id", "", "adminId", "content", "", "imgList", "", "dateTime", "", "<init>", "(IILjava/lang/String;Ljava/util/List;J)V", "getId", "()I", "setId", "(I)V", "getAdminId", "setAdminId", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getImgList", "()Ljava/util/List;", "setImgList", "(Ljava/util/List;)V", "getDateTime", "()J", "setDateTime", "(J)V", "toFeedbackDetailsModel", "Lcom/example/shortsky/model/FeedbackDetailsModel;", "isUser", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ItemData {

        @InterfaceC0981b("adminId")
        private int adminId;

        @InterfaceC0981b("content")
        private String content;

        @InterfaceC0981b("dateTime")
        private long dateTime;

        @InterfaceC0981b("id")
        private int id;

        @InterfaceC0981b("imgList")
        private List<String> imgList;

        public ItemData() {
            this(0, 0, null, null, 0L, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ItemData copy$default(ItemData itemData, int i7, int i9, String str, List list, long j, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i7 = itemData.id;
            }
            if ((i10 & 2) != 0) {
                i9 = itemData.adminId;
            }
            int i11 = i9;
            if ((i10 & 4) != 0) {
                str = itemData.content;
            }
            String str2 = str;
            if ((i10 & 8) != 0) {
                list = itemData.imgList;
            }
            List list2 = list;
            if ((i10 & 16) != 0) {
                j = itemData.dateTime;
            }
            return itemData.copy(i7, i11, str2, list2, j);
        }

        private final boolean isUser() {
            return this.adminId == 0;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAdminId() {
            return this.adminId;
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

        public final ItemData copy(int id, int adminId, String content, List<String> imgList, long dateTime) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(imgList, "imgList");
            return new ItemData(id, adminId, content, imgList, dateTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemData)) {
                return false;
            }
            ItemData itemData = (ItemData) other;
            return this.id == itemData.id && this.adminId == itemData.adminId && Intrinsics.areEqual(this.content, itemData.content) && Intrinsics.areEqual(this.imgList, itemData.imgList) && this.dateTime == itemData.dateTime;
        }

        public final int getAdminId() {
            return this.adminId;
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

        public int hashCode() {
            return Long.hashCode(this.dateTime) + AbstractC4549a.d(this.imgList, AbstractC3879d.f(e.a(this.adminId, Integer.hashCode(this.id) * 31, 31), 31, this.content), 31);
        }

        public final void setAdminId(int i7) {
            this.adminId = i7;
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

        public final FeedbackDetailsModel toFeedbackDetailsModel() {
            Object objValueOf;
            String strA;
            if (isUser()) {
                b0 b0Var = b0.f2232a;
                objValueOf = b0.f2233b.getAvatar();
            } else {
                objValueOf = Integer.valueOf(R.mipmap.ic_launcher_round);
            }
            Object obj = objValueOf;
            if (isUser()) {
                b0 b0Var2 = b0.f2232a;
                strA = b0.f2233b.getName();
            } else {
                strA = com.example.shortsky.common.language.e.a("reply_official");
            }
            String str = strA;
            long j = this.dateTime * ((long) 1000);
            Intrinsics.checkNotNullParameter("yyyy-MM-dd HH:mm", "format");
            String str2 = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date(j));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return new FeedbackDetailsModel(obj, str, str2, this.content, this.imgList);
        }

        public String toString() {
            int i7 = this.id;
            int i9 = this.adminId;
            String str = this.content;
            List<String> list = this.imgList;
            long j = this.dateTime;
            StringBuilder sbS = AbstractC3879d.s("ItemData(id=", i7, ", adminId=", i9, ", content=");
            sbS.append(str);
            sbS.append(", imgList=");
            sbS.append(list);
            sbS.append(", dateTime=");
            return a.g(j, ")", sbS);
        }

        public ItemData(int i7, int i9, String content, List<String> imgList, long j) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(imgList, "imgList");
            this.id = i7;
            this.adminId = i9;
            this.content = content;
            this.imgList = imgList;
            this.dateTime = j;
        }

        public /* synthetic */ ItemData(int i7, int i9, String str, List list, long j, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) == 0 ? i9 : 0, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? w.f4882a : list, (i10 & 16) != 0 ? 0L : j);
        }
    }

    public FeedbackDetailData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackDetailData copy$default(FeedbackDetailData feedbackDetailData, int i7, List list, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = feedbackDetailData.state;
        }
        if ((i9 & 2) != 0) {
            list = feedbackDetailData.dataList;
        }
        return feedbackDetailData.copy(i7, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final List<ItemData> component2() {
        return this.dataList;
    }

    public final FeedbackDetailData copy(int state, List<ItemData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return new FeedbackDetailData(state, dataList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackDetailData)) {
            return false;
        }
        FeedbackDetailData feedbackDetailData = (FeedbackDetailData) other;
        return this.state == feedbackDetailData.state && Intrinsics.areEqual(this.dataList, feedbackDetailData.dataList);
    }

    public final List<ItemData> getDataList() {
        return this.dataList;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        return this.dataList.hashCode() + (Integer.hashCode(this.state) * 31);
    }

    public final void setDataList(List<ItemData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    public final void setState(int i7) {
        this.state = i7;
    }

    public String toString() {
        return "FeedbackDetailData(state=" + this.state + ", dataList=" + this.dataList + ")";
    }

    public FeedbackDetailData(int i7, List<ItemData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.state = i7;
        this.dataList = dataList;
    }

    public /* synthetic */ FeedbackDetailData(int i7, List list, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? w.f4882a : list);
    }
}
