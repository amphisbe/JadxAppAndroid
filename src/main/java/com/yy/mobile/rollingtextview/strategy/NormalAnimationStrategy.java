package com.yy.mobile.rollingtextview.strategy;

import J9.j;
import K9.J;
import K9.p;
import K9.t;
import Yb.l;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJI\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/NormalAnimationStrategy;", "Lcom/yy/mobile/rollingtextview/strategy/SimpleCharOrderStrategy;", "<init>", "()V", "T", "", "", "start", "end", "", "subList", "(Ljava/lang/Iterable;II)Ljava/util/List;", "", "sourceChar", "targetChar", TextureRenderKeys.KEY_IS_INDEX, "order", "LJ9/j;", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "findCharOrder", "(CCILjava/lang/Iterable;)LJ9/j;", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNormalAnimationStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalAnimationStrategy.kt\ncom/yy/mobile/rollingtextview/strategy/NormalAnimationStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n785#2:37\n796#2:38\n1872#2,2:39\n797#2,2:41\n1874#2:43\n799#2:44\n*S KotlinDebug\n*F\n+ 1 NormalAnimationStrategy.kt\ncom/yy/mobile/rollingtextview/strategy/NormalAnimationStrategy\n*L\n34#1:37\n34#1:38\n34#1:39,2\n34#1:41,2\n34#1:43\n34#1:44\n*E\n"})
public class NormalAnimationStrategy extends SimpleCharOrderStrategy {
    private final <T> List<T> subList(Iterable<? extends T> iterable, int i7, int i9) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (T t10 : iterable) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p.j0();
                throw null;
            }
            if (i7 <= i10 && i10 <= i9) {
                arrayList.add(t10);
            }
            i10 = i11;
        }
        return arrayList;
    }

    @Override // com.yy.mobile.rollingtextview.strategy.SimpleCharOrderStrategy
    public j findCharOrder(char sourceChar, char targetChar, int index, Iterable<Character> order) {
        if (sourceChar == targetChar) {
            return new j(l.X(Character.valueOf(targetChar)), Direction.SCROLL_DOWN);
        }
        if (order == null) {
            return new j(p.f0(Character.valueOf(sourceChar), Character.valueOf(targetChar)), Direction.SCROLL_DOWN);
        }
        int iG0 = t.G0(order, Character.valueOf(sourceChar));
        int iG02 = t.G0(order, Character.valueOf(targetChar));
        if (iG0 < iG02) {
            return new j(subList(order, iG0, iG02), Direction.SCROLL_DOWN);
        }
        List listSubList = subList(order, iG02, iG0);
        Intrinsics.checkNotNullParameter(listSubList, "<this>");
        return new j(new J(listSubList), Direction.SCROLL_UP);
    }
}
