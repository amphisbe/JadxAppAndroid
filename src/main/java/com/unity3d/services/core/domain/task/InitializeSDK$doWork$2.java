package com.unity3d.services.core.domain.task;

import J9.A;
import N9.d;
import P9.e;
import P9.j;
import W9.p;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.services.core.domain.task.InitializeSDK$doWork$2", f = "InitializeSDK.kt", l = {48, 53, 58, 60, 65, 67, 71, 74, 89, 92, 100, 103, 106}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lob/A;", "LJ9/l;", "LJ9/A;", "<anonymous>", "(Lob/A;)LJ9/l;"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nInitializeSDK.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitializeSDK.kt\ncom/unity3d/services/core/domain/task/InitializeSDK$doWork$2\n+ 2 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n24#2:130\n14#2,2:131\n16#2,10:134\n26#2:145\n1#3:133\n1#3:144\n*S KotlinDebug\n*F\n+ 1 InitializeSDK.kt\ncom/unity3d/services/core/domain/task/InitializeSDK$doWork$2\n*L\n41#1:130\n41#1:131,2\n41#1:134,10\n41#1:145\n41#1:144\n*E\n"})
public final class InitializeSDK$doWork$2 extends j implements p {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ InitializeSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeSDK$doWork$2(InitializeSDK initializeSDK, d dVar) {
        super(2, dVar);
        this.this$0 = initializeSDK;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        InitializeSDK$doWork$2 initializeSDK$doWork$2 = new InitializeSDK$doWork$2(this.this$0, dVar);
        initializeSDK$doWork$2.L$0 = obj;
        return initializeSDK$doWork$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x025c A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02b2 A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0302 A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0331 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0171 A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ae A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ca A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d6 A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f6 A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0231 A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0250 A[Catch: all -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, all -> 0x001f, blocks: (B:6:0x0016, B:132:0x0332, B:13:0x002b, B:129:0x0315, B:16:0x0036, B:124:0x02fe, B:126:0x0302, B:19:0x0047, B:117:0x02c7, B:120:0x02d8, B:22:0x0052, B:112:0x02ae, B:114:0x02b2, B:25:0x0060, B:97:0x024a, B:99:0x0250, B:100:0x025b, B:28:0x0078, B:92:0x022d, B:94:0x0231, B:101:0x025c, B:103:0x0267, B:105:0x0271, B:107:0x0277, B:108:0x028b, B:118:0x02d2, B:133:0x0338, B:134:0x033f, B:31:0x0092, B:89:0x020c, B:34:0x00a3, B:84:0x01f2, B:86:0x01f6, B:37:0x00b2, B:76:0x01c4, B:78:0x01ca, B:79:0x01d5, B:40:0x00c8, B:71:0x01aa, B:73:0x01ae, B:80:0x01d6, B:43:0x00dc, B:62:0x016b, B:64:0x0171, B:65:0x0184, B:68:0x018e, B:46:0x00ed, B:58:0x014d, B:49:0x00fb, B:51:0x0116, B:53:0x011c), top: B:145:0x000b }] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.core.domain.task.InitializeSDK$doWork$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // W9.p
    public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
        return ((InitializeSDK$doWork$2) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
    }
}
