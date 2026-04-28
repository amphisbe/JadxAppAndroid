package com.example.shortsky.data;

import K9.w;
import Z1.a;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B1\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006!"}, d2 = {"Lcom/example/shortsky/data/HomeIndex2Data;", "", "slideList", "", "Lcom/example/shortsky/data/BannerData;", "columnData", "Lcom/example/shortsky/data/HomeIndex2Data$ColumnData;", "rightFloat", "Lcom/example/shortsky/data/RightFloatData;", "<init>", "(Ljava/util/List;Lcom/example/shortsky/data/HomeIndex2Data$ColumnData;Ljava/util/List;)V", "getSlideList", "()Ljava/util/List;", "setSlideList", "(Ljava/util/List;)V", "getColumnData", "()Lcom/example/shortsky/data/HomeIndex2Data$ColumnData;", "setColumnData", "(Lcom/example/shortsky/data/HomeIndex2Data$ColumnData;)V", "getRightFloat", "setRightFloat", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ColumnData", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HomeIndex2Data {

    @InterfaceC0981b("column_data")
    private ColumnData columnData;

    @InterfaceC0981b("right_float")
    private List<RightFloatData> rightFloat;

    @InterfaceC0981b("slide_list")
    private List<BannerData> slideList;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/example/shortsky/data/HomeIndex2Data$ColumnData;", "", "id", "", "name", "", "type", "moduleList", "", "Lcom/example/shortsky/data/HomeIndex2Data$ColumnData$Module;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()I", "setId", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getType", "setType", "getModuleList", "()Ljava/util/List;", "setModuleList", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "Module", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ColumnData {

        @InterfaceC0981b("id")
        private int id;

        @InterfaceC0981b("module_list")
        private List<Module> moduleList;

        @InterfaceC0981b("name")
        private String name;

        @InterfaceC0981b("type")
        private String type;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lcom/example/shortsky/data/HomeIndex2Data$ColumnData$Module;", "", "id", "", "name", "", "type", "redirectColumnId", "dramaData", "", "Lcom/example/shortsky/data/DramaData;", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getId", "()I", "setId", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getType", "setType", "getRedirectColumnId", "setRedirectColumnId", "getDramaData", "()Ljava/util/List;", "setDramaData", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Module {

            @InterfaceC0981b("drama_data")
            private List<DramaData> dramaData;

            @InterfaceC0981b("id")
            private int id;

            @InterfaceC0981b("name")
            private String name;

            @InterfaceC0981b("redirect_column_id")
            private int redirectColumnId;

            @InterfaceC0981b("type")
            private String type;

            public Module() {
                this(0, null, null, 0, null, 31, null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Module copy$default(Module module, int i7, String str, String str2, int i9, List list, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    i7 = module.id;
                }
                if ((i10 & 2) != 0) {
                    str = module.name;
                }
                String str3 = str;
                if ((i10 & 4) != 0) {
                    str2 = module.type;
                }
                String str4 = str2;
                if ((i10 & 8) != 0) {
                    i9 = module.redirectColumnId;
                }
                int i11 = i9;
                if ((i10 & 16) != 0) {
                    list = module.dramaData;
                }
                return module.copy(i7, str3, str4, i11, list);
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
            public final String getType() {
                return this.type;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getRedirectColumnId() {
                return this.redirectColumnId;
            }

            public final List<DramaData> component5() {
                return this.dramaData;
            }

            public final Module copy(int id, String name, String type, int redirectColumnId, List<DramaData> dramaData) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(dramaData, "dramaData");
                return new Module(id, name, type, redirectColumnId, dramaData);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Module)) {
                    return false;
                }
                Module module = (Module) other;
                return this.id == module.id && Intrinsics.areEqual(this.name, module.name) && Intrinsics.areEqual(this.type, module.type) && this.redirectColumnId == module.redirectColumnId && Intrinsics.areEqual(this.dramaData, module.dramaData);
            }

            public final List<DramaData> getDramaData() {
                return this.dramaData;
            }

            public final int getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final int getRedirectColumnId() {
                return this.redirectColumnId;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                return this.dramaData.hashCode() + e.a(this.redirectColumnId, AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.name), 31, this.type), 31);
            }

            public final void setDramaData(List<DramaData> list) {
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                this.dramaData = list;
            }

            public final void setId(int i7) {
                this.id = i7;
            }

            public final void setName(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.name = str;
            }

            public final void setRedirectColumnId(int i7) {
                this.redirectColumnId = i7;
            }

            public final void setType(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.type = str;
            }

            public String toString() {
                int i7 = this.id;
                String str = this.name;
                String str2 = this.type;
                int i9 = this.redirectColumnId;
                List<DramaData> list = this.dramaData;
                StringBuilder sbP = a.p(i7, "Module(id=", ", name=", str, ", type=");
                AbstractC3879d.u(i9, str2, ", redirectColumnId=", ", dramaData=", sbP);
                sbP.append(list);
                sbP.append(")");
                return sbP.toString();
            }

            public Module(int i7, String name, String type, int i9, List<DramaData> dramaData) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(dramaData, "dramaData");
                this.id = i7;
                this.name = name;
                this.type = type;
                this.redirectColumnId = i9;
                this.dramaData = dramaData;
            }

            public /* synthetic */ Module(int i7, String str, String str2, int i9, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? "" : str, (i10 & 4) == 0 ? str2 : "", (i10 & 8) == 0 ? i9 : 0, (i10 & 16) != 0 ? w.f4882a : list);
            }
        }

        public ColumnData() {
            this(0, null, null, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ColumnData copy$default(ColumnData columnData, int i7, String str, String str2, List list, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                i7 = columnData.id;
            }
            if ((i9 & 2) != 0) {
                str = columnData.name;
            }
            if ((i9 & 4) != 0) {
                str2 = columnData.type;
            }
            if ((i9 & 8) != 0) {
                list = columnData.moduleList;
            }
            return columnData.copy(i7, str, str2, list);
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
        public final String getType() {
            return this.type;
        }

        public final List<Module> component4() {
            return this.moduleList;
        }

        public final ColumnData copy(int id, String name, String type, List<Module> moduleList) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(moduleList, "moduleList");
            return new ColumnData(id, name, type, moduleList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ColumnData)) {
                return false;
            }
            ColumnData columnData = (ColumnData) other;
            return this.id == columnData.id && Intrinsics.areEqual(this.name, columnData.name) && Intrinsics.areEqual(this.type, columnData.type) && Intrinsics.areEqual(this.moduleList, columnData.moduleList);
        }

        public final int getId() {
            return this.id;
        }

        public final List<Module> getModuleList() {
            return this.moduleList;
        }

        public final String getName() {
            return this.name;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.moduleList.hashCode() + AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.name), 31, this.type);
        }

        public final void setId(int i7) {
            this.id = i7;
        }

        public final void setModuleList(List<Module> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.moduleList = list;
        }

        public final void setName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final void setType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }

        public String toString() {
            int i7 = this.id;
            String str = this.name;
            String str2 = this.type;
            List<Module> list = this.moduleList;
            StringBuilder sbP = a.p(i7, "ColumnData(id=", ", name=", str, ", type=");
            sbP.append(str2);
            sbP.append(", moduleList=");
            sbP.append(list);
            sbP.append(")");
            return sbP.toString();
        }

        public ColumnData(int i7, String name, String type, List<Module> moduleList) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(moduleList, "moduleList");
            this.id = i7;
            this.name = name;
            this.type = type;
            this.moduleList = moduleList;
        }

        public /* synthetic */ ColumnData(int i7, String str, String str2, List list, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? "" : str2, (i9 & 8) != 0 ? w.f4882a : list);
        }
    }

    public HomeIndex2Data() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeIndex2Data copy$default(HomeIndex2Data homeIndex2Data, List list, ColumnData columnData, List list2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = homeIndex2Data.slideList;
        }
        if ((i7 & 2) != 0) {
            columnData = homeIndex2Data.columnData;
        }
        if ((i7 & 4) != 0) {
            list2 = homeIndex2Data.rightFloat;
        }
        return homeIndex2Data.copy(list, columnData, list2);
    }

    public final List<BannerData> component1() {
        return this.slideList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColumnData getColumnData() {
        return this.columnData;
    }

    public final List<RightFloatData> component3() {
        return this.rightFloat;
    }

    public final HomeIndex2Data copy(List<BannerData> slideList, ColumnData columnData, List<RightFloatData> rightFloat) {
        Intrinsics.checkNotNullParameter(slideList, "slideList");
        Intrinsics.checkNotNullParameter(columnData, "columnData");
        Intrinsics.checkNotNullParameter(rightFloat, "rightFloat");
        return new HomeIndex2Data(slideList, columnData, rightFloat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeIndex2Data)) {
            return false;
        }
        HomeIndex2Data homeIndex2Data = (HomeIndex2Data) other;
        return Intrinsics.areEqual(this.slideList, homeIndex2Data.slideList) && Intrinsics.areEqual(this.columnData, homeIndex2Data.columnData) && Intrinsics.areEqual(this.rightFloat, homeIndex2Data.rightFloat);
    }

    public final ColumnData getColumnData() {
        return this.columnData;
    }

    public final List<RightFloatData> getRightFloat() {
        return this.rightFloat;
    }

    public final List<BannerData> getSlideList() {
        return this.slideList;
    }

    public int hashCode() {
        return this.rightFloat.hashCode() + ((this.columnData.hashCode() + (this.slideList.hashCode() * 31)) * 31);
    }

    public final void setColumnData(ColumnData columnData) {
        Intrinsics.checkNotNullParameter(columnData, "<set-?>");
        this.columnData = columnData;
    }

    public final void setRightFloat(List<RightFloatData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.rightFloat = list;
    }

    public final void setSlideList(List<BannerData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.slideList = list;
    }

    public String toString() {
        return "HomeIndex2Data(slideList=" + this.slideList + ", columnData=" + this.columnData + ", rightFloat=" + this.rightFloat + ")";
    }

    public HomeIndex2Data(List<BannerData> slideList, ColumnData columnData, List<RightFloatData> rightFloat) {
        Intrinsics.checkNotNullParameter(slideList, "slideList");
        Intrinsics.checkNotNullParameter(columnData, "columnData");
        Intrinsics.checkNotNullParameter(rightFloat, "rightFloat");
        this.slideList = slideList;
        this.columnData = columnData;
        this.rightFloat = rightFloat;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HomeIndex2Data(List list, ColumnData columnData, List list2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        int i9 = i7 & 1;
        w wVar = w.f4882a;
        this(i9 != 0 ? wVar : list, (i7 & 2) != 0 ? new ColumnData(0, null, null, null, 15, null) : columnData, (i7 & 4) != 0 ? wVar : list2);
    }
}
