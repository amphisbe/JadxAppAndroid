package f4;

import com.example.shortsky.Config;
import com.example.shortsky.model.DayWatchModel;
import com.example.shortsky.model.PlayingAdModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PlayingAdModel f31854a;

    public U(PlayingAdModel adModel) {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        this.f31854a = adModel;
    }

    public static void a(W9.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Config config = Config.INSTANCE;
        DayWatchModel dayWatchModel = config.getDayWatchModel();
        block.invoke(dayWatchModel);
        config.setDayWatchModel(dayWatchModel);
    }
}
