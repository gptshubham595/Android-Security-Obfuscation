package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n2 {
    public static final long a(int i5) {
        return b(i5, i5);
    }

    public static final long b(int i5, int i6) {
        return m2.c(d(i5, i6));
    }

    public static final long c(long j5, int i5, int i6) {
        int iK = m2.k(j5);
        if (iK < i5) {
            iK = i5;
        }
        if (iK > i6) {
            iK = i6;
        }
        int iG = m2.g(j5);
        if (iG >= i5) {
            i5 = iG;
        }
        if (i5 <= i6) {
            i6 = i5;
        }
        return (iK == m2.k(j5) && i6 == m2.g(j5)) ? j5 : b(iK, i6);
    }

    private static final long d(int i5, int i6) {
        if (!(i5 >= 0 && i6 >= 0)) {
            s1.a.a("start and end cannot be negative. [start: " + i5 + ", end: " + i6 + ']');
        }
        return (i6 & 4294967295L) | (i5 << 32);
    }
}
