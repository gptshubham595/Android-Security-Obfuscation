package i;

import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c0 extends k {
    public c0(int i5) {
        super(i5, null);
    }

    public final boolean f(int i5) {
        i(this.f2579b + 1);
        int[] iArr = this.f2578a;
        int i6 = this.f2579b;
        iArr[i6] = i5;
        this.f2579b = i6 + 1;
        return true;
    }

    public final boolean g(int i5, int[] iArr) {
        v3.n.e(iArr, "elements");
        if (i5 < 0 || i5 > this.f2579b) {
            j.d.c("");
        }
        if (iArr.length == 0) {
            return false;
        }
        i(this.f2579b + iArr.length);
        int[] iArr2 = this.f2578a;
        int i6 = this.f2579b;
        if (i5 != i6) {
            j3.k.e(iArr2, iArr2, iArr.length + i5, i5, i6);
        }
        j3.k.i(iArr, iArr2, i5, 0, 0, 12, null);
        this.f2579b += iArr.length;
        return true;
    }

    public final void h() {
        this.f2579b = 0;
    }

    public final void i(int i5) {
        int[] iArr = this.f2578a;
        if (iArr.length < i5) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i5, (iArr.length * 3) / 2));
            v3.n.d(iArrCopyOf, "copyOf(...)");
            this.f2578a = iArrCopyOf;
        }
    }

    public final int j(int i5) {
        if (i5 < 0 || i5 >= this.f2579b) {
            j.d.c("Index must be between 0 and size");
        }
        int[] iArr = this.f2578a;
        int i6 = iArr[i5];
        int i7 = this.f2579b;
        if (i5 != i7 - 1) {
            j3.k.e(iArr, iArr, i5, i5 + 1, i7);
        }
        this.f2579b--;
        return i6;
    }

    public final void k(int i5, int i6) {
        int i7;
        if (i5 < 0 || i5 > (i7 = this.f2579b) || i6 < 0 || i6 > i7) {
            j.d.c("Index must be between 0 and size");
        }
        if (i6 < i5) {
            j.d.a("The end index must be < start index");
        }
        if (i6 != i5) {
            int i8 = this.f2579b;
            if (i6 < i8) {
                int[] iArr = this.f2578a;
                j3.k.e(iArr, iArr, i5, i6, i8);
            }
            this.f2579b -= i6 - i5;
        }
    }

    public final int l(int i5, int i6) {
        if (i5 < 0 || i5 >= this.f2579b) {
            j.d.c("Index must be between 0 and size");
        }
        int[] iArr = this.f2578a;
        int i7 = iArr[i5];
        iArr[i5] = i6;
        return i7;
    }

    public /* synthetic */ c0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 16 : i5);
    }
}
