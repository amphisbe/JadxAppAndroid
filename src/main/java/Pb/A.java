package Pb;

import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class A extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f6398f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(List list, int i7) {
        super(0);
        this.f6397e = i7;
        this.f6398f = list;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f6397e) {
            case 0:
                return this.f6398f;
            case 1:
                return this.f6398f;
            default:
                List list = this.f6398f;
                return Boolean.valueOf(list == null || list.isEmpty());
        }
    }
}
