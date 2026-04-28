package com.example.shortsky.data;

import K9.q;
import K9.w;
import Z1.a;
import b7.InterfaceC0981b;
import com.example.shortsky.model.HelpTitleModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/example/shortsky/data/HelpCategoryListData;", "", "state", "", "dataList", "", "Lcom/example/shortsky/data/HelpCategoryListData$HelpCategoryData;", "<init>", "(ILjava/util/List;)V", "getState", "()I", "setState", "(I)V", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "HelpCategoryData", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HelpCategoryListData {

    @InterfaceC0981b("dataList")
    private List<HelpCategoryData> dataList;

    @InterfaceC0981b("state")
    private int state;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001&B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001a\u001a\u00020\u001bJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J7\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020\u0006HÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013¨\u0006'"}, d2 = {"Lcom/example/shortsky/data/HelpCategoryListData$HelpCategoryData;", "", "helpList", "", "Lcom/example/shortsky/data/HelpCategoryListData$HelpCategoryData$Help;", RewardPlus.ICON, "", "id", "", "name", "<init>", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/String;)V", "getHelpList", "()Ljava/util/List;", "setHelpList", "(Ljava/util/List;)V", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getName", "setName", "toHelpTitleModel", "Lcom/example/shortsky/model/HelpTitleModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "Help", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHelpCategoryData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HelpCategoryData.kt\ncom/example/shortsky/data/HelpCategoryListData$HelpCategoryData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1557#2:46\n1628#2,3:47\n*S KotlinDebug\n*F\n+ 1 HelpCategoryData.kt\ncom/example/shortsky/data/HelpCategoryListData$HelpCategoryData\n*L\n42#1:46\n42#1:47,3\n*E\n"})
    public static final /* data */ class HelpCategoryData {

        @InterfaceC0981b("helpList")
        private List<Help> helpList;

        @InterfaceC0981b(RewardPlus.ICON)
        private String icon;

        @InterfaceC0981b("id")
        private int id;

        @InterfaceC0981b("name")
        private String name;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/example/shortsky/data/HelpCategoryListData$HelpCategoryData$Help;", "", "id", "", "name", "", "url", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getUrl", "setUrl", "toHelpContentModel", "Lcom/example/shortsky/model/HelpTitleModel$ContentModel;", CampaignEx.JSON_KEY_TITLE, "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Help {

            @InterfaceC0981b("id")
            private int id;

            @InterfaceC0981b("name")
            private String name;

            @InterfaceC0981b("url")
            private String url;

            public Help() {
                this(0, null, null, 7, null);
            }

            public static /* synthetic */ Help copy$default(Help help, int i7, String str, String str2, int i9, Object obj) {
                if ((i9 & 1) != 0) {
                    i7 = help.id;
                }
                if ((i9 & 2) != 0) {
                    str = help.name;
                }
                if ((i9 & 4) != 0) {
                    str2 = help.url;
                }
                return help.copy(i7, str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final Help copy(int id, String name, String url) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(url, "url");
                return new Help(id, name, url);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Help)) {
                    return false;
                }
                Help help = (Help) other;
                return this.id == help.id && Intrinsics.areEqual(this.name, help.name) && Intrinsics.areEqual(this.url, help.url);
            }

            public final int getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return this.url.hashCode() + AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.name);
            }

            public final void setId(int i7) {
                this.id = i7;
            }

            public final void setName(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.name = str;
            }

            public final void setUrl(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.url = str;
            }

            public final HelpTitleModel.ContentModel toHelpContentModel(String title) {
                Intrinsics.checkNotNullParameter(title, "title");
                return new HelpTitleModel.ContentModel(this.id, title, this.name, this.url);
            }

            public String toString() {
                int i7 = this.id;
                String str = this.name;
                return e.i(a.p(i7, "Help(id=", ", name=", str, ", url="), this.url, ")");
            }

            public Help(int i7, String name, String url) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(url, "url");
                this.id = i7;
                this.name = name;
                this.url = url;
            }

            public /* synthetic */ Help(int i7, String str, String str2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
                this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? "" : str2);
            }
        }

        public HelpCategoryData() {
            this(null, null, 0, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HelpCategoryData copy$default(HelpCategoryData helpCategoryData, List list, String str, int i7, String str2, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                list = helpCategoryData.helpList;
            }
            if ((i9 & 2) != 0) {
                str = helpCategoryData.icon;
            }
            if ((i9 & 4) != 0) {
                i7 = helpCategoryData.id;
            }
            if ((i9 & 8) != 0) {
                str2 = helpCategoryData.name;
            }
            return helpCategoryData.copy(list, str, i7, str2);
        }

        public final List<Help> component1() {
            return this.helpList;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final HelpCategoryData copy(List<Help> helpList, String icon, int id, String name) {
            Intrinsics.checkNotNullParameter(helpList, "helpList");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(name, "name");
            return new HelpCategoryData(helpList, icon, id, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HelpCategoryData)) {
                return false;
            }
            HelpCategoryData helpCategoryData = (HelpCategoryData) other;
            return Intrinsics.areEqual(this.helpList, helpCategoryData.helpList) && Intrinsics.areEqual(this.icon, helpCategoryData.icon) && this.id == helpCategoryData.id && Intrinsics.areEqual(this.name, helpCategoryData.name);
        }

        public final List<Help> getHelpList() {
            return this.helpList;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final int getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode() + e.a(this.id, AbstractC3879d.f(this.helpList.hashCode() * 31, 31, this.icon), 31);
        }

        public final void setHelpList(List<Help> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.helpList = list;
        }

        public final void setIcon(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.icon = str;
        }

        public final void setId(int i7) {
            this.id = i7;
        }

        public final void setName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final HelpTitleModel toHelpTitleModel() {
            String str = this.icon;
            String str2 = this.name;
            List<Help> list = this.helpList;
            ArrayList arrayList = new ArrayList(q.k0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Help) it.next()).toHelpContentModel(this.name));
            }
            return new HelpTitleModel(str, str2, arrayList);
        }

        public String toString() {
            return "HelpCategoryData(helpList=" + this.helpList + ", icon=" + this.icon + ", id=" + this.id + ", name=" + this.name + ")";
        }

        public HelpCategoryData(List<Help> helpList, String icon, int i7, String name) {
            Intrinsics.checkNotNullParameter(helpList, "helpList");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(name, "name");
            this.helpList = helpList;
            this.icon = icon;
            this.id = i7;
            this.name = name;
        }

        public /* synthetic */ HelpCategoryData(List list, String str, int i7, String str2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? w.f4882a : list, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? 0 : i7, (i9 & 8) != 0 ? "" : str2);
        }
    }

    public HelpCategoryListData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HelpCategoryListData copy$default(HelpCategoryListData helpCategoryListData, int i7, List list, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = helpCategoryListData.state;
        }
        if ((i9 & 2) != 0) {
            list = helpCategoryListData.dataList;
        }
        return helpCategoryListData.copy(i7, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final List<HelpCategoryData> component2() {
        return this.dataList;
    }

    public final HelpCategoryListData copy(int state, List<HelpCategoryData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return new HelpCategoryListData(state, dataList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpCategoryListData)) {
            return false;
        }
        HelpCategoryListData helpCategoryListData = (HelpCategoryListData) other;
        return this.state == helpCategoryListData.state && Intrinsics.areEqual(this.dataList, helpCategoryListData.dataList);
    }

    public final List<HelpCategoryData> getDataList() {
        return this.dataList;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        return this.dataList.hashCode() + (Integer.hashCode(this.state) * 31);
    }

    public final void setDataList(List<HelpCategoryData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    public final void setState(int i7) {
        this.state = i7;
    }

    public String toString() {
        return "HelpCategoryListData(state=" + this.state + ", dataList=" + this.dataList + ")";
    }

    public HelpCategoryListData(int i7, List<HelpCategoryData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.state = i7;
        this.dataList = dataList;
    }

    public /* synthetic */ HelpCategoryListData(int i7, List list, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? w.f4882a : list);
    }
}
