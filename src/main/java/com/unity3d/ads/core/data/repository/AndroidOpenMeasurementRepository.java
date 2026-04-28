package com.unity3d.ads.core.data.repository;

import F2.f;
import G7.b;
import G7.h;
import G7.i;
import I7.c;
import I7.g;
import J9.A;
import K9.F;
import K9.K;
import K9.x;
import K9.y;
import N9.d;
import O9.a;
import P9.e;
import P9.j;
import W9.p;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.model.OMData;
import com.unity3d.ads.core.data.model.OMResult;
import com.unity3d.ads.core.data.model.OmidOptions;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.AbstractC4133C;
import ob.AbstractC4167w;
import ob.InterfaceC4131A;
import rb.P;
import rb.W;
import rb.c0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010 \u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096@ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J#\u0010&\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0096@ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020$2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u001c\u0010.\u001a\n -*\u0004\u0018\u00010,0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R&\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\n01008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R \u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020205008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020$008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00104R\u0014\u00109\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0016R$\u0010;\u001a\u00020$2\u0006\u0010:\u001a\u00020$8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006?"}, d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidOpenMeasurementRepository;", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "Lob/w;", "mainDispatcher", "Lcom/unity3d/ads/core/data/manager/OmidManager;", "omidManager", "<init>", "(Lob/w;Lcom/unity3d/ads/core/data/manager/OmidManager;)V", "Lcom/google/protobuf/ByteString;", "opportunityId", "LG7/b;", "adSession", "LJ9/A;", "addSession", "(Lcom/google/protobuf/ByteString;LG7/b;)V", "sessionFinished", "(Lcom/google/protobuf/ByteString;)V", "removeSession", "getSession", "(Lcom/google/protobuf/ByteString;)LG7/b;", "Lcom/unity3d/ads/core/data/model/OMData;", "buildOmData", "()Lcom/unity3d/ads/core/data/model/OMData;", "Landroid/content/Context;", "context", "Lcom/unity3d/ads/core/data/model/OMResult;", "activateOM", "(Landroid/content/Context;LN9/d;)Ljava/lang/Object;", "Landroid/webkit/WebView;", "webView", "Lcom/unity3d/ads/core/data/model/OmidOptions;", "options", "startSession", "(Lcom/google/protobuf/ByteString;Landroid/webkit/WebView;Lcom/unity3d/ads/core/data/model/OmidOptions;LN9/d;)Ljava/lang/Object;", "finishSession", "(Lcom/google/protobuf/ByteString;LN9/d;)Ljava/lang/Object;", "", "signalLoaded", "impressionOccurred", "(Lcom/google/protobuf/ByteString;ZLN9/d;)Ljava/lang/Object;", "hasSessionFinished", "(Lcom/google/protobuf/ByteString;)Z", "Lob/w;", "Lcom/unity3d/ads/core/data/manager/OmidManager;", "LG7/i;", "kotlin.jvm.PlatformType", "partner", "LG7/i;", "Lrb/P;", "", "", "activeSessions", "Lrb/P;", "", "finishedSessions", "_isOMActive", "getOmData", "omData", AppMeasurementSdk.ConditionalUserProperty.VALUE, "isOMActive", "()Z", "setOMActive", "(Z)V", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidOpenMeasurementRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOpenMeasurementRepository.kt\ncom/unity3d/ads/core/data/repository/AndroidOpenMeasurementRepository\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,168:1\n230#2,5:169\n230#2,5:174\n230#2,5:179\n230#2,5:184\n*S KotlinDebug\n*F\n+ 1 AndroidOpenMeasurementRepository.kt\ncom/unity3d/ads/core/data/repository/AndroidOpenMeasurementRepository\n*L\n39#1:169,5\n145#1:174,5\n149#1:179,5\n154#1:184,5\n*E\n"})
public final class AndroidOpenMeasurementRepository implements OpenMeasurementRepository {
    private final P _isOMActive;
    private final P activeSessions;
    private final P finishedSessions;
    private final AbstractC4167w mainDispatcher;
    private final OmidManager omidManager;
    private final i partner;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$activateOM$2, reason: invalid class name */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$activateOM$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "Lcom/unity3d/ads/core/data/model/OMResult;", "<anonymous>", "(Lob/A;)Lcom/unity3d/ads/core/data/model/OMResult;"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass2 extends j implements p {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, d dVar) {
            super(2, dVar);
            this.$context = context;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            return AndroidOpenMeasurementRepository.this.new AnonymousClass2(this.$context, dVar);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f6161a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
            if (AndroidOpenMeasurementRepository.this.isOMActive()) {
                return new OMResult.Failure("om_already_active", null, 2, null);
            }
            try {
                AndroidOpenMeasurementRepository.this.omidManager.activate(this.$context);
                AndroidOpenMeasurementRepository androidOpenMeasurementRepository = AndroidOpenMeasurementRepository.this;
                androidOpenMeasurementRepository.setOMActive(androidOpenMeasurementRepository.omidManager.isActive());
                return AndroidOpenMeasurementRepository.this.isOMActive() ? OMResult.Success.INSTANCE : new OMResult.Failure("om_activate_failure_time", null, 2, null);
            } catch (Throwable th) {
                return new OMResult.Failure("uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null));
            }
        }

        @Override // W9.p
        public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
            return ((AnonymousClass2) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$finishSession$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$finishSession$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "Lcom/unity3d/ads/core/data/model/OMResult;", "<anonymous>", "(Lob/A;)Lcom/unity3d/ads/core/data/model/OMResult;"}, k = 3, mv = {1, 8, 0})
    public static final class C31912 extends j implements p {
        final /* synthetic */ ByteString $opportunityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31912(ByteString byteString, d dVar) {
            super(2, dVar);
            this.$opportunityId = byteString;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            return AndroidOpenMeasurementRepository.this.new C31912(this.$opportunityId, dVar);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f6161a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
            if (!AndroidOpenMeasurementRepository.this.isOMActive()) {
                return new OMResult.Failure("om_not_active", null, 2, null);
            }
            b session = AndroidOpenMeasurementRepository.this.getSession(this.$opportunityId);
            if (session == null) {
                return new OMResult.Failure("om_session_not_found", null, 2, null);
            }
            G7.j jVar = (G7.j) session;
            if (!jVar.f3302g) {
                jVar.f3299d.clear();
                if (!jVar.f3302g) {
                    jVar.f3298c.clear();
                }
                jVar.f3302g = true;
                K7.a aVar2 = jVar.f3300e;
                g.f4091a.a(aVar2.g(), "finishSession", aVar2.f4732b);
                c cVar = c.f4082c;
                boolean z3 = cVar.f4084b.size() > 0;
                cVar.f4083a.remove(jVar);
                ArrayList arrayList = cVar.f4084b;
                arrayList.remove(jVar);
                if (z3 && arrayList.size() <= 0) {
                    f fVarB = f.b();
                    fVarB.getClass();
                    M7.a aVar3 = M7.a.f5759g;
                    aVar3.getClass();
                    Handler handler = M7.a.f5761i;
                    if (handler != null) {
                        handler.removeCallbacks(M7.a.k);
                        M7.a.f5761i = null;
                    }
                    aVar3.f5762a.clear();
                    M7.a.f5760h.post(new C1.p(aVar3, 5));
                    I7.b bVar = I7.b.f4081e;
                    bVar.f4086b = false;
                    bVar.f4088d = null;
                    H7.a aVar4 = (H7.a) fVarB.f2917d;
                    aVar4.f3845b.getContentResolver().unregisterContentObserver(aVar4);
                }
                jVar.f3300e.f();
                jVar.f3300e = null;
            }
            AndroidOpenMeasurementRepository.this.sessionFinished(this.$opportunityId);
            return OMResult.Success.INSTANCE;
        }

        @Override // W9.p
        public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
            return ((C31912) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$impressionOccurred$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$impressionOccurred$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "Lcom/unity3d/ads/core/data/model/OMResult;", "<anonymous>", "(Lob/A;)Lcom/unity3d/ads/core/data/model/OMResult;"}, k = 3, mv = {1, 8, 0})
    public static final class C31922 extends j implements p {
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ boolean $signalLoaded;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31922(ByteString byteString, boolean z3, d dVar) {
            super(2, dVar);
            this.$opportunityId = byteString;
            this.$signalLoaded = z3;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            return AndroidOpenMeasurementRepository.this.new C31922(this.$opportunityId, this.$signalLoaded, dVar);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f6161a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
            b session = AndroidOpenMeasurementRepository.this.getSession(this.$opportunityId);
            if (session == null) {
                return new OMResult.Failure("om_session_not_found", null, 2, null);
            }
            G7.a aVarCreateAdEvents = AndroidOpenMeasurementRepository.this.omidManager.createAdEvents(session);
            boolean z3 = this.$signalLoaded;
            g gVar = g.f4091a;
            h hVar = h.NATIVE;
            if (z3) {
                G7.j jVar = aVarCreateAdEvents.f3258a;
                if (!jVar.f3301f) {
                    throw new IllegalStateException("AdSession is not started");
                }
                if (jVar.f3302g) {
                    throw new IllegalStateException("AdSession is finished");
                }
                if (hVar != jVar.f3297b.f3259a) {
                    throw new IllegalStateException("Impression event is not expected from the Native AdSession");
                }
                if (jVar.j) {
                    throw new IllegalStateException("Loaded event can only be sent once");
                }
                K7.a aVar2 = jVar.f3300e;
                gVar.a(aVar2.g(), "publishLoadedEvent", null, aVar2.f4732b);
                jVar.j = true;
            }
            G7.j jVar2 = aVarCreateAdEvents.f3258a;
            boolean z7 = jVar2.f3302g;
            if (z7) {
                throw new IllegalStateException("AdSession is finished");
            }
            if (hVar != jVar2.f3297b.f3259a) {
                throw new IllegalStateException("Impression event is not expected from the Native AdSession");
            }
            if (!jVar2.f3301f || z7) {
                try {
                    jVar2.b();
                } catch (Exception unused) {
                }
            }
            if (jVar2.f3301f && !jVar2.f3302g) {
                if (jVar2.f3304i) {
                    throw new IllegalStateException("Impression event can only be sent once");
                }
                K7.a aVar3 = jVar2.f3300e;
                gVar.a(aVar3.g(), "publishImpressionEvent", aVar3.f4732b);
                jVar2.f3304i = true;
            }
            return OMResult.Success.INSTANCE;
        }

        @Override // W9.p
        public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
            return ((C31922) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "Lcom/unity3d/ads/core/data/model/OMResult;", "<anonymous>", "(Lob/A;)Lcom/unity3d/ads/core/data/model/OMResult;"}, k = 3, mv = {1, 8, 0})
    public static final class C31932 extends j implements p {
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ OmidOptions $options;
        final /* synthetic */ WebView $webView;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2$WhenMappings */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[G7.f.values().length];
                try {
                    iArr[1] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[3] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31932(ByteString byteString, OmidOptions omidOptions, WebView webView, d dVar) {
            super(2, dVar);
            this.$opportunityId = byteString;
            this.$options = omidOptions;
            this.$webView = webView;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            return AndroidOpenMeasurementRepository.this.new C31932(this.$opportunityId, this.$options, this.$webView, dVar);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            G7.d dVarCreateHtmlAdSessionContext;
            a aVar = a.f6161a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
            try {
                if (!AndroidOpenMeasurementRepository.this.isOMActive()) {
                    return new OMResult.Failure("om_not_active", null, 2, null);
                }
                if (((Map) ((c0) AndroidOpenMeasurementRepository.this.activeSessions).getValue()).containsKey(this.$opportunityId.toStringUtf8())) {
                    return new OMResult.Failure("om_session_already_exists", null, 2, null);
                }
                G7.f creativeType = this.$options.getCreativeType();
                if (creativeType == null) {
                    return new OMResult.Failure("om_creative_type_null", null, 2, null);
                }
                OmidManager omidManager = AndroidOpenMeasurementRepository.this.omidManager;
                G7.g impressionType = this.$options.getImpressionType();
                if (impressionType == null) {
                    impressionType = G7.g.DEFINED_BY_JAVASCRIPT;
                }
                G7.g gVar = impressionType;
                h impressionOwner = this.$options.getImpressionOwner();
                h hVar = h.JAVASCRIPT;
                h hVar2 = impressionOwner == null ? hVar : impressionOwner;
                h videoEventsOwner = this.$options.getVideoEventsOwner();
                G7.c cVarCreateAdSessionConfiguration = omidManager.createAdSessionConfiguration(creativeType, gVar, hVar2, videoEventsOwner == null ? hVar : videoEventsOwner, this.$options.getIsolateVerificationScripts());
                int iOrdinal = creativeType.ordinal();
                if (iOrdinal == 1) {
                    dVarCreateHtmlAdSessionContext = AndroidOpenMeasurementRepository.this.omidManager.createHtmlAdSessionContext(AndroidOpenMeasurementRepository.this.partner, this.$webView, null, this.$options.getCustomReferenceData());
                } else {
                    if (iOrdinal != 3) {
                        return new OMResult.Failure("om_creative_type_invalid", null, 2, null);
                    }
                    dVarCreateHtmlAdSessionContext = AndroidOpenMeasurementRepository.this.omidManager.createJavaScriptAdSessionContext(AndroidOpenMeasurementRepository.this.partner, this.$webView, null, this.$options.getCustomReferenceData());
                }
                b bVarCreateAdSession = AndroidOpenMeasurementRepository.this.omidManager.createAdSession(cVarCreateAdSessionConfiguration, dVarCreateHtmlAdSessionContext);
                bVarCreateAdSession.a(this.$webView);
                bVarCreateAdSession.b();
                AndroidOpenMeasurementRepository.this.addSession(this.$opportunityId, bVarCreateAdSession);
                return OMResult.Success.INSTANCE;
            } catch (Throwable th) {
                return new OMResult.Failure("uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null));
            }
        }

        @Override // W9.p
        public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
            return ((C31932) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    public AndroidOpenMeasurementRepository(AbstractC4167w mainDispatcher, OmidManager omidManager) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(omidManager, "omidManager");
        this.mainDispatcher = mainDispatcher;
        this.omidManager = omidManager;
        if (TextUtils.isEmpty(UnityAdsConstants.OpenMeasurement.OM_PARTNER_NAME)) {
            throw new IllegalArgumentException("Name is null or empty");
        }
        if (TextUtils.isEmpty("4.16.0")) {
            throw new IllegalArgumentException("Version is null or empty");
        }
        this.partner = new i();
        F.x();
        this.activeSessions = W.c(x.f4883a);
        this.finishedSessions = W.c(y.f4884a);
        this._isOMActive = W.c(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addSession(ByteString opportunityId, b adSession) {
        c0 c0Var;
        Object value;
        P p7 = this.activeSessions;
        do {
            c0Var = (c0) p7;
            value = c0Var.getValue();
        } while (!c0Var.f(value, F.F((Map) value, new J9.j(opportunityId.toStringUtf8(), adSession))));
    }

    private final OMData buildOmData() {
        return new OMData(this.omidManager.getVersion(), UnityAdsConstants.OpenMeasurement.OM_PARTNER_NAME, "1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b getSession(ByteString opportunityId) {
        return (b) ((Map) ((c0) this.activeSessions).getValue()).get(opportunityId.toStringUtf8());
    }

    private final void removeSession(ByteString opportunityId) {
        c0 c0Var;
        Object value;
        Map mapK;
        P p7 = this.activeSessions;
        do {
            c0Var = (c0) p7;
            value = c0Var.getValue();
            Map map = (Map) value;
            Object stringUtf8 = opportunityId.toStringUtf8();
            Intrinsics.checkNotNullExpressionValue(stringUtf8, "opportunityId.toStringUtf8()");
            Intrinsics.checkNotNullParameter(map, "<this>");
            mapK = F.K(map);
            mapK.remove(stringUtf8);
            Intrinsics.checkNotNullParameter(mapK, "<this>");
            int size = mapK.size();
            if (size == 0) {
                F.x();
                mapK = x.f4883a;
            } else if (size == 1) {
                mapK = F.L(mapK);
            }
        } while (!c0Var.f(value, mapK));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionFinished(ByteString opportunityId) {
        c0 c0Var;
        Object value;
        String stringUtf8;
        P p7 = this.finishedSessions;
        do {
            c0Var = (c0) p7;
            value = c0Var.getValue();
            stringUtf8 = opportunityId.toStringUtf8();
            Intrinsics.checkNotNullExpressionValue(stringUtf8, "opportunityId.toStringUtf8()");
        } while (!c0Var.f(value, K.F((Set) value, stringUtf8)));
        removeSession(opportunityId);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object activateOM(Context context, d dVar) {
        return AbstractC4133C.G(this.mainDispatcher, new AnonymousClass2(context, null), dVar);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object finishSession(ByteString byteString, d dVar) {
        return AbstractC4133C.G(this.mainDispatcher, new C31912(byteString, null), dVar);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public OMData getOmData() {
        return buildOmData();
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public boolean hasSessionFinished(ByteString opportunityId) {
        Intrinsics.checkNotNullParameter(opportunityId, "opportunityId");
        return ((Set) ((c0) this.finishedSessions).getValue()).contains(opportunityId.toStringUtf8());
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object impressionOccurred(ByteString byteString, boolean z3, d dVar) {
        return AbstractC4133C.G(this.mainDispatcher, new C31922(byteString, z3, null), dVar);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public boolean isOMActive() {
        return ((Boolean) ((c0) this._isOMActive).getValue()).booleanValue();
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public void setOMActive(boolean z3) {
        c0 c0Var;
        Object value;
        P p7 = this._isOMActive;
        do {
            c0Var = (c0) p7;
            value = c0Var.getValue();
            ((Boolean) value).getClass();
        } while (!c0Var.f(value, Boolean.valueOf(z3)));
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object startSession(ByteString byteString, WebView webView, OmidOptions omidOptions, d dVar) {
        return AbstractC4133C.G(this.mainDispatcher, new C31932(byteString, omidOptions, webView, null), dVar);
    }
}
