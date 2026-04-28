package com.example.shortsky.ad.data;

import K9.q;
import com.example.shortsky.ad.model.AdInfoModel;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/example/shortsky/ad/data/AdConfigData;", "", "list", "", "Lcom/example/shortsky/ad/data/AdConfigData$AdConfigItemData;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AdConfigItemData", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdConfigData {
    private final List<AdConfigItemData> list;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006 "}, d2 = {"Lcom/example/shortsky/ad/data/AdConfigData$AdConfigItemData;", "", "ad_id", "", "ad_map", "", "Lcom/example/shortsky/ad/data/AdConfigData$AdConfigItemData$GgInfoMap;", "ad_type", "", "position", "<init>", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAd_id", "()I", "getAd_map", "()Ljava/util/List;", "getAd_type", "()Ljava/lang/String;", "getPosition", "toAdModelList", "Lcom/example/shortsky/ad/model/AdInfoModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "GgInfoMap", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAdConfigData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdConfigData.kt\ncom/example/shortsky/ad/data/AdConfigData$AdConfigItemData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1557#2:66\n1628#2,3:67\n*S KotlinDebug\n*F\n+ 1 AdConfigData.kt\ncom/example/shortsky/ad/data/AdConfigData$AdConfigItemData\n*L\n48#1:66\n48#1:67,3\n*E\n"})
    public static final /* data */ class AdConfigItemData {
        private final int ad_id;
        private final List<GgInfoMap> ad_map;
        private final String ad_type;
        private final String position;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/example/shortsky/ad/data/AdConfigData$AdConfigItemData$GgInfoMap;", "", "gg_code", "", "gg_plat", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGg_code", "()Ljava/lang/String;", "getGg_plat", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class GgInfoMap {
            private final String gg_code;
            private final String gg_plat;

            public GgInfoMap(String gg_code, String gg_plat) {
                Intrinsics.checkNotNullParameter(gg_code, "gg_code");
                Intrinsics.checkNotNullParameter(gg_plat, "gg_plat");
                this.gg_code = gg_code;
                this.gg_plat = gg_plat;
            }

            public static /* synthetic */ GgInfoMap copy$default(GgInfoMap ggInfoMap, String str, String str2, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = ggInfoMap.gg_code;
                }
                if ((i7 & 2) != 0) {
                    str2 = ggInfoMap.gg_plat;
                }
                return ggInfoMap.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getGg_code() {
                return this.gg_code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getGg_plat() {
                return this.gg_plat;
            }

            public final GgInfoMap copy(String gg_code, String gg_plat) {
                Intrinsics.checkNotNullParameter(gg_code, "gg_code");
                Intrinsics.checkNotNullParameter(gg_plat, "gg_plat");
                return new GgInfoMap(gg_code, gg_plat);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GgInfoMap)) {
                    return false;
                }
                GgInfoMap ggInfoMap = (GgInfoMap) other;
                return Intrinsics.areEqual(this.gg_code, ggInfoMap.gg_code) && Intrinsics.areEqual(this.gg_plat, ggInfoMap.gg_plat);
            }

            public final String getGg_code() {
                return this.gg_code;
            }

            public final String getGg_plat() {
                return this.gg_plat;
            }

            public int hashCode() {
                return this.gg_plat.hashCode() + (this.gg_code.hashCode() * 31);
            }

            public String toString() {
                return AbstractC4549a.i("GgInfoMap(gg_code=", this.gg_code, ", gg_plat=", this.gg_plat, ")");
            }
        }

        public AdConfigItemData(int i7, List<GgInfoMap> ad_map, String ad_type, String position) {
            Intrinsics.checkNotNullParameter(ad_map, "ad_map");
            Intrinsics.checkNotNullParameter(ad_type, "ad_type");
            Intrinsics.checkNotNullParameter(position, "position");
            this.ad_id = i7;
            this.ad_map = ad_map;
            this.ad_type = ad_type;
            this.position = position;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AdConfigItemData copy$default(AdConfigItemData adConfigItemData, int i7, List list, String str, String str2, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                i7 = adConfigItemData.ad_id;
            }
            if ((i9 & 2) != 0) {
                list = adConfigItemData.ad_map;
            }
            if ((i9 & 4) != 0) {
                str = adConfigItemData.ad_type;
            }
            if ((i9 & 8) != 0) {
                str2 = adConfigItemData.position;
            }
            return adConfigItemData.copy(i7, list, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getAd_id() {
            return this.ad_id;
        }

        public final List<GgInfoMap> component2() {
            return this.ad_map;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAd_type() {
            return this.ad_type;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPosition() {
            return this.position;
        }

        public final AdConfigItemData copy(int ad_id, List<GgInfoMap> ad_map, String ad_type, String position) {
            Intrinsics.checkNotNullParameter(ad_map, "ad_map");
            Intrinsics.checkNotNullParameter(ad_type, "ad_type");
            Intrinsics.checkNotNullParameter(position, "position");
            return new AdConfigItemData(ad_id, ad_map, ad_type, position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdConfigItemData)) {
                return false;
            }
            AdConfigItemData adConfigItemData = (AdConfigItemData) other;
            return this.ad_id == adConfigItemData.ad_id && Intrinsics.areEqual(this.ad_map, adConfigItemData.ad_map) && Intrinsics.areEqual(this.ad_type, adConfigItemData.ad_type) && Intrinsics.areEqual(this.position, adConfigItemData.position);
        }

        public final int getAd_id() {
            return this.ad_id;
        }

        public final List<GgInfoMap> getAd_map() {
            return this.ad_map;
        }

        public final String getAd_type() {
            return this.ad_type;
        }

        public final String getPosition() {
            return this.position;
        }

        public int hashCode() {
            return this.position.hashCode() + AbstractC3879d.f(AbstractC4549a.d(this.ad_map, Integer.hashCode(this.ad_id) * 31, 31), 31, this.ad_type);
        }

        public final List<AdInfoModel> toAdModelList() {
            List<GgInfoMap> list = this.ad_map;
            ArrayList arrayList = new ArrayList(q.k0(list, 10));
            for (GgInfoMap ggInfoMap : list) {
                arrayList.add(new AdInfoModel(this.ad_id, this.position, ggInfoMap.getGg_plat(), ggInfoMap.getGg_code(), this.ad_type, 0, 0, null, 224, null));
            }
            return arrayList;
        }

        public String toString() {
            int i7 = this.ad_id;
            List<GgInfoMap> list = this.ad_map;
            String str = this.ad_type;
            String str2 = this.position;
            StringBuilder sb2 = new StringBuilder("AdConfigItemData(ad_id=");
            sb2.append(i7);
            sb2.append(", ad_map=");
            sb2.append(list);
            sb2.append(", ad_type=");
            return e.j(sb2, str, ", position=", str2, ")");
        }
    }

    public AdConfigData(List<AdConfigItemData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdConfigData copy$default(AdConfigData adConfigData, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = adConfigData.list;
        }
        return adConfigData.copy(list);
    }

    public final List<AdConfigItemData> component1() {
        return this.list;
    }

    public final AdConfigData copy(List<AdConfigItemData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new AdConfigData(list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AdConfigData) && Intrinsics.areEqual(this.list, ((AdConfigData) other).list);
    }

    public final List<AdConfigItemData> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return "AdConfigData(list=" + this.list + ")";
    }
}
