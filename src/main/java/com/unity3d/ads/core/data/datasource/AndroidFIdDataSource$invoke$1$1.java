package com.unity3d.ads.core.data.datasource;

import J9.A;
import N9.d;
import N9.k;
import O9.a;
import P9.e;
import P9.j;
import W9.l;
import W9.p;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1", f = "AndroidFIdDataSource.kt", l = {19}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "", "<anonymous>", "(Lob/A;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
public final class AndroidFIdDataSource$invoke$1$1 extends j implements p {
    final /* synthetic */ Task<String> $task;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidFIdDataSource$invoke$1$1(Task<String> task, d dVar) {
        super(2, dVar);
        this.$task = task;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        return new AndroidFIdDataSource$invoke$1$1(this.$task, dVar);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f6161a;
        int i7 = this.label;
        if (i7 == 0) {
            I4.d.u(obj);
            Task<String> task = this.$task;
            this.L$0 = task;
            this.label = 1;
            final k kVar = new k(fc.a.t(this));
            final l lVar = new l() { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1$1$1
                {
                    super(1);
                }

                @Override // W9.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return A.f4453a;
                }

                public final void invoke(String str) {
                    kVar.resumeWith(str);
                }
            };
            task.addOnSuccessListener(new OnSuccessListener(lVar) { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$sam$com_google_android_gms_tasks_OnSuccessListener$0
                private final /* synthetic */ l function;

                {
                    Intrinsics.checkNotNullParameter(lVar, "function");
                    this.function = lVar;
                }

                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final /* synthetic */ void onSuccess(Object obj2) {
                    this.function.invoke(obj2);
                }
            });
            task.addOnFailureListener(new OnFailureListener() { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1$1$2
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    kVar.resumeWith(I4.d.e(it));
                }
            });
            obj = kVar.a();
            if (obj == aVar) {
                Intrinsics.checkNotNullParameter(this, "frame");
            }
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return obj;
    }

    @Override // W9.p
    public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
        return ((AndroidFIdDataSource$invoke$1$1) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
    }
}
