package com.yy.mobile.rollingtextview.strategy;

import J9.j;
import K9.p;
import com.ss.texturerender.TextureRenderKeys;
import com.yy.mobile.rollingtextview.NextProgress;
import com.yy.mobile.rollingtextview.PreviousProgress;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0016\u0010\u000b\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u0002`\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J;\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00070\u00072\u0006\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJQ\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00122\u0016\u0010\u000b\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u0002`\nH\u0016¢\u0006\u0004\b!\u0010\"JQ\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00122\u0016\u0010\u000b\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u0002`\nH\u0016¢\u0006\u0004\b!\u0010%JI\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00122\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010&H\u0016¢\u0006\u0004\b!\u0010(¨\u0006)"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/SimpleCharOrderStrategy;", "Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "<init>", "()V", "", "sourceText", "targetText", "", "", "", "Lcom/yy/mobile/rollingtextview/strategy/CharPool;", "charPool", "LJ9/A;", "beforeCompute", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;)V", "afterCompute", "Lcom/yy/mobile/rollingtextview/PreviousProgress;", "previousProgress", "", "columnIndex", "columns", "charIndex", "Lcom/yy/mobile/rollingtextview/NextProgress;", "nextProgress", "(Lcom/yy/mobile/rollingtextview/PreviousProgress;ILjava/util/List;I)Lcom/yy/mobile/rollingtextview/NextProgress;", TextureRenderKeys.KEY_IS_INDEX, "size", "charList", "", "getFactor", "(Lcom/yy/mobile/rollingtextview/PreviousProgress;IILjava/util/List;)D", "LJ9/j;", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "findCharOrder", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/util/List;)LJ9/j;", "sourceChar", "targetChar", "(CCILjava/util/List;)LJ9/j;", "", "order", "(CCILjava/lang/Iterable;)LJ9/j;", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCharOrderStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CharOrderStrategy.kt\ncom/yy/mobile/rollingtextview/strategy/SimpleCharOrderStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
public abstract class SimpleCharOrderStrategy implements CharOrderStrategy {
    @Override // com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public void afterCompute() {
    }

    @Override // com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public void beforeCompute(CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
    }

    @Override // com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public j findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        int iMax = Math.max(sourceText.length(), targetText.length());
        int length = iMax - sourceText.length();
        int length2 = iMax - targetText.length();
        return findCharOrder(index >= length ? sourceText.charAt(index - length) : (char) 0, index >= length2 ? targetText.charAt(index - length2) : (char) 0, index, charPool);
    }

    public double getFactor(PreviousProgress previousProgress, int index, int size, List<Character> charList) {
        Intrinsics.checkNotNullParameter(previousProgress, "previousProgress");
        Intrinsics.checkNotNullParameter(charList, "charList");
        return 1.0d;
    }

    @Override // com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public NextProgress nextProgress(PreviousProgress previousProgress, int columnIndex, List<? extends List<Character>> columns, int charIndex) {
        Intrinsics.checkNotNullParameter(previousProgress, "previousProgress");
        Intrinsics.checkNotNullParameter(columns, "columns");
        double factor = getFactor(previousProgress, columnIndex, columns.size(), columns.get(columnIndex));
        double progress = previousProgress.getProgress() * ((double) (r13.size() - 1));
        int i7 = (int) progress;
        double d9 = 1.0d / factor;
        double d10 = 1.0d - factor;
        double d11 = progress - ((double) i7);
        return new NextProgress(i7, d11 >= d10 ? (d11 * d9) - (d10 * d9) : 0.0d, previousProgress.getProgress());
    }

    public j findCharOrder(char sourceChar, char targetChar, int index, List<? extends Collection<Character>> charPool) {
        Object next;
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        Iterator<T> it = charPool.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Collection collection = (Collection) next;
            if (collection.contains(Character.valueOf(sourceChar)) && collection.contains(Character.valueOf(targetChar))) {
                break;
            }
        }
        return findCharOrder(sourceChar, targetChar, index, (Collection) next);
    }

    public j findCharOrder(char sourceChar, char targetChar, int index, Iterable<Character> order) {
        return new j(p.f0(Character.valueOf(sourceChar), Character.valueOf(targetChar)), Direction.SCROLL_DOWN);
    }
}
