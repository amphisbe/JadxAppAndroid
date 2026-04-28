package a2;

import C1.E;
import C1.v;
import a.AbstractC0687a;
import android.os.Build;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import t.AbstractC4428f;

/* JADX INFO: renamed from: a2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0697b extends E {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9068e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0697b(v vVar, int i7) {
        super(vVar);
        this.f9068e = i7;
    }

    @Override // C1.E
    public final String b() {
        switch (this.f9068e) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 6:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            default:
                return "INSERT OR ABORT INTO `transactions` (`id`,`requestDate`,`responseDate`,`tookMs`,`protocol`,`method`,`url`,`host`,`path`,`scheme`,`responseTlsVersion`,`responseCipherSuite`,`requestPayloadSize`,`requestContentType`,`requestHeaders`,`requestHeadersSize`,`requestBody`,`isRequestBodyEncoded`,`responseCode`,`responseMessage`,`error`,`responsePayloadSize`,`responseContentType`,`responseHeaders`,`responseHeadersSize`,`responseBody`,`isResponseBodyEncoded`,`responseImageData`,`graphQlDetected`,`graphQlOperationName`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v107 */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v34, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:206:0x0423 -> B:217:0x043d). Please report as a decompilation issue!!! */
    public final void e(H1.k kVar, Object obj) throws Throwable {
        int i7;
        int i9;
        ?? byteArrayOutputStream;
        Throwable th;
        ?? r42;
        ?? r32;
        switch (this.f9068e) {
            case 0:
                C0696a c0696a = (C0696a) obj;
                String str = c0696a.f9066a;
                if (str == null) {
                    kVar.O(1);
                } else {
                    kVar.g(1, str);
                }
                String str2 = c0696a.f9067b;
                if (str2 == null) {
                    kVar.O(2);
                    return;
                } else {
                    kVar.g(2, str2);
                    return;
                }
            case 1:
                C0698c c0698c = (C0698c) obj;
                String str3 = c0698c.f9069a;
                if (str3 == null) {
                    kVar.O(1);
                } else {
                    kVar.g(1, str3);
                }
                Long l9 = c0698c.f9070b;
                if (l9 == null) {
                    kVar.O(2);
                    return;
                } else {
                    kVar.E(2, l9.longValue());
                    return;
                }
            case 2:
                String str4 = ((C0699d) obj).f9071a;
                if (str4 == null) {
                    kVar.O(1);
                } else {
                    kVar.g(1, str4);
                }
                kVar.E(2, r0.f9072b);
                return;
            case 3:
                g gVar = (g) obj;
                gVar.getClass();
                kVar.O(1);
                String str5 = gVar.f9079a;
                if (str5 == null) {
                    kVar.O(2);
                    return;
                } else {
                    kVar.g(2, str5);
                    return;
                }
            case 4:
                h hVar = (h) obj;
                String str6 = hVar.f9080a;
                if (str6 == null) {
                    kVar.O(1);
                } else {
                    kVar.g(1, str6);
                }
                byte[] bArrC = androidx.work.i.c(hVar.f9081b);
                if (bArrC == null) {
                    kVar.O(2);
                    return;
                } else {
                    kVar.H(2, bArrC);
                    return;
                }
            case 5:
                j jVar = (j) obj;
                String str7 = jVar.f9084a;
                int i10 = 1;
                if (str7 == null) {
                    kVar.O(1);
                } else {
                    kVar.g(1, str7);
                }
                kVar.E(2, AbstractC0687a.w(jVar.f9085b));
                String str8 = jVar.f9086c;
                if (str8 == null) {
                    kVar.O(3);
                } else {
                    kVar.g(3, str8);
                }
                String str9 = jVar.f9087d;
                if (str9 == null) {
                    kVar.O(4);
                } else {
                    kVar.g(4, str9);
                }
                byte[] bArrC2 = androidx.work.i.c(jVar.f9088e);
                if (bArrC2 == null) {
                    kVar.O(5);
                } else {
                    kVar.H(5, bArrC2);
                }
                byte[] bArrC3 = androidx.work.i.c(jVar.f9089f);
                if (bArrC3 == null) {
                    kVar.O(6);
                } else {
                    kVar.H(6, bArrC3);
                }
                kVar.E(7, jVar.f9090g);
                kVar.E(8, jVar.f9091h);
                kVar.E(9, jVar.f9092i);
                kVar.E(10, jVar.k);
                int i11 = jVar.f9093l;
                int iD = AbstractC4428f.d(i11);
                if (iD == 0) {
                    i7 = 0;
                } else {
                    if (iD != 1) {
                        StringBuilder sb2 = new StringBuilder("Could not convert ");
                        sb2.append(i11 != 1 ? i11 != 2 ? "null" : "LINEAR" : "EXPONENTIAL");
                        sb2.append(" to int");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    i7 = 1;
                }
                kVar.E(11, i7);
                kVar.E(12, jVar.f9094m);
                kVar.E(13, jVar.f9095n);
                kVar.E(14, jVar.f9096o);
                kVar.E(15, jVar.f9097p);
                kVar.E(16, jVar.f9098q ? 1L : 0L);
                int i12 = jVar.f9099r;
                int iD2 = AbstractC4428f.d(i12);
                if (iD2 == 0) {
                    i9 = 0;
                } else {
                    if (iD2 != 1) {
                        StringBuilder sb3 = new StringBuilder("Could not convert ");
                        sb3.append(i12 != 1 ? i12 != 2 ? "null" : "DROP_WORK_REQUEST" : "RUN_AS_NON_EXPEDITED_WORK_REQUEST");
                        sb3.append(" to int");
                        throw new IllegalArgumentException(sb3.toString());
                    }
                    i9 = 1;
                }
                kVar.E(17, i9);
                androidx.work.c cVar = jVar.j;
                if (cVar == null) {
                    kVar.O(18);
                    kVar.O(19);
                    kVar.O(20);
                    kVar.O(21);
                    kVar.O(22);
                    kVar.O(23);
                    kVar.O(24);
                    kVar.O(25);
                    return;
                }
                int i13 = cVar.f10366a;
                int iD3 = AbstractC4428f.d(i13);
                if (iD3 == 0) {
                    i10 = 0;
                } else if (iD3 != 1) {
                    if (iD3 == 2) {
                        i10 = 2;
                    } else if (iD3 == 3) {
                        i10 = 3;
                    } else if (iD3 == 4) {
                        i10 = 4;
                    } else {
                        if (Build.VERSION.SDK_INT < 30 || i13 != 6) {
                            throw new IllegalArgumentException("Could not convert " + Z1.a.B(i13) + " to int");
                        }
                        i10 = 5;
                    }
                }
                kVar.E(18, i10);
                kVar.E(19, cVar.f10367b ? 1L : 0L);
                kVar.E(20, cVar.f10368c ? 1L : 0L);
                kVar.E(21, cVar.f10369d ? 1L : 0L);
                kVar.E(22, cVar.f10370e ? 1L : 0L);
                kVar.E(23, cVar.f10371f);
                kVar.E(24, cVar.f10372g);
                androidx.work.e eVar = cVar.f10373h;
                byte[] byteArray = null;
                ObjectOutputStream objectOutputStream = null;
                byteArray = null;
                if (eVar.f10376a.size() != 0) {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    try {
                        try {
                            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                            HashSet<androidx.work.d> hashSet = eVar.f10376a;
                            try {
                                objectOutputStream2.writeInt(hashSet.size());
                                for (androidx.work.d dVar : hashSet) {
                                    objectOutputStream2.writeUTF(dVar.f10374a.toString());
                                    objectOutputStream2.writeBoolean(dVar.f10375b);
                                    break;
                                }
                                try {
                                    objectOutputStream2.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                                byteArrayOutputStream.close();
                            } catch (IOException e11) {
                                e = e11;
                                objectOutputStream = objectOutputStream2;
                                e.printStackTrace();
                                if (objectOutputStream != null) {
                                    try {
                                        objectOutputStream.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                byteArrayOutputStream.close();
                            } catch (Throwable th2) {
                                th = th2;
                                r42 = objectOutputStream2;
                                r32 = byteArrayOutputStream;
                                if (r42 != 0) {
                                    try {
                                        r42.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                try {
                                    r32.close();
                                    throw th;
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (IOException e15) {
                            e = e15;
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                    } catch (Throwable th3) {
                        th = th3;
                        r32 = byteArrayOutputStream;
                        r42 = byteArray;
                    }
                    break;
                }
                if (byteArray == null) {
                    byteArrayOutputStream = 25;
                    kVar.O(25);
                } else {
                    byteArrayOutputStream = 25;
                    kVar.H(25, byteArray);
                }
                return;
            case 6:
                k kVar2 = (k) obj;
                String str10 = kVar2.f9100a;
                if (str10 == null) {
                    kVar.O(1);
                } else {
                    kVar.g(1, str10);
                }
                String str11 = kVar2.f9101b;
                if (str11 == null) {
                    kVar.O(2);
                    return;
                } else {
                    kVar.g(2, str11);
                    return;
                }
            default:
                HttpTransaction httpTransaction = (HttpTransaction) obj;
                kVar.E(1, httpTransaction.getId());
                if (httpTransaction.getRequestDate() == null) {
                    kVar.O(2);
                } else {
                    kVar.E(2, httpTransaction.getRequestDate().longValue());
                }
                if (httpTransaction.getResponseDate() == null) {
                    kVar.O(3);
                } else {
                    kVar.E(3, httpTransaction.getResponseDate().longValue());
                }
                if (httpTransaction.getTookMs() == null) {
                    kVar.O(4);
                } else {
                    kVar.E(4, httpTransaction.getTookMs().longValue());
                }
                if (httpTransaction.getProtocol() == null) {
                    kVar.O(5);
                } else {
                    kVar.g(5, httpTransaction.getProtocol());
                }
                if (httpTransaction.getMethod() == null) {
                    kVar.O(6);
                } else {
                    kVar.g(6, httpTransaction.getMethod());
                }
                if (httpTransaction.getUrl() == null) {
                    kVar.O(7);
                } else {
                    kVar.g(7, httpTransaction.getUrl());
                }
                if (httpTransaction.getHost() == null) {
                    kVar.O(8);
                } else {
                    kVar.g(8, httpTransaction.getHost());
                }
                if (httpTransaction.getPath() == null) {
                    kVar.O(9);
                } else {
                    kVar.g(9, httpTransaction.getPath());
                }
                if (httpTransaction.getScheme() == null) {
                    kVar.O(10);
                } else {
                    kVar.g(10, httpTransaction.getScheme());
                }
                if (httpTransaction.getResponseTlsVersion() == null) {
                    kVar.O(11);
                } else {
                    kVar.g(11, httpTransaction.getResponseTlsVersion());
                }
                if (httpTransaction.getResponseCipherSuite() == null) {
                    kVar.O(12);
                } else {
                    kVar.g(12, httpTransaction.getResponseCipherSuite());
                }
                if (httpTransaction.getRequestPayloadSize() == null) {
                    kVar.O(13);
                } else {
                    kVar.E(13, httpTransaction.getRequestPayloadSize().longValue());
                }
                if (httpTransaction.getRequestContentType() == null) {
                    kVar.O(14);
                } else {
                    kVar.g(14, httpTransaction.getRequestContentType());
                }
                if (httpTransaction.getRequestHeaders() == null) {
                    kVar.O(15);
                } else {
                    kVar.g(15, httpTransaction.getRequestHeaders());
                }
                if (httpTransaction.getRequestHeadersSize() == null) {
                    kVar.O(16);
                } else {
                    kVar.E(16, httpTransaction.getRequestHeadersSize().longValue());
                }
                if (httpTransaction.getRequestBody() == null) {
                    kVar.O(17);
                } else {
                    kVar.g(17, httpTransaction.getRequestBody());
                }
                kVar.E(18, httpTransaction.getIsRequestBodyEncoded() ? 1L : 0L);
                if (httpTransaction.getResponseCode() == null) {
                    kVar.O(19);
                } else {
                    kVar.E(19, httpTransaction.getResponseCode().intValue());
                }
                if (httpTransaction.getResponseMessage() == null) {
                    kVar.O(20);
                } else {
                    kVar.g(20, httpTransaction.getResponseMessage());
                }
                if (httpTransaction.getError() == null) {
                    kVar.O(21);
                } else {
                    kVar.g(21, httpTransaction.getError());
                }
                if (httpTransaction.getResponsePayloadSize() == null) {
                    kVar.O(22);
                } else {
                    kVar.E(22, httpTransaction.getResponsePayloadSize().longValue());
                }
                if (httpTransaction.getResponseContentType() == null) {
                    kVar.O(23);
                } else {
                    kVar.g(23, httpTransaction.getResponseContentType());
                }
                if (httpTransaction.getResponseHeaders() == null) {
                    kVar.O(24);
                } else {
                    kVar.g(24, httpTransaction.getResponseHeaders());
                }
                if (httpTransaction.getResponseHeadersSize() == null) {
                    kVar.O(25);
                } else {
                    kVar.E(25, httpTransaction.getResponseHeadersSize().longValue());
                }
                if (httpTransaction.getResponseBody() == null) {
                    kVar.O(26);
                } else {
                    kVar.g(26, httpTransaction.getResponseBody());
                }
                kVar.E(27, httpTransaction.getIsResponseBodyEncoded() ? 1L : 0L);
                if (httpTransaction.getResponseImageData() == null) {
                    kVar.O(28);
                } else {
                    kVar.H(28, httpTransaction.getResponseImageData());
                }
                kVar.E(29, httpTransaction.getGraphQlDetected() ? 1L : 0L);
                if (httpTransaction.getGraphQlOperationName() == null) {
                    kVar.O(30);
                    return;
                } else {
                    kVar.g(30, httpTransaction.getGraphQlOperationName());
                    return;
                }
        }
    }

    public final void f(Object obj) {
        H1.k kVarA = a();
        try {
            e(kVarA, obj);
            kVarA.f3730b.executeInsert();
        } finally {
            d(kVarA);
        }
    }
}
