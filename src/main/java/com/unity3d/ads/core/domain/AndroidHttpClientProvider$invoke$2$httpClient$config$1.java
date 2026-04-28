package com.unity3d.ads.core.domain;

import J9.A;
import J9.k;
import J9.l;
import N9.d;
import P9.e;
import P9.j;
import W9.p;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.domain.task.ConfigFileFromLocalStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.ads.core.domain.AndroidHttpClientProvider$invoke$2$httpClient$config$1", f = "AndroidHttpClientProvider.kt", l = {104}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "Lcom/unity3d/services/core/configuration/Configuration;", "<anonymous>", "(Lob/A;)Lcom/unity3d/services/core/configuration/Configuration;"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAndroidHttpClientProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidHttpClientProvider.kt\ncom/unity3d/ads/core/domain/AndroidHttpClientProvider$invoke$2$httpClient$config$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
public final class AndroidHttpClientProvider$invoke$2$httpClient$config$1 extends j implements p {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidHttpClientProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHttpClientProvider$invoke$2$httpClient$config$1(AndroidHttpClientProvider androidHttpClientProvider, d dVar) {
        super(2, dVar);
        this.this$0 = androidHttpClientProvider;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        AndroidHttpClientProvider$invoke$2$httpClient$config$1 androidHttpClientProvider$invoke$2$httpClient$config$1 = new AndroidHttpClientProvider$invoke$2$httpClient$config$1(this.this$0, dVar);
        androidHttpClientProvider$invoke$2$httpClient$config$1.L$0 = obj;
        return androidHttpClientProvider$invoke$2$httpClient$config$1;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        Object objE;
        Object objMo100invokegIAlus;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.label;
        try {
            if (i7 == 0) {
                I4.d.u(obj);
                ConfigFileFromLocalStorage configFileFromLocalStorage = this.this$0.configFileFromLocalStorage;
                ConfigFileFromLocalStorage.Params params = new ConfigFileFromLocalStorage.Params(null, 1, null);
                this.label = 1;
                objMo100invokegIAlus = configFileFromLocalStorage.mo100invokegIAlus(params, this);
                if (objMo100invokegIAlus == aVar) {
                    return aVar;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
                objMo100invokegIAlus = ((l) obj).f4474a;
            }
            objE = new l(objMo100invokegIAlus);
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        if (objE instanceof k) {
            objE = null;
        }
        l lVar = (l) objE;
        if (lVar == null) {
            return null;
        }
        Object obj2 = lVar.f4474a;
        return (Configuration) (obj2 instanceof k ? null : obj2);
    }

    @Override // W9.p
    public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
        return ((AndroidHttpClientProvider$invoke$2$httpClient$config$1) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
    }
}
