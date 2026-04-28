package com.example.shortsky.model;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010&\u001a\u00020\nHÆ\u0003J`\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\nHÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lcom/example/shortsky/model/ShapeViewModel;", "", "solidColor", "", "strokeColor", "strokeWidth", "startColor", "endColor", "textColor", MimeTypes.BASE_TYPE_TEXT, "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getSolidColor", "()Ljava/lang/Integer;", "setSolidColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStrokeColor", "setStrokeColor", "getStrokeWidth", "setStrokeWidth", "getStartColor", "setStartColor", "getEndColor", "setEndColor", "getTextColor", "setTextColor", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/example/shortsky/model/ShapeViewModel;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShapeViewModel {
    private Integer endColor;
    private Integer solidColor;
    private Integer startColor;
    private Integer strokeColor;
    private Integer strokeWidth;
    private String text;
    private Integer textColor;

    public ShapeViewModel() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ ShapeViewModel copy$default(ShapeViewModel shapeViewModel, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            num = shapeViewModel.solidColor;
        }
        if ((i7 & 2) != 0) {
            num2 = shapeViewModel.strokeColor;
        }
        Integer num7 = num2;
        if ((i7 & 4) != 0) {
            num3 = shapeViewModel.strokeWidth;
        }
        Integer num8 = num3;
        if ((i7 & 8) != 0) {
            num4 = shapeViewModel.startColor;
        }
        Integer num9 = num4;
        if ((i7 & 16) != 0) {
            num5 = shapeViewModel.endColor;
        }
        Integer num10 = num5;
        if ((i7 & 32) != 0) {
            num6 = shapeViewModel.textColor;
        }
        Integer num11 = num6;
        if ((i7 & 64) != 0) {
            str = shapeViewModel.text;
        }
        return shapeViewModel.copy(num, num7, num8, num9, num10, num11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSolidColor() {
        return this.solidColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStrokeColor() {
        return this.strokeColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getStrokeWidth() {
        return this.strokeWidth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getStartColor() {
        return this.startColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getEndColor() {
        return this.endColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final ShapeViewModel copy(Integer solidColor, Integer strokeColor, Integer strokeWidth, Integer startColor, Integer endColor, Integer textColor, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new ShapeViewModel(solidColor, strokeColor, strokeWidth, startColor, endColor, textColor, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShapeViewModel)) {
            return false;
        }
        ShapeViewModel shapeViewModel = (ShapeViewModel) other;
        return Intrinsics.areEqual(this.solidColor, shapeViewModel.solidColor) && Intrinsics.areEqual(this.strokeColor, shapeViewModel.strokeColor) && Intrinsics.areEqual(this.strokeWidth, shapeViewModel.strokeWidth) && Intrinsics.areEqual(this.startColor, shapeViewModel.startColor) && Intrinsics.areEqual(this.endColor, shapeViewModel.endColor) && Intrinsics.areEqual(this.textColor, shapeViewModel.textColor) && Intrinsics.areEqual(this.text, shapeViewModel.text);
    }

    public final Integer getEndColor() {
        return this.endColor;
    }

    public final Integer getSolidColor() {
        return this.solidColor;
    }

    public final Integer getStartColor() {
        return this.startColor;
    }

    public final Integer getStrokeColor() {
        return this.strokeColor;
    }

    public final Integer getStrokeWidth() {
        return this.strokeWidth;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        Integer num = this.solidColor;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.strokeColor;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.strokeWidth;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.startColor;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.endColor;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.textColor;
        return this.text.hashCode() + ((iHashCode5 + (num6 != null ? num6.hashCode() : 0)) * 31);
    }

    public final void setEndColor(Integer num) {
        this.endColor = num;
    }

    public final void setSolidColor(Integer num) {
        this.solidColor = num;
    }

    public final void setStartColor(Integer num) {
        this.startColor = num;
    }

    public final void setStrokeColor(Integer num) {
        this.strokeColor = num;
    }

    public final void setStrokeWidth(Integer num) {
        this.strokeWidth = num;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public final void setTextColor(Integer num) {
        this.textColor = num;
    }

    public String toString() {
        Integer num = this.solidColor;
        Integer num2 = this.strokeColor;
        Integer num3 = this.strokeWidth;
        Integer num4 = this.startColor;
        Integer num5 = this.endColor;
        Integer num6 = this.textColor;
        String str = this.text;
        StringBuilder sb2 = new StringBuilder("ShapeViewModel(solidColor=");
        sb2.append(num);
        sb2.append(", strokeColor=");
        sb2.append(num2);
        sb2.append(", strokeWidth=");
        sb2.append(num3);
        sb2.append(", startColor=");
        sb2.append(num4);
        sb2.append(", endColor=");
        sb2.append(num5);
        sb2.append(", textColor=");
        sb2.append(num6);
        sb2.append(", text=");
        return e.i(sb2, str, ")");
    }

    public ShapeViewModel(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.solidColor = num;
        this.strokeColor = num2;
        this.strokeWidth = num3;
        this.startColor = num4;
        this.endColor = num5;
        this.textColor = num6;
        this.text = text;
    }

    public /* synthetic */ ShapeViewModel(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : num, (i7 & 2) != 0 ? null : num2, (i7 & 4) != 0 ? null : num3, (i7 & 8) != 0 ? null : num4, (i7 & 16) != 0 ? null : num5, (i7 & 32) == 0 ? num6 : null, (i7 & 64) != 0 ? "" : str);
    }
}
