package v;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class t3 {

    /* renamed from: a, reason: collision with root package name */
    private final u3 f5485a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f5486b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5487c;

    /* renamed from: d, reason: collision with root package name */
    private Object[] f5488d;

    /* renamed from: e, reason: collision with root package name */
    private final int f5489e;

    /* renamed from: f, reason: collision with root package name */
    private HashMap f5490f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f5491g;

    /* renamed from: h, reason: collision with root package name */
    private int f5492h;

    /* renamed from: i, reason: collision with root package name */
    private int f5493i;

    /* renamed from: j, reason: collision with root package name */
    private int f5494j;

    /* renamed from: k, reason: collision with root package name */
    private final e1 f5495k;

    /* renamed from: l, reason: collision with root package name */
    private int f5496l;

    /* renamed from: m, reason: collision with root package name */
    private int f5497m;

    /* renamed from: n, reason: collision with root package name */
    private int f5498n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f5499o;

    public t3(u3 u3Var) {
        this.f5485a = u3Var;
        this.f5486b = u3Var.n();
        int iO = u3Var.o();
        this.f5487c = iO;
        this.f5488d = u3Var.p();
        this.f5489e = u3Var.q();
        this.f5493i = iO;
        this.f5494j = -1;
        this.f5495k = new e1();
    }

    private final Object N(int[] iArr, int i5) {
        int i6 = i5 * 5;
        return (iArr[i6 + 1] & 1073741824) != 0 ? this.f5488d[iArr[i6 + 4]] : l.f5366a.a();
    }

    private final Object P(int[] iArr, int i5) {
        if ((iArr[(i5 * 5) + 1] & 536870912) != 0) {
            return this.f5488d[w3.r(iArr, i5)];
        }
        return null;
    }

    private final Object b(int[] iArr, int i5) {
        return (iArr[(i5 * 5) + 1] & 268435456) != 0 ? this.f5488d[w3.m(iArr, i5)] : l.f5366a.a();
    }

    public final Object A(int i5) {
        return b(this.f5486b, i5);
    }

    public final Object B(int i5) {
        return C(this.f5492h, i5);
    }

    public final Object C(int i5, int i6) {
        int iT = w3.t(this.f5486b, i5);
        int i7 = i5 + 1;
        int i8 = iT + i6;
        return i8 < (i7 < this.f5487c ? this.f5486b[(i7 * 5) + 4] : this.f5489e) ? this.f5488d[i8] : l.f5366a.a();
    }

    public final int D(int i5) {
        return this.f5486b[i5 * 5];
    }

    public final Object E(int i5) {
        return P(this.f5486b, i5);
    }

    public final int F(int i5) {
        return w3.o(this.f5486b, i5);
    }

    public final boolean G(int i5) {
        return (this.f5486b[(i5 * 5) + 1] & 134217728) != 0;
    }

    public final boolean H(int i5) {
        return (this.f5486b[(i5 * 5) + 1] & 536870912) != 0;
    }

    public final boolean I() {
        return t() || this.f5492h == this.f5493i;
    }

    public final boolean J() {
        return (this.f5486b[(this.f5492h * 5) + 1] & 1073741824) != 0;
    }

    public final boolean K(int i5) {
        return (this.f5486b[(i5 * 5) + 1] & 1073741824) != 0;
    }

    public final Object L() {
        int i5;
        if (this.f5496l > 0 || (i5 = this.f5497m) >= this.f5498n) {
            this.f5499o = false;
            return l.f5366a.a();
        }
        this.f5499o = true;
        Object[] objArr = this.f5488d;
        this.f5497m = i5 + 1;
        return objArr[i5];
    }

    public final Object M(int i5) {
        int[] iArr = this.f5486b;
        if ((iArr[(i5 * 5) + 1] & 1073741824) != 0) {
            return N(iArr, i5);
        }
        return null;
    }

    public final int O(int i5) {
        return this.f5486b[(i5 * 5) + 1] & 67108863;
    }

    public final int Q(int i5) {
        return this.f5486b[(i5 * 5) + 2];
    }

    public final void R(int i5) {
        if (!(this.f5496l == 0)) {
            v.t("Cannot reposition while in an empty region");
        }
        this.f5492h = i5;
        int i6 = this.f5487c;
        int i7 = i5 < i6 ? this.f5486b[(i5 * 5) + 2] : -1;
        if (i7 != this.f5494j) {
            this.f5494j = i7;
            if (i7 < 0) {
                this.f5493i = i6;
            } else {
                this.f5493i = i7 + w3.o(this.f5486b, i7);
            }
            this.f5497m = 0;
            this.f5498n = 0;
        }
    }

    public final void S(int i5) {
        int iO = w3.o(this.f5486b, i5) + i5;
        int i6 = this.f5492h;
        if (!(i6 >= i5 && i6 <= iO)) {
            v.t("Index " + i5 + " is not a parent of " + i6);
        }
        this.f5494j = i5;
        this.f5493i = iO;
        this.f5497m = 0;
        this.f5498n = 0;
    }

    public final int T() {
        if (!(this.f5496l == 0)) {
            v.t("Cannot skip while in an empty region");
        }
        int[] iArr = this.f5486b;
        int i5 = this.f5492h;
        int i6 = (iArr[(i5 * 5) + 1] & 1073741824) == 0 ? iArr[(i5 * 5) + 1] & 67108863 : 1;
        this.f5492h = i5 + w3.o(iArr, i5);
        return i6;
    }

    public final void U() {
        if (!(this.f5496l == 0)) {
            v.t("Cannot skip the enclosing group while in an empty region");
        }
        this.f5492h = this.f5493i;
        this.f5497m = 0;
        this.f5498n = 0;
    }

    public final int V(int i5) {
        int iT = w3.t(this.f5486b, i5);
        int i6 = i5 + 1;
        return (i6 < this.f5487c ? this.f5486b[(i6 * 5) + 4] : this.f5489e) - iT;
    }

    public final void W() {
        if (this.f5496l <= 0) {
            int i5 = this.f5494j;
            int i6 = this.f5492h;
            if (!(this.f5486b[(i6 * 5) + 2] == i5)) {
                o2.a("Invalid slot table detected");
            }
            HashMap map = this.f5490f;
            if (map != null) {
            }
            e1 e1Var = this.f5495k;
            int i7 = this.f5497m;
            int i8 = this.f5498n;
            if (i7 == 0 && i8 == 0) {
                e1Var.h(-1);
            } else {
                e1Var.h(i7);
            }
            this.f5494j = i6;
            this.f5493i = w3.o(this.f5486b, i6) + i6;
            int i9 = i6 + 1;
            this.f5492h = i9;
            this.f5497m = w3.t(this.f5486b, i6);
            this.f5498n = i6 >= this.f5487c - 1 ? this.f5489e : this.f5486b[(i9 * 5) + 4];
        }
    }

    public final void X() {
        if (this.f5496l <= 0) {
            if (!((this.f5486b[(this.f5492h * 5) + 1] & 1073741824) != 0)) {
                o2.a("Expected a node group");
            }
            W();
        }
    }

    public final b a(int i5) {
        ArrayList arrayListL = this.f5485a.l();
        int iS = w3.s(arrayListL, i5, this.f5487c);
        if (iS >= 0) {
            return (b) arrayListL.get(iS);
        }
        b bVar = new b(i5);
        arrayListL.add(-(iS + 1), bVar);
        return bVar;
    }

    public final void c() {
        this.f5496l++;
    }

    public final void d() {
        this.f5491g = true;
        this.f5485a.d(this, this.f5490f);
        this.f5488d = new Object[0];
    }

    public final boolean e(int i5) {
        return (this.f5486b[(i5 * 5) + 1] & 67108864) != 0;
    }

    public final void f() {
        if (!(this.f5496l > 0)) {
            o2.a("Unbalanced begin/end empty");
        }
        this.f5496l--;
    }

    public final void g() {
        if (this.f5496l == 0) {
            if (!(this.f5492h == this.f5493i)) {
                v.t("endGroup() not called at the end of a group");
            }
            int[] iArr = this.f5486b;
            int i5 = iArr[(this.f5494j * 5) + 2];
            this.f5494j = i5;
            this.f5493i = i5 < 0 ? this.f5487c : w3.o(iArr, i5) + i5;
            int iG = this.f5495k.g();
            if (iG < 0) {
                this.f5497m = 0;
                this.f5498n = 0;
            } else {
                this.f5497m = iG;
                this.f5498n = i5 >= this.f5487c - 1 ? this.f5489e : this.f5486b[((i5 + 1) * 5) + 4];
            }
        }
    }

    public final List h() {
        ArrayList arrayList = new ArrayList();
        if (this.f5496l <= 0) {
            int i5 = 0;
            int iO = this.f5492h;
            while (true) {
                int i6 = i5;
                if (iO >= this.f5493i) {
                    break;
                }
                int[] iArr = this.f5486b;
                int i7 = iO * 5;
                int i8 = iArr[i7];
                Object objP = P(iArr, iO);
                int i9 = 1;
                int i10 = this.f5486b[i7 + 1];
                if ((1073741824 & i10) == 0) {
                    i9 = i10 & 67108863;
                }
                i5 = i6 + 1;
                arrayList.add(new i1(i8, objP, iO, i9, i6));
                iO += w3.o(this.f5486b, iO);
            }
        }
        return arrayList;
    }

    public final boolean i() {
        return this.f5491g;
    }

    public final int j() {
        return this.f5493i;
    }

    public final int k() {
        return this.f5492h;
    }

    public final Object l() {
        int i5 = this.f5492h;
        if (i5 < this.f5493i) {
            return b(this.f5486b, i5);
        }
        return 0;
    }

    public final int m() {
        return this.f5493i;
    }

    public final int n() {
        int i5 = this.f5492h;
        if (i5 < this.f5493i) {
            return this.f5486b[i5 * 5];
        }
        return 0;
    }

    public final Object o() {
        int i5 = this.f5492h;
        if (i5 < this.f5493i) {
            return P(this.f5486b, i5);
        }
        return null;
    }

    public final int p() {
        return w3.o(this.f5486b, this.f5492h);
    }

    public final int q() {
        return this.f5497m - w3.t(this.f5486b, this.f5494j);
    }

    public final boolean r() {
        return this.f5499o;
    }

    public final boolean s() {
        int i5 = this.f5492h;
        return i5 < this.f5493i && (this.f5486b[(i5 * 5) + 1] & 536870912) != 0;
    }

    public final boolean t() {
        return this.f5496l > 0;
    }

    public String toString() {
        return "SlotReader(current=" + this.f5492h + ", key=" + n() + ", parent=" + this.f5494j + ", end=" + this.f5493i + ')';
    }

    public final int u() {
        return this.f5494j;
    }

    public final int v() {
        int i5 = this.f5494j;
        if (i5 >= 0) {
            return this.f5486b[(i5 * 5) + 1] & 67108863;
        }
        return 0;
    }

    public final int w() {
        return this.f5498n - this.f5497m;
    }

    public final int x() {
        return this.f5487c;
    }

    public final int y() {
        return this.f5497m - w3.t(this.f5486b, this.f5494j);
    }

    public final u3 z() {
        return this.f5485a;
    }
}
