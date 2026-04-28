package K4;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4688d;

    public c(String eventName, b method, a type, String appVersion, ArrayList path, ArrayList parameters, String componentId, String pathType, String activityName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(pathType, "pathType");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.f4685a = eventName;
        this.f4686b = path;
        this.f4687c = parameters;
        this.f4688d = activityName;
    }
}
