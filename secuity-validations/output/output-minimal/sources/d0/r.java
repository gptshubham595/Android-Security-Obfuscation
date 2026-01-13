package d0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private final int f1556a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f1557b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f1558c;

    public r(int i5, long[] jArr, Object[] objArr) {
        this.f1556a = i5;
        this.f1557b = jArr;
        this.f1558c = objArr;
    }

    private final int a(long j5) {
        int i5 = this.f1556a - 1;
        if (i5 != -1) {
            int i6 = 0;
            if (i5 != 0) {
                while (i6 <= i5) {
                    int i7 = (i6 + i5) >>> 1;
                    long j6 = this.f1557b[i7] - j5;
                    if (j6 < 0) {
                        i6 = i7 + 1;
                    } else {
                        if (j6 <= 0) {
                            return i7;
                        }
                        i5 = i7 - 1;
                    }
                }
                return -(i6 + 1);
            }
            long j7 = this.f1557b[0];
            if (j7 == j5) {
                return 0;
            }
            if (j7 > j5) {
                return -2;
            }
        }
        return -1;
    }

    public final Object b(long j5) {
        int iA = a(j5);
        if (iA >= 0) {
            return this.f1558c[iA];
        }
        return null;
    }

    public final r c(long j5, Object obj) {
        int i5 = this.f1556a;
        int i6 = 0;
        int i7 = 0;
        for (Object obj2 : this.f1558c) {
            if (obj2 != null) {
                i7++;
            }
        }
        int i8 = i7 + 1;
        long[] jArr = new long[i8];
        Object[] objArr = new Object[i8];
        if (i8 > 1) {
            int i9 = 0;
            while (true) {
                if (i6 >= i8 || i9 >= i5) {
                    break;
                }
                long j6 = this.f1557b[i9];
                Object obj3 = this.f1558c[i9];
                if (j6 > j5) {
                    jArr[i6] = j5;
                    objArr[i6] = obj;
                    i6++;
                    break;
                }
                if (obj3 != null) {
                    jArr[i6] = j6;
                    objArr[i6] = obj3;
                    i6++;
                }
                i9++;
            }
            if (i9 == i5) {
                jArr[i7] = j5;
                objArr[i7] = obj;
            } else {
                while (i6 < i8) {
                    long j7 = this.f1557b[i9];
                    Object obj4 = this.f1558c[i9];
                    if (obj4 != null) {
                        jArr[i6] = j7;
                        objArr[i6] = obj4;
                        i6++;
                    }
                    i9++;
                }
            }
        } else {
            jArr[0] = j5;
            objArr[0] = obj;
        }
        return new r(i8, jArr, objArr);
    }

    public final boolean d(long j5, Object obj) {
        int iA = a(j5);
        if (iA < 0) {
            return false;
        }
        this.f1558c[iA] = obj;
        return true;
    }
}
