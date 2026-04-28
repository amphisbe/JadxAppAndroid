package com.unity3d.services.core.domain.task;

import J9.A;
import N9.d;
import P9.e;
import P9.j;
import W9.p;
import com.unity3d.services.core.domain.task.InitializeStateLoadWeb;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.services.core.domain.task.InitializeStateLoadWeb$doWork$2", f = "InitializeStateLoadWeb.kt", l = {46, 64, 71}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lob/A;", "LJ9/l;", "Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb$LoadWebResult;", "<anonymous>", "(Lob/A;)LJ9/l;"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nInitializeStateLoadWeb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitializeStateLoadWeb.kt\ncom/unity3d/services/core/domain/task/InitializeStateLoadWeb$doWork$2\n+ 2 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n24#2:110\n14#2,12:111\n26#2:124\n1#3:123\n*S KotlinDebug\n*F\n+ 1 InitializeStateLoadWeb.kt\ncom/unity3d/services/core/domain/task/InitializeStateLoadWeb$doWork$2\n*L\n40#1:110\n40#1:111,12\n40#1:124\n40#1:123\n*E\n"})
public final class InitializeStateLoadWeb$doWork$2 extends j implements p {
    final /* synthetic */ InitializeStateLoadWeb.Params $params;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ InitializeStateLoadWeb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateLoadWeb$doWork$2(InitializeStateLoadWeb.Params params, InitializeStateLoadWeb initializeStateLoadWeb, d dVar) {
        super(2, dVar);
        this.$params = params;
        this.this$0 = initializeStateLoadWeb;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        InitializeStateLoadWeb$doWork$2 initializeStateLoadWeb$doWork$2 = new InitializeStateLoadWeb$doWork$2(this.$params, this.this$0, dVar);
        initializeStateLoadWeb$doWork$2.L$0 = obj;
        return initializeStateLoadWeb$doWork$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014e A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #6 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:8:0x0018, B:54:0x016d, B:58:0x0191, B:60:0x019b, B:63:0x01a6, B:64:0x01b8, B:66:0x01bb, B:67:0x01c7, B:49:0x014a, B:51:0x014e, B:55:0x0171, B:56:0x0183, B:48:0x0145, B:41:0x011b, B:57:0x0184, B:40:0x0117, B:27:0x0072), top: B:83:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0171 A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #6 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:8:0x0018, B:54:0x016d, B:58:0x0191, B:60:0x019b, B:63:0x01a6, B:64:0x01b8, B:66:0x01bb, B:67:0x01c7, B:49:0x014a, B:51:0x014e, B:55:0x0171, B:56:0x0183, B:48:0x0145, B:41:0x011b, B:57:0x0184, B:40:0x0117, B:27:0x0072), top: B:83:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019b A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #6 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:8:0x0018, B:54:0x016d, B:58:0x0191, B:60:0x019b, B:63:0x01a6, B:64:0x01b8, B:66:0x01bb, B:67:0x01c7, B:49:0x014a, B:51:0x014e, B:55:0x0171, B:56:0x0183, B:48:0x0145, B:41:0x011b, B:57:0x0184, B:40:0x0117, B:27:0x0072), top: B:83:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bb A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #6 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:8:0x0018, B:54:0x016d, B:58:0x0191, B:60:0x019b, B:63:0x01a6, B:64:0x01b8, B:66:0x01bb, B:67:0x01c7, B:49:0x014a, B:51:0x014e, B:55:0x0171, B:56:0x0183, B:48:0x0145, B:41:0x011b, B:57:0x0184, B:40:0x0117, B:27:0x0072), top: B:83:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01da  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.unity3d.services.core.network.model.HttpRequest] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.services.core.domain.task.InitializeStateLoadWeb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.core.domain.task.InitializeStateLoadWeb$doWork$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // W9.p
    public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
        return ((InitializeStateLoadWeb$doWork$2) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
    }
}
