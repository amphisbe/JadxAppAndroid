package com.example.shortsky.data;

import K9.F;
import K9.x;
import b7.InterfaceC0981b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J5\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R*\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/example/shortsky/data/LangData;", "", "langList", "", "", "pangleSdkLangMap", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getLangList", "()Ljava/util/Map;", "setLangList", "(Ljava/util/Map;)V", "getPangleSdkLangMap", "setPangleSdkLangMap", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LangData {

    @InterfaceC0981b("lang_list")
    private Map<String, String> langList;

    @InterfaceC0981b("pangle_sdk_lang_map")
    private Map<String, String> pangleSdkLangMap;

    public LangData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LangData copy$default(LangData langData, Map map, Map map2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            map = langData.langList;
        }
        if ((i7 & 2) != 0) {
            map2 = langData.pangleSdkLangMap;
        }
        return langData.copy(map, map2);
    }

    public final Map<String, String> component1() {
        return this.langList;
    }

    public final Map<String, String> component2() {
        return this.pangleSdkLangMap;
    }

    public final LangData copy(Map<String, String> langList, Map<String, String> pangleSdkLangMap) {
        Intrinsics.checkNotNullParameter(langList, "langList");
        Intrinsics.checkNotNullParameter(pangleSdkLangMap, "pangleSdkLangMap");
        return new LangData(langList, pangleSdkLangMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LangData)) {
            return false;
        }
        LangData langData = (LangData) other;
        return Intrinsics.areEqual(this.langList, langData.langList) && Intrinsics.areEqual(this.pangleSdkLangMap, langData.pangleSdkLangMap);
    }

    public final Map<String, String> getLangList() {
        return this.langList;
    }

    public final Map<String, String> getPangleSdkLangMap() {
        return this.pangleSdkLangMap;
    }

    public int hashCode() {
        return this.pangleSdkLangMap.hashCode() + (this.langList.hashCode() * 31);
    }

    public final void setLangList(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.langList = map;
    }

    public final void setPangleSdkLangMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.pangleSdkLangMap = map;
    }

    public String toString() {
        return "LangData(langList=" + this.langList + ", pangleSdkLangMap=" + this.pangleSdkLangMap + ")";
    }

    public LangData(Map<String, String> langList, Map<String, String> pangleSdkLangMap) {
        Intrinsics.checkNotNullParameter(langList, "langList");
        Intrinsics.checkNotNullParameter(pangleSdkLangMap, "pangleSdkLangMap");
        this.langList = langList;
        this.pangleSdkLangMap = pangleSdkLangMap;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LangData(Map map, Map map2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        int i9 = i7 & 1;
        x xVar = x.f4883a;
        if (i9 != 0) {
            F.x();
            map = xVar;
        }
        if ((i7 & 2) != 0) {
            F.x();
            map2 = xVar;
        }
        this(map, map2);
    }
}
