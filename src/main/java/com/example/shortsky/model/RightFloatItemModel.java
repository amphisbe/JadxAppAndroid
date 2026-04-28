package com.example.shortsky.model;

import android.graphics.Color;
import com.example.shortsky.data.RightFloatData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.player.MediaPlayer;
import h0.AbstractC3562a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ\u0010\u0010#\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0010\u0010$\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u0084\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b'\u0010\u001dJ\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0017J\u001a\u0010*\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\u0005HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b1\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010\u001dR%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010\u001fR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b7\u0010!R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b8\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b9\u0010\u001dR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b:\u0010\u001dR*\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00106\u001a\u0004\b<\u0010!\"\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/example/shortsky/model/RightFloatItemModel;", "Lh0/a;", "", "id", "sort", "", RewardPlus.ICON, "pos", "", "tiaohzuan", "", "peizhi", "", "needLogin", "type", MimeTypes.BASE_TYPE_TEXT, "taskKey", "<init>", "(IILjava/lang/Object;ILjava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/example/shortsky/model/ShapeViewModel;", "getTextShapeModel", "()Lcom/example/shortsky/model/ShapeViewModel;", "component1", "()I", "component2", "component3", "()Ljava/lang/Object;", "component4", "component5", "()Ljava/lang/String;", "component6", "()Ljava/util/Map;", "component7", "()Z", "component8", "component9", "component10", "copy", "(IILjava/lang/Object;ILjava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/example/shortsky/model/RightFloatItemModel;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "getSort", "Ljava/lang/Object;", "getIcon", "getPos", "Ljava/lang/String;", "getTiaohzuan", "Ljava/util/Map;", "getPeizhi", "Z", "getNeedLogin", "getType", "getText", "getTaskKey", AppMeasurementSdk.ConditionalUserProperty.VALUE, "isShow", "setShow", "(Z)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRightFloatItemModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RightFloatItemModel.kt\ncom/example/shortsky/model/RightFloatItemModel\n+ 2 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,60:1\n27#2,10:61\n27#2,10:73\n470#3:71\n470#3:72\n470#3:83\n470#3:84\n*S KotlinDebug\n*F\n+ 1 RightFloatItemModel.kt\ncom/example/shortsky/model/RightFloatItemModel\n*L\n36#1:61,10\n47#1:73,10\n37#1:71\n38#1:72\n48#1:83\n49#1:84\n*E\n"})
public final /* data */ class RightFloatItemModel extends AbstractC3562a {
    private final Object icon;
    private final int id;
    private boolean isShow;
    private final boolean needLogin;
    private final Map<String, String> peizhi;
    private final int pos;
    private final int sort;
    private final String taskKey;
    private final String text;
    private final String tiaohzuan;
    private final String type;

    public RightFloatItemModel() {
        this(0, 0, null, 0, null, null, false, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTaskKey() {
        return this.taskKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPos() {
        return this.pos;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTiaohzuan() {
        return this.tiaohzuan;
    }

    public final Map<String, String> component6() {
        return this.peizhi;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getNeedLogin() {
        return this.needLogin;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final RightFloatItemModel copy(int id, int sort, Object icon, int pos, String tiaohzuan, Map<String, String> peizhi, boolean needLogin, String type, String text, String taskKey) {
        Intrinsics.checkNotNullParameter(tiaohzuan, "tiaohzuan");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        return new RightFloatItemModel(id, sort, icon, pos, tiaohzuan, peizhi, needLogin, type, text, taskKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RightFloatItemModel)) {
            return false;
        }
        RightFloatItemModel rightFloatItemModel = (RightFloatItemModel) other;
        return this.id == rightFloatItemModel.id && this.sort == rightFloatItemModel.sort && Intrinsics.areEqual(this.icon, rightFloatItemModel.icon) && this.pos == rightFloatItemModel.pos && Intrinsics.areEqual(this.tiaohzuan, rightFloatItemModel.tiaohzuan) && Intrinsics.areEqual(this.peizhi, rightFloatItemModel.peizhi) && this.needLogin == rightFloatItemModel.needLogin && Intrinsics.areEqual(this.type, rightFloatItemModel.type) && Intrinsics.areEqual(this.text, rightFloatItemModel.text) && Intrinsics.areEqual(this.taskKey, rightFloatItemModel.taskKey);
    }

    public final Object getIcon() {
        return this.icon;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getNeedLogin() {
        return this.needLogin;
    }

    public final Map<String, String> getPeizhi() {
        return this.peizhi;
    }

    public final int getPos() {
        return this.pos;
    }

    public final int getSort() {
        return this.sort;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final String getText() {
        return this.text;
    }

    public final ShapeViewModel getTextShapeModel() {
        if (this.text.length() == 0) {
            return null;
        }
        String str = this.type;
        if (Intrinsics.areEqual(str, RightFloatData.TYPE_BOX)) {
            return new ShapeViewModel(null, -1, Integer.valueOf((int) AbstractC4549a.b(1, 1)), Integer.valueOf(Color.parseColor("#4F8DF9")), Integer.valueOf(Color.parseColor("#5D4EFF")), -1, this.text, 1, null);
        }
        if (Intrinsics.areEqual(str, RightFloatData.TYPE_INVITE)) {
            return new ShapeViewModel(null, -1, Integer.valueOf((int) AbstractC4549a.b(1, 1)), Integer.valueOf(Color.parseColor("#FF7250")), Integer.valueOf(Color.parseColor("#FF174F")), -1, this.text, 1, null);
        }
        return null;
    }

    public final String getTiaohzuan() {
        return this.tiaohzuan;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iA = e.a(this.sort, Integer.hashCode(this.id) * 31, 31);
        Object obj = this.icon;
        int iF = AbstractC3879d.f(e.a(this.pos, (iA + (obj == null ? 0 : obj.hashCode())) * 31, 31), 31, this.tiaohzuan);
        Map<String, String> map = this.peizhi;
        return this.taskKey.hashCode() + AbstractC3879d.f(AbstractC3879d.f(e.b((iF + (map != null ? map.hashCode() : 0)) * 31, 31, this.needLogin), 31, this.type), 31, this.text);
    }

    /* JADX INFO: renamed from: isShow, reason: from getter */
    public final boolean getIsShow() {
        return this.isShow;
    }

    public final void setShow(boolean z3) {
        this.isShow = z3;
        notifyChange();
    }

    public String toString() {
        int i7 = this.id;
        int i9 = this.sort;
        Object obj = this.icon;
        int i10 = this.pos;
        String str = this.tiaohzuan;
        Map<String, String> map = this.peizhi;
        boolean z3 = this.needLogin;
        String str2 = this.type;
        String str3 = this.text;
        String str4 = this.taskKey;
        StringBuilder sbS = AbstractC3879d.s("RightFloatItemModel(id=", i7, ", sort=", i9, ", icon=");
        sbS.append(obj);
        sbS.append(", pos=");
        sbS.append(i10);
        sbS.append(", tiaohzuan=");
        sbS.append(str);
        sbS.append(", peizhi=");
        sbS.append(map);
        sbS.append(", needLogin=");
        sbS.append(z3);
        sbS.append(", type=");
        sbS.append(str2);
        sbS.append(", text=");
        return e.j(sbS, str3, ", taskKey=", str4, ")");
    }

    public /* synthetic */ RightFloatItemModel(int i7, int i9, Object obj, int i10, String str, Map map, boolean z3, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? 0 : i9, (i11 & 4) != 0 ? null : obj, (i11 & 8) != 0 ? 0 : i10, (i11 & 16) != 0 ? "" : str, (i11 & 32) == 0 ? map : null, (i11 & 64) == 0 ? z3 : false, (i11 & 128) != 0 ? "normal" : str2, (i11 & 256) != 0 ? "" : str3, (i11 & 512) == 0 ? str4 : "");
    }

    public RightFloatItemModel(int i7, int i9, Object obj, int i10, String tiaohzuan, Map<String, String> map, boolean z3, String type, String text, String taskKey) {
        Intrinsics.checkNotNullParameter(tiaohzuan, "tiaohzuan");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        this.id = i7;
        this.sort = i9;
        this.icon = obj;
        this.pos = i10;
        this.tiaohzuan = tiaohzuan;
        this.peizhi = map;
        this.needLogin = z3;
        this.type = type;
        this.text = text;
        this.taskKey = taskKey;
    }
}
