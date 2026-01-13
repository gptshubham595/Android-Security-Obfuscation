package f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private int f2074a;

    /* renamed from: b, reason: collision with root package name */
    private long[] f2075b = q.b(16);

    /* renamed from: c, reason: collision with root package name */
    private int[] f2076c = new int[16];

    /* renamed from: d, reason: collision with root package name */
    private int[] f2077d;

    /* renamed from: e, reason: collision with root package name */
    private int f2078e;

    public n() {
        int[] iArr = new int[16];
        int i5 = 0;
        while (i5 < 16) {
            int i6 = i5 + 1;
            iArr[i5] = i6;
            i5 = i6;
        }
        this.f2077d = iArr;
    }

    private final int b() {
        int length = this.f2077d.length;
        if (this.f2078e >= length) {
            int i5 = length * 2;
            int[] iArr = new int[i5];
            int i6 = 0;
            while (i6 < i5) {
                int i7 = i6 + 1;
                iArr[i6] = i7;
                i6 = i7;
            }
            j3.k.i(this.f2077d, iArr, 0, 0, 0, 14, null);
            this.f2077d = iArr;
        }
        int i8 = this.f2078e;
        this.f2078e = this.f2077d[i8];
        return i8;
    }

    private final void c(int i5) {
        int length = this.f2075b.length;
        if (i5 <= length) {
            return;
        }
        int i6 = length * 2;
        long[] jArrB = q.b(i6);
        int[] iArr = new int[i6];
        j3.k.j(this.f2075b, jArrB, 0, 0, 0, 12, null);
        j3.k.i(this.f2076c, iArr, 0, 0, 0, 14, null);
        this.f2075b = jArrB;
        this.f2076c = iArr;
    }

    private final void d(int i5) {
        this.f2077d[i5] = this.f2078e;
        this.f2078e = i5;
    }

    private final void g(int i5) {
        long[] jArr = this.f2075b;
        int i6 = this.f2074a >> 1;
        while (i5 < i6) {
            int i7 = (i5 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 >= this.f2074a || v3.n.g(jArr[i7], jArr[i8]) >= 0) {
                if (v3.n.g(jArr[i8], jArr[i5]) >= 0) {
                    return;
                }
                i(i8, i5);
                i5 = i8;
            } else {
                if (v3.n.g(jArr[i7], jArr[i5]) >= 0) {
                    return;
                }
                i(i7, i5);
                i5 = i7;
            }
        }
    }

    private final void h(int i5) {
        long[] jArr = this.f2075b;
        long j5 = jArr[i5];
        while (i5 > 0) {
            int i6 = ((i5 + 1) >> 1) - 1;
            if (v3.n.g(jArr[i6], j5) <= 0) {
                return;
            }
            i(i6, i5);
            i5 = i6;
        }
    }

    private final void i(int i5, int i6) {
        long[] jArr = this.f2075b;
        int[] iArr = this.f2076c;
        int[] iArr2 = this.f2077d;
        long j5 = jArr[i5];
        jArr[i5] = jArr[i6];
        jArr[i6] = j5;
        int i7 = iArr[i5];
        int i8 = iArr[i6];
        iArr[i5] = i8;
        iArr[i6] = i7;
        iArr2[i8] = i5;
        iArr2[i7] = i6;
    }

    public final int a(long j5) {
        c(this.f2074a + 1);
        int i5 = this.f2074a;
        this.f2074a = i5 + 1;
        int iB = b();
        this.f2075b[i5] = j5;
        this.f2076c[i5] = iB;
        this.f2077d[iB] = i5;
        h(i5);
        return iB;
    }

    public final long e(long j5) {
        return this.f2074a > 0 ? this.f2075b[0] : j5;
    }

    public final void f(int i5) {
        int i6 = this.f2077d[i5];
        i(i6, this.f2074a - 1);
        this.f2074a--;
        h(i6);
        g(i6);
        d(i5);
    }
}
