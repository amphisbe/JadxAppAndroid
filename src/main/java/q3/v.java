package q3;

import K9.C0527k;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import o3.AbstractC4105c;
import o3.C4104b;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import ob.M;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f36241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f36242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnumC4255a f36244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HttpTransaction f36245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f36246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y f36247g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(EnumC4255a enumC4255a, HttpTransaction httpTransaction, boolean z3, y yVar, N9.d dVar) {
        super(2, dVar);
        this.f36244d = enumC4255a;
        this.f36245e = httpTransaction;
        this.f36246f = z3;
        this.f36247g = yVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new v(this.f36244d, this.f36245e, this.f36246f, this.f36247g, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        String responseHeadersString;
        boolean isResponseBodyEncoded;
        CharSequence spannedResponseBody;
        ArrayList arrayList;
        Bitmap bitmap;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36243c;
        if (i7 == 0) {
            I4.d.u(obj);
            ArrayList arrayList2 = new ArrayList();
            EnumC4255a enumC4255a = EnumC4255a.f36194a;
            EnumC4255a enumC4255a2 = this.f36244d;
            y yVar = this.f36247g;
            HttpTransaction httpTransaction = this.f36245e;
            if (enumC4255a2 == enumC4255a) {
                responseHeadersString = httpTransaction.getRequestHeadersString(true);
                isResponseBodyEncoded = httpTransaction.getIsRequestBodyEncoded();
                if (this.f36246f) {
                    spannedResponseBody = httpTransaction.getSpannedRequestBody(yVar.getContext());
                } else {
                    spannedResponseBody = httpTransaction.getRequestBody();
                    if (spannedResponseBody == null) {
                        spannedResponseBody = "";
                    }
                }
            } else {
                responseHeadersString = httpTransaction.getResponseHeadersString(true);
                isResponseBodyEncoded = httpTransaction.getIsResponseBodyEncoded();
                spannedResponseBody = httpTransaction.getSpannedResponseBody(yVar.getContext());
            }
            if (!mb.u.R(responseHeadersString)) {
                Spanned spannedA = K.c.a(responseHeadersString, 0);
                Intrinsics.checkNotNullExpressionValue(spannedA, "fromHtml(...)");
                arrayList2.add(new C4253B(spannedA));
            }
            Bitmap responseImageBitmap = httpTransaction.getResponseImageBitmap();
            if (enumC4255a2 != EnumC4255a.f36195b || responseImageBitmap == null) {
                if (isResponseBodyEncoded) {
                    String string = yVar.requireContext().getString(R.string.chucker_body_omitted);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(string);
                    Intrinsics.checkNotNullExpressionValue(spannableStringBuilderValueOf, "valueOf(...)");
                    arrayList2.add(new z(spannableStringBuilderValueOf));
                } else if (mb.u.R(spannedResponseBody)) {
                    String string2 = yVar.requireContext().getString(R.string.chucker_body_empty);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    SpannableStringBuilder spannableStringBuilderValueOf2 = SpannableStringBuilder.valueOf(string2);
                    Intrinsics.checkNotNullExpressionValue(spannableStringBuilderValueOf2, "valueOf(...)");
                    arrayList2.add(new z(spannableStringBuilderValueOf2));
                } else {
                    String copy = yVar.getString(R.string.chucker_copy_response);
                    Intrinsics.checkNotNullExpressionValue(copy, "getString(...)");
                    Intrinsics.checkNotNullParameter(copy, "copy");
                    arrayList2.add(new C4252A());
                    Intrinsics.checkNotNullParameter(spannedResponseBody, "<this>");
                    List listZ = lb.k.Z(new C0527k(spannedResponseBody, 4));
                    ArrayList<CharSequence> arrayList3 = new ArrayList();
                    int size = listZ.size();
                    int length = 0;
                    for (int i9 = 0; i9 < size; i9++) {
                        arrayList3.add(spannedResponseBody.subSequence(length, ((String) listZ.get(i9)).length() + length));
                        length += ((String) listZ.get(i9)).length() + 1;
                    }
                    if (arrayList3.isEmpty()) {
                        arrayList3.add(spannedResponseBody.subSequence(0, spannedResponseBody.length()));
                    }
                    for (CharSequence charSequence : arrayList3) {
                        SpannableStringBuilder spannableStringBuilderValueOf3 = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : SpannableStringBuilder.valueOf(charSequence);
                        Intrinsics.checkNotNull(spannableStringBuilderValueOf3);
                        arrayList2.add(new z(spannableStringBuilderValueOf3));
                    }
                }
                return arrayList2;
            }
            this.f36241a = arrayList2;
            this.f36242b = responseImageBitmap;
            this.f36243c = 1;
            Paint paint = AbstractC4105c.f35380a;
            Object objG = AbstractC4133C.G(M.f35587a, new C4104b(responseImageBitmap, null), this);
            if (objG == aVar) {
                return aVar;
            }
            arrayList = arrayList2;
            obj = objG;
            bitmap = responseImageBitmap;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = this.f36242b;
            arrayList = this.f36241a;
            I4.d.u(obj);
        }
        arrayList.add(new C4254C(bitmap, (Double) obj));
        return arrayList;
    }
}
