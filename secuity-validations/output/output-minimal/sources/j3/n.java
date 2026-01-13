package j3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n extends m {
    public static List c(Object[] objArr) {
        v3.n.e(objArr, "<this>");
        List listA = p.a(objArr);
        v3.n.d(listA, "asList(...)");
        return listA;
    }

    public static final float[] d(float[] fArr, float[] fArr2, int i5, int i6, int i7) {
        v3.n.e(fArr, "<this>");
        v3.n.e(fArr2, "destination");
        System.arraycopy(fArr, i6, fArr2, i5, i7 - i6);
        return fArr2;
    }

    public static int[] e(int[] iArr, int[] iArr2, int i5, int i6, int i7) {
        v3.n.e(iArr, "<this>");
        v3.n.e(iArr2, "destination");
        System.arraycopy(iArr, i6, iArr2, i5, i7 - i6);
        return iArr2;
    }

    public static long[] f(long[] jArr, long[] jArr2, int i5, int i6, int i7) {
        v3.n.e(jArr, "<this>");
        v3.n.e(jArr2, "destination");
        System.arraycopy(jArr, i6, jArr2, i5, i7 - i6);
        return jArr2;
    }

    public static Object[] g(Object[] objArr, Object[] objArr2, int i5, int i6, int i7) {
        v3.n.e(objArr, "<this>");
        v3.n.e(objArr2, "destination");
        System.arraycopy(objArr, i6, objArr2, i5, i7 - i6);
        return objArr2;
    }

    public static /* synthetic */ float[] h(float[] fArr, float[] fArr2, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i5 = 0;
        }
        if ((i8 & 4) != 0) {
            i6 = 0;
        }
        if ((i8 & 8) != 0) {
            i7 = fArr.length;
        }
        return d(fArr, fArr2, i5, i6, i7);
    }

    public static /* synthetic */ int[] i(int[] iArr, int[] iArr2, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i5 = 0;
        }
        if ((i8 & 4) != 0) {
            i6 = 0;
        }
        if ((i8 & 8) != 0) {
            i7 = iArr.length;
        }
        return e(iArr, iArr2, i5, i6, i7);
    }

    public static /* synthetic */ long[] j(long[] jArr, long[] jArr2, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i5 = 0;
        }
        if ((i8 & 4) != 0) {
            i6 = 0;
        }
        if ((i8 & 8) != 0) {
            i7 = jArr.length;
        }
        return f(jArr, jArr2, i5, i6, i7);
    }

    public static /* synthetic */ Object[] k(Object[] objArr, Object[] objArr2, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i5 = 0;
        }
        if ((i8 & 4) != 0) {
            i6 = 0;
        }
        if ((i8 & 8) != 0) {
            i7 = objArr.length;
        }
        return g(objArr, objArr2, i5, i6, i7);
    }

    public static Object[] l(Object[] objArr, int i5, int i6) {
        v3.n.e(objArr, "<this>");
        l.b(i6, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i5, i6);
        v3.n.d(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static final void m(int[] iArr, int i5, int i6, int i7) {
        v3.n.e(iArr, "<this>");
        Arrays.fill(iArr, i6, i7, i5);
    }

    public static void n(long[] jArr, long j5, int i5, int i6) {
        v3.n.e(jArr, "<this>");
        Arrays.fill(jArr, i5, i6, j5);
    }

    public static void o(Object[] objArr, Object obj, int i5, int i6) {
        v3.n.e(objArr, "<this>");
        Arrays.fill(objArr, i5, i6, obj);
    }

    public static /* synthetic */ void p(int[] iArr, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = iArr.length;
        }
        m(iArr, i5, i6, i7);
    }

    public static /* synthetic */ void q(long[] jArr, long j5, int i5, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i5 = 0;
        }
        if ((i7 & 4) != 0) {
            i6 = jArr.length;
        }
        n(jArr, j5, i5, i6);
    }

    public static int[] r(int[] iArr, int i5) {
        v3.n.e(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i5;
        v3.n.b(iArrCopyOf);
        return iArrCopyOf;
    }

    public static int[] s(int[] iArr, int[] iArr2) {
        v3.n.e(iArr, "<this>");
        v3.n.e(iArr2, "elements");
        int length = iArr.length;
        int length2 = iArr2.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
        v3.n.b(iArrCopyOf);
        return iArrCopyOf;
    }

    public static Object[] t(Object[] objArr, Object obj) {
        v3.n.e(objArr, "<this>");
        int length = objArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + 1);
        objArrCopyOf[length] = obj;
        v3.n.b(objArrCopyOf);
        return objArrCopyOf;
    }

    public static void u(int[] iArr) {
        v3.n.e(iArr, "<this>");
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }

    public static void v(Object[] objArr, Comparator comparator) {
        v3.n.e(objArr, "<this>");
        v3.n.e(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static void w(Object[] objArr, Comparator comparator, int i5, int i6) {
        v3.n.e(objArr, "<this>");
        v3.n.e(comparator, "comparator");
        Arrays.sort(objArr, i5, i6, comparator);
    }
}
