package com.litao.slider.model;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/litao/slider/model/IndicatorText;", "", MimeTypes.BASE_TYPE_TEXT, "", TtmlNode.ATTR_TTS_FONT_SIZE, "", "fontColor", "", "(Ljava/lang/String;FI)V", "getFontColor", "()I", "setFontColor", "(I)V", "getFontSize", "()F", "setFontSize", "(F)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IndicatorText {
    private int fontColor;
    private float fontSize;
    private String text;

    public IndicatorText(String text, float f5, int i7) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.fontSize = f5;
        this.fontColor = i7;
    }

    public static /* synthetic */ IndicatorText copy$default(IndicatorText indicatorText, String str, float f5, int i7, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = indicatorText.text;
        }
        if ((i9 & 2) != 0) {
            f5 = indicatorText.fontSize;
        }
        if ((i9 & 4) != 0) {
            i7 = indicatorText.fontColor;
        }
        return indicatorText.copy(str, f5, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFontColor() {
        return this.fontColor;
    }

    public final IndicatorText copy(String text, float fontSize, int fontColor) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new IndicatorText(text, fontSize, fontColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndicatorText)) {
            return false;
        }
        IndicatorText indicatorText = (IndicatorText) other;
        return Intrinsics.areEqual(this.text, indicatorText.text) && Float.compare(this.fontSize, indicatorText.fontSize) == 0 && this.fontColor == indicatorText.fontColor;
    }

    public final int getFontColor() {
        return this.fontColor;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return Integer.hashCode(this.fontColor) + ((Float.hashCode(this.fontSize) + (this.text.hashCode() * 31)) * 31);
    }

    public final void setFontColor(int i7) {
        this.fontColor = i7;
    }

    public final void setFontSize(float f5) {
        this.fontSize = f5;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IndicatorText(text=");
        sb2.append(this.text);
        sb2.append(", fontSize=");
        sb2.append(this.fontSize);
        sb2.append(", fontColor=");
        return e.h(sb2, this.fontColor, ')');
    }

    public /* synthetic */ IndicatorText(String str, float f5, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f5, (i9 & 4) != 0 ? -16777216 : i7);
    }
}
