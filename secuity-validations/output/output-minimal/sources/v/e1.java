package v;

import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public int[] f5200a = new int[10];

    /* renamed from: b, reason: collision with root package name */
    public int f5201b;

    private final int[] i() {
        int[] iArr = this.f5200a;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
        v3.n.d(iArrCopyOf, "copyOf(...)");
        this.f5200a = iArrCopyOf;
        return iArrCopyOf;
    }

    public final void a() {
        this.f5201b = 0;
    }

    public final int b(int i5) {
        int[] iArr = this.f5200a;
        int iMin = Math.min(iArr.length, this.f5201b);
        for (int i6 = 0; i6 < iMin; i6++) {
            if (iArr[i6] == i5) {
                return i6;
            }
        }
        return -1;
    }

    public final int c() {
        return this.f5200a[this.f5201b - 1];
    }

    public final int d(int i5) {
        return this.f5200a[i5];
    }

    public final int e() {
        return this.f5200a[this.f5201b - 2];
    }

    public final int f(int i5) {
        int i6 = this.f5201b - 1;
        return i6 >= 0 ? this.f5200a[i6] : i5;
    }

    public final int g() {
        int[] iArr = this.f5200a;
        int i5 = this.f5201b - 1;
        this.f5201b = i5;
        return iArr[i5];
    }

    public final void h(int i5) {
        int[] iArrI = this.f5200a;
        if (this.f5201b >= iArrI.length) {
            iArrI = i();
        }
        int i6 = this.f5201b;
        this.f5201b = i6 + 1;
        iArrI[i6] = i5;
    }
}
