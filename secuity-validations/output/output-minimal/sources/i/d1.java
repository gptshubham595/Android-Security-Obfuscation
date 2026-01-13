package i;

import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class d1 implements Cloneable {

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ boolean f2537m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ int[] f2538n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object[] f2539o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ int f2540p;

    public d1(int i5) {
        if (i5 == 0) {
            this.f2538n = j.a.f2833a;
            this.f2539o = j.a.f2835c;
        } else {
            int iE = j.a.e(i5);
            this.f2538n = new int[iE];
            this.f2539o = new Object[iE];
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public d1 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        v3.n.c(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        d1 d1Var = (d1) objClone;
        d1Var.f2538n = (int[]) this.f2538n.clone();
        d1Var.f2539o = (Object[]) this.f2539o.clone();
        return d1Var;
    }

    public boolean b(int i5) {
        return d(i5) >= 0;
    }

    public Object c(int i5) {
        return e1.c(this, i5);
    }

    public int d(int i5) {
        if (this.f2537m) {
            e1.d(this);
        }
        return j.a.a(this.f2538n, this.f2540p, i5);
    }

    public int e(int i5) {
        if (this.f2537m) {
            e1.d(this);
        }
        return this.f2538n[i5];
    }

    public void f(int i5, Object obj) {
        int iA = j.a.a(this.f2538n, this.f2540p, i5);
        if (iA >= 0) {
            this.f2539o[iA] = obj;
            return;
        }
        int i6 = ~iA;
        if (i6 < this.f2540p && this.f2539o[i6] == e1.f2543a) {
            this.f2538n[i6] = i5;
            this.f2539o[i6] = obj;
            return;
        }
        if (this.f2537m && this.f2540p >= this.f2538n.length) {
            e1.d(this);
            i6 = ~j.a.a(this.f2538n, this.f2540p, i5);
        }
        int i7 = this.f2540p;
        if (i7 >= this.f2538n.length) {
            int iE = j.a.e(i7 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f2538n, iE);
            v3.n.d(iArrCopyOf, "copyOf(...)");
            this.f2538n = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f2539o, iE);
            v3.n.d(objArrCopyOf, "copyOf(...)");
            this.f2539o = objArrCopyOf;
        }
        int i8 = this.f2540p;
        if (i8 - i6 != 0) {
            int[] iArr = this.f2538n;
            int i9 = i6 + 1;
            j3.k.e(iArr, iArr, i9, i6, i8);
            Object[] objArr = this.f2539o;
            j3.k.g(objArr, objArr, i9, i6, this.f2540p);
        }
        this.f2538n[i6] = i5;
        this.f2539o[i6] = obj;
        this.f2540p++;
    }

    public int g() {
        if (this.f2537m) {
            e1.d(this);
        }
        return this.f2540p;
    }

    public Object h(int i5) {
        if (this.f2537m) {
            e1.d(this);
        }
        Object[] objArr = this.f2539o;
        if (i5 < objArr.length) {
            return objArr[i5];
        }
        e eVar = e.f2541a;
        throw new ArrayIndexOutOfBoundsException();
    }

    public String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2540p * 28);
        sb.append('{');
        int i5 = this.f2540p;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(e(i6));
            sb.append('=');
            Object objH = h(i6);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public /* synthetic */ d1(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 10 : i5);
    }
}
