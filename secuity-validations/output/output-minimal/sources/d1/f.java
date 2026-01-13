package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract class f {
    public static final int b(int[] iArr, int i5) {
        return iArr[i5 + c(iArr)];
    }

    private static final int c(int[] iArr) {
        return iArr.length / 2;
    }

    public static final void d(int[] iArr, int i5, int i6) {
        iArr[i5 + c(iArr)] = i6;
    }

    public static int[] a(int[] iArr) {
        return iArr;
    }
}
