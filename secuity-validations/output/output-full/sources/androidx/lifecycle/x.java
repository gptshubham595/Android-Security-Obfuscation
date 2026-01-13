package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f241a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f242b = new HashMap();

    public static void a(Constructor constructor, t tVar) {
        try {
            p3.g.b(constructor.newInstance(tVar));
            throw new ClassCastException();
        } catch (IllegalAccessException e4) {
            throw new RuntimeException(e4);
        } catch (InstantiationException e5) {
            throw new RuntimeException(e5);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    public static final String b(String str) {
        StringBuilder sb = new StringBuilder();
        int iB = v3.g.B(str, ".", 0, false);
        if (iB >= 0) {
            int length = str.length();
            if (length < 0) {
                throw new OutOfMemoryError();
            }
            StringBuilder sb2 = new StringBuilder(length);
            int i4 = 0;
            do {
                sb2.append((CharSequence) str, i4, iB);
                sb2.append("_");
                i4 = iB + 1;
                if (iB >= str.length()) {
                    break;
                }
                iB = v3.g.B(str, ".", i4, false);
            } while (iB > 0);
            sb2.append((CharSequence) str, i4, str.length());
            str = sb2.toString();
            p3.g.d(str, "toString(...)");
        }
        sb.append(str);
        sb.append("_LifecycleAdapter");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0134 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(java.lang.Class r13) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.x.c(java.lang.Class):int");
    }
}
