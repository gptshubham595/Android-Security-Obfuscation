package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class r2 {
    public static final void a(i.c0 c0Var, int i5) {
        if (c0Var.f2579b == 0 || !(c0Var.b(0) == i5 || c0Var.b(c0Var.f2579b - 1) == i5)) {
            int i6 = c0Var.f2579b;
            c0Var.f(i5);
            while (i6 > 0) {
                int i7 = ((i6 + 1) >>> 1) - 1;
                int iB = c0Var.b(i7);
                if (i5 <= iB) {
                    break;
                }
                c0Var.l(i6, iB);
                i6 = i7;
            }
            c0Var.l(i6, i5);
        }
    }

    public static /* synthetic */ i.c0 c(i.c0 c0Var, int i5, v3.h hVar) {
        int i6 = 1;
        if ((i5 & 1) != 0) {
            c0Var = new i.c0(0, i6, null);
        }
        return b(c0Var);
    }

    public static final boolean d(i.c0 c0Var) {
        return c0Var.f2579b != 0;
    }

    public static final int e(i.c0 c0Var) {
        return c0Var.a();
    }

    public static final int f(i.c0 c0Var) {
        int iB;
        int i5 = c0Var.f2579b;
        int iB2 = c0Var.b(0);
        while (c0Var.f2579b != 0 && c0Var.b(0) == iB2) {
            c0Var.l(0, c0Var.e());
            c0Var.j(c0Var.f2579b - 1);
            int i6 = c0Var.f2579b;
            int i7 = i6 >>> 1;
            int i8 = 0;
            while (i8 < i7) {
                int iB3 = c0Var.b(i8);
                int i9 = (i8 + 1) * 2;
                int i10 = i9 - 1;
                int iB4 = c0Var.b(i10);
                if (i9 >= i6 || (iB = c0Var.b(i9)) <= iB4) {
                    if (iB4 > iB3) {
                        c0Var.l(i8, iB4);
                        c0Var.l(i10, iB3);
                        i8 = i10;
                    }
                } else if (iB > iB3) {
                    c0Var.l(i8, iB);
                    c0Var.l(i9, iB3);
                    i8 = i9;
                }
            }
        }
        return iB2;
    }

    public static i.c0 b(i.c0 c0Var) {
        return c0Var;
    }
}
