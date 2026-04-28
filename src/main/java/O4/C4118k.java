package o4;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import ba.z;
import com.example.shortsky.data.PointRaceData;
import com.example.shortsky.model.PointRuleInfoModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4118k implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35454a;

    public /* synthetic */ C4118k(int i7) {
        this.f35454a = i7;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        Integer num;
        Intent intent;
        Intent intent2;
        Integer num2;
        Bundle arguments;
        Bundle arguments2;
        Boolean bool;
        Bundle arguments3;
        Bundle arguments4;
        Boolean bool2;
        Bundle arguments5;
        Bundle arguments6;
        Boolean bool3;
        Bundle arguments7;
        Bundle arguments8;
        Boolean bool4;
        Bundle arguments9;
        Bundle arguments10;
        Boolean bool5;
        Intent intent3;
        Intent intent4;
        F4.k kVar;
        Intent intent5;
        Intent intent6;
        Integer num3;
        Intent intent7;
        Intent intent8;
        PointRaceData.RecordInfo recordInfo;
        Intent intent9;
        Intent intent10;
        Integer num4;
        Intent intent11;
        Intent intent12;
        PointRuleInfoModel pointRuleInfoModel;
        Intent intent13;
        Intent intent14;
        Long l9;
        Intent intent15;
        Intent intent16;
        Integer num5;
        Intent intent17;
        Intent intent18;
        Integer num6;
        Bundle arguments11;
        Bundle arguments12;
        Boolean bool6;
        Bundle arguments13;
        Bundle arguments14;
        switch (this.f35454a) {
            case 0:
                Activity activity = (Activity) obj;
                z it = (z) obj2;
                Intrinsics.checkNotNullParameter(it, "it");
                String name = it.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra = (activity == null || (intent2 = activity.getIntent()) == null) ? null : intent2.getParcelableExtra(name);
                    num = (Integer) (parcelableExtra instanceof Integer ? parcelableExtra : null);
                } else {
                    Serializable serializableExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getSerializableExtra(name);
                    num = (Integer) (serializableExtra instanceof Integer ? serializableExtra : null);
                }
                if (num == null) {
                    return 0;
                }
                return num;
            case 1:
                Fragment fragment = (Fragment) obj;
                z it2 = (z) obj2;
                Intrinsics.checkNotNullParameter(it2, "it");
                String name2 = it2.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelable = (fragment == null || (arguments2 = fragment.getArguments()) == null) ? null : arguments2.getParcelable(name2);
                    num2 = (Integer) (parcelable instanceof Integer ? parcelable : null);
                } else {
                    Serializable serializable = (fragment == null || (arguments = fragment.getArguments()) == null) ? null : arguments.getSerializable(name2);
                    num2 = (Integer) (serializable instanceof Integer ? serializable : null);
                }
                if (num2 == null) {
                    return 0;
                }
                return num2;
            case 2:
                Fragment fragment2 = (Fragment) obj;
                z it3 = (z) obj2;
                Intrinsics.checkNotNullParameter(it3, "it");
                String name3 = it3.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelable2 = (fragment2 == null || (arguments4 = fragment2.getArguments()) == null) ? null : arguments4.getParcelable(name3);
                    bool = (Boolean) (parcelable2 instanceof Boolean ? parcelable2 : null);
                } else {
                    Serializable serializable2 = (fragment2 == null || (arguments3 = fragment2.getArguments()) == null) ? null : arguments3.getSerializable(name3);
                    bool = (Boolean) (serializable2 instanceof Boolean ? serializable2 : null);
                }
                return bool == null ? Boolean.FALSE : bool;
            case 3:
                Fragment fragment3 = (Fragment) obj;
                z it4 = (z) obj2;
                Intrinsics.checkNotNullParameter(it4, "it");
                String name4 = it4.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelable3 = (fragment3 == null || (arguments6 = fragment3.getArguments()) == null) ? null : arguments6.getParcelable(name4);
                    bool2 = (Boolean) (parcelable3 instanceof Boolean ? parcelable3 : null);
                } else {
                    Serializable serializable3 = (fragment3 == null || (arguments5 = fragment3.getArguments()) == null) ? null : arguments5.getSerializable(name4);
                    bool2 = (Boolean) (serializable3 instanceof Boolean ? serializable3 : null);
                }
                return bool2 == null ? Boolean.FALSE : bool2;
            case 4:
                Fragment fragment4 = (Fragment) obj;
                z it5 = (z) obj2;
                Intrinsics.checkNotNullParameter(it5, "it");
                String name5 = it5.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelable4 = (fragment4 == null || (arguments8 = fragment4.getArguments()) == null) ? null : arguments8.getParcelable(name5);
                    bool3 = (Boolean) (parcelable4 instanceof Boolean ? parcelable4 : null);
                } else {
                    Serializable serializable4 = (fragment4 == null || (arguments7 = fragment4.getArguments()) == null) ? null : arguments7.getSerializable(name5);
                    bool3 = (Boolean) (serializable4 instanceof Boolean ? serializable4 : null);
                }
                return bool3 == null ? Boolean.FALSE : bool3;
            case 5:
                Fragment fragment5 = (Fragment) obj;
                z it6 = (z) obj2;
                Intrinsics.checkNotNullParameter(it6, "it");
                String name6 = it6.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelable5 = (fragment5 == null || (arguments10 = fragment5.getArguments()) == null) ? null : arguments10.getParcelable(name6);
                    bool4 = (Boolean) (parcelable5 instanceof Boolean ? parcelable5 : null);
                } else {
                    Serializable serializable5 = (fragment5 == null || (arguments9 = fragment5.getArguments()) == null) ? null : arguments9.getSerializable(name6);
                    bool4 = (Boolean) (serializable5 instanceof Boolean ? serializable5 : null);
                }
                return bool4 == null ? Boolean.FALSE : bool4;
            case 6:
                Activity activity2 = (Activity) obj;
                z it7 = (z) obj2;
                Intrinsics.checkNotNullParameter(it7, "it");
                String name7 = it7.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelableExtra2 = (activity2 == null || (intent4 = activity2.getIntent()) == null) ? null : intent4.getParcelableExtra(name7);
                    bool5 = (Boolean) (parcelableExtra2 instanceof Boolean ? parcelableExtra2 : null);
                } else {
                    Serializable serializableExtra2 = (activity2 == null || (intent3 = activity2.getIntent()) == null) ? null : intent3.getSerializableExtra(name7);
                    bool5 = (Boolean) (serializableExtra2 instanceof Boolean ? serializableExtra2 : null);
                }
                if (bool5 != null) {
                    return bool5;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            case 7:
                Activity activity3 = (Activity) obj;
                z it8 = (z) obj2;
                Intrinsics.checkNotNullParameter(it8, "it");
                String name8 = it8.getName();
                if (Parcelable.class.isAssignableFrom(F4.k.class)) {
                    Parcelable parcelableExtra3 = (activity3 == null || (intent6 = activity3.getIntent()) == null) ? null : intent6.getParcelableExtra(name8);
                    if (!(parcelableExtra3 instanceof F4.k)) {
                        parcelableExtra3 = null;
                    }
                    kVar = (F4.k) parcelableExtra3;
                } else {
                    Object serializableExtra3 = (activity3 == null || (intent5 = activity3.getIntent()) == null) ? null : intent5.getSerializableExtra(name8);
                    if (!(serializableExtra3 instanceof F4.k)) {
                        serializableExtra3 = null;
                    }
                    kVar = (F4.k) serializableExtra3;
                }
                if (kVar == null) {
                    return null;
                }
                return kVar;
            case 8:
                Activity activity4 = (Activity) obj;
                z it9 = (z) obj2;
                Intrinsics.checkNotNullParameter(it9, "it");
                String name9 = it9.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra4 = (activity4 == null || (intent8 = activity4.getIntent()) == null) ? null : intent8.getParcelableExtra(name9);
                    num3 = (Integer) (parcelableExtra4 instanceof Integer ? parcelableExtra4 : null);
                } else {
                    Serializable serializableExtra4 = (activity4 == null || (intent7 = activity4.getIntent()) == null) ? null : intent7.getSerializableExtra(name9);
                    num3 = (Integer) (serializableExtra4 instanceof Integer ? serializableExtra4 : null);
                }
                if (num3 == null) {
                    return 0;
                }
                return num3;
            case 9:
                Activity activity5 = (Activity) obj;
                z it10 = (z) obj2;
                Intrinsics.checkNotNullParameter(it10, "it");
                String name10 = it10.getName();
                if (Parcelable.class.isAssignableFrom(PointRaceData.RecordInfo.class)) {
                    Parcelable parcelableExtra5 = (activity5 == null || (intent10 = activity5.getIntent()) == null) ? null : intent10.getParcelableExtra(name10);
                    recordInfo = (PointRaceData.RecordInfo) (parcelableExtra5 instanceof PointRaceData.RecordInfo ? parcelableExtra5 : null);
                } else {
                    Serializable serializableExtra5 = (activity5 == null || (intent9 = activity5.getIntent()) == null) ? null : intent9.getSerializableExtra(name10);
                    recordInfo = (PointRaceData.RecordInfo) (serializableExtra5 instanceof PointRaceData.RecordInfo ? serializableExtra5 : null);
                }
                if (recordInfo != null) {
                    return recordInfo;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.data.PointRaceData.RecordInfo");
            case 10:
                Activity activity6 = (Activity) obj;
                z it11 = (z) obj2;
                Intrinsics.checkNotNullParameter(it11, "it");
                String name11 = it11.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra6 = (activity6 == null || (intent12 = activity6.getIntent()) == null) ? null : intent12.getParcelableExtra(name11);
                    num4 = (Integer) (parcelableExtra6 instanceof Integer ? parcelableExtra6 : null);
                } else {
                    Serializable serializableExtra6 = (activity6 == null || (intent11 = activity6.getIntent()) == null) ? null : intent11.getSerializableExtra(name11);
                    num4 = (Integer) (serializableExtra6 instanceof Integer ? serializableExtra6 : null);
                }
                if (num4 == null) {
                    return 0;
                }
                return num4;
            case 11:
                Activity activity7 = (Activity) obj;
                z it12 = (z) obj2;
                Intrinsics.checkNotNullParameter(it12, "it");
                String name12 = it12.getName();
                if (Parcelable.class.isAssignableFrom(PointRuleInfoModel.class)) {
                    Parcelable parcelableExtra7 = (activity7 == null || (intent14 = activity7.getIntent()) == null) ? null : intent14.getParcelableExtra(name12);
                    if (!(parcelableExtra7 instanceof PointRuleInfoModel)) {
                        parcelableExtra7 = null;
                    }
                    pointRuleInfoModel = (PointRuleInfoModel) parcelableExtra7;
                } else {
                    Object serializableExtra7 = (activity7 == null || (intent13 = activity7.getIntent()) == null) ? null : intent13.getSerializableExtra(name12);
                    if (!(serializableExtra7 instanceof PointRuleInfoModel)) {
                        serializableExtra7 = null;
                    }
                    pointRuleInfoModel = (PointRuleInfoModel) serializableExtra7;
                }
                if (pointRuleInfoModel == null) {
                    return null;
                }
                return pointRuleInfoModel;
            case 12:
                Activity activity8 = (Activity) obj;
                z it13 = (z) obj2;
                Intrinsics.checkNotNullParameter(it13, "it");
                String name13 = it13.getName();
                if (Parcelable.class.isAssignableFrom(Long.class)) {
                    Parcelable parcelableExtra8 = (activity8 == null || (intent16 = activity8.getIntent()) == null) ? null : intent16.getParcelableExtra(name13);
                    l9 = (Long) (parcelableExtra8 instanceof Long ? parcelableExtra8 : null);
                } else {
                    Serializable serializableExtra8 = (activity8 == null || (intent15 = activity8.getIntent()) == null) ? null : intent15.getSerializableExtra(name13);
                    l9 = (Long) (serializableExtra8 instanceof Long ? serializableExtra8 : null);
                }
                if (l9 != null) {
                    return l9;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            case 13:
                Activity activity9 = (Activity) obj;
                z it14 = (z) obj2;
                Intrinsics.checkNotNullParameter(it14, "it");
                String name14 = it14.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra9 = (activity9 == null || (intent18 = activity9.getIntent()) == null) ? null : intent18.getParcelableExtra(name14);
                    num5 = (Integer) (parcelableExtra9 instanceof Integer ? parcelableExtra9 : null);
                } else {
                    Serializable serializableExtra9 = (activity9 == null || (intent17 = activity9.getIntent()) == null) ? null : intent17.getSerializableExtra(name14);
                    num5 = (Integer) (serializableExtra9 instanceof Integer ? serializableExtra9 : null);
                }
                if (num5 == null) {
                    return 0;
                }
                return num5;
            case 14:
                Fragment fragment6 = (Fragment) obj;
                z it15 = (z) obj2;
                Intrinsics.checkNotNullParameter(it15, "it");
                String name15 = it15.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelable6 = (fragment6 == null || (arguments12 = fragment6.getArguments()) == null) ? null : arguments12.getParcelable(name15);
                    num6 = (Integer) (parcelable6 instanceof Integer ? parcelable6 : null);
                } else {
                    Serializable serializable6 = (fragment6 == null || (arguments11 = fragment6.getArguments()) == null) ? null : arguments11.getSerializable(name15);
                    num6 = (Integer) (serializable6 instanceof Integer ? serializable6 : null);
                }
                if (num6 == null) {
                    return 0;
                }
                return num6;
            default:
                Fragment fragment7 = (Fragment) obj;
                z it16 = (z) obj2;
                Intrinsics.checkNotNullParameter(it16, "it");
                String name16 = it16.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelable7 = (fragment7 == null || (arguments14 = fragment7.getArguments()) == null) ? null : arguments14.getParcelable(name16);
                    bool6 = (Boolean) (parcelable7 instanceof Boolean ? parcelable7 : null);
                } else {
                    Serializable serializable7 = (fragment7 == null || (arguments13 = fragment7.getArguments()) == null) ? null : arguments13.getSerializable(name16);
                    bool6 = (Boolean) (serializable7 instanceof Boolean ? serializable7 : null);
                }
                return bool6 == null ? Boolean.FALSE : bool6;
        }
    }
}
