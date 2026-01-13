package h4;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class g0 {
    public static final int a(String str, int i5, int i6, int i7) {
        return (int) e0.c(str, i5, i6, i7);
    }

    public static final long b(String str, long j5, long j6, long j7) {
        String strD = e0.d(str);
        if (strD == null) {
            return j5;
        }
        Long lK = b4.e.k(strD);
        if (lK == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strD + '\'').toString());
        }
        long jLongValue = lK.longValue();
        if (j6 <= jLongValue && jLongValue <= j7) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j6 + ".." + j7 + ", but is '" + jLongValue + '\'').toString());
    }

    public static final String c(String str, String str2) {
        String strD = e0.d(str);
        return strD == null ? str2 : strD;
    }

    public static final boolean d(String str, boolean z4) {
        String strD = e0.d(str);
        return strD != null ? Boolean.parseBoolean(strD) : z4;
    }

    public static /* synthetic */ int e(String str, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            i6 = 1;
        }
        if ((i8 & 8) != 0) {
            i7 = Integer.MAX_VALUE;
        }
        return e0.b(str, i5, i6, i7);
    }

    public static /* synthetic */ long f(String str, long j5, long j6, long j7, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            j6 = 1;
        }
        long j8 = j6;
        if ((i5 & 8) != 0) {
            j7 = Long.MAX_VALUE;
        }
        return e0.c(str, j5, j8, j7);
    }
}
