package com.vungle.ads.fpd;

import aa.C0710f;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/vungle/ads/fpd/MonthlyHousingCosts;", "", "", "id", "Laa/f;", "range", "<init>", "(Ljava/lang/String;IILaa/f;)V", "I", "getId", "()I", "Laa/f;", "getRange", "()Laa/f;", "Companion", "UNDER_500", "FROM_500_TO_1000", "FROM_1000_TO_1500", "FROM_1500_TO_2000", "FROM_2000_TO_2500", "FROM_2500_TO_3000", "FROM_3000_TO_3500", "FROM_3500_TO_4000", "FROM_4000_TO_4500", "OVER_4500", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum MonthlyHousingCosts {
    UNDER_500(0, new C0710f(Integer.MIN_VALUE, 500, 1)),
    FROM_500_TO_1000(1, new C0710f(501, 1000, 1)),
    FROM_1000_TO_1500(2, new C0710f(1001, 1500, 1)),
    FROM_1500_TO_2000(3, new C0710f(1501, 2000, 1)),
    FROM_2000_TO_2500(4, new C0710f(2001, 2500, 1)),
    FROM_2500_TO_3000(5, new C0710f(2501, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, 1)),
    FROM_3000_TO_3500(6, new C0710f(3001, 3500, 1)),
    FROM_3500_TO_4000(7, new C0710f(3501, 4000, 1)),
    FROM_4000_TO_4500(8, new C0710f(4001, 4500, 1)),
    OVER_4500(9, new C0710f(4501, Integer.MAX_VALUE, 1));


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int id;
    private final C0710f range;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/vungle/ads/fpd/MonthlyHousingCosts$Companion;", "", "()V", "fromCost", "Lcom/vungle/ads/fpd/MonthlyHousingCosts;", "cost", "", "fromCost$vungle_ads_release", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MonthlyHousingCosts fromCost$vungle_ads_release(int cost) {
            MonthlyHousingCosts monthlyHousingCosts;
            MonthlyHousingCosts[] monthlyHousingCostsArrValues = MonthlyHousingCosts.values();
            int length = monthlyHousingCostsArrValues.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    monthlyHousingCosts = null;
                    break;
                }
                monthlyHousingCosts = monthlyHousingCostsArrValues[i7];
                C0710f range = monthlyHousingCosts.getRange();
                int i9 = range.f9126a;
                if (cost <= range.f9127b && i9 <= cost) {
                    break;
                }
                i7++;
            }
            return monthlyHousingCosts == null ? MonthlyHousingCosts.UNDER_500 : monthlyHousingCosts;
        }

        private Companion() {
        }
    }

    MonthlyHousingCosts(int i7, C0710f c0710f) {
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
