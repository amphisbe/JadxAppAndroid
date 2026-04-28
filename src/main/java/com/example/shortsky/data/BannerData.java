package com.example.shortsky.data;

import K9.w;
import Z1.a;
import b7.InterfaceC0981b;
import com.example.shortsky.model.ActivityDialogModel;
import com.example.shortsky.model.HomeBannerModel;
import com.mbridge.msdk.video.bt.component.e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u00104\u001a\u000205J\u0006\u00106\u001a\u000207J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u0017\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u0003HÖ\u0001J\t\u0010I\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR,\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001e\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u0010\u0011\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017¨\u0006J"}, d2 = {"Lcom/example/shortsky/data/BannerData;", "", "id", "", "name", "", "slideType", "popType", "showTimes", "redirectType", "redirectParam", "", "img", "bgColorTop", "bgColorBottom", "position", "", "weight", "<init>", "(ILjava/lang/String;IIILjava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getId", "()I", "setId", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getSlideType", "setSlideType", "getPopType", "setPopType", "getShowTimes", "setShowTimes", "getRedirectType", "setRedirectType", "getRedirectParam", "()Ljava/util/Map;", "setRedirectParam", "(Ljava/util/Map;)V", "getImg", "setImg", "getBgColorTop", "setBgColorTop", "getBgColorBottom", "setBgColorBottom", "getPosition", "()Ljava/util/List;", "setPosition", "(Ljava/util/List;)V", "getWeight", "setWeight", "toHomeBannerModel", "Lcom/example/shortsky/model/HomeBannerModel;", "toActivityDialogModel", "Lcom/example/shortsky/model/ActivityDialogModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BannerData {

    @InterfaceC0981b("bg_color_bottom")
    private String bgColorBottom;

    @InterfaceC0981b("bg_color_top")
    private String bgColorTop;

    @InterfaceC0981b("id")
    private int id;

    @InterfaceC0981b("img")
    private String img;

    @InterfaceC0981b("name")
    private String name;

    @InterfaceC0981b("pop_type")
    private int popType;

    @InterfaceC0981b("position")
    private List<String> position;

    @InterfaceC0981b("redirect_param")
    private Map<String, String> redirectParam;

    @InterfaceC0981b("redirect_type")
    private String redirectType;

    @InterfaceC0981b("show_times")
    private int showTimes;

    @InterfaceC0981b("slide_type")
    private int slideType;

    @InterfaceC0981b("weight")
    private int weight;

    public BannerData() {
        this(0, null, 0, 0, 0, null, null, null, null, null, null, 0, 4095, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBgColorBottom() {
        return this.bgColorBottom;
    }

    public final List<String> component11() {
        return this.position;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSlideType() {
        return this.slideType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPopType() {
        return this.popType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getShowTimes() {
        return this.showTimes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRedirectType() {
        return this.redirectType;
    }

    public final Map<String, String> component7() {
        return this.redirectParam;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBgColorTop() {
        return this.bgColorTop;
    }

    public final BannerData copy(int id, String name, int slideType, int popType, int showTimes, String redirectType, Map<String, String> redirectParam, String img, String bgColorTop, String bgColorBottom, List<String> position, int weight) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(bgColorTop, "bgColorTop");
        Intrinsics.checkNotNullParameter(bgColorBottom, "bgColorBottom");
        Intrinsics.checkNotNullParameter(position, "position");
        return new BannerData(id, name, slideType, popType, showTimes, redirectType, redirectParam, img, bgColorTop, bgColorBottom, position, weight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerData)) {
            return false;
        }
        BannerData bannerData = (BannerData) other;
        return this.id == bannerData.id && Intrinsics.areEqual(this.name, bannerData.name) && this.slideType == bannerData.slideType && this.popType == bannerData.popType && this.showTimes == bannerData.showTimes && Intrinsics.areEqual(this.redirectType, bannerData.redirectType) && Intrinsics.areEqual(this.redirectParam, bannerData.redirectParam) && Intrinsics.areEqual(this.img, bannerData.img) && Intrinsics.areEqual(this.bgColorTop, bannerData.bgColorTop) && Intrinsics.areEqual(this.bgColorBottom, bannerData.bgColorBottom) && Intrinsics.areEqual(this.position, bannerData.position) && this.weight == bannerData.weight;
    }

    public final String getBgColorBottom() {
        return this.bgColorBottom;
    }

    public final String getBgColorTop() {
        return this.bgColorTop;
    }

    public final int getId() {
        return this.id;
    }

    public final String getImg() {
        return this.img;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPopType() {
        return this.popType;
    }

    public final List<String> getPosition() {
        return this.position;
    }

    public final Map<String, String> getRedirectParam() {
        return this.redirectParam;
    }

    public final String getRedirectType() {
        return this.redirectType;
    }

    public final int getShowTimes() {
        return this.showTimes;
    }

    public final int getSlideType() {
        return this.slideType;
    }

    public final int getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f(e.a(this.showTimes, e.a(this.popType, e.a(this.slideType, AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.name), 31), 31), 31), 31, this.redirectType);
        Map<String, String> map = this.redirectParam;
        return Integer.hashCode(this.weight) + AbstractC4549a.d(this.position, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f((iF + (map == null ? 0 : map.hashCode())) * 31, 31, this.img), 31, this.bgColorTop), 31, this.bgColorBottom), 31);
    }

    public final void setBgColorBottom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bgColorBottom = str;
    }

    public final void setBgColorTop(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bgColorTop = str;
    }

    public final void setId(int i7) {
        this.id = i7;
    }

    public final void setImg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.img = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPopType(int i7) {
        this.popType = i7;
    }

    public final void setPosition(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.position = list;
    }

    public final void setRedirectParam(Map<String, String> map) {
        this.redirectParam = map;
    }

    public final void setRedirectType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.redirectType = str;
    }

    public final void setShowTimes(int i7) {
        this.showTimes = i7;
    }

    public final void setSlideType(int i7) {
        this.slideType = i7;
    }

    public final void setWeight(int i7) {
        this.weight = i7;
    }

    public final ActivityDialogModel toActivityDialogModel() {
        return new ActivityDialogModel(this.id, this.img, this.showTimes, this.redirectType, this.redirectParam);
    }

    public final HomeBannerModel toHomeBannerModel() {
        return new HomeBannerModel(this.img, this.name, this.redirectType, this.redirectParam);
    }

    public String toString() {
        int i7 = this.id;
        String str = this.name;
        int i9 = this.slideType;
        int i10 = this.popType;
        int i11 = this.showTimes;
        String str2 = this.redirectType;
        Map<String, String> map = this.redirectParam;
        String str3 = this.img;
        String str4 = this.bgColorTop;
        String str5 = this.bgColorBottom;
        List<String> list = this.position;
        int i12 = this.weight;
        StringBuilder sbP = a.p(i7, "BannerData(id=", ", name=", str, ", slideType=");
        e.v(sbP, i9, ", popType=", i10, ", showTimes=");
        AbstractC4653o.c(i11, ", redirectType=", str2, ", redirectParam=", sbP);
        sbP.append(map);
        sbP.append(", img=");
        sbP.append(str3);
        sbP.append(", bgColorTop=");
        AbstractC3879d.w(sbP, str4, ", bgColorBottom=", str5, ", position=");
        sbP.append(list);
        sbP.append(", weight=");
        sbP.append(i12);
        sbP.append(")");
        return sbP.toString();
    }

    public BannerData(int i7, String name, int i9, int i10, int i11, String redirectType, Map<String, String> map, String img, String bgColorTop, String bgColorBottom, List<String> position, int i12) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(bgColorTop, "bgColorTop");
        Intrinsics.checkNotNullParameter(bgColorBottom, "bgColorBottom");
        Intrinsics.checkNotNullParameter(position, "position");
        this.id = i7;
        this.name = name;
        this.slideType = i9;
        this.popType = i10;
        this.showTimes = i11;
        this.redirectType = redirectType;
        this.redirectParam = map;
        this.img = img;
        this.bgColorTop = bgColorTop;
        this.bgColorBottom = bgColorBottom;
        this.position = position;
        this.weight = i12;
    }

    public /* synthetic */ BannerData(int i7, String str, int i9, int i10, int i11, String str2, Map map, String str3, String str4, String str5, List list, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i7, (i13 & 2) != 0 ? "" : str, (i13 & 4) != 0 ? 0 : i9, (i13 & 8) != 0 ? 0 : i10, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? "" : str2, (i13 & 64) != 0 ? null : map, (i13 & 128) != 0 ? "" : str3, (i13 & 256) != 0 ? "" : str4, (i13 & 512) == 0 ? str5 : "", (i13 & 1024) != 0 ? w.f4882a : list, (i13 & 2048) == 0 ? i12 : 0);
    }
}
