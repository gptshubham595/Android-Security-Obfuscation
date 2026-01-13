package i;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j0 extends r0 {
    public j0(int i5) {
        super(i5, null);
    }

    public final boolean k(Object obj) {
        int i5 = this.f2644b + 1;
        Object[] objArr = this.f2643a;
        if (objArr.length < i5) {
            t(i5, objArr);
        }
        Object[] objArr2 = this.f2643a;
        int i6 = this.f2644b;
        objArr2[i6] = obj;
        this.f2644b = i6 + 1;
        return true;
    }

    public final boolean l(r0 r0Var) {
        v3.n.e(r0Var, "elements");
        int i5 = this.f2644b;
        o(r0Var);
        return i5 != this.f2644b;
    }

    public final boolean m(List list) {
        v3.n.e(list, "elements");
        int i5 = this.f2644b;
        p(list);
        return i5 != this.f2644b;
    }

    public final void n() {
        j3.k.o(this.f2643a, null, 0, this.f2644b);
        this.f2644b = 0;
    }

    public final void o(r0 r0Var) {
        v3.n.e(r0Var, "elements");
        if (r0Var.f()) {
            return;
        }
        int i5 = this.f2644b + r0Var.f2644b;
        Object[] objArr = this.f2643a;
        if (objArr.length < i5) {
            t(i5, objArr);
        }
        j3.k.g(r0Var.f2643a, this.f2643a, this.f2644b, 0, r0Var.f2644b);
        this.f2644b += r0Var.f2644b;
    }

    public final void p(List list) {
        v3.n.e(list, "elements");
        if (list.isEmpty()) {
            return;
        }
        int i5 = this.f2644b;
        int size = list.size() + i5;
        Object[] objArr = this.f2643a;
        if (objArr.length < size) {
            t(size, objArr);
        }
        Object[] objArr2 = this.f2643a;
        int size2 = list.size();
        for (int i6 = 0; i6 < size2; i6++) {
            objArr2[i6 + i5] = list.get(i6);
        }
        this.f2644b += list.size();
    }

    public final boolean q(Object obj) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        r(iE);
        return true;
    }

    public final Object r(int i5) {
        if (i5 < 0 || i5 >= this.f2644b) {
            j(i5);
        }
        Object[] objArr = this.f2643a;
        Object obj = objArr[i5];
        int i6 = this.f2644b;
        if (i5 != i6 - 1) {
            j3.k.g(objArr, objArr, i5, i5 + 1, i6);
        }
        int i7 = this.f2644b - 1;
        this.f2644b = i7;
        objArr[i7] = null;
        return obj;
    }

    public final void s(int i5, int i6) {
        int i7;
        if (i5 < 0 || i5 > (i7 = this.f2644b) || i6 < 0 || i6 > i7) {
            j.d.c("Start (" + i5 + ") and end (" + i6 + ") must be in 0.." + this.f2644b);
        }
        if (i6 < i5) {
            j.d.a("Start (" + i5 + ") is more than end (" + i6 + ')');
        }
        if (i6 != i5) {
            int i8 = this.f2644b;
            if (i6 < i8) {
                Object[] objArr = this.f2643a;
                j3.k.g(objArr, objArr, i5, i6, i8);
            }
            int i9 = this.f2644b;
            int i10 = i9 - (i6 - i5);
            j3.k.o(this.f2643a, null, i10, i9);
            this.f2644b = i10;
        }
    }

    public final void t(int i5, Object[] objArr) {
        v3.n.e(objArr, "oldContent");
        int length = objArr.length;
        this.f2643a = j3.k.g(objArr, new Object[Math.max(i5, (length * 3) / 2)], 0, 0, length);
    }

    public final Object u(int i5, Object obj) {
        if (i5 < 0 || i5 >= this.f2644b) {
            j(i5);
        }
        Object[] objArr = this.f2643a;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    public /* synthetic */ j0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 16 : i5);
    }
}
