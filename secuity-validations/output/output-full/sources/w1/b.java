package w1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b {
    public static final long a(int i4, int i5, int i6, int i7) {
        if (!((i6 >= 0) & (i5 >= i4) & (i7 >= i6) & (i4 >= 0))) {
            g.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return e(i4, i5, i6, i7);
    }

    public static /* synthetic */ long b(int i4, int i5, int i6) {
        if ((i6 & 2) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return a(0, i4, 0, i5);
    }

    public static final int c(int i4) {
        if (i4 < 8191) {
            return 13;
        }
        if (i4 < 32767) {
            return 15;
        }
        if (i4 < 65535) {
            return 16;
        }
        return i4 < 262143 ? 18 : 255;
    }

    public static final long d(long j4, long j5) {
        int i4 = (int) (j5 >> 32);
        int iH = a.h(j4);
        int iF = a.f(j4);
        if (i4 < iH) {
            i4 = iH;
        }
        if (i4 <= iF) {
            iF = i4;
        }
        int i5 = (int) (j5 & 4294967295L);
        int iG = a.g(j4);
        int iE = a.e(j4);
        if (i5 < iG) {
            i5 = iG;
        }
        if (i5 <= iE) {
            iE = i5;
        }
        return (iF << 32) | (iE & 4294967295L);
    }

    public static final long e(int i4, int i5, int i6, int i7) {
        int i8 = i7 == Integer.MAX_VALUE ? i6 : i7;
        int iC = c(i8);
        int i9 = i5 == Integer.MAX_VALUE ? i4 : i5;
        int iC2 = c(i9);
        if (iC + iC2 > 31) {
            g(i9, i8);
        }
        int i10 = i5 + 1;
        int i11 = i7 + 1;
        int i12 = iC2 - 13;
        return ((i10 & (~(i10 >> 31))) << 33) | ((i12 >> 1) + (i12 & 1)) | (i4 << 2) | (i6 << (iC2 + 2)) | ((i11 & (~(i11 >> 31))) << (iC2 + 33));
    }

    public static final long f(int i4, int i5, long j4) {
        int iH = a.h(j4) + i4;
        if (iH < 0) {
            iH = 0;
        }
        int iF = a.f(j4);
        if (iF != Integer.MAX_VALUE && (iF = iF + i4) < 0) {
            iF = 0;
        }
        int iG = a.g(j4) + i5;
        if (iG < 0) {
            iG = 0;
        }
        int iE = a.e(j4);
        return a(iH, iF, iG, (iE == Integer.MAX_VALUE || (iE = iE + i5) >= 0) ? iE : 0);
    }

    public static final void g(int i4, int i5) {
        throw new IllegalArgumentException("Can't represent a width of " + i4 + " and height of " + i5 + " in Constraints");
    }

    public static final Void h(int i4) {
        throw new IllegalArgumentException("Can't represent a size of " + i4 + " in Constraints");
    }
}
