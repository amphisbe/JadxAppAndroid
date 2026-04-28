package U9;

import K9.C0527k;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;
import mb.u;
import w2.AbstractC4550a;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends C8.a {
    public static void C(File file, File target) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!file.exists()) {
            Intrinsics.checkNotNullParameter(file, "file");
            throw new a(file, null, "The source file doesn't exist.");
        }
        if (target.exists() && !target.delete()) {
            Intrinsics.checkNotNullParameter(file, "file");
            throw new a(file, target, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!target.mkdirs()) {
                throw new B0.a(file, target, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(target);
            try {
                AbstractC4550a.h(fileInputStream, fileOutputStream, 8192);
                u0.e(fileOutputStream, null);
                u0.e(fileInputStream, null);
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                u0.e(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static ArrayList D(File file) {
        Charset charset = AbstractC3930a.f34522a;
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        ArrayList arrayList = new ArrayList();
        A4.a action = new A4.a(arrayList, 5);
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(action, "action");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
        Intrinsics.checkNotNullParameter(bufferedReader, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            Intrinsics.checkNotNullParameter(bufferedReader, "<this>");
            Iterator it = lb.k.K(new C0527k(bufferedReader)).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            u0.e(bufferedReader, null);
            return arrayList;
        } finally {
        }
    }

    public static String E(File file) {
        Charset charset = AbstractC3930a.f34522a;
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strP = I4.d.p(inputStreamReader);
            u0.e(inputStreamReader, null);
            return strP;
        } finally {
        }
    }

    public static File F(File file, String relative) {
        int length;
        File file2;
        int iO;
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(relative, "relative");
        File relative2 = new File(relative);
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(relative2, "relative");
        Intrinsics.checkNotNullParameter(relative2, "<this>");
        String path = relative2.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        char c5 = File.separatorChar;
        int iO2 = u.O(path, c5, 0, false, 4);
        if (iO2 != 0) {
            length = (iO2 <= 0 || path.charAt(iO2 + (-1)) != ':') ? (iO2 == -1 && u.I(path, ':')) ? path.length() : 0 : iO2 + 1;
        } else if (path.length() <= 1 || path.charAt(1) != c5 || (iO = u.O(path, c5, 2, false, 4)) < 0) {
            length = 1;
        } else {
            int iO3 = u.O(path, c5, iO + 1, false, 4);
            length = iO3 >= 0 ? iO3 + 1 : path.length();
        }
        if (length > 0) {
            return relative2;
        }
        String string = file.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if ((string.length() == 0) || u.I(string, c5)) {
            file2 = new File(string + relative2);
        } else {
            file2 = new File(string + c5 + relative2);
        }
        return file2;
    }

    public static void G(File file, String text, Charset charset) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            H(fileOutputStream, text, charset);
            u0.e(fileOutputStream, null);
        } finally {
        }
    }

    public static final void H(FileOutputStream fileOutputStream, String text, Charset charset) throws IOException {
        Intrinsics.checkNotNullParameter(fileOutputStream, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        Intrinsics.checkNotNullParameter(charset, "<this>");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder encoder = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        Intrinsics.checkNotNull(encoder);
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192 * ((int) Math.ceil(encoder.maxBytesPerChar())));
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
        int i7 = 0;
        int i9 = 0;
        while (i7 < text.length()) {
            int iMin = Math.min(8192 - i9, text.length() - i7);
            int i10 = i7 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(cArrArray, "array(...)");
            text.getChars(i7, i10, cArrArray, i9);
            charBufferAllocate.limit(iMin + i9);
            i9 = 1;
            if (!encoder.encode(charBufferAllocate, byteBufferAllocate, i10 == text.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i9 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i7 = i10;
        }
    }
}
