package com.yy.mobile.rollingtextview.strategy;

import J9.j;
import W9.a;
import com.ss.texturerender.TextureRenderKeys;
import com.yy.mobile.rollingtextview.NextProgress;
import com.yy.mobile.rollingtextview.PreviousProgress;
import com.yy.mobile.rollingtextview.strategy.NonZeroFirstStrategy;
import com.yy.mobile.rollingtextview.util.CircularList;
import com.yy.mobile.rollingtextview.util.ReplaceList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ<\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\u0010\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0016\u0010\u001c\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u0005j\u0002`\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJQ\u0010\"\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0016\u0010\u001c\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u0005j\u0002`\u001bH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'¨\u0006)"}, d2 = {"Lcom/yy/mobile/rollingtextview/strategy/NonZeroFirstStrategy;", "Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "strategy", "<init>", "(Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;)V", "", "", "list", "", "firstZeroAfterEmpty", "(Ljava/util/List;)I", "lastZeroBeforeEmpty", "Lcom/yy/mobile/rollingtextview/PreviousProgress;", "previousProgress", "columnIndex", "columns", "charIndex", "Lcom/yy/mobile/rollingtextview/NextProgress;", "nextProgress", "(Lcom/yy/mobile/rollingtextview/PreviousProgress;ILjava/util/List;I)Lcom/yy/mobile/rollingtextview/NextProgress;", "LJ9/A;", "afterCompute", "()V", "", "sourceText", "targetText", "", "Lcom/yy/mobile/rollingtextview/strategy/CharPool;", "charPool", "beforeCompute", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;)V", TextureRenderKeys.KEY_IS_INDEX, "LJ9/j;", "Lcom/yy/mobile/rollingtextview/strategy/Direction;", "findCharOrder", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/util/List;)LJ9/j;", "Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "", "sourceZeroFirst", "Z", "targetZeroFirst", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class NonZeroFirstStrategy implements CharOrderStrategy {
    private boolean sourceZeroFirst;
    private final CharOrderStrategy strategy;
    private boolean targetZeroFirst;

    public NonZeroFirstStrategy(CharOrderStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.strategy = strategy;
        this.sourceZeroFirst = true;
        this.targetZeroFirst = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findCharOrder$lambda$0(int i7) {
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findCharOrder$lambda$1(int i7) {
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findCharOrder$lambda$2(int i7) {
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findCharOrder$lambda$3(int i7) {
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findCharOrder$lambda$4(int i7) {
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findCharOrder$lambda$5(int i7) {
        return i7;
    }

    private final int firstZeroAfterEmpty(List<Character> list) {
        Iterator<T> it = list.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            int i9 = i7 + 1;
            char cCharValue = ((Character) it.next()).charValue();
            if (cCharValue == '0') {
                return i7;
            }
            if (cCharValue != 0) {
                return -1;
            }
            i7 = i9;
        }
        return -1;
    }

    private final int lastZeroBeforeEmpty(List<Character> list) {
        ListIterator<Character> listIterator = list.listIterator(list.size());
        int size = list.size();
        while (listIterator.hasPrevious()) {
            char cCharValue = listIterator.previous().charValue();
            size--;
            if (cCharValue == '0') {
                return size;
            }
            if (cCharValue != 0) {
                break;
            }
        }
        return -1;
    }

    @Override // com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public void afterCompute() {
        this.strategy.afterCompute();
    }

    @Override // com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public void beforeCompute(CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        this.strategy.beforeCompute(sourceText, targetText, charPool);
        this.sourceZeroFirst = true;
        this.targetZeroFirst = true;
    }

    @Override // com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public j findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        boolean z3;
        boolean z7;
        List<Character> replaceList;
        CircularList circularList;
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        j jVarFindCharOrder = this.strategy.findCharOrder(sourceText, targetText, index, charPool);
        List<Character> list = (List) jVarFindCharOrder.f4471a;
        Direction direction = (Direction) jVarFindCharOrder.f4472b;
        int iMax = Math.max(sourceText.length(), targetText.length());
        final int iFirstZeroAfterEmpty = firstZeroAfterEmpty(list);
        final int iLastZeroBeforeEmpty = lastZeroBeforeEmpty(list);
        if (!this.sourceZeroFirst || iFirstZeroAfterEmpty == -1 || index == iMax - 1) {
            this.sourceZeroFirst = false;
            z3 = false;
        } else {
            z3 = true;
        }
        if (!this.targetZeroFirst || iLastZeroBeforeEmpty == -1 || index == iMax - 1) {
            this.targetZeroFirst = false;
            z7 = false;
        } else {
            z7 = true;
        }
        if (z3 && z7) {
            final int i7 = 0;
            a aVar = new a() { // from class: r9.a
                @Override // W9.a
                public final Object invoke() {
                    switch (i7) {
                        case 0:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$0(iFirstZeroAfterEmpty));
                        case 1:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$1(iFirstZeroAfterEmpty));
                        case 2:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$2(iFirstZeroAfterEmpty));
                        case 3:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$3(iFirstZeroAfterEmpty));
                        case 4:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$4(iFirstZeroAfterEmpty));
                        default:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$5(iFirstZeroAfterEmpty));
                    }
                }
            };
            final int i9 = 1;
            replaceList = new ReplaceList<>(list, (char) 0, (char) 0, aVar, new a() { // from class: r9.a
                @Override // W9.a
                public final Object invoke() {
                    switch (i9) {
                        case 0:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$0(iLastZeroBeforeEmpty));
                        case 1:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$1(iLastZeroBeforeEmpty));
                        case 2:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$2(iLastZeroBeforeEmpty));
                        case 3:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$3(iLastZeroBeforeEmpty));
                        case 4:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$4(iLastZeroBeforeEmpty));
                        default:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$5(iLastZeroBeforeEmpty));
                    }
                }
            });
        } else if (z3) {
            final int i10 = 2;
            a aVar2 = new a() { // from class: r9.a
                @Override // W9.a
                public final Object invoke() {
                    switch (i10) {
                        case 0:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$0(iFirstZeroAfterEmpty));
                        case 1:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$1(iFirstZeroAfterEmpty));
                        case 2:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$2(iFirstZeroAfterEmpty));
                        case 3:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$3(iFirstZeroAfterEmpty));
                        case 4:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$4(iFirstZeroAfterEmpty));
                        default:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$5(iFirstZeroAfterEmpty));
                    }
                }
            };
            final int i11 = 3;
            replaceList = new ReplaceList<>(list, (char) 0, null, aVar2, new a() { // from class: r9.a
                @Override // W9.a
                public final Object invoke() {
                    switch (i11) {
                        case 0:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$0(iLastZeroBeforeEmpty));
                        case 1:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$1(iLastZeroBeforeEmpty));
                        case 2:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$2(iLastZeroBeforeEmpty));
                        case 3:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$3(iLastZeroBeforeEmpty));
                        case 4:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$4(iLastZeroBeforeEmpty));
                        default:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$5(iLastZeroBeforeEmpty));
                    }
                }
            }, 4, null);
        } else if (z7) {
            final int i12 = 4;
            a aVar3 = new a() { // from class: r9.a
                @Override // W9.a
                public final Object invoke() {
                    switch (i12) {
                        case 0:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$0(iFirstZeroAfterEmpty));
                        case 1:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$1(iFirstZeroAfterEmpty));
                        case 2:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$2(iFirstZeroAfterEmpty));
                        case 3:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$3(iFirstZeroAfterEmpty));
                        case 4:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$4(iFirstZeroAfterEmpty));
                        default:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$5(iFirstZeroAfterEmpty));
                    }
                }
            };
            final int i13 = 5;
            replaceList = new ReplaceList<>(list, null, (char) 0, aVar3, new a() { // from class: r9.a
                @Override // W9.a
                public final Object invoke() {
                    switch (i13) {
                        case 0:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$0(iLastZeroBeforeEmpty));
                        case 1:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$1(iLastZeroBeforeEmpty));
                        case 2:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$2(iLastZeroBeforeEmpty));
                        case 3:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$3(iLastZeroBeforeEmpty));
                        case 4:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$4(iLastZeroBeforeEmpty));
                        default:
                            return Integer.valueOf(NonZeroFirstStrategy.findCharOrder$lambda$5(iLastZeroBeforeEmpty));
                    }
                }
            }, 2, null);
        } else {
            replaceList = list;
        }
        if (z3 && z7) {
            circularList = new CircularList(replaceList, (iLastZeroBeforeEmpty - iFirstZeroAfterEmpty) + 1, iFirstZeroAfterEmpty);
        } else {
            if (!z3) {
                if (z7) {
                    circularList = new CircularList(replaceList, iLastZeroBeforeEmpty + 1, 0, 4, null);
                }
                return new j(replaceList, direction);
            }
            circularList = new CircularList(replaceList, replaceList.size() - iFirstZeroAfterEmpty, iFirstZeroAfterEmpty);
        }
        replaceList = circularList;
        return new j(replaceList, direction);
    }

    @Override // com.yy.mobile.rollingtextview.strategy.CharOrderStrategy
    public NextProgress nextProgress(PreviousProgress previousProgress, int columnIndex, List<? extends List<Character>> columns, int charIndex) {
        Intrinsics.checkNotNullParameter(previousProgress, "previousProgress");
        Intrinsics.checkNotNullParameter(columns, "columns");
        return this.strategy.nextProgress(previousProgress, columnIndex, columns, charIndex);
    }
}
