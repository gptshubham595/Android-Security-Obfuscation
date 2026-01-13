package h4;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class m0 {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f2488b = AtomicIntegerFieldUpdater.newUpdater(m0.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    private n0[] f2489a;

    private final n0[] g() {
        n0[] n0VarArr = this.f2489a;
        if (n0VarArr == null) {
            n0[] n0VarArr2 = new n0[4];
            this.f2489a = n0VarArr2;
            return n0VarArr2;
        }
        if (c() < n0VarArr.length) {
            return n0VarArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(n0VarArr, c() * 2);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        n0[] n0VarArr3 = (n0[]) objArrCopyOf;
        this.f2489a = n0VarArr3;
        return n0VarArr3;
    }

    private final void k(int i5) {
        f2488b.set(this, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void l(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.c()
            if (r1 < r2) goto Lb
            goto L3e
        Lb:
            h4.n0[] r2 = r5.f2489a
            v3.n.b(r2)
            int r0 = r0 + 2
            int r3 = r5.c()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            v3.n.b(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            v3.n.b(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            v3.n.b(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            v3.n.b(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
        L3e:
            return
        L3f:
            r5.n(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.m0.l(int):void");
    }

    private final void m(int i5) {
        while (i5 > 0) {
            n0[] n0VarArr = this.f2489a;
            v3.n.b(n0VarArr);
            int i6 = (i5 - 1) / 2;
            n0 n0Var = n0VarArr[i6];
            v3.n.b(n0Var);
            n0 n0Var2 = n0VarArr[i5];
            v3.n.b(n0Var2);
            if (((Comparable) n0Var).compareTo(n0Var2) <= 0) {
                return;
            }
            n(i5, i6);
            i5 = i6;
        }
    }

    private final void n(int i5, int i6) {
        n0[] n0VarArr = this.f2489a;
        v3.n.b(n0VarArr);
        n0 n0Var = n0VarArr[i6];
        v3.n.b(n0Var);
        n0 n0Var2 = n0VarArr[i5];
        v3.n.b(n0Var2);
        n0VarArr[i5] = n0Var;
        n0VarArr[i6] = n0Var2;
        n0Var.setIndex(i5);
        n0Var2.setIndex(i6);
    }

    public final void a(n0 n0Var) {
        n0Var.d(this);
        n0[] n0VarArrG = g();
        int iC = c();
        k(iC + 1);
        n0VarArrG[iC] = n0Var;
        n0Var.setIndex(iC);
        m(iC);
    }

    public final n0 b() {
        n0[] n0VarArr = this.f2489a;
        if (n0VarArr != null) {
            return n0VarArr[0];
        }
        return null;
    }

    public final int c() {
        return f2488b.get(this);
    }

    public final boolean e() {
        return c() == 0;
    }

    public final n0 f() {
        n0 n0VarB;
        synchronized (this) {
            n0VarB = b();
        }
        return n0VarB;
    }

    public final boolean h(n0 n0Var) {
        boolean z4;
        synchronized (this) {
            if (n0Var.b() == null) {
                z4 = false;
            } else {
                i(n0Var.getIndex());
                z4 = true;
            }
        }
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final h4.n0 i(int r6) {
        /*
            r5 = this;
            h4.n0[] r0 = r5.f2489a
            v3.n.b(r0)
            int r1 = r5.c()
            r2 = -1
            int r1 = r1 + r2
            r5.k(r1)
            int r1 = r5.c()
            if (r6 >= r1) goto L3d
            int r1 = r5.c()
            r5.n(r6, r1)
            int r1 = r6 + (-1)
            int r1 = r1 / 2
            if (r6 <= 0) goto L3a
            r3 = r0[r6]
            v3.n.b(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            v3.n.b(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3a
            r5.n(r6, r1)
            r5.m(r1)
            goto L3d
        L3a:
            r5.l(r6)
        L3d:
            int r6 = r5.c()
            r6 = r0[r6]
            v3.n.b(r6)
            r1 = 0
            r6.d(r1)
            r6.setIndex(r2)
            int r2 = r5.c()
            r0[r2] = r1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.m0.i(int):h4.n0");
    }

    public final n0 j() {
        n0 n0VarI;
        synchronized (this) {
            n0VarI = c() > 0 ? i(0) : null;
        }
        return n0VarI;
    }
}
