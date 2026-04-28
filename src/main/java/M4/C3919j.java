package m4;

import com.example.shortsky.modules.h5.H5Activity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m4.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3919j extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f34496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H5Activity f34497f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3919j(H5Activity h5Activity, int i7) {
        super(0);
        this.f34496e = i7;
        this.f34497f = h5Activity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f34496e) {
            case 0:
                return this.f34497f.getViewModelStore();
            default:
                return this.f34497f.getDefaultViewModelCreationExtras();
        }
    }
}
