package v;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b2 {

    /* renamed from: a, reason: collision with root package name */
    public final c2 f3140a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f3141b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3142c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f3143d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3144e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3145f;

    /* renamed from: g, reason: collision with root package name */
    public int f3146g;

    /* renamed from: h, reason: collision with root package name */
    public int f3147h;

    /* renamed from: i, reason: collision with root package name */
    public int f3148i;

    /* renamed from: j, reason: collision with root package name */
    public final b1.t f3149j;

    /* renamed from: k, reason: collision with root package name */
    public int f3150k;

    /* renamed from: l, reason: collision with root package name */
    public int f3151l;

    /* renamed from: m, reason: collision with root package name */
    public int f3152m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f3153n;

    public b2(c2 c2Var) {
        this.f3140a = c2Var;
        this.f3141b = c2Var.f3159d;
        int i4 = c2Var.f3160e;
        this.f3142c = i4;
        this.f3143d = c2Var.f3161f;
        this.f3144e = c2Var.f3162g;
        this.f3147h = i4;
        this.f3148i = -1;
        this.f3149j = new b1.t();
    }

    public final a a(int i4) {
        ArrayList arrayList = this.f3140a.f3167l;
        int iE = e2.e(arrayList, i4, this.f3142c);
        if (iE >= 0) {
            return (a) arrayList.get(iE);
        }
        a aVar = new a(i4);
        arrayList.add(-(iE + 1), aVar);
        return aVar;
    }

    public final Object b(int[] iArr, int i4) {
        int i5 = i4 * 5;
        int i6 = iArr[i5 + 1];
        if ((268435456 & i6) != 0) {
            return this.f3143d[i5 >= iArr.length ? iArr.length : iArr[i5 + 4] + Integer.bitCount(i6 >> 29)];
        }
        return k.f3242a;
    }

    public final void c() {
        this.f3145f = true;
        c2 c2Var = this.f3140a;
        c2Var.getClass();
        if (this.f3140a != c2Var || c2Var.f3163h <= 0) {
            s.c("Unexpected reader close()");
        }
        c2Var.f3163h--;
        this.f3143d = new Object[0];
    }

    public final boolean d(int i4) {
        return (this.f3141b[(i4 * 5) + 1] & 67108864) != 0;
    }

    public final void e() {
        if (this.f3150k == 0) {
            if (!(this.f3146g == this.f3147h)) {
                s.c("endGroup() not called at the end of a group");
            }
            int i4 = (this.f3148i * 5) + 2;
            int[] iArr = this.f3141b;
            int i5 = iArr[i4];
            this.f3148i = i5;
            int i6 = this.f3142c;
            this.f3147h = i5 < 0 ? i6 : e2.a(iArr, i5) + i5;
            int iB = this.f3149j.b();
            if (iB < 0) {
                this.f3151l = 0;
                this.f3152m = 0;
            } else {
                this.f3151l = iB;
                this.f3152m = i5 >= i6 - 1 ? this.f3144e : iArr[((i5 + 1) * 5) + 4];
            }
        }
    }

    public final Object f() {
        int i4 = this.f3146g;
        if (i4 < this.f3147h) {
            return b(this.f3141b, i4);
        }
        return 0;
    }

    public final int g() {
        int i4 = this.f3146g;
        if (i4 >= this.f3147h) {
            return 0;
        }
        return this.f3141b[i4 * 5];
    }

    public final Object h(int i4, int i5) {
        int[] iArr = this.f3141b;
        int iC = e2.c(iArr, i4);
        int i6 = i4 + 1;
        int i7 = iC + i5;
        return i7 < (i6 < this.f3142c ? iArr[(i6 * 5) + 4] : this.f3144e) ? this.f3143d[i7] : k.f3242a;
    }

    public final int i(int i4) {
        return this.f3141b[i4 * 5];
    }

    public final boolean j(int i4) {
        return (this.f3141b[(i4 * 5) + 1] & 134217728) != 0;
    }

    public final boolean k(int i4) {
        return (this.f3141b[(i4 * 5) + 1] & 536870912) != 0;
    }

    public final boolean l(int i4) {
        return (this.f3141b[(i4 * 5) + 1] & 1073741824) != 0;
    }

    public final Object m() {
        int i4;
        if (this.f3150k > 0 || (i4 = this.f3151l) >= this.f3152m) {
            this.f3153n = false;
            return k.f3242a;
        }
        this.f3153n = true;
        Object[] objArr = this.f3143d;
        this.f3151l = i4 + 1;
        return objArr[i4];
    }

    public final Object n(int i4) {
        int i5 = i4 * 5;
        int[] iArr = this.f3141b;
        int i6 = iArr[i5 + 1] & 1073741824;
        if (i6 != 0) {
            return i6 != 0 ? this.f3143d[iArr[i5 + 4]] : k.f3242a;
        }
        return null;
    }

    public final int o(int i4) {
        return this.f3141b[(i4 * 5) + 1] & 67108863;
    }

    public final Object p(int[] iArr, int i4) {
        int i5 = i4 * 5;
        int i6 = iArr[i5 + 1];
        if ((536870912 & i6) == 0) {
            return null;
        }
        return this.f3143d[Integer.bitCount(i6 >> 30) + iArr[i5 + 4]];
    }

    public final int q(int i4) {
        return this.f3141b[(i4 * 5) + 2];
    }

    public final void r(int i4) {
        if (!(this.f3150k == 0)) {
            s.c("Cannot reposition while in an empty region");
        }
        this.f3146g = i4;
        int[] iArr = this.f3141b;
        int i5 = this.f3142c;
        int i6 = i4 < i5 ? iArr[(i4 * 5) + 2] : -1;
        if (i6 != this.f3148i) {
            this.f3148i = i6;
            if (i6 < 0) {
                this.f3147h = i5;
            } else {
                this.f3147h = e2.a(iArr, i6) + i6;
            }
            this.f3151l = 0;
            this.f3152m = 0;
        }
    }

    public final int s() {
        if (!(this.f3150k == 0)) {
            s.c("Cannot skip while in an empty region");
        }
        int i4 = this.f3146g;
        int[] iArr = this.f3141b;
        int i5 = (iArr[(i4 * 5) + 1] & 1073741824) == 0 ? iArr[(i4 * 5) + 1] & 67108863 : 1;
        this.f3146g = e2.a(iArr, i4) + i4;
        return i5;
    }

    public final void t() {
        if (!(this.f3150k == 0)) {
            s.c("Cannot skip the enclosing group while in an empty region");
        }
        this.f3146g = this.f3147h;
        this.f3151l = 0;
        this.f3152m = 0;
    }

    public final String toString() {
        return "SlotReader(current=" + this.f3146g + ", key=" + g() + ", parent=" + this.f3148i + ", end=" + this.f3147h + ')';
    }

    public final void u() {
        if (this.f3150k <= 0) {
            int i4 = this.f3148i;
            int i5 = this.f3146g;
            int[] iArr = this.f3141b;
            if (!(iArr[(i5 * 5) + 2] == i4)) {
                n1.a("Invalid slot table detected");
            }
            int i6 = this.f3151l;
            int i7 = this.f3152m;
            b1.t tVar = this.f3149j;
            if (i6 == 0 && i7 == 0) {
                tVar.c(-1);
            } else {
                tVar.c(i6);
            }
            this.f3148i = i5;
            this.f3147h = e2.a(iArr, i5) + i5;
            int i8 = i5 + 1;
            this.f3146g = i8;
            this.f3151l = e2.c(iArr, i5);
            this.f3152m = i5 >= this.f3142c - 1 ? this.f3144e : iArr[(i8 * 5) + 4];
        }
    }
}
