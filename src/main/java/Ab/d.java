package Ab;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f328a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ArrayList missingFields, String str, d dVar) {
        super(str, dVar);
        Intrinsics.checkNotNullParameter(missingFields, "missingFields");
        this.f328a = missingFields;
    }
}
