package Na;

import Za.AbstractC0685y;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0685y f5989c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(List value, AbstractC0685y type) {
        super(value, new Aa.b(type, 8));
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f5989c = type;
    }
}
