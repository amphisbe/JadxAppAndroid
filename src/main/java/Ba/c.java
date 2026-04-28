package Ba;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f591c;

    public c(HashMap memberAnnotations, HashMap propertyConstants, HashMap annotationParametersDefaultValues) {
        Intrinsics.checkNotNullParameter(memberAnnotations, "memberAnnotations");
        Intrinsics.checkNotNullParameter(propertyConstants, "propertyConstants");
        Intrinsics.checkNotNullParameter(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.f589a = memberAnnotations;
        this.f590b = propertyConstants;
        this.f591c = annotationParametersDefaultValues;
    }
}
