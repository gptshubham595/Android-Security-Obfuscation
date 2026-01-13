package w;

import java.lang.reflect.InvocationTargetException;
import v.f2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l0 extends o.d {

    /* renamed from: b, reason: collision with root package name */
    public int f3605b;

    /* renamed from: d, reason: collision with root package name */
    public int f3607d;

    /* renamed from: f, reason: collision with root package name */
    public int f3609f;

    /* renamed from: a, reason: collision with root package name */
    public i0[] f3604a = new i0[16];

    /* renamed from: c, reason: collision with root package name */
    public int[] f3606c = new int[16];

    /* renamed from: e, reason: collision with root package name */
    public Object[] f3608e = new Object[16];

    public final void B() {
        this.f3605b = 0;
        this.f3607d = 0;
        e3.l.T(this.f3608e, 0, this.f3609f);
        this.f3609f = 0;
    }

    public final void C(v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (E()) {
            k0 k0Var = new k0(this);
            while (true) {
                l0 l0Var = k0Var.f3602d;
                i0 i0Var = l0Var.f3604a[k0Var.f3599a];
                v.a aVarB = i0Var.b(k0Var);
                v.c cVar2 = cVar;
                f2 f2Var2 = f2Var;
                d0.l lVar2 = lVar;
                j0 j0Var2 = j0Var;
                try {
                    i0Var.a(k0Var, cVar2, f2Var2, lVar2, j0Var2);
                    int i4 = k0Var.f3599a;
                    int i5 = l0Var.f3605b;
                    if (i4 < i5) {
                        i0 i0Var2 = l0Var.f3604a[i4];
                        k0Var.f3600b += i0Var2.f3595a;
                        k0Var.f3601c += i0Var2.f3596b;
                        int i6 = i4 + 1;
                        k0Var.f3599a = i6;
                        if (i6 >= i5) {
                            break;
                        }
                        cVar = cVar2;
                        f2Var = f2Var2;
                        lVar = lVar2;
                        j0Var = j0Var2;
                    } else {
                        break;
                    }
                } finally {
                }
            }
        }
        B();
    }

    public final boolean D() {
        return this.f3605b == 0;
    }

    public final boolean E() {
        return this.f3605b != 0;
    }

    public final void F(i0 i0Var) {
        int i4 = this.f3605b;
        i0[] i0VarArr = this.f3604a;
        if (i4 == i0VarArr.length) {
            i0[] i0VarArr2 = new i0[(i4 > 1024 ? 1024 : i4) + i4];
            System.arraycopy(i0VarArr, 0, i0VarArr2, 0, i4);
            this.f3604a = i0VarArr2;
        }
        int i5 = this.f3607d;
        int i6 = i0Var.f3595a;
        int i7 = i0Var.f3596b;
        int i8 = i5 + i6;
        int[] iArr = this.f3606c;
        int length = iArr.length;
        if (i8 > length) {
            int i9 = (length > 1024 ? 1024 : length) + length;
            if (i9 >= i8) {
                i8 = i9;
            }
            int[] iArr2 = new int[i8];
            e3.l.N(iArr, iArr2, 0, 0, length);
            this.f3606c = iArr2;
        }
        int i10 = this.f3609f + i7;
        Object[] objArr = this.f3608e;
        int length2 = objArr.length;
        if (i10 > length2) {
            int i11 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i11 >= i10) {
                i10 = i11;
            }
            Object[] objArr2 = new Object[i10];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f3608e = objArr2;
        }
        i0[] i0VarArr3 = this.f3604a;
        int i12 = this.f3605b;
        this.f3605b = i12 + 1;
        i0VarArr3[i12] = i0Var;
        this.f3607d += i0Var.f3595a;
        this.f3609f += i7;
    }
}
