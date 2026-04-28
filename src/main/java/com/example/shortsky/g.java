package com.example.shortsky;

import W9.p;
import android.os.Parcelable;
import com.example.shortsky.data.ChannelInfo;
import com.example.shortsky.data.HomeDialogListData;
import com.example.shortsky.data.RenWuCountTimeData;
import com.example.shortsky.data.SearchHistoryData;
import com.example.shortsky.model.DayWatchModel;
import com.example.shortsky.model.PlayingAdModel;
import com.example.shortsky.model.VideoRewardRecordModel;
import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Parcelable f19244b;

    public /* synthetic */ g(Parcelable parcelable, int i7) {
        this.f19243a = i7;
        this.f19244b = parcelable;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19243a) {
            case 0:
                MMKV mmkv = (MMKV) obj;
                String key = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv, "mmkv");
                Intrinsics.checkNotNullParameter(key, "key");
                Parcelable parcelableD = mmkv.d(PlayingAdModel.class, key);
                return parcelableD == null ? (PlayingAdModel) this.f19244b : parcelableD;
            case 1:
                MMKV mmkv2 = (MMKV) obj;
                String key2 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv2, "mmkv");
                Intrinsics.checkNotNullParameter(key2, "key");
                Parcelable parcelableD2 = mmkv2.d(DayWatchModel.class, key2);
                return parcelableD2 == null ? (DayWatchModel) this.f19244b : parcelableD2;
            case 2:
                MMKV mmkv3 = (MMKV) obj;
                String key3 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv3, "mmkv");
                Intrinsics.checkNotNullParameter(key3, "key");
                Parcelable parcelableD3 = mmkv3.d(HomeDialogListData.class, key3);
                return parcelableD3 == null ? (HomeDialogListData) this.f19244b : parcelableD3;
            case 3:
                MMKV mmkv4 = (MMKV) obj;
                String key4 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv4, "mmkv");
                Intrinsics.checkNotNullParameter(key4, "key");
                Parcelable parcelableD4 = mmkv4.d(VideoRewardRecordModel.class, key4);
                return parcelableD4 == null ? (VideoRewardRecordModel) this.f19244b : parcelableD4;
            case 4:
                MMKV mmkv5 = (MMKV) obj;
                String key5 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv5, "mmkv");
                Intrinsics.checkNotNullParameter(key5, "key");
                Parcelable parcelableD5 = mmkv5.d(ChannelInfo.class, key5);
                return parcelableD5 == null ? (ChannelInfo) this.f19244b : parcelableD5;
            case 5:
                MMKV mmkv6 = (MMKV) obj;
                String key6 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv6, "mmkv");
                Intrinsics.checkNotNullParameter(key6, "key");
                Parcelable parcelableD6 = mmkv6.d(SearchHistoryData.class, key6);
                return parcelableD6 == null ? (SearchHistoryData) this.f19244b : parcelableD6;
            default:
                MMKV mmkv7 = (MMKV) obj;
                String key7 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv7, "mmkv");
                Intrinsics.checkNotNullParameter(key7, "key");
                Parcelable parcelableD7 = mmkv7.d(RenWuCountTimeData.class, key7);
                return parcelableD7 == null ? (RenWuCountTimeData) this.f19244b : parcelableD7;
        }
    }
}
