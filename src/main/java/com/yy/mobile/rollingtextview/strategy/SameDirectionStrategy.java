package com.yy.mobile.rollingtextview.strategy;

import J9.j;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JQ\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0016\u0010\u0011\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\u0002`\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/SameDirectionStrategy;", "Lcom/yy/mobile/rollingtextview/strategy/SimpleCharOrderStrategy;", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "direction", "Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "otherStrategy", "<init>", "(Lcom/yy/mobile/rollingtextview/strategy/Direction;Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;)V", "", "sourceText", "targetText", "", TextureRenderKeys.KEY_IS_INDEX, "", "", "", "Lcom/yy/mobile/rollingtextview/strategy/CharPool;", "charPool", "LJ9/j;", "findCharOrder", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/util/List;)LJ9/j;", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SameDirectionStrategy extends SimpleCharOrderStrategy {
    private final Direction direction;
    private final CharOrderStrategy otherStrategy;

    public /* synthetic */ SameDirectionStrategy(Direction direction, CharOrderStrategy charOrderStrategy, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(direction, (i7 & 2) != 0 ? Strategy.NormalAnimation() : charOrderStrategy);
    }

    @Override // com.yy.mobile.rollingtextview.strategy.SimpleCharOrderStrategy, com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public j findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        return new j(this.otherStrategy.findCharOrder(sourceText, targetText, index, charPool).f4471a, this.direction);
    }

    public SameDirectionStrategy(Direction direction, CharOrderStrategy otherStrategy) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(otherStrategy, "otherStrategy");
        this.direction = direction;
        this.otherStrategy = otherStrategy;
    }
}
