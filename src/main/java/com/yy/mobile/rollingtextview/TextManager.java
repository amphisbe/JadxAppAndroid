package com.yy.mobile.rollingtextview;

import J9.j;
import K9.q;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.weapon.p0.t;
import com.yy.mobile.rollingtextview.strategy.Direction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0%0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R$\u00103\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u0011\u00106\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b5\u00102R\u0011\u0010:\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/yy/mobile/rollingtextview/TextManager;", "", "Landroid/graphics/Paint;", "textPaint", "Lcom/yy/mobile/rollingtextview/CharOrderManager;", "charOrderManager", "<init>", "(Landroid/graphics/Paint;Lcom/yy/mobile/rollingtextview/CharOrderManager;)V", "", t.j, "", "charWidth", "(CLandroid/graphics/Paint;)F", "LJ9/A;", "updateFontMetrics", "()V", NotificationCompat.CATEGORY_PROGRESS, "updateAnimation", "(F)V", "onAnimationEnd", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "", "targetText", "setText", "(Ljava/lang/CharSequence;)V", "Landroid/graphics/Paint;", "Lcom/yy/mobile/rollingtextview/CharOrderManager;", "", "map", "Ljava/util/Map;", "", "Lcom/yy/mobile/rollingtextview/TextColumn;", "textColumns", "Ljava/util/List;", "", "charListColumns", "", "letterSpacingExtra", "I", "getLetterSpacingExtra", "()I", "setLetterSpacingExtra", "(I)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "textHeight", "F", "getTextHeight", "()F", "textBaseline", "getTextBaseline", "getCurrentTextWidth", "currentTextWidth", "", "getCurrentText", "()[C", "currentText", "Companion", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextManager.kt\ncom/yy/mobile/rollingtextview/TextManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1#2:125\n1863#3,2:126\n1847#3,9:128\n1863#3,2:137\n1863#3,2:139\n1557#3:141\n1628#3,3:142\n1797#3,3:145\n1557#3:148\n1628#3,3:149\n*S KotlinDebug\n*F\n+ 1 TextManager.kt\ncom/yy/mobile/rollingtextview/TextManager\n*L\n47#1:126,2\n53#1:128,9\n68#1:137,2\n73#1:139,2\n83#1:141\n83#1:142,3\n84#1:145,3\n99#1:148\n99#1:149,3\n*E\n"})
public final class TextManager {
    public static final char EMPTY = 0;
    private List<? extends List<Character>> charListColumns;
    private final CharOrderManager charOrderManager;
    private int letterSpacingExtra;
    private final Map<Character, Float> map;
    private float textBaseline;
    private final List<TextColumn> textColumns;
    private float textHeight;
    private final Paint textPaint;

    public TextManager(Paint textPaint, CharOrderManager charOrderManager) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Intrinsics.checkNotNullParameter(charOrderManager, "charOrderManager");
        this.textPaint = textPaint;
        this.charOrderManager = charOrderManager;
        this.map = new LinkedHashMap(36);
        this.textColumns = new ArrayList();
        List<? extends List<Character>> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        this.charListColumns = listEmptyList;
        updateFontMetrics();
    }

    public final float charWidth(char c5, Paint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        if (c5 == 0) {
            return 0.0f;
        }
        Float f5 = this.map.get(Character.valueOf(c5));
        if (f5 != null) {
            return f5.floatValue();
        }
        float fMeasureText = textPaint.measureText(String.valueOf(c5));
        this.map.put(Character.valueOf(c5), Float.valueOf(fMeasureText));
        return fMeasureText;
    }

    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        for (TextColumn textColumn : this.textColumns) {
            textColumn.draw(canvas);
            canvas.translate(textColumn.getCurrentWidth() + this.letterSpacingExtra, 0.0f);
        }
    }

    public final char[] getCurrentText() {
        int size = this.textColumns.size();
        char[] cArr = new char[size];
        for (int i7 = 0; i7 < size; i7++) {
            cArr[i7] = this.textColumns.get(i7).getCurrentChar();
        }
        return cArr;
    }

    public final float getCurrentTextWidth() {
        int iMax = Math.max(0, this.textColumns.size() - 1) * this.letterSpacingExtra;
        List<TextColumn> list = this.textColumns;
        ArrayList arrayList = new ArrayList(q.k0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((TextColumn) it.next()).getCurrentWidth()));
        }
        Iterator it2 = arrayList.iterator();
        float fFloatValue = 0.0f;
        while (it2.hasNext()) {
            fFloatValue += ((Number) it2.next()).floatValue();
        }
        return fFloatValue + iMax;
    }

    public final int getLetterSpacingExtra() {
        return this.letterSpacingExtra;
    }

    public final float getTextBaseline() {
        return this.textBaseline;
    }

    public final float getTextHeight() {
        return this.textHeight;
    }

    public final void onAnimationEnd() {
        Iterator<T> it = this.textColumns.iterator();
        while (it.hasNext()) {
            ((TextColumn) it.next()).onAnimationEnd();
        }
        this.charOrderManager.afterCharOrder();
    }

    public final void setLetterSpacingExtra(int i7) {
        this.letterSpacingExtra = i7;
    }

    public final void setText(CharSequence targetText) {
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        String str = new String(getCurrentText());
        int iMax = Math.max(str.length(), targetText.length());
        this.charOrderManager.beforeCharOrder(str, targetText);
        this.textColumns.clear();
        for (int i7 = 0; i7 < iMax; i7++) {
            j jVarFindCharOrder = this.charOrderManager.findCharOrder(str, targetText, i7);
            int i9 = i7;
            this.textColumns.add(new TextColumn(this, i9, this.textPaint, (List) jVarFindCharOrder.f4471a, (Direction) jVarFindCharOrder.f4472b));
        }
        List<TextColumn> list = this.textColumns;
        ArrayList arrayList = new ArrayList(q.k0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextColumn) it.next()).getChangeCharList());
        }
        this.charListColumns = arrayList;
    }

    public final void updateAnimation(float progress) {
        PreviousProgress previousProgress = new PreviousProgress(0, 0.0d, progress, (char) 0, 0.0f, 24, null);
        List<TextColumn> list = this.textColumns;
        if (list.isEmpty()) {
            return;
        }
        ListIterator<TextColumn> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            int iPreviousIndex = listIterator.previousIndex();
            TextColumn textColumnPrevious = listIterator.previous();
            NextProgress progress2 = this.charOrderManager.getProgress(previousProgress, iPreviousIndex, this.charListColumns, textColumnPrevious.getIndex());
            previousProgress = textColumnPrevious.onAnimationUpdate(progress2.getCurrentIndex(), progress2.getOffsetPercentage(), progress2.getProgress());
        }
    }

    public final void updateFontMetrics() {
        this.map.clear();
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        float f5 = fontMetrics.bottom;
        float f10 = fontMetrics.top;
        this.textHeight = f5 - f10;
        this.textBaseline = -f10;
        Iterator<T> it = this.textColumns.iterator();
        while (it.hasNext()) {
            ((TextColumn) it.next()).measure();
        }
    }
}
