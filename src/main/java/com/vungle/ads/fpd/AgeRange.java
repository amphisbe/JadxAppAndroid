package com.vungle.ads.fpd;

import aa.C0710f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/vungle/ads/fpd/AgeRange;", "", "", "id", "Laa/f;", "range", "<init>", "(Ljava/lang/String;IILaa/f;)V", "I", "getId", "()I", "Laa/f;", "getRange", "()Laa/f;", "Companion", "AGE_18_20", "AGE_21_30", "AGE_31_40", "AGE_41_50", "AGE_51_60", "AGE_61_70", "AGE_71_75", "OTHERS", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum AgeRange {
    AGE_18_20(1, new C0710f(18, 20, 1)),
    AGE_21_30(2, new C0710f(21, 30, 1)),
    AGE_31_40(3, new C0710f(31, 40, 1)),
    AGE_41_50(4, new C0710f(41, 50, 1)),
    AGE_51_60(5, new C0710f(51, 60, 1)),
    AGE_61_70(6, new C0710f(61, 70, 1)),
    AGE_71_75(7, new C0710f(71, 75, 1)),
    OTHERS(0, new C0710f(Integer.MIN_VALUE, Integer.MAX_VALUE, 1));


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int id;
    private final C0710f range;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/vungle/ads/fpd/AgeRange$Companion;", "", "()V", "fromAge", "Lcom/vungle/ads/fpd/AgeRange;", "age", "", "fromAge$vungle_ads_release", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AgeRange fromAge$vungle_ads_release(int age) {
            AgeRange ageRange;
            AgeRange[] ageRangeArrValues = AgeRange.values();
            int length = ageRangeArrValues.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    ageRange = null;
                    break;
                }
                ageRange = ageRangeArrValues[i7];
                C0710f range = ageRange.getRange();
                int i9 = range.f9126a;
                if (age <= range.f9127b && i9 <= age) {
                    break;
                }
                i7++;
            }
            return ageRange == null ? AgeRange.OTHERS : ageRange;
        }

        private Companion() {
        }
    }

    AgeRange(int i7, C0710f c0710f) {
        this.id = i7;
        this.range = c0710f;
    }

    public final int getId() {
        return this.id;
    }

    public final C0710f getRange() {
        return this.range;
    }
}
