package com.example.shortsky.model;

import K9.w;
import b7.InterfaceC0981b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/model/HomeIndexModel;", "", "slideConfig", "", "Lcom/example/shortsky/model/CommonBannerModel;", "popSetting", "Lcom/example/shortsky/model/ActivityDialogModel;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getSlideConfig", "()Ljava/util/List;", "getPopSetting", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HomeIndexModel {

    @InterfaceC0981b("pop_setting")
    private final List<ActivityDialogModel> popSetting;

    @InterfaceC0981b("slide_config")
    private final List<CommonBannerModel> slideConfig;

    public HomeIndexModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeIndexModel copy$default(HomeIndexModel homeIndexModel, List list, List list2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = homeIndexModel.slideConfig;
        }
        if ((i7 & 2) != 0) {
            list2 = homeIndexModel.popSetting;
        }
        return homeIndexModel.copy(list, list2);
    }

    public final List<CommonBannerModel> component1() {
        return this.slideConfig;
    }

    public final List<ActivityDialogModel> component2() {
        return this.popSetting;
    }

    public final HomeIndexModel copy(List<CommonBannerModel> slideConfig, List<ActivityDialogModel> popSetting) {
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(popSetting, "popSetting");
        return new HomeIndexModel(slideConfig, popSetting);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeIndexModel)) {
            return false;
        }
        HomeIndexModel homeIndexModel = (HomeIndexModel) other;
        return Intrinsics.areEqual(this.slideConfig, homeIndexModel.slideConfig) && Intrinsics.areEqual(this.popSetting, homeIndexModel.popSetting);
    }

    public final List<ActivityDialogModel> getPopSetting() {
        return this.popSetting;
    }

    public final List<CommonBannerModel> getSlideConfig() {
        return this.slideConfig;
    }

    public int hashCode() {
        return this.popSetting.hashCode() + (this.slideConfig.hashCode() * 31);
    }

    public String toString() {
        return "HomeIndexModel(slideConfig=" + this.slideConfig + ", popSetting=" + this.popSetting + ")";
    }

    public HomeIndexModel(List<CommonBannerModel> slideConfig, List<ActivityDialogModel> popSetting) {
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(popSetting, "popSetting");
        this.slideConfig = slideConfig;
        this.popSetting = popSetting;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HomeIndexModel(List list, List list2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        int i9 = i7 & 1;
        w wVar = w.f4882a;
        this(i9 != 0 ? wVar : list, (i7 & 2) != 0 ? wVar : list2);
    }
}
