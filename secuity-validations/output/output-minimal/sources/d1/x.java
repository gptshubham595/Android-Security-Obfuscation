package d1;

import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class x {

    /* renamed from: a, reason: collision with root package name */
    private int[] f1851a;

    /* renamed from: b, reason: collision with root package name */
    private int f1852b;

    public x(int i5) {
        this.f1851a = new int[i5];
    }

    private final boolean a(int i5, int i6) {
        int[] iArr = this.f1851a;
        int i7 = iArr[i5];
        int i8 = iArr[i6];
        return i7 < i8 || (i7 == i8 && iArr[i5 + 1] <= iArr[i6 + 1]);
    }

    private final int e(int i5, int i6, int i7) {
        int i8 = i5 - i7;
        while (i5 < i6) {
            if (a(i5, i6)) {
                i8 += i7;
                l(i8, i5);
            }
            i5 += i7;
        }
        int i9 = i8 + i7;
        l(i9, i6);
        return i9;
    }

    private final void i(int i5, int i6, int i7) {
        if (i5 < i6) {
            int iE = e(i5, i6, i7);
            i(i5, iE - i7, i7);
            i(iE + i7, i6, i7);
        }
    }

    private final int[] j(int[] iArr) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
        v3.n.d(iArrCopyOf, "copyOf(...)");
        this.f1851a = iArrCopyOf;
        return iArrCopyOf;
    }

    private final void l(int i5, int i6) {
        int[] iArr = this.f1851a;
        x0.i(iArr, i5, i6);
        x0.i(iArr, i5 + 1, i6 + 1);
        x0.i(iArr, i5 + 2, i6 + 2);
    }

    public final int b(int i5) {
        return this.f1851a[i5];
    }

    public final int c() {
        return this.f1852b;
    }

    public final boolean d() {
        return this.f1852b != 0;
    }

    public final int f() {
        int[] iArr = this.f1851a;
        int i5 = this.f1852b - 1;
        this.f1852b = i5;
        return iArr[i5];
    }

    public final void g(int i5, int i6, int i7) {
        int i8 = this.f1852b;
        int[] iArrJ = this.f1851a;
        int i9 = i8 + 3;
        if (i9 >= iArrJ.length) {
            iArrJ = j(iArrJ);
        }
        iArrJ[i8] = i5 + i7;
        iArrJ[i8 + 1] = i6 + i7;
        iArrJ[i8 + 2] = i7;
        this.f1852b = i9;
    }

    public final void h(int i5, int i6, int i7, int i8) {
        int i9 = this.f1852b;
        int[] iArrJ = this.f1851a;
        int i10 = i9 + 4;
        if (i10 >= iArrJ.length) {
            iArrJ = j(iArrJ);
        }
        iArrJ[i9] = i5;
        iArrJ[i9 + 1] = i6;
        iArrJ[i9 + 2] = i7;
        iArrJ[i9 + 3] = i8;
        this.f1852b = i10;
    }

    public final void k() {
        int i5 = this.f1852b;
        if (!(i5 % 3 == 0)) {
            a1.a.b("Array size not a multiple of 3");
        }
        if (i5 > 3) {
            i(0, i5 - 3, 3);
        }
    }
}
