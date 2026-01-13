package z0;

import b1.c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class c0 implements w1.c {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(c0 c0Var, d0 d0Var) {
        c0Var.getClass();
        if (d0Var instanceof c1) {
            ((c1) d0Var).y();
        }
    }

    public static void h(c0 c0Var, d0 d0Var, int i4, int i5) {
        c0Var.getClass();
        a(c0Var, d0Var);
        d0Var.O(o1.b.q((i5 & 4294967295L) | (i4 << 32), d0Var.f3857h), 0.0f, null);
    }

    public static void j(c0 c0Var, d0 d0Var, long j4) {
        c0Var.getClass();
        a(c0Var, d0Var);
        d0Var.O(o1.b.q(j4, d0Var.f3857h), 0.0f, null);
    }

    public static void k(c0 c0Var, d0 d0Var) {
        long j4 = 0;
        long j5 = (j4 & 4294967295L) | (j4 << 32);
        if (c0Var.c() == w1.i.f3639d || c0Var.e() == 0) {
            a(c0Var, d0Var);
            d0Var.O(o1.b.q(j5, d0Var.f3857h), 0.0f, null);
        } else {
            int iE = (c0Var.e() - d0Var.f3853d) - ((int) (j5 >> 32));
            a(c0Var, d0Var);
            d0Var.O(o1.b.q((iE << 32) | (((int) (j5 & 4294967295L)) & 4294967295L), d0Var.f3857h), 0.0f, null);
        }
    }

    public static void m(c0 c0Var, d0 d0Var) {
        int i4 = f0.f3864b;
        e0 e0Var = e0.f3859f;
        long j4 = 0;
        long j5 = (j4 & 4294967295L) | (j4 << 32);
        if (c0Var.c() == w1.i.f3639d || c0Var.e() == 0) {
            a(c0Var, d0Var);
            d0Var.O(o1.b.q(j5, d0Var.f3857h), 0.0f, e0Var);
        } else {
            int iE = (c0Var.e() - d0Var.f3853d) - ((int) (j5 >> 32));
            a(c0Var, d0Var);
            d0Var.O(o1.b.q((iE << 32) | (((int) (j5 & 4294967295L)) & 4294967295L), d0Var.f3857h), 0.0f, e0Var);
        }
    }

    public float b(j jVar) {
        return Float.NaN;
    }

    public abstract w1.i c();

    public abstract int e();
}
