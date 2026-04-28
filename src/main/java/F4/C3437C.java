package f4;

import androidx.view.Observer;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f4.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3437C implements Observer, FunctionAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W9.l f31798b;

    public C3437C(int i7, W9.l function) {
        this.f31797a = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(function, "function");
                this.f31798b = function;
                break;
            case 2:
                Intrinsics.checkNotNullParameter(function, "function");
                this.f31798b = function;
                break;
            case 3:
                Intrinsics.checkNotNullParameter(function, "function");
                this.f31798b = function;
                break;
            case 4:
                Intrinsics.checkNotNullParameter(function, "function");
                this.f31798b = function;
                break;
            case 5:
                Intrinsics.checkNotNullParameter(function, "function");
                this.f31798b = function;
                break;
            default:
                Intrinsics.checkNotNullParameter(function, "function");
                this.f31798b = function;
                break;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f31797a) {
            case 0:
                if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                    break;
                }
                break;
            case 1:
                if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                    break;
                }
                break;
            case 2:
                if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                    break;
                }
                break;
            case 3:
                if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                    break;
                }
                break;
            case 4:
                if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                    break;
                }
                break;
            default:
                if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                    break;
                }
                break;
        }
        return Intrinsics.areEqual(this.f31798b, ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final J9.c getFunctionDelegate() {
        switch (this.f31797a) {
        }
        return this.f31798b;
    }

    public final int hashCode() {
        switch (this.f31797a) {
        }
        return this.f31798b.hashCode();
    }

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        switch (this.f31797a) {
            case 0:
                this.f31798b.invoke(obj);
                break;
            case 1:
                this.f31798b.invoke(obj);
                break;
            case 2:
                this.f31798b.invoke(obj);
                break;
            case 3:
                this.f31798b.invoke(obj);
                break;
            case 4:
                this.f31798b.invoke(obj);
                break;
            default:
                this.f31798b.invoke(obj);
                break;
        }
    }
}
