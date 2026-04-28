package com.example.shortsky;

import W9.p;
import com.example.shortsky.ad.data.AdConfigKvData;
import com.example.shortsky.data.ShareData;
import com.example.shortsky.data.UserData;
import com.example.shortsky.model.LanguageModel;
import com.example.shortsky.model.VideoModel;
import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f19237b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f19238c = new f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f19239d = new f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f19240e = new f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f19241f = new f(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19242a;

    public /* synthetic */ f(int i7) {
        this.f19242a = i7;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19242a) {
            case 0:
                MMKV mmkv = (MMKV) obj;
                String key = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv, "mmkv");
                Intrinsics.checkNotNullParameter(key, "key");
                return mmkv.d(AdConfigKvData.class, key);
            case 1:
                MMKV mmkv2 = (MMKV) obj;
                String key2 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv2, "mmkv");
                Intrinsics.checkNotNullParameter(key2, "key");
                return mmkv2.d(ShareData.class, key2);
            case 2:
                MMKV mmkv3 = (MMKV) obj;
                String key3 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv3, "mmkv");
                Intrinsics.checkNotNullParameter(key3, "key");
                return mmkv3.d(VideoModel.class, key3);
            case 3:
                MMKV mmkv4 = (MMKV) obj;
                String key4 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv4, "mmkv");
                Intrinsics.checkNotNullParameter(key4, "key");
                return mmkv4.d(LanguageModel.class, key4);
            default:
                MMKV mmkv5 = (MMKV) obj;
                String key5 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv5, "mmkv");
                Intrinsics.checkNotNullParameter(key5, "key");
                return mmkv5.d(UserData.class, key5);
        }
    }
}
