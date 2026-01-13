package j;

import java.util.NoSuchElementException;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f1761a = new int[0];

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f1762b = new long[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f1763c = new Object[0];

    public static final int a(int[] iArr, int i4, int i5) {
        g.e(iArr, "array");
        int i6 = i4 - 1;
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) >>> 1;
            int i9 = iArr[i8];
            if (i9 < i5) {
                i7 = i8 + 1;
            } else {
                if (i9 <= i5) {
                    return i8;
                }
                i6 = i8 - 1;
            }
        }
        return ~i7;
    }

    public static final int b(long[] jArr, int i4, long j4) {
        g.e(jArr, "array");
        int i5 = i4 - 1;
        int i6 = 0;
        while (i6 <= i5) {
            int i7 = (i6 + i5) >>> 1;
            long j5 = jArr[i7];
            if (j5 < j4) {
                i6 = i7 + 1;
            } else {
                if (j5 <= j4) {
                    return i7;
                }
                i5 = i7 - 1;
            }
        }
        return ~i6;
    }

    public static final void c(String str) {
        g.e(str, "message");
        throw new IllegalArgumentException(str);
    }

    public static final void d(String str) {
        g.e(str, "message");
        throw new IndexOutOfBoundsException(str);
    }

    public static final void e(String str) {
        g.e(str, "message");
        throw new NoSuchElementException(str);
    }
}
