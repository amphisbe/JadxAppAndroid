package e4;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import ba.z;
import com.example.shortsky.model.VideoModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3355c implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31416a;

    public /* synthetic */ C3355c(int i7) {
        this.f31416a = i7;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool;
        Intent intent;
        Intent intent2;
        Long l9;
        Intent intent3;
        Intent intent4;
        Integer num;
        Intent intent5;
        Intent intent6;
        Boolean bool2;
        Intent intent7;
        Intent intent8;
        Integer num2;
        Intent intent9;
        Intent intent10;
        Boolean bool3;
        Intent intent11;
        Intent intent12;
        Long l10;
        Bundle arguments;
        Bundle arguments2;
        VideoModel videoModel;
        Bundle arguments3;
        Bundle arguments4;
        Integer num3;
        Bundle arguments5;
        Bundle arguments6;
        Boolean bool4;
        Bundle arguments7;
        Bundle arguments8;
        Integer num4;
        Bundle arguments9;
        Bundle arguments10;
        VideoModel videoModel2;
        Bundle arguments11;
        Bundle arguments12;
        Integer num5;
        Bundle arguments13;
        Bundle arguments14;
        Boolean bool5;
        Bundle arguments15;
        Bundle arguments16;
        Boolean bool6;
        Bundle arguments17;
        Bundle arguments18;
        Integer num6;
        Bundle arguments19;
        Bundle arguments20;
        String str;
        Intent intent13;
        Intent intent14;
        String str2;
        Intent intent15;
        Intent intent16;
        Integer num7;
        Intent intent17;
        Intent intent18;
        String str3;
        Intent intent19;
        Intent intent20;
        String str4;
        Intent intent21;
        Intent intent22;
        String str5;
        Intent intent23;
        Intent intent24;
        String str6;
        Intent intent25;
        Intent intent26;
        Integer num8;
        Intent intent27;
        Intent intent28;
        Integer num9;
        Intent intent29;
        Intent intent30;
        String str7;
        Intent intent31;
        Intent intent32;
        Integer num10;
        Intent intent33;
        Intent intent34;
        Integer num11;
        Intent intent35;
        Intent intent36;
        String str8;
        Intent intent37;
        Intent intent38;
        String str9;
        Intent intent39;
        Intent intent40;
        switch (this.f31416a) {
            case 0:
                Activity activity = (Activity) obj;
                z it = (z) obj2;
                Intrinsics.checkNotNullParameter(it, "it");
                String name = it.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Object parcelableExtra = (activity == null || (intent2 = activity.getIntent()) == null) ? null : intent2.getParcelableExtra(name);
                    if (!(parcelableExtra instanceof Boolean)) {
                        parcelableExtra = null;
                    }
                    bool = (Boolean) parcelableExtra;
                } else {
                    Serializable serializableExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getSerializableExtra(name);
                    if (!(serializableExtra instanceof Boolean)) {
                        serializableExtra = null;
                    }
                    bool = (Boolean) serializableExtra;
                }
                if (bool == null) {
                    return null;
                }
                return bool;
            case 1:
                Activity activity2 = (Activity) obj;
                z it2 = (z) obj2;
                Intrinsics.checkNotNullParameter(it2, "it");
                String name2 = it2.getName();
                if (Parcelable.class.isAssignableFrom(Long.class)) {
                    Parcelable parcelableExtra2 = (activity2 == null || (intent4 = activity2.getIntent()) == null) ? null : intent4.getParcelableExtra(name2);
                    l9 = (Long) (parcelableExtra2 instanceof Long ? parcelableExtra2 : null);
                } else {
                    Serializable serializableExtra2 = (activity2 == null || (intent3 = activity2.getIntent()) == null) ? null : intent3.getSerializableExtra(name2);
                    l9 = (Long) (serializableExtra2 instanceof Long ? serializableExtra2 : null);
                }
                if (l9 != null) {
                    return l9;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            case 2:
                Activity activity3 = (Activity) obj;
                z it3 = (z) obj2;
                Intrinsics.checkNotNullParameter(it3, "it");
                String name3 = it3.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra3 = (activity3 == null || (intent6 = activity3.getIntent()) == null) ? null : intent6.getParcelableExtra(name3);
                    num = (Integer) (parcelableExtra3 instanceof Integer ? parcelableExtra3 : null);
                } else {
                    Serializable serializableExtra3 = (activity3 == null || (intent5 = activity3.getIntent()) == null) ? null : intent5.getSerializableExtra(name3);
                    num = (Integer) (serializableExtra3 instanceof Integer ? serializableExtra3 : null);
                }
                if (num == null) {
                    return 1;
                }
                return num;
            case 3:
                Activity activity4 = (Activity) obj;
                z it4 = (z) obj2;
                Intrinsics.checkNotNullParameter(it4, "it");
                String name4 = it4.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelableExtra4 = (activity4 == null || (intent8 = activity4.getIntent()) == null) ? null : intent8.getParcelableExtra(name4);
                    bool2 = (Boolean) (parcelableExtra4 instanceof Boolean ? parcelableExtra4 : null);
                } else {
                    Serializable serializableExtra4 = (activity4 == null || (intent7 = activity4.getIntent()) == null) ? null : intent7.getSerializableExtra(name4);
                    bool2 = (Boolean) (serializableExtra4 instanceof Boolean ? serializableExtra4 : null);
                }
                return bool2 == null ? Boolean.FALSE : bool2;
            case 4:
                Activity activity5 = (Activity) obj;
                z it5 = (z) obj2;
                Intrinsics.checkNotNullParameter(it5, "it");
                String name5 = it5.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra5 = (activity5 == null || (intent10 = activity5.getIntent()) == null) ? null : intent10.getParcelableExtra(name5);
                    num2 = (Integer) (parcelableExtra5 instanceof Integer ? parcelableExtra5 : null);
                } else {
                    Serializable serializableExtra5 = (activity5 == null || (intent9 = activity5.getIntent()) == null) ? null : intent9.getSerializableExtra(name5);
                    num2 = (Integer) (serializableExtra5 instanceof Integer ? serializableExtra5 : null);
                }
                if (num2 == null) {
                    return 0;
                }
                return num2;
            case 5:
                Activity activity6 = (Activity) obj;
                z it6 = (z) obj2;
                Intrinsics.checkNotNullParameter(it6, "it");
                String name6 = it6.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelableExtra6 = (activity6 == null || (intent12 = activity6.getIntent()) == null) ? null : intent12.getParcelableExtra(name6);
                    bool3 = (Boolean) (parcelableExtra6 instanceof Boolean ? parcelableExtra6 : null);
                } else {
                    Serializable serializableExtra6 = (activity6 == null || (intent11 = activity6.getIntent()) == null) ? null : intent11.getSerializableExtra(name6);
                    bool3 = (Boolean) (serializableExtra6 instanceof Boolean ? serializableExtra6 : null);
                }
                return bool3 == null ? Boolean.FALSE : bool3;
            case 6:
                Fragment fragment = (Fragment) obj;
                z it7 = (z) obj2;
                Intrinsics.checkNotNullParameter(it7, "it");
                String name7 = it7.getName();
                if (Parcelable.class.isAssignableFrom(Long.class)) {
                    Parcelable parcelable = (fragment == null || (arguments2 = fragment.getArguments()) == null) ? null : arguments2.getParcelable(name7);
                    l10 = (Long) (parcelable instanceof Long ? parcelable : null);
                } else {
                    Serializable serializable = (fragment == null || (arguments = fragment.getArguments()) == null) ? null : arguments.getSerializable(name7);
                    l10 = (Long) (serializable instanceof Long ? serializable : null);
                }
                if (l10 != null) {
                    return l10;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            case 7:
                Fragment fragment2 = (Fragment) obj;
                z it8 = (z) obj2;
                Intrinsics.checkNotNullParameter(it8, "it");
                String name8 = it8.getName();
                if (Parcelable.class.isAssignableFrom(VideoModel.class)) {
                    Parcelable parcelable2 = (fragment2 == null || (arguments4 = fragment2.getArguments()) == null) ? null : arguments4.getParcelable(name8);
                    videoModel = (VideoModel) (parcelable2 instanceof VideoModel ? parcelable2 : null);
                } else {
                    Serializable serializable2 = (fragment2 == null || (arguments3 = fragment2.getArguments()) == null) ? null : arguments3.getSerializable(name8);
                    videoModel = (VideoModel) (serializable2 instanceof VideoModel ? serializable2 : null);
                }
                if (videoModel != null) {
                    return videoModel;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.model.VideoModel");
            case 8:
                Fragment fragment3 = (Fragment) obj;
                z it9 = (z) obj2;
                Intrinsics.checkNotNullParameter(it9, "it");
                String name9 = it9.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelable3 = (fragment3 == null || (arguments6 = fragment3.getArguments()) == null) ? null : arguments6.getParcelable(name9);
                    num3 = (Integer) (parcelable3 instanceof Integer ? parcelable3 : null);
                } else {
                    Serializable serializable3 = (fragment3 == null || (arguments5 = fragment3.getArguments()) == null) ? null : arguments5.getSerializable(name9);
                    num3 = (Integer) (serializable3 instanceof Integer ? serializable3 : null);
                }
                if (num3 != null) {
                    return num3;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            case 9:
                Fragment fragment4 = (Fragment) obj;
                z it10 = (z) obj2;
                Intrinsics.checkNotNullParameter(it10, "it");
                String name10 = it10.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelable4 = (fragment4 == null || (arguments8 = fragment4.getArguments()) == null) ? null : arguments8.getParcelable(name10);
                    bool4 = (Boolean) (parcelable4 instanceof Boolean ? parcelable4 : null);
                } else {
                    Serializable serializable4 = (fragment4 == null || (arguments7 = fragment4.getArguments()) == null) ? null : arguments7.getSerializable(name10);
                    bool4 = (Boolean) (serializable4 instanceof Boolean ? serializable4 : null);
                }
                if (bool4 != null) {
                    return bool4;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            case 10:
                Fragment fragment5 = (Fragment) obj;
                z it11 = (z) obj2;
                Intrinsics.checkNotNullParameter(it11, "it");
                String name11 = it11.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelable5 = (fragment5 == null || (arguments10 = fragment5.getArguments()) == null) ? null : arguments10.getParcelable(name11);
                    num4 = (Integer) (parcelable5 instanceof Integer ? parcelable5 : null);
                } else {
                    Serializable serializable5 = (fragment5 == null || (arguments9 = fragment5.getArguments()) == null) ? null : arguments9.getSerializable(name11);
                    num4 = (Integer) (serializable5 instanceof Integer ? serializable5 : null);
                }
                if (num4 != null) {
                    return num4;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            case 11:
                Fragment fragment6 = (Fragment) obj;
                z it12 = (z) obj2;
                Intrinsics.checkNotNullParameter(it12, "it");
                String name12 = it12.getName();
                if (Parcelable.class.isAssignableFrom(VideoModel.class)) {
                    Parcelable parcelable6 = (fragment6 == null || (arguments12 = fragment6.getArguments()) == null) ? null : arguments12.getParcelable(name12);
                    videoModel2 = (VideoModel) (parcelable6 instanceof VideoModel ? parcelable6 : null);
                } else {
                    Serializable serializable6 = (fragment6 == null || (arguments11 = fragment6.getArguments()) == null) ? null : arguments11.getSerializable(name12);
                    videoModel2 = (VideoModel) (serializable6 instanceof VideoModel ? serializable6 : null);
                }
                if (videoModel2 != null) {
                    return videoModel2;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.model.VideoModel");
            case 12:
                Fragment fragment7 = (Fragment) obj;
                z it13 = (z) obj2;
                Intrinsics.checkNotNullParameter(it13, "it");
                String name13 = it13.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelable7 = (fragment7 == null || (arguments14 = fragment7.getArguments()) == null) ? null : arguments14.getParcelable(name13);
                    num5 = (Integer) (parcelable7 instanceof Integer ? parcelable7 : null);
                } else {
                    Serializable serializable7 = (fragment7 == null || (arguments13 = fragment7.getArguments()) == null) ? null : arguments13.getSerializable(name13);
                    num5 = (Integer) (serializable7 instanceof Integer ? serializable7 : null);
                }
                if (num5 != null) {
                    return num5;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            case 13:
                Fragment fragment8 = (Fragment) obj;
                z it14 = (z) obj2;
                Intrinsics.checkNotNullParameter(it14, "it");
                String name14 = it14.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelable8 = (fragment8 == null || (arguments16 = fragment8.getArguments()) == null) ? null : arguments16.getParcelable(name14);
                    bool5 = (Boolean) (parcelable8 instanceof Boolean ? parcelable8 : null);
                } else {
                    Serializable serializable8 = (fragment8 == null || (arguments15 = fragment8.getArguments()) == null) ? null : arguments15.getSerializable(name14);
                    bool5 = (Boolean) (serializable8 instanceof Boolean ? serializable8 : null);
                }
                if (bool5 != null) {
                    return bool5;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            case 14:
                Fragment fragment9 = (Fragment) obj;
                z it15 = (z) obj2;
                Intrinsics.checkNotNullParameter(it15, "it");
                String name15 = it15.getName();
                if (Parcelable.class.isAssignableFrom(Boolean.class)) {
                    Parcelable parcelable9 = (fragment9 == null || (arguments18 = fragment9.getArguments()) == null) ? null : arguments18.getParcelable(name15);
                    bool6 = (Boolean) (parcelable9 instanceof Boolean ? parcelable9 : null);
                } else {
                    Serializable serializable9 = (fragment9 == null || (arguments17 = fragment9.getArguments()) == null) ? null : arguments17.getSerializable(name15);
                    bool6 = (Boolean) (serializable9 instanceof Boolean ? serializable9 : null);
                }
                if (bool6 != null) {
                    return bool6;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            case 15:
                Fragment fragment10 = (Fragment) obj;
                z it16 = (z) obj2;
                Intrinsics.checkNotNullParameter(it16, "it");
                String name16 = it16.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelable10 = (fragment10 == null || (arguments20 = fragment10.getArguments()) == null) ? null : arguments20.getParcelable(name16);
                    num6 = (Integer) (parcelable10 instanceof Integer ? parcelable10 : null);
                } else {
                    Serializable serializable10 = (fragment10 == null || (arguments19 = fragment10.getArguments()) == null) ? null : arguments19.getSerializable(name16);
                    num6 = (Integer) (serializable10 instanceof Integer ? serializable10 : null);
                }
                if (num6 != null) {
                    return num6;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            case 16:
                Activity activity7 = (Activity) obj;
                z it17 = (z) obj2;
                Intrinsics.checkNotNullParameter(it17, "it");
                String name17 = it17.getName();
                if (Parcelable.class.isAssignableFrom(String.class)) {
                    Parcelable parcelableExtra7 = (activity7 == null || (intent14 = activity7.getIntent()) == null) ? null : intent14.getParcelableExtra(name17);
                    str = (String) (parcelableExtra7 instanceof String ? parcelableExtra7 : null);
                } else {
                    Serializable serializableExtra7 = (activity7 == null || (intent13 = activity7.getIntent()) == null) ? null : intent13.getSerializableExtra(name17);
                    str = (String) (serializableExtra7 instanceof String ? serializableExtra7 : null);
                }
                return str == null ? "" : str;
            case 17:
                Activity activity8 = (Activity) obj;
                z it18 = (z) obj2;
                Intrinsics.checkNotNullParameter(it18, "it");
                String name18 = it18.getName();
                if (Parcelable.class.isAssignableFrom(String.class)) {
                    Parcelable parcelableExtra8 = (activity8 == null || (intent16 = activity8.getIntent()) == null) ? null : intent16.getParcelableExtra(name18);
                    str2 = (String) (parcelableExtra8 instanceof String ? parcelableExtra8 : null);
                } else {
                    Serializable serializableExtra8 = (activity8 == null || (intent15 = activity8.getIntent()) == null) ? null : intent15.getSerializableExtra(name18);
                    str2 = (String) (serializableExtra8 instanceof String ? serializableExtra8 : null);
                }
                return str2 == null ? "" : str2;
            case 18:
                Activity activity9 = (Activity) obj;
                z it19 = (z) obj2;
                Intrinsics.checkNotNullParameter(it19, "it");
                String name19 = it19.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra9 = (activity9 == null || (intent18 = activity9.getIntent()) == null) ? null : intent18.getParcelableExtra(name19);
                    num7 = (Integer) (parcelableExtra9 instanceof Integer ? parcelableExtra9 : null);
                } else {
                    Serializable serializableExtra9 = (activity9 == null || (intent17 = activity9.getIntent()) == null) ? null : intent17.getSerializableExtra(name19);
                    num7 = (Integer) (serializableExtra9 instanceof Integer ? serializableExtra9 : null);
                }
                if (num7 == null) {
                    return 0;
                }
                return num7;
            case 19:
                Activity activity10 = (Activity) obj;
                z it20 = (z) obj2;
                Intrinsics.checkNotNullParameter(it20, "it");
                String name20 = it20.getName();
                if (Parcelable.class.isAssignableFrom(String.class)) {
                    Parcelable parcelableExtra10 = (activity10 == null || (intent20 = activity10.getIntent()) == null) ? null : intent20.getParcelableExtra(name20);
                    str3 = (String) (parcelableExtra10 instanceof String ? parcelableExtra10 : null);
                } else {
                    Serializable serializableExtra10 = (activity10 == null || (intent19 = activity10.getIntent()) == null) ? null : intent19.getSerializableExtra(name20);
                    str3 = (String) (serializableExtra10 instanceof String ? serializableExtra10 : null);
                }
                return str3 == null ? "" : str3;
            case 20:
                Activity activity11 = (Activity) obj;
                z it21 = (z) obj2;
                Intrinsics.checkNotNullParameter(it21, "it");
                String name21 = it21.getName();
                if (Parcelable.class.isAssignableFrom(String.class)) {
                    Parcelable parcelableExtra11 = (activity11 == null || (intent22 = activity11.getIntent()) == null) ? null : intent22.getParcelableExtra(name21);
                    str4 = (String) (parcelableExtra11 instanceof String ? parcelableExtra11 : null);
                } else {
                    Serializable serializableExtra11 = (activity11 == null || (intent21 = activity11.getIntent()) == null) ? null : intent21.getSerializableExtra(name21);
                    str4 = (String) (serializableExtra11 instanceof String ? serializableExtra11 : null);
                }
                return str4 == null ? "" : str4;
            case 21:
                Activity activity12 = (Activity) obj;
                z it22 = (z) obj2;
                Intrinsics.checkNotNullParameter(it22, "it");
                String name22 = it22.getName();
                if (Parcelable.class.isAssignableFrom(String.class)) {
                    Parcelable parcelableExtra12 = (activity12 == null || (intent24 = activity12.getIntent()) == null) ? null : intent24.getParcelableExtra(name22);
                    str5 = (String) (parcelableExtra12 instanceof String ? parcelableExtra12 : null);
                } else {
                    Serializable serializableExtra12 = (activity12 == null || (intent23 = activity12.getIntent()) == null) ? null : intent23.getSerializableExtra(name22);
                    str5 = (String) (serializableExtra12 instanceof String ? serializableExtra12 : null);
                }
                return str5 == null ? "" : str5;
            case 22:
                Activity activity13 = (Activity) obj;
                z it23 = (z) obj2;
                Intrinsics.checkNotNullParameter(it23, "it");
                String name23 = it23.getName();
                if (Parcelable.class.isAssignableFrom(String.class)) {
                    Parcelable parcelableExtra13 = (activity13 == null || (intent26 = activity13.getIntent()) == null) ? null : intent26.getParcelableExtra(name23);
                    str6 = (String) (parcelableExtra13 instanceof String ? parcelableExtra13 : null);
                } else {
                    Serializable serializableExtra13 = (activity13 == null || (intent25 = activity13.getIntent()) == null) ? null : intent25.getSerializableExtra(name23);
                    str6 = (String) (serializableExtra13 instanceof String ? serializableExtra13 : null);
                }
                return str6 == null ? "" : str6;
            case 23:
                Activity activity14 = (Activity) obj;
                z it24 = (z) obj2;
                Intrinsics.checkNotNullParameter(it24, "it");
                String name24 = it24.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra14 = (activity14 == null || (intent28 = activity14.getIntent()) == null) ? null : intent28.getParcelableExtra(name24);
                    num8 = (Integer) (parcelableExtra14 instanceof Integer ? parcelableExtra14 : null);
                } else {
                    Serializable serializableExtra14 = (activity14 == null || (intent27 = activity14.getIntent()) == null) ? null : intent27.getSerializableExtra(name24);
                    num8 = (Integer) (serializableExtra14 instanceof Integer ? serializableExtra14 : null);
                }
                if (num8 == null) {
                    return 0;
                }
                return num8;
            case 24:
                Activity activity15 = (Activity) obj;
                z it25 = (z) obj2;
                Intrinsics.checkNotNullParameter(it25, "it");
                String name25 = it25.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra15 = (activity15 == null || (intent30 = activity15.getIntent()) == null) ? null : intent30.getParcelableExtra(name25);
                    num9 = (Integer) (parcelableExtra15 instanceof Integer ? parcelableExtra15 : null);
                } else {
                    Serializable serializableExtra15 = (activity15 == null || (intent29 = activity15.getIntent()) == null) ? null : intent29.getSerializableExtra(name25);
                    num9 = (Integer) (serializableExtra15 instanceof Integer ? serializableExtra15 : null);
                }
                if (num9 == null) {
                    return 0;
                }
                return num9;
            case 25:
                Activity activity16 = (Activity) obj;
                z it26 = (z) obj2;
                Intrinsics.checkNotNullParameter(it26, "it");
                String name26 = it26.getName();
                if (Parcelable.class.isAssignableFrom(String.class)) {
                    Parcelable parcelableExtra16 = (activity16 == null || (intent32 = activity16.getIntent()) == null) ? null : intent32.getParcelableExtra(name26);
                    str7 = (String) (parcelableExtra16 instanceof String ? parcelableExtra16 : null);
                } else {
                    Serializable serializableExtra16 = (activity16 == null || (intent31 = activity16.getIntent()) == null) ? null : intent31.getSerializableExtra(name26);
                    str7 = (String) (serializableExtra16 instanceof String ? serializableExtra16 : null);
                }
                return str7 == null ? "" : str7;
            case 26:
                Activity activity17 = (Activity) obj;
                z it27 = (z) obj2;
                Intrinsics.checkNotNullParameter(it27, "it");
                String name27 = it27.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra17 = (activity17 == null || (intent34 = activity17.getIntent()) == null) ? null : intent34.getParcelableExtra(name27);
                    num10 = (Integer) (parcelableExtra17 instanceof Integer ? parcelableExtra17 : null);
                } else {
                    Serializable serializableExtra17 = (activity17 == null || (intent33 = activity17.getIntent()) == null) ? null : intent33.getSerializableExtra(name27);
                    num10 = (Integer) (serializableExtra17 instanceof Integer ? serializableExtra17 : null);
                }
                if (num10 == null) {
                    return 0;
                }
                return num10;
            case 27:
                Activity activity18 = (Activity) obj;
                z it28 = (z) obj2;
                Intrinsics.checkNotNullParameter(it28, "it");
                String name28 = it28.getName();
                if (Parcelable.class.isAssignableFrom(Integer.class)) {
                    Parcelable parcelableExtra18 = (activity18 == null || (intent36 = activity18.getIntent()) == null) ? null : intent36.getParcelableExtra(name28);
                    num11 = (Integer) (parcelableExtra18 instanceof Integer ? parcelableExtra18 : null);
                } else {
                    Serializable serializableExtra18 = (activity18 == null || (intent35 = activity18.getIntent()) == null) ? null : intent35.getSerializableExtra(name28);
                    num11 = (Integer) (serializableExtra18 instanceof Integer ? serializableExtra18 : null);
                }
                if (num11 != null) {
                    return num11;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            case 28:
                Activity activity19 = (Activity) obj;
                z it29 = (z) obj2;
                Intrinsics.checkNotNullParameter(it29, "it");
                String name29 = it29.getName();
                if (Parcelable.class.isAssignableFrom(String.class)) {
                    Parcelable parcelableExtra19 = (activity19 == null || (intent38 = activity19.getIntent()) == null) ? null : intent38.getParcelableExtra(name29);
                    str8 = (String) (parcelableExtra19 instanceof String ? parcelableExtra19 : null);
                } else {
                    Serializable serializableExtra19 = (activity19 == null || (intent37 = activity19.getIntent()) == null) ? null : intent37.getSerializableExtra(name29);
                    str8 = (String) (serializableExtra19 instanceof String ? serializableExtra19 : null);
                }
                if (str8 != null) {
                    return str8;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            default:
                Activity activity20 = (Activity) obj;
                z it30 = (z) obj2;
                Intrinsics.checkNotNullParameter(it30, "it");
                String name30 = it30.getName();
                if (Parcelable.class.isAssignableFrom(String.class)) {
                    Parcelable parcelableExtra20 = (activity20 == null || (intent40 = activity20.getIntent()) == null) ? null : intent40.getParcelableExtra(name30);
                    str9 = (String) (parcelableExtra20 instanceof String ? parcelableExtra20 : null);
                } else {
                    Serializable serializableExtra20 = (activity20 == null || (intent39 = activity20.getIntent()) == null) ? null : intent39.getSerializableExtra(name30);
                    str9 = (String) (serializableExtra20 instanceof String ? serializableExtra20 : null);
                }
                if (str9 != null) {
                    return str9;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
    }
}
