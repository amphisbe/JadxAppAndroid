package I4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum e {
    /* JADX INFO: Fake field, exist only in values array */
    OPTIONS("data_processing_options"),
    /* JADX INFO: Fake field, exist only in values array */
    COUNTRY("data_processing_options_country"),
    /* JADX INFO: Fake field, exist only in values array */
    STATE("data_processing_options_state");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3939a;

    e(String str) {
        this.f3939a = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static e[] valuesCustom() {
        return (e[]) Arrays.copyOf(values(), 3);
    }
}
