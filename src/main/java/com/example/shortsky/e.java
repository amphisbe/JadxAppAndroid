package com.example.shortsky;

import W9.q;
import android.os.Parcelable;
import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f19226b = new e(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f19227c = new e(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f19228d = new e(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f19229e = new e(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f19230f = new e(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f19231g = new e(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f19232h = new e(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f19233i = new e(7);
    public static final e j = new e(8);
    public static final e k = new e(9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e f19234l = new e(10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e f19235m = new e(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19236a;

    public /* synthetic */ e(int i7) {
        this.f19236a = i7;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f19236a) {
            case 0:
                MMKV mmkv = (MMKV) obj;
                String k9 = (String) obj2;
                Parcelable v10 = (Parcelable) obj3;
                Intrinsics.checkNotNullParameter(mmkv, "mmkv");
                Intrinsics.checkNotNullParameter(k9, "k");
                Intrinsics.checkNotNullParameter(v10, "v");
                return Boolean.valueOf(mmkv.k(k9, v10));
            case 1:
                MMKV mmkv2 = (MMKV) obj;
                String k10 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv2, "mmkv");
                Intrinsics.checkNotNullParameter(k10, "k");
                return Boolean.valueOf(mmkv2.k(k10, (Parcelable) obj3));
            case 2:
                MMKV mmkv3 = (MMKV) obj;
                String k11 = (String) obj2;
                Parcelable v11 = (Parcelable) obj3;
                Intrinsics.checkNotNullParameter(mmkv3, "mmkv");
                Intrinsics.checkNotNullParameter(k11, "k");
                Intrinsics.checkNotNullParameter(v11, "v");
                return Boolean.valueOf(mmkv3.k(k11, v11));
            case 3:
                MMKV mmkv4 = (MMKV) obj;
                String k12 = (String) obj2;
                Parcelable v12 = (Parcelable) obj3;
                Intrinsics.checkNotNullParameter(mmkv4, "mmkv");
                Intrinsics.checkNotNullParameter(k12, "k");
                Intrinsics.checkNotNullParameter(v12, "v");
                return Boolean.valueOf(mmkv4.k(k12, v12));
            case 4:
                MMKV mmkv5 = (MMKV) obj;
                String k13 = (String) obj2;
                Parcelable v13 = (Parcelable) obj3;
                Intrinsics.checkNotNullParameter(mmkv5, "mmkv");
                Intrinsics.checkNotNullParameter(k13, "k");
                Intrinsics.checkNotNullParameter(v13, "v");
                return Boolean.valueOf(mmkv5.k(k13, v13));
            case 5:
                MMKV mmkv6 = (MMKV) obj;
                String k14 = (String) obj2;
                Parcelable v14 = (Parcelable) obj3;
                Intrinsics.checkNotNullParameter(mmkv6, "mmkv");
                Intrinsics.checkNotNullParameter(k14, "k");
                Intrinsics.checkNotNullParameter(v14, "v");
                return Boolean.valueOf(mmkv6.k(k14, v14));
            case 6:
                MMKV mmkv7 = (MMKV) obj;
                String k15 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv7, "mmkv");
                Intrinsics.checkNotNullParameter(k15, "k");
                return Boolean.valueOf(mmkv7.k(k15, (Parcelable) obj3));
            case 7:
                MMKV mmkv8 = (MMKV) obj;
                String k16 = (String) obj2;
                Parcelable v15 = (Parcelable) obj3;
                Intrinsics.checkNotNullParameter(mmkv8, "mmkv");
                Intrinsics.checkNotNullParameter(k16, "k");
                Intrinsics.checkNotNullParameter(v15, "v");
                return Boolean.valueOf(mmkv8.k(k16, v15));
            case 8:
                MMKV mmkv9 = (MMKV) obj;
                String k17 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv9, "mmkv");
                Intrinsics.checkNotNullParameter(k17, "k");
                return Boolean.valueOf(mmkv9.k(k17, (Parcelable) obj3));
            case 9:
                MMKV mmkv10 = (MMKV) obj;
                String k18 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv10, "mmkv");
                Intrinsics.checkNotNullParameter(k18, "k");
                return Boolean.valueOf(mmkv10.k(k18, (Parcelable) obj3));
            case 10:
                MMKV mmkv11 = (MMKV) obj;
                String k19 = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv11, "mmkv");
                Intrinsics.checkNotNullParameter(k19, "k");
                return Boolean.valueOf(mmkv11.k(k19, (Parcelable) obj3));
            default:
                MMKV mmkv12 = (MMKV) obj;
                String k20 = (String) obj2;
                Parcelable v16 = (Parcelable) obj3;
                Intrinsics.checkNotNullParameter(mmkv12, "mmkv");
                Intrinsics.checkNotNullParameter(k20, "k");
                Intrinsics.checkNotNullParameter(v16, "v");
                return Boolean.valueOf(mmkv12.k(k20, v16));
        }
    }
}
