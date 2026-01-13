package b4;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class m extends l {
    public static Integer i(String str) {
        v3.n.e(str, "<this>");
        return j(str, 10);
    }

    public static final Integer j(String str, int i5) {
        boolean z4;
        int i6;
        int i7;
        v3.n.e(str, "<this>");
        b.a(i5);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i8 = 0;
        char cCharAt = str.charAt(0);
        int i9 = -2147483647;
        if (v3.n.f(cCharAt, 48) < 0) {
            i6 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z4 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i9 = Integer.MIN_VALUE;
                z4 = true;
            }
        } else {
            z4 = false;
            i6 = 0;
        }
        int i10 = -59652323;
        while (i6 < length) {
            int iB = b.b(str.charAt(i6), i5);
            if (iB < 0) {
                return null;
            }
            if ((i8 < i10 && (i10 != -59652323 || i8 < (i10 = i9 / i5))) || (i7 = i8 * i5) < i9 + iB) {
                return null;
            }
            i8 = i7 - iB;
            i6++;
        }
        return z4 ? Integer.valueOf(i8) : Integer.valueOf(-i8);
    }

    public static Long k(String str) {
        v3.n.e(str, "<this>");
        return l(str, 10);
    }

    public static final Long l(String str, int i5) {
        boolean z4;
        v3.n.e(str, "<this>");
        b.a(i5);
        int length = str.length();
        Long l4 = null;
        if (length == 0) {
            return null;
        }
        int i6 = 0;
        char cCharAt = str.charAt(0);
        long j5 = -9223372036854775807L;
        if (v3.n.f(cCharAt, 48) < 0) {
            z4 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z4 = false;
                i6 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j5 = Long.MIN_VALUE;
                i6 = 1;
            }
        } else {
            z4 = false;
        }
        long j6 = 0;
        long j7 = -256204778801521550L;
        while (i6 < length) {
            int iB = b.b(str.charAt(i6), i5);
            if (iB < 0) {
                return l4;
            }
            if (j6 < j7) {
                if (j7 != -256204778801521550L) {
                    return l4;
                }
                j7 = j5 / i5;
                if (j6 < j7) {
                    return l4;
                }
            }
            Long l5 = l4;
            int i7 = i6;
            long j8 = j6 * i5;
            long j9 = iB;
            if (j8 < j5 + j9) {
                return l5;
            }
            j6 = j8 - j9;
            i6 = i7 + 1;
            l4 = l5;
        }
        return z4 ? Long.valueOf(j6) : Long.valueOf(-j6);
    }
}
