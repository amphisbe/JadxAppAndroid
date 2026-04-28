package com.yy.mobile.rollingtextview.strategy;

import J9.j;
import K9.C;
import K9.J;
import K9.p;
import K9.t;
import S3.b;
import com.ss.texturerender.TextureRenderKeys;
import com.yy.mobile.rollingtextview.NextProgress;
import com.yy.mobile.rollingtextview.PreviousProgress;
import com.yy.mobile.rollingtextview.util.CircularList;
import com.yy.mobile.rollingtextview.util.ExtraList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0015\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0016\u0010\r\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tj\u0002`\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t0\t2\u0006\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJQ\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00152\u0016\u0010\r\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tj\u0002`\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJG\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b%\u0010&J7\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0004\u0012\u00020\u00150\u001d2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010+R$\u0010/\u001a\u0004\u0018\u00010.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u00105\u001a\u0004\u0018\u00010.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R$\u00108\u001a\u0004\u0018\u00010.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00100\u001a\u0004\b9\u00102\"\u0004\b:\u00104R$\u0010;\u001a\u0004\u0018\u00010.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u00100\u001a\u0004\b<\u00102\"\u0004\b=\u00104R0\u0010>\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/CarryBitStrategy;", "Lcom/yy/mobile/rollingtextview/strategy/SimpleCharOrderStrategy;", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "direction", "<init>", "(Lcom/yy/mobile/rollingtextview/strategy/Direction;)V", "", "sourceText", "targetText", "", "", "", "Lcom/yy/mobile/rollingtextview/strategy/CharPool;", "charPool", "LJ9/A;", "beforeCompute", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;)V", "afterCompute", "()V", "Lcom/yy/mobile/rollingtextview/PreviousProgress;", "previousProgress", "", "columnIndex", "columns", "charIndex", "Lcom/yy/mobile/rollingtextview/NextProgress;", "nextProgress", "(Lcom/yy/mobile/rollingtextview/PreviousProgress;ILjava/util/List;I)Lcom/yy/mobile/rollingtextview/NextProgress;", TextureRenderKeys.KEY_IS_INDEX, "LJ9/j;", "findCharOrder", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/util/List;)LJ9/j;", "rawList", "size", "firstIndex", "first", "last", "circularList", "(Ljava/util/List;IILjava/lang/Character;Ljava/lang/Character;)Ljava/util/List;", "orderList", "determineCharOrder", "(Ljava/util/List;I)LJ9/j;", "determineDirection", "()Lcom/yy/mobile/rollingtextview/strategy/Direction;", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "getDirection", "", "sourceIndex", "[I", "getSourceIndex", "()[I", "setSourceIndex", "([I)V", "targetIndex", "getTargetIndex", "setTargetIndex", "sourceCumulative", "getSourceCumulative", "setSourceCumulative", "targetCumulative", "getTargetCumulative", "setTargetCumulative", "charOrderList", "Ljava/util/List;", "getCharOrderList", "()Ljava/util/List;", "setCharOrderList", "(Ljava/util/List;)V", "", "toBigger", "Z", "getToBigger", "()Z", "setToBigger", "(Z)V", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarryBitStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarryBitStrategy.kt\ncom/yy/mobile/rollingtextview/strategy/CarryBitStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1863#2:178\n1864#2:180\n1863#2,2:181\n785#2:183\n796#2:184\n1872#2,2:185\n797#2,2:187\n1874#2:189\n799#2:190\n1#3:179\n*S KotlinDebug\n*F\n+ 1 CarryBitStrategy.kt\ncom/yy/mobile/rollingtextview/strategy/CarryBitStrategy\n*L\n37#1:178\n37#1:180\n62#1:181,2\n139#1:183\n139#1:184\n139#1:185,2\n139#1:187,2\n139#1:189\n139#1:190\n*E\n"})
public class CarryBitStrategy extends SimpleCharOrderStrategy {
    private List<? extends Collection<Character>> charOrderList;
    private final Direction direction;
    private int[] sourceCumulative;
    private int[] sourceIndex;
    private int[] targetCumulative;
    private int[] targetIndex;
    private boolean toBigger;

    public CarryBitStrategy(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.direction = direction;
        this.toBigger = true;
    }

    @Override // com.yy.mobile.rollingtextview.strategy.SimpleCharOrderStrategy, com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public void afterCompute() {
        this.sourceCumulative = null;
        this.targetCumulative = null;
        this.charOrderList = null;
        this.sourceIndex = null;
        this.targetIndex = null;
    }

    @Override // com.yy.mobile.rollingtextview.strategy.SimpleCharOrderStrategy, com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public void beforeCompute(CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool) {
        Object next;
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        if (sourceText.length() >= 10 || targetText.length() >= 10) {
            throw new IllegalStateException("your text is too long, it may overflow the integer calculation. please use other animation strategy.");
        }
        int iMax = Math.max(sourceText.length(), targetText.length());
        int[] iArr = new int[iMax];
        int[] iArr2 = new int[iMax];
        int[] iArr3 = new int[iMax];
        ArrayList arrayList = new ArrayList();
        char c5 = 0;
        Iterator it = b.O(0, iMax).iterator();
        while (it.hasNext()) {
            int iNextInt = ((C) it).nextInt();
            int i7 = iNextInt - iMax;
            int length = sourceText.length() + i7;
            int length2 = targetText.length() + i7;
            char cCharAt = length >= 0 ? sourceText.charAt(length) : c5;
            char cCharAt2 = length2 >= 0 ? targetText.charAt(length2) : c5;
            Iterator<T> it2 = charPool.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                Collection collection = (Collection) next;
                if (collection.contains(Character.valueOf(cCharAt)) && collection.contains(Character.valueOf(cCharAt2))) {
                    break;
                }
            }
            Collection collection2 = (Collection) next;
            if (collection2 == null) {
                throw new IllegalStateException("the char " + cCharAt + " or " + cCharAt2 + " cannot be found in the charPool,please addCharOrder() before use");
            }
            arrayList.add(collection2);
            Collection collection3 = collection2;
            iArr[iNextInt] = Math.max(t.G0(collection3, Character.valueOf(cCharAt)) - 1, -1);
            iArr2[iNextInt] = Math.max(t.G0(collection3, Character.valueOf(cCharAt2)) - 1, -1);
            iArr3[iNextInt] = collection2.size() - 1;
            c5 = 0;
        }
        int[] iArr4 = new int[iMax];
        int[] iArr5 = new int[iMax];
        Iterator it3 = b.O(0, iMax).iterator();
        int iMax2 = 0;
        int iMax3 = 0;
        int i9 = 0;
        while (it3.hasNext()) {
            int iNextInt2 = ((C) it3).nextInt();
            iMax2 = (iMax2 * i9) + Math.max(iArr[iNextInt2], 0);
            iMax3 = (i9 * iMax3) + Math.max(iArr2[iNextInt2], 0);
            i9 = iArr3[iNextInt2];
            iArr4[iNextInt2] = iMax2;
            iArr5[iNextInt2] = iMax3;
        }
        this.sourceIndex = iArr;
        this.targetIndex = iArr2;
        this.sourceCumulative = iArr4;
        this.targetCumulative = iArr5;
        this.charOrderList = arrayList;
        this.toBigger = iMax2 < iMax3;
    }

    public List<Character> circularList(List<Character> rawList, int size, int firstIndex, Character first, Character last) {
        Intrinsics.checkNotNullParameter(rawList, "rawList");
        return new ExtraList(new CircularList(rawList, size, firstIndex), first, last);
    }

    public j determineCharOrder(List<Character> orderList, int index) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        if (this.toBigger) {
            return new j(orderList, Integer.valueOf(index));
        }
        Intrinsics.checkNotNullParameter(orderList, "<this>");
        return new j(new J(orderList), Integer.valueOf((orderList.size() - 1) - index));
    }

    /* JADX INFO: renamed from: determineDirection, reason: from getter */
    public Direction getDirection() {
        return this.direction;
    }

    @Override // com.yy.mobile.rollingtextview.strategy.SimpleCharOrderStrategy, com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public j findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        int[] iArr = this.sourceIndex;
        int[] iArr2 = this.targetIndex;
        int[] iArr3 = this.sourceCumulative;
        int[] iArr4 = this.targetCumulative;
        List<? extends Collection<Character>> list = this.charOrderList;
        if (iArr3 == null || iArr4 == null || list == null || iArr == null || iArr2 == null) {
            throw new IllegalStateException("CarryBitStrategy is in a illegal state, check it's lifecycle");
        }
        Collection<Character> collection = list.get(index);
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : collection) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                p.j0();
                throw null;
            }
            ((Character) obj).getClass();
            if (i7 > 0) {
                arrayList.add(obj);
            }
            i7 = i9;
        }
        int iAbs = Math.abs(iArr3[index] - iArr4[index]) + 1;
        Character ch = iArr[index] == -1 ? (char) 0 : null;
        Character ch2 = iArr2[index] == -1 ? (char) 0 : null;
        int i10 = iArr[index];
        j jVarDetermineCharOrder = determineCharOrder(arrayList, i10 >= 0 ? i10 : 0);
        return new j(circularList((List) jVarDetermineCharOrder.f4471a, iAbs, ((Number) jVarDetermineCharOrder.f4472b).intValue(), ch, ch2), getDirection());
    }

    public final List<Collection<Character>> getCharOrderList() {
        return this.charOrderList;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final int[] getSourceCumulative() {
        return this.sourceCumulative;
    }

    public final int[] getSourceIndex() {
        return this.sourceIndex;
    }

    public final int[] getTargetCumulative() {
        return this.targetCumulative;
    }

    public final int[] getTargetIndex() {
        return this.targetIndex;
    }

    public final boolean getToBigger() {
        return this.toBigger;
    }

    @Override // com.yy.mobile.rollingtextview.strategy.SimpleCharOrderStrategy, com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public NextProgress nextProgress(PreviousProgress previousProgress, int columnIndex, List<? extends List<Character>> columns, int charIndex) {
        Intrinsics.checkNotNullParameter(previousProgress, "previousProgress");
        Intrinsics.checkNotNullParameter(columns, "columns");
        if (columnIndex == columns.size() - 1) {
            return super.nextProgress(previousProgress, columnIndex, columns, charIndex);
        }
        int[] iArr = this.sourceIndex;
        List<? extends Collection<Character>> list = this.charOrderList;
        if (iArr == null || list == null) {
            return super.nextProgress(previousProgress, columnIndex, columns, charIndex);
        }
        int i7 = columnIndex + 1;
        int iMax = Math.max(iArr[i7], 0);
        int size = list.get(i7).size() - 1;
        int currentIndex = previousProgress.getCurrentIndex();
        boolean z3 = this.toBigger;
        int i9 = z3 ? (currentIndex + iMax) / size : (((currentIndex - iMax) - 1) + size) / size;
        return (!z3 ? (currentIndex - iMax) % size == 0 : ((currentIndex + iMax) + 1) % size == 0) ? new NextProgress(i9, 0.0d, previousProgress.getProgress()) : new NextProgress(i9, previousProgress.getOffsetPercentage(), previousProgress.getProgress());
    }

    public final void setCharOrderList(List<? extends Collection<Character>> list) {
        this.charOrderList = list;
    }

    public final void setSourceCumulative(int[] iArr) {
        this.sourceCumulative = iArr;
    }

    public final void setSourceIndex(int[] iArr) {
        this.sourceIndex = iArr;
    }

    public final void setTargetCumulative(int[] iArr) {
        this.targetCumulative = iArr;
    }

    public final void setTargetIndex(int[] iArr) {
        this.targetIndex = iArr;
    }

    public final void setToBigger(boolean z3) {
        this.toBigger = z3;
    }
}
