package l1;

import java.util.Arrays;
import u3.r;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public long[] f3373a = new long[192];

    /* renamed from: b, reason: collision with root package name */
    public long[] f3374b = new long[192];

    /* renamed from: c, reason: collision with root package name */
    public int f3375c;

    private final void h(int i5, int i6, long[] jArr) {
        int iMax = Math.max(i5 * 2, i6 + 3);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
        n.d(jArrCopyOf, "copyOf(...)");
        this.f3373a = jArrCopyOf;
        long[] jArrCopyOf2 = Arrays.copyOf(this.f3374b, iMax);
        n.d(jArrCopyOf2, "copyOf(...)");
        this.f3374b = jArrCopyOf2;
    }

    private final void k(long j5, int i5, int i6) {
        int i7;
        char c5;
        char c6;
        long[] jArr = this.f3373a;
        long[] jArr2 = this.f3374b;
        int iC = c();
        jArr2[0] = j5;
        int i8 = 1;
        while (i8 > 0) {
            i8--;
            long j6 = jArr2[i8];
            int i9 = 67108863;
            int i10 = ((int) j6) & 67108863;
            char c7 = 26;
            int i11 = ((int) (j6 >> 26)) & 67108863;
            char c8 = '4';
            char c9 = 511;
            int i12 = ((int) (j6 >> 52)) & 511;
            int i13 = i12 == 511 ? iC : i12 + i11;
            if (i11 < 0) {
                return;
            }
            while (i11 < jArr.length - 2 && i11 < i13) {
                int i14 = i11 + 2;
                long j7 = jArr[i14];
                int i15 = i9;
                char c10 = c7;
                if ((((int) (j7 >> c10)) & i15) == i10) {
                    long j8 = jArr[i11];
                    int i16 = i11 + 1;
                    c5 = c8;
                    long j9 = jArr[i16];
                    i7 = i10;
                    jArr[i11] = ((((int) j8) + i6) & 4294967295L) | ((((int) (j8 >> 32)) + i5) << 32);
                    jArr[i16] = ((((int) j9) + i6) & 4294967295L) | ((((int) (j9 >> 32)) + i5) << 32);
                    jArr[i14] = 2305843009213693952L | j7;
                    c6 = 511;
                    if ((((int) (j7 >> c5)) & 511) > 0) {
                        jArr2[i8] = (((i11 + 3) & i15) << c10) | ((-4503599560261633L) & j7);
                        i8++;
                    }
                } else {
                    i7 = i10;
                    c5 = c8;
                    c6 = c9;
                }
                i11 += 3;
                i9 = i15;
                c7 = c10;
                c9 = c6;
                c8 = c5;
                i10 = i7;
            }
        }
    }

    public final void a() {
        long[] jArr = this.f3373a;
        int i5 = this.f3375c;
        for (int i6 = 0; i6 < jArr.length - 2 && i6 < i5; i6 += 3) {
            int i7 = i6 + 2;
            jArr[i7] = jArr[i7] & (-2305843009213693953L);
        }
    }

    public final void b() {
        long[] jArr = this.f3373a;
        int i5 = this.f3375c;
        long[] jArr2 = this.f3374b;
        int i6 = 0;
        for (int i7 = 0; i7 < jArr.length - 2 && i6 < jArr2.length - 2 && i7 < i5; i7 += 3) {
            int i8 = i7 + 2;
            if (jArr[i8] != 2305843009213693951L) {
                jArr2[i6] = jArr[i7];
                jArr2[i6 + 1] = jArr[i7 + 1];
                jArr2[i6 + 2] = jArr[i8];
                i6 += 3;
            }
        }
        this.f3375c = i6;
        this.f3373a = jArr2;
        this.f3374b = jArr;
    }

    public final int c() {
        return this.f3375c / 3;
    }

    public final void d(int i5, int i6, int i7, int i8, int i9, int i10, boolean z4, boolean z5) {
        long[] jArr = this.f3373a;
        int i11 = this.f3375c;
        int i12 = i11 + 3;
        this.f3375c = i12;
        int length = jArr.length;
        if (length <= i12) {
            h(length, i11, jArr);
        }
        long[] jArr2 = this.f3373a;
        jArr2[i11] = (i6 << 32) | (i7 & 4294967295L);
        jArr2[i11 + 1] = (i8 << 32) | (i9 & 4294967295L);
        int i13 = i10 & 67108863;
        jArr2[i11 + 2] = ((z5 ? 1L : 0L) << 63) | ((z4 ? 1L : 0L) << 62) | (1 << 61) | (0 << 52) | (i13 << 26) | (i5 & 67108863);
        if (i10 < 0) {
            return;
        }
        for (int i14 = i11 - 3; i14 >= 0; i14 -= 3) {
            int i15 = i14 + 2;
            long j5 = jArr2[i15];
            if ((((int) j5) & 67108863) == i13) {
                jArr2[i15] = (j5 & (-2301339409586323457L)) | (((i11 - i14) & 511) << 52);
                return;
            }
        }
    }

    public final void e(int i5) {
        int i6 = i5 & 67108863;
        long[] jArr = this.f3373a;
        int i7 = this.f3375c;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            int i9 = i8 + 2;
            long j5 = jArr[i9];
            if ((((int) j5) & 67108863) == i6) {
                jArr[i9] = 2305843009213693952L | j5;
                return;
            }
        }
    }

    public final boolean f(int i5, int i6, int i7, int i8, int i9) {
        int i10 = i5 & 67108863;
        long[] jArr = this.f3373a;
        int i11 = this.f3375c;
        for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
            int i13 = i12 + 2;
            long j5 = jArr[i13];
            if ((((int) j5) & 67108863) == i10) {
                long j6 = jArr[i12];
                jArr[i12] = (i7 & 4294967295L) | (i6 << 32);
                int i14 = i12;
                jArr[i12 + 1] = (i9 & 4294967295L) | (i8 << 32);
                jArr[i13] = 2305843009213693952L | j5;
                int i15 = i6 - ((int) (j6 >> 32));
                int i16 = i7 - ((int) j6);
                if ((i15 != 0) | (i16 != 0)) {
                    k(((-4503599560261633L) & j5) | (((i14 + 3) & 67108863) << 26), i15, i16);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean g(int i5) {
        int i6 = i5 & 67108863;
        long[] jArr = this.f3373a;
        int i7 = this.f3375c;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            int i9 = i8 + 2;
            if ((((int) jArr[i9]) & 67108863) == i6) {
                jArr[i8] = -1;
                jArr[i8 + 1] = -1;
                jArr[i9] = 2305843009213693951L;
                return true;
            }
        }
        return false;
    }

    public final boolean i(int i5, int i6, int i7, int i8, int i9) {
        int i10 = i5 & 67108863;
        long[] jArr = this.f3373a;
        int i11 = this.f3375c;
        for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
            int i13 = i12 + 2;
            long j5 = jArr[i13];
            if ((((int) j5) & 67108863) == i10) {
                jArr[i12] = (i6 << 32) | (i7 & 4294967295L);
                jArr[i12 + 1] = (i8 << 32) | (i9 & 4294967295L);
                jArr[i13] = 2305843009213693952L | j5;
                return true;
            }
        }
        return false;
    }

    public final boolean j(int i5, boolean z4, boolean z5) {
        int i6 = i5 & 67108863;
        long[] jArr = this.f3373a;
        int i7 = this.f3375c;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            int i9 = i8 + 2;
            long j5 = jArr[i9];
            if ((((int) j5) & 67108863) == i6) {
                jArr[i9] = ((z4 ? 1L : 0L) * 4611686018427387904L) | (4611686018427387903L & j5) | ((z5 ? 1L : 0L) * Long.MIN_VALUE);
                return true;
            }
        }
        return false;
    }

    public final boolean l(int i5, r rVar) {
        int i6 = i5 & 67108863;
        long[] jArr = this.f3373a;
        int i7 = this.f3375c;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            if ((((int) jArr[i8 + 2]) & 67108863) == i6) {
                long j5 = jArr[i8];
                long j6 = jArr[i8 + 1];
                rVar.m(Integer.valueOf((int) (j5 >> 32)), Integer.valueOf((int) j5), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) j6));
                return true;
            }
        }
        return false;
    }
}
