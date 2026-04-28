package com.loongwind.ardf.mock;

import io.objectbox.annotation.Entity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b$\b\u0081\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R0\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010&\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*¨\u0006/"}, d2 = {"Lcom/loongwind/ardf/mock/MockData;", "", "", "id", "", "uuid", "name", "url", "response", "", "enabled", "", "queryParams", "formatParams", "jsonParams", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "J", "getId", "()J", "setId", "(J)V", "Ljava/lang/String;", "getUuid", "()Ljava/lang/String;", "setUuid", "(Ljava/lang/String;)V", "getName", "setName", "getUrl", "setUrl", "getResponse", "setResponse", "Z", "getEnabled", "()Z", "setEnabled", "(Z)V", "Ljava/util/Map;", "getQueryParams", "()Ljava/util/Map;", "setQueryParams", "(Ljava/util/Map;)V", "getFormatParams", "setFormatParams", "getJsonParams", "setJsonParams", "mock_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Entity
public final /* data */ class MockData {
    private boolean enabled;
    private Map<String, String> formatParams;
    private long id;
    private Map<String, String> jsonParams;
    private String name;
    private Map<String, String> queryParams;
    private String response;
    private String url;
    private String uuid;

    public MockData(long j, String uuid, String name, String url, String response, boolean z3, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(response, "response");
        this.id = j;
        this.uuid = uuid;
        this.name = name;
        this.url = url;
        this.response = response;
        this.enabled = z3;
        this.queryParams = map;
        this.formatParams = map2;
        this.jsonParams = map3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MockData)) {
            return false;
        }
        MockData mockData = (MockData) obj;
        return this.id == mockData.id && Intrinsics.areEqual(this.uuid, mockData.uuid) && Intrinsics.areEqual(this.name, mockData.name) && Intrinsics.areEqual(this.url, mockData.url) && Intrinsics.areEqual(this.response, mockData.response) && this.enabled == mockData.enabled && Intrinsics.areEqual(this.queryParams, mockData.queryParams) && Intrinsics.areEqual(this.formatParams, mockData.formatParams) && Intrinsics.areEqual(this.jsonParams, mockData.jsonParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public final int hashCode() {
        int iF = AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Long.hashCode(this.id) * 31, 31, this.uuid), 31, this.name), 31, this.url), 31, this.response);
        boolean z3 = this.enabled;
        ?? r22 = z3;
        if (z3) {
            r22 = 1;
        }
        int i7 = (iF + r22) * 31;
        Map<String, String> map = this.queryParams;
        int iHashCode = (i7 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.formatParams;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.jsonParams;
        return iHashCode2 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        return "MockData(id=" + this.id + ", uuid=" + this.uuid + ", name=" + this.name + ", url=" + this.url + ", response=" + this.response + ", enabled=" + this.enabled + ", queryParams=" + this.queryParams + ", formatParams=" + this.formatParams + ", jsonParams=" + this.jsonParams + ')';
    }

    public /* synthetic */ MockData(long j, String str, String str2, String str3, String str4, boolean z3, Map map, Map map2, Map map3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0L : j, str, str2, str3, str4, (i7 & 32) != 0 ? true : z3, map, map2, map3);
    }
}
