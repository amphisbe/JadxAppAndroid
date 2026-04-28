package B6;

import androidx.core.app.NotificationCompat;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f535a;

    public /* synthetic */ b(int i7) {
        this.f535a = i7;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String input) {
        switch (this.f535a) {
            case 0:
                return input.startsWith(NotificationCompat.CATEGORY_EVENT);
            case 1:
                return input.startsWith(NotificationCompat.CATEGORY_EVENT) && !input.endsWith("_");
            case 2:
                Intrinsics.checkNotNullExpressionValue(input, "name");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String pattern = String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3));
                Intrinsics.checkNotNullExpressionValue(pattern, "java.lang.String.format(format, *args)");
                Intrinsics.checkNotNullParameter(pattern, "pattern");
                Pattern nativePattern = Pattern.compile(pattern);
                Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
                Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
                Intrinsics.checkNotNullParameter(input, "input");
                return nativePattern.matcher(input).matches();
            case 3:
                Intrinsics.checkNotNullExpressionValue(input, "name");
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String pattern2 = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1));
                Intrinsics.checkNotNullExpressionValue(pattern2, "java.lang.String.format(format, *args)");
                Intrinsics.checkNotNullParameter(pattern2, "pattern");
                Pattern nativePattern2 = Pattern.compile(pattern2);
                Intrinsics.checkNotNullExpressionValue(nativePattern2, "compile(...)");
                Intrinsics.checkNotNullParameter(nativePattern2, "nativePattern");
                Intrinsics.checkNotNullParameter(input, "input");
                return nativePattern2.matcher(input).matches();
            case 4:
                Intrinsics.checkNotNullExpressionValue(input, "name");
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                String pattern3 = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1));
                Intrinsics.checkNotNullExpressionValue(pattern3, "java.lang.String.format(format, *args)");
                Intrinsics.checkNotNullParameter(pattern3, "pattern");
                Pattern nativePattern3 = Pattern.compile(pattern3);
                Intrinsics.checkNotNullExpressionValue(nativePattern3, "compile(...)");
                Intrinsics.checkNotNullParameter(nativePattern3, "nativePattern");
                Intrinsics.checkNotNullParameter(input, "input");
                return nativePattern3.matcher(input).matches();
            case 5:
                Intrinsics.checkNotNullExpressionValue(input, "name");
                StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                String pattern4 = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1));
                Intrinsics.checkNotNullExpressionValue(pattern4, "java.lang.String.format(format, *args)");
                Intrinsics.checkNotNullParameter(pattern4, "pattern");
                Pattern nativePattern4 = Pattern.compile(pattern4);
                Intrinsics.checkNotNullExpressionValue(nativePattern4, "compile(...)");
                Intrinsics.checkNotNullParameter(nativePattern4, "nativePattern");
                Intrinsics.checkNotNullParameter(input, "input");
                return nativePattern4.matcher(input).matches();
            case 6:
                return Pattern.matches("cpu[0-9]+", input);
            case 7:
                return input.startsWith("aqs.");
            default:
                return input.startsWith(".ae");
        }
    }
}
