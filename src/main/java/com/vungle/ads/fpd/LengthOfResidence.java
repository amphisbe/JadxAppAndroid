package com.vungle.ads.fpd;

import aa.C0710f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/vungle/ads/fpd/LengthOfResidence;", "", "", "id", "Laa/f;", "range", "<init>", "(Ljava/lang/String;IILaa/f;)V", "I", "getId", "()I", "Laa/f;", "getRange", "()Laa/f;", "Companion", "LESS_THAN_ONE_YEAR", "ONE_TO_FIVE_YEARS", "SIX_TO_TEN_YEARS", "ELEVEN_TO_TWENTY_YEARS", "TWENTY_ONE_TO_THIRTY_YEARS", "THIRTY_ONE_TO_FORTY_YEARS", "FORTY_ONE_TO_FIFTY_YEARS", "FIFTY_ONE_TO_SIXTY_YEARS", "SIXTY_ONE_TO_SEVENTY_YEARS", "OVER_SEVENTY_ONE_YEARS", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum LengthOfResidence {
    LESS_THAN_ONE_YEAR(0, new C0710f(Integer.MIN_VALUE, 0, 1)),
    ONE_TO_FIVE_YEARS(1, new C0710f(1, 5, 1)),
    SIX_TO_TEN_YEARS(2, new C0710f(6, 10, 1)),
    ELEVEN_TO_TWENTY_YEARS(3, new C0710f(11, 20, 1)),
    TWENTY_ONE_TO_THIRTY_YEARS(4, new C0710f(21, 30, 1)),
    THIRTY_ONE_TO_FORTY_YEARS(5, new C0710f(31, 40, 1)),
    FORTY_ONE_TO_FIFTY_YEARS(6, new C0710f(41, 50, 1)),
    FIFTY_ONE_TO_SIXTY_YEARS(7, new C0710f(51, 60, 1)),
    SIXTY_ONE_TO_SEVENTY_YEARS(8, new C0710f(61, 70, 1)),
    OVER_SEVENTY_ONE_YEARS(9, new C0710f(71, Integer.MAX_VALUE, 1));


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int id;
    private final C0710f range;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/vungle/ads/fpd/LengthOfResidence$Companion;", "", "()V", "fromYears", "Lcom/vungle/ads/fpd/LengthOfResidence;", "years", "", "fromYears$vungle_ads_release", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LengthOfResidence fromYears$vungle_ads_release(int years) {
            LengthOfResidence lengthOfResidence;
            LengthOfResidence[] lengthOfResidenceArrValues = LengthOfResidence.values();
            int length = lengthOfResidenceArrValues.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    lengthOfResidence = null;
                    break;
                }
                lengthOfResidence = lengthOfResidenceArrValues[i7];
                C0710f range = lengthOfResidence.getRange();
                int i9 = range.f9126a;
                if (years <= range.f9127b && i9 <= years) {
                    break;
                }
                i7++;
            }
            return lengthOfResidence == null ? LengthOfResidence.LESS_THAN_ONE_YEAR : lengthOfResidence;
        }

        private Companion() {
        }
    }

    LengthOfResidence(int i7, C0710f c0710f) {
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
