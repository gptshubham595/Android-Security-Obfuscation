package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {
    public static final long a(int i5, int i6, int i7, int i8) {
        if (!((i7 >= 0) & (i6 >= i5) & (i8 >= i7) & (i5 >= 0))) {
            l.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return g(i5, i6, i7, i8);
    }

    public static /* synthetic */ long b(int i5, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i5 = 0;
        }
        if ((i9 & 2) != 0) {
            i6 = Integer.MAX_VALUE;
        }
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        if ((i9 & 8) != 0) {
            i8 = Integer.MAX_VALUE;
        }
        return a(i5, i6, i7, i8);
    }

    public static final int c(int i5) {
        if (i5 < 8191) {
            return 13;
        }
        if (i5 < 32767) {
            return 15;
        }
        if (i5 < 65535) {
            return 16;
        }
        return i5 < 262143 ? 18 : 255;
    }

    public static final long d(long j5, long j6) {
        int i5 = (int) (j6 >> 32);
        int iN = b.n(j5);
        int iL = b.l(j5);
        if (i5 < iN) {
            i5 = iN;
        }
        if (i5 <= iL) {
            iL = i5;
        }
        int i6 = (int) (j6 & 4294967295L);
        int iM = b.m(j5);
        int iK = b.k(j5);
        if (i6 < iM) {
            i6 = iM;
        }
        if (i6 <= iK) {
            iK = i6;
        }
        return q.c((iL << 32) | (iK & 4294967295L));
    }

    public static final int e(long j5, int i5) {
        int iM = b.m(j5);
        int iK = b.k(j5);
        if (i5 < iM) {
            i5 = iM;
        }
        return i5 > iK ? iK : i5;
    }

    public static final int f(long j5, int i5) {
        int iN = b.n(j5);
        int iL = b.l(j5);
        if (i5 < iN) {
            i5 = iN;
        }
        return i5 > iL ? iL : i5;
    }

    public static final long g(int i5, int i6, int i7, int i8) {
        int i9 = i8 == Integer.MAX_VALUE ? i7 : i8;
        int iC = c(i9);
        int i10 = i6 == Integer.MAX_VALUE ? i5 : i6;
        int iC2 = c(i10);
        if (iC + iC2 > 31) {
            i(i10, i9);
        }
        int i11 = i6 + 1;
        int i12 = i8 + 1;
        int i13 = iC2 - 13;
        return b.b(((i11 & (~(i11 >> 31))) << 33) | ((i13 >> 1) + (i13 & 1)) | (i5 << 2) | (i7 << (iC2 + 2)) | ((i12 & (~(i12 >> 31))) << (iC2 + 33)));
    }

    public static final long h(long j5, int i5, int i6) {
        int iN = b.n(j5) + i5;
        if (iN < 0) {
            iN = 0;
        }
        int iL = b.l(j5);
        if (iL != Integer.MAX_VALUE && (iL = iL + i5) < 0) {
            iL = 0;
        }
        int iM = b.m(j5) + i6;
        if (iM < 0) {
            iM = 0;
        }
        int iK = b.k(j5);
        return a(iN, iL, iM, (iK == Integer.MAX_VALUE || (iK = iK + i6) >= 0) ? iK : 0);
    }

    public static final void i(int i5, int i6) {
        throw new IllegalArgumentException("Can't represent a width of " + i5 + " and height of " + i6 + " in Constraints");
    }

    public static final Void j(int i5) {
        throw new IllegalArgumentException("Can't represent a size of " + i5 + " in Constraints");
    }
}
