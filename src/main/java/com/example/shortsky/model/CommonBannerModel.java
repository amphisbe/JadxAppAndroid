package com.example.shortsky.model;

import b7.InterfaceC0981b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R$\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/example/shortsky/model/CommonBannerModel;", "", "px", "", "image", "", "position", "redirect", CampaignEx.JSON_KEY_TITLE, "taskParams", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getPx", "()I", "getImage", "()Ljava/lang/String;", "getPosition", "getRedirect", "getTitle", "getTaskParams", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CommonBannerModel {
    private final String image;
    private final String position;
    private final int px;
    private final String redirect;

    @InterfaceC0981b("task_params")
    private final Map<String, String> taskParams;
    private final String title;

    public CommonBannerModel() {
        this(0, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommonBannerModel copy$default(CommonBannerModel commonBannerModel, int i7, String str, String str2, String str3, String str4, Map map, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = commonBannerModel.px;
        }
        if ((i9 & 2) != 0) {
            str = commonBannerModel.image;
        }
        String str5 = str;
        if ((i9 & 4) != 0) {
            str2 = commonBannerModel.position;
        }
        String str6 = str2;
        if ((i9 & 8) != 0) {
            str3 = commonBannerModel.redirect;
        }
        String str7 = str3;
        if ((i9 & 16) != 0) {
            str4 = commonBannerModel.title;
        }
        String str8 = str4;
        if ((i9 & 32) != 0) {
            map = commonBannerModel.taskParams;
        }
        return commonBannerModel.copy(i7, str5, str6, str7, str8, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPx() {
        return this.px;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedirect() {
        return this.redirect;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Map<String, String> component6() {
        return this.taskParams;
    }

    public final CommonBannerModel copy(int px, String image, String position, String redirect, String title, Map<String, String> taskParams) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        Intrinsics.checkNotNullParameter(title, "title");
        return new CommonBannerModel(px, image, position, redirect, title, taskParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonBannerModel)) {
            return false;
        }
        CommonBannerModel commonBannerModel = (CommonBannerModel) other;
        return this.px == commonBannerModel.px && Intrinsics.areEqual(this.image, commonBannerModel.image) && Intrinsics.areEqual(this.position, commonBannerModel.position) && Intrinsics.areEqual(this.redirect, commonBannerModel.redirect) && Intrinsics.areEqual(this.title, commonBannerModel.title) && Intrinsics.areEqual(this.taskParams, commonBannerModel.taskParams);
    }

    public final String getImage() {
        return this.image;
    }

    public final String getPosition() {
        return this.position;
    }

    public final int getPx() {
        return this.px;
    }

    public final String getRedirect() {
        return this.redirect;
    }

    public final Map<String, String> getTaskParams() {
        return this.taskParams;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.px) * 31, 31, this.image), 31, this.position), 31, this.redirect), 31, this.title);
        Map<String, String> map = this.taskParams;
        return iF + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        int i7 = this.px;
        String str = this.image;
        String str2 = this.position;
        String str3 = this.redirect;
        String str4 = this.title;
        Map<String, String> map = this.taskParams;
        StringBuilder sbP = Z1.a.p(i7, "CommonBannerModel(px=", ", image=", str, ", position=");
        AbstractC3879d.w(sbP, str2, ", redirect=", str3, ", title=");
        sbP.append(str4);
        sbP.append(", taskParams=");
        sbP.append(map);
        sbP.append(")");
        return sbP.toString();
    }

    public CommonBannerModel(int i7, String image, String position, String redirect, String title, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        Intrinsics.checkNotNullParameter(title, "title");
        this.px = i7;
        this.image = image;
        this.position = position;
        this.redirect = redirect;
        this.title = title;
        this.taskParams = map;
    }

    public /* synthetic */ CommonBannerModel(int i7, String str, String str2, String str3, String str4, Map map, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? "" : str2, (i9 & 8) != 0 ? "" : str3, (i9 & 16) == 0 ? str4 : "", (i9 & 32) != 0 ? null : map);
    }
}
