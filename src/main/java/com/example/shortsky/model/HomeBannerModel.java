package com.example.shortsky.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/example/shortsky/model/HomeBannerModel;", "", "coverUrl", "", CampaignEx.JSON_KEY_TITLE, "redirect", "taskParams", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getCoverUrl", "()Ljava/lang/String;", "getTitle", "getRedirect", "getTaskParams", "()Ljava/util/Map;", "isVideoType", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HomeBannerModel {
    private final String coverUrl;
    private final String redirect;
    private final Map<String, String> taskParams;
    private final String title;

    public HomeBannerModel(String coverUrl, String title, String redirect, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        this.coverUrl = coverUrl;
        this.title = title;
        this.redirect = redirect;
        this.taskParams = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeBannerModel copy$default(HomeBannerModel homeBannerModel, String str, String str2, String str3, Map map, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = homeBannerModel.coverUrl;
        }
        if ((i7 & 2) != 0) {
            str2 = homeBannerModel.title;
        }
        if ((i7 & 4) != 0) {
            str3 = homeBannerModel.redirect;
        }
        if ((i7 & 8) != 0) {
            map = homeBannerModel.taskParams;
        }
        return homeBannerModel.copy(str, str2, str3, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRedirect() {
        return this.redirect;
    }

    public final Map<String, String> component4() {
        return this.taskParams;
    }

    public final HomeBannerModel copy(String coverUrl, String title, String redirect, Map<String, String> taskParams) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        return new HomeBannerModel(coverUrl, title, redirect, taskParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeBannerModel)) {
            return false;
        }
        HomeBannerModel homeBannerModel = (HomeBannerModel) other;
        return Intrinsics.areEqual(this.coverUrl, homeBannerModel.coverUrl) && Intrinsics.areEqual(this.title, homeBannerModel.title) && Intrinsics.areEqual(this.redirect, homeBannerModel.redirect) && Intrinsics.areEqual(this.taskParams, homeBannerModel.taskParams);
    }

    public final String getCoverUrl() {
        return this.coverUrl;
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
        int iF = AbstractC3879d.f(AbstractC3879d.f(this.coverUrl.hashCode() * 31, 31, this.title), 31, this.redirect);
        Map<String, String> map = this.taskParams;
        return iF + (map == null ? 0 : map.hashCode());
    }

    public final boolean isVideoType() {
        String redirect = this.redirect;
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        Intrinsics.checkNotNullParameter("playpage", TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST);
        return Intrinsics.areEqual(redirect, "shortsky://playpage");
    }

    public String toString() {
        String str = this.coverUrl;
        String str2 = this.title;
        String str3 = this.redirect;
        Map<String, String> map = this.taskParams;
        StringBuilder sbQ = Z1.a.q("HomeBannerModel(coverUrl=", str, ", title=", str2, ", redirect=");
        sbQ.append(str3);
        sbQ.append(", taskParams=");
        sbQ.append(map);
        sbQ.append(")");
        return sbQ.toString();
    }

    public /* synthetic */ HomeBannerModel(String str, String str2, String str3, Map map, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, map);
    }
}
