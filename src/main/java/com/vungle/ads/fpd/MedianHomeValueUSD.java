package com.vungle.ads.fpd;

import aa.C0710f;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/vungle/ads/fpd/MedianHomeValueUSD;", "", "", "id", "Laa/f;", "range", "<init>", "(Ljava/lang/String;IILaa/f;)V", "I", "getId", "()I", "Laa/f;", "getRange", "()Laa/f;", "Companion", "UNDER_100K", "FROM_100K_TO_300K", "FROM_300K_TO_500K", "FROM_500K_TO_700K", "FROM_700K_TO_900K", "FROM_900K_TO_1M1", "FROM_1M1_TO_1M3", "FROM_1M3_TO_1M5", "FROM_1M5_TO_1M7", "OVER_1M7", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum MedianHomeValueUSD {
    UNDER_100K(0, new C0710f(Integer.MIN_VALUE, DefaultOggSeeker.MATCH_BYTE_RANGE, 1)),
    FROM_100K_TO_300K(1, new C0710f(100001, 300000, 1)),
    FROM_300K_TO_500K(2, new C0710f(300001, 500000, 1)),
    FROM_500K_TO_700K(3, new C0710f(500001, 700000, 1)),
    FROM_700K_TO_900K(4, new C0710f(700001, 900000, 1)),
    FROM_900K_TO_1M1(5, new C0710f(900001, 1100000, 1)),
    FROM_1M1_TO_1M3(6, new C0710f(1100001, 1300000, 1)),
    FROM_1M3_TO_1M5(7, new C0710f(1300001, 1500000, 1)),
    FROM_1M5_TO_1M7(8, new C0710f(1500001, 1700000, 1)),
    OVER_1M7(9, new C0710f(1700001, Integer.MAX_VALUE, 1));


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int id;
    private final C0710f range;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/vungle/ads/fpd/MedianHomeValueUSD$Companion;", "", "()V", "fromPrice", "Lcom/vungle/ads/fpd/MedianHomeValueUSD;", "price", "", "fromPrice$vungle_ads_release", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MedianHomeValueUSD fromPrice$vungle_ads_release(int price) {
            MedianHomeValueUSD medianHomeValueUSD;
            MedianHomeValueUSD[] medianHomeValueUSDArrValues = MedianHomeValueUSD.values();
            int length = medianHomeValueUSDArrValues.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    medianHomeValueUSD = null;
                    break;
                }
                medianHomeValueUSD = medianHomeValueUSDArrValues[i7];
                C0710f range = medianHomeValueUSD.getRange();
                int i9 = range.f9126a;
                if (price <= range.f9127b && i9 <= price) {
                    break;
                }
                i7++;
            }
            return medianHomeValueUSD == null ? MedianHomeValueUSD.UNDER_100K : medianHomeValueUSD;
        }

        private Companion() {
        }
    }

    MedianHomeValueUSD(int i7, C0710f c0710f) {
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
