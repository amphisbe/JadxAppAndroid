package com.yy.mobile.rollingtextview;

import J9.j;
import K9.p;
import K9.r;
import com.ss.texturerender.TextureRenderKeys;
import com.yy.mobile.rollingtextview.strategy.CharOrderStrategy;
import com.yy.mobile.rollingtextview.strategy.Strategy;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0003J9\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00100\u00102\u0006\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/yy/mobile/rollingtextview/CharOrderManager;", "", "<init>", "()V", "", "", "orderList", "LJ9/A;", "addCharOrder", "(Ljava/lang/Iterable;)V", "", "sourceText", "targetText", "", TextureRenderKeys.KEY_IS_INDEX, "LJ9/j;", "", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "findCharOrder", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;I)LJ9/j;", "beforeCharOrder", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "afterCharOrder", "Lcom/yy/mobile/rollingtextview/PreviousProgress;", "previousProgress", "columns", "charIndex", "Lcom/yy/mobile/rollingtextview/NextProgress;", "getProgress", "(Lcom/yy/mobile/rollingtextview/PreviousProgress;ILjava/util/List;I)Lcom/yy/mobile/rollingtextview/NextProgress;", "Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "charStrategy", "Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "getCharStrategy", "()Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "setCharStrategy", "(Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;)V", "", "Ljava/util/LinkedHashSet;", "charOrderList", "Ljava/util/List;", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CharOrderManager {
    private CharOrderStrategy charStrategy = Strategy.NormalAnimation();
    private final List<LinkedHashSet<Character>> charOrderList = new ArrayList();

    public final void addCharOrder(Iterable<Character> orderList) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        ArrayList arrayListH0 = p.h0(0);
        r.o0(orderList, arrayListH0);
        this.charOrderList.add(new LinkedHashSet<>(arrayListH0));
    }

    public final void afterCharOrder() {
        this.charStrategy.afterCompute();
    }

    public final void beforeCharOrder(CharSequence sourceText, CharSequence targetText) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        this.charStrategy.beforeCompute(sourceText, targetText, this.charOrderList);
    }

    public final j findCharOrder(CharSequence sourceText, CharSequence targetText, int index) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        return this.charStrategy.findCharOrder(sourceText, targetText, index, this.charOrderList);
    }

    public final CharOrderStrategy getCharStrategy() {
        return this.charStrategy;
    }

    public final NextProgress getProgress(PreviousProgress previousProgress, int index, List<? extends List<Character>> columns, int charIndex) {
        Intrinsics.checkNotNullParameter(previousProgress, "previousProgress");
        Intrinsics.checkNotNullParameter(columns, "columns");
        return this.charStrategy.nextProgress(previousProgress, index, columns, charIndex);
    }

    public final void setCharStrategy(CharOrderStrategy charOrderStrategy) {
        Intrinsics.checkNotNullParameter(charOrderStrategy, "<set-?>");
        this.charStrategy = charOrderStrategy;
    }
}
