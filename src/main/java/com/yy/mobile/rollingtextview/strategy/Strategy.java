package com.yy.mobile.rollingtextview.strategy;

import J9.j;
import Yb.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/Strategy;", "", "<init>", "()V", "NoAnimation", "Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "NormalAnimation", "SameDirectionAnimation", "direction", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "CarryBitAnimation", "NonZeroFirstAnimation", "orderStrategy", "StickyAnimation", "factor", "", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Strategy {
    public static final Strategy INSTANCE = new Strategy();

    private Strategy() {
    }

    public static final CharOrderStrategy CarryBitAnimation(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        return NonZeroFirstAnimation(new CarryBitStrategy(direction));
    }

    public static /* synthetic */ CharOrderStrategy CarryBitAnimation$default(Direction direction, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            direction = Direction.SCROLL_DOWN;
        }
        return CarryBitAnimation(direction);
    }

    public static final CharOrderStrategy NoAnimation() {
        return new SimpleCharOrderStrategy() { // from class: com.yy.mobile.rollingtextview.strategy.Strategy.NoAnimation.1
            @Override // com.yy.mobile.rollingtextview.strategy.SimpleCharOrderStrategy
            public j findCharOrder(char sourceChar, char targetChar, int index, Iterable<Character> order) {
                return new j(l.X(Character.valueOf(targetChar)), Direction.SCROLL_DOWN);
            }
        };
    }

    public static final CharOrderStrategy NonZeroFirstAnimation(CharOrderStrategy orderStrategy) {
        Intrinsics.checkNotNullParameter(orderStrategy, "orderStrategy");
        return new NonZeroFirstStrategy(orderStrategy);
    }

    public static final CharOrderStrategy NormalAnimation() {
        return new NormalAnimationStrategy();
    }

    public static final CharOrderStrategy SameDirectionAnimation(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        return new SameDirectionStrategy(direction, null, 2, null);
    }

    public static final CharOrderStrategy StickyAnimation(double factor) {
        return new StickyStrategy(factor);
    }
}
