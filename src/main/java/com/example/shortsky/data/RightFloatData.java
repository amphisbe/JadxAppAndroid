package com.example.shortsky.data;

import K9.w;
import Z1.a;
import b7.InterfaceC0981b;
import com.example.shortsky.model.RightFloatItemModel;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 H2\u00020\u0001:\u0001HB\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u00104\u001a\u000205J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\u0017\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\u0095\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001J\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0003HÖ\u0001J\t\u0010G\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR,\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001e\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\u001e\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\u001e\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001b¨\u0006I"}, d2 = {"Lcom/example/shortsky/data/RightFloatData;", "", "id", "", "name", "", "position", "", "redirectType", "redirectParam", "", "img", "sort", "needLogin", "pagePosition", "rightType", "btnVal", "taskKey", "<init>", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getPosition", "()Ljava/util/List;", "setPosition", "(Ljava/util/List;)V", "getRedirectType", "setRedirectType", "getRedirectParam", "()Ljava/util/Map;", "setRedirectParam", "(Ljava/util/Map;)V", "getImg", "setImg", "getSort", "setSort", "getNeedLogin", "setNeedLogin", "getPagePosition", "setPagePosition", "getRightType", "setRightType", "getBtnVal", "setBtnVal", "getTaskKey", "setTaskKey", "toRightFloatItemModel", "Lcom/example/shortsky/model/RightFloatItemModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RightFloatData {
    public static final String TYPE_BOX = "box";
    public static final String TYPE_INTERACTION_TASK = "interaction_task";
    public static final String TYPE_INVITE = "invite_overlay";
    public static final String TYPE_NORMAL = "normal";
    public static final String TYPE_VIP = "vip";

    @InterfaceC0981b("btn_val")
    private String btnVal;

    @InterfaceC0981b("id")
    private int id;

    @InterfaceC0981b("img")
    private String img;

    @InterfaceC0981b("name")
    private String name;

    @InterfaceC0981b("need_login")
    private int needLogin;

    @InterfaceC0981b("page_position")
    private int pagePosition;

    @InterfaceC0981b("position")
    private List<String> position;

    @InterfaceC0981b("redirect_param")
    private Map<String, String> redirectParam;

    @InterfaceC0981b("redirect_type")
    private String redirectType;

    @InterfaceC0981b("right_type")
    private String rightType;

    @InterfaceC0981b("sort")
    private int sort;

    @InterfaceC0981b("task_key")
    private String taskKey;

    public RightFloatData() {
        this(0, null, null, null, null, null, 0, 0, 0, null, null, null, 4095, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRightType() {
        return this.rightType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBtnVal() {
        return this.btnVal;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTaskKey() {
        return this.taskKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<String> component3() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedirectType() {
        return this.redirectType;
    }

    public final Map<String, String> component5() {
        return this.redirectParam;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getNeedLogin() {
        return this.needLogin;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getPagePosition() {
        return this.pagePosition;
    }

    public final RightFloatData copy(int id, String name, List<String> position, String redirectType, Map<String, String> redirectParam, String img, int sort, int needLogin, int pagePosition, String rightType, String btnVal, String taskKey) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(rightType, "rightType");
        Intrinsics.checkNotNullParameter(btnVal, "btnVal");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        return new RightFloatData(id, name, position, redirectType, redirectParam, img, sort, needLogin, pagePosition, rightType, btnVal, taskKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RightFloatData)) {
            return false;
        }
        RightFloatData rightFloatData = (RightFloatData) other;
        return this.id == rightFloatData.id && Intrinsics.areEqual(this.name, rightFloatData.name) && Intrinsics.areEqual(this.position, rightFloatData.position) && Intrinsics.areEqual(this.redirectType, rightFloatData.redirectType) && Intrinsics.areEqual(this.redirectParam, rightFloatData.redirectParam) && Intrinsics.areEqual(this.img, rightFloatData.img) && this.sort == rightFloatData.sort && this.needLogin == rightFloatData.needLogin && this.pagePosition == rightFloatData.pagePosition && Intrinsics.areEqual(this.rightType, rightFloatData.rightType) && Intrinsics.areEqual(this.btnVal, rightFloatData.btnVal) && Intrinsics.areEqual(this.taskKey, rightFloatData.taskKey);
    }

    public final String getBtnVal() {
        return this.btnVal;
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

    public final int getNeedLogin() {
        return this.needLogin;
    }

    public final int getPagePosition() {
        return this.pagePosition;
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

    public final String getRightType() {
        return this.rightType;
    }

    public final int getSort() {
        return this.sort;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f(AbstractC4549a.d(this.position, AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.name), 31), 31, this.redirectType);
        Map<String, String> map = this.redirectParam;
        return this.taskKey.hashCode() + AbstractC3879d.f(AbstractC3879d.f(e.a(this.pagePosition, e.a(this.needLogin, e.a(this.sort, AbstractC3879d.f((iF + (map == null ? 0 : map.hashCode())) * 31, 31, this.img), 31), 31), 31), 31, this.rightType), 31, this.btnVal);
    }

    public final void setBtnVal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.btnVal = str;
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

    public final void setNeedLogin(int i7) {
        this.needLogin = i7;
    }

    public final void setPagePosition(int i7) {
        this.pagePosition = i7;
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

    public final void setRightType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rightType = str;
    }

    public final void setSort(int i7) {
        this.sort = i7;
    }

    public final void setTaskKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskKey = str;
    }

    public final RightFloatItemModel toRightFloatItemModel() {
        RightFloatItemModel rightFloatItemModel = new RightFloatItemModel(this.id, this.sort, this.img, Math.max(this.pagePosition - 1, 0), this.redirectType, this.redirectParam, this.needLogin == 1, this.rightType, this.btnVal, this.taskKey);
        rightFloatItemModel.setShow(true);
        return rightFloatItemModel;
    }

    public String toString() {
        int i7 = this.id;
        String str = this.name;
        List<String> list = this.position;
        String str2 = this.redirectType;
        Map<String, String> map = this.redirectParam;
        String str3 = this.img;
        int i9 = this.sort;
        int i10 = this.needLogin;
        int i11 = this.pagePosition;
        String str4 = this.rightType;
        String str5 = this.btnVal;
        String str6 = this.taskKey;
        StringBuilder sbP = a.p(i7, "RightFloatData(id=", ", name=", str, ", position=");
        sbP.append(list);
        sbP.append(", redirectType=");
        sbP.append(str2);
        sbP.append(", redirectParam=");
        sbP.append(map);
        sbP.append(", img=");
        sbP.append(str3);
        sbP.append(", sort=");
        e.v(sbP, i9, ", needLogin=", i10, ", pagePosition=");
        AbstractC4653o.c(i11, ", rightType=", str4, ", btnVal=", sbP);
        return e.j(sbP, str5, ", taskKey=", str6, ")");
    }

    public RightFloatData(int i7, String name, List<String> position, String redirectType, Map<String, String> map, String img, int i9, int i10, int i11, String rightType, String btnVal, String taskKey) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(rightType, "rightType");
        Intrinsics.checkNotNullParameter(btnVal, "btnVal");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        this.id = i7;
        this.name = name;
        this.position = position;
        this.redirectType = redirectType;
        this.redirectParam = map;
        this.img = img;
        this.sort = i9;
        this.needLogin = i10;
        this.pagePosition = i11;
        this.rightType = rightType;
        this.btnVal = btnVal;
        this.taskKey = taskKey;
    }

    public /* synthetic */ RightFloatData(int i7, String str, List list, String str2, Map map, String str3, int i9, int i10, int i11, String str4, String str5, String str6, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i7, (i12 & 2) != 0 ? "" : str, (i12 & 4) != 0 ? w.f4882a : list, (i12 & 8) != 0 ? "" : str2, (i12 & 16) != 0 ? null : map, (i12 & 32) != 0 ? "" : str3, (i12 & 64) != 0 ? 0 : i9, (i12 & 128) != 0 ? 0 : i10, (i12 & 256) == 0 ? i11 : 0, (i12 & 512) != 0 ? "" : str4, (i12 & 1024) != 0 ? "" : str5, (i12 & 2048) == 0 ? str6 : "");
    }
}
