package com.example.shortsky.model;

import K9.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0001HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/example/shortsky/model/FeedbackDetailsModel;", "", "avatar", "name", "", "time", "content", "imageList", "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAvatar", "()Ljava/lang/Object;", "getName", "()Ljava/lang/String;", "getTime", "getContent", "getImageList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeedbackDetailsModel {
    private final Object avatar;
    private final String content;
    private final List<String> imageList;
    private final String name;
    private final String time;

    public FeedbackDetailsModel() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackDetailsModel copy$default(FeedbackDetailsModel feedbackDetailsModel, Object obj, String str, String str2, String str3, List list, int i7, Object obj2) {
        if ((i7 & 1) != 0) {
            obj = feedbackDetailsModel.avatar;
        }
        if ((i7 & 2) != 0) {
            str = feedbackDetailsModel.name;
        }
        String str4 = str;
        if ((i7 & 4) != 0) {
            str2 = feedbackDetailsModel.time;
        }
        String str5 = str2;
        if ((i7 & 8) != 0) {
            str3 = feedbackDetailsModel.content;
        }
        String str6 = str3;
        if ((i7 & 16) != 0) {
            list = feedbackDetailsModel.imageList;
        }
        return feedbackDetailsModel.copy(obj, str4, str5, str6, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final List<String> component5() {
        return this.imageList;
    }

    public final FeedbackDetailsModel copy(Object avatar, String name, String time, String content, List<String> imageList) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        return new FeedbackDetailsModel(avatar, name, time, content, imageList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackDetailsModel)) {
            return false;
        }
        FeedbackDetailsModel feedbackDetailsModel = (FeedbackDetailsModel) other;
        return Intrinsics.areEqual(this.avatar, feedbackDetailsModel.avatar) && Intrinsics.areEqual(this.name, feedbackDetailsModel.name) && Intrinsics.areEqual(this.time, feedbackDetailsModel.time) && Intrinsics.areEqual(this.content, feedbackDetailsModel.content) && Intrinsics.areEqual(this.imageList, feedbackDetailsModel.imageList);
    }

    public final Object getAvatar() {
        return this.avatar;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<String> getImageList() {
        return this.imageList;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        return this.imageList.hashCode() + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(this.avatar.hashCode() * 31, 31, this.name), 31, this.time), 31, this.content);
    }

    public String toString() {
        Object obj = this.avatar;
        String str = this.name;
        String str2 = this.time;
        String str3 = this.content;
        List<String> list = this.imageList;
        StringBuilder sb2 = new StringBuilder("FeedbackDetailsModel(avatar=");
        sb2.append(obj);
        sb2.append(", name=");
        sb2.append(str);
        sb2.append(", time=");
        AbstractC3879d.w(sb2, str2, ", content=", str3, ", imageList=");
        sb2.append(list);
        sb2.append(")");
        return sb2.toString();
    }

    public FeedbackDetailsModel(Object avatar, String name, String time, String content, List<String> imageList) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.avatar = avatar;
        this.name = name;
        this.time = time;
        this.content = content;
        this.imageList = imageList;
    }

    public /* synthetic */ FeedbackDetailsModel(Object obj, String str, String str2, String str3, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : obj, (i7 & 2) != 0 ? "" : str, (i7 & 4) != 0 ? "" : str2, (i7 & 8) == 0 ? str3 : "", (i7 & 16) != 0 ? w.f4882a : list);
    }
}
