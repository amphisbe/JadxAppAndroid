package qa;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4748a;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends AbstractC4287e implements InterfaceC4748a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Annotation f36417b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Ia.f fVar, Annotation annotation) {
        super(fVar);
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f36417b = annotation;
    }
}
