package e3;

import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes.dex */
public abstract class l extends a.a {
    public static boolean M(Object[] objArr, Object obj) {
        return W(objArr, obj) >= 0;
    }

    public static void N(int[] iArr, int[] iArr2, int i4, int i5, int i6) {
        p3.g.e(iArr, "<this>");
        p3.g.e(iArr2, "destination");
        System.arraycopy(iArr, i5, iArr2, i4, i6 - i5);
    }

    public static void O(long[] jArr, long[] jArr2, int i4, int i5, int i6) {
        p3.g.e(jArr, "<this>");
        p3.g.e(jArr2, "destination");
        System.arraycopy(jArr, i5, jArr2, i4, i6 - i5);
    }

    public static void P(Object[] objArr, Object[] objArr2, int i4, int i5, int i6) {
        p3.g.e(objArr, "<this>");
        p3.g.e(objArr2, "destination");
        System.arraycopy(objArr, i5, objArr2, i4, i6 - i5);
    }

    public static /* synthetic */ void Q(int[] iArr, int[] iArr2, int i4, int i5, int i6) {
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = iArr.length;
        }
        N(iArr, iArr2, i4, 0, i5);
    }

    public static /* synthetic */ void R(Object[] objArr, Object[] objArr2, int i4, int i5, int i6) {
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        P(objArr, objArr2, 0, i4, i5);
    }

    public static Object[] S(Object[] objArr, int i4, int i5) {
        p3.g.e(objArr, "<this>");
        int length = objArr.length;
        if (i5 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i4, i5);
            p3.g.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i5 + ") is greater than size (" + length + ").");
    }

    public static void T(Object[] objArr, int i4, int i5) {
        p3.g.e(objArr, "<this>");
        Arrays.fill(objArr, i4, i5, (Object) null);
    }

    public static void U(long[] jArr, long j4) {
        int length = jArr.length;
        p3.g.e(jArr, "<this>");
        Arrays.fill(jArr, 0, length, j4);
    }

    public static int V(long[] jArr) {
        p3.g.e(jArr, "<this>");
        return jArr.length - 1;
    }

    public static int W(Object[] objArr, Object obj) {
        int i4 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i4 < length) {
                if (objArr[i4] == null) {
                    return i4;
                }
                i4++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i4 < length2) {
            if (obj.equals(objArr[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public static void X(Object[] objArr, Comparator comparator, int i4, int i5) {
        p3.g.e(objArr, "<this>");
        p3.g.e(comparator, "comparator");
        Arrays.sort(objArr, i4, i5, comparator);
    }
}
