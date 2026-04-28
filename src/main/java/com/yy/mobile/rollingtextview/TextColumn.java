package com.yy.mobile.rollingtextview;

import K9.p;
import K9.t;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.texturerender.TextureRenderKeys;
import com.yy.mobile.rollingtextview.strategy.Direction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b.\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u0016J\u0015\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00100\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00101R$\u00108\u001a\u00020\t2\u0006\u00107\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010=R$\u0010?\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b?\u0010$\u001a\u0004\b@\u0010AR\"\u0010B\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010$\u001a\u0004\bC\u0010A\"\u0004\bD\u0010ER\"\u0010F\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010$\u001a\u0004\bG\u0010A\"\u0004\bH\u0010ER\u0011\u0010J\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bI\u0010;R\u0011\u0010L\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bK\u0010;¨\u0006M"}, d2 = {"Lcom/yy/mobile/rollingtextview/TextColumn;", "", "Lcom/yy/mobile/rollingtextview/TextManager;", "manager", "", "column", "Landroid/graphics/Paint;", "textPaint", "", "", "changeCharList", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "direction", "<init>", "(Lcom/yy/mobile/rollingtextview/TextManager;ILandroid/graphics/Paint;Ljava/util/List;Lcom/yy/mobile/rollingtextview/strategy/Direction;)V", "", TextureRenderKeys.KEY_IS_X, TextureRenderKeys.KEY_IS_Y, "LJ9/A;", "setTextGradient", "(FF)V", "measure", "()V", "currentIndex", "", "offsetPercentage", NotificationCompat.CATEGORY_PROGRESS, "Lcom/yy/mobile/rollingtextview/PreviousProgress;", "onAnimationUpdate", "(IDD)Lcom/yy/mobile/rollingtextview/PreviousProgress;", "onAnimationEnd", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "Lcom/yy/mobile/rollingtextview/TextManager;", "I", "Landroid/graphics/Paint;", "Ljava/util/List;", "getChangeCharList", "()Ljava/util/List;", "setChangeCharList", "(Ljava/util/List;)V", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "getDirection", "()Lcom/yy/mobile/rollingtextview/strategy/Direction;", "setDirection", "(Lcom/yy/mobile/rollingtextview/strategy/Direction;)V", "currentWidth", "F", "getCurrentWidth", "()F", "setCurrentWidth", "(F)V", "animateStartWidth", AppMeasurementSdk.ConditionalUserProperty.VALUE, "currentChar", "C", "getCurrentChar", "()C", "previousEdgeDelta", "D", "edgeDelta", TextureRenderKeys.KEY_IS_INDEX, "getIndex", "()I", "topColor", "getTopColor", "setTopColor", "(I)V", "bottomColor", "getBottomColor", "setBottomColor", "getSourceChar", "sourceChar", "getTargetChar", "targetChar", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextColumn {
    private float animateStartWidth;
    private int bottomColor;
    private List<Character> changeCharList;
    private final int column;
    private char currentChar;
    private float currentWidth;
    private Direction direction;
    private double edgeDelta;
    private int index;
    private final TextManager manager;
    private double previousEdgeDelta;
    private final Paint textPaint;
    private int topColor;

    public TextColumn(TextManager manager, int i7, Paint textPaint, List<Character> changeCharList, Direction direction) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Intrinsics.checkNotNullParameter(changeCharList, "changeCharList");
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.manager = manager;
        this.column = i7;
        this.textPaint = textPaint;
        this.changeCharList = changeCharList;
        this.direction = direction;
        this.currentChar = changeCharList.size() < 2 ? getTargetChar() : getSourceChar();
        this.topColor = -1;
        this.bottomColor = Color.parseColor("#FFC46C");
        measure();
    }

    private static final void draw$drawText(TextColumn textColumn, Canvas canvas, int i7, float f5, float f10) {
        if (i7 < 0 || i7 >= textColumn.changeCharList.size() || textColumn.changeCharList.get(i7).charValue() == 0) {
            return;
        }
        textColumn.setTextGradient(f5, f10);
        canvas.drawText(draw$drawText$charAt(textColumn, i7), 0, 1, f5, f10, textColumn.textPaint);
    }

    private static final char[] draw$drawText$charAt(TextColumn textColumn, int i7) {
        return new char[]{textColumn.changeCharList.get(i7).charValue()};
    }

    public static /* synthetic */ void draw$drawText$default(TextColumn textColumn, Canvas canvas, int i7, float f5, float f10, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            f5 = 0.0f;
        }
        if ((i9 & 16) != 0) {
            f10 = 0.0f;
        }
        draw$drawText(textColumn, canvas, i7, f5, f10);
    }

    private final void setTextGradient(float x3, float y10) {
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        this.textPaint.setShader(new LinearGradient(x3, y10 + fontMetrics.ascent, x3, y10 + fontMetrics.descent, this.topColor, this.bottomColor, Shader.TileMode.CLAMP));
    }

    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.direction.getOrientation() == 0) {
            draw$drawText$default(this, canvas, this.index + 1, ((float) this.edgeDelta) - (this.currentWidth * this.direction.getValue()), 0.0f, 16, null);
            draw$drawText$default(this, canvas, this.index, (float) this.edgeDelta, 0.0f, 16, null);
            draw$drawText$default(this, canvas, this.index - 1, (this.currentWidth * this.direction.getValue()) + ((float) this.edgeDelta), 0.0f, 16, null);
            return;
        }
        draw$drawText$default(this, canvas, this.index + 1, 0.0f, ((float) this.edgeDelta) - (this.manager.getTextHeight() * this.direction.getValue()), 8, null);
        draw$drawText$default(this, canvas, this.index, 0.0f, (float) this.edgeDelta, 8, null);
        draw$drawText$default(this, canvas, this.index - 1, 0.0f, (this.manager.getTextHeight() * this.direction.getValue()) + ((float) this.edgeDelta), 8, null);
    }

    public final int getBottomColor() {
        return this.bottomColor;
    }

    public final List<Character> getChangeCharList() {
        return this.changeCharList;
    }

    public final char getCurrentChar() {
        return this.currentChar;
    }

    public final float getCurrentWidth() {
        return this.currentWidth;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final int getIndex() {
        return this.index;
    }

    public final char getSourceChar() {
        if (this.changeCharList.size() < 2) {
            return (char) 0;
        }
        return ((Character) t.C0(this.changeCharList)).charValue();
    }

    public final char getTargetChar() {
        if (this.changeCharList.isEmpty()) {
            return (char) 0;
        }
        return ((Character) t.L0(this.changeCharList)).charValue();
    }

    public final int getTopColor() {
        return this.topColor;
    }

    public final void measure() {
        float fCharWidth = this.manager.charWidth(this.currentChar, this.textPaint);
        this.currentWidth = fCharWidth;
        this.animateStartWidth = fCharWidth;
    }

    public final void onAnimationEnd() {
        this.currentChar = getTargetChar();
        this.edgeDelta = 0.0d;
        this.previousEdgeDelta = 0.0d;
    }

    public final PreviousProgress onAnimationUpdate(int currentIndex, double offsetPercentage, double progress) {
        double textHeight;
        int value;
        float fCharWidth;
        if (this.index != currentIndex) {
            this.animateStartWidth = this.currentWidth;
        }
        this.index = currentIndex;
        this.currentChar = this.changeCharList.get(currentIndex).charValue();
        double d9 = (1.0d - progress) * this.previousEdgeDelta;
        if (this.direction.getOrientation() == 0) {
            textHeight = ((double) this.currentWidth) * offsetPercentage;
            value = this.direction.getValue();
        } else {
            textHeight = ((double) this.manager.getTextHeight()) * offsetPercentage;
            value = this.direction.getValue();
        }
        this.edgeDelta = (textHeight * ((double) value)) + d9;
        if (offsetPercentage <= 0.5d) {
            fCharWidth = this.manager.charWidth(this.currentChar, this.textPaint);
        } else {
            List<Character> list = this.changeCharList;
            fCharWidth = this.manager.charWidth(list.get(Math.min(currentIndex + 1, p.e0(list))).charValue(), this.textPaint);
        }
        if (offsetPercentage > 0.0d) {
            float f5 = this.animateStartWidth;
            fCharWidth = (float) ((((double) (fCharWidth - f5)) * offsetPercentage) + ((double) f5));
        }
        float f10 = fCharWidth;
        this.currentWidth = f10;
        return new PreviousProgress(this.index, offsetPercentage, progress, this.currentChar, f10);
    }

    public final void setBottomColor(int i7) {
        this.bottomColor = i7;
    }

    public final void setChangeCharList(List<Character> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.changeCharList = list;
    }

    public final void setCurrentWidth(float f5) {
        this.currentWidth = f5;
    }

    public final void setDirection(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "<set-?>");
        this.direction = direction;
    }

    public final void setTopColor(int i7) {
        this.topColor = i7;
    }
}
