package com.yy.mobile.rollingtextview.strategy;

import J9.j;
import com.ss.texturerender.TextureRenderKeys;
import com.yy.mobile.rollingtextview.NextProgress;
import com.yy.mobile.rollingtextview.PreviousProgress;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0016\u0010\t\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005j\u0002`\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJQ\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0016\u0010\t\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005j\u0002`\bH&¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\r2\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u00052\u0006\u0010\u0017\u001a\u00020\rH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "", "", "sourceText", "targetText", "", "", "", "Lcom/yy/mobile/rollingtextview/strategy/CharPool;", "charPool", "LJ9/A;", "beforeCompute", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;)V", "", TextureRenderKeys.KEY_IS_INDEX, "LJ9/j;", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "findCharOrder", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/util/List;)LJ9/j;", "Lcom/yy/mobile/rollingtextview/PreviousProgress;", "previousProgress", "columnIndex", "columns", "charIndex", "Lcom/yy/mobile/rollingtextview/NextProgress;", "nextProgress", "(Lcom/yy/mobile/rollingtextview/PreviousProgress;ILjava/util/List;I)Lcom/yy/mobile/rollingtextview/NextProgress;", "afterCompute", "()V", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CharOrderStrategy {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void afterCompute(CharOrderStrategy charOrderStrategy) {
        }

        public static void beforeCompute(CharOrderStrategy charOrderStrategy, CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool) {
            Intrinsics.checkNotNullParameter(sourceText, "sourceText");
            Intrinsics.checkNotNullParameter(targetText, "targetText");
            Intrinsics.checkNotNullParameter(charPool, "charPool");
        }
    }

    void afterCompute();

    void beforeCompute(CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool);

    j findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool);

    NextProgress nextProgress(PreviousProgress previousProgress, int columnIndex, List<? extends List<Character>> columns, int charIndex);
}
